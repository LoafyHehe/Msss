#pragma once

struct lua_State;

namespace vel::modules::reflection {
    void registerReflection(lua_State* L);
    void resetScriptable() noexcept;
}
