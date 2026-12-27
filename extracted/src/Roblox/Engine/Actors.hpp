#pragma once

#include <cstdint>
#include <vector>

struct lua_State;

namespace vel::rbx::client::structs { struct RbxExtraSpace; }

namespace vel::rbx::actors {

    struct ThreadInfo {
        lua_State*                      thread    = nullptr;
        client::structs::RbxExtraSpace* space     = nullptr;
        std::uintptr_t                  actorWeak = 0;
        std::uintptr_t                  actorPx   = 0;
        bool                            isActorVm = false;
    };

    std::vector<ThreadInfo> enumerate(lua_State* L);

    lua_State* threadForActor(lua_State* L, std::uintptr_t actorPx);

    bool inParallel(lua_State* L) noexcept;

    void resetCache() noexcept;

}
