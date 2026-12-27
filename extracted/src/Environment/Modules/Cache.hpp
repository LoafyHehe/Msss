#pragma once

struct lua_State;

namespace vel::modules::cache {
    void registerCache(lua_State* L);
}
