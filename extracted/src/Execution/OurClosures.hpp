#pragma once

struct Closure;

namespace vel::execution {
    void trackClosure(Closure* c) noexcept;
    void untrackClosure(Closure* c) noexcept;
    bool isTrackedClosure(Closure* c) noexcept;
    void clearTrackedClosures() noexcept;
}
