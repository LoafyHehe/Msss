#include "Actors.hpp"

#include "../../core/Log.hpp"
#include "../Classes/Instance.hpp"

#include "../Luau/VM/include/lua.h"
#include "../Luau/VM/src/lstate.h"

#include <Roblox/Update/Client/Definitions.h>
#include <Roblox/Update/Client/Offsets.h>
#include <Roblox/Update/Client/Structs.h>

#include <algorithm>
#include <atomic>
#include <cstring>
#include <vector>
#include <mutex>
#include <unordered_map>

#include <Windows.h>

namespace vel::rbx::actors {

    namespace {

        namespace off = vel::rbx::offsets;
        namespace cs  = vel::rbx::client::structs;

        bool plausible(std::uintptr_t p) noexcept {
            return p >= 0x10000 && p < 0x00007FFFFFFFFFFFull;
        }

        bool rdPtr(std::uintptr_t at, std::uintptr_t& out) noexcept {
            __try { out = *reinterpret_cast<const std::uintptr_t*>(at); return true; }
            __except (EXCEPTION_EXECUTE_HANDLER) { out = 0; return false; }
        }

        bool rdU8(std::uintptr_t at, std::uint8_t& out) noexcept {
            __try { out = *reinterpret_cast<const std::uint8_t*>(at); return true; }
            __except (EXCEPTION_EXECUTE_HANDLER) { out = 0; return false; }
        }

        std::uintptr_t scriptContextOf(lua_State* L) noexcept {
            if (!L) return 0;
            std::uintptr_t sc = 0;
            __try {
                const auto es = L->userdata;
                sc = es ? es->Shared->scriptContext : 0;
            }
            __except (EXCEPTION_EXECUTE_HANDLER) { sc = 0; }
            return sc;
        }

        struct Decoded {
            bool           ok;
            std::uintptr_t thread;
        };

        Decoded decodeState(std::uintptr_t entry) noexcept {
            Decoded d{ false, 0 };
            __try {
                d.thread = reinterpret_cast<std::uintptr_t>(
                    vel::rbx::client::definitions::RBXDecryptState<lua_State*>(
                        entry + off::GlobalStates::State));
                d.ok = true;
            }
            __except (EXCEPTION_EXECUTE_HANDLER) { d.ok = false; d.thread = 0; }
            return d;
        }

        bool rdU32(std::uintptr_t at, std::uint32_t& out) noexcept {
            __try { out = *reinterpret_cast<const std::uint32_t*>(at); return true; }
            __except (EXCEPTION_EXECUTE_HANDLER) { out = 0; return false; }
        }

        bool rdI32(std::uintptr_t at, std::int32_t& out) noexcept {
            __try { out = *reinterpret_cast<const std::int32_t*>(at); return true; }
            __except (EXCEPTION_EXECUTE_HANDLER) { out = 0; return false; }
        }

        void moduleRange(std::uintptr_t& lo, std::uintptr_t& hi) noexcept {
            static std::uintptr_t s_lo = 0, s_hi = 0;
            if (!s_lo) {
                const auto h = GetModuleHandleA(nullptr);
                s_lo = reinterpret_cast<std::uintptr_t>(h);
                const auto* dos = reinterpret_cast<const IMAGE_DOS_HEADER*>(h);
                const auto* nt = reinterpret_cast<const IMAGE_NT_HEADERS*>(s_lo + dos->e_lfanew);
                s_hi = s_lo + nt->OptionalHeader.SizeOfImage;
            }
            lo = s_lo; hi = s_hi;
        }

        bool inModule(std::uintptr_t p) noexcept {
            std::uintptr_t lo = 0, hi = 0;
            moduleRange(lo, hi);
            return p >= lo && p < hi;
        }

        bool rttiName(std::uintptr_t obj, char* buf, std::size_t cap) noexcept {
            buf[0] = '\0';
            if (!plausible(obj)) return false;

            std::uintptr_t vft = 0, col = 0;
            if (!rdPtr(obj, vft) || !inModule(vft)) return false;
            if (!rdPtr(vft - sizeof(void*), col) || !inModule(col)) return false;

            std::int32_t sig = 0, selfRva = 0, tdRva = 0;
            if (!rdI32(col + off::Rtti::ColSignature, sig) || sig != 1) return false;
            if (!rdI32(col + off::Rtti::ColSelf, selfRva)) return false;

            std::uintptr_t lo = 0, hi = 0;
            moduleRange(lo, hi);
            if (col - static_cast<std::uint32_t>(selfRva) != lo) return false;

            if (!rdI32(col + off::Rtti::ColTypeDesc, tdRva) || !tdRva) return false;

            const std::uintptr_t name = lo + static_cast<std::uint32_t>(tdRva) + 16;
            __try {
                std::size_t i = 0;
                for (; i + 1 < cap; ++i) {
                    const char c = *reinterpret_cast<const char*>(name + i);
                    if (!c) break;
                    buf[i] = c;
                }
                buf[i] = '\0';
                return i > 0;
            }
            __except (EXCEPTION_EXECUTE_HANDLER) { buf[0] = '\0'; return false; }
        }

        bool isActorObject(std::uintptr_t obj) noexcept {
            char n[128];
            if (!rttiName(obj, n, sizeof(n))) return false;
            return std::strcmp(n, ".?AVActor@RBX@@") == 0;
        }

        // There is MORE than one Actor pointer in the ExtraSpace (0xF0 and
        // 0x630 observed). At least one of them nulls while the actor is idle,
        // so keeping only the lowest offset loses actors intermittently. Keep
        // every discovered offset and try them all per VM.
        std::mutex               g_slotsMu;
        std::vector<std::uintptr_t> g_slots;

        // A script can Destroy its own Actor and keep running, which leaves the
        // weak_ptr's px dangling while the control block survives. So the strong
        // count is read FIRST — RTTI-probing a freed px would be a use-after-free.
        enum class SlotState { None, Dead, Alive };

        SlotState slotState(std::uintptr_t at, std::uintptr_t& px) noexcept {
            px = 0;

            std::uintptr_t candidate = 0, control = 0;
            if (!rdPtr(at, candidate)) return SlotState::None;
            if (!rdPtr(at + sizeof(void*), control)) return SlotState::None;
            if (!candidate && !control) return SlotState::None;
            if (!plausible(control)) return SlotState::None;

            std::int32_t strong = 0;
            if (!rdI32(control + off::RefCount::Strong, strong)) return SlotState::None;
            if (strong <= 0) return SlotState::Dead;

            if (!isActorObject(candidate)) return SlotState::None;

            px = candidate;
            return SlotState::Alive;
        }

        bool slotHoldsActor(std::uintptr_t at, std::uintptr_t& px) noexcept {
            return slotState(at, px) == SlotState::Alive;
        }

        void scanSlots(std::uintptr_t space,
                       std::vector<std::uintptr_t>& hits) noexcept {
            if (!plausible(space)) return;
            for (std::uintptr_t o = 0; o < off::Actors::SlotScanEnd; o += sizeof(void*)) {
                std::uintptr_t px = 0;
                if (slotHoldsActor(space + o, px)) hits.push_back(o);
            }
        }

        std::vector<std::uintptr_t> resolveSlots(const std::vector<std::uintptr_t>& spaces) {
            std::vector<std::uintptr_t> cached;
            {
                std::lock_guard<std::mutex> lock(g_slotsMu);
                cached = g_slots;
            }

            // Trust the cache only while it still yields a LIVE actor. A slot
            // keeps its control block after nulling, so "non-null" would let a
            // set discovered during one actor's active window freeze out the
            // offsets that only populate for others.
            for (const auto s : spaces)
                for (const auto off : cached) {
                    std::uintptr_t px = 0;
                    if (slotState(s + off, px) == SlotState::Alive) return cached;
                }

            std::vector<std::uintptr_t> merged = cached;
            for (const auto s : spaces) {
                std::vector<std::uintptr_t> local;
                scanSlots(s, local);
                for (const auto o : local)
                    if (std::find(merged.begin(), merged.end(), o) == merged.end())
                        merged.push_back(o);
            }

            if (merged.empty()) return {};

            std::sort(merged.begin(), merged.end());

            const bool grew = merged.size() != cached.size();
            {
                std::lock_guard<std::mutex> lock(g_slotsMu);
                g_slots = merged;
            }

            if (grew) {
                for (const auto o : merged)
                    VEL_LOG("[actors] actor slot candidate ExtraSpace+0x%X "
                            "(RTTI .?AVActor@RBX@@)", static_cast<unsigned>(o));
            }

            return merged;
        }

        struct Probe {
            bool           ok;
            std::int32_t   identity;
            std::uintptr_t space;
            std::uintptr_t headSpace;
        };

        Probe probeThread(std::uintptr_t thread) noexcept {
            Probe p{};
            __try {
                const auto* T = reinterpret_cast<const lua_State*>(thread);
                if (T->tt != LUA_TTHREAD) return p;

                const auto space = reinterpret_cast<std::uintptr_t>(T->userdata);
                if (!plausible(space)) return p;
                p.space = space;

                p.identity = *reinterpret_cast<const std::int32_t*>(
                    space + offsetof(cs::RbxExtraSpace, identity));

                const auto container = *reinterpret_cast<const std::uintptr_t*>(
                    space + offsetof(cs::RbxExtraSpace, Container));

                if (plausible(container)) {
                    const auto count = *reinterpret_cast<const std::uint64_t*>(container);
                    const auto head = *reinterpret_cast<const std::uintptr_t*>(
                        container + sizeof(void*));
                    if (count > 0 && plausible(head)) p.headSpace = head;
                }

                p.ok = true;
            }
            __except (EXCEPTION_EXECUTE_HANDLER) { p.ok = false; }
            return p;
        }

        std::mutex& cacheMu() noexcept {
            static std::mutex m;
            return m;
        }

        std::unordered_map<std::uintptr_t, lua_State*>& cache() noexcept {
            static std::unordered_map<std::uintptr_t, lua_State*> c;
            return c;
        }

    }

    std::vector<ThreadInfo> enumerate(lua_State* L) {
        std::vector<ThreadInfo> out;
        if (!L) return out;

        const auto sc = scriptContextOf(L);
        if (!plausible(sc)) return out;

        // Mirror the engine: two {begin,end} lists, 0x60 apart, both relative
        // to GlobalStates. The first holds the base VMs; the second is where
        // the actor VMs live, which is why reading one only ever found two.
        std::vector<std::uintptr_t> entries;

        for (std::size_t k = 0; k < off::Actors::VmStatesListCount; ++k) {
            const auto base = sc + off::ScriptContext::GlobalStates
                            + off::Actors::VmStatesList
                            + k * off::Actors::VmStatesListStride;

            std::uintptr_t b = 0, e = 0;
            if (!rdPtr(base, b) || !rdPtr(base + sizeof(void*), e)) continue;
            if (!b || !e || e < b) continue;

            const auto span = e - b;
            if (span % sizeof(void*)) continue;

            const auto n = span / sizeof(void*);
            if (n > off::Actors::MaxVmStates) continue;

            for (std::size_t i = 0; i < n; ++i) {
                std::uintptr_t entry = 0;
                if (!rdPtr(b + i * sizeof(void*), entry) || !plausible(entry)) continue;
                entries.push_back(entry);
            }

            VEL_LOG("[actors] vm-state list %zu (+0x%X): %zu entr(ies)",
                k, static_cast<unsigned>(base - sc), static_cast<std::size_t>(n));
        }

        if (entries.empty()) {
            VEL_LOG("[actors] both vm-state lists empty (sc=%p)", (void*)sc);
            return out;
        }

        const auto count = entries.size();

        std::vector<Probe>      probes;
        std::vector<lua_State*> threads;
        probes.reserve(count);
        threads.reserve(count);

        for (const auto entry : entries) {
            const auto decoded = decodeState(entry);
            if (!decoded.ok || !plausible(decoded.thread)) continue;

            const auto probe = probeThread(decoded.thread);
            if (!probe.ok) continue;

            probes.push_back(probe);
            threads.push_back(reinterpret_cast<lua_State*>(decoded.thread));
        }

        std::vector<std::uintptr_t> spaces;
        spaces.reserve(probes.size() * 2);
        for (const auto& p : probes) {
            spaces.push_back(p.space);
            if (p.headSpace) spaces.push_back(p.headSpace);
        }

        const auto slots = resolveSlots(spaces);

        out.reserve(probes.size());

        for (std::size_t i = 0; i < probes.size(); ++i) {
            const auto& p = probes[i];

            ThreadInfo info{};
            info.thread = threads[i];
            info.space  = reinterpret_cast<cs::RbxExtraSpace*>(p.space);

            // A live slot anywhere wins; otherwise fall back to any slot that
            // merely still has a control block, which still marks this VM as
            // an actor VM even though the actor itself is gone or idle.
            const std::uintptr_t bases[] = { p.space, p.headSpace };

            for (const auto base : bases) {
                if (!base) continue;

                for (const auto off : slots) {
                    std::uintptr_t px = 0;
                    const auto st = slotState(base + off, px);
                    if (st == SlotState::None) continue;

                    if (!info.isActorVm) {
                        info.isActorVm = true;
                        info.space     = reinterpret_cast<cs::RbxExtraSpace*>(base);
                        info.actorWeak = base + off;
                        info.actorPx   = 0;
                    }

                    if (st == SlotState::Alive) {
                        info.space     = reinterpret_cast<cs::RbxExtraSpace*>(base);
                        info.actorWeak = base + off;
                        info.actorPx   = px;
                        break;
                    }
                }

                if (info.actorPx) break;
            }

            // The slot nulls whenever the actor goes idle, but the binding
            // itself is fixed for the VM's lifetime — so remember every
            // sighting and later lookups no longer depend on catching it live.
            if (info.actorPx && info.thread) {
                std::lock_guard<std::mutex> lock(cacheMu());
                cache()[info.actorPx] = info.thread;
            }

            VEL_LOG("[actors] thread=%p UD=%p identity=%d actorVm=%d actorPx=%p (slot=+0x%X)",
                (void*)info.thread, (void*)p.space, (int)p.identity,
                (int)info.isActorVm, (void*)info.actorPx,
                (unsigned)(info.actorWeak ? info.actorWeak - (std::uintptr_t)info.space : 0));

            out.push_back(info);
        }

        return out;
    }

    lua_State* threadForActor(lua_State* L, std::uintptr_t actorPx) {
        if (!actorPx) return nullptr;

        {
            std::lock_guard<std::mutex> lock(cacheMu());
            const auto it = cache().find(actorPx);
            if (it != cache().end()) return it->second;
        }

        // Do not elect an offset by RTTI: ExtraSpaces are pool-allocated 0xC0
        // apart, so a wide scan finds neighbouring VMs' actors too. We already
        // know the exact pointer, so search for that value specifically — an
        // exact match cannot be another actor.
        for (const auto& info : enumerate(L)) {
            const std::uintptr_t bases[] = {
                reinterpret_cast<std::uintptr_t>(info.space),
                0,
            };

            for (const auto base : bases) {
                if (!base) continue;

                for (std::uintptr_t o = 0; o < off::Actors::SlotScanEnd; o += sizeof(void*)) {
                    std::uintptr_t v = 0;
                    if (!rdPtr(base + o, v) || v != actorPx) continue;

                    VEL_LOG("[actors] actor %p found on thread %p at ExtraSpace+0x%X",
                        (void*)actorPx, (void*)info.thread, static_cast<unsigned>(o));

                    std::lock_guard<std::mutex> lock(cacheMu());
                    cache()[actorPx] = info.thread;
                    return info.thread;
                }
            }
        }

        VEL_LOG("[actors] actor %p not referenced by ANY enumerated VM — its VM "
                "is missing from the vm-state list", (void*)actorPx);
        return nullptr;
    }

    bool inParallel(lua_State* L) noexcept {
        if (!L) return false;

        std::uintptr_t context = 0;
        __try {
            const auto es = L->userdata;
            const auto shared = es ? es->Shared : nullptr;
            context = shared ? shared->scriptContext : 0;
        }
        __except (EXCEPTION_EXECUTE_HANDLER) { return false; }

        if (!plausible(context)) return false;

        std::uintptr_t holder = 0;
        if (!rdPtr(context + off::ScriptContext::ParallelHolder, holder) || !plausible(holder))
            return false;

        std::uint8_t flag = 0;
        if (!rdU8(holder + off::ScriptContext::ParallelFlag, flag)) return false;

        return flag != 0;
    }

    void resetCache() noexcept {
        std::lock_guard<std::mutex> lock(cacheMu());
        cache().clear();
        {
            std::lock_guard<std::mutex> lock(g_slotsMu);
            g_slots.clear();
        }
    }

}
