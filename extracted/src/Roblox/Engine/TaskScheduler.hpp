#pragma once

#include <atomic>
#include <cstddef>
#include <cstdint>
#include <functional>
#include <future>
#include <mutex>
#include <string>
#include <string_view>
#include <vector>

#include <Roblox/Update/Client/Typedefs.h>

namespace vel::rbx {

    bool sehMtxLock(std::uintptr_t mtx);
    void sehMtxUnlock(std::uintptr_t mtx);

    struct RbxTime { double t; };
    static_assert(sizeof(RbxTime) == 8, "RbxTime must be 8 bytes for ABI-safe vtable dispatch");

    using JobStepFn = RbxTime(__fastcall*)(void* self, void* stats);

    enum class LockMode : char {
        Acquire = 0,
        Adopt   = 1,
        Defer   = 2,
        TryLock = 3,
    };

    class JobsLock {
    public:
        JobsLock();
        explicit JobsLock(LockMode mode);
        ~JobsLock();

        JobsLock(const JobsLock&)            = delete;
        JobsLock& operator=(const JobsLock&) = delete;

        bool ownsLock() const noexcept { return (guard_ & 1ull) != 0; }
        explicit operator bool() const noexcept { return ownsLock(); }

    private:
        vel::rbx::client::structs::RbxMutex* mutex_ = nullptr;
        std::uint64_t       guard_ = 0;
    };

    class TaskScheduler {
    public:
        static TaskScheduler& instance();

        bool initialize(std::uint32_t waitMs = 30000);
        void shutdown();

        void              post(std::function<void()> fn);
        std::future<void> queue(std::function<void()> fn);
        void              run(std::function<void()> fn);

        bool                onGameThread()  const noexcept;
        bool                alive()         const noexcept;
        void*               singleton()     const noexcept;
        std::uint32_t       gameThreadId()  const noexcept;
        vel::rbx::client::structs::RbxMutex* jobsMutex()     const noexcept;

        std::vector<void*> jobs() const;
        void*              findJob(std::string_view name) const;
        static std::string_view jobName(void* job) noexcept;

    private:
        TaskScheduler() = default;
        ~TaskScheduler();
        TaskScheduler(const TaskScheduler&)            = delete;
        TaskScheduler& operator=(const TaskScheduler&) = delete;

        bool installHook();
        void uninstallHook();
        void drain();

        static RbxTime __fastcall hookedStep(void* self, void* stats);

        std::atomic<void*>         singleton_{ nullptr };
        void*       hookedJob_    = nullptr;
        void**      vftableOrig_  = nullptr;
        void**      vftableCopy_  = nullptr;
        std::size_t vftableSlots_ = 0;
        std::size_t stepSlot_     = 0;
        std::atomic<JobStepFn>     origStep_{ nullptr };

        std::atomic<std::uint32_t> gameTid_ { 0 };
        std::atomic<std::uint32_t> inFlight_{ 0 };
        std::atomic<bool>          armed_   { false };

        struct Item {
            std::function<void()> fn;
            std::promise<void>*   promise;
        };
        mutable std::mutex   queueMu_;
        std::vector<Item>    pending_;
    };

}
