#pragma once

struct lua_State;

namespace vel::modules::misc {
    void registerMisc(lua_State* L);
    void drainTeleportQueue();
}