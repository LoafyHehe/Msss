#pragma once

struct lua_State;

namespace vel {

    bool       initBindings();
    void       resetBindings();
    void       installModules(lua_State* co);
    lua_State* executorL() noexcept;

}
