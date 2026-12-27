#pragma once

struct lua_State;

namespace vel::modules::env {
    void registerEnv(lua_State* L);
}