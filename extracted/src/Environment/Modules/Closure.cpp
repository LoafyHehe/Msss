#include "Closure.hpp"
#include "Register.hpp"

#include "../Bindings.hpp"
#include "../../Execution/Execution.hpp"
#include "../../Execution/OurClosures.hpp"
#include "../../core/Utils.hpp"

#include "../../Roblox/Luau/VM/include/lua.h"
#include "../../Roblox/Luau/VM/include/lualib.h"

#include "../../Roblox/Luau/VM/src/lapi.h"
#include "../../Roblox/Luau/VM/src/lobject.h"
#include "../../Roblox/Luau/VM/src/lstate.h"
#include "../../Roblox/Luau/VM/src/lfunc.h"
#include "../../Roblox/Luau/VM/src/ldo.h"
#include "../../Roblox/Luau/VM/src/lgc.h"
#include "../../Roblox/Luau/VM/src/lstring.h"

#include <Roblox/Update/Client/Structs.h>

#include <cstring>
#include <string>
#include <unordered_set>

namespace vel::modules::closure {

    namespace {

        std::unordered_set<Closure*> g_ourClosures;
        std::mutex                   g_ourClosuresMu;

        void pushClosure(lua_State* L, Closure* cl) {
            luaC_threadbarrier(L);
            setclvalue(L, L->top, cl);
            incr_top(L);
        }

        void cloneCClosure(lua_State* L, int idx) {
            Closure* cl = clvalue(luaA_toobject(L, idx));

            luaC_checkGC(L);
            luaC_threadbarrier(L);

            Closure* ncl = luaF_newCclosure(L, cl->nupvalues, cl->env);

            ncl->c.f = cl->c.f;
            ncl->c.cont.Set(cl->c.cont.Get());
            ncl->c.debugname = cl->c.debugname;

            for (int i = 0; i < cl->nupvalues; ++i)
                setobj2n(L, &ncl->c.upvals[i], &cl->c.upvals[i]);

            setclvalue(L, L->top, ncl);
            incr_top(L);
        }

        void pushWrapped(lua_State* L, int idx, const char* debugName = nullptr) {
            lua_rawcheckstack(L, 2);
            luaL_checktype(L, idx, LUA_TFUNCTION);

            Closure* original = clvalue(luaA_toobject(L, idx));
            lua_ref(L, idx);

            lua_pushcclosurek(L, newCClosureStub, debugName, 0, newCClosureCont);

            Closure* wrapper = clvalue(luaA_toobject(L, -1));
            NewCClosureMap.Add(wrapper, original);
        }

        int rbx_newlclosure(lua_State* L);
        int rbx_clonefunction(lua_State* L);

    }

    void markOurs(lua_State* L, int idx) {
        if (!L) return;
        const TValue* o = luaA_toobject(L, idx);
        if (!o || ttype(o) != LUA_TFUNCTION) return;

        std::lock_guard<std::mutex> lock(g_ourClosuresMu);
        g_ourClosures.insert(clvalue(o));
    }

    bool isOurClosure(Closure* cl) {
        if (!cl) return false;

        if (vel::execution::isTrackedClosure(cl)) return true;

        if (NewCClosureMap.Has(cl))          return true;
        if (NewCClosureMap.HasWrapper(cl))   return true;
        if (HookedClosureMap.HasWrapper(cl)) return true;
        if (HiddenStack.Has(cl))             return true;

        if (!cl->isC)
            return cl->l.p && cl->l.p->userdata.Get() == &vel::execution::MaxCapabilities;

        std::lock_guard<std::mutex> lock(g_ourClosuresMu);
        return g_ourClosures.find(cl) != g_ourClosures.end();
    }

    bool isOurThread(lua_State* L) {
        if (!L) return false;
        if (L == vel::executorL()) return true;
        if (!L->userdata) return false;
        return (L->userdata->capabilities & (1ull << 63)) == (1ull << 63);
    }

    std::string stripLineNumbers(const char* msg, std::size_t len) {
        std::string s(msg ? msg : "", msg ? len : 0);

        for (std::size_t i = 0; i < s.size(); ++i) {
            if (s[i] != ':') continue;

            std::size_t j = i + 1;
            if (j < s.size() && s[j] == '-') ++j;

            const std::size_t firstDigit = j;
            while (j < s.size() && s[j] >= '0' && s[j] <= '9') ++j;

            if (j == firstDigit || j >= s.size() || s[j] != ':') continue;

            ++j;
            while (j < s.size() && (s[j] == ' ' || s[j] == '\t')) ++j;
            return s.substr(j);
        }
        return s;
    }

    int newCClosureCont(lua_State* L, int status) {
        if (status == LUA_OK)
            return lua_gettop(L);

        std::size_t len = 0;
        const char* msg = luaL_optlstring(L, -1, "", &len);
        const auto filtered = stripLineNumbers(msg, len);
        lua_pop(L, 1);

        lua_pushlstring(L, filtered.c_str(), filtered.size());
        lua_error(L);
        return 0;
    }

    int newCClosureStub(lua_State* L) {
        if (L->status != LUA_OK)
            return 0;

        const int nargs = lua_gettop(L);

        Closure* self    = clvalue(L->ci->func);
        Closure* wrapped = NewCClosureMap.Get(self);

        if (!wrapped)
            luaL_error(L, "Couldn't find wrapped closure");

        pushClosure(L, wrapped);
        lua_insert(L, 1);

        bool hasHandle = false;
        for (CallInfo* ci = L->ci; ci > L->base_ci; --ci) {
            if ((ci->flags & LUA_CALLINFO_HANDLE) == LUA_CALLINFO_HANDLE) {
                hasHandle = true;
                break;
            }
        }

        if (!hasHandle && lua_isyieldable(L))
            return luaL_pcallyieldable(L, nargs, LUA_MULTRET, 0);

        const int status = lua_pcall(L, nargs, LUA_MULTRET, 0);
        expandstacklimit(L, L->top);

        if (status && status != LUA_YIELD && status != LUA_BREAK) {
            std::size_t errLen = 0;
            const char* err = luaL_optlstring(L, -1, "", &errLen);
            const auto message = stripLineNumbers(err, errLen);
            lua_pop(L, 1);

            luaD_checkstack(L, 1);
            lua_pushlstring(L, message.c_str(), message.size());
            lua_error(L);
            return 0;
        }

        if (isyielded(L))
            return C_CALL_YIELD;

        return lua_gettop(L);
    }

    int rbx_iscclosure(lua_State* L) {
        luaL_checktype(L, 1, LUA_TFUNCTION);
        lua_pushboolean(L, lua_iscfunction(L, 1));
        return 1;
    }

    int rbx_islclosure(lua_State* L) {
        luaL_checktype(L, 1, LUA_TFUNCTION);
        lua_pushboolean(L, lua_isLfunction(L, 1));
        return 1;
    }

    int rbx_isnewcclosure(lua_State* L) {
        luaL_checktype(L, 1, LUA_TFUNCTION);
        lua_pushboolean(L, NewCClosureMap.Has(clvalue(luaA_toobject(L, 1))));
        return 1;
    }

    int rbx_isexecutorclosure(lua_State* L) {
        luaL_checktype(L, 1, LUA_TFUNCTION);
        lua_pushboolean(L, isOurClosure(clvalue(luaA_toobject(L, 1))));
        return 1;
    }

    int rbx_checkcaller(lua_State* L) {
        lua_pushboolean(L, L->userdata && L->userdata->source.expired());
        return 1;
    }

    int rbx_newcclosure(lua_State* L) {
        lua_rawcheckstack(L, 2);
        luaL_checktype(L, 1, LUA_TFUNCTION);

        const char* overrideName = nullptr;
        if (lua_type(L, 2) == LUA_TSTRING)
            overrideName = lua_tostring(L, 2);

        if (lua_iscfunction(L, 1)) {
            lua_pushvalue(L, 1);
            return 1;
        }

        pushWrapped(L, 1, overrideName);
        return 1;
    }

    namespace {

        int rbx_clonefunction(lua_State* L) {
            lua_rawcheckstack(L, 2);
            luaL_checktype(L, 1, LUA_TFUNCTION);

            Closure* cl = clvalue(luaA_toobject(L, 1));
            Closure* wrapped = NewCClosureMap.Get(cl);

            if (wrapped) {
                pushClosure(L, wrapped);
                pushWrapped(L, -1);
                lua_remove(L, -2);
            }
            else if (cl->isC) {
                cloneCClosure(L, 1);
            }
            else {
                lua_clonefunction(L, 1);
            }

            Closure* cloned = clvalue(luaA_toobject(L, -1));
            cloned->env = cl->env;

            lua_ref(L, -1);
            return 1;
        }

        int rbx_newlclosure(lua_State* L) {
            lua_rawcheckstack(L, 3);
            luaL_checktype(L, 1, LUA_TFUNCTION);

            const char* funcName = luaL_optstring(L, 2, nullptr);

            lua_newtable(L);
            lua_newtable(L);

            lua_pushvalue(L, LUA_GLOBALSINDEX);
            lua_setfield(L, -2, "__index");
            lua_setreadonly(L, -1, true);
            lua_setmetatable(L, -2);

            lua_pushvalue(L, 1);
            lua_setfield(L, -2, "lwrap");

            static const std::string bytecode =
                vel::execution::compileSource("return lwrap(...)");

            if (luau_load(L, "@", bytecode.data(), bytecode.size(), -1) != 0) {
                lua_error(L);
                return 0;
            }

            lua_getfenv(L, 1);
            lua_setfenv(L, -3);

            lua_remove(L, -2);

            Closure* loaded = clvalue(luaA_toobject(L, -1));
            vel::execution::SetProtoCapabilities(loaded->l.p, &vel::execution::MaxCapabilities);

            if (funcName)
                loaded->l.p->debugname.Set(luaS_newlstr(L, funcName, std::strlen(funcName)));

            lua_ref(L, -1);
            return 1;
        }

        void fixCallstack(lua_State* L, const Closure* target, Closure* replacement) {
            if (L->nCcalls > 0)
                return;

            for (CallInfo* ci = L->base_ci; ci <= L->ci; ++ci)
                if (ttisfunction(ci->func) && clvalue(ci->func) == target)
                    ci->func->value.p = replacement;

            lua_State* mL = L->global->mainthread;
            if (L != mL)
                for (CallInfo* ci = mL->base_ci; ci <= mL->ci; ++ci)
                    if (ttisfunction(ci->func) && clvalue(ci->func) == target)
                        ci->func->value.p = replacement;
        }

        void hookL(lua_State* L, Closure* toHook, Closure* hook) {
            if (toHook->isC || hook->isC) return;
            if (hook->nupvalues > toHook->nupvalues) return;

            hook->l.p->linedefined = toHook->l.p->linedefined;
            hook->l.p->source.Set(toHook->l.p->source.Get());
            hook->l.p->debugname.Set(toHook->l.p->debugname.Get());

            toHook->env       = hook->env;
            toHook->stacksize = hook->stacksize;
            toHook->preload   = hook->preload;

            for (int i = 0; i < hook->nupvalues; ++i)
                setobj2n(L, &toHook->l.uprefs[i], &hook->l.uprefs[i]);

            toHook->nupvalues = hook->nupvalues;
            toHook->l.p       = hook->l.p;
        }

        void hookC(lua_State* L, Closure* toHook, Closure* hook) {
            if (!toHook->isC || !hook->isC) return;
            if (hook->nupvalues > toHook->nupvalues) return;

            toHook->c.f = [](lua_State*) { return 0; };
            toHook->c.cont.Set([](lua_State*, int) { return 0; });

            toHook->env       = hook->env;
            toHook->stacksize = hook->stacksize;
            toHook->preload   = hook->preload;

            for (int i = 0; i < hook->nupvalues; ++i)
                setobj2n(L, &toHook->c.upvals[i], &hook->c.upvals[i]);

            toHook->nupvalues = hook->nupvalues;
            toHook->c.cont.Set(hook->c.cont.Get());
            toHook->c.f       = hook->c.f;
        }

    }

    int rbx_hookfunction(lua_State* L) {
        lua_rawcheckstack(L, 4);
        luaL_checktype(L, 1, LUA_TFUNCTION);
        luaL_checktype(L, 2, LUA_TFUNCTION);

        Closure* toHook = clvalue(luaA_toobject(L, 1));
        Closure* hook   = clvalue(luaA_toobject(L, 2));

        lua_ref(L, 1);
        lua_ref(L, 2);

        Closure* toHookNC = NewCClosureMap.Get(toHook);
        Closure* hookNC   = NewCClosureMap.Get(hook);

        lua_pushcfunction(L, rbx_clonefunction, nullptr);
        lua_pushvalue(L, 1);
        lua_call(L, 1, 1);

        Closure* original = clvalue(luaA_toobject(L, -1));
        lua_pop(L, 1);

        HiddenStack.Add(hookNC ? hookNC : hook);

        fixCallstack(L, toHook, original);

        if (toHookNC) {
            if (hookNC) {
                NewCClosureMap.Add(toHook, hookNC);
                goto end;
            }

            if (hook->isC) {
                if (hook->nupvalues > toHook->nupvalues) {
                    lua_pushcfunction(L, rbx_newlclosure, nullptr);
                    lua_pushvalue(L, 2);
                    lua_call(L, 1, 1);

                    lua_ref(L, -1);

                    hook = clvalue(luaA_toobject(L, -1));
                    lua_pop(L, 2);

                    NewCClosureMap.Add(toHook, hook);
                    goto end;
                }

                hookC(L, toHook, hook);
                NewCClosureMap.Remove(toHook);
                goto end;
            }

            NewCClosureMap.Add(toHook, hook);
            goto end;
        }

        if (toHook->isC) {
            if (hook->isC && !hookNC) {
                if (hook->nupvalues > toHook->nupvalues) {
                    lua_pushcfunction(L, rbx_newlclosure, nullptr);
                    lua_pushvalue(L, 2);
                    lua_call(L, 1, 1);

                    lua_ref(L, -1);

                    Closure* luaClosure = clvalue(luaA_toobject(L, -1));
                    lua_pop(L, 1);

                    lua_pushcclosurek(L, newCClosureStub, nullptr, 0, newCClosureCont);
                    Closure* wrapper = clvalue(luaA_toobject(L, -1));
                    lua_pop(L, 1);

                    NewCClosureMap.Add(toHook, luaClosure);

                    hookC(L, toHook, wrapper);
                    goto end;
                }

                hookC(L, toHook, hook);
                goto end;
            }

            {
                lua_pushcclosurek(L, newCClosureStub, nullptr, 0, newCClosureCont);
                Closure* wrapper = clvalue(luaA_toobject(L, -1));
                lua_pop(L, 1);

                NewCClosureMap.Add(toHook, hookNC ? hookNC : hook);

                hookC(L, toHook, wrapper);
                goto end;
            }
        }

        if (hook->isC) {
            if (hookNC) {
                hook = hookNC;
            }
            else {
                lua_pushcfunction(L, rbx_newlclosure, nullptr);
                lua_pushvalue(L, 2);
                lua_call(L, 1, 1);

                lua_ref(L, -1);

                hook = clvalue(luaA_toobject(L, -1));
                lua_pop(L, 1);
            }
        }

        if (hook->nupvalues > toHook->nupvalues) {
            lua_pushcfunction(L, rbx_newlclosure, nullptr);
            lua_pushvalue(L, 2);
            lua_call(L, 1, 1);

            lua_ref(L, -1);

            hook = clvalue(luaA_toobject(L, -1));
            lua_pop(L, 1);
        }

        hookL(L, toHook, hook);

    end:
        if (!HookedClosureMap.Has(toHook))
            HookedClosureMap.Add(toHook, original);

        pushClosure(L, original);
        lua_ref(L, -1);
        return 1;
    }

    int rbx_hookmetamethod(lua_State* L) {
        lua_rawcheckstack(L, 3);
        luaL_checkany(L, 1);
        luaL_checktype(L, 2, LUA_TSTRING);
        luaL_checktype(L, 3, LUA_TFUNCTION);

        if (!luaL_getmetafield(L, 1, lua_tostring(L, 2)))
            luaL_argerrorL(L, 2, "Metamethod doesn't exist");

        if (!lua_isfunction(L, -1))
            luaL_argerrorL(L, 2, "Metamethod isn't a function");

        lua_replace(L, 1);
        lua_insert(L, 2);
        lua_pop(L, 1);

        return rbx_hookfunction(L);
    }

    int rbx_restorefunction(lua_State* L) {
        lua_rawcheckstack(L, 2);
        luaL_checktype(L, 1, LUA_TFUNCTION);

        Closure* closure = clvalue(luaA_toobject(L, 1));
        Closure* hooked  = HookedClosureMap.Get(closure);

        Closure* original = nullptr;
        if (lua_isfunction(L, 2)) {
            original = clvalue(luaA_toobject(L, 1));
            closure  = clvalue(luaA_toobject(L, 2));
        }
        else {
            original = hooked;
        }

        if (original) {
            lua_settop(L, 0);

            pushClosure(L, closure);
            pushClosure(L, original);

            rbx_hookfunction(L);
            lua_settop(L, 0);

            if (original == hooked)
                HookedClosureMap.Remove(closure);
        }
        return 0;
    }

    int rbx_isfunctionhooked(lua_State* L) {
        luaL_checktype(L, 1, LUA_TFUNCTION);
        lua_pushboolean(L, HookedClosureMap.Has(clvalue(luaA_toobject(L, 1))));
        return 1;
    }

    int rbx_comparefunctions(lua_State* L) {
        luaL_checktype(L, 1, LUA_TFUNCTION);
        luaL_checktype(L, 2, LUA_TFUNCTION);

        Closure* a = clvalue(luaA_toobject(L, 1));
        Closure* b = clvalue(luaA_toobject(L, 2));

        if (a->isC != b->isC) { lua_pushboolean(L, false); return 1; }

        if (a->isC) lua_pushboolean(L, a == b);
        else        lua_pushboolean(L, a->l.p == b->l.p);
        return 1;
    }

    int rbx_getfunctionhash(lua_State* L) {
        luaL_checktype(L, 1, LUA_TFUNCTION);

        if (lua_iscfunction(L, 1))
            luaL_error(L, "Reconstructing bytecode of a C Function is not possible.");

        Closure* cl = clvalue(luaA_toobject(L, 1));
        Proto* p = cl->l.p;

        std::vector<uint8_t> protoBytes = vel::utils::getProtoBytes(p);

        const auto hex = vel::utils::sha384Hex(protoBytes.data(), protoBytes.size());

        lua_pushlstring(L, hex.data(), hex.size());
        return 1;
    }

    int rbx_getcallstack(lua_State* L) {
        luaL_checktype(L, 1, LUA_TTHREAD);

        lua_State* thread = lua_tothread(L, 1);

        int frames = 0;
        for (CallInfo* ci = thread->base_ci; ci <= thread->ci; ++ci)
            if (ci->func) ++frames;

        lua_rawcheckstack(L, frames * 2 + 2);
        lua_newtable(L);

        int idx = 0;
        for (CallInfo* ci = thread->base_ci; ci <= thread->ci; ++ci) {
            if (!ci->func) continue;

            luaC_threadbarrier(L);
            setobj2s(L, L->top, ci->func);
            incr_top(L);
            lua_rawseti(L, -2, ++idx);
        }
        return 1;
    }

    void resetClosures() noexcept {
        NewCClosureMap.Clear();
        HookedClosureMap.Clear();
        HiddenStack.Clear();

        {
            std::lock_guard<std::mutex> lock(g_ourClosuresMu);
            g_ourClosures.clear();
        }

        vel::execution::clearTrackedClosures();
    }

    void registerClosure(lua_State* L) {
        RegisterFunction(L, rbx_newcclosure, "newcclosure");
        RegisterFunction(L, rbx_newlclosure, "newlclosure");
        RegisterFunction(L, rbx_clonefunction, "clonefunction");

        RegisterFunction(L, rbx_hookfunction, "hookfunction");
        RegisterFunction(L, rbx_hookfunction, "hookfunc");
        RegisterFunction(L, rbx_hookfunction, "replacefunction");
        RegisterFunction(L, rbx_hookfunction, "replaceclosure");
        RegisterFunction(L, rbx_hookmetamethod, "hookmetamethod");

        RegisterFunction(L, rbx_iscclosure, "iscclosure");
        RegisterFunction(L, rbx_islclosure, "islclosure");
        RegisterFunction(L, rbx_isnewcclosure, "isnewcclosure");

        RegisterFunction(L, rbx_isexecutorclosure, "isexecutorclosure");
        RegisterFunction(L, rbx_isexecutorclosure, "checkclosure");
        RegisterFunction(L, rbx_isexecutorclosure, "isourclosure");
        RegisterFunction(L, rbx_isexecutorclosure, "iscustomcclosure");

        RegisterFunction(L, rbx_checkcaller, "checkcaller");

        RegisterFunction(L, rbx_comparefunctions, "comparefunctions");
        RegisterFunction(L, rbx_getfunctionhash, "getfunctionhash");

        RegisterFunction(L, rbx_isfunctionhooked, "isfunctionhooked");
        RegisterFunction(L, rbx_restorefunction, "restorefunction");
        RegisterFunction(L, rbx_restorefunction, "restorefunc");

        RegisterFunction(L, rbx_getcallstack, "getcallstack");
    }

}
