#pragma once

struct lua_State;

namespace vel::modules::instances {
    void registerInstances(lua_State* L);
}
