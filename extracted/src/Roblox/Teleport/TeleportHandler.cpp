#include "TeleportHandler.hpp"

#include "../../core/Log.hpp"
#include "../../Environment/Bindings.hpp"
#include "../../Environment/Environment.hpp"
#include "../../Environment/Hooks.hpp"
#include "../../Environment/Modules/Closure.hpp"
#include "../../Environment/Modules/Reflection.hpp"
#include "../../Environment/Modules/Drawing.hpp"
#include "../../Environment/Modules/Misc.hpp"
#include "../../Environment/Modules/Actor.hpp"
#include "../../Environment/Modules/Comm.hpp"
#include "../../Environment/Modules/Signal.hpp"
#include "../../Environment/Modules/WebSocket.hpp"
#include "../Classes/Instance.hpp"
#include "../Engine/DataModelResolver.hpp"
#include "../Engine/Raknet.hpp"
#include "../Engine/TaskScheduler.hpp"

#include <Roblox/Update/Client/Definitions.h>
#include <Roblox/Update/Client/Offsets.h>
#include <Threading/pool.hpp>

#include <Windows.h>
#include <atomic>
#include <chrono>
#include <cstring>
#include <mutex>
#include <string>

extern threading::ThreadPool threadPool;

namespace vel::rbx::teleport {

    namespace {

        constexpr std::size_t kVftSlots = 0x300;

        EventHook_t     g_origEventHook = nullptr;
        std::uintptr_t* g_vftHolder     = nullptr;
        std::uintptr_t* g_origVft       = nullptr;
        std::uintptr_t* g_newVft        = nullptr;
        std::atomic<bool> g_started{ false };

        // ── raw pointer safety ─────────────────────────────────────────────

        bool isReadable(const void* p, std::size_t n) noexcept {
            if (!p) return false;
            const auto addr = reinterpret_cast<std::uintptr_t>(p);
            if (addr < 0x10000 || addr >= 0x00007FFFFFFFFFFFull) return false;
            MEMORY_BASIC_INFORMATION mbi{};
            if (!VirtualQuery(p, &mbi, sizeof(mbi))) return false;
            if (mbi.State != MEM_COMMIT) return false;
            if (mbi.Protect & (PAGE_NOACCESS | PAGE_GUARD)) return false;
            const auto end = reinterpret_cast<std::uintptr_t>(mbi.BaseAddress) + mbi.RegionSize;
            return (addr + n) <= end;
        }

        // ── Roblox runtime dict/string decoders (from V2) ─────────────────

        constexpr std::uint16_t kRtTag_KindMask = 0x000F;
        constexpr std::uint16_t kRtKind_Dict    = 3;
        constexpr std::uint16_t kRtTag_String   = 0x0400;
        constexpr std::uint16_t kRtTag_SBO      = 0x1000;

        bool rtSlotReadString(const void* slot, const char*& outData, std::size_t& outLen) noexcept {
            if (!isReadable(slot, 0x10)) return false;
            const auto* s   = static_cast<const std::uint8_t*>(slot);
            const auto  tag = *reinterpret_cast<const std::uint16_t*>(s + 0x0E);
            if (!(tag & kRtTag_String)) return false;

            if (tag & kRtTag_SBO) {
                const std::int8_t remaining = *reinterpret_cast<const std::int8_t*>(s + 13);
                if (remaining < 0 || remaining > 13) return false;
                outData = reinterpret_cast<const char*>(s);
                outLen  = static_cast<std::size_t>(13 - remaining);
                return true;
            }

            const auto packed = *reinterpret_cast<const std::uint64_t*>(s + 8);
            const auto* ptr   = reinterpret_cast<const char*>(packed & 0xFFFFFFFFFFFFULL);
            if (!isReadable(ptr, 1)) return false;
            const auto len = *reinterpret_cast<const std::uint32_t*>(s);
            if (len > 0x10000 || !isReadable(ptr, len)) return false;
            outData = ptr;
            outLen  = len;
            return true;
        }

        bool rtDictFind(const void* dictSlot, const char* key, std::size_t keyLen,
                        const void*& outValueSlot) noexcept {
            if (!isReadable(dictSlot, 0x10)) return false;
            const auto* d   = static_cast<const std::uint8_t*>(dictSlot);
            const auto  tag = *reinterpret_cast<const std::uint16_t*>(d + 0x0E);
            if ((tag & kRtTag_KindMask) != kRtKind_Dict) return false;

            const auto count = *reinterpret_cast<const std::uint32_t*>(d);
            if (count == 0 || count > 0x1000) return false;

            const auto packed  = *reinterpret_cast<const std::uint64_t*>(d + 8);
            const auto* entries = reinterpret_cast<const std::uint8_t*>(packed & 0xFFFFFFFFFFFFULL);
            if (!isReadable(entries, static_cast<std::size_t>(count) * 32)) return false;

            for (std::uint32_t i = 0; i < count; ++i) {
                const auto* entry = entries + i * 32;
                const char* k     = nullptr;
                std::size_t klen  = 0;
                if (!rtSlotReadString(entry, k, klen)) continue;
                if (klen == keyLen && std::memcmp(k, key, keyLen) == 0) {
                    outValueSlot = entry + 16;
                    return true;
                }
            }
            return false;
        }

        const void* rtDocInnerSlot(const void* doc) noexcept {
            if (!isReadable(doc, 0x10)) return nullptr;
            const auto* d = static_cast<const std::uint8_t*>(doc);
            if (d[8] != 0) return nullptr;
            void* inner = *reinterpret_cast<void* const*>(d);
            if (!isReadable(inner, 0x10)) return nullptr;
            return inner;
        }

        bool tryExtractFromDict(const void* candidate, std::string& out) noexcept {
            const void* valueSlot = nullptr;

            __try {
                if (rtDictFind(candidate, "eventName", 9, valueSlot)) {
                    const char* s    = nullptr;
                    std::size_t slen = 0;
                    if (rtSlotReadString(valueSlot, s, slen)
                        && slen > 0 && slen <= 0x1000) {
                        out.assign(s, slen);
                        return true;
                    }
                }
            }
            __except (EXCEPTION_EXECUTE_HANDLER) {}

            __try {
                const void* inner = rtDocInnerSlot(candidate);
                if (inner && rtDictFind(inner, "eventName", 9, valueSlot)) {
                    const char* s    = nullptr;
                    std::size_t slen = 0;
                    if (rtSlotReadString(valueSlot, s, slen)
                        && slen > 0 && slen <= 0x1000) {
                        out.assign(s, slen);
                        return true;
                    }
                }
            }
            __except (EXCEPTION_EXECUTE_HANDLER) {}

            return false;
        }

        bool extractEventName(void* eventData, std::string& out) noexcept {
            if (!eventData) return false;
            if (!isReadable(eventData, 0x10)) return false;

            if (tryExtractFromDict(eventData, out)) return true;

            void* deref1 = nullptr;
            __try { deref1 = *reinterpret_cast<void**>(eventData); }
            __except (EXCEPTION_EXECUTE_HANDLER) { return false; }
            if (deref1 && tryExtractFromDict(deref1, out)) return true;

            void* deref2 = nullptr;
            __try {
                if (isReadable(deref1, sizeof(void*)))
                    deref2 = *reinterpret_cast<void**>(deref1);
            }
            __except (EXCEPTION_EXECUTE_HANDLER) { return false; }
            if (deref2 && tryExtractFromDict(deref2, out)) return true;

            return false;
        }

        bool looksLikeEventName(const std::string& s) noexcept {
            if (s.empty() || s.size() > 128) return false;
            for (unsigned char c : s) {
                if (c < 0x20 || c > 0x7E) return false;
            }
            return true;
        }

        std::mutex g_lifecycleMu;
        std::atomic<bool>          g_teardown{ false };
        std::atomic<std::uint64_t> g_generation{ 0 };

        constexpr std::uint32_t kGameStatusReady = 31;

        bool isGameReady(std::uintptr_t dm) noexcept {
            if (!dm) return false;
            __try {
                const auto status = *reinterpret_cast<const std::uint32_t*>(
                    dm + offsets::DataModel::GameStatus);
                return status == kGameStatusReady;
            }
            __except (EXCEPTION_EXECUTE_HANDLER) {
                return false;
            }
        }

        void cleanUp() noexcept {
            g_generation.fetch_add(1, std::memory_order_acq_rel);

            std::lock_guard<std::mutex> lk(g_lifecycleMu);
            VEL_LOG("[tp] cleanup: dropping bindings + hooks + environment + scheduler hook");
            vel::resetBindings();

            // The per-VM originals are keyed on global_State*, which does not
            // survive the DataModel swap. Without this the next VM either reads
            // a stale entry or, if the address is recycled, resolves hooks
            // against the previous DataModel's C functions.
            vel::hooks::resetForTeleport();
            vel::modules::closure::resetClosures();
            vel::modules::actor::resetActors();
            vel::modules::comm::resetComm();

            vel::modules::reflection::resetScriptable();
            vel::modules::signal::resetSignals();
            vel::modules::drawing::resetDrawing();
            vel::modules::websocket::resetWebSockets();
            vel::rbx::raknet::resetForTeleport();

            vel::Environment::instance().shutdown();
            vel::rbx::TaskScheduler::instance().shutdown();
            g_teardown.store(true, std::memory_order_release);
        }

        enum class SetupResult {
            Ok,
            SchedulerFailed,
            NoDataModel,
            NotLoaded,
            EnvFailed,
            BindingsFailed,
            Superseded,
        };

        const char* setupResultName(SetupResult r) noexcept {
            switch (r) {
                case SetupResult::Ok:              return "Ok";
                case SetupResult::SchedulerFailed: return "SchedulerFailed";
                case SetupResult::NoDataModel:     return "NoDataModel";
                case SetupResult::NotLoaded:       return "NotLoaded";
                case SetupResult::EnvFailed:       return "EnvFailed";
                case SetupResult::BindingsFailed:  return "BindingsFailed";
                case SetupResult::Superseded:      return "Superseded";
            }
            return "Unknown";
        }

        SetupResult setUpImpl(std::uint64_t startGen) noexcept {
            auto& ts = vel::rbx::TaskScheduler::instance();
            if (!ts.alive() && !ts.initialize(5000))
                return SetupResult::SchedulerFailed;

            if (g_generation.load(std::memory_order_acquire) != startGen)
                return SetupResult::Superseded;

            auto& resolver = vel::rbx::DataModelResolver::instance();
            resolver.invalidate();
            const auto dm = resolver.current();
            if (!dm) return SetupResult::NoDataModel;

            if (!isGameReady(dm.raw())) return SetupResult::NotLoaded;

            if (g_generation.load(std::memory_order_acquire) != startGen)
                return SetupResult::Superseded;

            if (!vel::Environment::instance().initialize(5000))
                return SetupResult::EnvFailed;

            if (g_generation.load(std::memory_order_acquire) != startGen)
                return SetupResult::Superseded;

            if (!vel::initBindings())
                return SetupResult::BindingsFailed;

            if (g_generation.load(std::memory_order_acquire) != startGen)
                return SetupResult::Superseded;

            vel::rbx::TaskScheduler::instance().run([] {
                vel::rbx::raknet::install();
            });

            vel::modules::misc::drainTeleportQueue();

            return SetupResult::Ok;
        }

        void setUp() noexcept {
            const std::uint64_t startGen = g_generation.load(std::memory_order_acquire);
            VEL_LOG("[tp] setup: starting  gen=%llu", (unsigned long long)startGen);

            constexpr int kMaxRetries    = 120;
            constexpr unsigned kDelayMs  = 500;

            SetupResult last = SetupResult::NoDataModel;
            for (int i = 0; i <= kMaxRetries; ++i) {
                if (g_generation.load(std::memory_order_acquire) != startGen) {
                    VEL_LOG("[tp] setup: superseded before attempt %d, aborting", i);
                    return;
                }

                {
                    std::lock_guard<std::mutex> lk(g_lifecycleMu);
                    if (g_generation.load(std::memory_order_acquire) != startGen)
                        return;

                    last = setUpImpl(startGen);

                    if (last == SetupResult::Ok) {
                        g_teardown.store(false, std::memory_order_release);
                        VEL_LOG("[tp] setup: complete after %d retries  L=%p",
                            i, (void*)vel::executorL());
                        return;
                    }
                }

                if (last == SetupResult::Superseded ||
                    g_generation.load(std::memory_order_acquire) != startGen) {
                    VEL_LOG("[tp] setup: superseded mid-attempt, aborting");
                    return;
                }

                if (i == 0 || (i % 10) == 0) {
                    VEL_LOG("[tp] setup: retry %d/%d — %s",
                        i, kMaxRetries, setupResultName(last));
                }
                Sleep(kDelayMs);
            }
            VEL_LOG("[tp] setup: exceeded %d retries, giving up (last=%s)",
                kMaxRetries, setupResultName(last));
        }

        void handleEvent(const std::string& name) noexcept {
            if (name == "datamodel_init_begin") { cleanUp(); return; }
            if (name == "TelemetryProtocol")   { cleanUp(); return; }
            if (name == "replicated_first_finished") {
                if (!g_teardown.load(std::memory_order_acquire)) cleanUp();
                threadPool.post([] {
                    __try { setUp(); }
                    __except (EXCEPTION_EXECUTE_HANDLER) {}
                });
                return;
            }
        }

        // ── The hook ──────────────────────────────────────────────────────

        std::uintptr_t __fastcall eventHook(void* self, void* unk0, void* unk1, void* eventData) {
            std::string eventName;
            const bool got = eventData && extractEventName(eventData, eventName);
            const bool ok  = got && looksLikeEventName(eventName);

            VEL_LOG("[tp] eventHook: eventData=%p  extracted=%d  ok=%d  name='%s'",
                eventData, (int)got, (int)ok,
                eventName.empty() ? "<none>" : eventName.c_str());

            if (ok) {
                try {
                    threadPool.post([n = std::move(eventName)]() mutable {
                        __try { handleEvent(n); }
                        __except (EXCEPTION_EXECUTE_HANDLER) {
                            VEL_LOG("[tp] handleEvent SEH-caught");
                        }
                    });
                }
                catch (const std::exception& e) {
                    VEL_LOG("[tp] threadPool.post threw: %s", e.what());
                }
                catch (...) {
                    VEL_LOG("[tp] threadPool.post threw unknown");
                }
            }

            return g_origEventHook ? g_origEventHook(self, unk0, unk1, eventData) : 0;
        }

    }

    std::uint64_t currentGeneration() noexcept {
        return g_generation.load(std::memory_order_acquire);
    }

    bool start() {
        if (g_started.load(std::memory_order_acquire)) return true;

        auto* managerSlot = client::definitions::pFlowEventsManager;
        if (!managerSlot) { VEL_LOG("[tp] pFlowEventsManager address is null"); return false; }

        const std::uintptr_t manager = *managerSlot;
        if (!manager) { VEL_LOG("[tp] FlowEventsManager not yet published"); return false; }

        const std::uintptr_t pool = *reinterpret_cast<std::uintptr_t*>(
            manager + offsets::FlowEvents::Pool);
        if (!pool) { VEL_LOG("[tp] FlowEvents::Pool empty"); return false; }

        auto* vftHolder = reinterpret_cast<std::uintptr_t*>(
            *reinterpret_cast<std::uintptr_t*>(pool + 0x10));
        if (!vftHolder) { VEL_LOG("[tp] VTableHolder null"); return false; }

        auto* origVft = *reinterpret_cast<std::uintptr_t**>(vftHolder);
        if (!origVft) { VEL_LOG("[tp] original vtable null"); return false; }

        auto* newVft = new std::uintptr_t[kVftSlots];
        std::memcpy(newVft, origVft, kVftSlots * sizeof(std::uintptr_t));

        g_origEventHook = reinterpret_cast<EventHook_t>(newVft[0]);
        newVft[0]       = reinterpret_cast<std::uintptr_t>(&eventHook);

        *reinterpret_cast<std::uintptr_t**>(vftHolder) = newVft;

        g_vftHolder = vftHolder;
        g_origVft   = origVft;
        g_newVft    = newVft;
        g_started.store(true, std::memory_order_release);

        VEL_LOG("[tp] hook installed  holder=%p  origVft=%p  newVft=%p  orig[0]=%p",
            (void*)vftHolder, (void*)origVft, (void*)newVft, (void*)g_origEventHook);

        std::thread([] {
            __try { setUp(); }
            __except (EXCEPTION_EXECUTE_HANDLER) {}
        }).detach();

        return true;
    }

    void shutdown() {
        if (!g_started.exchange(false, std::memory_order_acq_rel)) return;

        if (g_vftHolder && g_origVft) {
            *reinterpret_cast<std::uintptr_t**>(g_vftHolder) = g_origVft;
        }
        if (g_newVft) {
            delete[] g_newVft;
            g_newVft = nullptr;
        }
        g_vftHolder     = nullptr;
        g_origVft       = nullptr;
        g_origEventHook = nullptr;

        VEL_LOG("[tp] hook uninstalled");
    }

}
