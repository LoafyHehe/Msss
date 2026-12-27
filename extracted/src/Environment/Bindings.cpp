#include "Bindings.hpp"
#include "Environment.hpp"

#include <algorithm>
#include <cctype>
#include <chrono>
#include <filesystem>
#include <fstream>
#include <memory>
#include <sstream>
#include <thread>
#include <vector>

#include "Hooks.hpp"

#include "Modules/Actor.hpp"
#include "Modules/Comm.hpp"
#include "Modules/Cache.hpp"
#include "Modules/Closure.hpp"
#include "Modules/Crypt.hpp"
#include "Modules/Debug.hpp"
#include "Modules/Env.hpp"
#include "Modules/File.hpp"
#include "Modules/FileDialog.hpp"
#include "Modules/Http.hpp"
#include "Modules/Instances.hpp"
#include "Modules/Misc.hpp"
#include "Modules/Raknet.hpp"
#include "Modules/Reflection.hpp"
#include "Modules/Scripting.hpp"
#include "Modules/Console.hpp"
#include "Modules/Drawing.hpp"
#include "Modules/Input.hpp"
#include "Modules/Signal.hpp"
#include "Modules/WebSocket.hpp"
#include "Modules/MetaTable.hpp"

#include "../core/Log.hpp"
#include "../core/ScopedGc.hpp"
#include "../Roblox/Engine/TaskScheduler.hpp"
#include "../Roblox/Teleport/TeleportHandler.hpp"

#include "../Roblox/Luau/VM/include/lua.h"
#include "../Roblox/Luau/VM/include/lualib.h"
#include "../Roblox/Luau/VM/src/lstate.h"

#include "../Execution/Execution.hpp"
#include "../Bridge/Bridge.hpp"

namespace vel {

    namespace {

        constexpr const char* kSaveInstanceBootstrap = R"LUAU(
pcall(function()
    local Params = {
        RepoURL = "https://raw.githubusercontent.com/luau/UniversalSynSaveInstance/main/",
        SSI = "saveinstance",
    };
    getgenv().saveinstance = loadstring(game:HttpGet(Params.RepoURL .. Params.SSI .. ".luau", true), Params.SSI)();
end)
)LUAU";

        using ModuleRegister = void(*)(lua_State*);

        constexpr ModuleRegister kModules[] = {
            &modules::actor::registerActor,
            &modules::comm::registerComm,
            &modules::cache::registerCache,
            &modules::closure::registerClosure,
            &modules::console::registerConsole,
            &modules::crypt::registerCrypt,
            &modules::debuglib::registerDebug,
            &modules::drawing::registerDrawing,
            &modules::env::registerEnv,
            &modules::file::registerFile,
            &modules::filedialog::registerFileDialog,
            &modules::http::registerHttp,
            &modules::input::registerInput,
            &modules::instances::registerInstances,
            &modules::misc::registerMisc,
            &modules::raknet::registerRaknet,
            &modules::reflection::registerReflection,
            &modules::scripting::registerScripting,
            &modules::signal::registerSignal,
            &modules::metatable::registerMetaTable,
            &modules::websocket::registerWebSocket
        };

        lua_State* g_execL   = nullptr;
        int        g_execRef = LUA_NOREF;

        void runAutoExec() {
            std::string ws;
            for (int i = 0; i < 200; ++i) {
                ws = vel::bridge::workspaceFolder();
                if (ws.size() >= 2) break;
                std::this_thread::sleep_for(std::chrono::milliseconds(50));
            }
            if (ws.size() < 2) {
                VEL_LOG("[autoexec] workspace folder never arrived, skipping");
                return;
            }

            namespace fs = std::filesystem;
            std::error_code ec;
            const fs::path autoExec = fs::path(ws).parent_path() / "AutoExec";
            if (!fs::is_directory(autoExec, ec)) return;

            std::vector<fs::path> scripts;
            for (fs::directory_iterator it(autoExec, ec), end; !ec && it != end; it.increment(ec)) {
                if (!it->is_regular_file(ec)) continue;

                std::string ext = it->path().extension().string();
                for (char& c : ext) c = static_cast<char>(std::tolower(static_cast<unsigned char>(c)));
                if (ext != ".lua" && ext != ".luau" && ext != ".txt") continue;

                scripts.push_back(it->path());
            }

            std::sort(scripts.begin(), scripts.end());

            for (const fs::path& p : scripts) {
                std::ifstream file(p, std::ios::binary);
                if (!file) continue;

                std::stringstream buffer;
                buffer << file.rdbuf();

                std::string src = buffer.str();
                if (src.empty()) continue;

                VEL_LOG("[autoexec] running %s (%zu bytes)",
                    p.filename().string().c_str(), src.size());
                vel::execution::execute(std::move(src), p.filename().string());
            }
        }

    }

    void installModules(lua_State* co) {
        for (auto fn : kModules) fn(co);
    }

    static void ClearUDataDirect(lua_State* L) {
        for (int i = 0; i < UTAG_INTERNAL_LIMIT; ++i) {
            lua_UdataDirectAccessData& udata = L->global->udatadirect[i];
            setnilvalue(&udata.indextm);
            setnilvalue(&udata.newindextm);
            setnilvalue(&udata.namecalltm);
            udata.index = nullptr;
            udata.newindex = nullptr;
            udata.namecall = nullptr;
        }
        for (int i = 0; i < UTAG_INTERNAL_LIMIT; i++)
            L->global->udatadirectfields[i] = nullptr;
    }

    bool initBindings() {
        auto* L = Environment::instance().L();
        if (!L) { VEL_LOG("[bindings] main L missing"); return false; }

        const vel::ScopedSetGCThreshold pauseGC{ L->global, SIZE_MAX };

        const std::uint64_t gen0 = vel::rbx::teleport::currentGeneration();

        struct BindOut { lua_State* co = nullptr; int ref = LUA_NOREF; };
        auto out = std::make_shared<BindOut>();

        vel::rbx::TaskScheduler::instance().run([out, L, gen0] {
            if (vel::rbx::teleport::currentGeneration() != gen0) return;

            lua_State* co = lua_newthread(L);
            if (!co) return;

            luaL_sandboxthread(co);
            installModules(co);

            ClearUDataDirect(co);

            vel::hooks::install(co, Environment::instance().L());

            const int ref = lua_ref(L, -1);
            lua_pop(L, 1);

            vel::execution::ElevateThreadIdentity(co, 8);

            out->co  = co;
            out->ref = ref;
        });

        if (!out->co) { VEL_LOG("[bindings] lua_newthread failed"); return false; }

        g_execL   = out->co;
        g_execRef = out->ref;
        VEL_LOG("[bindings] executor thread ready L=%p ref=%d (parent=%p)",
            (void*)out->co, out->ref, (void*)L);

        vel::rbx::TaskScheduler::instance().post([gen0] {
            if (vel::rbx::teleport::currentGeneration() != gen0) return;
            vel::execution::execute(kSaveInstanceBootstrap);
        });

        runAutoExec();

        return true;
    }

    void resetBindings() {
        g_execL   = nullptr;
        g_execRef = LUA_NOREF;
    }

    lua_State* executorL() noexcept { return g_execL; }

}
