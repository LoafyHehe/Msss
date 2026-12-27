#include "Signal.hpp"
#include "Register.hpp"

#include "../../core/Log.hpp"
#include "../../core/Utils.hpp"
#include "../CrossVM.hpp"
#include "../../Roblox/Classes/Instance.hpp"
#include "../../Roblox/Engine/TaskScheduler.hpp"
#include "../../Roblox/Teleport/TeleportHandler.hpp"

#include "../../Roblox/Luau/VM/include/lua.h"
#include "../../Roblox/Luau/VM/include/lualib.h"

#include "../../Roblox/Luau/VM/src/lstate.h"

#include <Roblox/Update/Client/Offsets.h>
#include <Roblox/Update/Client/Addresses.h>
#include <Roblox/Update/Client/Structs.h>
#include <Roblox/Update/Client/Typedefs.h>
#include <Roblox/Update/Client/UDataTags.h>

#include <algorithm>
#include <atomic>
#include <cstddef>
#include <cstdint>
#include <cstdio>
#include <cctype>
#include <cmath>
#include <cstring>
#include <string>
#include <string_view>
#include <vector>

#include <Windows.h>

namespace vel::modules::signal {

    namespace {

        namespace off  = vel::rbx::offsets;
        namespace addr = vel::rbx::client::addresses;
        namespace cs   = vel::rbx::client::structs;
        namespace td   = vel::rbx::typedefs;

        using RVariant      = cs::RbxVariant;
        using ResumeResult  = cs::RbxResumeResult;
        using ResumeRef     = cs::RbxResumeThreadRef;
        using InvokeOptions = cs::RbxEventInvocationOptions;

        constexpr const char* kConnMeta = "vel.signal.connection";
        constexpr std::uint32_t kScan   = 0x80;
        constexpr std::size_t   kMaxWalk = 8192;
        constexpr std::uint32_t kWrapMin = 0x20;
        constexpr std::uint32_t kWrapMax = 0x48;
        constexpr std::uint32_t kSlotObj = 0x100;

        std::atomic<std::uint64_t> g_epoch{ 1 };

        struct Layout {
            bool ok = false;
            std::uint32_t next = 0;
            std::uint32_t owner = 0;
            std::uint32_t head = 0;
            std::uint32_t call = 0;
            std::uint32_t wrapper = 0;
            std::uint32_t liveRef = 0;
            std::uint32_t once = 0;
            std::uint32_t waitThread = 0;
            bool          waitIndirect = false;
        };

        Layout g_lay;

        struct ConnWrap {
            std::uintptr_t holder;
            std::uintptr_t node;
            std::uintptr_t savedCall;
            std::uint64_t  epoch;
        };

        std::uintptr_t mainThreadOf(lua_State* S) noexcept;

        __forceinline bool rdU8(std::uintptr_t at, std::uint8_t& out) noexcept {
            __try { out = *reinterpret_cast<const std::uint8_t*>(at); return true; }
            __except (EXCEPTION_EXECUTE_HANDLER) { out = 0; return false; }
        }

        __forceinline bool rdPtr(std::uintptr_t at, std::uintptr_t& out) noexcept {
            __try { out = *reinterpret_cast<const std::uintptr_t*>(at); return true; }
            __except (EXCEPTION_EXECUTE_HANDLER) { out = 0; return false; }
        }

        __forceinline bool rdI32(std::uintptr_t at, std::int32_t& out) noexcept {
            __try { out = *reinterpret_cast<const std::int32_t*>(at); return true; }
            __except (EXCEPTION_EXECUTE_HANDLER) { out = 0; return false; }
        }

        __forceinline bool wrPtr(std::uintptr_t at, std::uintptr_t v) noexcept {
            __try { *reinterpret_cast<volatile std::uintptr_t*>(at) = v; return true; }
            __except (EXCEPTION_EXECUTE_HANDLER) { return false; }
        }

        void callDisconnect(std::uintptr_t node) noexcept {
            std::uintptr_t local = node;
            __try {
                reinterpret_cast<td::RbxConnectionDisconnect_t>(
                    addr::ConnectionDisconnect)(&local);
            }
            __except (EXCEPTION_EXECUTE_HANDLER) {}
        }

        bool plausible(std::uintptr_t p) noexcept {
            return p >= 0x10000 && p < 0x00007FFFFFFFFFFFull && (p & 7) == 0;
        }

        void moduleRange(std::uintptr_t& lo, std::uintptr_t& hi) noexcept {
            static std::uintptr_t s_lo = 0, s_hi = 0;
            if (!s_lo) {
                const auto h = GetModuleHandleA(nullptr);
                s_lo = reinterpret_cast<std::uintptr_t>(h);
                const auto* dos = reinterpret_cast<const IMAGE_DOS_HEADER*>(h);
                const auto* nt = reinterpret_cast<const IMAGE_NT_HEADERS*>(
                    s_lo + dos->e_lfanew);
                s_hi = s_lo + nt->OptionalHeader.SizeOfImage;
            }
            lo = s_lo; hi = s_hi;
        }

        bool inModule(std::uintptr_t p) noexcept {
            std::uintptr_t lo = 0, hi = 0;
            moduleRange(lo, hi);
            return p >= lo && p < hi;
        }

        int __fastcall noopThunk(std::uintptr_t, std::uintptr_t) { return 0; }

        bool typeName(std::uintptr_t obj, char* buf, std::size_t cap) noexcept {
            if (!obj || !plausible(obj)) return false;
            buf[0] = '\0';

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

        bool isSlotWrapper(std::uintptr_t p, bool& hasFunction) noexcept {
            hasFunction = false;
            char n[256];
            if (!typeName(p, n, sizeof(n))) return false;
            if (std::strstr(n, "_Ref_count")) return false;
            if (std::strstr(n, "FunctionScriptSlotImpl")) { hasFunction = true; return true; }
            return std::strstr(n, "ScriptSlot") != nullptr
                || std::strstr(n, "SlotImpl") != nullptr;
        }

        // MtxGuard was here to synchronise signal-list reads/writes against
        // Roblox mutating them. But signal Connect/Disconnect/dispatch all
        // run on the game thread, and so do we (executor console = game
        // thread). Two operations on the same thread cannot race. Blocking
        // MtxLock deadlocked the client any time Roblox's own signal walker
        // already held the mutex, and CAS try-lock deadlocked in other
        // scenarios still. 8-byte pointer writes on x64 are atomic; SEH +
        // plausibility + bounded walk survive whatever partial state we see
        // (there isn't any, since we don't race). Killed the mutex entirely.
        // Struct kept so `g.held` at every callsite still compiles.
        struct MtxGuard {
            static constexpr bool held = true; // fucking useless ahh nga
        };

        bool isCtrlBlock(std::uintptr_t p) noexcept {
            char n[256];
            return typeName(p, n, sizeof(n)) && std::strstr(n, "_Ref_count") != nullptr;
        }

        std::uintptr_t wrapperOfNode(std::uintptr_t node, bool& hasFunction) noexcept {
            hasFunction = false;
            if (!node) return 0;

            std::uintptr_t p = 0;
            bool hasFn = false;
            if (g_lay.wrapper && rdPtr(node + g_lay.wrapper, p) && isSlotWrapper(p, hasFn)) {
                hasFunction = hasFn;
                return p;
            }

            for (std::uint32_t o = kWrapMin; o <= kWrapMax; o += sizeof(void*)) {
                std::uintptr_t obj = 0, ctrl = 0;
                bool fn = false;
                if (!rdPtr(node + o, obj) || !rdPtr(node + o + sizeof(void*), ctrl)) continue;
                if (isSlotWrapper(obj, fn) && isCtrlBlock(ctrl)) {
                    hasFunction = fn;
                    return obj;
                }
            }
            return 0;
        }

        void walkLocked(std::uintptr_t holder, std::vector<std::uintptr_t>& out) noexcept {
            std::uintptr_t node = 0;
            if (!rdPtr(holder + g_lay.head, node)) return;

            for (std::size_t i = 0; node && i < kMaxWalk; ++i) {
                std::uintptr_t owner = 0;
                if (rdPtr(node + g_lay.owner, owner) && owner) out.push_back(node);

                std::uintptr_t nxt = 0;
                if (!rdPtr(node + g_lay.next, nxt)) break;
                node = nxt;
            }
        }

        bool stillLinked(std::uintptr_t holder, std::uintptr_t node) noexcept {
            std::uintptr_t cur = 0;
            if (!rdPtr(holder + g_lay.head, cur)) return false;
            for (std::size_t i = 0; cur && i < kMaxWalk; ++i) {
                if (cur == node) return true;
                std::uintptr_t nxt = 0;
                if (!rdPtr(cur + g_lay.next, nxt)) break;
                cur = nxt;
            }
            return false;
        }

        std::uintptr_t nodeOfConnection(lua_State* L, int idx) noexcept {
            void* p = lua_touserdata(L, idx);
            if (!p) return 0;
            std::uintptr_t n = 0;
            if (!rdPtr(reinterpret_cast<std::uintptr_t>(p), n)) return 0;
            return plausible(n) ? n : 0;
        }

        int connectTrampoline(lua_State* L) {
            lua_getfield(L, 1, "Connect");
            lua_pushvalue(L, 1);
            lua_pushvalue(L, 2);
            lua_call(L, 2, 1);
            return 1;
        }

        int onceTrampoline(lua_State* L) {
            lua_getfield(L, 1, "Once");
            lua_pushvalue(L, 1);
            lua_pushvalue(L, 2);
            lua_call(L, 2, 1);
            return 1;
        }

        bool connectProbeWith(lua_State* L, int sigIdx, int fnIdx, std::uintptr_t& node,
                              int& connRef, lua_CFunction tramp) {
            node = 0; connRef = LUA_NOREF;

            lua_pushcclosure(L, tramp, nullptr, 0);
            lua_pushvalue(L, sigIdx);
            lua_pushvalue(L, fnIdx);
            if (lua_pcall(L, 2, 1, 0) != LUA_OK) { lua_pop(L, 1); return false; }

            node = nodeOfConnection(L, -1);
            if (!node) { lua_pop(L, 1); return false; }
            connRef = lua_ref(L, -1);
            lua_pop(L, 1);
            return true;
        }

        bool connectProbe(lua_State* L, int sigIdx, int fnIdx, std::uintptr_t& node,
                          int& connRef) {
            return connectProbeWith(L, sigIdx, fnIdx, node, connRef, connectTrampoline);
        }

        void disconnectRef(lua_State* L, int ref) {
            if (ref == LUA_NOREF) return;
            lua_getref(L, ref);
            if (lua_isuserdata(L, -1)) {
                lua_getfield(L, -1, "Disconnect");
                if (lua_isfunction(L, -1)) {
                    lua_pushvalue(L, -2);
                    if (lua_pcall(L, 1, 0, 0) != LUA_OK) lua_pop(L, 1);
                }
                else lua_pop(L, 1);
            }
            lua_pop(L, 1);
            lua_unref(L, ref);
        }

        struct Cand {
            std::uint32_t v[64];
            int n = 0;
            void add(std::uint32_t x) {
                for (int i = 0; i < n; ++i) if (v[i] == x) return;
                if (n < 64) v[n++] = x;
            }
            bool has(std::uint32_t x) const {
                for (int i = 0; i < n; ++i) if (v[i] == x) return true;
                return false;
            }
            void keepOnly(const Cand& o) {
                int k = 0;
                for (int i = 0; i < n; ++i) if (o.has(v[i])) v[k++] = v[i];
                n = k;
            }
            void drop(std::uint32_t x) {
                int k = 0;
                for (int i = 0; i < n; ++i) if (v[i] != x) v[k++] = v[i];
                n = k;
            }
            bool single(std::uint32_t& out) const {
                if (n != 1) return false;
                out = v[0];
                return true;
            }
        };

        struct Probe {
            Cand next, owner, head, call, wrapper, liveRef, once;
            bool ok = false;
        };

        void probeOnce(lua_State* L, Probe& p) {
            const int base = lua_gettop(L);

            lua_getglobal(L, "Instance");
            if (!lua_istable(L, -1)) { lua_settop(L, base); return; }
            lua_getfield(L, -1, "new");
            lua_remove(L, -2);
            lua_pushstring(L, "BindableEvent");
            if (lua_pcall(L, 1, 1, 0) != LUA_OK) { lua_settop(L, base); return; }

            lua_getfield(L, -1, "Event");
            if (!lua_isuserdata(L, -1)) { lua_settop(L, base); return; }
            const int sigIdx = lua_gettop(L);

            if (!vel::rbx::client::UDataTags::RBXScriptSignalTag)
                vel::rbx::client::UDataTags::RBXScriptSignalTag = lua_userdatatag(L, sigIdx);

            lua_pushcclosure(L, [](lua_State*) -> int { return 0; }, nullptr, 0);
            const int fnA = lua_gettop(L);
            lua_pushcclosure(L, [](lua_State*) -> int { return 0; }, nullptr, 0);
            const int fnB = lua_gettop(L);

            std::uintptr_t nodeA = 0, nodeB = 0;
            int refA = LUA_NOREF, refB = LUA_NOREF;

            if (connectProbe(L, sigIdx, fnA, nodeA, refA) &&
                connectProbe(L, sigIdx, fnB, nodeB, refB) &&
                nodeA && nodeB && nodeA != nodeB) {

                for (std::uint32_t o = 0; o < kScan; o += 8) {
                    std::uintptr_t v = 0;
                    if (rdPtr(nodeB + o, v) && v == nodeA) p.next.add(o);
                }

                for (std::uint32_t o = 0; o < kScan; o += 8) {
                    std::uintptr_t a = 0, b = 0;
                    if (!rdPtr(nodeA + o, a) || !rdPtr(nodeB + o, b)) continue;
                    if (!a || a != b || !plausible(a)) continue;
                    for (std::uint32_t h = 0; h < kScan; h += 8) {
                        std::uintptr_t hv = 0;
                        if (rdPtr(a + h, hv) && hv == nodeB) {
                            p.owner.add(o);
                            p.head.add(h);
                        }
                    }
                }

                for (std::uint32_t o = 8; o < kScan; o += 8) {
                    std::uintptr_t a = 0, b = 0;
                    if (!rdPtr(nodeA + o, a) || !rdPtr(nodeB + o, b)) continue;
                    if (a && a == b && inModule(a)) p.call.add(o);
                }

                for (std::uint32_t o = 0; o < kScan; o += 8) {
                    std::uintptr_t wa = 0, wb = 0;
                    bool f1 = false, f2 = false;
                    if (!rdPtr(nodeA + o, wa) || !rdPtr(nodeB + o, wb)) continue;
                    if (wa == wb) continue;
                    if (isSlotWrapper(wa, f1) && isSlotWrapper(wb, f2)) p.wrapper.add(o);
                }

                std::uint32_t wOff = 0;
                if (p.wrapper.single(wOff)) {
                    std::uintptr_t wA = 0, wB = 0;
                    rdPtr(nodeA + wOff, wA);
                    rdPtr(nodeB + wOff, wB);
                    for (std::uint32_t o = 0; o < 0x100 && wA && wB; o += 8) {
                        std::uintptr_t la = 0, lb = 0;
                        if (!rdPtr(wA + o, la) || !plausible(la)) continue;
                        if (!rdPtr(wB + o, lb) || !plausible(lb)) continue;
                        std::int32_t idA = 0, idB = 0;
                        if (!rdI32(la + off::LiveLuaRef::ObjectRef, idA) || idA <= 0) continue;
                        if (!rdI32(lb + off::LiveLuaRef::ObjectRef, idB) || idB <= 0) continue;
                        lua_getref(L, idA);
                        lua_getref(L, idB);
                        const bool hit =
                            lua_isfunction(L, -2) && lua_isfunction(L, -1) &&
                            lua_topointer(L, -2) == lua_topointer(L, fnA) &&
                            lua_topointer(L, -1) == lua_topointer(L, fnB);
                        lua_pop(L, 2);
                        if (hit) p.liveRef.add(o);
                    }
                }

                std::uint32_t wo = 0;
                if (p.wrapper.single(wo)) {
                    lua_pushcclosure(L, [](lua_State*) -> int { return 0; }, nullptr, 0);
                    const int fnC = lua_gettop(L);

                    std::uintptr_t nodeC = 0;
                    int refC = LUA_NOREF;
                    if (connectProbeWith(L, sigIdx, fnC, nodeC, refC, onceTrampoline) &&
                        nodeC && nodeC != nodeA) {
                        std::uintptr_t wA = 0, wB2 = 0, wC = 0;
                        if (rdPtr(nodeA + wo, wA) && rdPtr(nodeB + wo, wB2) &&
                            rdPtr(nodeC + wo, wC) && wA && wB2 && wC) {
                            for (std::uint32_t o = 0; o < kSlotObj; ++o) {
                                std::uint8_t va = 0, vb = 0, vc = 0;
                                if (!rdU8(wA + o, va) || !rdU8(wB2 + o, vb) ||
                                    !rdU8(wC + o, vc)) continue;
                                if (va == 0 && vb == 0 && vc == 1) p.once.add(o);
                            }
                        }
                        disconnectRef(L, refC);
                    }
                }

                p.ok = true;
            }

            disconnectRef(L, refA);
            disconnectRef(L, refB);
            lua_settop(L, base);
        }

        int g_calibTries = 0;

        bool calibrateSignature(lua_State* L);

        bool calibrate(lua_State* L) {
            if (g_lay.ok) { calibrateSignature(L); return true; }
            if (g_calibTries >= 3) return false;
            ++g_calibTries;

            Probe a, b;
            probeOnce(L, a);
            probeOnce(L, b);
            if (!a.ok || !b.ok) {
                VEL_LOG("[signal] calibration: probe failed (a=%d b=%d)", a.ok, b.ok);
                return false;
            }

            a.next.keepOnly(b.next);
            a.owner.keepOnly(b.owner);
            a.head.keepOnly(b.head);
            a.call.keepOnly(b.call);
            a.wrapper.keepOnly(b.wrapper);
            a.liveRef.keepOnly(b.liveRef);
            a.once.keepOnly(b.once);

            Layout f;
            std::uint32_t wOff = 0;
            const bool haveWrapper = a.wrapper.single(wOff);

            if (haveWrapper && wOff >= 8) a.call.drop(wOff - 8);

            // Fire path only needs next/owner/head/wrapper/liveRef. `call` is
            // used exclusively by Disable/Enable; if it stays ambiguous
            // (Roblox added new shared function pointers to the slot node),
            // let firesignal work anyway and just skip Disable/Enable. Every
            // consumer of g_lay.call must check it is non-zero.
            const bool coreOk =
                a.next.single(f.next) &&
                a.owner.single(f.owner) &&
                a.head.single(f.head) &&
                haveWrapper &&
                f.next != f.owner;

            if (!coreOk) {
                VEL_LOG("[signal] calibration ambiguous: "
                        "next=%d owner=%d head=%d call=%d wrapper=%d liveRef=%d "
                        "(counts; core must all be 1)",
                        a.next.n, a.owner.n, a.head.n, a.call.n,
                        a.wrapper.n, a.liveRef.n);
                return false;
            }

            f.wrapper = wOff;
            a.liveRef.single(f.liveRef);
            if (!a.once.single(f.once)) f.once = 0;
            if (!a.call.single(f.call) ||
                f.call == f.next || f.call == f.owner) {
                f.call = 0;
                VEL_LOG("[signal] calibration: call ambiguous (%d cand), "
                        "Disable/Enable will no-op", a.call.n);
            }
            f.ok = true;
            g_lay = f;
            calibrateSignature(L);

            VEL_LOG("[signal] layout: next=+0x%X owner=+0x%X head=+0x%X "
                    "call=+0x%X wrapper=+0x%X liveRef=+0x%X once=+0x%X (%d cand)",
                    f.next, f.owner, f.head, f.call, f.wrapper, f.liveRef,
                    f.once, a.once.n);
            return true;
        }

        bool holderForSignal(lua_State* L, int idx, std::uintptr_t& holder) {
            holder = 0;
            if (!g_lay.ok) { VEL_LOG("holderForSignal: g_lay.ok=0"); return false; }
            VEL_LOG("holderForSignal: enter idx=%d top=%d", idx, lua_gettop(L));

            const int base = lua_gettop(L);
            lua_pushvalue(L, idx);
            const int sigIdx = lua_gettop(L);

            lua_pushcclosure(L, [](lua_State*) -> int { return 0; }, nullptr, 0);
            const int fnIdx = lua_gettop(L);

            std::uintptr_t node = 0;
            int ref = LUA_NOREF;
            const bool probed = connectProbe(L, sigIdx, fnIdx, node, ref);
            VEL_LOG("holderForSignal: connectProbe=%d node=0x%llX ref=%d",
                    (int)probed, (unsigned long long)node, ref);
            if (probed) {
                rdPtr(node + g_lay.owner, holder);
                VEL_LOG("holderForSignal: rdPtr owner=+0x%X -> holder=0x%llX",
                        g_lay.owner, (unsigned long long)holder);
                disconnectRef(L, ref);
                VEL_LOG("holderForSignal: post-disconnect");
            }

            lua_settop(L, base);
            if (!plausible(holder)) {
                VEL_LOG("holderForSignal: holder implausible -> false");
                holder = 0;
                return false;
            }
            VEL_LOG("holderForSignal: -> holder=0x%llX", (unsigned long long)holder);
            return true;
        }

        bool pushThread(lua_State* L, lua_State* T) {
            if (!T || !plausible(reinterpret_cast<std::uintptr_t>(T))) return false;
            const auto mt = mainThreadOf(T);
            if (!mt || mt != mainThreadOf(L)) return false;
            if (!lua_checkstack(T, 1)) return false;
            lua_pushthread(T);
            lua_xmove(T, L, 1);
            return lua_isthread(L, -1);
        }

        void waitProbe(lua_State* L, Cand& direct, Cand& indirect, int& seenOut,
                       int& nodesOut) {
            seenOut = -1;
            nodesOut = -1;
            const int base = lua_gettop(L);

            lua_getglobal(L, "Instance");
            if (!lua_istable(L, -1)) { lua_settop(L, base); return; }
            lua_getfield(L, -1, "new");
            lua_remove(L, -2);
            lua_pushstring(L, "BindableEvent");
            if (lua_pcall(L, 1, 1, 0) != LUA_OK) { lua_settop(L, base); return; }
            const int beIdx = lua_gettop(L);

            lua_getfield(L, beIdx, "Event");
            if (!lua_isuserdata(L, -1)) { lua_settop(L, base); return; }
            const int sigIdx = lua_gettop(L);

            lua_getglobal(L, "coroutine");
            if (!lua_istable(L, -1)) { lua_settop(L, base); return; }
            lua_getfield(L, -1, "create");
            lua_remove(L, -2);
            lua_getfield(L, sigIdx, "Wait");
            if (!lua_isfunction(L, -1)) { lua_settop(L, base); return; }
            if (lua_pcall(L, 1, 1, 0) != LUA_OK) { lua_settop(L, base); return; }
            const int coIdx = lua_gettop(L);

            lua_getglobal(L, "coroutine");
            lua_getfield(L, -1, "resume");
            lua_remove(L, -2);
            lua_pushvalue(L, coIdx);
            lua_pushvalue(L, sigIdx);
            if (lua_pcall(L, 2, 0, 0) != LUA_OK) { lua_settop(L, base); return; }

            lua_State* const T = lua_tothread(L, coIdx);
            std::uintptr_t holder = 0;
            if (T && holderForSignal(L, sigIdx, holder) && holder) {
                std::vector<std::uintptr_t> nodes;
                {
                    MtxGuard g;
                    walkLocked(holder, nodes);
                }
                nodesOut = static_cast<int>(nodes.size());

                std::uintptr_t wp = 0;
                int seen = 0;
                for (const auto n : nodes) {
                    bool hasFn = false;
                    const auto cand = wrapperOfNode(n, hasFn);
                    if (cand && !hasFn) { wp = cand; ++seen; }
                }
                seenOut = seen;

                if (seen == 1 && wp) {
                    const auto target = reinterpret_cast<std::uintptr_t>(T);
                    for (std::uint32_t o = 0; o < kSlotObj; o += 8) {
                        std::uintptr_t v = 0;
                        if (!rdPtr(wp + o, v) || !v) continue;
                        if (v == target) { direct.add(o); continue; }
                        if (!plausible(v)) continue;
                        std::uintptr_t th = 0;
                        if (rdPtr(v + off::LiveLuaRef::Thread, th) && th == target)
                            indirect.add(o);
                    }
                }
            }

            lua_getfield(L, beIdx, "Fire");
            if (lua_isfunction(L, -1)) {
                lua_pushvalue(L, beIdx);
                if (lua_pcall(L, 1, 0, 0) != LUA_OK) lua_pop(L, 1);
            }
            else lua_pop(L, 1);

            lua_settop(L, base);
        }

        int g_waitTries = 0;

        void calibrateWait(lua_State* L) {
            if (g_lay.waitThread || g_waitTries >= 3) return;
            ++g_waitTries;

            Cand dA, iA, dB, iB;
            int seenA = -1, seenB = -1, nA = -1, nB = -1;
            waitProbe(L, dA, iA, seenA, nA);
            waitProbe(L, dB, iB, seenB, nB);
            dA.keepOnly(dB);
            iA.keepOnly(iB);

            std::uint32_t off = 0;
            if (dA.single(off))      { g_lay.waitThread = off; g_lay.waitIndirect = false; }
            else if (iA.single(off)) { g_lay.waitThread = off; g_lay.waitIndirect = true; }

            char db[160] = "", ib[160] = "";
            for (int i = 0; i < dA.n && i < 8; ++i)
                std::snprintf(db + std::strlen(db), sizeof(db) - std::strlen(db),
                              "+0x%X ", dA.v[i]);
            for (int i = 0; i < iA.n && i < 8; ++i)
                std::snprintf(ib + std::strlen(ib), sizeof(ib) - std::strlen(ib),
                              "+0x%X ", iA.v[i]);

            VEL_LOG("[signal] wait thread: +0x%X indirect=%d "
                    "(direct[%d]={%s} indirect[%d]={%s} | nodes %d/%d nonFn %d/%d)",
                    g_lay.waitThread, (int)g_lay.waitIndirect,
                    dA.n, db, iA.n, ib, nA, nB, seenA, seenB);
        }

        bool typeNameOf(std::uintptr_t type, char* buf, std::size_t cap) noexcept;
        bool isSignal(lua_State* L, int idx);

        bool           sigReady()    noexcept;
        std::uintptr_t sigConnDesc() noexcept;
        std::uintptr_t sigConnInst() noexcept;
        std::uintptr_t sigArgName() noexcept;
        std::uintptr_t sigArgType() noexcept;

        std::uintptr_t signalConnector(lua_State* L, int idx) noexcept {
            const auto ud = reinterpret_cast<std::uintptr_t>(lua_touserdata(L, idx));
            std::uintptr_t c = 0;
            if (!ud || !rdPtr(ud, c) || !plausible(c)) return 0;
            return c;
        }

        bool signalTargets(lua_State* L, int idx,
                           std::uintptr_t& desc, std::uintptr_t& inst) noexcept {
            desc = 0;
            inst = 0;

            if (!sigReady()) return false;

            const auto c = signalConnector(L, idx);
            if (!c) return false;
            if (!rdPtr(c + sigConnDesc(), desc) || !plausible(desc)) return false;
            if (!rdPtr(c + sigConnInst(), inst) || !plausible(inst)) return false;
            return true;
        }

        bool isRemoteEvent(std::uintptr_t desc) noexcept {
            char n[256];
            return typeName(desc, n, sizeof(n)) && std::strstr(n, "RemoteEventDesc") != nullptr;
        }


        // ---- runtime signature-layout calibration ----------------------
        // Everything below is derived by probing signals whose shape we can
        // verify, so the compiled-in offsets are only a fallback:
        //   EventConnector::Descriptor / Instance
        //   EventDescriptor arguments base
        //   SignatureArgument stride / Name / Type
        // The oracle is manufactured: we create the Part ourselves, so its
        // Instance* is known exactly, and Touched's argument count is public
        // API (far more stable than any offset).

        struct SigLayout {
            bool          ok       = false;
            std::uint32_t connDesc = 0;
            std::uint32_t connInst = 0;
            std::uint32_t argsBase = 0;
            std::uint32_t stride   = 0;
            std::uint32_t argName  = 0;
            std::uint32_t argType  = 0;
        };

        SigLayout g_sig;
        int       g_sigTries = 0;

        struct SigProbe {
            std::uintptr_t connector = 0;
            std::uintptr_t instance  = 0;   // 0 when unknown
            int            argc      = 0;
        };

        bool readableName(std::uintptr_t namePtr) noexcept {
            if (!plausible(namePtr)) return false;
            for (const std::uintptr_t inner : { std::uintptr_t(0x00), std::uintptr_t(0x08) }) {
                const auto sv = vel::rbx::readStdString(namePtr + inner);
                if (sv.empty() || sv.size() > 128) continue;
                bool ascii = true;
                for (const char c : sv)
                    if (c < 0x20 || c > 0x7E) { ascii = false; break; }
                if (ascii) return true;
            }
            return false;
        }

        bool argNameAt(std::uintptr_t slot, std::uint32_t off) noexcept {
            std::uintptr_t p = 0;
            return rdPtr(slot + off, p) && readableName(p);
        }

        bool argTypeAt(std::uintptr_t slot, std::uint32_t off) noexcept {
            std::uintptr_t type = 0;
            if (!rdPtr(slot + off, type) || !plausible(type)) return false;
            char n[128];
            return typeNameOf(type, n, sizeof(n)) && n[0];
        }

        void pushProbeSignal(lua_State* L, const char* service, const char* member) {
            lua_getglobal(L, "game");
            lua_getfield(L, -1, "GetService");
            lua_pushvalue(L, -2);
            lua_pushstring(L, service);
            if (lua_pcall(L, 2, 1, 0) != LUA_OK) { lua_pop(L, 2); lua_pushnil(L); return; }
            lua_getfield(L, -1, member);
            lua_remove(L, -2);
            lua_remove(L, -2);
        }

        void pushFreshPartTouched(lua_State* L, std::uintptr_t& instOut) {
            instOut = 0;
            lua_getglobal(L, "Instance");
            lua_getfield(L, -1, "new");
            lua_remove(L, -2);
            lua_pushstring(L, "Part");
            if (lua_pcall(L, 1, 1, 0) != LUA_OK) { lua_pop(L, 1); lua_pushnil(L); return; }

            if (lua_isuserdata(L, -1))
                if (void* ud = lua_touserdata(L, -1))
                    instOut = *reinterpret_cast<std::uintptr_t*>(ud);

            lua_getfield(L, -1, "Touched");
            lua_remove(L, -2);
        }

        bool collectProbe(lua_State* L, int argc, std::uintptr_t inst,
                          std::vector<SigProbe>& out) {
            // Deliberately NOT gated on isSignal: RBXScriptSignalTag is only
            // populated by the main calibration, which may not have run yet.
            // The argument-count match below is the real validation.
            if (!lua_isuserdata(L, -1)) { lua_pop(L, 1); return false; }
            const auto c = signalConnector(L, -1);
            lua_pop(L, 1);
            if (!c) return false;
            out.push_back(SigProbe{ c, inst, argc });
            return true;
        }

        bool calibrateSignature(lua_State* L) {
            if (g_sig.ok) return true;
            if (g_sigTries >= 25) return false;
            ++g_sigTries;

            const int base = lua_gettop(L);
            std::vector<SigProbe> probes;

            std::uintptr_t partInst = 0;
            pushFreshPartTouched(L, partInst);
            collectProbe(L, 1, partInst, probes);

            pushProbeSignal(L, "RunService", "Stepped");
            collectProbe(L, 2, 0, probes);

            pushProbeSignal(L, "Players", "PlayerAdded");
            collectProbe(L, 1, 0, probes);

            pushProbeSignal(L, "UserInputService", "InputBegan");
            collectProbe(L, 2, 0, probes);

            lua_settop(L, base);

            if (probes.size() < 2) {
                VEL_LOG("[signal] signature calibration: only %zu probe(s)", probes.size());
                return false;
            }

            SigLayout found;

            if (partInst) {
                for (std::uint32_t o = 0; o < 0x80; o += 8) {
                    std::uintptr_t v = 0;
                    if (rdPtr(probes[0].connector + o, v) && v == partInst) {
                        found.connInst = o;
                        break;
                    }
                }
            }

            constexpr std::uint32_t kNameOffs[] = { 0x00, 0x08, 0x10 };
            constexpr std::uint32_t kTypeOffs[] = { 0x00, 0x08, 0x10, 0x18, 0x20 };

            int           bestScore   = 0;
            std::uint32_t bestPenalty = 0xFFFFFFFFu;
            int           countHits   = 0;

            // The descriptor slot is found jointly with the arguments vector:
            // the combination that yields the RIGHT argument count on multiple
            // signals identifies both, with no dependence on RTTI naming.
            for (std::uint32_t connDesc = 0; connDesc <= 0x40; connDesc += 8) {

                std::vector<std::uintptr_t> descs;
                descs.reserve(probes.size());
                bool usable = true;

                for (const auto& p : probes) {
                    std::uintptr_t d = 0;
                    if (!rdPtr(p.connector + connDesc, d) || !plausible(d)) { usable = false; break; }
                    descs.push_back(d);
                }
                if (!usable) continue;

                for (std::uint32_t argsBase = 0x18; argsBase <= 0x100; argsBase += 8) {
                    for (std::uint32_t stride = 0x40; stride <= 0xC0; stride += 8) {

                        std::vector<std::pair<std::uintptr_t, int>> spans;
                        bool countsMatch = true;

                        for (std::size_t i = 0; i < probes.size(); ++i) {
                            std::uintptr_t b = 0, e = 0;
                            if (!rdPtr(descs[i] + argsBase, b) ||
                                !rdPtr(descs[i] + argsBase + sizeof(void*), e) ||
                                !b || !e || e < b) { countsMatch = false; break; }

                            const auto span = e - b;
                            if (span % stride) { countsMatch = false; break; }
                            if (static_cast<int>(span / stride) != probes[i].argc) {
                                countsMatch = false;
                                break;
                            }
                            spans.emplace_back(b, probes[i].argc);
                        }

                        if (!countsMatch || spans.size() != probes.size()) continue;
                        ++countHits;

                        for (const auto nameOff : kNameOffs) {
                            for (const auto typeOff : kTypeOffs) {
                                if (nameOff == typeOff) continue;
                                if (nameOff + 8 > stride || typeOff + 8 > stride) continue;

                                int score = 0;
                                for (const auto& sp : spans) {
                                    bool all = true;
                                    for (int i = 0; i < sp.second; ++i) {
                                        const auto slot =
                                            sp.first + static_cast<std::uintptr_t>(i) * stride;
                                        if (!argNameAt(slot, nameOff) || !argTypeAt(slot, typeOff)) {
                                            all = false;
                                            break;
                                        }
                                    }
                                    if (all) ++score;
                                }

                                if (score < 2) continue;

                                const std::uint32_t penalty =
                                    connDesc + argsBase + stride + nameOff + typeOff;

                                if (score > bestScore ||
                                    (score == bestScore && penalty < bestPenalty)) {
                                    bestScore      = score;
                                    bestPenalty    = penalty;
                                    found.connDesc = connDesc;
                                    found.argsBase = argsBase;
                                    found.stride   = stride;
                                    found.argName  = nameOff;
                                    found.argType  = typeOff;
                                }
                            }
                        }
                    }
                }
            }

            if (bestScore < 2) {
                VEL_LOG("[signal] signature calibration failed: %zu probes, "
                        "%d layout(s) matched the arg counts, best score %d — "
                        "keeping compiled-in offsets",
                    probes.size(), countHits, bestScore);
                return false;
            }

            found.ok = true;
            g_sig = found;

            VEL_LOG("[signal] signature layout: conn.desc=+0x%X conn.inst=+0x%X "
                    "args=+0x%X stride=0x%X name=+0x%X type=+0x%X (%d/%zu probes)",
                found.connDesc, found.connInst, found.argsBase, found.stride,
                found.argName, found.argType, bestScore, probes.size());

            return true;
        }

        bool sigReady() noexcept { return g_sig.ok; }

        std::uintptr_t sigConnDesc() noexcept { return g_sig.connDesc; }
        std::uintptr_t sigConnInst() noexcept { return g_sig.connInst; }
        std::uintptr_t sigArgName()  noexcept { return g_sig.argName;  }
        std::uintptr_t sigArgType()  noexcept { return g_sig.argType;  }

        bool argSlotsAt(std::uintptr_t desc, std::uintptr_t base, std::size_t stride,
                        std::vector<std::uintptr_t>& out) noexcept {
            std::uintptr_t begin = 0, end = 0;
            if (!rdPtr(desc + base, begin)) return false;
            if (!rdPtr(desc + base + sizeof(void*), end)) return false;

            if (!begin && !end) { out.clear(); return true; }
            if (!plausible(begin) || !plausible(end) || end < begin) return false;

            const std::size_t span = end - begin;
            if (span % stride) return false;

            const std::size_t n = span / stride;
            if (n > off::SignatureArgument::MaxArgs) return false;

            std::vector<std::uintptr_t> got;
            got.reserve(n);
            for (std::size_t i = 0; i < n; ++i) {
                const std::uintptr_t slot = begin + i * stride;
                std::uintptr_t t = 0;
                if (!rdPtr(slot + sigArgType(), t) || !plausible(t))
                    return false;
                got.push_back(slot);
            }

            out.swap(got);
            return true;
        }

        bool signatureSlots(std::uintptr_t desc, std::vector<std::uintptr_t>& out) noexcept {
            if (!g_sig.ok) return false;
            return argSlotsAt(desc, g_sig.argsBase, g_sig.stride, out);
        }

        bool signatureTypes(std::uintptr_t desc, std::vector<std::uintptr_t>& out) noexcept {
            std::vector<std::uintptr_t> slots;
            if (!signatureSlots(desc, slots)) return false;

            std::vector<std::uintptr_t> types;
            types.reserve(slots.size());
            for (const auto slot : slots) {
                std::uintptr_t t = 0;
                if (!rdPtr(slot + sigArgType(), t)) return false;
                types.push_back(t);
            }

            out.swap(types);
            return true;
        }

        bool toVariant(lua_State* L, int idx, RVariant& out) {
            std::memset(&out, 0, sizeof(out));

            return reinterpret_cast<td::RbxLuaArgumentsGet_t>(
                addr::LuaArgumentsGet)(L, idx, &out, true, 0);
        }

        void destroyVariant(RVariant& v) noexcept {
            __try {
                if (v.holder && v.holder->destruct) v.holder->destruct(v.data);
            }
            __except (EXCEPTION_EXECUTE_HANDLER) {}
            v.holder = nullptr;
        }

        bool typeNameOf(std::uintptr_t type, char* buf, std::size_t cap) noexcept {
            buf[0] = '\0';
            if (!type || !plausible(type)) return false;

            std::uintptr_t namePtr = 0;
            if (!rdPtr(type + off::ReflectionType::Name, namePtr) || !plausible(namePtr))
                return false;

            for (const std::uintptr_t inner : { std::uintptr_t(0x00), std::uintptr_t(0x08) }) {
                const auto sv = vel::rbx::readStdString(namePtr + inner);
                if (sv.empty() || sv.size() >= cap) continue;

                bool ascii = true;
                for (const char c : sv)
                    if (c < 0x20 || c > 0x7E) { ascii = false; break; }
                if (!ascii) continue;

                std::memcpy(buf, sv.data(), sv.size());
                buf[sv.size()] = '\0';
                return true;
            }
            return false;
        }

        bool asciiCopy(std::string_view sv, char* buf, std::size_t cap) noexcept {
            if (sv.empty() || sv.size() >= cap) return false;
            for (const char c : sv)
                if (c < 0x20 || c > 0x7E) return false;
            std::memcpy(buf, sv.data(), sv.size());
            buf[sv.size()] = '\0';
            return true;
        }

        bool nameFieldAt(std::uintptr_t field, char* buf, std::size_t cap) noexcept {
            buf[0] = '\0';
            if (!field || !plausible(field)) return false;

            std::uintptr_t interned = 0;
            if (rdPtr(field, interned) && plausible(interned))
                for (const std::uintptr_t inner : { std::uintptr_t(0x00), std::uintptr_t(0x08) })
                    if (asciiCopy(vel::rbx::readStdString(interned + inner), buf, cap))
                        return true;

            return asciiCopy(vel::rbx::readStdString(field), buf, cap);
        }

        bool coerceVariant(lua_State* L, int idx, std::uintptr_t want, RVariant& v,
                           char* nameOut, std::size_t nameCap) noexcept {
            typeNameOf(want, nameOut, nameCap);
            if (!want || v.type == want) return false;

            const int t = lua_type(L, idx);
            if (t != LUA_TNUMBER && t != LUA_TBOOLEAN) return false;
            if (!nameOut[0]) return false;

            const double d = lua_tonumber(L, idx);

            if (std::strcmp(nameOut, "float") == 0) {
                v.type = want;
                *reinterpret_cast<float*>(v.data) = static_cast<float>(d);
                return true;
            }
            if (std::strcmp(nameOut, "double") == 0) {
                v.type = want;
                *reinterpret_cast<double*>(v.data) = d;
                return true;
            }
            if (std::strcmp(nameOut, "int") == 0) {
                v.type = want;
                *reinterpret_cast<std::int32_t*>(v.data) = static_cast<std::int32_t>(std::llround(d));
                return true;
            }
            if (std::strcmp(nameOut, "int64") == 0) {
                v.type = want;
                *reinterpret_cast<std::int64_t*>(v.data) = static_cast<std::int64_t>(std::llround(d));
                return true;
            }
            if (std::strcmp(nameOut, "bool") == 0) {
                v.type = want;
                *reinterpret_cast<bool*>(v.data) = lua_toboolean(L, idx) != 0;
                return true;
            }
            return false;
        }

        bool raiseGuarded(std::uintptr_t inst, std::uintptr_t desc, void* vec) noexcept {
            __try {
                const auto vft = *reinterpret_cast<const std::uintptr_t*>(inst);
                if (!vft) return false;

                const auto fn = *reinterpret_cast<td::RbxRaiseEventInvocation_t*>(
                    vft + off::InstanceVft::RaiseEventInvocation);
                if (!fn) return false;

                InvokeOptions opts{};
                fn(inst, desc, vec, &opts);
                return true;
            }
            __except (EXCEPTION_EXECUTE_HANDLER) { return false; }
        }

        bool isSignal(lua_State* L, int idx) {
            if (lua_type(L, idx) != LUA_TUSERDATA) return false;
            const auto tag = vel::rbx::client::UDataTags::RBXScriptSignalTag;
            return tag != 0 && lua_userdatatag(L, idx) == tag;
        }

        ConnWrap* wrapAt(lua_State* L, int idx) {
            return static_cast<ConnWrap*>(luaL_checkudata(L, idx, kConnMeta));
        }

        bool valid(const ConnWrap* w) noexcept {
            return w && w->node && g_lay.ok &&
                   w->epoch == g_epoch.load(std::memory_order_acquire);
        }

        std::uintptr_t wrapperOf(const ConnWrap* w, bool& hasFunction) noexcept {
            hasFunction = false;
            return valid(w) ? wrapperOfNode(w->node, hasFunction) : 0;
        }

        bool liveRefOfNode(std::uintptr_t node, std::uintptr_t& lr) noexcept {
            lr = 0;
            if (!g_lay.liveRef) return false;
            bool hasFn = false;
            const auto wp = wrapperOfNode(node, hasFn);
            if (!wp || !hasFn) return false;
            if (!rdPtr(wp + g_lay.liveRef, lr) || !plausible(lr)) { lr = 0; return false; }
            return true;
        }

        bool liveRefOf(const ConnWrap* w, std::uintptr_t& lr) noexcept {
            lr = 0;
            return valid(w) && liveRefOfNode(w->node, lr);
        }

        std::uintptr_t mainThreadOf(lua_State* S) noexcept {
            if (!S) return 0;
            __try {
                global_State* g = S->global;
                if (!g) return 0;
                return reinterpret_cast<std::uintptr_t>(g->mainthread);
            }
            __except (EXCEPTION_EXECUTE_HANDLER) { return 0; }
        }

        bool sameVm(lua_State* L, std::uintptr_t lr) noexcept {
            std::uintptr_t st = 0;
            if (!rdPtr(lr + off::LiveLuaRef::Thread, st) || !st) return false;
            const auto a = mainThreadOf(reinterpret_cast<lua_State*>(st));
            const auto b = mainThreadOf(L);
            return a != 0 && b != 0 && a == b;
        }

        bool isOnceSlot(std::uintptr_t node) noexcept {
            if (!g_lay.once) return false;
            bool hasFn = false;
            const auto wp = wrapperOfNode(node, hasFn);
            if (!wp || !hasFn) return false;
            std::uint8_t f = 0;
            return rdU8(wp + g_lay.once, f) && f != 0;
        }

        void disconnectIfLinked(std::uintptr_t holder, std::uintptr_t node) {
            bool linked = false;
            {
                MtxGuard g;
                linked = stillLinked(holder, node);
            }
            if (linked) callDisconnect(node);
        }

        bool nodeLinked(std::uintptr_t holder, std::uintptr_t node) noexcept {
            MtxGuard g;
            return stillLinked(holder, node);
        }

        bool liveNode(const ConnWrap* w) noexcept {
            return valid(w) && nodeLinked(w->holder, w->node);
        }

        struct SavedCall { std::uintptr_t holder; std::uintptr_t node; std::uintptr_t call; };
        SavedCall g_saved[64]{};

        void rememberCall(std::uintptr_t holder, std::uintptr_t node,
                          std::uintptr_t call) noexcept {
            for (auto& e : g_saved)
                if (e.node == node) { e.holder = holder; e.call = call; return; }
            for (auto& e : g_saved)
                if (!e.node) { e.holder = holder; e.node = node; e.call = call; return; }

            VEL_LOG("[signal] saved-call table full, Disable will not be restorable");
        }

        std::uintptr_t recallCall(std::uintptr_t node) noexcept {
            for (const auto& e : g_saved) if (e.node == node) return e.call;
            return 0;
        }

        void forgetCall(std::uintptr_t node) noexcept {
            for (auto& e : g_saved)
                if (e.node == node) { e.holder = 0; e.node = 0; e.call = 0; return; }
        }

        void restoreDisabled() noexcept {
            if (!g_lay.ok || !g_lay.call) return;

            MtxGuard g;
            if (!g.held) return;

            for (auto& e : g_saved) {
                if (!e.node || !e.call) continue;
                if (!stillLinked(e.holder, e.node)) continue;

                std::uintptr_t cur = 0;
                if (!rdPtr(e.node + g_lay.call, cur)) continue;
                if (cur != reinterpret_cast<std::uintptr_t>(&noopThunk)) continue;

                wrPtr(e.node + g_lay.call, e.call);
            }
        }

        int conn_disconnect(lua_State* L) {
            ConnWrap* w = wrapAt(L, 1);
            if (!valid(w)) return 0;

            bool linked = false;
            {
                MtxGuard g;
                linked = stillLinked(w->holder, w->node);
            }
            if (linked) {
                callDisconnect(w->node);
                forgetCall(w->node);
            }
            return 0;
        }

        int conn_disable(lua_State* L) {
            ConnWrap* w = wrapAt(L, 1);
            if (!valid(w) || !g_lay.call) return 0;

            MtxGuard g;
            std::uintptr_t cur = 0;
            if (g.held && stillLinked(w->holder, w->node) &&
                rdPtr(w->node + g_lay.call, cur) &&
                cur != reinterpret_cast<std::uintptr_t>(&noopThunk) &&
                wrPtr(w->node + g_lay.call,
                      reinterpret_cast<std::uintptr_t>(&noopThunk))) {
                w->savedCall = cur;
                rememberCall(w->holder, w->node, cur);
            }
            return 0;
        }

        int conn_enable(lua_State* L) {
            ConnWrap* w = wrapAt(L, 1);
            if (!valid(w) || !g_lay.call) return 0;

            const std::uintptr_t restore =
                w->savedCall ? w->savedCall : recallCall(w->node);
            if (!restore) return 0;

            MtxGuard g;
            std::uintptr_t cur = 0;
            if (g.held && stillLinked(w->holder, w->node) &&
                rdPtr(w->node + g_lay.call, cur) &&
                cur == reinterpret_cast<std::uintptr_t>(&noopThunk) &&
                wrPtr(w->node + g_lay.call, restore)) {
                w->savedCall = 0;
                forgetCall(w->node);
            }
            return 0;
        }

        bool lifecycleOpen(std::uintptr_t sc) noexcept {
            if (!sc) return false;

            // Offset 0 means "not configured for this client build" — reading
            // there yields the vtable pointer's low dword, so gating on it would
            // silently disable every resume path. Treat unconfigured as open.
            if (!off::ScriptContext::Lifecycle) return true;

            // Match the engine: resume errors out at >= 3, so anything below
            // that is resumable. Requiring == 1 rejected states it accepts.
            std::int32_t life = -1;
            return rdI32(sc + off::ScriptContext::Lifecycle, life)
                && life >= 0
                && life < off::ScriptContext::LifecycleClosed;
        }

        std::uintptr_t scriptContextOf(lua_State* L) noexcept {
            if (!L) return 0;

            // Roblox stores scriptcontext in TWO places on RbxExtraSpace:
            //   * +0x58 direct shortcut - populated for script-owned threads
            //     (LocalScript / ModuleScript / Script / Actor VM) but NOT for
            //     threads created via lua_newthread() from C (Roblox's userthread
            //     callback only fills the Shared block, not the shortcut). This
            //     bit us in emitOn where a synthetic T thread had a null +0x58
            //     even though it was on the game thread.
            //   * +0x18 Shared* -> Shared+0x10 = scriptContext. This is the
            //     authoritative field; the +0x58 shortcut caches it.
            // Try the shortcut first (cheap, one indirection), fall back to
            // the Shared block if it's null.
            std::uintptr_t sc = 0;
            __try {
                const auto es = L->userdata;
                if (es) {
                    sc = es->Shared->scriptContext;
                }
            }
            __except (EXCEPTION_EXECUTE_HANDLER) { sc = 0; }

            if (!plausible(sc) || !lifecycleOpen(sc)) return 0;
            return sc;
        }

        int resumeThread(std::uintptr_t sc, lua_State* T, int nargs,
                         unsigned char errFlag, const void* errMsg) {
            if (off::LiveLuaRef::Thread != offsetof(ResumeRef, thread)) {
                VEL_LOG("[signal] resume: LiveLuaRef::Thread moved to +0x%X, refusing",
                    (unsigned)off::LiveLuaRef::Thread);
                return -1;
            }

            ResumeRef ref{};
            ref.tag    = static_cast<std::uintptr_t>(-1);
            ref.thread = T;

            void* pair[2] = { &ref, nullptr };
            ResumeResult out{};

            reinterpret_cast<td::RbxScriptContextResume_t>(addr::ScriptContextResume)(
                reinterpret_cast<void*>(sc + off::ScriptContext::ResumeBias),
                &out, pair, nargs, errFlag, errMsg);

            return out.outcome;
        }

        void resumeLater(std::uintptr_t sc, lua_State* main, lua_State* T,
                         int nargs, int tref, std::uint64_t epoch,
                         std::uintptr_t holder, std::uintptr_t node, bool once) {
            const std::uint64_t gen0 = vel::rbx::teleport::currentGeneration();

            vel::rbx::TaskScheduler::instance().post(
                [sc, main, T, nargs, tref, epoch, gen0, holder, node, once] {
                    if (vel::rbx::teleport::currentGeneration() != gen0) return;
                    if (g_epoch.load(std::memory_order_acquire) != epoch) return;
                    if (lifecycleOpen(sc)) {
                        try {
                            resumeThread(sc, T, nargs, 0, nullptr);
                            if (once) disconnectIfLinked(holder, node);
                        }
                        catch (...) {}
                    }
                    lua_unref(main, tref);
                });
        }

        lua_State* waitThreadOf(std::uintptr_t node) noexcept {
            if (!g_lay.waitThread) return nullptr;

            bool hasFn = false;
            const auto wp = wrapperOfNode(node, hasFn);
            if (!wp || hasFn) return nullptr;

            std::uintptr_t slot = 0, th = 0;
            if (!rdPtr(wp + g_lay.waitThread, slot) || !slot) return nullptr;

            th = slot;
            if (g_lay.waitIndirect && !rdPtr(slot + off::LiveLuaRef::Thread, th)) return nullptr;
            if (!th || !plausible(th)) return nullptr;

            return reinterpret_cast<lua_State*>(th);
        }

        enum class Fired { Ok, NoFunction, Foreign, Expired };

        Fired fireWaiter(lua_State* L, std::uintptr_t sc, lua_State* main,
                         std::uintptr_t holder, std::uintptr_t node,
                         int argBase, int nargs, bool deferred) {
            lua_State* const T = waitThreadOf(node);
            if (!T) return Fired::NoFunction;

            const auto mt = mainThreadOf(T);
            if (!mt) return Fired::Foreign;

            // A :Wait() issued from an actor VM parks its thread on that VM.
            // Marshal the arguments across and resume it there — moving them
            // with lua_xmove would be undefined across global_States.
            if (mt != mainThreadOf(L)) {
                auto* fmain = reinterpret_cast<lua_State*>(mt);

                if (lua_costatus(fmain, T) != LUA_COSUS) return Fired::Expired;
                if (!lua_checkstack(T, nargs + 1))        return Fired::Expired;

                {
                    vel::crossvm::ArgBatch batch(T);
                    for (int i = 0; i < nargs; ++i) batch.push(L, argBase + i);
                }

                const auto fsc = scriptContextOf(T);
                if (fsc) resumeThread(fsc, T, nargs, 0, nullptr);
                else     lua_resume(T, fmain, nargs);

                disconnectIfLinked(holder, node);
                return Fired::Ok;
            }

            if (lua_costatus(L, T) != LUA_COSUS) return Fired::Expired;
            if (!lua_checkstack(T, nargs + 1)) return Fired::Expired;

            if (!pushThread(L, T)) return Fired::Expired;
            const int tref = lua_ref(L, -1);
            lua_pop(L, 1);

            for (int i = 0; i < nargs; ++i) lua_pushvalue(L, argBase + i);
            lua_xmove(L, T, nargs);

            if (deferred) {
                resumeLater(sc, main, T, nargs, tref,
                            g_epoch.load(std::memory_order_acquire), holder, node, true);
                return Fired::Ok;
            }

            const int outcome = resumeThread(sc, T, nargs, 0, nullptr);
            lua_unref(L, tref);
            disconnectIfLinked(holder, node);

            if (outcome == 2) VEL_LOG("[signal] fire: waiter errored");
            return Fired::Ok;
        }

        // A connection registered from an actor VM lives on a different
        // global_State. lua_xmove/lua_resume across VMs is undefined, so the
        // handler runs on a thread created on ITS OWN VM with the arguments
        // marshalled across instead of moved.
        Fired fireForeign(lua_State* L, std::uintptr_t lr, std::uintptr_t holder,
                          std::uintptr_t node, int argBase, int nargs) {
            std::uintptr_t st = 0;
            if (!rdPtr(lr + off::LiveLuaRef::Thread, st) || !st) return Fired::Foreign;

            auto* foreign = reinterpret_cast<lua_State*>(st);
            auto* fmain = reinterpret_cast<lua_State*>(mainThreadOf(foreign));
            if (!fmain) return Fired::Foreign;

            std::int32_t objId = 0;
            if (!rdI32(lr + off::LiveLuaRef::ObjectRef, objId) || objId <= 0)
                return Fired::Expired;

            const bool once = isOnceSlot(node);

            lua_State* co = lua_newthread(fmain);
            if (!co) return Fired::Foreign;

            const int coRef = lua_ref(fmain, -1);
            lua_pop(fmain, 1);

            lua_getref(co, objId);
            if (!lua_isfunction(co, -1)) {
                lua_settop(co, 0);
                lua_unref(fmain, coRef);
                return Fired::Expired;
            }

            {
                vel::crossvm::ArgBatch batch(co);
                for (int i = 0; i < nargs; ++i) batch.push(L, argBase + i);
            }

            const int status = lua_resume(co, fmain, nargs);
            lua_unref(fmain, coRef);

            if (once) disconnectIfLinked(holder, node);

            if (status != LUA_OK && status != LUA_YIELD) {
                const char* err = lua_tostring(co, -1);
                VEL_LOG("[signal] foreign handler errored: %s", err ? err : "?");
            }

            return Fired::Ok;
        }

        Fired fireNode(lua_State* L, std::uintptr_t sc, lua_State* main,
                       std::uintptr_t holder, std::uintptr_t node,
                       int argBase, int nargs, bool deferred, bool allowWait) {
            std::uintptr_t lr = 0;
            if (!liveRefOfNode(node, lr)) {
                if (allowWait)
                    return fireWaiter(L, sc, main, holder, node, argBase, nargs, deferred);
                return Fired::NoFunction;
            }
            if (!sameVm(L, lr))
                return fireForeign(L, lr, holder, node, argBase, nargs);

            std::int32_t objId = 0;
            if (!rdI32(lr + off::LiveLuaRef::ObjectRef, objId) || objId <= 0)
                return Fired::Expired;

            const bool once = isOnceSlot(node);

            lua_getref(L, objId);
            if (!lua_isfunction(L, -1)) { lua_pop(L, 1); return Fired::Expired; }
            for (int i = 0; i < nargs; ++i) lua_pushvalue(L, argBase + i);

            lua_State* T = lua_newthread(L);
            const int tref = lua_ref(L, -1);
            lua_pop(L, 1);

            lua_xmove(L, T, 1 + nargs);

            if (deferred) {
                resumeLater(sc, main, T, nargs, tref,
                            g_epoch.load(std::memory_order_acquire), holder, node, once);
                return Fired::Ok;
            }

            const int outcome = resumeThread(sc, T, nargs, 0, nullptr);
            lua_unref(L, tref);

            if (once) disconnectIfLinked(holder, node);
            if (outcome == 2) VEL_LOG("[signal] fire: handler errored");
            return Fired::Ok;
        }

        bool fireContext(lua_State* L, const char* how, bool deferred,
                         std::uintptr_t& sc, lua_State*& main) {
            VEL_LOG("fireContext[%s]: enter L=%p userdata=%p",
                    how, (void*)L, (void*)(L ? L->userdata : nullptr));

            sc = scriptContextOf(L);
            VEL_LOG("fireContext[%s]: scriptContextOf -> 0x%llX",
                    how, (unsigned long long)sc);
            if (!sc) luaL_error(L, "%s: ScriptContext is not open", how);

            const auto mtRaw = mainThreadOf(L);
            main = reinterpret_cast<lua_State*>(mtRaw);
            VEL_LOG("fireContext[%s]: mainThreadOf -> 0x%llX",
                    how, (unsigned long long)mtRaw);
            if (deferred) {
                if (!vel::rbx::TaskScheduler::instance().alive())
                    luaL_error(L, "%s: the scheduler is not running", how);
                if (!main) luaL_error(L, "%s: the VM is closing", how);
            }
            return true;
        }

        int fireOrDefer(lua_State* L, bool deferred) {
            const char* how = deferred ? "Defer" : "Fire";

            ConnWrap* w = wrapAt(L, 1);
            if (!liveNode(w)) luaL_error(L, "connection is no longer valid");

            std::uintptr_t sc = 0;
            lua_State* main = nullptr;
            fireContext(L, how, deferred, sc, main);

            const int nargs = lua_gettop(L) - 1;

            switch (fireNode(L, sc, main, w->holder, w->node, 2, nargs, deferred, false)) {
            case Fired::NoFunction:
                luaL_error(L, "connection has no Lua function to %s", how);
                break;
            case Fired::Foreign:
                luaL_error(L, "cannot %s a connection owned by a foreign state", how);
                break;
            case Fired::Expired:
                luaL_error(L, "connection function has expired");
                break;
            default:
                break;
            }
            return 0;
        }

        int conn_fire(lua_State* L)  { return fireOrDefer(L, false); }
        int conn_defer(lua_State* L) { return fireOrDefer(L, true); }

        int conn_index(lua_State* L) {
            ConnWrap* w = wrapAt(L, 1);
            const char* key = luaL_checkstring(L, 2);

            if (std::strcmp(key, "Disconnect") == 0) { lua_pushcclosure(L, conn_disconnect, nullptr, 0); return 1; }
            if (std::strcmp(key, "Disable")    == 0) { lua_pushcclosure(L, conn_disable,    nullptr, 0); return 1; }
            if (std::strcmp(key, "Enable")     == 0) { lua_pushcclosure(L, conn_enable,     nullptr, 0); return 1; }
            if (std::strcmp(key, "Fire")       == 0) { lua_pushcclosure(L, conn_fire,       nullptr, 0); return 1; }
            if (std::strcmp(key, "Defer")      == 0) { lua_pushcclosure(L, conn_defer,      nullptr, 0); return 1; }

            if (std::strcmp(key, "Enabled") == 0) {
                bool on = false;
                if (liveNode(w)) {
                    std::uintptr_t owner = 0;
                    rdPtr(w->node + g_lay.owner, owner);
                    if (g_lay.call) {
                        std::uintptr_t call = 0;
                        rdPtr(w->node + g_lay.call, call);
                        on = owner != 0 &&
                             call != reinterpret_cast<std::uintptr_t>(&noopThunk);
                    } else {
                        on = owner != 0;
                    }
                }
                lua_pushboolean(L, on);
                return 1;
            }

            if (std::strcmp(key, "LuaConnection") == 0) {
                bool hasFn = false;
                lua_pushboolean(L, liveNode(w) && wrapperOf(w, hasFn) != 0);
                return 1;
            }

            if (std::strcmp(key, "ForeignState") == 0) {
                bool foreign = false;
                if (liveNode(w)) {
                    bool hasFn = false;
                    if (!wrapperOf(w, hasFn)) foreign = true;
                    else {
                        std::uintptr_t lr = 0, st = 0;
                        if (liveRefOf(w, lr) &&
                            rdPtr(lr + off::LiveLuaRef::Thread, st) && st) {
                            const auto mine = mainThreadOf(L);
                            const auto theirs =
                                mainThreadOf(reinterpret_cast<lua_State*>(st));
                            foreign = mine && theirs && mine != theirs;
                        }
                    }
                }
                lua_pushboolean(L, foreign);
                return 1;
            }

            if (std::strcmp(key, "Function") == 0 || std::strcmp(key, "Thread") == 0) {
                const bool wantFn = key[0] == 'F';
                std::uintptr_t lr = 0;
                if (liveNode(w) && liveRefOf(w, lr) && sameVm(L, lr)) {
                    std::int32_t id = 0;
                    const auto fieldOff = wantFn ? off::LiveLuaRef::ObjectRef
                                                 : off::LiveLuaRef::ThreadId;
                    if (rdI32(lr + fieldOff, id) && id > 0) {
                        lua_getref(L, id);
                        if ((wantFn && lua_isfunction(L, -1)) ||
                            (!wantFn && lua_isthread(L, -1))) return 1;
                        lua_pop(L, 1);
                    }
                }

                if (!wantFn && liveNode(w) && pushThread(L, waitThreadOf(w->node)))
                    return 1;

                lua_pushnil(L);
                return 1;
            }

            lua_pushnil(L);
            return 1;
        }

        int conn_newindex(lua_State*) { return 0; }

        int fireSignalImpl(lua_State* L, bool deferred) {
            const char* how = deferred ? "defersignal" : "firesignal";
            VEL_LOG("[%s] enter: top=%d", how, lua_gettop(L));

            luaL_checktype(L, 1, LUA_TUSERDATA);
            if (vel::rbx::client::UDataTags::RBXScriptSignalTag && !isSignal(L, 1))
                luaL_typeerrorL(L, 1, "RBXScriptSignal");
            VEL_LOG("[%s] pass tag check", how);

            if (!calibrate(L)) { VEL_LOG("[%s] calibrate returned false", how); return 0; }
            calibrateWait(L);
            VEL_LOG("[%s] calibrated", how);

            if (!isSignal(L, 1)) luaL_typeerrorL(L, 1, "RBXScriptSignal");
            VEL_LOG("[%s] isSignal ok", how);

            std::uintptr_t sc = 0;
            lua_State* main = nullptr;
            fireContext(L, how, deferred, sc, main);
            VEL_LOG("[%s] fireContext -> sc=0x%llX main=%p", how,
                    (unsigned long long)sc, (void*)main);

            const int nargs = lua_gettop(L) - 1;
            VEL_LOG("[%s] nargs=%d", how, nargs);

            std::uintptr_t holder = 0;
            std::vector<std::uintptr_t> nodes;
            const bool gotHolder = holderForSignal(L, 1, holder);
            VEL_LOG("[%s] holderForSignal=%d holder=0x%llX", how,
                    (int)gotHolder, (unsigned long long)holder);
            if (gotHolder && holder) {
                MtxGuard g;
                VEL_LOG("[%s] mtx.held=%d", how, (int)g.held);
                walkLocked(holder, nodes);
            }
            VEL_LOG("[%s] walked, nodes=%zu", how, nodes.size());

            for (const auto n : nodes) {
                if (!nodeLinked(holder, n)) continue;
                VEL_LOG("[%s] firing node 0x%llX", how, (unsigned long long)n);
                fireNode(L, sc, main, holder, n, 2, nargs, deferred, true);
            }
            VEL_LOG("[%s] done", how);
            return 0;
        }

        void ensureMeta(lua_State* L) {
            if (luaL_newmetatable(L, kConnMeta)) {
                RegisterFunctionInTable(L, conn_index,    "__index");
                RegisterFunctionInTable(L, conn_newindex, "__newindex");
                lua_pushstring(L, "Connection");
                lua_setfield(L, -2, "__type");
                lua_pushboolean(L, 0);
                lua_setfield(L, -2, "__metatable");
            }
            lua_pop(L, 1);
        }

    }

    namespace {

        constexpr int kMouseClick      = 0;
        constexpr int kMouseHoverEnter = 1;
        constexpr int kMouseHoverLeave = 2;
        constexpr int kRightMouseClick = 3;

        bool pushLocalPlayer(lua_State* L) {
            lua_getglobal(L, "game");
            if (!lua_isuserdata(L, -1)) { lua_pop(L, 1); return false; }

            lua_getfield(L, -1, "GetService");
            if (!lua_isfunction(L, -1)) { lua_pop(L, 2); return false; }

            lua_pushvalue(L, -2);
            lua_pushstring(L, "Players");
            if (lua_pcall(L, 2, 1, 0) != LUA_OK) { lua_pop(L, 2); return false; }

            lua_getfield(L, -1, "LocalPlayer");
            lua_remove(L, -2);
            lua_remove(L, -2);

            if (!lua_isuserdata(L, -1)) { lua_pop(L, 1); return false; }
            return true;
        }

        bool instanceIsA(lua_State* L, int idx, const char* klass) {
            lua_getfield(L, idx, "IsA");
            if (!lua_isfunction(L, -1)) { lua_pop(L, 1); return false; }

            lua_pushvalue(L, idx);
            lua_pushstring(L, klass);
            if (lua_pcall(L, 2, 1, 0) != LUA_OK) { lua_pop(L, 1); return false; }

            const bool ok = lua_toboolean(L, -1) != 0;
            lua_pop(L, 1);
            return ok;
        }

        bool emitOn(lua_State* L, int instIdx, const char* member,
                    lua_CFunction fn, const int* action) {
            VEL_LOG("emitOn[%s]: begin (instIdx=%d, action=%s)",
                    member, instIdx, action ? "yes" : "nil");

            calibrate(L);
            VEL_LOG("emitOn[%s]: after calibrate", member);
            calibrateWait(L);
            VEL_LOG("emitOn[%s]: after calibrateWait", member);

            const int base = lua_gettop(L);
            VEL_LOG("emitOn[%s]: base=%d", member, base);

            lua_State* T = lua_newthread(L);
            VEL_LOG("emitOn[%s]: newthread T=%p, L top=%d", member, (void*)T, lua_gettop(L));

            bool ok = false;
            lua_getfield(L, instIdx, member);
            VEL_LOG("emitOn[%s]: getfield member -> type=%d", member, lua_type(L, -1));

            const bool isSig = isSignal(L, -1);
            VEL_LOG("emitOn[%s]: isSignal=%d", member, (int)isSig);

            if (isSig) {
                const bool hasLP = pushLocalPlayer(L);
                VEL_LOG("emitOn[%s]: pushLocalPlayer=%d, L top=%d",
                        member, (int)hasLP, lua_gettop(L));
                if (hasLP) {
                    if (action) lua_pushinteger(L, *action);
                    const int nargs = action ? 3 : 2;
                    // Any luaL_error inside `fn` would longjmp - and T has no
                    // protected frame because we didn't invoke fn through the
                    // Luau call machinery. Push fn as a C closure at T[1] and
                    // pcall it so errors turn into a status code instead of a
                    // longjmp-into-nowhere crash.
                    lua_pushcclosure(T, fn, member, 0);
                    VEL_LOG("emitOn[%s]: pushed fn on T, top=%d", member, lua_gettop(T));
                    VEL_LOG("emitOn[%s]: about to xmove %d values -> T", member, nargs);
                    lua_xmove(L, T, nargs);
                    VEL_LOG("emitOn[%s]: post-xmove T top=%d, L top=%d",
                            member, lua_gettop(T), lua_gettop(L));

                    VEL_LOG("emitOn[%s]: pcall fn(T, %d)", member, nargs);
                    const int st = lua_pcall(T, nargs, 0, 0);
                    if (st != LUA_OK) {
                        const char* err = lua_tostring(T, -1);
                        VEL_LOG("emitOn[%s]: pcall status=%d err=%s",
                                member, st, err ? err : "(nil)");
                        lua_settop(T, 0);
                    } else {
                        VEL_LOG("emitOn[%s]: pcall ok, T top=%d",
                                member, lua_gettop(T));
                        lua_settop(T, 0);
                    }
                    ok = true;
                }
            }

            lua_settop(L, base);
            VEL_LOG("emitOn[%s]: end (ok=%d)", member, (int)ok);
            return ok;
        }

    }

    int rbx_cansignalreplicate(lua_State* L) {
        luaL_checktype(L, 1, LUA_TUSERDATA);

        if (!calibrate(L)) { lua_pushboolean(L, false); return 1; }
        if (!isSignal(L, 1)) luaL_typeerrorL(L, 1, "RBXScriptSignal");

        std::uintptr_t desc = 0, inst = 0;
        lua_pushboolean(L, signalTargets(L, 1, desc, inst) && isRemoteEvent(desc));
        return 1;
    }

    int rbx_replicatesignal(lua_State* L) {
        luaL_checktype(L, 1, LUA_TUSERDATA);

        if (!calibrate(L)) luaL_error(L, "replicatesignal: signal layout unavailable");
        if (!isSignal(L, 1)) luaL_typeerrorL(L, 1, "RBXScriptSignal");

        std::uintptr_t desc = 0, inst = 0;
        if (!signalTargets(L, 1, desc, inst))
            luaL_argerror(L, 1, "invalid signal");
        if (!isRemoteEvent(desc))
            luaL_error(L, "signal is not replicateable");

        std::vector<std::uintptr_t> types;
        if (!signatureTypes(desc, types))
            luaL_error(L, "replicatesignal: could not read the signal's signature");

        const int argc = lua_gettop(L) - 1;
        if (argc < static_cast<int>(types.size()))
            luaL_error(L, "Requires more arguments");
        if (argc > static_cast<int>(types.size()))
            luaL_error(L, "Requires less arguments");

        std::vector<RVariant> variants(types.size());
        for (std::size_t i = 0; i < types.size(); ++i) {
            const int idx = 2 + static_cast<int>(i);
            toVariant(L, idx, variants[i]);

            char tn[96] = "";
            coerceVariant(L, idx, types[i], variants[i], tn, sizeof(tn));

            if (variants[i].type != types[i]) {
                for (auto& v : variants) destroyVariant(v);
                luaL_error(L, "replicatesignal: argument %d is a %s, expected %s",
                    (int)i + 1, luaL_typename(L, idx), tn[0] ? tn : "?");
            }
        }

        const bool ok = raiseGuarded(inst, desc, &variants);

        for (auto& v : variants) destroyVariant(v);

        if (!ok) luaL_error(L, "replicatesignal: the engine rejected the invocation");
        return 0;
    }

    int rbx_firesignal(lua_State* L) {
        return fireSignalImpl(L, false);
    }

    int rbx_defersignal(lua_State* L) {
        return fireSignalImpl(L, true);
    }

    int rbx_fireclickdetector(lua_State* L) {
        luaL_checktype(L, 1, LUA_TUSERDATA);
        if (!vel::utils::isInstance(L, 1)) luaL_argerror(L, 1, "Instance expected");
        if (!instanceIsA(L, 1, "ClickDetector"))
            luaL_argerror(L, 1, "ClickDetector expected");

        const char* raw = luaL_optstring(L, 3, "mouseclick");

        VEL_LOG("fireclickdetector 1");

        char opt[64];
        std::size_t n = 0;
        for (; raw[n] && n + 1 < sizeof(opt); ++n)
            opt[n] = static_cast<char>(std::tolower(static_cast<unsigned char>(raw[n])));
        opt[n] = '\0';
        VEL_LOG("fireclickdetector 2");

        const char* member = nullptr;
        int action = 0;
        if (std::strcmp(opt, "mouseclick") == 0) {
            member = "MouseClick";      action = kMouseClick;
        }
        else if (std::strcmp(opt, "rightmouseclick") == 0) {
            member = "RightMouseClick"; action = kRightMouseClick;
        }
        else if (std::strcmp(opt, "mousehoverenter") == 0) {
            member = "MouseHoverEnter"; action = kMouseHoverEnter;
        }
        else if (std::strcmp(opt, "mousehoverleave") == 0) {
            member = "MouseHoverLeave"; action = kMouseHoverLeave;
        }
        else {
            luaL_argerror(L, 3, "invalid click option");
        }
        VEL_LOG("fireclickdetector 3");

        emitOn(L, 1, member, rbx_firesignal, nullptr);
        VEL_LOG("fireclickdetector 4");
        emitOn(L, 1, "MouseActionReplicated", rbx_replicatesignal, &action);
        VEL_LOG("fireclickdetector 5");
        return 0;
    }

    int rbx_fireproximityprompt(lua_State* L) {
        luaL_checktype(L, 1, LUA_TUSERDATA);
        if (!vel::utils::isInstance(L, 1)) luaL_argerror(L, 1, "Instance expected");
        if (!instanceIsA(L, 1, "ProximityPrompt"))
            luaL_argerror(L, 1, "ProximityPrompt expected");

        emitOn(L, 1, "Triggered",                    rbx_firesignal,      nullptr);
        emitOn(L, 1, "TriggeredActionReplicated",    rbx_replicatesignal, nullptr);
        emitOn(L, 1, "TriggerEnded",                 rbx_firesignal,      nullptr);
        emitOn(L, 1, "TriggerEndedActionReplicated", rbx_replicatesignal, nullptr);
        return 0;
    }

    namespace {

        void pushArgEntry(lua_State* L, bool wantInfo, int idx,
                          const char* name, const char* type) {
            if (wantInfo) {
                lua_createtable(L, 0, 2);
                lua_pushstring(L, name);
                lua_setfield(L, -2, "Name");
                lua_pushstring(L, type);
                lua_setfield(L, -2, "Type");
            }
            else {
                lua_pushstring(L, type);
            }
            lua_rawseti(L, -2, idx);
        }

        void pushSignalArguments(lua_State* L, int idx, bool wantInfo) {
            std::uintptr_t desc = 0, inst = 0;
            std::vector<std::uintptr_t> slots;

            const bool have =
                signalTargets(L, idx, desc, inst) && signatureSlots(desc, slots);

            lua_createtable(L, static_cast<int>(have && !slots.empty() ? slots.size() : 1), 0);

            if (have) {
                int n = 0;
                for (std::size_t i = 0; i < slots.size(); ++i) {
                    char tn[256] = "";
                    char an[256] = "";

                    std::uintptr_t type = 0;
                    if (rdPtr(slots[i] + sigArgType(), type))
                        typeNameOf(type, tn, sizeof(tn));

                    nameFieldAt(slots[i] + sigArgName(), an, sizeof(an));

                    if (!tn[0]) std::snprintf(tn, sizeof(tn), "Variant");
                    if (!an[0]) std::snprintf(an, sizeof(an), "arg%d", static_cast<int>(i) + 1);

                    pushArgEntry(L, wantInfo, ++n, an, tn);
                }
                if (n) return;
            }

            pushArgEntry(L, wantInfo, 1, "arg1", "Variant");
        }

        void requireSignalArg(lua_State* L) {
            luaL_checktype(L, 1, LUA_TUSERDATA);
            calibrate(L);
            if (vel::rbx::client::UDataTags::RBXScriptSignalTag && !isSignal(L, 1))
                luaL_typeerrorL(L, 1, "RBXScriptSignal");
        }

    }

    int rbx_getsignalarguments(lua_State* L) {
        requireSignalArg(L);
        pushSignalArguments(L, 1, false);
        return 1;
    }

    int rbx_getsignalargumentsinfo(lua_State* L) {
        requireSignalArg(L);
        pushSignalArguments(L, 1, true);
        return 1;
    }

    int rbx_getsignalwhitelist(lua_State* L) {
        struct Entry { const char* event; const char* parent; };
        static const Entry kWhitelist[] = {
            { "OnClientEvent",           "RemoteEvent"           },
            { "OnServerEvent",           "RemoteEvent"           },
            { "OnClientInvoke",          "RemoteFunction"        },
            { "OnServerInvoke",          "RemoteFunction"        },
            { "OnClientEventUnreliable", "UnreliableRemoteEvent" },
            { "OnServerEventUnreliable", "UnreliableRemoteEvent" },
        };
        constexpr int kCount = static_cast<int>(sizeof(kWhitelist) / sizeof(kWhitelist[0]));

        lua_createtable(L, kCount, 0);

        for (int i = 0; i < kCount; ++i) {
            lua_createtable(L, 0, 2);
            lua_pushstring(L, kWhitelist[i].event);
            lua_setfield(L, -2, "Event");
            lua_pushstring(L, kWhitelist[i].parent);
            lua_setfield(L, -2, "Parent");
            lua_rawseti(L, -2, i + 1);
        }
        return 1;
    }

#ifdef VEL_LOGGING

    namespace {

        struct BfCandidate {
            std::uint32_t base;
            std::uint32_t stride;
            std::uint32_t nameOff;
            std::uint32_t typeOff;
            std::uint32_t typeNameOff;
            std::uint32_t argCount;
            std::int32_t  score;
            std::vector<std::string> names;
            std::vector<std::string> types;
        };

        constexpr std::uint32_t kBfBaseMin   = 0x18;
        constexpr std::uint32_t kBfBaseMax   = 0x200;
        constexpr std::uint32_t kBfStrideMin = 0x18;
        constexpr std::uint32_t kBfStrideMax = 0x200;
        constexpr std::uintptr_t kBfMaxSpan  = 0x20000;
        constexpr std::uint32_t kBfMaxArgs   = 64;

        constexpr std::uint32_t kBfNameOffs[]     = { 0x00, 0x08, 0x10 };
        constexpr std::uint32_t kBfTypeOffs[]     = { 0x00, 0x08, 0x10, 0x18, 0x20, 0x28, 0x30 };
        constexpr std::uint32_t kBfTypeNameOffs[] = { 0x00, 0x08, 0x10, 0x18, 0x20, 0x28, 0x30 };

        bool bfReadable(std::uintptr_t at) noexcept {
            std::uintptr_t sink = 0;
            return plausible(at) && rdPtr(at, sink);
        }

        std::string bfString(std::uintptr_t field) noexcept {
            char buf[256] = "";
            if (!nameFieldAt(field, buf, sizeof(buf))) return {};
            return std::string(buf);
        }

    }

    int rbx_bruteforce_signal_layout(lua_State* L) {
        requireSignalArg(L);

        std::vector<std::string> expectNames;
        int expectCount = -1;

        if (lua_type(L, 2) == LUA_TNUMBER) {
            expectCount = static_cast<int>(lua_tointeger(L, 2));
        }
        else if (lua_type(L, 2) == LUA_TTABLE) {
            const int n = static_cast<int>(lua_objlen(L, 2));
            for (int i = 1; i <= n; ++i) {
                lua_rawgeti(L, 2, i);
                std::size_t sl = 0;
                const char* s = lua_tolstring(L, -1, &sl);
                expectNames.emplace_back(s ? std::string(s, sl) : std::string());
                lua_pop(L, 1);
            }
            expectCount = static_cast<int>(expectNames.size());
        }

        const auto connector = signalConnector(L, 1);
        std::uintptr_t desc = 0;
        if (!connector || !rdPtr(connector + sigConnDesc(), desc) ||
            !plausible(desc)) {
            lua_pushnil(L);
            return 1;
        }

        std::vector<BfCandidate> found;

        for (std::uint32_t base = kBfBaseMin; base <= kBfBaseMax; base += 8) {
            std::uintptr_t begin = 0, end = 0;
            if (!rdPtr(desc + base, begin) || !rdPtr(desc + base + 8, end)) continue;
            if (!begin || end < begin) continue;

            const std::uintptr_t span = end - begin;
            if (!span || span > kBfMaxSpan) continue;
            if (!bfReadable(begin)) continue;

            for (std::uint32_t stride = kBfStrideMin; stride <= kBfStrideMax; stride += 8) {
                if (span % stride) continue;

                const std::uint32_t argCount = static_cast<std::uint32_t>(span / stride);
                if (!argCount || argCount > kBfMaxArgs) continue;

                for (const std::uint32_t nameOff : kBfNameOffs) {
                    if (nameOff + 8 > stride) continue;

                    for (const std::uint32_t typeOff : kBfTypeOffs) {
                        if (typeOff == nameOff || typeOff + 8 > stride) continue;

                        for (const std::uint32_t tnOff : kBfTypeNameOffs) {
                            BfCandidate c{ base, stride, nameOff, typeOff, tnOff,
                                           argCount, 0, {}, {} };

                            if (expectCount >= 0 &&
                                argCount == static_cast<std::uint32_t>(expectCount))
                                c.score += 100;

                            bool allNames = true, allTypes = true, allTypeNames = true;

                            for (std::uint32_t i = 0; i < argCount; ++i) {
                                const std::uintptr_t slot = begin + i * stride;

                                auto name = bfString(slot + nameOff);
                                if (name.empty()) allNames = false;

                                if (i < expectNames.size() && !name.empty() &&
                                    name == expectNames[i])
                                    c.score += 200;

                                c.names.push_back(std::move(name));

                                std::uintptr_t type = 0;
                                if (!rdPtr(slot + typeOff, type) || !bfReadable(type)) {
                                    allTypes = false;
                                    c.types.emplace_back();
                                    continue;
                                }

                                auto tn = bfString(type + tnOff);
                                if (tn.empty()) allTypeNames = false;
                                c.types.push_back(std::move(tn));
                            }

                            if (allNames)     c.score += 20;
                            if (allTypes)     c.score += 10;
                            if (allTypeNames) c.score += 30;

                            c.score -= static_cast<std::int32_t>((nameOff + typeOff + tnOff) / 8);

                            if (c.score > 0) found.push_back(std::move(c));
                        }
                    }
                }
            }
        }

        std::sort(found.begin(), found.end(),
            [](const BfCandidate& a, const BfCandidate& b) { return a.score > b.score; });

        std::vector<BfCandidate> kept;
        kept.reserve(found.size());

        for (auto& c : found) {
            bool aliased = false;
            for (const auto& k : kept) {
                const bool sameInner = k.base == c.base && k.nameOff == c.nameOff &&
                                       k.typeOff == c.typeOff && k.typeNameOff == c.typeNameOff;
                if (sameInner && k.stride == c.stride) { aliased = true; break; }
                if (sameInner && k.stride != c.stride &&
                    (c.stride % k.stride == 0 || k.stride % c.stride == 0)) {
                    aliased = true; break;
                }
            }
            if (!aliased) kept.push_back(std::move(c));
        }

        lua_createtable(L, 10, 0);

        int outIdx = 1;
        for (const auto& c : kept) {
            if (outIdx > 10) break;

            lua_createtable(L, 0, 9);

            lua_pushinteger(L, static_cast<int>(c.base));        lua_setfield(L, -2, "base");
            lua_pushinteger(L, static_cast<int>(c.stride));      lua_setfield(L, -2, "stride");
            lua_pushinteger(L, static_cast<int>(c.nameOff));     lua_setfield(L, -2, "nameOffset");
            lua_pushinteger(L, static_cast<int>(c.typeOff));     lua_setfield(L, -2, "typeOffset");
            lua_pushinteger(L, static_cast<int>(c.typeNameOff)); lua_setfield(L, -2, "typeNameOffset");
            lua_pushinteger(L, static_cast<int>(c.argCount));    lua_setfield(L, -2, "argCount");
            lua_pushinteger(L, c.score);                         lua_setfield(L, -2, "score");

            lua_createtable(L, static_cast<int>(c.names.size()), 0);
            for (std::size_t i = 0; i < c.names.size(); ++i) {
                lua_pushlstring(L, c.names[i].data(), c.names[i].size());
                lua_rawseti(L, -2, static_cast<int>(i) + 1);
            }
            lua_setfield(L, -2, "names");

            lua_createtable(L, static_cast<int>(c.types.size()), 0);
            for (std::size_t i = 0; i < c.types.size(); ++i) {
                lua_pushlstring(L, c.types[i].data(), c.types[i].size());
                lua_rawseti(L, -2, static_cast<int>(i) + 1);
            }
            lua_setfield(L, -2, "types");

            lua_rawseti(L, -2, outIdx++);
        }
        return 1;
    }

#endif

    int rbx_getconnections(lua_State* L) {
        luaL_checktype(L, 1, LUA_TUSERDATA);
        if (vel::rbx::client::UDataTags::RBXScriptSignalTag && !isSignal(L, 1))
            luaL_typeerrorL(L, 1, "RBXScriptSignal");

        if (!calibrate(L)) {
            lua_createtable(L, 0, 0);
            return 1;
        }
        calibrateWait(L);

        if (!isSignal(L, 1)) luaL_typeerrorL(L, 1, "RBXScriptSignal");

        std::uintptr_t holder = 0;
        std::vector<std::uintptr_t> nodes;

        if (holderForSignal(L, 1, holder) && holder) {
            MtxGuard g;
            walkLocked(holder, nodes);
        }

        lua_createtable(L, static_cast<int>(nodes.size()), 0);

        const auto epoch = g_epoch.load(std::memory_order_acquire);

        for (std::size_t i = 0; i < nodes.size(); ++i) {
            auto* w = static_cast<ConnWrap*>(
                lua_newuserdatadtor(L, sizeof(ConnWrap), nullptr));
            w->holder    = holder;
            w->node      = nodes[i];
            w->savedCall = 0;
            w->epoch     = epoch;

            luaL_getmetatable(L, kConnMeta);
            lua_setmetatable(L, -2);
            lua_rawseti(L, -2, static_cast<int>(i) + 1);
        }
        return 1;
    }

    void resetSignals() noexcept {
        restoreDisabled();

        g_epoch.fetch_add(1, std::memory_order_acq_rel);
        g_lay = Layout{};
        g_calibTries = 0;
        g_sig = SigLayout{};
        g_sigTries = 0;
        g_waitTries = 0;
        for (auto& e : g_saved) { e.holder = 0; e.node = 0; e.call = 0; }
    }

    namespace {

        struct UserSignal {
            std::vector<int> connRefs;
            std::vector<int> waiterRefs;
            lua_State*       main;
            std::uint64_t    gen;
        };

        struct UserConnection {
            int           fnRef;
            int           signalRef;
            bool          once;
            lua_State*    main;
            std::uint64_t gen;
        };

        constexpr const char* kUserSignalMeta = "vel.usersignal";
        constexpr const char* kUserConnMeta   = "vel.userconnection";

        void userSignalDtor(lua_State* L, void* ud) {
            auto* s = static_cast<UserSignal*>(ud);
            if (s->main && vel::rbx::teleport::currentGeneration() == s->gen) {
                for (int r : s->connRefs)   if (r) lua_unref(s->main, r);
                for (int r : s->waiterRefs) if (r) lua_unref(s->main, r);
            }
            s->~UserSignal();
        }

        void userConnDtor(lua_State* L, void* ud) {
            auto* c = static_cast<UserConnection*>(ud);
            if (c->main && vel::rbx::teleport::currentGeneration() == c->gen) {
                if (c->fnRef)     lua_unref(c->main, c->fnRef);
                if (c->signalRef) lua_unref(c->main, c->signalRef);
            }
            c->~UserConnection();
        }

        UserSignal* checkUserSignal(lua_State* L, int idx) {
            if (lua_type(L, idx) != LUA_TUSERDATA || !lua_getmetatable(L, idx))
                luaL_typeerror(L, idx, "Signal");
            luaL_getmetatable(L, kUserSignalMeta);
            const bool ok = lua_rawequal(L, -1, -2) != 0;
            lua_pop(L, 2);
            if (!ok) luaL_typeerror(L, idx, "Signal");
            return static_cast<UserSignal*>(lua_touserdata(L, idx));
        }

        UserConnection* checkUserConn(lua_State* L, int idx) {
            if (lua_type(L, idx) != LUA_TUSERDATA || !lua_getmetatable(L, idx))
                luaL_typeerror(L, idx, "Connection");
            luaL_getmetatable(L, kUserConnMeta);
            const bool ok = lua_rawequal(L, -1, -2) != 0;
            lua_pop(L, 2);
            if (!ok) luaL_typeerror(L, idx, "Connection");
            return static_cast<UserConnection*>(lua_touserdata(L, idx));
        }

        void ensureUserSignalMeta(lua_State* L);
        void ensureUserConnMeta(lua_State* L);

        int userSignalNew(lua_State* L) {
            ensureUserSignalMeta(L);
            void* raw = lua_newuserdatadtor(L, sizeof(UserSignal), userSignalDtor);
            auto* s = new (raw) UserSignal();
            s->main = L->global->mainthread;
            s->gen  = vel::rbx::teleport::currentGeneration();
            luaL_getmetatable(L, kUserSignalMeta);
            lua_setmetatable(L, -2);
            return 1;
        }

        int userSignalConnectImpl(lua_State* L, bool once) {
            ensureUserConnMeta(L);
            UserSignal* sig = checkUserSignal(L, 1);
            luaL_checktype(L, 2, LUA_TFUNCTION);

            lua_pushvalue(L, 2);
            const int fnRef = lua_ref(L, -1);
            lua_pop(L, 1);

            lua_pushvalue(L, 1);
            const int sigRef = lua_ref(L, -1);
            lua_pop(L, 1);

            void* raw = lua_newuserdatadtor(L, sizeof(UserConnection), userConnDtor);
            auto* conn = new (raw) UserConnection();
            conn->fnRef     = fnRef;
            conn->signalRef = sigRef;
            conn->once      = once;
            conn->main      = L->global->mainthread;
            conn->gen       = vel::rbx::teleport::currentGeneration();

            luaL_getmetatable(L, kUserConnMeta);
            lua_setmetatable(L, -2);

            lua_pushvalue(L, -1);
            const int connRef = lua_ref(L, -1);
            lua_pop(L, 1);
            sig->connRefs.push_back(connRef);

            return 1;
        }

        int userSignalConnect(lua_State* L) { return userSignalConnectImpl(L, false); }
        int userSignalOnce(lua_State* L)    { return userSignalConnectImpl(L, true);  }

        int userSignalWait(lua_State* L) {
            UserSignal* sig = checkUserSignal(L, 1);
            lua_pushthread(L);
            const int tref = lua_ref(L, -1);
            lua_pop(L, 1);
            sig->waiterRefs.push_back(tref);
            return lua_yield(L, 0);
        }

        int userSignalFire(lua_State* L) {
            UserSignal* sig = checkUserSignal(L, 1);
            const int argc = lua_gettop(L) - 1;
            lua_rawcheckstack(L, argc + 4);

            const auto conns   = sig->connRefs;
            const auto waiters = sig->waiterRefs;
            sig->waiterRefs.clear();

            lua_getglobal(L, "task");
            lua_getfield(L, -1, "spawn");
            lua_remove(L, -2);
            const int spawnIdx = lua_gettop(L);

            std::vector<int> prune;

            for (int connRef : conns) {
                if (!connRef) continue;
                lua_getref(L, connRef);
                auto* conn = lua_type(L, -1) == LUA_TUSERDATA
                    ? static_cast<UserConnection*>(lua_touserdata(L, -1)) : nullptr;
                lua_pop(L, 1);
                if (!conn || !conn->fnRef) continue;

                lua_pushvalue(L, spawnIdx);
                lua_getref(L, conn->fnRef);
                for (int i = 2; i <= 1 + argc; ++i) lua_pushvalue(L, i);
                if (lua_pcall(L, 1 + argc, 0, 0) != LUA_OK) lua_pop(L, 1);

                if (conn->once) {
                    if (conn->fnRef)     { lua_unref(L, conn->fnRef);     conn->fnRef     = 0; }
                    if (conn->signalRef) { lua_unref(L, conn->signalRef); conn->signalRef = 0; }
                    prune.push_back(connRef);
                }
            }
            lua_pop(L, 1);

            for (int r : prune) {
                auto it = std::find(sig->connRefs.begin(), sig->connRefs.end(), r);
                if (it != sig->connRefs.end()) { lua_unref(L, r); sig->connRefs.erase(it); }
            }

            for (int wref : waiters) {
                lua_getref(L, wref);
                lua_State* w = lua_tothread(L, -1);
                lua_pop(L, 1);
                if (w && w->status == LUA_YIELD) {
                    lua_rawcheckstack(w, argc + 1);
                    if (w->global == L->global) {
                        for (int i = 2; i <= 1 + argc; ++i) lua_pushvalue(L, i);
                        lua_xmove(L, w, argc);
                    }
                    else {
                        vel::crossvm::ArgBatch batch(w);
                        for (int i = 2; i <= 1 + argc; ++i) batch.push(L, i);
                    }
                    lua_resume(w, L, argc);
                }
                lua_unref(L, wref);
            }

            return 0;
        }

        int userConnDisconnect(lua_State* L) {
            UserConnection* conn = checkUserConn(L, 1);
            if (conn->fnRef) { lua_unref(L, conn->fnRef); conn->fnRef = 0; }

            if (conn->signalRef) {
                lua_getref(L, conn->signalRef);
                auto* sig = lua_type(L, -1) == LUA_TUSERDATA
                    ? static_cast<UserSignal*>(lua_touserdata(L, -1)) : nullptr;
                lua_pop(L, 1);

                if (sig) {
                    for (auto it = sig->connRefs.begin(); it != sig->connRefs.end(); ++it) {
                        lua_getref(L, *it);
                        const bool match = lua_touserdata(L, -1) == conn;
                        lua_pop(L, 1);
                        if (match) { lua_unref(L, *it); sig->connRefs.erase(it); break; }
                    }
                }

                lua_unref(L, conn->signalRef);
                conn->signalRef = 0;
            }
            return 0;
        }

        void ensureUserSignalMeta(lua_State* L) {
            if (!luaL_newmetatable(L, kUserSignalMeta)) { lua_pop(L, 1); return; }
            lua_newtable(L);
            RegisterFunctionInTable(L, userSignalConnect, "Connect");
            RegisterFunctionInTable(L, userSignalOnce,    "Once");
            RegisterFunctionInTable(L, userSignalWait,    "Wait");
            RegisterFunctionInTable(L, userSignalFire,    "Fire");
            lua_setfield(L, -2, "__index");
            lua_pushstring(L, "Signal");
            lua_setfield(L, -2, "__metatable");
            lua_pop(L, 1);
        }

        void ensureUserConnMeta(lua_State* L) {
            if (!luaL_newmetatable(L, kUserConnMeta)) { lua_pop(L, 1); return; }
            lua_newtable(L);
            RegisterFunctionInTable(L, userConnDisconnect, "Disconnect");
            lua_setfield(L, -2, "__index");
            lua_pushstring(L, "Connection");
            lua_setfield(L, -2, "__metatable");
            lua_pop(L, 1);
        }

        void registerUserSignal(lua_State* L) {
            ensureUserSignalMeta(L);
            ensureUserConnMeta(L);

            lua_newtable(L);
            RegisterFunctionInTable(L, userSignalNew, "new");
            lua_setglobal(L, "Signal");

            lua_newtable(L);
            RegisterFunctionInTable(L, userSignalNew, "new");
            lua_setglobal(L, "signal");
        }

    }

    void registerSignal(lua_State* L) {
        ensureMeta(L);
        registerUserSignal(L);
        RegisterFunction(L, rbx_getconnections, "getconnections");
        RegisterFunction(L, rbx_firesignal, "firesignal");
        RegisterFunction(L, rbx_defersignal, "defersignal");
        RegisterFunction(L, rbx_replicatesignal, "replicatesignal");
        RegisterFunction(L, rbx_cansignalreplicate, "cansignalreplicate");
        RegisterFunction(L, rbx_fireclickdetector, "fireclickdetector");
        RegisterFunction(L, rbx_fireproximityprompt, "fireproximityprompt");
        RegisterFunction(L, rbx_getsignalarguments, "getsignalarguments");
        RegisterFunction(L, rbx_getsignalargumentsinfo, "getsignalargumentsinfo");
        RegisterFunction(L, rbx_getsignalwhitelist, "getsignalwhitelist");
#ifdef VEL_LOGGING
        RegisterFunction(L, rbx_bruteforce_signal_layout, "bruteforce_signal_layout");
#endif
    }

}
