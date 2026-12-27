#pragma once

#include "../Roblox/Luau/VM/src/lstate.h"

namespace vel {

    class ScopedSetGCThreshold {
    public:
        ScopedSetGCThreshold(global_State* global, size_t newThreshold) noexcept
            : global{global}
        {
            originalThreshold = global->GCthreshold;
            global->GCthreshold = newThreshold;
        }

        ScopedSetGCThreshold(const ScopedSetGCThreshold&) = delete;
        ScopedSetGCThreshold(ScopedSetGCThreshold&&) = delete;

        ScopedSetGCThreshold& operator=(const ScopedSetGCThreshold&) = delete;
        ScopedSetGCThreshold& operator=(ScopedSetGCThreshold&&) = delete;

        ~ScopedSetGCThreshold() noexcept
        {
            global->GCthreshold = originalThreshold;
        }

    private:
        global_State* global = nullptr;
        size_t originalThreshold = 0;
    };

}
