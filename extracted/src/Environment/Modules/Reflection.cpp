#include "Reflection.hpp"
#include "Register.hpp"

#include "../../Roblox/Classes/Instance.hpp"
#include "../../Roblox/Engine/DataModelResolver.hpp"
#include "../../core/Utils.hpp"
#include "../../core/log.hpp"

#include "../../Roblox/Luau/VM/include/lua.h"
#include "../../Roblox/Luau/VM/include/lualib.h"

#include <Roblox/Update/Client/Offsets.h>
#include <Roblox/Update/Client/Typedefs.h>
#include <Roblox/Update/Client/Addresses.h>
#include <Roblox/Update/Client/Definitions.h>
#include <Roblox/Update/Client/ReflectionTypes.h>

#include <Windows.h>
#include <intrin.h>

#include <cmath>
#include <cstdint>
#include <cstdio>
#include <cstring>
#include <mutex>
#include <string>
#include <unordered_map>

namespace vel::modules::reflection {

    namespace {

        namespace off = vel::rbx::offsets;
        namespace rt  = vel::rbx::reflection;

        struct vector_2 { float x, y; };
        struct vector_3 { float x, y, z; };
        struct color_3  { float r, g, b; };

        void lua_pushvector2(lua_State* L, double x, double y) {
            lua_getglobal(L, "Vector2");
            lua_getfield(L, -1, "new");

            lua_pushnumber(L, x);
            lua_pushnumber(L, y);

            lua_pcall(L, 2, 1, 0);
        }

        void lua_pushvector3(lua_State* L, double x, double y, double z) {
            lua_getglobal(L, "Vector3");
            lua_getfield(L, -1, "new");
            lua_pushnumber(L, x);

            lua_pushnumber(L, y);
            lua_pushnumber(L, z);

            lua_pcall(L, 3, 1, 0);
        }

        vector_2 lua_tovector2(lua_State* L, int idx) {
            std::string typeName = luaL_typename(L, idx);
            if (typeName != "Vector2")
                luaL_error(L, "Expected Vector2 got '%s'", typeName.c_str());

            vector_2 v2 = { 0, 0 };

            lua_getfield(L, idx, "x");

            v2.x = static_cast<float>(luaL_optnumber(L, -1, 0));
            lua_pop(L, 1);

            lua_getfield(L, idx, "y");

            v2.y = static_cast<float>(luaL_optnumber(L, -1, 0));
            lua_pop(L, 1);

            return v2;
        }

        vector_3 lua_tovector3(lua_State* L, int idx) {
            std::string typeName = luaL_typename(L, idx);
            if (typeName != "Vector3")
                luaL_error(L, "Expected Vector3 got '%s'", typeName.c_str());

            vector_3 v3 = { 0, 0, 0 };

            lua_getfield(L, idx, "x");
            v3.x = static_cast<float>(luaL_optnumber(L, -1, 0));
            lua_pop(L, 1);

            lua_getfield(L, idx, "y");
            v3.y = static_cast<float>(luaL_optnumber(L, -1, 0));
            lua_pop(L, 1);

            lua_getfield(L, idx, "z");
            v3.z = static_cast<float>(luaL_optnumber(L, -1, 0));

            lua_pop(L, 1);

            return v3;
        }

        color_3 lua_tocolor3(lua_State* L, int idx) {
            std::string typeName = luaL_typename(L, idx);
            if (typeName != "Color3")
                luaL_error(L, "Expected Color3 got '%s'", typeName.c_str());

            color_3 v3 = { 0, 0, 0 };

            lua_getfield(L, idx, "r");
            v3.r = static_cast<float>(lua_tonumber(L, -1));
            lua_pop(L, 1);

            lua_getfield(L, idx, "g");
            v3.g = static_cast<float>(lua_tonumber(L, -1));
            lua_pop(L, 1);

            lua_getfield(L, idx, "b");

            v3.b = static_cast<float>(lua_tonumber(L, -1));
            lua_pop(L, 1);

            return v3;
        }

        struct alignas(16) SystemAddress {
            struct PEERID {
                int peerID;
            };

            PEERID remoteId;
            unsigned char _reserved[60];
        };

        struct shared_string_t {
            char pad_0[0x18];
            std::string content;
        };

        void rbxStdStringInit(void* dst, const char* src, std::size_t len) {
            auto* b = reinterpret_cast<unsigned char*>(dst);
            std::memset(b, 0, 32);
            if (len < 16) {
                if (len && src) std::memcpy(b, src, len);
                b[len] = 0;
                *reinterpret_cast<std::uint64_t*>(b + 16) = len;
                *reinterpret_cast<std::uint64_t*>(b + 24) = 15;
                return;
            }
            std::size_t cap = len | 15;
            const std::size_t bytes = cap + 1;

            unsigned char* buf = nullptr;
            if (bytes < 0x1000) {
                buf = reinterpret_cast<unsigned char*>(
                    vel::rbx::client::definitions::RbxAllocate(bytes));
            }
            else {
                auto* raw = reinterpret_cast<unsigned char*>(
                    vel::rbx::client::definitions::RbxAllocate(bytes + 39));
                if (raw) {
                    buf = reinterpret_cast<unsigned char*>(
                        (reinterpret_cast<std::uintptr_t>(raw) + 39) & ~std::uintptr_t(0x1F));
                    reinterpret_cast<unsigned char**>(buf)[-1] = raw;
                }
            }

            if (!buf) {
                *reinterpret_cast<std::uint64_t*>(b + 24) = 15;
                return;
            }

            std::memcpy(buf, src, len);
            buf[len] = 0;
            *reinterpret_cast<unsigned char**>(b + 0)  = buf;
            *reinterpret_cast<std::uint64_t*>(b + 16)  = len;
            *reinterpret_cast<std::uint64_t*>(b + 24)  = cap;
        }

        void rbxStdStringFree(void* dst) {
            auto* b = reinterpret_cast<unsigned char*>(dst);
            std::uint64_t cap = *reinterpret_cast<std::uint64_t*>(b + 24);
            if (cap < 16) return;
            void* ptr = *reinterpret_cast<void**>(b);
            if (!ptr) return;
            if (cap + 1 >= 0x1000) {
                ptr = *reinterpret_cast<void**>(reinterpret_cast<unsigned char*>(ptr) - 8);
            }
            vel::rbx::client::definitions::RbxDeallocate(ptr);
        }

        std::mutex g_scriptableMu;
        std::unordered_map<std::uintptr_t,
            std::unordered_map<std::uintptr_t, bool>> g_scriptableOverride;
        std::unordered_map<std::uintptr_t, bool>      g_scriptableOriginal;

        void restoreScriptableBit(std::uintptr_t desc, bool original) noexcept {
            __try {
                auto* flags = reinterpret_cast<std::uint32_t*>(
                    desc + off::PropertyDescriptor::ScriptableFlags);
                if (original) *flags |= off::PropertyDescriptor::ScriptableMask;
                else          *flags &= ~off::PropertyDescriptor::ScriptableMask;
            }
            __except (EXCEPTION_EXECUTE_HANDLER) {}
        }

        bool originalScriptable(std::uintptr_t desc, std::uint32_t flags) noexcept {
            std::lock_guard<std::mutex> lk(g_scriptableMu);
            auto it = g_scriptableOriginal.find(desc);
            if (it != g_scriptableOriginal.end()) return it->second;
            return (flags & off::PropertyDescriptor::ScriptableMask) != 0;
        }

        bool resolveScriptable(lua_State* L, int instIdx, int propIdx,
                               std::uintptr_t& instOut, std::uintptr_t& descOut,
                               std::uint32_t*& flagsOut) {
            vel::utils::checkInstance(L, instIdx);
            luaL_checktype(L, propIdx, LUA_TSTRING);

            const auto instancePtr =
                *reinterpret_cast<std::uintptr_t*>(lua_touserdata(L, instIdx));
            if (!instancePtr) return false;

            std::uintptr_t classDesc = 0;
            if (!vel::utils::readPtr(instancePtr + off::Instance::ClassDescriptor,
                                     classDesc) || !classDesc)
                return false;

            const auto desc = vel::rbx::findPropertyDescriptor(L, propIdx,
                classDesc);
            if (!desc) return false;

            instOut  = instancePtr;
            descOut  = desc;
            flagsOut = reinterpret_cast<std::uint32_t*>(
                desc + off::PropertyDescriptor::ScriptableFlags);
            return true;
        }

    }

    namespace {

        // Write-only members expose a setter but no usable getter, so reading
        // them through their own GetSet yields a wrong value. Each one mirrors a
        // readable public property, so the value is taken from the twin while the
        // hidden flag still comes from the write-only descriptor itself.
        const char* readableTwinOf(const char* name) {
            if (!name) return nullptr;
            if (std::strcmp(name, "siz") == 0) return "Size";
            return nullptr;
        }

    }

    int rbx_gethiddenproperty(lua_State* L) {
        lua_rawcheckstack(L, 13);
        luaL_checktype(L, 1, LUA_TUSERDATA);
        luaL_checktype(L, 2, LUA_TSTRING);

        vel::utils::checkInstance(L, 1);

        const auto InstancePtr = *reinterpret_cast<std::uintptr_t*>(lua_touserdata(L, 1));
        const auto Property = lua_tostring(L, 2);

        const auto entry = vel::rbx::findDescriptorEntry(L, 2,
            *reinterpret_cast<std::uintptr_t*>(InstancePtr + off::Instance::ClassDescriptor));
        if (!entry) { lua_pushnil(L); return 1; }

        const auto derefEntry      = *reinterpret_cast<std::uintptr_t*>(entry);
        const auto ClassDescriptor = *reinterpret_cast<std::uintptr_t*>(InstancePtr + off::Instance::ClassDescriptor);

        int descriptor_type = *reinterpret_cast<int*>(entry + off::DescriptorEntry::Kind);
        if (descriptor_type != 0x0) {
            const auto cls = vel::rbx::Instance(InstancePtr).className();
            char msg[256];
            std::snprintf(msg, sizeof(msg), "%.*s.%s is not a property",
                static_cast<int>(cls.size()), cls.data(), Property);
            luaL_argerrorL(L, 2, msg);
        }

        // Scriptability is read from the REQUESTED descriptor: the twin below is
        // public, so taking the flag from it would report hidden = false.
        const bool is_scriptable     = originalScriptable(derefEntry, *reinterpret_cast<DWORD*>(derefEntry + off::PropertyDescriptor::ScriptableFlags));

        std::uintptr_t valueEntry = derefEntry;

        if (const char* twin = readableTwinOf(Property)) {
            if (const auto twinEntry = vel::rbx::findDescriptorEntry(L, 2, ClassDescriptor)) {
                if (*reinterpret_cast<int*>(twinEntry + off::DescriptorEntry::Kind) == 0x0)
                    valueEntry = *reinterpret_cast<std::uintptr_t*>(twinEntry);
            }
        }

        const std::uintptr_t get_set_impl = *reinterpret_cast<std::uintptr_t*>(valueEntry + off::PropertyDescriptor::GetSetImpl);
        const std::uintptr_t get_set_vft  = *reinterpret_cast<std::uintptr_t*>(get_set_impl);
        const std::uintptr_t getter       = *reinterpret_cast<std::uintptr_t*>(get_set_vft + off::GetSetVft::Getter);

        const std::uintptr_t ttype   = *reinterpret_cast<std::uintptr_t*>(valueEntry + off::PropertyDescriptor::Type);
        const int typeNum            = *reinterpret_cast<int*>(ttype + off::ReflectionType::Tag);

        #if VEL_LOGGING
            {
                const auto _traceCls = vel::rbx::Instance(InstancePtr).className();
                VEL_LOG("[gethiddenprop] %.*s.%s type=0x%X", static_cast<int>(_traceCls.size()), _traceCls.data(), Property, typeNum);
            }
        #endif

        try {
        switch (typeNum) {
            case rt::Enum: {

                struct alignas(8) { std::int32_t value; std::int32_t _pad; } buf{};
                vel::rbx::readEnumItemValue(valueEntry, InstancePtr, buf.value);

                std::uintptr_t namePtr = *reinterpret_cast<std::uintptr_t*>(ttype + off::ReflectionType::Name);
                std::string enumName;
                if (namePtr) {
                    std::uint64_t sz  = *reinterpret_cast<std::uint64_t*>(namePtr + 16);
                    std::uint64_t cap = *reinterpret_cast<std::uint64_t*>(namePtr + 24);
                    if (cap <= 256 && sz <= cap && sz > 0 && sz <= 128) {
                        const char* d = (cap >= 16)
                            ? *reinterpret_cast<const char* const*>(namePtr)
                            : reinterpret_cast<const char*>(namePtr);
                        if (d) {
                            bool ok = true;
                            for (std::uint64_t i = 0; i < sz; ++i) {
                                char c = d[i];
                                if (!((c >= 'A' && c <= 'Z') || (c >= 'a' && c <= 'z') ||
                                      (c >= '0' && c <= '9') || c == '_')) { ok = false; break; }
                            }
                            if (ok) enumName.assign(d, sz);
                        }
                    }
                }

                if (!enumName.empty()) {
                    lua_getglobal(L, "Enum");
                    lua_getfield(L, -1, enumName.c_str());
                    lua_remove(L, -2);
                    lua_getfield(L, -1, "FromValue");
                    lua_pushvalue(L, -2);
                    lua_remove(L, -3);
                    lua_pushinteger(L, buf.value);
                    if (lua_pcall(L, 2, 1, 0) != LUA_OK) {
                        lua_pop(L, 1);
                        lua_pushinteger(L, buf.value);
                    }
                } else {
                    lua_pushinteger(L, buf.value);
                }
                lua_pushboolean(L, !is_scriptable);
                return 2;
            }
            case rt::Bool: {
                auto fn = reinterpret_cast<bool(__fastcall*)(std::uintptr_t, std::uintptr_t)>(getter);
                lua_pushboolean(L, fn(get_set_impl, InstancePtr));
                lua_pushboolean(L, !is_scriptable);
                return 2;
            }
            case rt::Int: {
                auto fn = reinterpret_cast<int(__fastcall*)(std::uintptr_t, std::uintptr_t)>(getter);
                lua_pushinteger(L, fn(get_set_impl, InstancePtr));
                lua_pushboolean(L, !is_scriptable);
                return 2;
            }
            case rt::Int64: {
                auto fn = reinterpret_cast<int(__fastcall*)(std::uintptr_t, std::uintptr_t)>(getter);
                lua_pushnumber(L, static_cast<double>(fn(get_set_impl, InstancePtr)));
                lua_pushboolean(L, !is_scriptable);
                return 2;
            }
            case rt::Float: {
                auto fn = reinterpret_cast<float(__fastcall*)(std::uintptr_t, std::uintptr_t)>(getter);
                lua_pushnumber(L, fn(get_set_impl, InstancePtr));
                lua_pushboolean(L, !is_scriptable);
                return 2;
            }
            case rt::Double: {
                auto fn = reinterpret_cast<double(__fastcall*)(std::uintptr_t, std::uintptr_t)>(getter);
                lua_pushnumber(L, fn(get_set_impl, InstancePtr));
                lua_pushboolean(L, !is_scriptable);
                return 2;
            }
            case rt::String: {
                auto fn = reinterpret_cast<void(__fastcall*)(std::uintptr_t, void*, std::uintptr_t)>(getter);

                alignas(16) unsigned char raw[64] = {};
                fn(get_set_impl, raw, InstancePtr);

                std::uint64_t sz  = *reinterpret_cast<std::uint64_t*>(raw + 16);
                std::uint64_t cap = *reinterpret_cast<std::uint64_t*>(raw + 24);

                const char* data = nullptr;
                if (cap <= 0x100000 && sz <= cap) {
                    data = (cap >= 16) ? *reinterpret_cast<const char* const*>(raw)
                                       : reinterpret_cast<const char*>(raw);
                }
                if (data && sz > 0) lua_pushlstring(L, data, sz);
                else                lua_pushlstring(L, "", 0);

                if (cap >= 16 && data) {
                    std::uint64_t alloc_size = cap + 1;
                    const char* alloc_ptr = data;
                    if (alloc_size >= 0x1000) {
                        alloc_size += 39;
                        alloc_ptr = *reinterpret_cast<const char* const*>(data - 8);
                    }
                    vel::rbx::client::definitions::RbxDeallocate(
                        const_cast<void*>(reinterpret_cast<const void*>(alloc_ptr)));
                }

                lua_pushboolean(L, !is_scriptable);
                return 2;
            }
            case rt::SystemAddress: {
                auto fn = reinterpret_cast<void(__fastcall*)(std::uintptr_t, SystemAddress*, std::uintptr_t)>(getter);
                SystemAddress result;
                fn(get_set_impl, &result, InstancePtr);
                lua_pushnumber(L, result.remoteId.peerID);
                lua_pushboolean(L, !is_scriptable);
                return 2;
            }
            case rt::SharedString: {
                auto fn = reinterpret_cast<void(__fastcall*)(std::uintptr_t, shared_string_t**, std::uintptr_t)>(getter);
                shared_string_t* result;
                fn(get_set_impl, &result, InstancePtr);
                lua_pushlstring(L, result->content.c_str(), result->content.size());
                lua_pushboolean(L, !is_scriptable);
                return 2;
            }
            case rt::BinaryString: {

                struct alignas(16) rbx_binstr { char raw[128]; } buf{};

                auto fn = reinterpret_cast<void(__fastcall*)(std::uintptr_t, rbx_binstr*, std::uintptr_t)>(getter);
                fn(get_set_impl, &buf, InstancePtr);

                std::uint64_t capacity = *reinterpret_cast<std::uint64_t*>(buf.raw + 24);
                std::uint64_t size     = *reinterpret_cast<std::uint64_t*>(buf.raw + 16);
                const char* data;
                if (capacity >= 16) {

                    data = *reinterpret_cast<const char* const*>(buf.raw);
                } else {

                    data = buf.raw;
                }
                lua_pushlstring(L, data, size);

                if (capacity >= 16 && data) {
                    std::uint64_t alloc_size = capacity + 1;
                    const char* alloc_ptr = data;
                    if (alloc_size >= 0x1000) {
                        alloc_size += 39;
                        alloc_ptr = *reinterpret_cast<const char* const*>(data - 8);
                    }
                    vel::rbx::client::definitions::RbxDeallocate(
                        const_cast<void*>(reinterpret_cast<const void*>(alloc_ptr)));
                }

                lua_pushboolean(L, !is_scriptable);
                return 2;
            }
            case rt::Vector3: {

                struct alignas(16) { float x, y, z, _pad; } buf{};
                auto fn = reinterpret_cast<void(__fastcall*)(std::uintptr_t, void*, std::uintptr_t)>(getter);
                fn(get_set_impl, &buf, InstancePtr);
                lua_pushvector3(L, buf.x, buf.y, buf.z);
                lua_pushboolean(L, !is_scriptable);
                return 2;
            }
            case rt::Vector2: {

                struct alignas(8) { float x, y; } buf{};
                auto fn = reinterpret_cast<void(__fastcall*)(std::uintptr_t, void*, std::uintptr_t)>(getter);
                fn(get_set_impl, &buf, InstancePtr);
                lua_pushvector2(L, buf.x, buf.y);
                lua_pushboolean(L, !is_scriptable);
                return 2;
            }
            case rt::Vector3Int16: {

                struct alignas(8) { std::int16_t x, y, z, _pad; } buf{};
                auto fn = reinterpret_cast<void(__fastcall*)(std::uintptr_t, void*, std::uintptr_t)>(getter);
                fn(get_set_impl, &buf, InstancePtr);
                lua_pushvector3(L, buf.x, buf.y, buf.z);
                lua_pushboolean(L, !is_scriptable);
                return 2;
            }
            case rt::Vector2Int16: {

                struct alignas(4) { std::int16_t x, y; } buf{};
                auto fn = reinterpret_cast<void(__fastcall*)(std::uintptr_t, void*, std::uintptr_t)>(getter);
                fn(get_set_impl, &buf, InstancePtr);
                lua_pushvector2(L, buf.x, buf.y);
                lua_pushboolean(L, !is_scriptable);
                return 2;
            }
            case rt::Color3: {

                struct alignas(16) { float r, g, b, _pad; } buf{};
                auto fn = reinterpret_cast<void(__fastcall*)(std::uintptr_t, void*, std::uintptr_t)>(getter);
                fn(get_set_impl, &buf, InstancePtr);

                lua_getglobal(L, "Color3");
                lua_getfield(L, -1, "new");
                lua_remove(L, -2);
                lua_pushnumber(L, buf.r);
                lua_pushnumber(L, buf.g);
                lua_pushnumber(L, buf.b);
                if (lua_pcall(L, 3, 1, 0) != LUA_OK) {
                    lua_pop(L, 1);
                    lua_pushnil(L);
                }
                lua_pushboolean(L, !is_scriptable);
                return 2;
            }
            case rt::Color3uint8: {

                struct alignas(16) { std::uint8_t r, g, b, _pad; std::uint32_t _pad2[3]; } buf{};
                auto fn = reinterpret_cast<void(__fastcall*)(std::uintptr_t, void*, std::uintptr_t)>(getter);
                fn(get_set_impl, &buf, InstancePtr);

                lua_getglobal(L, "Color3");
                lua_getfield(L, -1, "fromRGB");
                lua_remove(L, -2);
                lua_pushinteger(L, buf.r);
                lua_pushinteger(L, buf.g);
                lua_pushinteger(L, buf.b);
                if (lua_pcall(L, 3, 1, 0) != LUA_OK) {
                    lua_pop(L, 1);
                    lua_pushnil(L);
                }
                lua_pushboolean(L, !is_scriptable);
                return 2;
            }
            case rt::UDim: {

                struct alignas(8) { float scale; std::int32_t offset; } buf{};
                auto fn = reinterpret_cast<void(__fastcall*)(std::uintptr_t, void*, std::uintptr_t)>(getter);
                fn(get_set_impl, &buf, InstancePtr);

                lua_getglobal(L, "UDim");
                lua_getfield(L, -1, "new");
                lua_remove(L, -2);
                lua_pushnumber(L, buf.scale);
                lua_pushinteger(L, buf.offset);
                if (lua_pcall(L, 2, 1, 0) != LUA_OK) {
                    lua_pop(L, 1);
                    lua_pushnil(L);
                }
                lua_pushboolean(L, !is_scriptable);
                return 2;
            }
            case rt::UDim2: {

                struct alignas(16) {
                    float xScale; std::int32_t xOffset;
                    float yScale; std::int32_t yOffset;
                } buf{};
                auto fn = reinterpret_cast<void(__fastcall*)(std::uintptr_t, void*, std::uintptr_t)>(getter);
                fn(get_set_impl, &buf, InstancePtr);

                lua_getglobal(L, "UDim2");
                lua_getfield(L, -1, "new");
                lua_remove(L, -2);
                lua_pushnumber(L, buf.xScale);
                lua_pushinteger(L, buf.xOffset);
                lua_pushnumber(L, buf.yScale);
                lua_pushinteger(L, buf.yOffset);
                if (lua_pcall(L, 4, 1, 0) != LUA_OK) {
                    lua_pop(L, 1);
                    lua_pushnil(L);
                }
                lua_pushboolean(L, !is_scriptable);
                return 2;
            }
            case rt::CoordinateFrame: {

                struct alignas(16) {
                    float r00, r01, r02;
                    float r10, r11, r12;
                    float r20, r21, r22;
                    float x, y, z;
                } buf{};
                auto fn = reinterpret_cast<void(__fastcall*)(std::uintptr_t, void*, std::uintptr_t)>(getter);
                fn(get_set_impl, &buf, InstancePtr);

                lua_getglobal(L, "CFrame");
                lua_getfield(L, -1, "new");
                lua_remove(L, -2);
                lua_pushnumber(L, buf.x);   lua_pushnumber(L, buf.y);   lua_pushnumber(L, buf.z);
                lua_pushnumber(L, buf.r00); lua_pushnumber(L, buf.r01); lua_pushnumber(L, buf.r02);
                lua_pushnumber(L, buf.r10); lua_pushnumber(L, buf.r11); lua_pushnumber(L, buf.r12);
                lua_pushnumber(L, buf.r20); lua_pushnumber(L, buf.r21); lua_pushnumber(L, buf.r22);
                if (lua_pcall(L, 12, 1, 0) != LUA_OK) {
                    lua_pop(L, 1);
                    lua_pushnil(L);
                }
                lua_pushboolean(L, !is_scriptable);
                return 2;
            }
            case rt::OptionalCoordinateFrame: {

                struct alignas(16) {
                    float r00, r01, r02;
                    float r10, r11, r12;
                    float r20, r21, r22;
                    float x, y, z;
                    std::uint8_t hasValue;
                    std::uint8_t _pad[15];
                } buf{};
                auto fn = reinterpret_cast<void(__fastcall*)(std::uintptr_t, void*, std::uintptr_t)>(getter);
                fn(get_set_impl, &buf, InstancePtr);

                if (!buf.hasValue) {
                    lua_pushnil(L);
                    lua_pushboolean(L, !is_scriptable);
                    return 2;
                }

                lua_getglobal(L, "CFrame");
                lua_getfield(L, -1, "new");
                lua_remove(L, -2);
                lua_pushnumber(L, buf.x);   lua_pushnumber(L, buf.y);   lua_pushnumber(L, buf.z);
                lua_pushnumber(L, buf.r00); lua_pushnumber(L, buf.r01); lua_pushnumber(L, buf.r02);
                lua_pushnumber(L, buf.r10); lua_pushnumber(L, buf.r11); lua_pushnumber(L, buf.r12);
                lua_pushnumber(L, buf.r20); lua_pushnumber(L, buf.r21); lua_pushnumber(L, buf.r22);
                if (lua_pcall(L, 12, 1, 0) != LUA_OK) {
                    lua_pop(L, 1);
                    lua_pushnil(L);
                }
                lua_pushboolean(L, !is_scriptable);
                return 2;
            }
            case rt::PhysicalProperties: {

                struct alignas(16) {
                    std::uint8_t hasCustom; std::uint8_t _pad[3];
                    float density;
                    float elasticity;
                    float friction;
                    float frictionWeight;
                    float elasticityWeight;
                    float acousticAbsorption;
                } buf{};
                auto fn = reinterpret_cast<void(__fastcall*)(std::uintptr_t, void*, std::uintptr_t)>(getter);
                fn(get_set_impl, &buf, InstancePtr);

                if (!buf.hasCustom) {
                    lua_pushnil(L);
                    lua_pushboolean(L, !is_scriptable);
                    return 2;
                }

                lua_getglobal(L, "PhysicalProperties");
                lua_getfield(L, -1, "new");
                lua_remove(L, -2);
                lua_pushnumber(L, buf.density);
                lua_pushnumber(L, buf.friction);
                lua_pushnumber(L, buf.elasticity);
                lua_pushnumber(L, buf.frictionWeight);
                lua_pushnumber(L, buf.elasticityWeight);
                lua_pushnumber(L, buf.acousticAbsorption);
                if (lua_pcall(L, 6, 1, 0) != LUA_OK) {

                    lua_pop(L, 1);
                    lua_getglobal(L, "PhysicalProperties");
                    lua_getfield(L, -1, "new");
                    lua_remove(L, -2);
                    lua_pushnumber(L, buf.density);
                    lua_pushnumber(L, buf.friction);
                    lua_pushnumber(L, buf.elasticity);
                    lua_pushnumber(L, buf.frictionWeight);
                    lua_pushnumber(L, buf.elasticityWeight);
                    if (lua_pcall(L, 5, 1, 0) != LUA_OK) {
                        lua_pop(L, 1);
                        lua_pushnil(L);
                    }
                }
                lua_pushboolean(L, !is_scriptable);
                return 2;
            }
            case rt::BrickColor: {

                struct alignas(4) { std::int32_t number; } buf{};
                auto fn = reinterpret_cast<void(__fastcall*)(std::uintptr_t, void*, std::uintptr_t)>(getter);
                fn(get_set_impl, &buf, InstancePtr);

                lua_getglobal(L, "BrickColor");
                lua_getfield(L, -1, "new");
                lua_remove(L, -2);
                lua_pushinteger(L, buf.number);
                if (lua_pcall(L, 1, 1, 0) != LUA_OK) {
                    lua_pop(L, 1);
                    lua_pushnil(L);
                }
                lua_pushboolean(L, !is_scriptable);
                return 2;
            }
            case rt::SecurityCapabilities: {

                auto fn = reinterpret_cast<std::uint64_t(__fastcall*)(std::uintptr_t, std::uintptr_t)>(getter);
                std::uint64_t value = fn(get_set_impl, InstancePtr);
                lua_pushnumber(L, static_cast<double>(value));
                lua_pushboolean(L, !is_scriptable);
                return 2;
            }
            case rt::Rect2d: {

                struct alignas(16) { float minX, minY, maxX, maxY; } buf{};
                auto fn = reinterpret_cast<void(__fastcall*)(std::uintptr_t, void*, std::uintptr_t)>(getter);
                fn(get_set_impl, &buf, InstancePtr);

                lua_getglobal(L, "Rect");
                lua_getfield(L, -1, "new");
                lua_remove(L, -2);
                lua_pushnumber(L, buf.minX);
                lua_pushnumber(L, buf.minY);
                lua_pushnumber(L, buf.maxX);
                lua_pushnumber(L, buf.maxY);
                if (lua_pcall(L, 4, 1, 0) != LUA_OK) {
                    lua_pop(L, 1);
                    lua_pushnil(L);
                }
                lua_pushboolean(L, !is_scriptable);
                return 2;
            }
            case rt::Faces: {

                struct alignas(4) { std::uint32_t mask; } buf{};
                auto fn = reinterpret_cast<void(__fastcall*)(std::uintptr_t, void*, std::uintptr_t)>(getter);
                fn(get_set_impl, &buf, InstancePtr);

                lua_newtable(L);
                lua_pushboolean(L, (buf.mask & (1u << 0)) != 0); lua_setfield(L, -2, "Right");
                lua_pushboolean(L, (buf.mask & (1u << 1)) != 0); lua_setfield(L, -2, "Top");
                lua_pushboolean(L, (buf.mask & (1u << 2)) != 0); lua_setfield(L, -2, "Back");
                lua_pushboolean(L, (buf.mask & (1u << 3)) != 0); lua_setfield(L, -2, "Left");
                lua_pushboolean(L, (buf.mask & (1u << 4)) != 0); lua_setfield(L, -2, "Bottom");
                lua_pushboolean(L, (buf.mask & (1u << 5)) != 0); lua_setfield(L, -2, "Front");
                lua_pushboolean(L, !is_scriptable);
                return 2;
            }
            case rt::Axes: {

                struct alignas(4) { std::uint32_t mask; } buf{};
                auto fn = reinterpret_cast<void(__fastcall*)(std::uintptr_t, void*, std::uintptr_t)>(getter);
                fn(get_set_impl, &buf, InstancePtr);

                lua_newtable(L);
                lua_pushboolean(L, (buf.mask & (1u << 0)) != 0); lua_setfield(L, -2, "X");
                lua_pushboolean(L, (buf.mask & (1u << 1)) != 0); lua_setfield(L, -2, "Y");
                lua_pushboolean(L, (buf.mask & (1u << 2)) != 0); lua_setfield(L, -2, "Z");
                lua_pushboolean(L, !is_scriptable);
                return 2;
            }
            case rt::NumberRange: {

                struct alignas(8) { float min, max; } buf{};
                auto fn = reinterpret_cast<void(__fastcall*)(std::uintptr_t, void*, std::uintptr_t)>(getter);
                fn(get_set_impl, &buf, InstancePtr);

                lua_getglobal(L, "NumberRange");
                lua_getfield(L, -1, "new");
                lua_remove(L, -2);
                lua_pushnumber(L, buf.min);
                lua_pushnumber(L, buf.max);
                if (lua_pcall(L, 2, 1, 0) != LUA_OK) {
                    lua_pop(L, 1);
                    lua_pushnil(L);
                }
                lua_pushboolean(L, !is_scriptable);
                return 2;
            }
            case rt::Ray: {

                struct alignas(16) {
                    float ox, oy, oz, _padA;
                    float dx, dy, dz, _padB;
                } buf{};
                auto fn = reinterpret_cast<void(__fastcall*)(std::uintptr_t, void*, std::uintptr_t)>(getter);
                fn(get_set_impl, &buf, InstancePtr);

                lua_getglobal(L, "Ray");
                lua_getfield(L, -1, "new");
                lua_remove(L, -2);
                lua_pushvector3(L, buf.ox, buf.oy, buf.oz);
                lua_pushvector3(L, buf.dx, buf.dy, buf.dz);
                if (lua_pcall(L, 2, 1, 0) != LUA_OK) {
                    lua_pop(L, 1);
                    lua_pushnil(L);
                }
                lua_pushboolean(L, !is_scriptable);
                return 2;
            }
            case rt::ContentId: {

                const auto desc_vft = *reinterpret_cast<std::uintptr_t*>(derefEntry);
                const auto getStr   = *reinterpret_cast<std::uintptr_t*>(desc_vft + off::DescriptorVft::GetString);
                auto fn = reinterpret_cast<void(__fastcall*)(std::uintptr_t, void*, std::uintptr_t)>(getStr);

                alignas(16) unsigned char raw[64] = {};
                fn(derefEntry, raw, InstancePtr);

                std::uint64_t sz  = *reinterpret_cast<std::uint64_t*>(raw + 16);
                std::uint64_t cap = *reinterpret_cast<std::uint64_t*>(raw + 24);

                const char* data = nullptr;
                if (cap <= 0x100000 && sz <= cap) {
                    data = (cap >= 16) ? *reinterpret_cast<const char* const*>(raw)
                                       : reinterpret_cast<const char*>(raw);
                }
                if (data && sz > 0) lua_pushlstring(L, data, sz);
                else                lua_pushlstring(L, "", 0);

                if (cap >= 16 && data) {
                    std::uint64_t alloc_size = cap + 1;
                    const char* alloc_ptr = data;
                    if (alloc_size >= 0x1000) {
                        alloc_size += 39;
                        alloc_ptr = *reinterpret_cast<const char* const*>(data - 8);
                    }
                    vel::rbx::client::definitions::RbxDeallocate(
                        const_cast<void*>(reinterpret_cast<const void*>(alloc_ptr)));
                }

                lua_pushboolean(L, !is_scriptable);
                return 2;
            }
            case rt::ContentSecurityPolicy: {

                struct alignas(16) { unsigned char raw[128]; } buf{};
                auto fn = reinterpret_cast<void(__fastcall*)(std::uintptr_t, void*, std::uintptr_t)>(getter);
                fn(get_set_impl, &buf, InstancePtr);

                std::uint32_t tag = *reinterpret_cast<std::uint32_t*>(buf.raw + 0x00);
                std::string url;

                if (tag == 1) {
                    std::uint64_t sz  = *reinterpret_cast<std::uint64_t*>(buf.raw + 0x20);
                    std::uint64_t cap = *reinterpret_cast<std::uint64_t*>(buf.raw + 0x28);
                    if (cap <= 0x100000 && sz <= cap) {
                        const char* data = (cap >= 16)
                            ? *reinterpret_cast<const char* const*>(buf.raw + 0x10)
                            : reinterpret_cast<const char*>(buf.raw + 0x10);
                        if (sz > 0 && data) url.assign(data, sz);

                        if (cap >= 16 && data) {
                            std::uint64_t alloc_size = cap + 1;
                            const char* alloc_ptr = data;
                            if (alloc_size >= 0x1000) {
                                alloc_size += 39;
                                alloc_ptr = *reinterpret_cast<const char* const*>(data - 8);
                            }
                            vel::rbx::client::definitions::RbxDeallocate(
                                const_cast<void*>(reinterpret_cast<const void*>(alloc_ptr)));
                        }
                    }
                    *reinterpret_cast<std::uint32_t*>(buf.raw + 0x00) = 0;
                }

                if (!url.empty()) lua_pushlstring(L, url.c_str(), url.size());
                else              lua_pushnil(L);
                lua_pushboolean(L, !is_scriptable);
                return 2;
            }
            default: {
                lua_pushnil(L);
                lua_pushboolean(L, !is_scriptable);
                return 2;
            }
        }
        } catch (...) {
            lua_pushnil(L);
            lua_pushboolean(L, !is_scriptable);
            return 2;
        }
        return 1;
    }

    int rbx_sethiddenproperty(lua_State* L) {
        lua_rawcheckstack(L, 13);
        luaL_checktype(L, 1, LUA_TUSERDATA);
        luaL_checktype(L, 2, LUA_TSTRING);
        luaL_checkany(L, 3);

        vel::utils::checkInstance(L, 1);

        const auto InstancePtr = *reinterpret_cast<std::uintptr_t*>(lua_touserdata(L, 1));
        const auto Property = lua_tostring(L, 2);

        const auto entry = vel::rbx::findDescriptorEntry(L, 2,
            *reinterpret_cast<std::uintptr_t*>(InstancePtr + off::Instance::ClassDescriptor));
        if (!entry) { lua_pushnil(L); return 1; }

        const auto derefEntry      = *reinterpret_cast<std::uintptr_t*>(entry);
        const auto ClassDescriptor = *reinterpret_cast<std::uintptr_t*>(InstancePtr + off::Instance::ClassDescriptor);

        int descriptor_type = *reinterpret_cast<int*>(entry + off::DescriptorEntry::Kind);
        if (descriptor_type != 0x0) {
            const auto cls = vel::rbx::Instance(InstancePtr).className();
            char msg[256];
            std::snprintf(msg, sizeof(msg), "%.*s.%s is not a property",
                static_cast<int>(cls.size()), cls.data(), Property);
            luaL_argerrorL(L, 2, msg);
        }

        const std::uintptr_t get_set_impl = *reinterpret_cast<std::uintptr_t*>(derefEntry + off::PropertyDescriptor::GetSetImpl);
        const std::uintptr_t get_set_vft = *reinterpret_cast<std::uintptr_t*>(get_set_impl);
        const std::uintptr_t setter       = *reinterpret_cast<std::uintptr_t*>(get_set_vft + off::GetSetVft::Setter);

        const std::uintptr_t ttype   = *reinterpret_cast<std::uintptr_t*>(derefEntry + off::PropertyDescriptor::Type);
        const int typeNum            = *reinterpret_cast<int*>(ttype + off::ReflectionType::Tag);
        const bool is_scriptable     = originalScriptable(derefEntry, *reinterpret_cast<DWORD*>(derefEntry + off::PropertyDescriptor::ScriptableFlags));

        try {
        switch (typeNum) {
            case rt::Bool: {
                bool v = luaL_checkboolean(L, 3);
                auto fn = reinterpret_cast<bool(__fastcall*)(std::uintptr_t, std::uintptr_t, bool*)>(setter);
                fn(get_set_impl, InstancePtr, &v);
                lua_pushboolean(L, !is_scriptable);
                return 1;
            }
            case rt::Int: {
                int v = luaL_checkinteger(L, 3);
                auto fn = reinterpret_cast<bool(__fastcall*)(std::uintptr_t, std::uintptr_t, int*)>(setter);
                fn(get_set_impl, InstancePtr, &v);
                lua_pushboolean(L, !is_scriptable);
                return 1;
            }
            case rt::Float: {
                float v = static_cast<float>(luaL_checknumber(L, 3));
                auto fn = reinterpret_cast<bool(__fastcall*)(std::uintptr_t, std::uintptr_t, float*)>(setter);
                fn(get_set_impl, InstancePtr, &v);
                lua_pushboolean(L, !is_scriptable);
                return 1;
            }
            case rt::Double: {
                double v = luaL_checknumber(L, 3);
                auto fn = reinterpret_cast<bool(__fastcall*)(std::uintptr_t, std::uintptr_t, double*)>(setter);
                fn(get_set_impl, InstancePtr, &v);
                lua_pushboolean(L, !is_scriptable);
                return 1;
            }
            case rt::String: {

                std::size_t len = 0;
                const char* s = luaL_checklstring(L, 3, &len);

                alignas(8) unsigned char rbxStr[32] = {};
                rbxStdStringInit(rbxStr, s, len);

                const auto desc_vft = *reinterpret_cast<std::uintptr_t*>(derefEntry);
                const auto setStr   = *reinterpret_cast<std::uintptr_t*>(desc_vft + off::DescriptorVft::SetString);
                auto fn = reinterpret_cast<void(__fastcall*)(std::uintptr_t, std::uintptr_t, void*)>(setStr);
                fn(derefEntry, InstancePtr, rbxStr);

                rbxStdStringFree(rbxStr);
                lua_pushboolean(L, !is_scriptable);
                return 1;
            }
            case rt::SystemAddress: {
                int v = luaL_checkinteger(L, 3);
                SystemAddress result{};
                result.remoteId.peerID = v;
                auto fn = reinterpret_cast<bool(__fastcall*)(std::uintptr_t, std::uintptr_t, SystemAddress*)>(setter);
                fn(get_set_impl, InstancePtr, &result);
                lua_pushboolean(L, !is_scriptable);
                return 1;
            }
            case rt::SharedString: {
                std::size_t len = 0;
                const char* v = luaL_checklstring(L, 3, &len);

                alignas(8) unsigned char rbxStr[32] = {};
                rbxStdStringInit(rbxStr, v, len);

                void* handle = nullptr;
                vel::rbx::client::definitions::RbxSharedStringCreate(&handle, rbxStr);

                if (!handle) {
                    rbxStdStringFree(rbxStr);
                    lua_pushnil(L);
                    return 1;
                }

                auto fn = reinterpret_cast<bool(__fastcall*)(std::uintptr_t, std::uintptr_t, void**)>(setter);
                fn(get_set_impl, InstancePtr, &handle);

                vel::rbx::client::definitions::RbxSharedStringRelease(&handle);

                lua_pushboolean(L, !is_scriptable);
                return 1;
            }
            case rt::Int64: {
                long long v = (long long)luaL_checkinteger(L, 3);
                auto fn = reinterpret_cast<bool(__fastcall*)(std::uintptr_t, std::uintptr_t, long long*)>(setter);
                fn(get_set_impl, InstancePtr, &v);
                lua_pushboolean(L, !is_scriptable);
                return 1;
            }
            case rt::Vector3: {
                auto v = lua_tovector3(L, 3);
                struct alignas(16) { float x, y, z, _pad; } buf{ v.x, v.y, v.z, 0.f };
                auto fn = reinterpret_cast<bool(__fastcall*)(std::uintptr_t, std::uintptr_t, void*)>(setter);
                fn(get_set_impl, InstancePtr, &buf);
                lua_pushboolean(L, !is_scriptable);
                return 1;
            }
            case rt::Vector2: {
                auto v = lua_tovector2(L, 3);
                struct alignas(8) { float x, y; } buf{ v.x, v.y };
                auto fn = reinterpret_cast<bool(__fastcall*)(std::uintptr_t, std::uintptr_t, void*)>(setter);
                fn(get_set_impl, InstancePtr, &buf);
                lua_pushboolean(L, !is_scriptable);
                return 1;
            }
            case rt::Vector3Int16: {
                auto v = lua_tovector3(L, 3);
                struct alignas(8) { std::int16_t x, y, z, _pad; } buf{
                    (std::int16_t)v.x, (std::int16_t)v.y, (std::int16_t)v.z, 0
                };
                auto fn = reinterpret_cast<bool(__fastcall*)(std::uintptr_t, std::uintptr_t, void*)>(setter);
                fn(get_set_impl, InstancePtr, &buf);
                lua_pushboolean(L, !is_scriptable);
                return 1;
            }
            case rt::Vector2Int16: {
                auto v = lua_tovector2(L, 3);
                struct alignas(4) { std::int16_t x, y; } buf{ (std::int16_t)v.x, (std::int16_t)v.y };
                auto fn = reinterpret_cast<bool(__fastcall*)(std::uintptr_t, std::uintptr_t, void*)>(setter);
                fn(get_set_impl, InstancePtr, &buf);
                lua_pushboolean(L, !is_scriptable);
                return 1;
            }
            case rt::Color3: {
                auto c = lua_tocolor3(L, 3);
                struct alignas(16) { float r, g, b, _pad; } buf{ c.r, c.g, c.b, 0.f };
                auto fn = reinterpret_cast<bool(__fastcall*)(std::uintptr_t, std::uintptr_t, void*)>(setter);
                fn(get_set_impl, InstancePtr, &buf);
                lua_pushboolean(L, !is_scriptable);
                return 1;
            }
            case rt::Color3uint8: {
                auto c = lua_tocolor3(L, 3);
                struct alignas(16) { std::uint8_t r, g, b, _pad; std::uint32_t _pad2[3]; } buf{
                    (std::uint8_t)std::lround(c.r * 255.0f),
                    (std::uint8_t)std::lround(c.g * 255.0f),
                    (std::uint8_t)std::lround(c.b * 255.0f), 0
                };
                auto fn = reinterpret_cast<bool(__fastcall*)(std::uintptr_t, std::uintptr_t, void*)>(setter);
                fn(get_set_impl, InstancePtr, &buf);
                lua_pushboolean(L, !is_scriptable);
                return 1;
            }
            case rt::UDim: {
                lua_getfield(L, 3, "Scale");  float sc = (float)luaL_checknumber(L, -1); lua_pop(L, 1);
                lua_getfield(L, 3, "Offset"); std::int32_t of = luaL_checkinteger(L, -1); lua_pop(L, 1);
                struct alignas(8) { float scale; std::int32_t offset; } buf{ sc, of };
                auto fn = reinterpret_cast<bool(__fastcall*)(std::uintptr_t, std::uintptr_t, void*)>(setter);
                fn(get_set_impl, InstancePtr, &buf);
                lua_pushboolean(L, !is_scriptable);
                return 1;
            }
            case rt::UDim2: {
                lua_getfield(L, 3, "X");
                lua_getfield(L, -1, "Scale");  float sx = (float)luaL_checknumber(L, -1); lua_pop(L, 1);
                lua_getfield(L, -1, "Offset"); std::int32_t ox = luaL_checkinteger(L, -1); lua_pop(L, 1);
                lua_pop(L, 1);
                lua_getfield(L, 3, "Y");
                lua_getfield(L, -1, "Scale");  float sy = (float)luaL_checknumber(L, -1); lua_pop(L, 1);
                lua_getfield(L, -1, "Offset"); std::int32_t oy = luaL_checkinteger(L, -1); lua_pop(L, 1);
                lua_pop(L, 1);
                struct alignas(8) { float sx; std::int32_t ox; float sy; std::int32_t oy; } buf{ sx, ox, sy, oy };
                auto fn = reinterpret_cast<bool(__fastcall*)(std::uintptr_t, std::uintptr_t, void*)>(setter);
                fn(get_set_impl, InstancePtr, &buf);
                lua_pushboolean(L, !is_scriptable);
                return 1;
            }
            case rt::CoordinateFrame: {
                lua_getfield(L, 3, "GetComponents");
                lua_pushvalue(L, 3);
                if (lua_pcall(L, 1, 12, 0) != LUA_OK) {
                    lua_pop(L, 1); lua_pushnil(L); return 1;
                }
                struct alignas(16) {
                    float r00, r01, r02;
                    float r10, r11, r12;
                    float r20, r21, r22;
                    float x, y, z;
                } buf{
                    (float)luaL_checknumber(L, -9),  (float)luaL_checknumber(L, -8), (float)luaL_checknumber(L, -7),
                    (float)luaL_checknumber(L, -6),  (float)luaL_checknumber(L, -5), (float)luaL_checknumber(L, -4),
                    (float)luaL_checknumber(L, -3),  (float)luaL_checknumber(L, -2), (float)luaL_checknumber(L, -1),
                    (float)luaL_checknumber(L, -12), (float)luaL_checknumber(L, -11), (float)luaL_checknumber(L, -10)
                };
                lua_pop(L, 12);
                auto fn = reinterpret_cast<bool(__fastcall*)(std::uintptr_t, std::uintptr_t, void*)>(setter);
                fn(get_set_impl, InstancePtr, &buf);
                lua_pushboolean(L, !is_scriptable);
                return 1;
            }
            case rt::Rect2d: {
                lua_getfield(L, 3, "Min");
                lua_getfield(L, -1, "X"); float minX = (float)luaL_checknumber(L, -1); lua_pop(L, 1);
                lua_getfield(L, -1, "Y"); float minY = (float)luaL_checknumber(L, -1); lua_pop(L, 1);
                lua_pop(L, 1);
                lua_getfield(L, 3, "Max");
                lua_getfield(L, -1, "X"); float maxX = (float)luaL_checknumber(L, -1); lua_pop(L, 1);
                lua_getfield(L, -1, "Y"); float maxY = (float)luaL_checknumber(L, -1); lua_pop(L, 1);
                lua_pop(L, 1);
                struct alignas(16) { float minX, minY, maxX, maxY; } buf{ minX, minY, maxX, maxY };
                auto fn = reinterpret_cast<bool(__fastcall*)(std::uintptr_t, std::uintptr_t, void*)>(setter);
                fn(get_set_impl, InstancePtr, &buf);
                lua_pushboolean(L, !is_scriptable);
                return 1;
            }
            case rt::BrickColor: {
                lua_getfield(L, 3, "Number"); std::int32_t num = luaL_checkinteger(L, -1); lua_pop(L, 1);
                struct alignas(4) { std::int32_t number; } buf{ num };
                auto fn = reinterpret_cast<bool(__fastcall*)(std::uintptr_t, std::uintptr_t, void*)>(setter);
                fn(get_set_impl, InstancePtr, &buf);
                lua_pushboolean(L, !is_scriptable);
                return 1;
            }
            case rt::NumberRange: {
                lua_getfield(L, 3, "Min"); float mn = (float)luaL_checknumber(L, -1); lua_pop(L, 1);
                lua_getfield(L, 3, "Max"); float mx = (float)luaL_checknumber(L, -1); lua_pop(L, 1);
                struct alignas(8) { float min, max; } buf{ mn, mx };
                auto fn = reinterpret_cast<bool(__fastcall*)(std::uintptr_t, std::uintptr_t, void*)>(setter);
                fn(get_set_impl, InstancePtr, &buf);
                lua_pushboolean(L, !is_scriptable);
                return 1;
            }
            case rt::Enum: {

                std::int32_t enumValue = 0;
                int argType = lua_type(L, 3);

                if (argType == LUA_TNUMBER) {
                    enumValue = (std::int32_t)luaL_checkinteger(L, 3);
                } else if (argType == LUA_TUSERDATA) {
                    lua_getfield(L, 3, "Value");
                    enumValue = (std::int32_t)luaL_checkinteger(L, -1);
                    lua_pop(L, 1);
                } else if (argType == LUA_TSTRING) {

                    std::size_t len = 0;
                    const char* s = luaL_checklstring(L, 3, &len);

                    alignas(8) unsigned char rbxStr[32] = {};
                    rbxStdStringInit(rbxStr, s, len);

                    const auto desc_vft = *reinterpret_cast<std::uintptr_t*>(derefEntry);
                    const auto setStr   = *reinterpret_cast<std::uintptr_t*>(desc_vft + off::DescriptorVft::SetString);
                    auto fn = reinterpret_cast<void(__fastcall*)(std::uintptr_t, std::uintptr_t, void*)>(setStr);
                    fn(derefEntry, InstancePtr, rbxStr);

                    rbxStdStringFree(rbxStr);
                    lua_pushboolean(L, !is_scriptable);
                    return 1;
                } else {
                    luaL_argerrorL(L, 3, "expected EnumItem, number, or string");
                }

                const auto desc_vft = *reinterpret_cast<std::uintptr_t*>(derefEntry);
                const auto setInt   = *reinterpret_cast<std::uintptr_t*>(desc_vft + off::DescriptorVft::SetInt);
                auto fn = reinterpret_cast<bool(__fastcall*)(std::uintptr_t, std::uintptr_t, std::int32_t)>(setInt);
                fn(derefEntry, InstancePtr, enumValue);
                lua_pushboolean(L, !is_scriptable);
                return 1;
            }
            case rt::Faces: {
                luaL_checktype(L, 3, LUA_TTABLE);
                std::uint32_t mask = 0;
                const char* names[6] = { "Right", "Top", "Back", "Left", "Bottom", "Front" };
                for (int i = 0; i < 6; ++i) {
                    lua_getfield(L, 3, names[i]);
                    if (lua_toboolean(L, -1)) mask |= (1u << i);
                    lua_pop(L, 1);
                }
                struct alignas(4) { std::uint32_t mask; } buf{ mask };
                auto fn = reinterpret_cast<bool(__fastcall*)(std::uintptr_t, std::uintptr_t, void*)>(setter);
                fn(get_set_impl, InstancePtr, &buf);
                lua_pushboolean(L, !is_scriptable);
                return 1;
            }
            case rt::Axes: {
                luaL_checktype(L, 3, LUA_TTABLE);
                std::uint32_t mask = 0;
                const char* names[3] = { "X", "Y", "Z" };
                for (int i = 0; i < 3; ++i) {
                    lua_getfield(L, 3, names[i]);
                    if (lua_toboolean(L, -1)) mask |= (1u << i);
                    lua_pop(L, 1);
                }
                struct alignas(4) { std::uint32_t mask; } buf{ mask };
                auto fn = reinterpret_cast<bool(__fastcall*)(std::uintptr_t, std::uintptr_t, void*)>(setter);
                fn(get_set_impl, InstancePtr, &buf);
                lua_pushboolean(L, !is_scriptable);
                return 1;
            }
            case rt::SecurityCapabilities: {
                std::uint64_t v = (std::uint64_t)luaL_checknumber(L, 3);
                auto fn = reinterpret_cast<bool(__fastcall*)(std::uintptr_t, std::uintptr_t, std::uint64_t*)>(setter);
                fn(get_set_impl, InstancePtr, &v);
                lua_pushboolean(L, !is_scriptable);
                return 1;
            }
            case rt::ContentId: {

                std::size_t len = 0;
                const char* s = luaL_checklstring(L, 3, &len);

                alignas(8) unsigned char rbxStr[32] = {};
                rbxStdStringInit(rbxStr, s, len);

                const auto desc_vft = *reinterpret_cast<std::uintptr_t*>(derefEntry);
                const auto setStr   = *reinterpret_cast<std::uintptr_t*>(desc_vft + off::DescriptorVft::SetString);
                auto fn = reinterpret_cast<void(__fastcall*)(std::uintptr_t, std::uintptr_t, void*)>(setStr);
                fn(derefEntry, InstancePtr, rbxStr);

                rbxStdStringFree(rbxStr);
                lua_pushboolean(L, !is_scriptable);
                return 1;
            }
            case rt::ContentSecurityPolicy: {

                std::size_t len = 0;
                const char* s = luaL_checklstring(L, 3, &len);

                alignas(16) unsigned char content[48] = {};
                *reinterpret_cast<std::uint32_t*>(content + 0x00) = 1;
                *reinterpret_cast<std::uint16_t*>(content + 0x08) = 0;
                rbxStdStringInit(content + 0x10, s, len);

                auto fn = reinterpret_cast<bool(__fastcall*)(std::uintptr_t, std::uintptr_t, void*)>(setter);
                fn(get_set_impl, InstancePtr, content);

                rbxStdStringFree(content + 0x10);
                lua_pushboolean(L, !is_scriptable);
                return 1;
            }
            default: {
                lua_pushnil(L);
                return 1;
            }
        }
        } catch (...) {
            lua_pushnil(L);
            return 1;
        }
        return 0;
    }

    int rbx_getpropertytypeid(lua_State* L) {
        vel::utils::checkInstance(L, 1);
        luaL_checktype(L, 2, LUA_TSTRING);

        const auto instancePtr = *reinterpret_cast<std::uintptr_t*>(lua_touserdata(L, 1));
        if (!instancePtr) { lua_pushnil(L); return 1; }

        std::uintptr_t classDesc = 0;
        if (!vel::utils::readPtr(instancePtr + off::Instance::ClassDescriptor, classDesc)
            || !classDesc) {
            lua_pushnil(L);
            return 1;
        }

        const auto desc = vel::rbx::findPropertyDescriptor(L, 2, classDesc);
        if (!desc) { lua_pushnil(L); return 1; }

        std::uintptr_t type = 0;
        if (!vel::utils::readPtr(desc + off::PropertyDescriptor::Type, type) || !type) {
            lua_pushnil(L);
            return 1;
        }

        std::uintptr_t raw = 0;
        if (!vel::utils::readPtr(type + off::ReflectionType::Tag, raw)) {
            lua_pushnil(L);
            return 1;
        }

        lua_pushinteger(L, static_cast<int>(raw & 0xFFFFFFFFu));

        std::uintptr_t nameObj = 0;
        if (vel::utils::readPtr(type + off::ReflectionType::Name, nameObj) && nameObj) {
            const auto sv = vel::rbx::readStdString(nameObj);
            if (!sv.empty()) {
                lua_pushlstring(L, sv.data(), sv.size());
                return 2;
            }
        }

        lua_pushnil(L);
        return 2;
    }

    int rbx_isscriptable(lua_State* L) {
        std::uintptr_t inst = 0, desc = 0;
        std::uint32_t* flags = nullptr;
        if (!resolveScriptable(L, 1, 2, inst, desc, flags)) {
            lua_pushnil(L);
            return 1;
        }

        const std::uint32_t mask = off::PropertyDescriptor::ScriptableMask;

        std::lock_guard<std::mutex> lk(g_scriptableMu);

        auto instIt = g_scriptableOverride.find(inst);
        if (instIt != g_scriptableOverride.end()) {
            auto pIt = instIt->second.find(desc);
            if (pIt != instIt->second.end()) {
                lua_pushboolean(L, pIt->second);
                return 1;
            }
        }

        auto oIt = g_scriptableOriginal.find(desc);
        lua_pushboolean(L, (oIt != g_scriptableOriginal.end())
            ? oIt->second
            : ((*flags & mask) != 0));
        return 1;
    }

    int rbx_setscriptable(lua_State* L) {
        luaL_checkany(L, 3);

        std::uintptr_t inst = 0, desc = 0;
        std::uint32_t* flags = nullptr;
        if (!resolveScriptable(L, 1, 2, inst, desc, flags)) {
            lua_pushnil(L);
            return 1;
        }

        const std::uint32_t mask   = off::PropertyDescriptor::ScriptableMask;
        const bool          newVal = lua_toboolean(L, 3) != 0;

        std::lock_guard<std::mutex> lk(g_scriptableMu);

        auto oIt = g_scriptableOriginal.find(desc);
        const bool original = (oIt != g_scriptableOriginal.end())
            ? oIt->second
            : ((*flags & mask) != 0);
        if (oIt == g_scriptableOriginal.end())
            g_scriptableOriginal.emplace(desc, original);

        bool wasScriptable = original;
        auto instIt = g_scriptableOverride.find(inst);
        if (instIt != g_scriptableOverride.end()) {
            auto pIt = instIt->second.find(desc);
            if (pIt != instIt->second.end()) wasScriptable = pIt->second;
        }

        g_scriptableOverride[inst][desc] = newVal;

        if (newVal) *flags |= mask;
        else        *flags &= ~mask;

        lua_pushboolean(L, wasScriptable);
        return 1;
    }

    namespace {

        __forceinline bool readI32(std::uintptr_t at, std::int32_t& out) noexcept {
            __try { out = *reinterpret_cast<const std::int32_t*>(at); return true; }
            __except (EXCEPTION_EXECUTE_HANDLER) { out = 0; return false; }
        }

        std::uintptr_t liveRefOf(
            const vel::rbx::client::structs::RbxRenderStepEntry& entry) noexcept {
            if (!entry.ref.ptr || !entry.ref.control) return 0;

            std::int32_t strong = 0;
            if (!readI32(entry.ref.control + off::RefCount::Strong, strong) || strong <= 0)
                return 0;

            std::uintptr_t owner = 0;
            if (!vel::utils::readPtr(entry.ref.ptr + off::LiveLuaRef::Owner, owner) || !owner)
                return 0;

            return entry.ref.ptr;
        }

        std::uintptr_t vmMainThread(lua_State* S) noexcept {
            if (!S) return 0;
            __try { return reinterpret_cast<std::uintptr_t>(lua_mainthread(S)); }
            __except (EXCEPTION_EXECUTE_HANDLER) { return 0; }
        }

        bool refSameVm(lua_State* L, std::uintptr_t ref) noexcept {
            std::uintptr_t thread = 0;
            if (!vel::utils::readPtr(ref + off::LiveLuaRef::Thread, thread) || !thread)
                return false;

            const auto theirs = vmMainThread(reinterpret_cast<lua_State*>(thread));
            const auto ours   = vmMainThread(L);
            return theirs != 0 && ours != 0 && theirs == ours;
        }

        bool pushRefField(lua_State* L, std::uintptr_t ref,
                          std::uintptr_t field, bool wantFunction) {
            std::int32_t id = 0;
            if (!readI32(ref + field, id) || id <= 0) return false;

            lua_getref(L, id);

            const int want = wantFunction ? LUA_TFUNCTION : LUA_TTHREAD;
            if (lua_type(L, -1) == want) return true;

            lua_pop(L, 1);
            return false;
        }

    }

    int rbx_getrendersteppedlist(lua_State* L) {
        lua_rawcheckstack(L, 6);
        lua_newtable(L);

        const auto dm = vel::rbx::DataModelResolver::instance().current();
        if (!dm) return 1;

        const auto runService = dm.findFirstChildOfClass("RunService");
        if (!runService) return 1;

        const auto& list = *reinterpret_cast<const vel::rbx::typedefs::RenderSteppedList_t*>(
            runService.raw() + off::RunService::renderSteppedList);

        int idx = 1;
        for (const auto& [priority, entries] : list) {
            for (const auto& entry : entries) {
                const auto ref = liveRefOf(entry);
                if (!ref) continue;

                lua_createtable(L, 0, 4);

                lua_pushlstring(L, entry.name.c_str(), entry.name.size());
                lua_setfield(L, -2, "Name");

                lua_pushinteger(L, priority);
                lua_setfield(L, -2, "Priority");

                if (refSameVm(L, ref)) {
                    if (pushRefField(L, ref, off::LiveLuaRef::ObjectRef, true))
                        lua_setfield(L, -2, "Function");
                    if (pushRefField(L, ref, off::LiveLuaRef::ThreadId, false))
                        lua_setfield(L, -2, "Thread");
                }

                lua_rawseti(L, -2, idx++);
            }
        }

        return 1;
    }

    void resetScriptable() noexcept {
        std::lock_guard<std::mutex> lk(g_scriptableMu);

        for (const auto& [desc, original] : g_scriptableOriginal) {
            if (desc) restoreScriptableBit(desc, original);
        }

        g_scriptableOriginal.clear();
        g_scriptableOverride.clear();
    }

    void registerReflection(lua_State* L) {
        RegisterFunction(L, rbx_gethiddenproperty, "gethiddenproperty");
        RegisterFunction(L, rbx_sethiddenproperty, "sethiddenproperty");

        RegisterFunction(L, rbx_getpropertytypeid, "getpropertytypeid");

        RegisterFunction(L, rbx_isscriptable,  "isscriptable");
        RegisterFunction(L, rbx_setscriptable, "setscriptable");

        RegisterFunction(L, rbx_getrendersteppedlist, "getrendersteppedlist");
    }

}
