#include "Hooks.hpp"
#include "Modules/Closure.hpp"
#include "Modules/Http.hpp"

#include "../core/Log.hpp"
#include "../core/Utils.hpp"

#include "../Roblox/Luau/VM/include/lua.h"
#include "../Roblox/Luau/VM/include/lualib.h"

#include "../Roblox/Luau/VM/src/lapi.h"
#include "../Roblox/Luau/VM/src/lobject.h"
#include "../Roblox/Luau/VM/src/lstate.h"
#include "../Roblox/Luau/VM/src/ldo.h"
#include "../Roblox/Luau/VM/src/lgc.h"

#include <Roblox/Update/Client/UDataTags.h>
#include <Roblox/Update/Client/Structs.h>

#include <cstring>
#include <string>
#include <vector>

namespace vel::hooks {

    OriginalTable* originalsForVM(lua_State* L) {
        if (!L) return nullptr;
        global_State* g = L->global;
        if (!g) return nullptr;

        if (g == g_hotGlobal.load(std::memory_order_relaxed))
            return g_hotTable.load(std::memory_order_relaxed);

        std::lock_guard<std::mutex> lock(g_mu);
        auto it = g_perVM.find(g);
        if (it == g_perVM.end()) return nullptr;

        g_hotGlobal.store(g, std::memory_order_relaxed);
        g_hotTable.store(&it->second, std::memory_order_relaxed);
        return &it->second;
    }

    lua_CFunction resolveOriginal(lua_State* L, lua_CFunction OriginalTable::* field) {
        auto* orig = originalsForVM(L);
        if (orig && orig->*field) return orig->*field;
        return g_fallback.*field;
    }

    void resetForTeleport() {
        {
            std::lock_guard<std::mutex> lock(g_mu);
            for (auto& kv : g_perVM)
                kv.second = OriginalTable{};
        }
        g_hotGlobal.store(nullptr, std::memory_order_relaxed);
        g_hotTable.store(nullptr, std::memory_order_relaxed);
    }

    const std::unordered_map<std::uint32_t, CapabilityRejection>& capabilityRejections() {
        static const std::unordered_map<std::uint32_t, CapabilityRejection> m = {
            { vel::utils::hashLower("OpenBrowserWindow"), { "OpenBrowserWindow", "RobloxScript" } },
        };
        return m;
    }

    bool rejectIfBlocked(lua_State* L, std::uint32_t keyHash) {
        const auto& m = capabilityRejections();
        auto it = m.find(keyHash);
        if (it == m.end()) return false;

        luaL_error(L, "The current thread cannot call '%s' (lacking capability %s)",
            it->second.displayName, it->second.capability);
        return true;
    }

    const std::unordered_set<std::uint32_t>& blockedFunctions() {
        static const std::unordered_set<std::uint32_t> s = {
            0x63c663f7, 0x84c4a304, 0x2acd4eca, 0xacfa69d1,
            0xe5c106b2, 0x5cc04411, 0x5cfe5169, 0x0ae57f7c,
            0x6b3a1083, 0x3f9e2ad9, 0x160c781c, 0x21983f0b,
            0x0fc01808, 0xa95eb2ab, 0x01a72a1b, 0xdab6fa9f,
            0x39a45e1b, 0x9a1948ac, 0x56228082, 0xb649b2a6,
            0x91d66447, 0x9d960a0c, 0x419392d9, 0x059dba51,
            0x6e7059c6, 0x0cf9e630, 0xb704f1cf, 0x29d8b17f,
            0xd20f9f4c, 0x19436439, 0x0b58420d, 0x078d81f9,
            0xc5365a6d, 0x2774dda8, 0x5e667d58, 0x20efeb0c,
            0x7f0254fc, 0xfd28552c, 0x7cec1d53, 0x319d94f7,
            0x06fd5313, 0xe2399027, 0xb5c7541a, 0x1b17b965,
            0xb64e98ff, 0xaeffbc48, 0x0600d3c1, 0xaa96bfd6,
            0xff835645, 0x8b921830, 0xd029f9ba, 0x1ef281e9,
            0xa6d6d2e1, 0xc26601fc, 0xe60759e9, 0x981f7785,
            0xa4a54461, 0x08757f48, 0x2ac5ee7b, 0x3963f62e,
            0xe1b532dd, 0x5d50a89a, 0x65d4a3a6, 0x59c97e92,
            0xd9f46c8e, 0xb3f184a9, 0xc8446853, 0xf6f60bf9,
            0x405ffc82, 0x69ea64ee, 0xaf9e4a03, 0xc912b534,
            0xb5157598, 0x158c1fa1, 0x80960caa, 0x9475e7df,
            0x0d0547ec, 0x144b1a85, 0xb12a1184, 0x7dd850a1,
            0xdadef914, 0x1b658f42, 0xb14fc0d1, 0x15fe20bf,
            0xbd529624, 0x1a7f7ece, 0x2af28514, 0x5b1165e4,
            0xfda01f73, 0xe9c9264a, 0xa8689167, 0xde125119,
            0x4deb8a75,

            0x7becf616, 0x8cae6503, 0x56180a36, 0x6f46c000,
            0xd275ad6d, 0x5f2eca7d, 0x7e093764, 0x254fca94,
            0xdf1fa8f9, 0xcee49a8a, 0xb8973a73, 0x27173d4e,
            0x86cd044f, 0xf8876fa0, 0x9388dafa, 0x7f0bca10,
            0x1bbc62f9, 0x7ebfb714, 0x8812ed20, 0x6d15a3be,
            0x519ad357, 0x76c83b60
        };
        return s;
    }

    bool rejectIfDangerous(lua_State* L, std::uint32_t keyHash) {
        const auto& s = blockedFunctions();
        if (s.find(keyHash) == s.end()) return false;

        luaL_error(L, "Function has been disabled for security reasons.");
        return true;
    }

    namespace {

        int shiftLevelPastHidden(lua_State* L, int level) {
            int frameIndex = 0;

            vel::modules::closure::HiddenStack.WithLock([&](const auto& data) {
                for (CallInfo* ci = L->ci; ci >= L->base_ci; --ci, ++frameIndex) {
                    if (level < frameIndex) break;
                    if (!ttisfunction(ci->func)) continue;

                    if (data.find(clvalue(ci->func)) != data.end())
                        if (level >= frameIndex) level += 2;
                }
            });
            return level;
        }

        lua_State* getthread(lua_State* L, int* arg) {
            if (lua_isthread(L, 1)) { *arg = 1; return lua_tothread(L, 1); }
            *arg = 0;
            return L;
        }

        constexpr std::uint32_t kHttpGet       = vel::utils::hashLower("HttpGet");
        constexpr std::uint32_t kHttpGetAsync  = vel::utils::hashLower("HttpGetAsync");
        constexpr std::uint32_t kHttpPost      = vel::utils::hashLower("HttpPost");
        constexpr std::uint32_t kHttpPostAsync = vel::utils::hashLower("HttpPostAsync");
        constexpr std::uint32_t kGetObjects    = vel::utils::hashLower("GetObjects");

        bool scriptless(lua_State* L) {
            return L->userdata && L->userdata->source.expired();
        }

        bool isTracked(Closure* cl) {
            return vel::modules::closure::HookedClosureMap.Has(cl)
                || vel::modules::closure::HookedClosureMap.HasWrapper(cl)
                || vel::modules::closure::NewCClosureMap.Has(cl)
                || vel::modules::closure::NewCClosureMap.HasWrapper(cl);
        }

    }

    int gameIndexHook(lua_State* L) {
        lua_CFunction original = resolveOriginal(L, &OriginalTable::Index);
        if (!original) { lua_pushnil(L); return 1; }

        luaC_threadbarrier(L);

        Closure* cl = clvalue(L->ci->func);

        if (vel::modules::closure::isOurThread(L) || vel::modules::closure::isOurClosure(cl)) {
            const char* key = lua_isstring(L, 2) ? lua_tostring(L, 2) : "";
            const auto keyHash = vel::utils::hashLower(key);

            const std::uintptr_t instance = lua_isuserdata(L, 1)
                ? *reinterpret_cast<std::uintptr_t*>(lua_touserdata(L, 1)) : 0;

            if (instance) {
                rejectIfBlocked(L, keyHash);
                if (rejectIfDangerous(L, keyHash)) return 0;
            }

            if (scriptless(L)) {
                if (keyHash == kHttpGet || keyHash == kHttpGetAsync) {
                    lua_pushcclosure(L, vel::modules::http::rbx_httpget, nullptr, 0);
                    return 1;
                }
                if (keyHash == kHttpPost || keyHash == kHttpPostAsync) {
                    lua_pushcclosure(L, vel::modules::http::rbx_httppost, nullptr, 0);
                    return 1;
                }
                if (keyHash == kGetObjects) {
                    lua_pushcclosure(L, vel::modules::http::rbx_getobjects, nullptr, 0);
                    return 1;
                }
            }
        }

        return original(L);
    }

    int gameNamecallHook(lua_State* L) {
        lua_CFunction original = resolveOriginal(L, &OriginalTable::Namecall);
        if (!original) { lua_pushnil(L); return 1; }

        luaC_threadbarrier(L);

        if (!L->namecall || !getstr(L->namecall))
            return original(L);

        Closure* cl = clvalue(L->ci->func);

        if (vel::modules::closure::isOurThread(L) || vel::modules::closure::isOurClosure(cl)) {
            const auto keyHash = vel::utils::hashLower(getstr(L->namecall));

            const std::uintptr_t instance = lua_isuserdata(L, 1)
                ? *reinterpret_cast<std::uintptr_t*>(lua_touserdata(L, 1)) : 0;

            if (instance) {
                rejectIfBlocked(L, keyHash);
                if (rejectIfDangerous(L, keyHash)) return 0;
            }

            if (scriptless(L)) {
                if (keyHash == kHttpGet || keyHash == kHttpGetAsync)
                    return vel::modules::http::rbx_httpget(L);
                if (keyHash == kHttpPost || keyHash == kHttpPostAsync)
                    return vel::modules::http::rbx_httppost(L);
                if (keyHash == kGetObjects)
                    return vel::modules::http::rbx_getobjects(L);
            }
        }

        return original(L);
    }

    int debugInfoHook(lua_State* L) {
        lua_CFunction original = resolveOriginal(L, &OriginalTable::DebugInfo);

        if (!lua_isnumber(L, 1) || !lua_isstring(L, 2))
            return original(L);

        const int level = lua_tointeger(L, 1);
        if (level <= 0 || level >= L->ci - L->base_ci)
            return original(L);

        lua_pushinteger(L, shiftLevelPastHidden(L, level));
        lua_replace(L, 1);
        return original(L);
    }

    namespace {

        void tracebackSkippingHidden(lua_State* L, lua_State* L1, const char* msg, int level) {
            luaL_Strbuf buf;
            luaL_buffinit(L, &buf);

            if (msg) {
                luaL_addstring(&buf, msg);
                luaL_addstring(&buf, "\n");
            }

            std::vector<bool> hidden;
            vel::modules::closure::HiddenStack.WithLock([&](const auto& data) {
                for (int i = 0; ; ++i) {
                    CallInfo* ci = L1->ci - i;
                    if (ci < L1->base_ci) break;

                    bool h = false;
                    if (ttisfunction(ci->func) && data.find(clvalue(ci->func)) != data.end())
                        h = true;
                    hidden.push_back(h);
                }
            });

            lua_Debug ar;
            int visible = 0;

            for (int i = 0; i < static_cast<int>(hidden.size()); ++i) {
                if (hidden[i]) continue;

                if (visible < level) { ++visible; continue; }

                if (!lua_getinfo(L1, i, "sln", &ar)) break;
                ++visible;

                if (ar.what && std::strcmp(ar.what, "C") == 0) continue;

                if (ar.source) luaL_addstring(&buf, ar.short_src);

                if (ar.currentline > 0) {
                    char line[32];
                    char* end = line + sizeof(line);
                    char* ptr = end;
                    for (unsigned int r = ar.currentline; r > 0; r /= 10)
                        *--ptr = static_cast<char>('0' + (r % 10));

                    luaL_addchar(&buf, ':');
                    luaL_addlstring(&buf, ptr, end - ptr);
                }

                if (ar.name) {
                    luaL_addstring(&buf, " function ");
                    luaL_addstring(&buf, ar.name);
                }

                luaL_addchar(&buf, '\n');
            }

            luaL_pushresult(&buf);
        }

    }

    int debugTracebackHook(lua_State* L) {
        int arg = 0;
        lua_State* L1 = getthread(L, &arg);

        const char* msg = luaL_optstring(L, arg + 1, nullptr);
        const int level = luaL_optinteger(L, arg + 2, (L == L1) ? 1 : 0);
        luaL_argcheck(L, level >= 0, arg + 2, "level can't be negative");

        tracebackSkippingHidden(L, L1, msg, level);
        return 1;
    }

    int getfenvHook(lua_State* L) {
        lua_CFunction original = resolveOriginal(L, &OriginalTable::Getfenv);

        lua_settop(L, 1);
        if (!lua_isnumber(L, 1))
            return original(L);

        const int level = lua_tointeger(L, 1);
        if (level <= 0 || level >= L->ci - L->base_ci)
            return original(L);

        lua_pushinteger(L, shiftLevelPastHidden(L, level));
        lua_replace(L, 1);
        return original(L);
    }

    int setfenvHook(lua_State* L) {
        lua_CFunction original = resolveOriginal(L, &OriginalTable::Setfenv);

        lua_settop(L, 2);
        if (!lua_isnumber(L, 1))
            return original(L);

        const int level = lua_tointeger(L, 1);
        if (level <= 0 || level >= L->ci - L->base_ci)
            return original(L);

        lua_pushinteger(L, shiftLevelPastHidden(L, level));
        lua_replace(L, 1);
        return original(L);
    }

    int errorHook(lua_State* L) {
        const int level = luaL_optinteger(L, 2, 1);
        lua_settop(L, 1);

        if (lua_isstring(L, 1) && level > 0) {
            int visible = 0;
            int realFrame = -1;

            vel::modules::closure::HiddenStack.WithLock([&](const auto& data) {
                for (int i = 0; ; ++i) {
                    CallInfo* ci = L->ci - i;
                    if (ci < L->base_ci) break;

                    if (ttisfunction(ci->func) && data.find(clvalue(ci->func)) != data.end())
                        continue;

                    if (visible == level) { realFrame = i; break; }
                    ++visible;
                }
            });

            lua_Debug ar;
            if (realFrame != -1 && lua_getinfo(L, realFrame, "sl", &ar) && ar.currentline > 0)
                lua_pushfstring(L, "%s:%d: ", ar.short_src, ar.currentline);
            else
                lua_pushstring(L, "");

            lua_pushvalue(L, 1);
            lua_concat(L, 2);
        }

        lua_error(L);
        return 0;
    }

    int pcallHook(lua_State* L) {
        lua_CFunction original = resolveOriginal(L, &OriginalTable::Pcall);
        if (!original) {
            lua_pushboolean(L, false);
            lua_pushstring(L, "pcall unavailable");
            return 2;
        }

        bool ours = false;
        if (lua_isfunction(L, 1))
            ours = isTracked(clvalue(luaA_toobject(L, 1)));

        const int result = original(L);

        if (ours && lua_isboolean(L, 1) && !lua_toboolean(L, 1) && lua_isstring(L, 2)) {
            std::size_t len = 0;
            const char* err = luaL_optlstring(L, 2, "", &len);
            const auto fixed = vel::modules::closure::stripLineNumbers(err, len);
            lua_pop(L, 1);
            lua_pushlstring(L, fixed.data(), fixed.size());
        }
        return result;
    }

    int xpcallErrorWrapper(lua_State* L) {
        if (lua_isstring(L, 1)) {
            std::size_t len = 0;
            const char* err = luaL_optlstring(L, 1, "", &len);
            const auto fixed = vel::modules::closure::stripLineNumbers(err, len);
            lua_pushlstring(L, fixed.data(), fixed.size());
            lua_replace(L, 1);
        }

        lua_pushvalue(L, lua_upvalueindex(1));
        lua_pushvalue(L, 1);
        (void)lua_pcall(L, 1, 1, 0);
        return 1;
    }

    int xpcallHook(lua_State* L) {
        lua_CFunction original = resolveOriginal(L, &OriginalTable::Xpcall);
        if (!original) {
            lua_pushboolean(L, false);
            lua_pushstring(L, "xpcall unavailable");
            return 2;
        }

        bool ours = false;
        if (lua_isfunction(L, 1))
            ours = isTracked(clvalue(luaA_toobject(L, 1)));

        if (ours && lua_isfunction(L, 2)) {
            lua_pushvalue(L, 2);
            lua_pushcclosure(L, xpcallErrorWrapper, nullptr, 1);

            vel::modules::closure::HiddenStack.Add(clvalue(luaA_toobject(L, -1)));
            lua_replace(L, 2);
        }

        return original(L);
    }

    namespace {

        void captureFallback(lua_CFunction OriginalTable::* field, lua_CFunction fn) {
            if (fn && !(g_fallback.*field)) g_fallback.*field = fn;
        }

        void swapCFunction(lua_State* L, OriginalTable* orig, const char* what,
                           Closure* cl, lua_CFunction hook,
                           lua_CFunction OriginalTable::* field) {
            if (!cl) {
                VEL_LOG("[hooks] %s NOT FOUND", what);
                return;
            }

            if (!cl->isC) {
                VEL_LOG("[hooks] %s is not a C closure, cannot hook", what);
                return;
            }

            if (cl->c.f == hook) {
                if (orig && !(orig->*field))
                    orig->*field = g_fallback.*field;
                return;
            }

            if (orig) orig->*field = cl->c.f;
            captureFallback(field, cl->c.f);

            luaC_threadbarrier(L);
            cl->c.f = hook;

            VEL_LOG("[hooks] hooked %s", what);
        }

        Closure* globalClosure(lua_State* L, const char* name) {
            lua_getglobal(L, name);
            Closure* cl = lua_type(L, -1) == LUA_TFUNCTION
                ? clvalue(luaA_toobject(L, -1)) : nullptr;
            lua_pop(L, 1);
            return cl;
        }

        Closure* fieldClosure(lua_State* L, int idx, const char* name) {
            lua_getfield(L, idx, name);
            Closure* cl = lua_type(L, -1) == LUA_TFUNCTION
                ? clvalue(luaA_toobject(L, -1)) : nullptr;
            lua_pop(L, 1);
            return cl;
        }

    }

    void install(lua_State* L, lua_State* R) {
        if (!L) return;

        const int savedTop = lua_gettop(L);

        OriginalTable* orig = nullptr;
        if (L->global) {
            std::lock_guard<std::mutex> lock(g_mu);
            orig = &g_perVM[L->global];
        }

        lua_getglobal(L, "game");

        vel::rbx::client::UDataTags::RBXInstanceTag = lua_userdatatag(L, -1);

        if (lua_type(L, -1) == LUA_TUSERDATA) {
            if (luaL_getmetafield(L, -1, "__index")) {
                Closure* cl = lua_type(L, -1) == LUA_TFUNCTION
                    ? clvalue(luaA_toobject(L, -1)) : nullptr;
                lua_pop(L, 1);
                swapCFunction(L, orig, "game.__index", cl, gameIndexHook, &OriginalTable::Index);
            }

            if (luaL_getmetafield(L, -1, "__namecall")) {
                Closure* cl = lua_type(L, -1) == LUA_TFUNCTION
                    ? clvalue(luaA_toobject(L, -1)) : nullptr;
                lua_pop(L, 1);
                swapCFunction(L, orig, "game.__namecall", cl, gameNamecallHook, &OriginalTable::Namecall);
            }
        }
        lua_settop(L, savedTop);

        if (!R) return;

        const int savedR = lua_gettop(R);

        OriginalTable* rorig = orig;
        if (R->global != L->global) {
            std::lock_guard<std::mutex> lock(g_mu);
            rorig = &g_perVM[R->global];
        }

        swapCFunction(R, rorig, "getfenv", globalClosure(R, "getfenv"), getfenvHook, &OriginalTable::Getfenv);
        swapCFunction(R, rorig, "setfenv", globalClosure(R, "setfenv"), setfenvHook, &OriginalTable::Setfenv);
        swapCFunction(R, rorig, "error",   globalClosure(R, "error"),   errorHook,   &OriginalTable::Error);
        swapCFunction(R, rorig, "pcall",   globalClosure(R, "pcall"),   pcallHook,   &OriginalTable::Pcall);
        swapCFunction(R, rorig, "xpcall",  globalClosure(R, "xpcall"),  xpcallHook,  &OriginalTable::Xpcall);

        lua_getglobal(R, "debug");
        if (lua_istable(R, -1)) {
            swapCFunction(R, rorig, "debug.info",
                fieldClosure(R, -1, "info"), debugInfoHook, &OriginalTable::DebugInfo);
            swapCFunction(R, rorig, "debug.traceback",
                fieldClosure(R, -1, "traceback"), debugTracebackHook, &OriginalTable::DebugTraceback);
        }

        lua_settop(R, savedR);
    }

}
