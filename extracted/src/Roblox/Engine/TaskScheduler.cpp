#include "TaskScheduler.hpp"

#include <Windows.h>
#include <intrin.h>
#include <chrono>
#include <cstring>
#include <exception>
#include <stdexcept>
#include <utility>

#include "../../core/Log.hpp"
#include "DataModelResolver.hpp"
#include "../Classes/Instance.hpp"

#include <Roblox/Update/Client/Definitions.h>
#include <Roblox/Update/Client/Offsets.h>
#include <Roblox/Update/Client/Typedefs.h>

namespace vel::rbx {

    bool sehMtxLock(std::uintptr_t mtx) {
        __try {
            reinterpret_cast<vel::rbx::typedefs::RbxSignalsMutexOp_t>(
                vel::rbx::client::addresses::MtxLock)(mtx);
            return true;
        }
        __except (EXCEPTION_EXECUTE_HANDLER) {
            VEL_LOG("[sehMtxLock] access violation while locking the mutex");
            return false;
        }
    }

    void sehMtxUnlock(std::uintptr_t mtx) {
        __try {
            reinterpret_cast<vel::rbx::typedefs::RbxSignalsMutexOp_t>(
                vel::rbx::client::addresses::MtxUnlock)(mtx);
        }
        __except (EXCEPTION_EXECUTE_HANDLER) {
            VEL_LOG("[sehMtxUnlock] access violation while unlocking the mutex");
        }
    }

    namespace {

        constexpr std::size_t kVftableCopySlots = 128;
        constexpr std::uint32_t kRunTimeoutMs   = 5000;

        __forceinline std::uint32_t currentTid() noexcept {
            return static_cast<std::uint32_t>(__readgsqword(0x48));
        }

        inline std::uint8_t* asBytes(void* p) noexcept {
            return reinterpret_cast<std::uint8_t*>(p);
        }

        inline const std::string* jobNamePtr(void* job) noexcept {
            if (!job) return nullptr;
            return reinterpret_cast<const std::string*>(
                asBytes(job) + offsets::Job::Name);
        }

        inline std::string_view viewOf(const std::string* s) noexcept {
            if (!s) return {};
            return std::string_view(s->data(), s->size());
        }

        TaskScheduler* g_hookOwner = nullptr;

        bool sehTakeWriteToken(std::uintptr_t owner, std::uintptr_t self,
                               std::uintptr_t& prev) noexcept {
            __try {
                const std::uintptr_t cur = *reinterpret_cast<volatile std::uintptr_t*>(owner);
                if (cur != 0 && cur != self) return false;
                prev = cur;
                *reinterpret_cast<volatile std::uintptr_t*>(owner) = self;
                return true;
            }
            __except (EXCEPTION_EXECUTE_HANDLER) { return false; }
        }

        void sehRestoreWriteToken(std::uintptr_t owner, std::uintptr_t prev) noexcept {
            __try { *reinterpret_cast<volatile std::uintptr_t*>(owner) = prev; }
            __except (EXCEPTION_EXECUTE_HANDLER) {}
        }

        class DmWriteSession {
        public:
            explicit DmWriteSession(std::uintptr_t dm) noexcept {
                if (!dm) { acquired_ = true; return; }

                const std::uintptr_t base = dm - offsets::DataModel::InstanceToBase;
                mtx_   = base + offsets::DataModel::WriteMutex;
                owner_ = base + offsets::DataModel::writeRequestingThread;

                if (!sehMtxLock(mtx_)) { mtx_ = 0; owner_ = 0; return; }

                const std::uintptr_t self =
                    vel::rbx::client::definitions::RbxCurrentThreadId();
                const bool took = sehTakeWriteToken(owner_, self, prev_);
                sehMtxUnlock(mtx_);

                if (!took) { mtx_ = 0; owner_ = 0; return; }
                held_     = true;
                acquired_ = true;
            }

            ~DmWriteSession() {
                if (!held_) return;
                if (mtx_ && sehMtxLock(mtx_)) {
                    sehRestoreWriteToken(owner_, prev_);
                    sehMtxUnlock(mtx_);
                } else {
                    sehRestoreWriteToken(owner_, prev_);
                }
            }

            bool acquired() const noexcept { return acquired_; }

            DmWriteSession(const DmWriteSession&)            = delete;
            DmWriteSession& operator=(const DmWriteSession&) = delete;

        private:
            std::uintptr_t mtx_       = 0;
            std::uintptr_t owner_     = 0;
            std::uintptr_t prev_      = 0;
            bool           held_      = false;
            bool           acquired_  = false;
        };

    }

    JobsLock::JobsLock() : JobsLock(LockMode::Acquire) {}

    JobsLock::JobsLock(LockMode mode) {
        mutex_ = TaskScheduler::instance().jobsMutex();
        if (!mutex_) return;
        client::definitions::RbxLockAcquire(&guard_, mutex_, static_cast<char>(mode));
    }

    JobsLock::~JobsLock() {
        if (guard_ & 1ull) client::definitions::RbxLockRelease(&guard_);
    }

    TaskScheduler& TaskScheduler::instance() {
        static TaskScheduler self;
        g_hookOwner = &self;
        return self;
    }

    TaskScheduler::~TaskScheduler() {
        shutdown();
    }

    vel::rbx::client::structs::RbxMutex* TaskScheduler::jobsMutex() const noexcept {
        void* s = singleton_.load(std::memory_order_acquire);
        if (!s) return nullptr;
        return reinterpret_cast<vel::rbx::client::structs::RbxMutex*>(
            asBytes(s) + offsets::TaskScheduler::JobsMutex);
    }

    void* TaskScheduler::singleton() const noexcept {
        return singleton_.load(std::memory_order_acquire);
    }

    bool TaskScheduler::alive() const noexcept {
        return singleton_.load(std::memory_order_acquire) != nullptr &&
               armed_.load(std::memory_order_acquire);
    }

    std::uint32_t TaskScheduler::gameThreadId() const noexcept {
        return gameTid_.load(std::memory_order_relaxed);
    }

    bool TaskScheduler::onGameThread() const noexcept {
        const std::uint32_t g = gameTid_.load(std::memory_order_relaxed);
        return g != 0 && g == currentTid();
    }

    bool TaskScheduler::initialize(std::uint32_t waitMs) {
        if (armed_.load(std::memory_order_acquire)) return true;

        void** slot = client::definitions::sTaskScheduler;
        if (!slot) return false;

        const std::uint32_t step = 25;
        void* found = nullptr;
        for (std::uint32_t waited = 0; waited <= waitMs; waited += step) {
            void* p = *slot;
            if (p) { found = p; break; }
            Sleep(step);
        }
        if (!found) return false;
        singleton_.store(found, std::memory_order_release);

        return installHook();
    }

    void TaskScheduler::shutdown() {
        uninstallHook();

        std::vector<Item> drained;
        {
            std::lock_guard<std::mutex> lk(queueMu_);
            drained.swap(pending_);
        }
        for (Item& it : drained) {
            if (it.promise) {
                try {
                    it.promise->set_exception(
                        std::make_exception_ptr(std::runtime_error("TaskScheduler shutdown")));
                }
                catch (...) {}
                delete it.promise;
            }
        }

        singleton_.store(nullptr, std::memory_order_release);
    }

    void TaskScheduler::post(std::function<void()> fn) {
        if (!fn || !alive()) return;
        std::lock_guard<std::mutex> lk(queueMu_);
        pending_.push_back(Item{ std::move(fn), nullptr });
    }

    std::future<void> TaskScheduler::queue(std::function<void()> fn) {
        auto* p = new std::promise<void>();
        std::future<void> fut = p->get_future();

        if (!fn) {
            try { p->set_value(); } catch (...) {}
            delete p;
            return fut;
        }

        if (!alive()) {
            try {
                p->set_exception(
                    std::make_exception_ptr(std::runtime_error("TaskScheduler not initialized")));
            }
            catch (...) {}
            delete p;
            return fut;
        }

        std::lock_guard<std::mutex> lk(queueMu_);
        pending_.push_back(Item{ std::move(fn), p });
        return fut;
    }

    void TaskScheduler::run(std::function<void()> fn) {
        if (!fn) return;
        if (onGameThread()) { fn(); return; }

        std::future<void> fut = queue(std::move(fn));

        // Bounded wait. If the hooked job stops stepping (e.g. mid-teleport the
        // DataModel whose job we hooked is descheduled), an unbounded get()
        // would block forever while the caller holds g_lifecycleMu, wedging the
        // whole teleport lifecycle. On timeout we return without get(); the
        // promise stays owned by drain() and the fn may still run later, so
        // every fn passed here MUST be safe to execute after this returns.
        if (fut.wait_for(std::chrono::milliseconds(kRunTimeoutMs))
                != std::future_status::ready) {
            VEL_LOG("[sched] run timed out after %ums (game thread not draining)",
                kRunTimeoutMs);
            return;
        }

        try {
            fut.get();
        }
        catch (const std::exception& e) {
            VEL_LOG("[sched] run failed: %s", e.what());
        }
        catch (...) {
            VEL_LOG("[sched] run failed: unknown");
        }
    }

    std::vector<void*> TaskScheduler::jobs() const {
        std::vector<void*> out;
        void* s = singleton_.load(std::memory_order_acquire);
        if (!s) return out;

        JobsLock lk;
        if (!lk) return out;

        auto& list = *reinterpret_cast<typedefs::TaskSchedulerJobList_t*>(
            asBytes(s) + offsets::TaskScheduler::JobsList);

        const std::size_t n = list.size();
        if (n > 4096) return out;

        out.reserve(n);
        for (auto& sp : list) {
            if (void* p = sp.get()) out.push_back(p);
        }
        return out;
    }

    void* TaskScheduler::findJob(std::string_view name) const {
        if (name.empty() || singleton_.load(std::memory_order_acquire) == nullptr) return nullptr;
        for (void* j : jobs()) {
            if (viewOf(jobNamePtr(j)) == name) return j;
        }
        return nullptr;
    }

    std::string_view TaskScheduler::jobName(void* job) noexcept {
        return viewOf(jobNamePtr(job));
    }

    bool TaskScheduler::installHook() {
        void* target = findJob("WaitingHybridScriptsJob");
        if (!target) return false;

        void** vft = *reinterpret_cast<void***>(target);
        if (!vft) return false;

        const std::size_t slot = offsets::TaskScheduler::JobStepSlot;
        if (slot >= kVftableCopySlots) return false;

        const std::size_t bytes = sizeof(void*) * kVftableCopySlots;
        void** copy = static_cast<void**>(
            VirtualAlloc(nullptr, bytes, MEM_COMMIT | MEM_RESERVE, PAGE_READWRITE));
        if (!copy) return false;

        std::memcpy(copy, vft, bytes);

        JobStepFn original = reinterpret_cast<JobStepFn>(copy[slot]);
        if (!original) {
            VirtualFree(copy, 0, MEM_RELEASE);
            return false;
        }
        copy[slot] = reinterpret_cast<void*>(&TaskScheduler::hookedStep);

        DWORD oldProt = 0;
        VirtualProtect(copy, bytes, PAGE_READONLY, &oldProt);

        {
            JobsLock lk;
            hookedJob_    = target;
            vftableOrig_  = vft;
            vftableCopy_  = copy;
            vftableSlots_ = kVftableCopySlots;
            stepSlot_     = slot;
            // Publish origStep_ (release) BEFORE the vtable pointer swap that
            // makes hookedStep reachable, so the first game-thread entry that
            // sees the new vtable observes a non-null step via its acquire load.
            origStep_.store(original, std::memory_order_release);
            *reinterpret_cast<void***>(target) = copy;
            armed_.store(true, std::memory_order_release);
        }
        return true;
    }

    void TaskScheduler::uninstallHook() {
        if (!armed_.exchange(false, std::memory_order_acq_rel)) return;

        // Retract the trampoline target FIRST. After this release store any
        // game-thread entry into hookedStep loads null on its acquire and
        // becomes a pure no-op (no stale step call, no drain against
        // torn-down state). This is the fix for the origStep_ TOCTOU: the
        // hook reads it exactly once, so it can never call through a pointer
        // we nulled between a separate check and use.
        //
        // seq_cst, not release: this store MUST NOT be reordered after the
        // inFlight_ read below. On x64 a release store is a plain MOV and the
        // ISA permits store->load reordering, which would let us observe
        // inFlight_ == 0 before the null is visible — precisely the in-flight
        // step we are trying to wait out. seq_cst emits the barrier that
        // forbids it, pairing with hookedStep's LOCK fetch_add.
        origStep_.store(nullptr, std::memory_order_seq_cst);

        // Wait for a hookedStep that already passed its origStep_ load to
        // leave, so the caller (shutdown / teleport cleanUp) can tear down
        // the queue and singleton_ without racing an in-flight drain().
        // Skip when we ARE the game thread (uninstall reached from inside a
        // queued task) — the in-flight count is our own frame and waiting on
        // it would deadlock. Off-thread this is a handful of spins; the cap
        // only guards against a wedged game thread hanging teleport.
        if (currentTid() != gameTid_.load(std::memory_order_relaxed)) {
            for (int spins = 0;
                 inFlight_.load(std::memory_order_acquire) != 0;
                 ++spins) {
                if (spins > 2'000'000) break;
                YieldProcessor();
            }
        }

        // Deliberately do NOT restore the original vtable pointer on
        // hookedJob_. In the teleport path this runs AFTER Roblox has
        // already destroyed the old DataModel and freed the Job; writing
        // to that memory either corrupts a recycled allocation or crashes
        // if the page has been decommitted. Also skip VirtualFree of our
        // vtable copy — if any lingering reference tries to virtually
        // dispatch through the freed job's vtable pointer, we'd rather
        // land back in our hook and no-op than jump to a released page.
        // The leak is bounded to ~1KB per DM cycle.

        hookedJob_    = nullptr;
        vftableOrig_  = nullptr;
        vftableCopy_  = nullptr;
        vftableSlots_ = 0;
        stepSlot_     = 0;
        gameTid_.store(0, std::memory_order_relaxed);
    }

    RbxTime __fastcall TaskScheduler::hookedStep(void* self, void* stats) {
        TaskScheduler* ts = g_hookOwner;
        if (!ts) return RbxTime{ 0.0 };

        // seq_cst: this increment must be globally ordered before the
        // origStep_ load, so that if uninstall's seq_cst null-store lands
        // after our load (we still see a live step) it is guaranteed to see
        // this increment and wait. A LOCK RMW is a full barrier on x64; the
        // explicit seq_cst keeps it correct on weaker ISAs too.
        ts->inFlight_.fetch_add(1, std::memory_order_seq_cst);

        // Load once — no TOCTOU. If uninstall has already retracted the hook
        // this is null and we neither call a stale step nor drain against
        // state the uninstalling thread is clearing.
        const JobStepFn step = ts->origStep_.load(std::memory_order_acquire);

        RbxTime rv{ 0.0 };
        if (step) {
            ts->gameTid_.store(currentTid(), std::memory_order_relaxed);
            rv = step(self, stats);
            ts->drain();
        }

        ts->inFlight_.fetch_sub(1, std::memory_order_release);
        return rv;
    }

    void TaskScheduler::drain() {
        {
            std::lock_guard<std::mutex> lk(queueMu_);
            if (pending_.empty()) return;
        }

        DmWriteSession session(
            vel::rbx::DataModelResolver::instance().current().raw());
        if (!session.acquired()) return;

        std::vector<Item> local;
        {
            std::lock_guard<std::mutex> lk(queueMu_);
            if (pending_.empty()) return;
            local.swap(pending_);
        }

        for (Item& it : local) {
            std::exception_ptr caught;
            try {
                if (it.fn) it.fn();
            }
            catch (...) {
                caught = std::current_exception();
            }
            if (it.promise) {
                try {
                    if (caught) it.promise->set_exception(caught);
                    else        it.promise->set_value();
                }
                catch (...) {}
                delete it.promise;
            }
        }
    }

}
