#include "Comm.hpp"
#include "Register.hpp"

#include "../../core/Log.hpp"
#include "../../core/Utils.hpp"

#include "../../Roblox/Luau/VM/include/lua.h"
#include "../../Roblox/Luau/VM/include/lualib.h"

#include <Roblox/Update/Client/Definitions.h>

#include <cstdint>
#include <memory>
#include <mutex>
#include <unordered_map>
#include <utility>

namespace vel::modules::comm {

    namespace {

        using InstanceRef  = std::shared_ptr<std::uintptr_t>;
        using InstanceWeak = std::weak_ptr<std::uintptr_t>;

        std::mutex                                      g_mu;
        std::unordered_map<std::uint32_t, InstanceWeak> g_channels;
        std::uint32_t                                   g_nextId = 1;

        int markSandboxed(lua_State* L) {
            lua_pushboolean(L, 1);
            lua_setfield(L, 1, "Sandboxed");
            return 0;
        }

        bool makeBindable(lua_State* L) {
            lua_getglobal(L, "Instance");
            if (!lua_istable(L, -1)) { lua_pop(L, 1); return false; }

            lua_getfield(L, -1, "new");
            lua_remove(L, -2);
            lua_pushstring(L, "BindableEvent");

            if (lua_pcall(L, 1, 1, 0) != LUA_OK) { lua_pop(L, 1); return false; }
            if (!vel::utils::isInstance(L, -1)) { lua_pop(L, 1); return false; }

            lua_pushcclosure(L, markSandboxed, nullptr, 0);
            lua_pushvalue(L, -2);
            if (lua_pcall(L, 1, 0, 0) != LUA_OK) {
                VEL_LOG("[comm] Sandboxed not settable: %s", lua_tostring(L, -1));
                lua_pop(L, 1);
            }

            return true;
        }

        InstanceRef retainTop(lua_State* L) {
            if (!vel::utils::isInstance(L, -1)) return {};

            const void* ud = lua_touserdata(L, -1);
            if (!ud) return {};

            return *static_cast<const InstanceRef*>(ud);
        }

    }

    int rbx_create_comm_channel(lua_State* L) {
        if (!makeBindable(L))
            luaL_error(L, "create_comm_channel: BindableEvent unavailable");

        const InstanceRef ev = retainTop(L);
        if (!ev)
            luaL_error(L, "create_comm_channel: could not resolve the BindableEvent");

        lua_ref(L, -1);

        std::uint32_t id = 0;
        {
            std::lock_guard<std::mutex> lock(g_mu);
            id = g_nextId++;
            g_channels.emplace(id, InstanceWeak(ev));
        }

        lua_pushinteger(L, static_cast<int>(id));
        lua_pushvalue(L, -2);
        return 2;
    }

    int rbx_get_comm_channel(lua_State* L) {
        if (lua_type(L, 1) != LUA_TNUMBER) { lua_pushnil(L); return 1; }

        const double raw = lua_tonumber(L, 1);
        if (raw < 0 || raw != static_cast<double>(static_cast<std::uint32_t>(raw))) {
            lua_pushnil(L);
            return 1;
        }

        const auto id = static_cast<std::uint32_t>(raw);

        InstanceWeak weak;
        {
            std::lock_guard<std::mutex> lock(g_mu);
            const auto it = g_channels.find(id);
            if (it == g_channels.end()) { lua_pushnil(L); return 1; }
            weak = it->second;
        }

        const InstanceRef ev = weak.lock();
        if (!ev) { lua_pushnil(L); return 1; }

        vel::rbx::client::definitions::InstanceBridgePush(L, &ev);
        return 1;
    }

    void resetComm() noexcept {
        std::lock_guard<std::mutex> lock(g_mu);
        g_channels.clear();
    }

    void registerComm(lua_State* L) {
        RegisterFunction(L, rbx_create_comm_channel, "create_comm_channel");
        RegisterFunction(L, rbx_get_comm_channel, "get_comm_channel");
    }

}
