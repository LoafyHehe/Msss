#include <Windows.h>
#include <Threading/pool.hpp>

#include <memory>
#include <mutex>
#include <string>

#include "core/Log.hpp"
#include "core/WebSocketClient.hpp"
#include "Bridge/Bridge.hpp"
#include "Environment/Bindings.hpp"
#include "Environment/Environment.hpp"
#include "Environment/Hooks.hpp"
#include "Environment/Modules/Closure.hpp"
#include "Environment/Modules/Console.hpp"
#include "Environment/Modules/Drawing.hpp"
#include "Environment/Modules/File.hpp"
#include "Environment/Modules/Reflection.hpp"
#include "Environment/Modules/Signal.hpp"
#include "Environment/Modules/WebSocket.hpp"
#include "Roblox/Engine/TaskScheduler.hpp"
#include "Roblox/Render/Overlay.hpp"

#include <Roblox/Update/Luau/Flags.h>
#include "Roblox/Teleport/TeleportHandler.hpp"

threading::ThreadPool threadPool;

static std::mutex                       g_globalSocketMu;
static std::shared_ptr<vel::ws::Client> g_globalSocket;

static void connectGlobalSocket() {
    std::string error;
    auto client = vel::ws::Client::connect(
        "wss://getvelocity.llc/socket/global_announcement", error);
    if (!client) {
        VEL_LOG("[boot] global socket connect failed: %s",
            error.empty() ? "<unknown>" : error.c_str());
        return;
    }

    client->onMessage([](std::string msg, bool) {
        VEL_LOG("[announcement] %.*s", static_cast<int>(msg.size()), msg.data());
    });
    client->onClose([]() {
        VEL_LOG("[boot] global socket closed");
    });
    client->startReceiving(client);
    {
        std::lock_guard<std::mutex> lk(g_globalSocketMu);
        g_globalSocket = std::move(client);
    }
    VEL_LOG("[boot] global socket connected");
}

static void bootstrap() {
    threadPool.post(connectGlobalSocket);

    vel::luau_flags::apply();

    vel::modules::file::initFilesystem();

    if (vel::rbx::teleport::start())
        VEL_LOG("[boot] teleport hook armed");
    else
        VEL_LOG("[boot] teleport hook failed (offsets/addresses missing?)");

    if (vel::bridge::start())
        VEL_LOG("[boot] bridge listening");
    else
        VEL_LOG("[boot] bridge start failed");
}

BOOL APIENTRY DllMain(HMODULE hModule, DWORD ul_reason_for_call, LPVOID lpReserved) {
    switch (ul_reason_for_call) {
    case DLL_PROCESS_ATTACH:
        DisableThreadLibraryCalls(hModule);
        threadPool.post(bootstrap);
        return TRUE;
    case DLL_THREAD_ATTACH:
    case DLL_THREAD_DETACH:
        break;
    case DLL_PROCESS_DETACH:
        vel::bridge::stop();
        vel::rbx::teleport::shutdown();
        vel::resetBindings();
        vel::hooks::resetForTeleport();
        vel::modules::closure::resetClosures();
        vel::modules::reflection::resetScriptable();
        vel::modules::signal::resetSignals();
        vel::rbx::render::shutdown();
        vel::modules::drawing::resetDrawing();
        {
            std::lock_guard<std::mutex> lk(g_globalSocketMu);
            g_globalSocket.reset();
        }
        vel::modules::websocket::resetWebSockets();
        vel::modules::console::shutdownConsole();
        vel::Environment::instance().shutdown();
        vel::rbx::TaskScheduler::instance().shutdown();
        break;
    }
    return TRUE;
}
