#include "OurClosures.hpp"

#include <mutex>
#include <unordered_set>

namespace vel::execution {

    namespace {
        std::mutex                    g_mu;
        std::unordered_set<Closure*>  g_set;
    }

    void trackClosure(Closure* c) noexcept {
        if (!c) return;
        std::lock_guard<std::mutex> lock(g_mu);
        g_set.insert(c);
    }

    void untrackClosure(Closure* c) noexcept {
        if (!c) return;
        std::lock_guard<std::mutex> lock(g_mu);
        g_set.erase(c);
    }

    bool isTrackedClosure(Closure* c) noexcept {
        if (!c) return false;
        std::lock_guard<std::mutex> lock(g_mu);
        return g_set.find(c) != g_set.end();
    }

    void clearTrackedClosures() noexcept {
        std::lock_guard<std::mutex> lock(g_mu);
        g_set.clear();
    }

}
