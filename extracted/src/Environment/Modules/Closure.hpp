#pragma once

#include <cstddef>
#include <mutex>
#include <string>
#include <unordered_map>

struct lua_State;
struct Closure;

namespace vel::modules::closure {

    class ClosureMap {
    public:
        bool Has(Closure* key) {
            std::lock_guard<std::mutex> lock(mtx_);
            return map_.find(key) != map_.end();
        }

        bool HasWrapper(Closure* original) {
            std::lock_guard<std::mutex> lock(mtx_);
            for (const auto& pair : map_)
                if (pair.second == original) return true;
            return false;
        }

        void Add(Closure* key, Closure* value) {
            std::lock_guard<std::mutex> lock(mtx_);
            map_[key] = value;
        }

        void Remove(Closure* key) {
            std::lock_guard<std::mutex> lock(mtx_);
            map_.erase(key);
        }

        Closure* Get(Closure* key) {
            std::lock_guard<std::mutex> lock(mtx_);
            auto it = map_.find(key);
            return it != map_.end() ? it->second : nullptr;
        }

        void Clear() {
            std::lock_guard<std::mutex> lock(mtx_);
            map_.clear();
        }

    private:
        std::unordered_map<Closure*, Closure*> map_;
        std::mutex mtx_;
    };

    class ClosureList {
    public:
        template <typename Fn>
        auto WithLock(Fn&& fn) {
            std::lock_guard<std::mutex> lock(mtx_);
            return fn(data_);
        }

        bool Has(Closure* cl) {
            std::lock_guard<std::mutex> lock(mtx_);
            return data_.find(cl) != data_.end();
        }

        void Add(Closure* cl) {
            std::lock_guard<std::mutex> lock(mtx_);
            data_[cl] = true;
        }

        bool Remove(Closure* cl) {
            std::lock_guard<std::mutex> lock(mtx_);
            return data_.erase(cl) > 0;
        }

        void Clear() {
            std::lock_guard<std::mutex> lock(mtx_);
            data_.clear();
        }

    private:
        std::unordered_map<Closure*, bool> data_;
        std::mutex mtx_;
    };

    inline ClosureMap  NewCClosureMap;
    inline ClosureMap  HookedClosureMap;
    inline ClosureList HiddenStack;

    void markOurs(lua_State* L, int idx);
    bool isOurClosure(Closure* cl);
    bool isOurThread(lua_State* L);

    std::string stripLineNumbers(const char* msg, std::size_t len);

    int newCClosureStub(lua_State* L);
    int newCClosureCont(lua_State* L, int status);

    void registerClosure(lua_State* L);
    void resetClosures() noexcept;

}
