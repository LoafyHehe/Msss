#include "Debug.hpp"
#include "Register.hpp"

#include "../../core/Utils.hpp"
#include "../../core/ScopedGc.hpp"

#include "../../Roblox/Luau/VM/include/lua.h"
#include "../../Roblox/Luau/VM/include/lualib.h"

#include "../../Roblox/Luau/VM/src/lapi.h"
#include "../../Roblox/Luau/VM/src/lobject.h"
#include "../../Roblox/Luau/VM/src/lstate.h"
#include "../../Roblox/Luau/VM/src/ldo.h"
#include "../../Roblox/Luau/VM/src/lgc.h"
#include "../../Roblox/Luau/VM/src/lmem.h"
#include "../../Roblox/Luau/VM/src/lfunc.h"

#include <cstring>



namespace vel::modules::debuglib {

    int rbx_getconstants(lua_State* L) {
        Closure* cl = vel::utils::closureOrLevel(L, 1);
        Proto* p = cl->l.p;

        lua_newtable(L);
        if (!p || !p->k) return 1;

        for (int i = 0; i < p->sizek; ++i) {
            const TValue* k = &p->k[i];

            if (k->tt == LUA_TFUNCTION || k->tt == LUA_TTABLE || k->tt == LUA_TUSERDATA)
                continue;

            lua_rawcheckstack(L, 2);
            vel::utils::pushRaw(L, k);
            lua_rawseti(L, -2, i + 1);
        }
        return 1;
    }

    int rbx_getconstant(lua_State* L) {
        Closure* cl = vel::utils::closureOrLevel(L, 1);
        const int idx = luaL_checkinteger(L, 2);

        Proto* p = cl->l.p;
        if (!p || !p->k) { lua_pushnil(L); return 1; }

        if (idx < 1 || idx > p->sizek)
            luaL_argerror(L, 2, "constant index out of range");

        const TValue* k = &p->k[idx - 1];
        if (k->tt == LUA_TFUNCTION || k->tt == LUA_TTABLE || k->tt == LUA_TUSERDATA) {
            lua_pushnil(L);
            return 1;
        }

        lua_rawcheckstack(L, 1);
        vel::utils::pushRaw(L, k);
        return 1;
    }

    int rbx_setconstant(lua_State* L) {
        Closure* cl = vel::utils::closureOrLevel(L, 1);
        const int idx = luaL_checkinteger(L, 2);
        luaL_checkany(L, 3);

        Proto* p = cl->l.p;
        if (!p || !p->k) return 0;

        if (idx < 1 || idx > p->sizek)
            luaL_argerror(L, 2, "constant index out of range");

        const TValue* v = luaA_toobject(L, 3);
        TValue* k = &p->k[idx - 1];

        if (k->tt == LUA_TFUNCTION || k->tt == LUA_TTABLE || k->tt == LUA_TUSERDATA)
            luaL_argerror(L, 2, "cannot set a function, table, or userdata constant");

        if (ttype(v) != ttype(k))
            luaL_argerror(L, 3, "replacement must match the constant's existing type");

        setobj(L, k, v);

        // p is the container now referencing v; without this a black Proto can
        // hold a white constant and the GC frees it out from under the closure.
        luaC_barrier(L, p, v);
        return 0;
    }

    int rbx_getprotos(lua_State* L) {
        Closure* cl = vel::utils::closureOrLevel(L, 1);
        Proto* p = cl->l.p;

        lua_newtable(L);
        if (!p) return 1;

        for (int i = 0; i < p->sizep; ++i) {
            lua_rawcheckstack(L, 2);
            vel::utils::pushProtoClosure(L, cl, vel::utils::cloneProto(L, p->p[i]));
            lua_rawseti(L, -2, i + 1);
        }
        return 1;
    }

    int rbx_getproto(lua_State* L) {
        Closure* cl = vel::utils::closureOrLevel(L, 1);
        const int idx = luaL_checkinteger(L, 2);
        const bool active = luaL_optboolean(L, 3, false);

        Proto* p = cl->l.p;
        if (!p) { lua_pushnil(L); return 1; }

        if (idx < 1 || idx > p->sizep)
            luaL_argerror(L, 2, "proto index out of range");

        Proto* wanted = p->p[idx - 1];

        if (!active) {
            lua_rawcheckstack(L, 1);
            vel::utils::pushProtoClosure(L, cl, vel::utils::cloneProto(L, wanted));
            return 1;
        }

        lua_newtable(L);

        struct Ctx { lua_State* L; Proto* wanted; int n; } ctx{ L, wanted, 0 };

        {
            const vel::ScopedSetGCThreshold pauseGC{ L->global, SIZE_MAX };

            lua_rawcheckstack(L, 2);
            luaC_threadbarrier(L);

            auto visit = [](void* ud, lua_Page*, GCObject* gco) -> bool {
                auto* c = static_cast<Ctx*>(ud);
                if (!gco || gco->gch.tt != LUA_TFUNCTION) return false;
                if (isdead(c->L->global, gco)) return false;

                Closure* found = gco2cl(gco);
                if (found->isC || found->l.p != c->wanted) return false;

                setclvalue(c->L, c->L->top, found);
                incr_top(c->L);
                lua_rawseti(c->L, -2, ++c->n);
                return false;
            };

            luaM_visitgco(L, &ctx, visit);
        }

        if (ctx.n == 0) {
            const vel::ScopedSetGCThreshold pauseGC{ L->global, SIZE_MAX };

            lua_rawcheckstack(L, 2);
            luaC_threadbarrier(L);

            Closure* fresh = luaF_newLclosure(L, wanted->nups, cl->env, wanted);
            setclvalue(L, L->top, fresh);
            incr_top(L);

            for (int i = 0; i < fresh->nupvalues; ++i) {
                UpVal* uv = luaM_newgco(L, UpVal, sizeof(UpVal), L->activememcat, LUA_TUPVAL);
                luaC_init(L, uv, LUA_TUPVAL);
                uv->markedopen = 0;
                uv->v = &uv->u.value;
                setnilvalue(uv->v);
                setupvalue(L, &fresh->l.uprefs[i], uv);
            }

            lua_rawseti(L, -2, 1);
        }

        return 1;
    }

    const TValue* upvalValue(Closure* cl, int i) {
        if (cl->isC) return &cl->c.upvals[i];
        TValue* r = &cl->l.uprefs[i];
        return ttisupval(r) ? upvalue(r)->v : r;
    }

    int rbx_getupvalues(lua_State* L) {
        Closure* cl = vel::utils::closureOrLevel(L, 1);

        lua_newtable(L);

        for (int i = 0; i < cl->nupvalues; ++i) {
            lua_rawcheckstack(L, 2);
            vel::utils::pushRaw(L, upvalValue(cl, i));
            lua_rawseti(L, -2, i + 1);
        }
        return 1;
    }

    int rbx_getupvalue(lua_State* L) {
        Closure* cl = vel::utils::closureOrLevel(L, 1);
        const int idx = luaL_checkinteger(L, 2);

        if (idx < 1 || idx > cl->nupvalues)
            luaL_argerror(L, 2, "upvalue index out of range");

        lua_rawcheckstack(L, 1);
        vel::utils::pushRaw(L, upvalValue(cl, idx - 1));
        return 1;
    }

    int rbx_setupvalue(lua_State* L) {
        Closure* cl = vel::utils::closureOrLevel(L, 1);
        const int idx = luaL_checkinteger(L, 2);
        luaL_checkany(L, 3);

        if (idx < 1 || idx > cl->nupvalues)
            luaL_argerror(L, 2, "upvalue index out of range");

        const TValue* v = luaA_toobject(L, 3);

        if (cl->isC) {
            TValue* slot = &cl->c.upvals[idx - 1];
            setobj(L, slot, v);
            luaC_barrier(L, cl, v);
            return 0;
        }

        TValue* slot = &cl->l.uprefs[idx - 1];
        if (ttisupval(slot)) {
            UpVal* uv = upvalue(slot);
            setobj(L, uv->v, v);
            luaC_barrier(L, uv, v);
        }
        else {
            setobj(L, slot, v);
            luaC_barrier(L, cl, v);
        }
        return 0;
    }

    int rbx_getstack(lua_State* L) {
        const int level = luaL_checkinteger(L, 1);
        CallInfo* ci = vel::utils::frameAt(L, level, 1);

        StkId base = ci->base;
        const int count = static_cast<int>(ci->top - base);

        if (lua_type(L, 2) == LUA_TNUMBER) {
            const int idx = luaL_checkinteger(L, 2);
            if (idx < 1 || idx > count)
                luaL_argerror(L, 2, "stack index out of range");

            lua_rawcheckstack(L, 1);
            vel::utils::pushRaw(L, base + (idx - 1));
            return 1;
        }

        lua_newtable(L);
        int idx = 0;
        for (int i = 0; i < count; ++i) {
            lua_rawcheckstack(L, 2);
            vel::utils::pushRaw(L, base + i);
            lua_rawseti(L, -2, ++idx);
        }
        return 1;
    }

    int rbx_setstack(lua_State* L) {
        const int level = luaL_checkinteger(L, 1);
        const int idx = luaL_checkinteger(L, 2);
        luaL_checkany(L, 3);

        CallInfo* ci = vel::utils::frameAt(L, level, 1);

        StkId base = ci->base;
        const int count = static_cast<int>(ci->top - base);

        if (idx < 1 || idx > count)
            luaL_argerror(L, 2, "stack index out of range");

        const TValue* v = luaA_toobject(L, 3);
        StkId slot = base + (idx - 1);

        setobj(L, slot, v);

        luaC_threadbarrier(L);
        return 0;
    }

    int rbx_getinfo(lua_State* L) {
        lua_Debug ar;
        std::memset(&ar, 0, sizeof(ar));

        lua_rawcheckstack(L, 6);

        if (lua_isnumber(L, 1)) {
            const int level = lua_tointeger(L, 1);
            const int frames = static_cast<int>(L->ci - L->base_ci);

            if (level <= 0 || level >= frames)
                luaL_argerror(L, 1, "level out of range");

            if (!lua_getinfo(L, level, "fsluan", &ar))
                luaL_argerror(L, 1, "level out of range");
        }
        else if (lua_isfunction(L, 1)) {
            lua_pushvalue(L, 1);

            if (!lua_getinfo(L, -1, "sluan", &ar))
                luaL_argerror(L, 1, "could not read function info");
        }
        else {
            luaL_argerror(L, 1, "function or level expected");
        }

        const int funcIdx = lua_gettop(L);

        lua_newtable(L);

        lua_pushvalue(L, funcIdx);
        lua_setfield(L, -2, "func");

        lua_pushstring(L, ar.source ? ar.source : "");
        lua_setfield(L, -2, "source");

        lua_pushstring(L, ar.short_src ? ar.short_src : "");
        lua_setfield(L, -2, "short_src");

        lua_pushstring(L, ar.what ? ar.what : "");
        lua_setfield(L, -2, "what");

        lua_pushstring(L, ar.name ? ar.name : "");
        lua_setfield(L, -2, "name");

        lua_pushinteger(L, ar.currentline);
        lua_setfield(L, -2, "currentline");

        lua_pushinteger(L, ar.linedefined);
        lua_setfield(L, -2, "linedefined");

        lua_pushinteger(L, ar.nupvals);
        lua_setfield(L, -2, "nups");

        lua_pushinteger(L, ar.nparams);
        lua_setfield(L, -2, "numparams");

        lua_pushinteger(L, ar.isvararg);
        lua_setfield(L, -2, "is_vararg");

        return 1;
    }

    int rbx_getregistry(lua_State* L) {
        lua_rawcheckstack(L, 1);
        lua_pushvalue(L, LUA_REGISTRYINDEX);
        return 1;
    }

    void registerDebug(lua_State* L) {
        lua_newtable(L);

        lua_getglobal(L, "debug");
        if (lua_istable(L, -1)) {
            lua_pushnil(L);
            while (lua_next(L, -2)) {
                if (lua_isfunction(L, -1)) {
                    lua_pushvalue(L, -2);
                    lua_pushvalue(L, -2);
                    lua_settable(L, -6);
                }
                lua_pop(L, 1);
            }
        }
        lua_pop(L, 1);

        RegisterFunctionInTable(L, rbx_getconstant,  "getconstant");
        RegisterFunctionInTable(L, rbx_getconstants, "getconstants");
        RegisterFunctionInTable(L, rbx_setconstant,  "setconstant");

        RegisterFunctionInTable(L, rbx_getproto,     "getproto");
        RegisterFunctionInTable(L, rbx_getprotos,    "getprotos");

        RegisterFunctionInTable(L, rbx_getupvalue,   "getupvalue");
        RegisterFunctionInTable(L, rbx_getupvalues,  "getupvalues");
        RegisterFunctionInTable(L, rbx_setupvalue,   "setupvalue");

        RegisterFunctionInTable(L, rbx_getstack,     "getstack");
        RegisterFunctionInTable(L, rbx_setstack,     "setstack");

        RegisterFunctionInTable(L, rbx_getinfo,      "getinfo");
        RegisterFunctionInTable(L, rbx_getregistry,  "getregistry");

        lua_setglobal(L, "debug");

        RegisterFunction(L, rbx_getconstant,  "getconstant");
        RegisterFunction(L, rbx_getconstants, "getconstants");
        RegisterFunction(L, rbx_setconstant,  "setconstant");

        RegisterFunction(L, rbx_getproto,     "getproto");
        RegisterFunction(L, rbx_getprotos,    "getprotos");

        RegisterFunction(L, rbx_getupvalue,   "getupvalue");
        RegisterFunction(L, rbx_getupvalues,  "getupvalues");
        RegisterFunction(L, rbx_setupvalue,   "setupvalue");

        RegisterFunction(L, rbx_getstack,     "getstack");
        RegisterFunction(L, rbx_setstack,     "setstack");
    }

}
