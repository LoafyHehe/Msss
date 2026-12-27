#include "Env.hpp"
#include "Register.hpp"

#include <Roblox/Update/Client/Addresses.h>

#include "../Environment.hpp"
#include "../../core/ScopedGc.hpp"

#include "../../Roblox/Luau/VM/src/lstate.h"
#include "../../Roblox/Luau/VM/src/lobject.h"
#include "../../Roblox/Luau/VM/src/lgc.h"
#include "../../Roblox/Luau/VM/src/lmem.h"
#include "../../Roblox/Luau/VM/src/ldo.h"
#include "../../Roblox/Luau/VM/src/ltable.h"
#include "../../Roblox/Luau/VM/src/lapi.h"

namespace vel::modules::env {

    int rbx_getrenv(lua_State* L) {
        const auto main_thread = lua_mainthread(L);

        TValue key;
        setpvalue(&key, main_thread->gt, 0);

        if (const auto saved_renv = luaH_get(hvalue(registry(main_thread)), &key); saved_renv != luaO_nilobject)
        {
            luaA_pushvalue(L, saved_renv);
        }
        else
        {
            const auto clone = luaH_clone(main_thread, main_thread->gt);

            TValue v;
            sethvalue(main_thread, &v, clone);

            const auto reg = hvalue(registry(L));
            const auto slot = luaH_newkey(L, reg, &key);
            setobj2t(L, slot, &v);
            luaC_barriert(L, reg, &v);

            luaA_pushvalue(L, &v);
        }

        lua_rawgeti(L, LUA_REGISTRYINDEX, 2);
        lua_setfield(L, -2, "_G");
        lua_rawgeti(L, LUA_REGISTRYINDEX, 4);
        lua_setfield(L, -2, "shared");

        return 1;


        //lua_State* mainL = vel::Environment::instance().L();
        //if (!mainL || !mainL->gt) {
        //    lua_pushnil(L);
        //    return 1;
        //}

        //lua_rawcheckstack(L, 2);
        //luaC_threadbarrier(L);
        //sethvalue(L, L->top, mainL->gt);
        //incr_top(L);

        //lua_rawgeti(L, LUA_REGISTRYINDEX, 2);
        //if (lua_istable(L, -1)) {
        //    lua_setfield(L, -2, "_G");
        //} else {
        //    lua_pop(L, 1);
        //}

        //lua_rawgeti(L, LUA_REGISTRYINDEX, 4);
        //if (lua_istable(L, -1)) {
        //    lua_setfield(L, -2, "shared");
        //} else {
        //    lua_pop(L, 1);
        //}
        //return 1;
    }

    int rbx_getgenv(lua_State* L) {
        lua_rawcheckstack(L, 1);
        lua_pushvalue(L, LUA_ENVIRONINDEX);
        if (!lua_istable(L, -1)) {
            lua_pop(L, 1);
            lua_pushnil(L);
        }
        return 1;
    }

    int rbx_getreg(lua_State* L) {
        lua_rawcheckstack(L, 1);
        lua_pushvalue(L, LUA_REGISTRYINDEX);
        if (!lua_istable(L, -1)) {
            lua_pop(L, 1);
            lua_pushnil(L);
        }
        return 1;
    }

    void registerEnv(lua_State* L) {
        RegisterFunction(L, vel::modules::env::rbx_getgenv, "getgenv");
        RegisterFunction(L, vel::modules::env::rbx_getrenv, "getrenv");
        RegisterFunction(L, vel::modules::env::rbx_getreg,   "getreg");

        lua_newtable(L);
        lua_setglobal(L, "_G");

        lua_newtable(L);
        lua_setglobal(L, "shared");
    }
}
