#pragma once

struct lua_State;

namespace vel::modules::signal {
    void registerSignal(lua_State* L);
    void resetSignals() noexcept;
}
