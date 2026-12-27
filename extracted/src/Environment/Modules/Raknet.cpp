#include "Raknet.hpp"
#include "Register.hpp"

#include "../../core/Log.hpp"
#include "../../Roblox/Engine/Raknet.hpp"
#include "../../Roblox/Teleport/TeleportHandler.hpp"

#include "../../Roblox/Luau/VM/include/lua.h"
#include "../../Roblox/Luau/VM/include/lualib.h"
#include "../../Roblox/Luau/VM/src/lstate.h"

#include <cmath>
#include <cstring>
#include <mutex>
#include <vector>

namespace vel::modules::raknet {

    namespace {

        namespace rk = vel::rbx::raknet;

        constexpr const char* kPacketMeta = "raknet_packet_mt";

        struct HookRef {
            lua_State*    main = nullptr;
            int           ref  = LUA_NOREF;
            std::uint64_t gen  = 0;
        };

        std::mutex           g_hookMu;
        std::vector<HookRef> g_sendHooks;
        HookRef              g_recvHook;

        struct PacketHandle {
            rk::LivePacket* packet;
        };

        lua_State* mainOf(lua_State* L) noexcept {
            if (!L) return nullptr;
            __try { return L->global ? L->global->mainthread : nullptr; }
            __except (EXCEPTION_EXECUTE_HANDLER) { return nullptr; }
        }

        int packet_index(lua_State* L);

        void registerPacketMeta(lua_State* L) {
            if (!luaL_newmetatable(L, kPacketMeta)) { lua_pop(L, 1); return; }

            lua_pushcfunction(L, packet_index, "__index");
            lua_setfield(L, -2, "__index");

            lua_pushstring(L, "RakNetPacket");
            lua_setfield(L, -2, "__metatable");
            lua_pop(L, 1);
        }

        rk::LivePacket* livePacket(lua_State* L, int idx) {
            if (lua_type(L, idx) != LUA_TUSERDATA) return nullptr;

            auto* h = static_cast<PacketHandle*>(lua_touserdata(L, idx));
            if (!h || !h->packet) return nullptr;
            if (h->packet->magic != rk::LivePacket::kMagic) return nullptr;

            return h->packet;
        }

        rk::LivePacket* checkPacket(lua_State* L, int idx) {
            auto* p = livePacket(L, idx);
            if (!p) luaL_error(L, "RakNetPacket used outside its hook callback");
            return p;
        }

        bool payloadFrom(lua_State* L, int idx, std::vector<std::uint8_t>& out) {
            const int t = lua_type(L, idx);

            if (t == LUA_TSTRING) {
                std::size_t len = 0;
                const char* s = lua_tolstring(L, idx, &len);
                if (!s) return false;
                out.assign(reinterpret_cast<const std::uint8_t*>(s),
                           reinterpret_cast<const std::uint8_t*>(s) + len);
                return true;
            }

            if (t == LUA_TTABLE) {
                const int n = lua_objlen(L, idx);
                out.clear();
                out.reserve(static_cast<std::size_t>(n));

                for (int i = 1; i <= n; ++i) {
                    lua_rawgeti(L, idx, i);
                    if (lua_type(L, -1) != LUA_TNUMBER) { lua_pop(L, 1); return false; }

                    const double v = lua_tonumber(L, -1);
                    lua_pop(L, 1);

                    if (!std::isfinite(v) || v < 0.0 || v > 255.0 || v != std::floor(v))
                        return false;

                    out.push_back(static_cast<std::uint8_t>(v));
                }
                return true;
            }

            if (t == LUA_TBUFFER) {
                lua_getglobal(L, "buffer");
                if (lua_type(L, -1) != LUA_TTABLE) { lua_pop(L, 1); return false; }

                lua_getfield(L, -1, "tostring");
                if (lua_type(L, -1) != LUA_TFUNCTION) { lua_pop(L, 2); return false; }

                lua_pushvalue(L, idx);
                if (lua_pcall(L, 1, 1, 0) != LUA_OK) { lua_pop(L, 2); return false; }

                std::size_t len = 0;
                const char* s = lua_tolstring(L, -1, &len);
                if (s) {
                    out.assign(reinterpret_cast<const std::uint8_t*>(s),
                               reinterpret_cast<const std::uint8_t*>(s) + len);
                }
                lua_pop(L, 2);
                return s != nullptr;
            }

            return false;
        }

        int packet_setdata(lua_State* L) {
            auto* p = checkPacket(L, 1);

            std::vector<std::uint8_t> data;
            if (!payloadFrom(L, 2, data))
                luaL_error(L, "RakNetPacket:SetData expects buffer, string, or {number}");

            p->replacementData = std::move(data);
            p->dataReplaced    = true;
            return 0;
        }

        int packet_block(lua_State* L) {
            checkPacket(L, 1)->blocked = true;
            return 0;
        }

        int packet_index(lua_State* L) {
            lua_rawcheckstack(L, 3);

            const char* key = lua_tostring(L, 2);
            if (!key) { lua_pushnil(L); return 1; }

            if (std::strcmp(key, "SetData") == 0) { lua_pushcfunction(L, packet_setdata, "SetData"); return 1; }
            if (std::strcmp(key, "Block")   == 0) { lua_pushcfunction(L, packet_block,   "Block");   return 1; }

            auto* p = livePacket(L, 1);
            if (!p) { lua_pushnil(L); return 1; }

            if (std::strcmp(key, "Data") == 0 || std::strcmp(key, "AsString") == 0) {
                lua_pushlstring(L, reinterpret_cast<const char*>(p->data.data()), p->data.size());
                return 1;
            }

            if (std::strcmp(key, "AsArray") == 0) {
                const int n = static_cast<int>(p->data.size());
                lua_createtable(L, n, 0);
                for (int i = 0; i < n; ++i) {
                    lua_pushinteger(L, p->data[static_cast<std::size_t>(i)]);
                    lua_rawseti(L, -2, i + 1);
                }
                return 1;
            }

            if (std::strcmp(key, "PacketId") == 0 || std::strcmp(key, "Id") == 0) {
                lua_pushinteger(L, p->data.empty() ? 0 : p->data[0]);
                return 1;
            }
            if (std::strcmp(key, "ItemId") == 0) {
                lua_pushinteger(L, p->data.size() < 2 ? 0 : p->data[1]);
                return 1;
            }

            if (std::strcmp(key, "Direction") == 0) {
                lua_pushstring(L, p->direction == rk::Direction::Incoming ? "Incoming" : "Outgoing");
                return 1;
            }

            if (std::strcmp(key, "Priority")        == 0) { lua_pushinteger(L, p->priority);        return 1; }
            if (std::strcmp(key, "Reliability")     == 0) { lua_pushinteger(L, p->reliability);     return 1; }
            if (std::strcmp(key, "OrderingChannel") == 0) { lua_pushinteger(L, p->orderingChannel); return 1; }
            if (std::strcmp(key, "Size")            == 0) { lua_pushnumber(L, static_cast<double>(p->originalSize)); return 1; }
            if (std::strcmp(key, "CapturedSize")    == 0) { lua_pushnumber(L, static_cast<double>(p->data.size()));  return 1; }
            if (std::strcmp(key, "Sequence")        == 0) { lua_pushnumber(L, static_cast<double>(p->sequence));     return 1; }
            if (std::strcmp(key, "Timestamp")       == 0) { lua_pushnumber(L, static_cast<double>(p->timestampMs));  return 1; }

            if (std::strcmp(key, "Truncated") == 0) {
                lua_pushboolean(L, p->originalSize > p->data.size());
                return 1;
            }
            if (std::strcmp(key, "Modified") == 0) { lua_pushboolean(L, p->dataReplaced); return 1; }
            if (std::strcmp(key, "Blocked")  == 0) { lua_pushboolean(L, p->blocked);      return 1; }

            lua_pushnil(L);
            return 1;
        }

        void invokeOne(const HookRef& hook, rk::LivePacket* packet) {
            if (!hook.main || hook.ref == LUA_NOREF) return;
            if (vel::rbx::teleport::currentGeneration() != hook.gen) return;

            lua_State* main = hook.main;
            lua_rawcheckstack(main, 2);

            lua_State* co = lua_newthread(main);
            if (!co) return;

            const int threadRef = lua_ref(main, -1);
            lua_pop(main, 1);

            lua_rawcheckstack(co, 4);
            lua_getref(co, hook.ref);

            if (lua_type(co, -1) != LUA_TFUNCTION) {
                lua_pop(co, 1);
                lua_unref(main, threadRef);
                return;
            }

            registerPacketMeta(co);

            auto* h = static_cast<PacketHandle*>(lua_newuserdata(co, sizeof(PacketHandle)));
            h->packet = packet;

            luaL_getmetatable(co, kPacketMeta);
            lua_setmetatable(co, -2);

            if (lua_pcall(co, 1, 0, 0) != LUA_OK) {
                const char* err = lua_tostring(co, -1);
                VEL_LOG("[raknet] callback error: %s", err ? err : "?");
                lua_pop(co, 1);
            }

            h->packet = nullptr;
            lua_unref(main, threadRef);
        }

        int rbx_add_send_hook(lua_State* L) {
            luaL_checktype(L, 1, LUA_TFUNCTION);

            lua_State* main = mainOf(L);
            if (!main) return 0;

            lua_pushvalue(L, 1);
            const int ref = lua_ref(L, -1);
            lua_pop(L, 1);

            std::lock_guard<std::mutex> lk(g_hookMu);
            g_sendHooks.push_back(HookRef{ main, ref, vel::rbx::teleport::currentGeneration() });
            return 0;
        }

        int rbx_remove_send_hook(lua_State* L) {
            luaL_checktype(L, 1, LUA_TFUNCTION);

            lua_State* main = mainOf(L);
            std::lock_guard<std::mutex> lk(g_hookMu);

            for (auto it = g_sendHooks.begin(); it != g_sendHooks.end(); ++it) {
                if (it->main != main) continue;

                lua_getref(L, it->ref);
                const bool same = lua_rawequal(L, -1, 1) != 0;
                lua_pop(L, 1);

                if (same) {
                    lua_unref(L, it->ref);
                    g_sendHooks.erase(it);
                    break;
                }
            }
            return 0;
        }

        int rbx_add_receive_hook(lua_State* L) {
            luaL_checktype(L, 1, LUA_TFUNCTION);

            lua_State* main = mainOf(L);
            if (!main) return 0;

            lua_pushvalue(L, 1);
            const int ref = lua_ref(L, -1);
            lua_pop(L, 1);

            HookRef old;
            {
                std::lock_guard<std::mutex> lk(g_hookMu);
                old = g_recvHook;
                g_recvHook = HookRef{ main, ref, vel::rbx::teleport::currentGeneration() };
            }

            if (old.main && old.ref != LUA_NOREF) lua_unref(old.main, old.ref);
            return 0;
        }

        int rbx_remove_receive_hook(lua_State*) {
            HookRef old;
            {
                std::lock_guard<std::mutex> lk(g_hookMu);
                old = g_recvHook;
                g_recvHook = HookRef{};
            }

            if (old.main && old.ref != LUA_NOREF) lua_unref(old.main, old.ref);
            return 0;
        }

        int rbx_send(lua_State* L) {
            std::vector<std::uint8_t> payload;
            if (!payloadFrom(L, 1, payload))
                luaL_error(L, "raknet.send expects buffer, string, or {number} as arg 1");
            if (payload.empty())
                luaL_error(L, "raknet.send payload must be non-empty");
            if (payload.size() > (1u << 20))
                luaL_error(L, "raknet.send payload must be <= 1 MiB");

            const int priority        = lua_isnumber(L, 2) ? static_cast<int>(lua_tonumber(L, 2)) : 1;
            const int reliability     = lua_isnumber(L, 3) ? static_cast<int>(lua_tonumber(L, 3)) : 3;
            const int orderingChannel = lua_isnumber(L, 4) ? static_cast<int>(lua_tonumber(L, 4)) : 0;

            if (priority < 0 || priority > 3)
                luaL_error(L, "raknet.send priority must be 0..3");
            if (reliability < 0 || reliability > 7)
                luaL_error(L, "raknet.send reliability must be 0..7");
            if (orderingChannel < 0 || orderingChannel > 31)
                luaL_error(L, "raknet.send ordering_channel must be 0..31");

            if (!rk::sendReady())
                luaL_error(L, "raknet.send: RakPeer::Send not hooked yet");

            rk::PendingSend entry;
            entry.data            = std::move(payload);
            entry.priority        = priority;
            entry.reliability     = reliability;
            entry.orderingChannel = orderingChannel;

            rk::queueSend(std::move(entry));
            return 0;
        }

        int rbx_receive(lua_State* L) { lua_pushnil(L); return 1; }

        int rbx_hooked(lua_State* L) {
            if (!rk::installed()) rk::install();
            lua_pushboolean(L, rk::installed());
            return 1;
        }

        int rbx_is_enabled(lua_State* L) {
            lua_pushboolean(L, rk::installed());
            return 1;
        }

        int rbx_stats(lua_State* L) {
            lua_rawcheckstack(L, 4);

            auto& s = rk::stats();
            const bool hooked = rk::installed();

            std::size_t sendCount = 0;
            bool        recvOn    = false;
            {
                std::lock_guard<std::mutex> lk(g_hookMu);
                sendCount = g_sendHooks.size();
                recvOn    = g_recvHook.ref != LUA_NOREF;
            }

            const auto ruleList  = rk::rules();
            const auto blockList = rk::blockedIds();

            lua_createtable(L, 0, 20);

            auto setB = [&](const char* k, bool v)   { lua_pushboolean(L, v); lua_setfield(L, -2, k); };
            auto setN = [&](const char* k, double v) { lua_pushnumber(L, v);  lua_setfield(L, -2, k); };

            setB("ready",          hooked);
            setB("hooked",         hooked);
            setB("send_hooked",    hooked);
            setB("receive_hooked", recvOn);
            setB("desync",         rk::desync());

            lua_pushstring(L, hooked ? "active" : "inactive");
            lua_setfield(L, -2, "status");

            setN("captured",             static_cast<double>(s.captured.load(std::memory_order_relaxed)));
            setN("dispatched",           static_cast<double>(s.dispatched.load(std::memory_order_relaxed)));
            setN("dropped",              static_cast<double>(s.dropped.load(std::memory_order_relaxed)));
            setN("blocked_packets",      static_cast<double>(s.blockedPackets.load(std::memory_order_relaxed)));
            setN("mutated_packets",      static_cast<double>(s.mutatedPackets.load(std::memory_order_relaxed)));
            setN("skipped_off_thread",   static_cast<double>(s.skippedOffThread.load(std::memory_order_relaxed)));
            setN("maximum_capture_size", static_cast<double>(rk::kMaxCaptureBytes));
            setN("send_callback_count",  static_cast<double>(sendCount));
            setN("rule_count",           static_cast<double>(ruleList.size()));
            setN("blocked_count",        static_cast<double>(blockList.size()));

            lua_createtable(L, static_cast<int>(ruleList.size()), 0);
            int idx = 1;
            for (const auto& [id, rule] : ruleList) {
                lua_createtable(L, 0, 5);
                setN("id",    static_cast<double>(id));
                setN("value", static_cast<double>(rule.value));
                setN("start", static_cast<double>(rule.start));
                setN("stop",  static_cast<double>(rule.stop));
                setB("enabled", rule.enabled);
                lua_rawseti(L, -2, idx++);
            }
            lua_setfield(L, -2, "rules");

            lua_createtable(L, static_cast<int>(blockList.size()), 0);
            idx = 1;
            for (std::uint8_t id : blockList) {
                lua_pushinteger(L, id);
                lua_rawseti(L, -2, idx++);
            }
            lua_setfield(L, -2, "blocked");

            return 1;
        }

        int rbx_clear(lua_State*) { rk::clearState(); return 0; }

        int rbx_desync(lua_State* L) {
            luaL_checktype(L, 1, LUA_TBOOLEAN);
            rk::setDesync(lua_toboolean(L, 1) != 0);
            lua_pushboolean(L, rk::desync());
            return 1;
        }

        int rbx_set(lua_State* L) {
            const int id    = static_cast<int>(luaL_checknumber(L, 1));
            const int value = static_cast<int>(luaL_checknumber(L, 2));
            const int start = lua_isnumber(L, 3) ? static_cast<int>(lua_tonumber(L, 3)) : 0;
            const int stop  = lua_isnumber(L, 4) ? static_cast<int>(lua_tonumber(L, 4)) : 5;

            if (id < 0 || id > 255)       luaL_error(L, "raknet.set packetId must be 0..255");
            if (value < 0 || value > 255) luaL_error(L, "raknet.set value must be 0..255");
            if (start < 0)                luaL_error(L, "raknet.set start must be >= 0");
            if (stop < start)             luaL_error(L, "raknet.set stop must be >= start");

            rk::setRule(static_cast<std::uint8_t>(id),
                        rk::PatchRule{ static_cast<std::uint8_t>(value), start, stop, true });
            return 0;
        }

        int rbx_toggle(lua_State* L) {
            const int id = static_cast<int>(luaL_checknumber(L, 1));
            luaL_checktype(L, 2, LUA_TBOOLEAN);
            if (id < 0 || id > 255) luaL_error(L, "raknet.toggle packetId must be 0..255");

            rk::toggleRule(static_cast<std::uint8_t>(id), lua_toboolean(L, 2) != 0);
            return 0;
        }

        int rbx_remove(lua_State* L) {
            const int id = static_cast<int>(luaL_checknumber(L, 1));
            if (id < 0 || id > 255) luaL_error(L, "raknet.remove packetId must be 0..255");

            rk::removeRule(static_cast<std::uint8_t>(id));
            return 0;
        }

        int rbx_block(lua_State* L) {
            const int id = static_cast<int>(luaL_checknumber(L, 1));
            if (id < 0 || id > 255) luaL_error(L, "raknet.block packetId must be 0..255");

            bool on = true;
            if (lua_gettop(L) >= 2) {
                luaL_checktype(L, 2, LUA_TBOOLEAN);
                on = lua_toboolean(L, 2) != 0;
            }

            rk::setBlocked(static_cast<std::uint8_t>(id), on);
            lua_pushboolean(L, on);
            return 1;
        }

        int rbx_unblock(lua_State* L) {
            const int id = static_cast<int>(luaL_checknumber(L, 1));
            if (id < 0 || id > 255) luaL_error(L, "raknet.unblock packetId must be 0..255");

            rk::setBlocked(static_cast<std::uint8_t>(id), false);
            return 0;
        }

    }

    void registerRaknet(lua_State* L) {
        registerPacketMeta(L);

        lua_createtable(L, 0, 16);

        RegisterFunctionInTable(L, rbx_add_send_hook,       "add_send_hook");
        RegisterFunctionInTable(L, rbx_remove_send_hook,    "remove_send_hook");
        RegisterFunctionInTable(L, rbx_add_receive_hook,    "add_receive_hook");
        RegisterFunctionInTable(L, rbx_remove_receive_hook, "remove_receive_hook");

        RegisterFunctionInTable(L, rbx_send,       "send");
        RegisterFunctionInTable(L, rbx_receive,    "receive");
        RegisterFunctionInTable(L, rbx_hooked,     "hooked");
        RegisterFunctionInTable(L, rbx_is_enabled, "is_enabled");
        RegisterFunctionInTable(L, rbx_stats,      "stats");
        RegisterFunctionInTable(L, rbx_clear,      "clear");
        RegisterFunctionInTable(L, rbx_desync,     "desync");

        RegisterFunctionInTable(L, rbx_set,     "set");
        RegisterFunctionInTable(L, rbx_toggle,  "toggle");
        RegisterFunctionInTable(L, rbx_remove,  "remove");
        RegisterFunctionInTable(L, rbx_block,   "block");
        RegisterFunctionInTable(L, rbx_unblock, "unblock");

        lua_pushvalue(L, -1);
        lua_setglobal(L, "raknet");
        lua_setglobal(L, "Raknet");
    }

}

namespace vel::rbx::raknet {

    bool hasSendHooks() {
        std::lock_guard<std::mutex> lk(vel::modules::raknet::g_hookMu);
        return !vel::modules::raknet::g_sendHooks.empty();
    }

    bool hasReceiveHook() {
        std::lock_guard<std::mutex> lk(vel::modules::raknet::g_hookMu);
        return vel::modules::raknet::g_recvHook.ref != LUA_NOREF;
    }

    void dispatchSend(LivePacket* packet) {
        if (!packet) return;

        std::vector<vel::modules::raknet::HookRef> snapshot;
        {
            std::lock_guard<std::mutex> lk(vel::modules::raknet::g_hookMu);
            snapshot = vel::modules::raknet::g_sendHooks;
        }

        for (const auto& hook : snapshot) {
            if (packet->magic != LivePacket::kMagic) break;
            vel::modules::raknet::invokeOne(hook, packet);
        }
    }

    void dispatchReceive(LivePacket* packet) {
        if (!packet) return;

        vel::modules::raknet::HookRef hook;
        {
            std::lock_guard<std::mutex> lk(vel::modules::raknet::g_hookMu);
            hook = vel::modules::raknet::g_recvHook;
        }

        vel::modules::raknet::invokeOne(hook, packet);
    }

}
