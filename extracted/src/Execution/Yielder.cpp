#include "Yielder.hpp"

#include "../core/Log.hpp"
#include "../Roblox/Engine/TaskScheduler.hpp"
#include "../Roblox/Teleport/TeleportHandler.hpp"

#include <cstdint>

#include "../Roblox/Luau/VM/include/lua.h"
#include "../Roblox/Luau/VM/include/lualib.h"

#include "Execution.hpp"
#include "Resume.hpp"

#include "../Roblox/Luau/VM/src/lapi.h"
#include "../Roblox/Luau/VM/src/lobject.h"
#include "../Roblox/Luau/VM/src/lstate.h"
#include "../Roblox/Luau/VM/src/ldo.h"

#include <Threading/pool.hpp>

#include <atomic>
#include <string>
#include <utility>

#include <Windows.h>

extern threading::ThreadPool threadPool;

namespace vel::yield {

    namespace {

        std::atomic<bool> g_shutdown{ false };
        std::atomic<bool> g_yieldEnabled{ true };

        bool sehCall(void (*fn)(void*), void* ctx) noexcept {
            __try {
                fn(ctx);
                return true;
            }
            __except (EXCEPTION_EXECUTE_HANDLER) {
                return false;
            }
        }

        template <typename Fn>
        bool guarded(Fn&& fn) noexcept {
            return sehCall([](void* p) { (*static_cast<Fn*>(p))(); }, &fn);
        }

        struct Pending {
            lua_State*    srcMain  = nullptr;
            int           ref      = 0;
            lua_State*    expected = nullptr;
            global_State* global   = nullptr;
            std::uint64_t gen      = 0;
            ResumeFn      callback;
            std::string   error;
        };

        struct Outcome {
            bool        ok = false;
            ResumeFn    callback;
            std::string error;
        };

        Outcome runWork(AsyncWork& work) {
            Outcome out;
            ResumeFn cb;
            std::string threw;

            const bool sehOk = guarded([&] {
                try {
                    cb = work();
                }
                catch (const std::exception& e) {
                    threw = std::string("async work threw: ") + e.what();
                }
                catch (...) {
                    threw = "async work threw an unknown C++ exception";
                }
            });

            if (!sehOk)       { out.error = "async work crashed (SEH)"; return out; }
            if (!threw.empty()) { out.error = std::move(threw); return out; }
            if (!cb)          { out.error = "async work returned no callback"; return out; }

            out.ok = true;
            out.callback = std::move(cb);
            return out;
        }

        int pinThread(lua_State* L) {
            int ref = 0;
            guarded([&] {
                lua_pushthread(L);
                ref = lua_ref(L, -1);
                lua_pop(L, 1);
            });
            return ref;
        }

        lua_State* resolveThread(lua_State* srcMain, int ref, int& foundType) {
            lua_State* out = nullptr;
            foundType = LUA_TNONE;
            if (!srcMain) return nullptr;

            guarded([&] {
                lua_getref(srcMain, ref);
                foundType = lua_type(srcMain, -1);
                out = (foundType == LUA_TTHREAD) ? lua_tothread(srcMain, -1) : nullptr;
                lua_pop(srcMain, 1);
            });
            return out;
        }

        void unref(lua_State* srcMain, int ref) {
            if (!srcMain || !ref) return;
            guarded([&] { lua_unref(srcMain, ref); });
        }

        int callbackThunk(lua_State* L) {
            auto* cb = static_cast<ResumeFn*>(lua_touserdata(L, lua_upvalueindex(1)));
            if (!cb || !*cb) return 0;

            int n = 0;
            std::string threw;

            try {
                n = (*cb)(L);
            }
            catch (const std::exception& e) {
                threw = e.what() ? e.what() : "resume callback threw";
            }
            catch (...) {
                threw = "resume callback threw an unknown C++ exception";
            }

            if (!threw.empty())
                luaL_error(L, "%s", threw.c_str());

            return n;
        }

        int invokeCallback(ResumeFn& cb, lua_State* thread, std::string& err) {
            lua_State* helperMain = (thread && thread->global) ? thread->global->mainthread : nullptr;
            if (!helperMain) { err = "no main thread for helper"; return -1; }

            int nresults = 0;
            bool ok = false;
            std::string localErr;

            const bool sehOk = guarded([&] {
                lua_State* tmp = lua_newthread(helperMain);
                if (!tmp) { localErr = "lua_newthread failed"; return; }

                vel::execution::ElevateThreadIdentity(tmp, 8);

                lua_pushlightuserdata(tmp, &cb);
                lua_pushcclosure(tmp, callbackThunk, nullptr, 1);

                const int prevTop = lua_gettop(tmp);
                const int status  = lua_pcall(tmp, 0, LUA_MULTRET, 0);
                const int newTop  = lua_gettop(tmp);

                if (status != LUA_OK) {
                    const char* e = lua_tostring(tmp, -1);
                    localErr = e ? e : "resume callback errored";
                    lua_settop(tmp, 0);
                    lua_pop(helperMain, 1);
                    return;
                }

                int n = newTop - (prevTop - 1);
                if (n < 0) n = 0;

                if (!lua_checkstack(thread, n + 1)) {
                    localErr = "no stack space on target thread for results";
                    lua_settop(tmp, 0);
                    lua_pop(helperMain, 1);
                    return;
                }

                const int before = lua_gettop(thread);

                for (int i = 1; i <= n; ++i) {
                    lua_pushvalue(tmp, i);
                    lua_xmove(tmp, thread, 1);
                }

                const int after = lua_gettop(thread);

                lua_settop(tmp, 0);
                lua_pop(helperMain, 1);

                if (after - before != n) {
                    VEL_LOG("[yield] marshal delta mismatch: pushed %d, top %d -> %d", n, before, after);
                    localErr = "result marshalling delta mismatch";
                    return;
                }

                nresults = n;
                ok = true;
            });

            if (!sehOk) { err = "resume callback crashed (SEH)"; return -1; }
            if (!ok)    { err = std::move(localErr); return -1; }
            return nresults;
        }

        void resumeThread(lua_State* thread, int nresults) {
            namespace R = vel::execution::resume;

            const R::Outcome rc = R::thread(thread, nresults);
            if (rc != R::Outcome::Unavailable) {
                if (rc == R::Outcome::Errored)
                    VEL_LOG("[yield] thread %p errored after resume", (void*)thread);
                return;
            }

            guarded([&] {
                const int status = lua_resume(thread, nullptr, nresults);
                if (status == LUA_OK || status == LUA_YIELD || status == LUA_BREAK)
                    return;

                const char* err = lua_tostring(thread, -1);
                VEL_LOG("[yield] error after resume: %s", err ? err : "<no error>");
                lua_settop(thread, 0);
            });
        }

        void deliverError(lua_State* thread, const std::string& err) {
            namespace R = vel::execution::resume;

            if (R::threadError(thread, err) != R::Outcome::Unavailable) return;

            guarded([&] {
                if (!lua_checkstack(thread, 1)) return;
                lua_pushlstring(thread, err.data(), err.size());
                lua_resumeerror(thread, nullptr);
            });
        }

        void processOne(Pending p) {
            if (vel::rbx::teleport::currentGeneration() != p.gen) return;

            int foundType = LUA_TNONE;
            lua_State* thread = resolveThread(p.srcMain, p.ref, foundType);

            if (!thread) {
                VEL_LOG("[yield] bad ref %d resolved to type %d", p.ref, foundType);
                unref(p.srcMain, p.ref);
                return;
            }

            if (p.expected && thread != p.expected) {
                VEL_LOG("[yield] thread mismatch: yielded %p, registry holds %p",
                    (void*)p.expected, (void*)thread);
                unref(p.srcMain, p.ref);
                return;
            }

            if (p.global && thread->global != p.global) {
                VEL_LOG("[yield] vm mismatch on thread %p", (void*)thread);
                unref(p.srcMain, p.ref);
                return;
            }

            if (!isyielded(thread)) {
                VEL_LOG("[yield] thread %p not suspended (status %d)", (void*)thread, (int)thread->status);
                unref(p.srcMain, p.ref);
                return;
            }

            if (!p.error.empty()) {
                deliverError(thread, p.error);
                unref(p.srcMain, p.ref);
                return;
            }

            std::string err;
            const int nresults = invokeCallback(p.callback, thread, err);
            if (nresults < 0) {
                deliverError(thread, err);
                unref(p.srcMain, p.ref);
                return;
            }

            if (!isyielded(thread)) {
                VEL_LOG("[yield] thread %p left suspended state during callback", (void*)thread);
                unref(p.srcMain, p.ref);
                return;
            }

            resumeThread(thread, nresults);
            unref(p.srcMain, p.ref);
        }

        int runSync(lua_State* L, AsyncWork work) {
            Outcome out = runWork(work);
            if (!L) return 0;

            if (!out.ok) {
                const std::string msg = out.error.empty() ? "async work failed" : out.error;
                luaL_error(L, "%s", msg.c_str());
            }

            std::string err;
            const int n = invokeCallback(out.callback, L, err);
            if (n < 0) {
                const std::string msg = err.empty() ? "resume callback failed" : err;
                luaL_error(L, "%s", msg.c_str());
            }

            return n;
        }

    }

    void setYieldEnabled(bool enabled) noexcept {
        g_yieldEnabled.store(enabled, std::memory_order_release);
    }

    bool yieldEnabled() noexcept {
        return g_yieldEnabled.load(std::memory_order_acquire);
    }

    void shutdown()    { g_shutdown.store(true, std::memory_order_release); }
    bool alive() noexcept { return !g_shutdown.load(std::memory_order_acquire); }

    int halt(lua_State* L, AsyncWork work) {
        if (!g_yieldEnabled.load(std::memory_order_acquire)
            || !L || !alive() || !lua_isyieldable(L))
            return runSync(L, std::move(work));

        lua_State* srcMain = L->global ? L->global->mainthread : nullptr;
        if (!srcMain)
            return runSync(L, std::move(work));

        const int ref = pinThread(L);
        if (!ref)
            return runSync(L, std::move(work));

        Pending base;
        base.srcMain  = srcMain;
        base.ref      = ref;
        base.expected = L;
        base.global   = L->global;
        base.gen      = vel::rbx::teleport::currentGeneration();

        threadPool.post([base, work = std::move(work)]() mutable {
            if (!alive()) return;

            Outcome out = runWork(work);
            if (!alive()) return;
            if (vel::rbx::teleport::currentGeneration() != base.gen) return;

            Pending item = base;
            if (out.ok) item.callback = std::move(out.callback);
            else        item.error    = std::move(out.error);

            vel::rbx::TaskScheduler::instance().post(
                [item = std::move(item)]() mutable { processOne(std::move(item)); });
        });

        const int rc = lua_yield(L, 0);
        if (L->ci) L->ci->flags |= LUA_CALLINFO_RETURN;
        return rc;
    }

}
