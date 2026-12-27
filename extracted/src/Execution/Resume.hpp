#pragma once

#include <cstdint>
#include <string_view>

struct lua_State;

namespace vel::execution::resume {

    enum class Outcome : int {
        Unavailable = -1,
        Finished    = 0,
        Yielded     = 1,
        Errored     = 2,
    };

    std::uintptr_t contextOf(lua_State* L) noexcept;

    Outcome thread(lua_State* T, int nargs);
    Outcome threadError(lua_State* T, std::string_view message);

}
