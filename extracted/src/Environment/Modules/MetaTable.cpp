#include "Env.hpp"
#include "Register.hpp"

#include <Roblox/Update/Client/Addresses.h>

#include "../Environment.hpp"
#include "../../core/Utils.hpp"

#include "../../Roblox/Luau/VM/src/lstate.h"
#include "../../Roblox/Luau/VM/src/lobject.h"
#include "../../Roblox/Luau/VM/src/lapi.h"

namespace vel::modules::metatable {
    int rbx_getrawmetatable(lua_State* L) {
        luaL_checkany(L, 1);

        if (!lua_getmetatable(L, 1)) {
            lua_pushnil(L);
        }

        return 1;
    }

    int rbx_setrawmetatable(lua_State* L) {
        luaL_checkany(L, 1);

        if (!lua_isnoneornil(L, 2))
            luaL_checktype(L, 2, LUA_TTABLE);

        lua_settop(L, 2);
        lua_setmetatable(L, 1);
        lua_pushvalue(L, 1);
        return 1;
    }

    int rbx_setreadonly(lua_State* L) {
        luaL_checktype(L, 1, LUA_TTABLE);
        luaL_checkany(L, 2);

        lua_setreadonly(L, 1, lua_toboolean(L, 2));
        return 0;
    }

    int rbx_makereadonly(lua_State* L) {
        luaL_checktype(L, 1, LUA_TTABLE);

        lua_setreadonly(L, 1, true);
        return 0;
    }

    int rbx_makewritable(lua_State* L) {
        luaL_checktype(L, 1, LUA_TTABLE);

        lua_setreadonly(L, 1, false);
        return 0;
    }

    int rbx_isreadonly(lua_State* L) {
        luaL_checktype(L, 1, LUA_TTABLE);

        lua_pushboolean(L, lua_getreadonly(L, 1));
        return 1;
    }

    int rbx_iswritable(lua_State* L) {
        luaL_checktype(L, 1, LUA_TTABLE);

        lua_pushboolean(L, !lua_getreadonly(L, 1));
        return 1;
    }

    int rbx_getnamecallmethod(lua_State* L) {
        lua_rawcheckstack(L, 1);

        const char* data = nullptr;
        std::size_t len = 0;

        if (!vel::utils::readLuaString(L->namecall, data, len)) {
            lua_pushnil(L);
            return 1;
        }

        lua_pushlstring(L, data, len);
        return 1;
    }

    int rbx_setnamecallmethod(lua_State* L) {
        luaL_checktype(L, 1, LUA_TSTRING);

        const char* data = nullptr;
        std::size_t len = 0;

        if (!vel::utils::readLuaString(L->namecall, data, len))
            return 0;

        static constexpr const char* kAnchor = "vel.namecall.anchor";

        lua_getfield(L, LUA_REGISTRYINDEX, kAnchor);
        if (!lua_istable(L, -1)) {
            lua_pop(L, 1);
            lua_createtable(L, 0, 8);
            lua_pushvalue(L, -1);
            lua_setfield(L, LUA_REGISTRYINDEX, kAnchor);
        }

        lua_pushvalue(L, 1);
        lua_pushboolean(L, 1);
        lua_rawset(L, -3);
        lua_pop(L, 1);

        L->namecall = tsvalue(luaA_toobject(L, 1));
        return 0;
    }

    void registerMetaTable(lua_State* L) {
        RegisterFunction(L, rbx_getrawmetatable, "getrawmetatable");
        RegisterFunction(L, rbx_setrawmetatable, "setrawmetatable");

        RegisterFunction(L, rbx_setreadonly, "setreadonly");

        RegisterFunction(L, rbx_makereadonly, "makereadonly");
        RegisterFunction(L, rbx_makewritable, "makewritable");

        RegisterFunction(L, rbx_isreadonly, "isreadonly");
        RegisterFunction(L, rbx_iswritable, "iswritable");

        RegisterFunction(L, rbx_getnamecallmethod, "getnamecallmethod");
        RegisterFunction(L, rbx_setnamecallmethod, "setnamecallmethod");

    }
}
