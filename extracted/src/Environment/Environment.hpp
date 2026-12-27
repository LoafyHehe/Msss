#pragma once

#include "../Roblox/Classes/Instance.hpp"

#include <atomic>
#include <cstdint>
#include <mutex>

struct lua_State;

namespace vel {

    class Environment {
    public:
        static Environment& instance();

        bool initialize(std::uint32_t waitMs = 30000);
        void shutdown();

        bool                ready()         const noexcept;
        lua_State*          L()             const noexcept;
        vel::rbx::Instance  dataModel()     const noexcept;
        vel::rbx::Instance  scriptContext() const noexcept;

    private:
        Environment() = default;
        ~Environment() = default;
        Environment(const Environment&)            = delete;
        Environment& operator=(const Environment&) = delete;

        std::mutex                  mu_;
        std::atomic<bool>           ready_{ false };
        std::atomic<std::uintptr_t> dm_{ 0 };
        std::atomic<std::uintptr_t> sc_{ 0 };
        std::atomic<lua_State*>     L_ { nullptr };
    };

}
