#pragma once

struct lua_State;

namespace vel::modules::drawing {
    void registerDrawing(lua_State* L);
    void resetDrawing() noexcept;
}
