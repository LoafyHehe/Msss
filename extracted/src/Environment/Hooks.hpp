#pragma once

#include <atomic>
#include <cstdint>
#include <mutex>
#include <unordered_map>
#include <unordered_set>

struct lua_State;
struct global_State;

using lua_CFunction = int (*)(lua_State*);

namespace vel::hooks {

    struct OriginalTable {
        lua_CFunction Index          = nullptr;
        lua_CFunction Namecall       = nullptr;
        lua_CFunction DebugInfo      = nullptr;
        lua_CFunction DebugTraceback = nullptr;
        lua_CFunction Getfenv        = nullptr;
        lua_CFunction Setfenv        = nullptr;
        lua_CFunction Error          = nullptr;
        lua_CFunction Pcall          = nullptr;
        lua_CFunction Xpcall         = nullptr;
    };

    inline std::mutex                                     g_mu;
    inline std::unordered_map<global_State*, OriginalTable> g_perVM;
    inline OriginalTable                                  g_fallback;

    inline std::atomic<global_State*> g_hotGlobal{ nullptr };
    inline std::atomic<OriginalTable*> g_hotTable{ nullptr };

    OriginalTable* originalsForVM(lua_State* L);
    lua_CFunction  resolveOriginal(lua_State* L, lua_CFunction OriginalTable::* field);

    void resetForTeleport();

    struct CapabilityRejection {
        const char* displayName;
        const char* capability;
    };

    const std::unordered_map<std::uint32_t, CapabilityRejection>& capabilityRejections();
    bool rejectIfBlocked(lua_State* L, std::uint32_t keyHash);

    const std::unordered_set<std::uint32_t>& blockedFunctions();
    bool rejectIfDangerous(lua_State* L, std::uint32_t keyHash);

    int gameIndexHook(lua_State* L);
    int gameNamecallHook(lua_State* L);
    int debugInfoHook(lua_State* L);
    int debugTracebackHook(lua_State* L);
    int getfenvHook(lua_State* L);
    int setfenvHook(lua_State* L);
    int errorHook(lua_State* L);
    int pcallHook(lua_State* L);
    int xpcallHook(lua_State* L);

    void install(lua_State* L, lua_State* R);

}
