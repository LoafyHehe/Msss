#include "WebSocket.hpp"
#include "Register.hpp"

#include "../../core/Log.hpp"
#include "../../core/WebSocketClient.hpp"
#include "../../Execution/Yielder.hpp"
#include "../../Roblox/Engine/TaskScheduler.hpp"
#include "../../Roblox/Teleport/TeleportHandler.hpp"

#include "../../Roblox/Luau/VM/include/lua.h"
#include "../../Roblox/Luau/VM/include/lualib.h"
#include "../../Roblox/Luau/VM/src/lstate.h"

#include <cstdint>
#include <memory>
#include <mutex>
#include <new>
#include <string>
#include <vector>

namespace vel::modules::websocket {

    namespace {

        struct State {
            std::shared_ptr<vel::ws::Client> client;
            lua_State*    main = nullptr;
            int           msgRef = LUA_NOREF;
            int           closeRef = LUA_NOREF;
            std::uint64_t gen = 0;
        };

        using StateRef = std::shared_ptr<State>;

        std::mutex             g_mu;
        std::vector<StateRef>  g_live;

        lua_State* mainThreadOf(lua_State* L) noexcept {
            __try {
                global_State* g = L->global;
                return g ? g->mainthread : nullptr;
            }
            __except (EXCEPTION_EXECUTE_HANDLER) { return nullptr; }
        }

        void fireOn(const StateRef& s, int ref, const std::string* payload) {
            if (!s || ref == LUA_NOREF || !s->main) return;
            if (vel::rbx::teleport::currentGeneration() != s->gen) return;

            lua_State* L = s->main;
            const int base = lua_gettop(L);

            lua_getref(L, ref);
            if (!lua_isuserdata(L, -1)) {
                VEL_LOG("[ws] fireOn: ref did not resolve to a userdata");
                lua_settop(L, base); return;
            }

            lua_getfield(L, -1, "Fire");
            if (!lua_isfunction(L, -1)) {
                VEL_LOG("[ws] fireOn: Fire is not a function");
                lua_settop(L, base); return;
            }

            lua_pushvalue(L, -2);
            int args = 1;
            if (payload) {
                lua_pushlstring(L, payload->data(), payload->size());
                ++args;
            }

            if (lua_pcall(L, args, 0, 0) != LUA_OK) {
                VEL_LOG("[ws] fireOn: Fire failed: %s", lua_tostring(L, -1));
                lua_pop(L, 1);
            }
            lua_settop(L, base);
        }

        void releaseEvents(const StateRef& s) {
            if (!s || !s->main) return;
            lua_State* L = s->main;

            for (int* ref : { &s->msgRef, &s->closeRef }) {
                if (*ref == LUA_NOREF) continue;

                const int base = lua_gettop(L);
                lua_getref(L, *ref);

                if (lua_isuserdata(L, -1)) {
                    lua_getfield(L, -1, "Destroy");
                    if (lua_isfunction(L, -1)) {
                        lua_pushvalue(L, -2);
                        if (lua_pcall(L, 1, 0, 0) != LUA_OK) lua_pop(L, 1);
                    }
                    else lua_pop(L, 1);
                }

                lua_settop(L, base);
                lua_unref(L, *ref);
                *ref = LUA_NOREF;
            }
        }

        void postFire(const StateRef& s, int ref, std::string payload, bool hasPayload) {
            const auto gen = vel::rbx::teleport::currentGeneration();

            vel::rbx::TaskScheduler::instance().post(
                [s, ref, payload = std::move(payload), hasPayload, gen]() mutable {
                    if (vel::rbx::teleport::currentGeneration() != gen) return;
                    fireOn(s, ref, hasPayload ? &payload : nullptr);
                });
        }

        void forget(const State* raw) {
            std::lock_guard<std::mutex> lk(g_mu);
            for (auto it = g_live.begin(); it != g_live.end(); ++it) {
                if (it->get() == raw) { g_live.erase(it); return; }
            }
        }

        constexpr const char* kHandleMeta = "vel.websocket.handle";

        void handle_gc(lua_State* L, void* ud) {
            auto* holder = static_cast<StateRef*>(ud);
            if (*holder) {
                StateRef s = *holder;
                forget(s.get());
                if (s->client) s->client->close();

                const auto gen = vel::rbx::teleport::currentGeneration();
                vel::rbx::TaskScheduler::instance().post([s, gen] {
                    if (vel::rbx::teleport::currentGeneration() != gen) return;
                    releaseEvents(s);
                });
            }
            holder->~StateRef();
        }

        StateRef handleFromUpvalue(lua_State* L) {
            void* ud = lua_touserdata(L, lua_upvalueindex(1));
            if (!ud) return nullptr;
            return *static_cast<StateRef*>(ud);
        }

        int ws_send(lua_State* L) {
            StateRef s = handleFromUpvalue(L);
            if (!s || !s->client) luaL_error(L, "websocket is closed");

            std::size_t n = 0;
            const char* data = luaL_checklstring(L, 2, &n);
            const bool binary = lua_toboolean(L, 3) != 0;

            if (!s->client->open()) luaL_error(L, "websocket is closed");
            if (!s->client->send(std::string(data, n), binary))
                luaL_error(L, "websocket send failed");

            return 0;
        }

        int ws_close(lua_State* L) {
            StateRef s = handleFromUpvalue(L);
            if (s && s->client) s->client->close();
            return 0;
        }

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
            if (!lua_isuserdata(L, -1)) return false;

            lua_pushcclosure(L, markSandboxed, nullptr, 0);
            lua_pushvalue(L, -2);
            if (lua_pcall(L, 1, 0, 0) != LUA_OK) {
                VEL_LOG("[ws] Sandboxed not settable: %s", lua_tostring(L, -1));
                lua_pop(L, 1);
            }

            return true;
        }

        int buildHandle(lua_State* L, const std::shared_ptr<vel::ws::Client>& client,
                        std::uint64_t gen) {
            lua_State* const main = mainThreadOf(L);
            if (!main) {
                client->close();
                luaL_error(L, "WebSocket.connect: the VM is closing");
            }

            auto state = std::make_shared<State>();
            state->client = client;
            state->main = main;
            state->gen = gen;

            lua_createtable(L, 0, 4);
            const int tbl = lua_gettop(L);

            if (!makeBindable(L)) {
                client->close();
                luaL_error(L, "WebSocket.connect: BindableEvent unavailable");
            }
            lua_getfield(L, -1, "Event");
            lua_setfield(L, tbl, "OnMessage");
            state->msgRef = lua_ref(L, -1);
            lua_pop(L, 1);

            if (!makeBindable(L)) {
                client->close();
                luaL_error(L, "WebSocket.connect: BindableEvent unavailable");
            }
            lua_getfield(L, -1, "Event");
            lua_setfield(L, tbl, "OnClose");
            state->closeRef = lua_ref(L, -1);
            lua_pop(L, 1);

            void* mem = lua_newuserdatadtor(L, sizeof(StateRef), handle_gc);
            new (mem) StateRef(state);
            const int handle = lua_gettop(L);

            lua_pushvalue(L, handle);
            lua_pushcclosure(L, ws_send, nullptr, 1);
            lua_setfield(L, tbl, "Send");

            lua_pushvalue(L, handle);
            lua_pushcclosure(L, ws_close, nullptr, 1);
            lua_setfield(L, tbl, "Close");

            lua_pushvalue(L, handle);
            lua_setfield(L, tbl, "__handle");

            lua_settop(L, tbl);

            {
                std::lock_guard<std::mutex> lk(g_mu);
                g_live.push_back(state);
            }

            std::weak_ptr<State> weak = state;

            client->onMessage([weak](std::string msg, bool) {
                if (auto s = weak.lock()) postFire(s, s->msgRef, std::move(msg), true);
            });
            client->onClose([weak]() {
                auto s = weak.lock();
                if (!s) return;

                const auto gen = vel::rbx::teleport::currentGeneration();
                vel::rbx::TaskScheduler::instance().post([s, gen] {
                    if (vel::rbx::teleport::currentGeneration() != gen) return;
                    fireOn(s, s->closeRef, nullptr);
                    releaseEvents(s);
                });
            });

            client->startReceiving(client);
            return 1;
        }

        int ws_connect(lua_State* L) {
            std::size_t urlLen = 0;
            const char* rawUrl = luaL_checklstring(L, 1, &urlLen);
            const std::string url(rawUrl, urlLen);

            if ((url.rfind("ws://", 0) != 0 && url.rfind("wss://", 0) != 0)
                || url == "ws://" || url == "wss://")
                luaL_argerror(L, 1, "Invalid protocol specified (expected 'ws://' or 'wss://')");

            const std::uint64_t gen = vel::rbx::teleport::currentGeneration();

            return vel::yield::halt(L, [url, gen]() -> vel::yield::ResumeFn {
                std::string error;
                auto client = vel::ws::Client::connect(url, error);

                return [client, error, gen](lua_State* L) -> int {
                    if (!client)
                        luaL_error(L, "WebSocket.connect failed: %s", error.c_str());

                    if (vel::rbx::teleport::currentGeneration() != gen) {
                        client->close();
                        luaL_error(L, "WebSocket.connect: the game changed while connecting");
                    }

                    return buildHandle(L, client, gen);
                };
            });
        }

    }

    void resetWebSockets() noexcept {
        std::vector<StateRef> doomed;
        {
            std::lock_guard<std::mutex> lk(g_mu);
            doomed.swap(g_live);
        }

        for (auto& s : doomed) {
            if (!s) continue;
            s->main = nullptr;
            if (s->client) s->client->close();
        }
    }

    void registerWebSocket(lua_State* L) {
        lua_createtable(L, 0, 1);
        RegisterFunctionInTable(L, ws_connect, "connect");
        lua_pushvalue(L, -1);
        lua_setglobal(L, "WebSocket");
        lua_setglobal(L, "websocket");
    }

}
