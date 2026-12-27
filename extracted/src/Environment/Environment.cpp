#include "Environment.hpp"

#include "../Roblox/Engine/DataModelResolver.hpp"
#include "../Roblox/Engine/TaskScheduler.hpp"
#include "../Roblox/Render/Overlay.hpp"
#include "../Roblox/Teleport/TeleportHandler.hpp"
#include "../core/Log.hpp"

#include "../Roblox/Luau/VM/src/lstate.h"

#include <Roblox/Update/Client/Definitions.h>
#include <Roblox/Update/Client/Offsets.h>

#include <Windows.h>

namespace vel {

    namespace {

        bool sehWriteU8(std::uintptr_t at, std::uint8_t v) noexcept {
            __try { *reinterpret_cast<volatile std::uint8_t*>(at) = v; return true; }
            __except (EXCEPTION_EXECUTE_HANDLER) { return false; }
        }

    }

    Environment& Environment::instance() {
        static Environment self;
        return self;
    }

    bool Environment::ready() const noexcept {
        return ready_.load(std::memory_order_acquire);
    }

    lua_State* Environment::L() const noexcept {
        return L_.load(std::memory_order_acquire);
    }

    vel::rbx::Instance Environment::dataModel() const noexcept {
        return vel::rbx::Instance(dm_.load(std::memory_order_acquire));
    }

    vel::rbx::Instance Environment::scriptContext() const noexcept {
        return vel::rbx::Instance(sc_.load(std::memory_order_acquire));
    }

    bool Environment::initialize(std::uint32_t waitMs) {
        std::lock_guard<std::mutex> lk(mu_);
        if (ready_.load(std::memory_order_acquire)) return true;

        auto& ts = vel::rbx::TaskScheduler::instance();
        if (!ts.initialize(waitMs)) {
            VEL_LOG("[env] scheduler init failed");
            return false;
        }
        // Non-fatal: without it the Drawing library simply never paints.
        if (!vel::rbx::render::initialize())
            VEL_LOG("[env] overlay unavailable, Drawing will not render");

        const std::uint64_t gen0 = vel::rbx::teleport::currentGeneration();

        ts.run([this, gen0] {
            if (vel::rbx::teleport::currentGeneration() != gen0) {
                VEL_LOG("[env] superseded before DM walk, bailing");
                return;
            }

            VEL_LOG("[env] step 1: resolve DM");
            auto dm = vel::rbx::DataModelResolver::instance().current();
            VEL_LOG("[env] step 2: dm=%p", dm.rawPtr());
            if (!dm) return;

            if (vel::rbx::teleport::currentGeneration() != gen0) return;
            const std::uintptr_t dmRaw = dm.raw();
            dm_.store(dmRaw, std::memory_order_release);

            VEL_LOG("[env] step 3: enumerate children");
            const auto kids = dm.children();
            VEL_LOG("[env] step 4: %zu children, scanning classNames", kids.size());

            std::uintptr_t sc = 0;
            std::size_t scanned = 0;
            for (const auto& c : kids) {
                if (vel::rbx::teleport::currentGeneration() != gen0) return;
                ++scanned;
                const auto cn = c.className();
                if (cn == "ScriptContext") { sc = c.raw(); break; }
            }
            VEL_LOG("[env] step 5: scanned %zu/%zu  sc=%p",
                scanned, kids.size(), (void*)sc);
            if (!sc) return;
            sc_.store(sc, std::memory_order_release);

            if (!sehWriteU8(sc + vel::rbx::offsets::ScriptContext::RequireLock, 1))
                VEL_LOG("[env] require-lock write failed at sc=%p", (void*)sc);

            VEL_LOG("[env] step 6: GetRbxLuaState(sc=%p)", (void*)sc);

            std::optional<lua_State*> robloxState = vel::rbx::client::definitions::GetRbxLuaState<lua_State*>(sc, 0);
            if (!robloxState.has_value())
                return;

            if (vel::rbx::teleport::currentGeneration() != gen0) return;

            lua_State* Lval = robloxState.value();
            L_.store(Lval, std::memory_order_release);

            VEL_LOG("[env] step 7: L=%p",
                (void*)Lval);
            if (!Lval) return;

            ready_.store(true, std::memory_order_release);
            VEL_LOG("[env] ready  dm=%p  sc=%p  L=%p, UD: %p",
                (void*)dmRaw, (void*)sc, (void*)Lval, reinterpret_cast<uintptr_t>(Lval->userdata));
        });

        return ready_.load(std::memory_order_acquire);
    }

    void Environment::shutdown() {
        std::lock_guard<std::mutex> lk(mu_);
        ready_.store(false, std::memory_order_release);
        dm_.store(0, std::memory_order_release);
        sc_.store(0, std::memory_order_release);
        L_.store(nullptr, std::memory_order_release);
    }

}
