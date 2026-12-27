#pragma once

struct lua_State;

namespace vel::modules::actor {
    void registerActor(lua_State* L);
    void resetActors() noexcept;
}
