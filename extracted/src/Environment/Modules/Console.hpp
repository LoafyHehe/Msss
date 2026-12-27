#pragma once

struct lua_State;

namespace vel::modules::console {
    void registerConsole(lua_State* L);
    void shutdownConsole() noexcept;
}
