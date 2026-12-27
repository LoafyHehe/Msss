#pragma once

struct lua_State;

namespace vel::modules::websocket {
    void registerWebSocket(lua_State* L);
    void resetWebSockets() noexcept;
}
