#pragma once

#include <functional>

struct lua_State;

namespace vel::yield {

    using ResumeFn  = std::function<int(lua_State*)>;
    using AsyncWork = std::function<ResumeFn()>;

    int halt(lua_State* L, AsyncWork work);

    void setYieldEnabled(bool enabled) noexcept;
    bool yieldEnabled() noexcept;

    void shutdown();
    bool alive() noexcept;

}
