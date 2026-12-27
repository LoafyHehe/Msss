#include "Misc.hpp"
#include "Register.hpp"

#include "../../Roblox/Luau/VM/src/lstate.h"
#include "../../Execution/Execution.hpp"

#include "../../Roblox/Engine/TaskScheduler.hpp"
#include "../../core/Utils.hpp"

#include "../../core/Fingerprint.hpp"

#include <Roblox/Update/Client/Definitions.h>
#include <Roblox/Update/Client/Offsets.h>

#include <cmath>
#include <cstdint>
#include <mutex>
#include <string>
#include <vector>

namespace vel::modules::misc {

    namespace off = vel::rbx::offsets;

    namespace {
        std::mutex               g_queueMu;
        std::vector<std::string> g_teleportQueue;
    }

    int rbx_getthreadcontext(lua_State* L) {
        lua_pushnumber(L, L->userdata->identity);
        return 1;
    };

    int rbx_setthreadidentity(lua_State* L) {
        luaL_checktype(L, 1, LUA_TNUMBER);

        int level = lua_tonumber(L, 1);

        vel::execution::SetThreadIdentity(L, level);
        return 0;
    };

    int rbx_setfflag(lua_State* L) {
        luaL_checktype(L, 1, LUA_TSTRING);
        luaL_checkany(L, 2);

        std::string key = luaL_checklstring(L, 1, nullptr);
        std::string val;
        std::uintptr_t DataBank = *reinterpret_cast<std::uintptr_t*>(vel::rbx::client::addresses::FLog_gFlagBank);

        if (!vel::rbx::client::definitions::FlogGetValue(DataBank, &key, &val, 1))
            luaL_error(L, "FFlag %s does not exist", key.c_str());

        val.clear();

        if (lua_isboolean(L, 2))
            val = lua_toboolean(L, 2) ? "true" : "false";
        else if (lua_isstring(L, 2))
            val = luaL_checklstring(L, 2, nullptr);
        else if (lua_isnumber(L, 2))
            val = std::to_string(lua_tonumber(L, 2));
        else {
            lua_pushboolean(L, false);
            return 1;
        }

        auto ok = vel::rbx::client::definitions::FlogSetValue(DataBank, &key, &val, 127, 0, 0);
        lua_pushboolean(L, ok);
        return 1;
    }

    int rbx_getfflag(lua_State* L) {
        luaL_checktype(L, 1, LUA_TSTRING);

        std::string key = luaL_checklstring(L, 1, nullptr);
        std::string val;
        std::uintptr_t DataBank = *reinterpret_cast<std::uintptr_t*>(vel::rbx::client::addresses::FLog_gFlagBank);

        if (!vel::rbx::client::definitions::FlogGetValue(DataBank, &key, &val, 127))
            luaL_error(L, "FFlag %s does not exist", key.c_str());

        lua_pushlstring(L, val.c_str(), val.size());
        return 1;
    }

    int rbx_identifyexecutor(lua_State* L) {
        lua_pushlstring(L, vel::utils::kExploitName.data(), vel::utils::kExploitName.size());
        lua_pushlstring(L, vel::utils::kExploitVersion.data(), vel::utils::kExploitVersion.size());
        return 2;
    }


    int rbx_getfpscap(lua_State* L) {
        void* sched = vel::rbx::TaskScheduler::instance().singleton();
        if (!sched) { lua_pushinteger(L, 0); return 1; }

        const double delay = *reinterpret_cast<double*>(
            reinterpret_cast<std::uintptr_t>(sched) + off::TaskScheduler::FpsCap);

        if (!std::isfinite(delay) || delay <= 0.0) { lua_pushinteger(L, 0); return 1; }

        double fps = 1.0 / delay;
        if (fps > 10000.0) fps = 10000.0;

        lua_pushinteger(L, static_cast<int>(fps));
        return 1;
    }

    int rbx_setfpscap(lua_State* L) {
        const double fps = luaL_checknumber(L, 1);

        void* sched = vel::rbx::TaskScheduler::instance().singleton();
        if (!sched) return 0;

        constexpr double kMinDelay = 1.0 / 10000.0;
        const double delay = fps <= 0.0 ? kMinDelay : 1.0 / fps;

        *reinterpret_cast<double*>(
            reinterpret_cast<std::uintptr_t>(sched) + off::TaskScheduler::FpsCap) = delay;
        return 0;
    }

    int rbx_queueonteleport(lua_State* L) {
        std::size_t n = 0;
        const char* src = luaL_checklstring(L, 1, &n);

        std::lock_guard<std::mutex> lk(g_queueMu);
        g_teleportQueue.emplace_back(src, n);
        return 0;
    }

    int rbx_clearqueueonteleport(lua_State*) {
        std::lock_guard<std::mutex> lk(g_queueMu);
        g_teleportQueue.clear();
        return 0;
    }

    int rbx_gethwid(lua_State* L) {
        const std::string& guid = vel::utils::hwid();
        lua_pushlstring(L, guid.c_str(), guid.size());
        return 1;
    }

    void drainTeleportQueue() {
        std::vector<std::string> queued;
        {
            std::lock_guard<std::mutex> lk(g_queueMu);
            queued.swap(g_teleportQueue);
        }

        for (auto& src : queued)
            vel::execution::execute(std::move(src));
    }

    void registerMisc(lua_State* L) {
        RegisterFunction(L, rbx_getthreadcontext, "getidentity");
        RegisterFunction(L, rbx_getthreadcontext, "getthreadcontext");
        RegisterFunction(L, rbx_getthreadcontext, "getthreadidentity");

        RegisterFunction(L, rbx_setthreadidentity, "setidentity");
        RegisterFunction(L, rbx_setthreadidentity, "setthreadcontext");
        RegisterFunction(L, rbx_setthreadidentity, "setthreadidentity");

        RegisterFunction(L, rbx_getfflag, "getfflag");
        RegisterFunction(L, rbx_setfflag, "setfflag");

        RegisterFunction(L, rbx_identifyexecutor, "identifyexecutor");
        RegisterFunction(L, rbx_identifyexecutor, "getexecutorname");

        RegisterFunction(L, rbx_getfpscap, "getfpscap");
        RegisterFunction(L, rbx_setfpscap, "setfpscap");

        RegisterFunction(L, rbx_queueonteleport, "queue_on_teleport");
        RegisterFunction(L, rbx_queueonteleport, "queueonteleport");
        RegisterFunction(L, rbx_clearqueueonteleport, "clearqueueonteleport");
        RegisterFunction(L, rbx_clearqueueonteleport, "clear_teleport_queue");
        RegisterFunction(L, rbx_clearqueueonteleport, "clearteleportqueue");

        RegisterFunction(L, rbx_gethwid, "gethwid");
        RegisterFunction(L, rbx_gethwid, "get_hwid");

    }
}