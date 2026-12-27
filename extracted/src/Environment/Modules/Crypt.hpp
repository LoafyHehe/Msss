#pragma once

struct lua_State;

namespace vel::modules::crypt {
    void registerCrypt(lua_State* L);
}
