#pragma once

#include <cstddef>
#include <cstdint>
#include <functional>
#include <initializer_list>
#include <string>
#include <string_view>
#include <vector>

#include "../Luau/VM/src/lstate.h"

namespace vel::rbx {

    class Instance {
    public:
        Instance() noexcept = default;
        explicit Instance(std::uintptr_t p) noexcept : ptr_(p) {}
        explicit Instance(void* p) noexcept
            : ptr_(reinterpret_cast<std::uintptr_t>(p)) {}

        std::uintptr_t raw()    const noexcept { return ptr_; }
        void*          rawPtr() const noexcept { return reinterpret_cast<void*>(ptr_); }
        explicit operator bool() const noexcept { return ptr_ != 0; }
        bool operator==(const Instance& o) const noexcept { return ptr_ == o.ptr_; }
        bool operator!=(const Instance& o) const noexcept { return ptr_ != o.ptr_; }

        std::string_view name()      const noexcept;
        std::string_view className() const noexcept;
        Instance         parent()    const noexcept;

        std::vector<Instance> children() const;
        Instance findFirstChild        (std::string_view name)  const;
        Instance findFirstChildOfClass (std::string_view klass) const;
        Instance findFirstChildWhichIsA(std::string_view klass) const;
        Instance findFirstDescendant   (std::string_view name, int maxDepth = 64) const;

        bool isA(std::string_view klass) const noexcept;

        bool isDescendantOf(const Instance& ancestor) const noexcept;

        void findChildrenOfClasses(std::initializer_list<std::string_view> targets,
                                   std::vector<Instance>& out) const;

        template <typename T>
        T field(std::ptrdiff_t off) const noexcept {
            if (!ptr_) return T{};
            return *reinterpret_cast<const T*>(ptr_ + off);
        }

        template <typename T>
        void writeField(std::ptrdiff_t off, const T& v) noexcept {
            if (!ptr_) return;
            *reinterpret_cast<T*>(ptr_ + off) = v;
        }

    private:
        std::uintptr_t ptr_ = 0;
    };

}

namespace vel::rbx {

    std::string_view readStdString(std::uintptr_t at) noexcept;

    std::uintptr_t nameLookup(const char* name) noexcept;
    std::uintptr_t findDescriptorEntry(lua_State* L, int idx, std::uintptr_t classDescriptor) noexcept;
    std::uintptr_t findPropertyDescriptor(lua_State* L, int idx, std::uintptr_t classDescriptor) noexcept;

    bool readEnumItemValue(std::uintptr_t propertyDescriptor, std::uintptr_t instance,
                           std::int32_t& out) noexcept;
    bool readEnumProperty(lua_State* L, int idx, std::uintptr_t instance,
                          std::int32_t& out) noexcept;

}

namespace std {
    template <>
    struct hash<vel::rbx::Instance> {
        std::size_t operator()(const vel::rbx::Instance& i) const noexcept {
            return std::hash<std::uintptr_t>{}(i.raw());
        }
    };
}
