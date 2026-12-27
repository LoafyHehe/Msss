#pragma once

#include <cstddef>
#include <cstdint>
#include <random>
#include <string>

struct lua_State;
struct lua_TValue;
struct Proto;
struct Closure;
struct CallInfo;
struct TString;

namespace vel::utils {

    inline const std::string kExploitName = "Velocity";
    inline const std::string kExploitVersion = "1.5.0";

    std::string jobId(lua_State* L);

    inline std::string randomString(std::size_t length) {
        static constexpr char kAlphabet[] =
            "abcdefghijklmnopqrstuvwxyz"
            "ABCDEFGHIJKLMNOPQRSTUVWXYZ"
            "0123456789";

        static thread_local std::mt19937_64 rng{ std::random_device{}() };
        std::uniform_int_distribution<int> dist(0, sizeof(kAlphabet) - 2);

        std::string out(length, '\0');
        for (auto& c : out) c = kAlphabet[dist(rng)];
        return out;
    }

    bool readPtr(std::uintptr_t at, std::uintptr_t& out) noexcept;

    bool isInstance(lua_State* L, int idx);
    void checkInstance(lua_State* L, int idx);
    bool readLuaString(TString* ts, const char*& data, std::size_t& len) noexcept;

    constexpr std::uint32_t hashLower(const char* s) noexcept {
        std::uint32_t h = 2166136261u;
        for (; s && *s; ++s) {
            char c = *s;
            if (c >= 'A' && c <= 'Z') c = static_cast<char>(c - 'A' + 'a');
            h = (h ^ static_cast<std::uint8_t>(c)) * 16777619u;
        }
        return h;
    }

    std::string sha384Hex(const void* data, std::size_t size);

    std::uint8_t internalOp(int stockOp);

    void pushRaw(lua_State* L, const lua_TValue* v);

    Closure*  closureOrLevel(lua_State* L, int idx);
    CallInfo* frameAt(lua_State* L, int level, int argIdx);

    Proto* cloneProto(lua_State* L, Proto* src);
    void   pushProtoClosure(lua_State* L, Closure* owner, Proto* p);

    std::size_t calculateProtoBytesSize(const Proto* proto);

    std::vector<unsigned char> getProtoBytes(const Proto* proto);
}
