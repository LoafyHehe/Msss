#include "Actor.hpp"
#include "Register.hpp"

#include "../../core/Log.hpp"
#include "../../Roblox/Engine/Actors.hpp"
#include "../CrossVM.hpp"
#include "../Hooks.hpp"
#include "../Bindings.hpp"
#include "../../Execution/Execution.hpp"
#include "../../core/Utils.hpp"

#include "../../Roblox/Luau/VM/include/lua.h"
#include "../../Roblox/Luau/VM/include/lualib.h"

#include "../../Roblox/Luau/VM/src/lapi.h"
#include "../../Roblox/Luau/VM/src/lobject.h"
#include "../../Roblox/Luau/VM/src/lstate.h"
#include "../../Roblox/Luau/VM/src/lgc.h"

#include <Roblox/Update/Client/Definitions.h>
#include <Roblox/Update/Client/Structs.h>

#include <cstdint>
#include <exception>
#include <string>
#include <memory>
#include <unordered_set>
#include <vector>

namespace vel::modules::actor {

    namespace {

        std::uintptr_t instancePtrAt(lua_State* L, int idx) {
            if (!lua_isuserdata(L, idx)) return 0;
            void* ud = lua_touserdata(L, idx);
            if (!ud) return 0;
            return *reinterpret_cast<std::uintptr_t*>(ud);
        }

    }

    int rbx_getactors(lua_State* L) {
        const auto infos = vel::rbx::actors::enumerate(L);

        lua_createtable(L, static_cast<int>(infos.size()), 0);

        std::unordered_set<std::uintptr_t> seen;
        int idx = 1;

        for (const auto& info : infos) {
            if (!info.isActorVm || !info.actorPx || !info.actorWeak) continue;
            if (!info.thread || info.thread->tt != LUA_TTHREAD) continue;
            if (!seen.insert(info.actorPx).second) continue;

            vel::rbx::client::definitions::InstanceBridgePush(
                L, reinterpret_cast<const void*>(info.actorWeak));

            if (lua_type(L, -1) == LUA_TNIL) { lua_pop(L, 1); continue; }

            lua_rawseti(L, -2, idx++);
        }

        return 1;
    }

    int rbx_getactorthreads(lua_State* L) {
        const auto infos = vel::rbx::actors::enumerate(L);

        lua_createtable(L, static_cast<int>(infos.size()), 0);

        int idx = 1;
        for (const auto& info : infos) {
            if (!info.thread || info.thread->tt != LUA_TTHREAD) continue;
            if (!info.isActorVm) continue;

            luaC_threadbarrier(L);
            setthvalue(L, L->top, info.thread);
            incr_top(L);

            lua_rawseti(L, -2, idx++);
        }

        return 1;
    }

    int rbx_isparallel(lua_State* L) {
        lua_pushboolean(L, vel::rbx::actors::inParallel(L));
        return 1;
    }

    int rbx_getactorthread(lua_State* L) {
        luaL_checktype(L, 1, LUA_TUSERDATA);

        const auto actorPx = instancePtrAt(L, 1);
        if (!actorPx) luaL_argerror(L, 1, "Instance expected");

        lua_State* thread = vel::rbx::actors::threadForActor(L, actorPx);
        if (!thread) { lua_pushnil(L); return 1; }

        luaC_threadbarrier(L);
        setthvalue(L, L->top, thread);
        incr_top(L);
        return 1;
    }

    namespace {

        // Runs the user chunk through task.spawn so it lands on a Roblox-managed
        // thread with proper Script/Actor/identity userdata. Without this the
        // launcher coroutine dies and Roblox is left holding stale thread
        // pointers from any signal the script connected.
        // `local a, ... = ...` is invalid Luau, so extras go through select.
        const std::string& trampolineBytecode() {
            static const std::string bc = vel::execution::compileSource(
                "local userFn = ... task.spawn(userFn, select(2, ...))");
            return bc;
        }

        void dispatchOnActorThread(lua_State* L, lua_State* actorThread,
                                   const std::string& source, int argsStart) {
            if (!actorThread || actorThread->tt != LUA_TTHREAD)
                luaL_error(L, "run_on_actor: invalid actor thread");

            std::string compiled;
            try { compiled = vel::execution::compileSource(source); }
            catch (const std::exception& e) { luaL_error(L, "%s", e.what()); }
            catch (...) { luaL_error(L, "run_on_actor: compile threw"); }

            if (compiled.empty() || compiled.front() == '\0')
                luaL_error(L, "run_on_actor: failed to compile script");

            const auto& trampoline = trampolineBytecode();
            if (trampoline.empty() || trampoline.front() == '\0')
                luaL_error(L, "run_on_actor: trampoline compile failed");

            const int argCount = lua_gettop(L) - (argsStart - 1);

            lua_State* actorMain = actorThread->global->mainthread;
            if (!actorMain) luaL_error(L, "run_on_actor: actor VM has no mainthread");

            // Every Lua object below is created ON the actor VM. Creating the
            // thread on L and moving it would be undefined across global_States.
            lua_State* co = lua_newthread(actorThread);
            if (!co) luaL_error(L, "run_on_actor: lua_newthread failed");

            const int coRef = lua_ref(actorThread, -1);
            lua_pop(actorThread, 1);

            vel::execution::ElevateThreadIdentity(co, 8);

            vel::installModules(co);
            vel::hooks::install(actorMain, co);

            const std::string chunk = "@" + vel::utils::randomString(8);

            if (luau_load(co, chunk.c_str(), compiled.data(), compiled.size(), 0) != 0) {
                const char* err = lua_tostring(co, -1);
                const std::string msg = err ? err : "unknown load error";
                lua_settop(co, 0);
                lua_unref(actorThread, coRef);
                luaL_error(L, "run_on_actor: %s", msg.c_str());
            }

            vel::execution::elevateTopClosure(co);

            if (luau_load(co, chunk.c_str(), trampoline.data(), trampoline.size(), 0) != 0) {
                lua_settop(co, 0);
                lua_unref(actorThread, coRef);
                luaL_error(L, "run_on_actor: trampoline load failed");
            }

            vel::execution::elevateTopClosure(co);

            // [userFn, trampoline] -> [trampoline, userFn]
            lua_insert(co, -2);

            {
                vel::crossvm::ArgBatch batch(co);
                for (int i = 0; i < argCount; ++i) batch.push(L, argsStart + i);
            }

            const int status = lua_resume(co, actorThread, 1 + argCount);

            if (status != LUA_OK && status != LUA_YIELD) {
                const char* err = lua_tostring(co, -1);
                const std::string msg = err ? err : "unknown error";
                lua_settop(co, 0);
                lua_unref(actorThread, coRef);
                luaL_error(L, "run_on_actor: %s", msg.c_str());
            }

            lua_unref(actorThread, coRef);
        }

        std::string checkSource(lua_State* L, int idx) {
            std::size_t len = 0;
            const char* s = luaL_checklstring(L, idx, &len);
            if (!len) luaL_argerror(L, idx, "script cannot be empty");
            return std::string(s, len);
        }

    }

    int rbx_run_on_actor(lua_State* L) {
        luaL_checktype(L, 1, LUA_TUSERDATA);
        if (!vel::utils::isInstance(L, 1)) luaL_argerror(L, 1, "Actor expected");

        const auto source = checkSource(L, 2);

        const auto actorPx = instancePtrAt(L, 1);
        if (!actorPx) luaL_argerror(L, 1, "Actor expected");

        lua_State* thread = vel::rbx::actors::threadForActor(L, actorPx);
        if (!thread) luaL_error(L, "run_on_actor: could not resolve the actor's Lua state");

        dispatchOnActorThread(L, thread, source, 3);
        return 0;
    }

    int rbx_run_on_thread(lua_State* L) {
        luaL_checktype(L, 1, LUA_TTHREAD);

        const auto source = checkSource(L, 2);

        lua_State* thread = lua_tothread(L, 1);
        if (!thread) luaL_argerror(L, 1, "invalid thread");

        dispatchOnActorThread(L, thread, source, 3);
        return 0;
    }

    void resetActors() noexcept {
        vel::rbx::actors::resetCache();
    }

    void registerActor(lua_State* L) {
        RegisterFunction(L, rbx_getactors, "getactors");
        RegisterFunction(L, rbx_getactors, "get_actors");

        RegisterFunction(L, rbx_getactorthreads, "getactorthreads");
        RegisterFunction(L, rbx_getactorthreads, "get_actor_threads");

        RegisterFunction(L, rbx_getactorthread, "getactorthread");

        RegisterFunction(L, rbx_isparallel, "isparallel");
        RegisterFunction(L, rbx_isparallel, "checkparallel");
        RegisterFunction(L, rbx_isparallel, "inparallel");

        RegisterFunction(L, rbx_run_on_actor, "run_on_actor");
        RegisterFunction(L, rbx_run_on_actor, "runonactor");
        RegisterFunction(L, rbx_run_on_thread, "run_on_thread");
        RegisterFunction(L, rbx_run_on_thread, "runonthread");

    }

}
