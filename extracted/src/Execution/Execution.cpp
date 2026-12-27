#include "Execution.hpp"

#include "../core/Log.hpp"
#include "../Environment/Bindings.hpp"
#include "../Environment/Environment.hpp"
#include "../Roblox/Engine/TaskScheduler.hpp"

#include <Luau/BytecodeUtils.h>
#include <Luau/BytecodeBuilder.h>

#include "../Roblox/Luau/VM/src/lapi.h"
#include "../Roblox/Luau/VM/src/lobject.h"
#include "../Roblox/Luau/VM/src/lstate.h"

#include "../Roblox/Luau/Compiler/include/Luau/Compiler.h"
#include "../Roblox/Luau/VM/include/lua.h"
#include "../Roblox/Luau/VM/include/lualib.h"

#include <Roblox/Update/Luau/Addresses.h>

#include "../Core/Utils.hpp"

#include "OurClosures.hpp"

#include <string>
#include <utility>

namespace vel::execution {

    class bytecode_encoder_t : public Luau::BytecodeEncoder {
        inline void encode(uint32_t* data, size_t count) override {

            BYTE* OpCodeLookUpTable = reinterpret_cast<BYTE*>(Luau::Addresses::LuaOpcodeLookup_addr);

            for (size_t i = 0; i < count;) {
                uint8_t op = LUAU_INSN_OP(data[i]);
                const auto oplen = Luau::getOpLength((LuauOpcode)op);

                uint8_t new_op = op * 227;
                new_op = OpCodeLookUpTable[new_op];
                data[i] = (new_op) | (data[i] & ~0xff);
                i += oplen;
            }
        }
    };

    int64_t GetIdentityCapabilities(int32_t identity)
    {
        return vel::rbx::client::definitions::GetIdentityCapabilities(&identity) | vel::rbx::client::definitions::CAPABILITY_MAGIC_CONSTANT;
    }

    namespace {
        bool setThreadIdentityImpl(lua_State* L, int32_t Identity, bool markAsOurs) {
            Identity = std::clamp<int32_t>(Identity, 0, 9);
            if (!L || !L->userdata) return false;

            vel::rbx::client::structs::RbxSecurityContext* context = reinterpret_cast<vel::rbx::client::structs::RbxSecurityContext*>(vel::rbx::client::definitions::RSL_TLS_Slot_get(*reinterpret_cast<uintptr_t*>(vel::rbx::client::addresses::gSecurityContext)));
            if (!context) return false;

            const uintptr_t ourBit = markAsOurs
                ? (1ull << 63)
                : (L->userdata->capabilities & (1ull << 63));

            const uintptr_t caps = static_cast<uintptr_t>(GetIdentityCapabilities(Identity)) | ourBit;

            L->userdata->identity = Identity;
            L->userdata->capabilities = caps;

            context->level = Identity;
            context->thread = L;
            context->getUpdatedCapabilitiesFunc = NULL;
            context->capabilities = caps;

            return true;
        }
    }

    bool SetThreadIdentity(lua_State* L, int32_t Identity) {
        return setThreadIdentityImpl(L, Identity, false);
    }

    bool ElevateThreadIdentity(lua_State* L, int32_t Identity) {
        return setThreadIdentityImpl(L, Identity, true);
    }

    std::string compileSource(std::string src) {
        bytecode_encoder_t encoder = bytecode_encoder_t();

        static const char* mutable_globals[] = {
            "Game",
            "Workspace",
            "game",
            "plugin",
            "script",
            "shared",
            "workspace",
            "_G",
            "Enum",
            nullptr
        };

        static const char* vector3_lib = "Vector3";
        static const char* vector3_ctor = "new";

        Luau::CompileOptions compiler_options = {};
        compiler_options.optimizationLevel = 1;
        compiler_options.debugLevel = 2;

        compiler_options.vectorLib = vector3_lib;
        compiler_options.vectorCtor = vector3_ctor;
        compiler_options.vectorType = vector3_lib;
        compiler_options.mutableGlobals = mutable_globals;

        return Luau::compile(src, compiler_options, {}, &encoder);
    }

    void SetProtoCapabilities(Proto* Proto, uintptr_t* CapFlags) {
        if (!Proto) return;

        Proto->userdata = CapFlags;
        Proto->flags = 127;

        for (int i = 0; i < Proto->sizep; ++i)
            SetProtoCapabilities(Proto->p[i], CapFlags);
    }

    void elevateTopClosure(lua_State* L) {
        if (!L || lua_gettop(L) < 1) return;
        const TValue* tv = luaA_toobject(L, -1);
        if (!tv || ttype(tv) != LUA_TFUNCTION) return;
        Closure* cl = clvalue(tv);
        if (!cl || cl->isC) return;
        SetProtoCapabilities(cl->l.p, &MaxCapabilities);
    }

    bool execute(std::string source) {
        return execute(source, "@" + vel::utils::randomString(8));
    }

    bool execute(std::string source, std::string chunkName) {
        auto* parentL = vel::executorL();
        if (!parentL) {
            VEL_LOG("[exec] executor thread not ready");
            return false;
        }

        std::string bytecode;
        try {
            bytecode = compileSource(source);
        }
        catch (const std::exception& e) {
            VEL_LOG("[exec] compile threw: %s", e.what());
            return false;
        }
        if (bytecode.empty()) {
            VEL_LOG("[exec] compile returned empty bytecode");
            return false;
        }
        if (bytecode.front() == '\0') {
            VEL_LOG("[exec] compile error: %.*s",
                static_cast<int>(bytecode.size() - 1), bytecode.data() + 1);
            return false;
        }

        std::string chunk(chunkName);

        vel::rbx::TaskScheduler::instance().post([bc = std::move(bytecode), name = std::move(chunk)]() mutable {
            lua_State* parent = vel::executorL();
            if (!parent) {
                VEL_LOG("[exec] no parent L on dispatch");
                return;
            }

            lua_State* co = lua_newthread(parent);
            if (!co) {
                VEL_LOG("[exec] lua_newthread returned null");
                return;
            }
            lua_settop(co, 0);
            luaL_sandboxthread(co);

            const int threadRef = lua_ref(parent, -1);
            lua_pop(parent, 1);

            lua_getglobal(co, "task");
            lua_getfield(co, -1, "defer");

            const int loadResult = luau_load(
                co, name.c_str(),
                bc.data(), bc.size(), 0);

            if (loadResult != 0) {
                const char* err = lua_tostring(co, -1);
                VEL_LOG("[exec] luau_load failed: %s",
                    err ? err : "<no error>");
                lua_unref(parent, threadRef);
                return;
            }

            Closure* loadedClosure = clvalue(luaA_toobject(co, -1));

            SetProtoCapabilities(loadedClosure->l.p, &MaxCapabilities);

            ElevateThreadIdentity(co, 8);

            vel::execution::trackClosure(loadedClosure);

            if (lua_pcall(co, 1, 0, 0) != LUA_OK) {
                const char* err = lua_tostring(co, -1);
                VEL_LOG("[exec] pcall failed: %s",
                    err ? err : "<no error>");
            }

            lua_unref(parent, threadRef);
        });

        return true;
    }

}
