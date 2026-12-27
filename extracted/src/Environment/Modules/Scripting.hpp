#pragma once

#include <cstddef>

struct lua_State;

namespace vel::modules::scripting {

    void registerScripting(lua_State* L);

    int loadStringOnto(lua_State* L,
                       const char* src, std::size_t srcLen,
                       const char* chunkName);

}
