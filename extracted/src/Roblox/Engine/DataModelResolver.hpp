#pragma once

#include <chrono>
#include <cstddef>
#include <cstdint>
#include <mutex>

namespace vel::rbx {

    class Instance;

    class DataModelResolver {
    public:
        static DataModelResolver& instance();

        Instance current();
        void     invalidate();

        std::uintptr_t renderView()       const noexcept;
        std::ptrdiff_t discoveredVeOff()  const noexcept;
        std::ptrdiff_t discoveredFdmOff() const noexcept;

    private:
        DataModelResolver() = default;
        ~DataModelResolver() = default;
        DataModelResolver(const DataModelResolver&)            = delete;
        DataModelResolver& operator=(const DataModelResolver&) = delete;

        std::uintptr_t dmFromRenderJobPtr(std::uintptr_t job, std::ptrdiff_t rvOff);
        std::uintptr_t chainToDm(std::uintptr_t rv);

        std::mutex     mu_;
        std::uintptr_t cachedDm_    = 0;
        std::uintptr_t cachedRv_    = 0;
        std::ptrdiff_t cachedRvOff_ = -1;
        std::chrono::steady_clock::time_point nextCheck_{};
    };

}
