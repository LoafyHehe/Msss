#include "Raknet.hpp"

#include <Windows.h>

#include <cstdlib>
#include <cstring>
#include <mutex>
#include <unordered_map>
#include <unordered_set>

#include "../../core/Log.hpp"
#include "DataModelResolver.hpp"
#include "TaskScheduler.hpp"
#include "../Classes/Instance.hpp"

#include <Roblox/Update/Client/Addresses.h>
#include <Roblox/Update/Client/Offsets.h>
#include <Roblox/Update/Client/Structs.h>

namespace vel::rbx::raknet {

    namespace {

        namespace off = vel::rbx::offsets;
        using vel::rbx::client::structs::RbxNetworkPacket;
        using vel::rbx::client::structs::RbxNetworkStream;

        using SendFn = std::uintptr_t(__fastcall*)(
            std::uintptr_t self, void* bitStream, int priority, int reliability,
            char orderingChannel, void* systemIdentifier, char broadcast,
            unsigned int forceReceiptNumber);

        using ProcessPacketFn = std::uintptr_t(__fastcall*)(
            std::uintptr_t self, std::uintptr_t out, std::uintptr_t packet,
            std::uintptr_t extra);

        std::atomic<SendFn>          g_origSend   { nullptr };
        std::atomic<ProcessPacketFn> g_origProcess{ nullptr };

        std::mutex                                     g_pendingMu;
        std::vector<PendingSend>                       g_pending;

        std::mutex                                     g_ruleMu;
        std::unordered_map<std::uint8_t, PatchRule>    g_rules;

        std::mutex                                     g_blockMu;
        std::unordered_set<std::uint8_t>               g_blocked;

        std::atomic<bool> g_desync{ false };

        Stats g_stats;

        constexpr std::uint8_t kPhysicsPacketId = 0xA1;
        constexpr std::size_t  kVftableSlots    = 250;

        bool sehRead(std::uintptr_t at, std::uintptr_t& out) noexcept {
            __try { out = *reinterpret_cast<const std::uintptr_t*>(at); return true; }
            __except (EXCEPTION_EXECUTE_HANDLER) { out = 0; return false; }
        }

        bool sehCopy(void* dst, const void* src, std::size_t n) noexcept {
            __try { std::memcpy(dst, src, n); return true; }
            __except (EXCEPTION_EXECUTE_HANDLER) { return false; }
        }

        struct StreamHead {
            std::uint8_t* data      = nullptr;
            std::uint32_t used      = 0;
            std::uint32_t allocated = 0;
            std::uint8_t  owned     = 0;
        };

        bool sehLoadHead(RbxNetworkStream* s, StreamHead& out) noexcept {
            __try {
                out.data      = s->data;
                out.used      = s->bytesUsed;
                out.allocated = s->bytesAllocated;
                out.owned     = s->ownedData;
                return true;
            }
            __except (EXCEPTION_EXECUTE_HANDLER) { return false; }
        }

        bool sehSwapHead(RbxNetworkStream* s, std::uint8_t* data, std::uint32_t len) noexcept {
            __try {
                s->data           = data;
                s->bytesUsed      = len;
                s->bytesAllocated = len;
                s->ownedData      = 0;
                return true;
            }
            __except (EXCEPTION_EXECUTE_HANDLER) { return false; }
        }

        void sehRestoreHead(RbxNetworkStream* s, const StreamHead& h) noexcept {
            __try {
                s->data           = h.data;
                s->bytesUsed      = h.used;
                s->bytesAllocated = h.allocated;
                s->ownedData      = h.owned;
            }
            __except (EXCEPTION_EXECUTE_HANDLER) {}
        }

        bool sehReplaceBuffer(RbxNetworkStream* s, const std::uint8_t* bytes,
                              std::size_t len) noexcept {
            __try {
                if (len <= s->bytesAllocated && s->data) {
                    if (len) std::memcpy(s->data, bytes, len);
                    s->bytesUsed = static_cast<std::uint32_t>(len);
                    return true;
                }

                if (s->ownedData && s->data) std::free(s->data);

                auto* buf = static_cast<std::uint8_t*>(std::malloc(len ? len : 1));
                if (!buf) return false;
                if (len) std::memcpy(buf, bytes, len);

                s->data           = buf;
                s->bytesUsed      = static_cast<std::uint32_t>(len);
                s->bytesAllocated = static_cast<std::uint32_t>(len ? len : 1);
                s->ownedData      = 1;
                return true;
            }
            __except (EXCEPTION_EXECUTE_HANDLER) { return false; }
        }

        bool sehReadPacket(RbxNetworkPacket* pkt, std::uint8_t*& data, std::uint64_t& len) noexcept {
            __try {
                data = pkt->data;
                len  = pkt->length;
                return true;
            }
            __except (EXCEPTION_EXECUTE_HANDLER) { data = nullptr; len = 0; return false; }
        }

        RbxNetworkStream* streamOf(void* bitStream) noexcept {
            if (!bitStream) return nullptr;
            std::uintptr_t inner = 0;
            if (!sehRead(reinterpret_cast<std::uintptr_t>(bitStream), inner)) return nullptr;
            return reinterpret_cast<RbxNetworkStream*>(inner);
        }

        bool blockedId(std::uint8_t id) {
            std::lock_guard<std::mutex> lk(g_blockMu);
            return g_blocked.find(id) != g_blocked.end();
        }

        bool ruleFor(std::uint8_t id, PatchRule& out) {
            std::lock_guard<std::mutex> lk(g_ruleMu);
            auto it = g_rules.find(id);
            if (it == g_rules.end() || !it->second.enabled) return false;
            out = it->second;
            return true;
        }

        bool applyRule(std::vector<std::uint8_t>& bytes, const PatchRule& rule) {
            if (bytes.size() <= 1) return false;

            int start = rule.start < 0 ? 0 : rule.start;
            int stop  = rule.stop < start ? start : rule.stop;

            const int maxPost = static_cast<int>(bytes.size() - 1);
            if (stop > maxPost) stop = maxPost;

            bool changed = false;
            for (int i = start; i < stop; ++i) {
                std::uint8_t& slot = bytes[static_cast<std::size_t>(i) + 1];
                if (slot != rule.value) { slot = rule.value; changed = true; }
            }
            return changed;
        }

        bool capture(LivePacket& p, const std::uint8_t* src, std::size_t len, Direction dir) {
            const std::size_t take = len < kMaxCaptureBytes ? len : kMaxCaptureBytes;

            p.originalSize = static_cast<std::uint32_t>(len);
            p.direction    = dir;
            p.sequence     = g_stats.sequence.fetch_add(1, std::memory_order_relaxed) + 1;
            p.timestampMs  = static_cast<std::uint64_t>(GetTickCount64());

            if (!src || !take) { p.data.clear(); return len == 0; }

            p.data.resize(take);
            if (!sehCopy(p.data.data(), src, take)) {
                p.data.clear();
                g_stats.dropped.fetch_add(1, std::memory_order_relaxed);
                return false;
            }

            g_stats.captured.fetch_add(1, std::memory_order_relaxed);
            return true;
        }

        void drainPending(std::uintptr_t self, void* bitStream, RbxNetworkStream* stream,
                          void* systemIdentifier, char broadcast, unsigned int forceReceipt) {
            std::vector<PendingSend> pending;
            {
                std::lock_guard<std::mutex> lk(g_pendingMu);
                if (g_pending.empty()) return;
                pending.swap(g_pending);
            }

            SendFn orig = g_origSend.load(std::memory_order_acquire);
            if (!orig) return;

            for (auto& entry : pending) {
                StreamHead saved;
                if (!sehLoadHead(stream, saved)) continue;

                if (!sehSwapHead(stream, entry.data.data(),
                                 static_cast<std::uint32_t>(entry.data.size()))) {
                    continue;
                }

                orig(self, bitStream, entry.priority, entry.reliability,
                     static_cast<char>(entry.orderingChannel), systemIdentifier,
                     broadcast, forceReceipt);

                sehRestoreHead(stream, saved);
            }
        }

        std::uintptr_t __fastcall sendHook(std::uintptr_t self, void* bitStream,
                                           int priority, int reliability,
                                           char orderingChannel, void* systemIdentifier,
                                           char broadcast, unsigned int forceReceipt) {
            SendFn orig = g_origSend.load(std::memory_order_acquire);

            RbxNetworkStream* stream = streamOf(bitStream);

            StreamHead head;
            if (stream) sehLoadHead(stream, head);

            if (stream) {
                drainPending(self, bitStream, stream, systemIdentifier, broadcast, forceReceipt);
                sehLoadHead(stream, head);
            }

            std::uint8_t id = 0;
            if (head.data && head.used) {
                std::uintptr_t first = 0;
                if (sehRead(reinterpret_cast<std::uintptr_t>(head.data), first))
                    id = static_cast<std::uint8_t>(first & 0xFF);
            }

            if (head.data && head.used &&
                (blockedId(id) ||
                 (g_desync.load(std::memory_order_relaxed) && id == kPhysicsPacketId))) {
                g_stats.blockedPackets.fetch_add(1, std::memory_order_relaxed);
                return 0;
            }

            PatchRule rule;
            if (head.data && head.used > 1 && ruleFor(id, rule)) {
                std::vector<std::uint8_t> tmp(head.used);
                if (sehCopy(tmp.data(), head.data, head.used) && applyRule(tmp, rule)) {
                    if (sehReplaceBuffer(stream, tmp.data(), tmp.size())) {
                        g_stats.mutatedPackets.fetch_add(1, std::memory_order_relaxed);
                        sehLoadHead(stream, head);
                    }
                }
            }

            if (!orig) return 0;

            if (!hasSendHooks()) {
                return orig(self, bitStream, priority, reliability, orderingChannel,
                            systemIdentifier, broadcast, forceReceipt);
            }

            if (!vel::rbx::TaskScheduler::instance().onGameThread()) {
                g_stats.skippedOffThread.fetch_add(1, std::memory_order_relaxed);
                return orig(self, bitStream, priority, reliability, orderingChannel,
                            systemIdentifier, broadcast, forceReceipt);
            }

            LivePacket packet;
            packet.priority        = priority;
            packet.reliability     = reliability;
            packet.orderingChannel = static_cast<int>(orderingChannel);
            capture(packet, head.data, head.used, Direction::Outgoing);

            g_stats.dispatched.fetch_add(1, std::memory_order_relaxed);
            dispatchSend(&packet);

            if (packet.blocked) {
                g_stats.blockedPackets.fetch_add(1, std::memory_order_relaxed);
                return 0;
            }

            if (packet.dataReplaced && stream) {
                if (!sehReplaceBuffer(stream, packet.replacementData.data(),
                                      packet.replacementData.size())) {
                    return 0;
                }
                g_stats.mutatedPackets.fetch_add(1, std::memory_order_relaxed);
            }

            return orig(self, bitStream, priority, reliability, orderingChannel,
                        systemIdentifier, broadcast, forceReceipt);
        }

        std::uintptr_t __fastcall processHook(std::uintptr_t self, std::uintptr_t out,
                                              std::uintptr_t packet, std::uintptr_t extra) {
            ProcessPacketFn orig = g_origProcess.load(std::memory_order_acquire);
            if (!orig) return 0;

            if (!packet || !hasReceiveHook())
                return orig(self, out, packet, extra);

            if (!vel::rbx::TaskScheduler::instance().onGameThread()) {
                g_stats.skippedOffThread.fetch_add(1, std::memory_order_relaxed);
                return orig(self, out, packet, extra);
            }

            std::uint8_t* data = nullptr;
            std::uint64_t len  = 0;
            sehReadPacket(reinterpret_cast<RbxNetworkPacket*>(packet), data, len);

            if (!data || !len) return orig(self, out, packet, extra);

            LivePacket p;
            capture(p, data, static_cast<std::size_t>(len), Direction::Incoming);

            g_stats.dispatched.fetch_add(1, std::memory_order_relaxed);
            dispatchReceive(&p);

            return orig(self, out, packet, extra);
        }

        std::uintptr_t* cloneVftable(std::uintptr_t* src, std::size_t slots) {
            auto* copy = new (std::nothrow) std::uintptr_t[slots];
            if (!copy) return nullptr;
            if (!sehCopy(copy, src, slots * sizeof(std::uintptr_t))) {
                delete[] copy;
                return nullptr;
            }
            return copy;
        }

        bool objectHasVftable(std::uintptr_t object, std::uintptr_t vftable) noexcept {
            std::uintptr_t got = 0;
            return sehRead(object, got) && got == vftable;
        }

        std::uintptr_t findRakPeer(std::uintptr_t job) {
            constexpr std::size_t kJobScanBytes   = 0x400;
            constexpr std::size_t kInnerScanBytes = 0x200;

            const auto wanted = vel::rbx::client::addresses::RakPeerVftable;

            for (std::size_t o = 0; o < kJobScanBytes; o += sizeof(std::uintptr_t)) {
                std::uintptr_t member = 0;
                if (!sehRead(job + o, member) || member < 0x10000) continue;

                if (objectHasVftable(member, wanted)) return member;

                for (std::size_t i = 0; i < kInnerScanBytes; i += sizeof(std::uintptr_t)) {
                    std::uintptr_t inner = 0;
                    if (!sehRead(member + i, inner) || inner < 0x10000) continue;
                    if (objectHasVftable(inner, wanted)) return inner;
                }
            }
            return 0;
        }

        bool hookClientReplicator() {
            const auto dm = vel::rbx::DataModelResolver::instance().current();
            if (!dm) { VEL_LOG("[raknet] no DataModel"); return false; }

            const auto networkClient = dm.findFirstChildOfClass("NetworkClient");
            if (!networkClient) { VEL_LOG("[raknet] NetworkClient not present yet"); return false; }

            const auto replicator = networkClient.findFirstChildOfClass("ClientReplicator");
            if (!replicator) { VEL_LOG("[raknet] ClientReplicator not present yet"); return false; }

            const auto self = replicator.raw();

            std::uintptr_t vft = 0;
            if (!sehRead(self, vft) || !vft) {
                VEL_LOG("[raknet] ClientReplicator vftable unreadable");
                return false;
            }

            if (vft != vel::rbx::client::addresses::ClientReplicatorVftable) {
                VEL_LOG("[raknet] ClientReplicator vftable mismatch: got=%p want=%p (offsets stale?)",
                    (void*)vft, (void*)vel::rbx::client::addresses::ClientReplicatorVftable);
                return false;
            }

            auto* copy = cloneVftable(reinterpret_cast<std::uintptr_t*>(vft),
                                      kVftableSlots);
            if (!copy) return false;

            const auto slot = off::ClientReplicator::ProcessPacketSlot;

            g_origProcess.store(reinterpret_cast<ProcessPacketFn>(copy[slot]),
                                std::memory_order_release);
            copy[slot] = reinterpret_cast<std::uintptr_t>(&processHook);

            *reinterpret_cast<std::uintptr_t**>(self) = copy;

            VEL_LOG("[raknet] ClientReplicator hooked  obj=%p origVft=%p newVft=%p slot=0x%zX orig=%p",
                (void*)self, (void*)vft, (void*)copy, slot,
                (void*)g_origProcess.load(std::memory_order_relaxed));
            return true;
        }

        bool hookRakPeer() {
            void* job = vel::rbx::TaskScheduler::instance().findJob("Net PacketReceive");
            if (!job) { VEL_LOG("[raknet] Net PacketReceive job not found"); return false; }

            const auto peer = findRakPeer(reinterpret_cast<std::uintptr_t>(job));
            if (!peer) {
                VEL_LOG("[raknet] RakPeer not found under Net PacketReceive job=%p (vft=%p)",
                    job, (void*)vel::rbx::client::addresses::RakPeerVftable);
                return false;
            }

            std::uintptr_t vft = 0;
            if (!sehRead(peer, vft) || !vft) {
                VEL_LOG("[raknet] RakPeer vftable unreadable");
                return false;
            }

            auto* copy = cloneVftable(reinterpret_cast<std::uintptr_t*>(vft),
                                      kVftableSlots);
            if (!copy) return false;

            const auto slot = off::RakPeer::SendSlot;

            g_origSend.store(reinterpret_cast<SendFn>(copy[slot]), std::memory_order_release);
            copy[slot] = reinterpret_cast<std::uintptr_t>(&sendHook);

            *reinterpret_cast<std::uintptr_t**>(peer) = copy;

            VEL_LOG("[raknet] RakPeer hooked  peer=%p origVft=%p newVft=%p slot=%zu orig=%p",
                (void*)peer, (void*)vft, (void*)copy, slot,
                (void*)g_origSend.load(std::memory_order_relaxed));
            return true;
        }

    }

    Stats& stats() noexcept { return g_stats; }

    bool installed() noexcept {
        return g_origSend.load(std::memory_order_acquire) != nullptr
            && g_origProcess.load(std::memory_order_acquire) != nullptr;
    }

    bool install() {
        if (installed()) return true;

        if (!g_origProcess.load(std::memory_order_acquire)) hookClientReplicator();
        if (!g_origSend.load(std::memory_order_acquire))    hookRakPeer();

        const bool recv = g_origProcess.load(std::memory_order_acquire) != nullptr;
        const bool send = g_origSend.load(std::memory_order_acquire) != nullptr;

        VEL_LOG("[raknet] install: send=%s receive=%s%s",
            send ? "ok" : "FAILED",
            recv ? "ok" : "FAILED",
            (send && recv) ? "" : "  (will retry on first raknet call)");

        return installed();
    }

    void queueSend(PendingSend entry) {
        std::lock_guard<std::mutex> lk(g_pendingMu);
        g_pending.push_back(std::move(entry));
    }

    bool sendReady() noexcept {
        return g_origSend.load(std::memory_order_acquire) != nullptr;
    }

    void setDesync(bool on) noexcept { g_desync.store(on, std::memory_order_relaxed); }
    bool desync() noexcept           { return g_desync.load(std::memory_order_relaxed); }

    void setRule(std::uint8_t id, const PatchRule& rule) {
        std::lock_guard<std::mutex> lk(g_ruleMu);
        g_rules[id] = rule;
    }

    void toggleRule(std::uint8_t id, bool enabled) {
        std::lock_guard<std::mutex> lk(g_ruleMu);
        auto it = g_rules.find(id);
        if (it != g_rules.end()) it->second.enabled = enabled;
    }

    void removeRule(std::uint8_t id) {
        std::lock_guard<std::mutex> lk(g_ruleMu);
        g_rules.erase(id);
    }

    std::vector<std::pair<std::uint8_t, PatchRule>> rules() {
        std::lock_guard<std::mutex> lk(g_ruleMu);
        return { g_rules.begin(), g_rules.end() };
    }

    void setBlocked(std::uint8_t id, bool blocked) {
        std::lock_guard<std::mutex> lk(g_blockMu);
        if (blocked) g_blocked.insert(id);
        else         g_blocked.erase(id);
    }

    std::vector<std::uint8_t> blockedIds() {
        std::lock_guard<std::mutex> lk(g_blockMu);
        return { g_blocked.begin(), g_blocked.end() };
    }

    void clearState() {
        { std::lock_guard<std::mutex> lk(g_ruleMu);    g_rules.clear();   }
        { std::lock_guard<std::mutex> lk(g_blockMu);   g_blocked.clear(); }
        { std::lock_guard<std::mutex> lk(g_pendingMu); g_pending.clear(); }

        g_desync.store(false, std::memory_order_relaxed);
        g_stats.blockedPackets.store(0, std::memory_order_relaxed);
        g_stats.mutatedPackets.store(0, std::memory_order_relaxed);
        g_stats.dropped.store(0, std::memory_order_relaxed);
    }

    void resetForTeleport() {
        clearState();

        g_origSend.store(nullptr, std::memory_order_release);
        g_origProcess.store(nullptr, std::memory_order_release);

        g_stats.captured.store(0, std::memory_order_relaxed);
        g_stats.dispatched.store(0, std::memory_order_relaxed);
        g_stats.sequence.store(0, std::memory_order_relaxed);
        g_stats.skippedOffThread.store(0, std::memory_order_relaxed);
    }

}
