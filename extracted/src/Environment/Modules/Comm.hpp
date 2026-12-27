#pragma once

struct lua_State;

namespace vel::modules::comm {
    void registerComm(lua_State* L);
    void resetComm() noexcept;
}
