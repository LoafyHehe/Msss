#pragma once

struct lua_State;

namespace vel::modules::debuglib {
    void registerDebug(lua_State* L);
}
