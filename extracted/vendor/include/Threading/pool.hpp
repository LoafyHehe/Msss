#pragma once

#include <algorithm>
#include <atomic>
#include <cassert>
#include <chrono>
#include <condition_variable>
#include <cstddef>
#include <exception>
#include <functional>
#include <future>
#include <memory>
#include <mutex>
#include <queue>
#include <stdexcept>
#include <thread>
#include <tuple>
#include <type_traits>
#include <utility>
#include <vector>

namespace threading {
    class UniqueFunction {
    public:
        UniqueFunction() noexcept = default;

        template <typename F,
            typename = std::enable_if_t<
            !std::is_same_v<std::decay_t<F>, UniqueFunction>>>
            UniqueFunction(F&& f)
            : impl_(std::make_unique<Model<std::decay_t<F>>>(std::forward<F>(f))) {
        }

        UniqueFunction(UniqueFunction&&) noexcept = default;
        UniqueFunction& operator=(UniqueFunction&&) noexcept = default;
        UniqueFunction(const UniqueFunction&) = delete;
        UniqueFunction& operator=(const UniqueFunction&) = delete;

        explicit operator bool() const noexcept { return impl_ != nullptr; }
        void operator()() { assert(impl_ && "calling empty UniqueFunction"); impl_->call(); }

    private:
        struct Concept {
            virtual ~Concept() = default;
            virtual void call() = 0;
        };
        template <typename Fn>
        struct Model final : Concept {
            Fn fn;
            template <typename G>
            explicit Model(G&& g) : fn(std::forward<G>(g)) {}
            void call() override { fn(); }
        };
        std::unique_ptr<Concept> impl_;
    };

    class ThreadPool {
    public:
        using ExceptionHandler = std::function<void(std::exception_ptr)>;

        explicit ThreadPool(std::size_t threadCount = 0, ExceptionHandler onException = {})
            : onException_(std::move(onException)) {
            if (threadCount == 0) {
                threadCount = std::thread::hardware_concurrency();
                if (threadCount == 0) threadCount = 1;
            }
            workers_.reserve(threadCount);
            for (std::size_t i = 0; i < threadCount; ++i)
                workers_.emplace_back([this] { workerLoop(); });
        }

        ~ThreadPool() { shutdown(); }

        ThreadPool(const ThreadPool&) = delete;
        ThreadPool& operator=(const ThreadPool&) = delete;

        template <typename F, typename... Args>
        auto submit(F&& fn, Args&&... args)
            -> std::future<std::invoke_result_t<F, Args...>> {
            using R = std::invoke_result_t<F, Args...>;

            auto argsTuple = std::make_tuple(std::forward<Args>(args)...);
            std::packaged_task<R()> task(
                [fn = std::forward<F>(fn), argsTuple = std::move(argsTuple)]() mutable -> R {
                    return std::apply(std::move(fn), std::move(argsTuple));
                });

            std::future<R> future = task.get_future();
            enqueue(UniqueFunction(std::move(task)));
            return future;
        }

        template <typename F>
        void post(F&& fn) { enqueue(UniqueFunction(std::forward<F>(fn))); }

        void waitForAll() {
            std::unique_lock<std::mutex> lock(mutex_);
            idleCondition_.wait(lock, [this] { return outstanding_ == 0; });
        }

        void shutdown() { stop(State::Draining); }

        void terminate() { stop(State::Terminating); }

        std::size_t size() const noexcept { return workers_.size(); }

        std::size_t queued() const {
            std::lock_guard<std::mutex> lock(mutex_);
            return tasks_.size();
        }

    private:
        enum class State { Running, Draining, Terminating };

        void enqueue(UniqueFunction task) {
            {
                std::lock_guard<std::mutex> lock(mutex_);
                if (state_ != State::Running)
                    throw std::runtime_error("ThreadPool: submit/post after shutdown");
                tasks_.push(std::move(task));
                ++outstanding_;
            }
            condition_.notify_one();
        }

        void stop(State target) {
            {
                std::lock_guard<std::mutex> lock(mutex_);
                if (state_ == State::Running ||
                    (target == State::Terminating && state_ == State::Draining)) {
                    state_ = target;
                }
            }
            condition_.notify_all();
            for (std::thread& w : workers_)
                if (w.joinable()) w.join();
        }

        void finishTask() {
            std::lock_guard<std::mutex> lock(mutex_);
            if (outstanding_ > 0) --outstanding_;
            if (outstanding_ == 0) idleCondition_.notify_all();
        }

        void workerLoop() {
            for (;;) {
                UniqueFunction task;
                {
                    std::unique_lock<std::mutex> lock(mutex_);
                    condition_.wait(lock, [this] {
                        return state_ != State::Running || !tasks_.empty();
                        });

                    if (state_ == State::Terminating) {
                        const std::size_t dropped = tasks_.size();
                        std::queue<UniqueFunction>().swap(tasks_);
                        if (outstanding_ >= dropped) outstanding_ -= dropped;
                        else outstanding_ = 0;
                        if (outstanding_ == 0) idleCondition_.notify_all();
                        return;
                    }
                    if (tasks_.empty())
                        return;

                    task = std::move(tasks_.front());
                    tasks_.pop();
                }

                try {
                    task();
                }
                catch (...) {
                    if (onException_) onException_(std::current_exception());
                }
                finishTask();
            }
        }

        std::vector<std::thread>          workers_;
        std::queue<UniqueFunction>        tasks_;
        mutable std::mutex                mutex_;
        std::condition_variable           condition_;
        std::condition_variable           idleCondition_;
        std::size_t                       outstanding_ = 0;
        State                             state_ = State::Running;
        const ExceptionHandler            onException_;
    };

    class ManagedThread {
    public:
        class Control {
        public:
            bool stopRequested() const noexcept {
                return owner_->stopRequested_.load(std::memory_order_relaxed);
            }
            void requestStop() const noexcept {
                owner_->stopRequested_.store(true, std::memory_order_relaxed);
                owner_->wakeCondition_.notify_all();
            }
            template <typename Rep, typename Period>
            bool waitFor(std::chrono::duration<Rep, Period> d) const {
                std::unique_lock<std::mutex> lock(owner_->wakeMutex_);
                return !owner_->wakeCondition_.wait_for(lock, d, [this] {
                    return owner_->stopRequested_.load(std::memory_order_relaxed);
                    });
            }
        private:
            friend class ManagedThread;
            explicit Control(ManagedThread* o) noexcept : owner_(o) {}
            ManagedThread* owner_;
        };

        using LoopBody = std::function<void(Control&)>;

        ManagedThread() = default;
        ~ManagedThread() { stop(); }

        ManagedThread(const ManagedThread&) = delete;
        ManagedThread& operator=(const ManagedThread&) = delete;

        void start(LoopBody body) {
            if (running_.exchange(true))
                throw std::runtime_error("ManagedThread already running");
            stopRequested_.store(false, std::memory_order_relaxed);
            thread_ = std::thread([this, body = std::move(body)] {
                Control ctl(this);
                while (!stopRequested_.load(std::memory_order_relaxed))
                    body(ctl);
                running_.store(false, std::memory_order_relaxed);
                });
        }

        void stop() {
            stopRequested_.store(true, std::memory_order_relaxed);
            wakeCondition_.notify_all();
            if (thread_.joinable()) thread_.join();
        }

        bool isRunning() const noexcept {
            return running_.load(std::memory_order_relaxed);
        }

    private:
        std::thread             thread_;
        std::atomic<bool>       running_{ false };
        std::atomic<bool>       stopRequested_{ false };
        std::mutex              wakeMutex_;
        std::condition_variable wakeCondition_;
    };

    template <typename Index, typename F>
    void parallelFor(ThreadPool& pool, Index begin, Index end, F&& body) {
        if (end <= begin) return;

        const std::size_t total = static_cast<std::size_t>(end - begin);
        const std::size_t workers = std::max<std::size_t>(1, pool.size());
        const std::size_t chunks = std::min<size_t>(workers, total);
        const std::size_t chunkSz = (total + chunks - 1) / chunks;

        std::vector<std::future<void>> futures;
        futures.reserve(chunks);
        for (std::size_t c = 0; c < chunks; ++c) {
            const Index lo = begin + static_cast<Index>(c * chunkSz);
            const Index hi = begin + static_cast<Index>(std::min<size_t>(total, (c + 1) * chunkSz));
            if (lo >= hi) break;
            futures.push_back(pool.submit([lo, hi, &body] {
                for (Index i = lo; i < hi; ++i) body(i);
                }));
        }
        for (std::future<void>& f : futures) f.get();
    }

}