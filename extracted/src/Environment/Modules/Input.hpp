#pragma once

struct lua_State;

namespace vel::modules::input {
    void registerInput(lua_State* L);
}
