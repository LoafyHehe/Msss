#pragma once

#include <cstdint>

namespace vel::rbx::teleport {

    using EventHook_t = std::uintptr_t(__fastcall*)(void* self, void* unk0, void* unk1, void* eventData);

    bool start();
    void shutdown();

    std::uint64_t currentGeneration() noexcept;

}
