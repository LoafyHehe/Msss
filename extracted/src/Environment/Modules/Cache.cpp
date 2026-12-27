#include "Cache.hpp"
#include "Register.hpp"

#include "../../core/Utils.hpp"

#include "../../Roblox/Luau/VM/include/lua.h"
#include "../../Roblox/Luau/VM/include/lualib.h"

#include <Roblox/Update/Client/Addresses.h>

#include <cstdint>

namespace vel::modules::cache {

    namespace {

        void pushInstanceCacheTable(lua_State* L) {
            lua_pushlightuserdata(L,
                reinterpret_cast<void*>(vel::rbx::client::addresses::InstanceBridgePush));
            lua_gettable(L, LUA_REGISTRYINDEX);
        }

    }

    int rbx_cache_invalidate(lua_State* L) {
        lua_rawcheckstack(L, 3);
        luaL_checktype(L, 1, LUA_TUSERDATA);

        vel::utils::checkInstance(L, 1);

        const auto instance = *reinterpret_cast<std::uintptr_t*>(lua_touserdata(L, 1));
        lua_pop(L, lua_gettop(L));

        pushInstanceCacheTable(L);

        lua_pushlightuserdata(L, reinterpret_cast<void*>(instance));
        lua_pushnil(L);
        lua_settable(L, -3);
        return 0;
    }

    int rbx_cache_iscached(lua_State* L) {
        lua_rawcheckstack(L, 3);
        luaL_checktype(L, 1, LUA_TUSERDATA);

        vel::utils::checkInstance(L, 1);

        const auto instance = *reinterpret_cast<std::uintptr_t*>(lua_touserdata(L, 1));

        pushInstanceCacheTable(L);

        lua_pushlightuserdata(L, reinterpret_cast<void*>(instance));
        lua_gettable(L, -2);

        lua_pushboolean(L, !lua_isnil(L, -1));
        return 1;
    }

    int rbx_cache_replace(lua_State* L) {
        lua_rawcheckstack(L, 3);
        luaL_checktype(L, 1, LUA_TUSERDATA);
        luaL_checktype(L, 2, LUA_TUSERDATA);

        vel::utils::checkInstance(L, 1);
        vel::utils::checkInstance(L, 2);

        const auto instance = *reinterpret_cast<std::uintptr_t*>(lua_touserdata(L, 1));

        pushInstanceCacheTable(L);

        lua_pushlightuserdata(L, reinterpret_cast<void*>(instance));
        lua_pushvalue(L, 2);
        lua_settable(L, -3);
        return 0;
    }

    void registerCache(lua_State* L) {
        lua_rawcheckstack(L, 2);

        lua_newtable(L);
        RegisterFunctionInTable(L, rbx_cache_invalidate, "invalidate");
        RegisterFunctionInTable(L, rbx_cache_iscached,   "iscached");
        RegisterFunctionInTable(L, rbx_cache_replace,    "replace");
        lua_setglobal(L, "cache");
    }

}
