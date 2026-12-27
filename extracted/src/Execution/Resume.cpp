#include "Resume.hpp"

#include "../core/Log.hpp"

#include "../Roblox/Luau/VM/include/lua.h"
#include "../Roblox/Luau/VM/src/lstate.h"

#include <Roblox/Update/Client/Addresses.h>
#include <Roblox/Update/Client/Offsets.h>
#include <Roblox/Update/Client/Structs.h>
#include <Roblox/Update/Client/Typedefs.h>

#include <cstddef>
#include <cstring>
#include <new>

#include <Windows.h>

namespace vel::execution::resume {

    namespace {

        namespace off  = vel::rbx::offsets;
        namespace addr = vel::rbx::client::addresses;

        namespace cs = vel::rbx::client::structs;
        namespace td = vel::rbx::typedefs;

        using ResumeResult = cs::RbxResumeResult;
        using ResumeRef    = cs::RbxResumeThreadRef;

        struct MsvcString {
            union { char buf[16]; char* ptr; } bx;
            std::size_t size;
            std::size_t cap;
        };

        bool plausible(std::uintptr_t p) noexcept {
            return p >= 0x10000 && p < 0x00007FFFFFFFFFFFull && (p & 7) == 0;
        }

        bool rdI32(std::uintptr_t at, std::int32_t& out) noexcept {
            __try { out = *reinterpret_cast<const std::int32_t*>(at); return true; }
            __except (EXCEPTION_EXECUTE_HANDLER) { out = 0; return false; }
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

        bool buildString(std::string_view s, MsvcString& out, char*& heap) noexcept {
            std::memset(&out, 0, sizeof(out));
            heap = nullptr;

            out.size = s.size();

            if (s.size() < 16) {
                if (!s.empty()) std::memcpy(out.bx.buf, s.data(), s.size());
                out.bx.buf[s.size()] = '\0';
                out.cap = 15;
                return true;
            }

            heap = new (std::nothrow) char[s.size() + 1];
            if (!heap) return false;

            std::memcpy(heap, s.data(), s.size());
            heap[s.size()] = '\0';

            out.bx.ptr = heap;
            out.cap = s.size();
            return true;
        }

        Outcome call(std::uintptr_t sc, lua_State* T, int nargs,
                     unsigned char errFlag, const void* errMsg) {
            if (off::LiveLuaRef::Thread != offsetof(ResumeRef, thread)) {
                VEL_LOG("[resume] LiveLuaRef::Thread moved to +0x%X, refusing",
                    static_cast<unsigned>(off::LiveLuaRef::Thread));
                return Outcome::Unavailable;
            }

            ResumeRef ref{};
            ref.tag    = static_cast<std::uintptr_t>(-1);
            ref.thread = T;

            void* pair[2] = { &ref, nullptr };
            ResumeResult out{};

            reinterpret_cast<td::RbxScriptContextResume_t>(addr::ScriptContextResume)(
                reinterpret_cast<void*>(sc + off::ScriptContext::ResumeBias),
                &out, pair, nargs, errFlag, errMsg);

            return static_cast<Outcome>(out.outcome);
        }

    }

    std::uintptr_t contextOf(lua_State* L) noexcept {
        if (!L) return 0;

        // The +0x58 shortcut on RbxExtraSpace is only populated for
        // script-owned threads; synthetic threads created via lua_newthread
        // from C have a valid userdata but a null shortcut - fall back to
        // Shared->scriptContext which Roblox always fills.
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

    Outcome thread(lua_State* T, int nargs) {
        const auto sc = contextOf(T);
        if (!sc) return Outcome::Unavailable;

        return call(sc, T, nargs, 0, nullptr);
    }

    Outcome threadError(lua_State* T, std::string_view message) {
        const auto sc = contextOf(T);
        if (!sc) return Outcome::Unavailable;

        MsvcString str{};
        char* heap = nullptr;
        if (!buildString(message, str, heap)) return Outcome::Unavailable;

        const Outcome rc = call(sc, T, 0, 1, &str);

        delete[] heap;
        return rc;
    }

}
