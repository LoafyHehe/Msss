#pragma once

#include <atomic>
#include <cstdint>
#include <utility>
#include <vector>

namespace vel::rbx::raknet {

    inline constexpr std::size_t kMaxCaptureBytes = 4096;

    enum class Direction : std::uint8_t { Outgoing = 0, Incoming = 1 };

    struct LivePacket {
        static constexpr std::uint64_t kMagic = 0x52414B4E45542121ull;

        std::uint64_t magic = kMagic;

        std::vector<std::uint8_t> data;
        std::uint32_t originalSize = 0;

        int priority        = 0;
        int reliability     = 0;
        int orderingChannel = 0;

        Direction     direction   = Direction::Outgoing;
        std::uint64_t sequence    = 0;
        std::uint64_t timestampMs = 0;

        bool blocked      = false;
        bool dataReplaced = false;
        std::vector<std::uint8_t> replacementData;

        ~LivePacket() { magic = 0; }
    };

    struct PendingSend {
        std::vector<std::uint8_t> data;
        int priority        = 0;
        int reliability     = 0;
        int orderingChannel = 0;
    };

    struct PatchRule {
        std::uint8_t value   = 0;
        int          start   = 0;
        int          stop    = 5;
        bool         enabled = true;
    };

    struct Stats {
        std::atomic<std::uint64_t> captured        { 0 };
        std::atomic<std::uint64_t> dispatched      { 0 };
        std::atomic<std::uint64_t> dropped         { 0 };
        std::atomic<std::uint64_t> blockedPackets  { 0 };
        std::atomic<std::uint64_t> mutatedPackets  { 0 };
        std::atomic<std::uint64_t> sequence        { 0 };
        std::atomic<std::uint64_t> skippedOffThread{ 0 };
    };

    Stats& stats() noexcept;

    bool install();
    bool installed() noexcept;

    void clearState();
    void resetForTeleport();

    void queueSend(PendingSend entry);
    bool sendReady() noexcept;

    void setDesync(bool on) noexcept;
    bool desync() noexcept;

    void setRule(std::uint8_t id, const PatchRule& rule);
    void toggleRule(std::uint8_t id, bool enabled);
    void removeRule(std::uint8_t id);
    std::vector<std::pair<std::uint8_t, PatchRule>> rules();

    void setBlocked(std::uint8_t id, bool blocked);
    std::vector<std::uint8_t> blockedIds();

    bool hasSendHooks();
    bool hasReceiveHook();
    void dispatchSend(LivePacket* packet);
    void dispatchReceive(LivePacket* packet);

}
