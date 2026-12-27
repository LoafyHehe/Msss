#include "Instance.hpp"

#include <Roblox/Update/Client/Offsets.h>
#include <Roblox/Update/Client/Typedefs.h>
#include <Roblox/Update/Client/Addresses.h>
#include <Roblox/Update/Client/Definitions.h>

#include "../Luau/VM/include/lua.h"
#include "../Luau/VM/include/lualib.h"

#include <Windows.h>
#include <cstring>

namespace vel::rbx {

    namespace {

        constexpr std::size_t kMaxChildren  = 65536;
        constexpr std::size_t kMaxNameLen   = 1u << 20;
        constexpr std::size_t kMaxIsADepth  = 32;
        constexpr std::size_t kMaxAncestorDepth = 128;

        struct StrHdr {
            union { char buf[16]; char* ptr; };
            std::size_t size;
            std::size_t cap;
        };
        static_assert(sizeof(StrHdr) == 0x20, "MSVC std::string header is 32 bytes");

        __forceinline std::uintptr_t rd_qword(std::uintptr_t at) noexcept {
            return *reinterpret_cast<std::uintptr_t*>(at);
        }

        __forceinline bool safeQword(std::uintptr_t at, std::uintptr_t& out) noexcept {
            __try {
                out = *reinterpret_cast<const std::uintptr_t*>(at);
                return true;
            }
            __except (EXCEPTION_EXECUTE_HANDLER) {
                return false;
            }
        }

        bool safeReadStr(std::uintptr_t at, const char*& outData, std::size_t& outSize) noexcept {
            __try {
                const StrHdr& h = *reinterpret_cast<const StrHdr*>(at);
                if (h.size > kMaxNameLen) return false;
                if (h.cap > kMaxNameLen + 16) return false;
                const char* data;
                if (h.cap < 16) {
                    data = h.buf;
                }
                else {
                    std::memcpy(&data, h.buf, sizeof(data));
                    if (!data) return false;
                    if (h.size > 0) {
                        volatile char probe = data[0];
                        (void)probe;
                        probe = data[h.size - 1];
                        (void)probe;
                    }
                }
                outData = data;
                outSize = h.size;
                return true;
            }
            __except (EXCEPTION_EXECUTE_HANDLER) {
                return false;
            }
        }

        std::string_view viewStdString(std::uintptr_t at) noexcept {
            const char* data = nullptr;
            std::size_t size = 0;
            if (!safeReadStr(at, data, size)) return {};
            return { data, size };
        }

        bool descriptorName(std::uintptr_t desc, std::string_view& out) noexcept {
            if (!desc) return false;
            std::uintptr_t strObj = 0;
            if (!safeQword(desc + offsets::ClassDescriptor::ClassName, strObj) || !strObj)
                return false;
            out = viewStdString(strObj);
            return !out.empty();
        }

        __forceinline bool safeChildrenSpan(std::uintptr_t inst,
                                            std::uintptr_t& first, std::size_t& n) noexcept {
            first = 0;
            n = 0;
            __try {
                const std::uintptr_t list =
                    *reinterpret_cast<std::uintptr_t*>(inst + offsets::Instance::Children);
                if (!list) return true;
                const std::uintptr_t f = *reinterpret_cast<std::uintptr_t*>(list);
                const std::uintptr_t l = *reinterpret_cast<std::uintptr_t*>(list + sizeof(void*));
                if (l < f) return false;
                first = f;
                n = (l - f) / sizeof(typedefs::ChildrenList_t::value_type);
                return true;
            }
            __except (EXCEPTION_EXECUTE_HANDLER) {
                first = 0;
                n = 0;
                return false;
            }
        }

        __forceinline bool safeChildAt(std::uintptr_t first, std::size_t i,
                                       std::uintptr_t& child) noexcept {
            child = 0;
            __try {
                child = *reinterpret_cast<std::uintptr_t*>(
                    first + i * sizeof(typedefs::ChildrenList_t::value_type));
                return true;
            }
            __except (EXCEPTION_EXECUTE_HANDLER) {
                child = 0;
                return false;
            }
        }

    }

    std::string_view Instance::name() const noexcept {
        if (!ptr_) return {};
        std::uintptr_t holder = 0;
        if (!safeQword(ptr_ + offsets::Instance::NameStorage, holder)) return {};
        if (!holder || holder == 0xDEADBEEFDEADBEEFull) return {};
        return viewStdString(holder + offsets::Instance::NameField);
    }

    std::string_view Instance::className() const noexcept {
        if (!ptr_) return {};
        std::uintptr_t desc = 0;
        if (!safeQword(ptr_ + offsets::Instance::ClassDescriptor, desc)) return {};
        std::string_view out;
        descriptorName(desc, out);
        return out;
    }

    Instance Instance::parent() const noexcept {
        if (!ptr_) return {};
        return Instance(rd_qword(ptr_ + offsets::Instance::Parent));
    }

    std::vector<Instance> Instance::children() const {
        std::vector<Instance> out;
        if (!ptr_) return out;

        std::uintptr_t first = 0;
        std::size_t    n     = 0;
        if (!safeChildrenSpan(ptr_, first, n)) return out;
        if (!first || n == 0 || n > kMaxChildren) return out;

        out.reserve(n);
        for (std::size_t i = 0; i < n; ++i) {
            std::uintptr_t child = 0;
            if (!safeChildAt(first, i, child)) break;
            if (child) out.emplace_back(child);
        }
        return out;
    }

    Instance Instance::findFirstChild(std::string_view target) const {
        if (target.empty()) return {};
        for (const auto& c : children())
            if (c.name() == target) return c;
        return {};
    }

    Instance Instance::findFirstChildOfClass(std::string_view target) const {
        if (target.empty()) return {};
        for (const auto& c : children())
            if (c.className() == target) return c;
        return {};
    }

    Instance Instance::findFirstChildWhichIsA(std::string_view target) const {
        if (target.empty()) return {};
        for (const auto& c : children())
            if (c.isA(target)) return c;
        return {};
    }

    Instance Instance::findFirstDescendant(std::string_view target, int maxDepth) const {
        if (!ptr_ || target.empty() || maxDepth <= 0) return {};

        const auto kids = children();
        for (const auto& c : kids) {
            if (c.name() == target) return c;
        }
        for (const auto& c : kids) {
            if (auto hit = c.findFirstDescendant(target, maxDepth - 1)) return hit;
        }
        return {};
    }

    bool Instance::isA(std::string_view target) const noexcept {
        if (!ptr_ || target.empty()) return false;
        std::uintptr_t desc = 0;
        if (!safeQword(ptr_ + offsets::Instance::ClassDescriptor, desc)) return false;
        for (std::size_t depth = 0; depth < kMaxIsADepth && desc; ++depth) {
            std::string_view n;
            if (!descriptorName(desc, n)) break;
            if (n == target) return true;
            if (!offsets::ClassDescriptor::Base) break;
            std::uintptr_t next = 0;
            if (!safeQword(desc + offsets::ClassDescriptor::Base, next)) break;
            if (!next || next == desc) break;
            desc = next;
        }
        return false;
    }

    bool Instance::isDescendantOf(const Instance& ancestor) const noexcept {
        if (!ptr_ || !ancestor.raw()) return false;

        Instance cur = parent();
        for (std::size_t depth = 0; depth < kMaxAncestorDepth && cur.raw(); ++depth) {
            if (cur == ancestor) return true;
            cur = cur.parent();
        }
        return false;
    }

    namespace {

        struct MapFindResult {
            std::uint32_t slot;
            std::uint8_t  notFound;
            std::uint8_t  pad[3];
        };

    }

    std::string_view readStdString(std::uintptr_t at) noexcept {
        return viewStdString(at);
    }

    std::uintptr_t nameLookup(const char* name) noexcept {
        namespace addr = client::addresses;
        namespace defs = client::definitions;
        namespace td   = typedefs;

        if (!name || !*name) return 0;

        std::uintptr_t registry = 0;
        __try {
            registry = *reinterpret_cast<const std::uintptr_t*>(addr::RbxNameRegistry);
            if (!registry)
                registry = defs::RbxNameRegistryInit();
        }
        __except (EXCEPTION_EXECUTE_HANDLER) { return 0; }

        if (!registry) return 0;

        const auto sentinel = registry + offsets::NameRegistry::Empty;
        const auto mutex    = registry + offsets::NameRegistry::Mutex;

        std::uintptr_t atom = 0;
        bool locked = false;

        __try {
            reinterpret_cast<td::RbxSignalsMutexOp_t>(addr::MtxLock)(mutex);
            locked = true;

            const char* key = name;
            if (const auto slot = defs::RbxNameMapFind(
                    registry + offsets::NameRegistry::Map, &key))
                atom = *slot;
        }
        __except (EXCEPTION_EXECUTE_HANDLER) { atom = 0; }

        if (locked)
            reinterpret_cast<td::RbxSignalsMutexOp_t>(addr::MtxUnlock)(mutex);

        return atom == sentinel ? 0 : atom;
    }

    std::uintptr_t findDescriptorEntry(lua_State* L, int idx, std::uintptr_t classDescriptor) noexcept {
        luaL_checktype(L, idx, LUA_TSTRING);

        if (!classDescriptor) return 0;

        const char* name = lua_tostring(L, idx);

        const auto atom = nameLookup(name);
        if (!atom) return 0;

        const auto map = classDescriptor + offsets::PropertyMap::Base;

        __try {
            if (*reinterpret_cast<const std::uint32_t*>(map + offsets::PropertyMap::Count) == 0)
                return 0;

            MapFindResult out{};
            const std::uintptr_t key = atom;

            client::definitions::RbxPropertyMapFind(map, &out, &key, 0);
            if (out.notFound) return 0;

            const auto control = *reinterpret_cast<const std::uintptr_t*>(
                map + offsets::PropertyMap::Control);
            const auto entries = *reinterpret_cast<const std::uintptr_t*>(
                map + offsets::PropertyMap::Entries);
            const auto mask = *reinterpret_cast<const std::uint32_t*>(
                map + offsets::PropertyMap::Mask);

            if (!control || !entries) return 0;

            const auto index = *reinterpret_cast<const std::uint32_t*>(
                control + 4ull * out.slot) & mask;

            const auto entry = entries + offsets::PropertyMap::EntryStride * index;

            return *reinterpret_cast<const std::uintptr_t*>(entry) ? entry : 0;
        }
        __except (EXCEPTION_EXECUTE_HANDLER) {
            return 0;
        }
    }

    std::uintptr_t findPropertyDescriptor(lua_State* L, int idx, std::uintptr_t classDescriptor) noexcept {
        const auto entry = findDescriptorEntry(L, idx, classDescriptor);
        if (!entry) return 0;

        std::uintptr_t desc = 0;
        if (!safeQword(entry, desc)) return 0;
        return desc;
    }

    bool readEnumItemValue(std::uintptr_t propertyDescriptor, std::uintptr_t instance,
                           std::int32_t& out) noexcept {
        out = 0;
        if (!propertyDescriptor || !instance) return false;

        __try {
            const auto vft = *reinterpret_cast<const std::uintptr_t*>(propertyDescriptor);
            if (!vft) return false;

            const auto getItem = *reinterpret_cast<const std::uintptr_t*>(
                vft + offsets::DescriptorVft::GetItem);
            if (!getItem) return false;

            const auto getFn = reinterpret_cast<
                std::uintptr_t(__fastcall*)(std::uintptr_t, std::uintptr_t)>(getItem);

            const auto itemPtr = getFn(propertyDescriptor, instance);
            if (!itemPtr) return false;

            out = *reinterpret_cast<const std::int32_t*>(
                itemPtr + offsets::EnumItem::Value);
            return true;
        }
        __except (EXCEPTION_EXECUTE_HANDLER) {
            out = 0;
            return false;
        }
    }

    bool readEnumProperty(lua_State* L, int idx, std::uintptr_t instance,
                          std::int32_t& out) noexcept {
        out = 0;
        if (!instance) return false;

        std::uintptr_t classDesc = 0;
        if (!safeQword(instance + offsets::Instance::ClassDescriptor, classDesc) || !classDesc)
            return false;

        const auto entry = findDescriptorEntry(L, idx, classDesc);
        if (!entry) return false;

        std::uintptr_t desc = 0;
        __try {
            if (*reinterpret_cast<const int*>(entry + offsets::DescriptorEntry::Kind) != 0)
                return false;
            desc = *reinterpret_cast<const std::uintptr_t*>(entry);
        }
        __except (EXCEPTION_EXECUTE_HANDLER) {
            return false;
        }

        if (!desc) return false;
        return readEnumItemValue(desc, instance, out);
    }

    void Instance::findChildrenOfClasses(std::initializer_list<std::string_view> targets,
                                         std::vector<Instance>& out) const {
        out.assign(targets.size(), Instance{});
        if (!ptr_ || targets.size() == 0) return;

        std::size_t remaining = targets.size();
        for (const auto& c : children()) {
            if (!remaining) break;

            const auto cn = c.className();
            if (cn.empty()) continue;

            std::size_t t = 0;
            for (auto want : targets) {
                if (!out[t] && cn == want) { out[t] = c; --remaining; break; }
                ++t;
            }
        }
    }

}
