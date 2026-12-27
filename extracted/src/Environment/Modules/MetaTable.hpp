#pragma once

struct lua_State;

namespace vel::modules::metatable {
    void registerMetaTable(lua_State* L);
}