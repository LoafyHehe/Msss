#include "DataModelResolver.hpp"

#include "../Classes/Instance.hpp"
#include "../Engine/TaskScheduler.hpp"
#include "../../core/Log.hpp"

#include <Roblox/Update/Client/Offsets.h>

#include <Windows.h>
#include <cstring>

namespace vel::rbx {

    namespace {

        constexpr auto kRevalidate = std::chrono::milliseconds(250);

        __forceinline bool plausible(std::uintptr_t p) noexcept {
            return p > 0x10000
                && p < 0x00007FFFFFFFFFFFull
                && (p & 7) == 0;
        }

        bool safeChain(std::uintptr_t job, std::ptrdiff_t rvOff,
                       std::uintptr_t& outRv, std::uintptr_t& outDm) noexcept {
            outRv = 0;
            outDm = 0;
            if (rvOff <= 0) return false;

            __try {
                const auto rv = *reinterpret_cast<std::uintptr_t*>(job + rvOff);
                if (!plausible(rv)) return false;

                const auto ve = *reinterpret_cast<std::uintptr_t*>(
                    rv + offsets::RenderView::VisualEngine);
                if (!plausible(ve)) return false;

                const auto fdm = *reinterpret_cast<std::uintptr_t*>(
                    ve + offsets::VisualEngine::FakeDataModel);
                if (!plausible(fdm)) return false;

                const auto dm = *reinterpret_cast<std::uintptr_t*>(
                    fdm + offsets::FakeDataModel::DataModel);
                if (!plausible(dm)) return false;

                const auto desc = *reinterpret_cast<std::uintptr_t*>(
                    dm + offsets::Instance::ClassDescriptor);
                if (!plausible(desc)) return false;

                const auto strObj = *reinterpret_cast<std::uintptr_t*>(
                    desc + offsets::ClassDescriptor::ClassName);
                if (!plausible(strObj)) return false;

                struct StrHdr { char buf[16]; std::size_t size; std::size_t cap; };
                const StrHdr& h = *reinterpret_cast<const StrHdr*>(strObj);
                if (h.size != 9 || h.cap > 4096) return false;

                const char* data = h.buf;
                if (h.cap >= 16) std::memcpy(&data, h.buf, sizeof(data));
                if (std::memcmp(data, "DataModel", 9) != 0) return false;

                outRv = rv;
                outDm = dm;
                return true;
            }
            __except (EXCEPTION_EXECUTE_HANDLER) {
                return false;
            }
        }

        bool isPreRenderName(std::string_view nm) noexcept {
            return nm.find("PreRenderJob")  != std::string_view::npos
                || nm.find("Prerenderjob") != std::string_view::npos;
        }
        bool isAnyRenderName(std::string_view nm) noexcept {
            return nm.find("RenderJob") != std::string_view::npos
                || nm.find("Renderjob") != std::string_view::npos;
        }

    }

    DataModelResolver& DataModelResolver::instance() {
        static DataModelResolver self;
        return self;
    }

    void DataModelResolver::invalidate() {
        std::lock_guard<std::mutex> lk(mu_);
        cachedDm_ = 0;
        cachedRv_ = 0;
        cachedRvOff_ = -1;
        nextCheck_ = {};
    }

    std::uintptr_t DataModelResolver::renderView()       const noexcept { return cachedRv_; }
    std::ptrdiff_t DataModelResolver::discoveredVeOff()  const noexcept { return offsets::RenderView::VisualEngine; }
    std::ptrdiff_t DataModelResolver::discoveredFdmOff() const noexcept { return offsets::VisualEngine::FakeDataModel; }

    std::uintptr_t DataModelResolver::chainToDm(std::uintptr_t) { return 0; }

    std::uintptr_t DataModelResolver::dmFromRenderJobPtr(std::uintptr_t job, std::ptrdiff_t rvOff) {
        std::uintptr_t rv = 0, dm = 0;

        if (safeChain(job, rvOff, rv, dm)) {
            cachedRvOff_ = rvOff;
            cachedRv_    = rv;
            return dm;
        }
        return 0;
    }

    Instance DataModelResolver::current() {
        std::lock_guard<std::mutex> lk(mu_);
        const auto now = std::chrono::steady_clock::now();
        if (cachedDm_ && now < nextCheck_) return Instance(cachedDm_);

        auto& ts = TaskScheduler::instance();
        if (!ts.alive()) {
            nextCheck_ = now + kRevalidate;
            return Instance(cachedDm_);
        }

        std::uintptr_t dm = 0;
        const auto joblist = ts.jobs();

        for (void* j : joblist) {
            const auto nm = TaskScheduler::jobName(j);
            if (isPreRenderName(nm)) continue;
            if (!isAnyRenderName(nm)) continue;
            if (auto d = dmFromRenderJobPtr(reinterpret_cast<std::uintptr_t>(j),
                    static_cast<std::ptrdiff_t>(offsets::RenderJob::RenderView))) {
                dm = d; break;
            }
        }

        if (!dm) {
            for (void* j : joblist) {
                const auto nm = TaskScheduler::jobName(j);
                if (!isPreRenderName(nm)) continue;
                if (auto d = dmFromRenderJobPtr(reinterpret_cast<std::uintptr_t>(j),
                        static_cast<std::ptrdiff_t>(offsets::PreRenderJob::RenderView))) {
                    dm = d; break;
                }
            }
        }

        if (dm != cachedDm_) {
            if (!dm) {
                cachedRvOff_ = -1;
                cachedRv_    = 0;
                VEL_LOG("[dmresolver] no DM after RenderJob+PreRenderJob sweeps");
            }
            else {
                VEL_LOG("[dmresolver] resolved dm=%p rv=%p rvOff=+0x%llX",
                    (void*)dm, (void*)cachedRv_, (unsigned long long)cachedRvOff_);
            }
        }
        else if (!dm) {
            cachedRvOff_ = -1;
            cachedRv_    = 0;
        }

        cachedDm_  = dm;
        nextCheck_ = now + kRevalidate;
        return Instance(dm);
    }

}
