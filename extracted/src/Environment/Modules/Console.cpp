#include "Console.hpp"
#include "Register.hpp"

#include "../../Roblox/Luau/VM/include/lua.h"
#include "../../Roblox/Luau/VM/include/lualib.h"

#include <cstdio>
#include <mutex>
#include <string>

#include <Windows.h>

namespace vel::modules::console {

    namespace {

        std::mutex g_mu;
        bool       g_owned = false;

        bool ensureConsole() {
            std::lock_guard<std::mutex> lk(g_mu);
            if (GetConsoleWindow()) return true;

            if (!AllocConsole()) return false;
            g_owned = true;

            FILE* f = nullptr;
            freopen_s(&f, "CONOUT$", "w", stdout);
            freopen_s(&f, "CONOUT$", "w", stderr);
            freopen_s(&f, "CONIN$",  "r", stdin);

            SetConsoleOutputCP(CP_UTF8);
            SetConsoleTitleA("Velocity");
            return true;
        }

        HANDLE outHandle() {
            return GetStdHandle(STD_OUTPUT_HANDLE);
        }

        void writeOut(const char* data, std::size_t len, WORD colour) {
            if (!GetConsoleWindow() && !ensureConsole()) return;

            HANDLE h = outHandle();
            if (h == INVALID_HANDLE_VALUE || !h) return;

            CONSOLE_SCREEN_BUFFER_INFO info{};
            const bool hadInfo = GetConsoleScreenBufferInfo(h, &info) != 0;
            if (colour && hadInfo) SetConsoleTextAttribute(h, colour);

            DWORD written = 0;
            WriteConsoleA(h, data, static_cast<DWORD>(len), &written, nullptr);

            if (colour && hadInfo) SetConsoleTextAttribute(h, info.wAttributes);
        }

        std::string joinArgs(lua_State* L, int from) {
            std::string out;
            const int top = lua_gettop(L);

            for (int i = from; i <= top; ++i) {
                if (i > from) out.push_back('\t');

                std::size_t n = 0;
                if (lua_isstring(L, i)) {
                    const char* s = lua_tolstring(L, i, &n);
                    out.append(s, n);
                }
                else {
                    out.append(luaL_typename(L, i));
                }
            }
            return out;
        }

        int rbx_rconsolecreate(lua_State*) {
            ensureConsole();
            return 0;
        }

        int rbx_rconsoledestroy(lua_State*) {
            std::lock_guard<std::mutex> lk(g_mu);
            if (GetConsoleWindow()) FreeConsole();
            g_owned = false;
            return 0;
        }

        int rbx_rconsolesettitle(lua_State* L) {
            const char* title = luaL_checkstring(L, 1);
            ensureConsole();
            SetConsoleTitleA(title);
            return 0;
        }

        int rbx_rconsoleclear(lua_State*) {
            if (!GetConsoleWindow() && !ensureConsole()) return 0;

            HANDLE h = outHandle();
            CONSOLE_SCREEN_BUFFER_INFO info{};
            if (!GetConsoleScreenBufferInfo(h, &info)) return 0;

            const DWORD cells = info.dwSize.X * info.dwSize.Y;
            const COORD origin{ 0, 0 };
            DWORD written = 0;

            FillConsoleOutputCharacterA(h, ' ', cells, origin, &written);
            FillConsoleOutputAttribute(h, info.wAttributes, cells, origin, &written);
            SetConsoleCursorPosition(h, origin);
            return 0;
        }

        int rbx_rconsoleprint(lua_State* L) {
            const std::string s = joinArgs(L, 1);
            writeOut(s.data(), s.size(), 0);
            return 0;
        }

        int rbx_rconsoleinfo(lua_State* L) {
            const std::string s = "[INFO] " + joinArgs(L, 1) + "\n";
            writeOut(s.data(), s.size(),
                     FOREGROUND_BLUE | FOREGROUND_GREEN | FOREGROUND_INTENSITY);
            return 0;
        }

        int rbx_rconsolewarn(lua_State* L) {
            const std::string s = "[WARN] " + joinArgs(L, 1) + "\n";
            writeOut(s.data(), s.size(),
                     FOREGROUND_RED | FOREGROUND_GREEN | FOREGROUND_INTENSITY);
            return 0;
        }

        int rbx_rconsoleerr(lua_State* L) {
            const std::string s = "[ERROR] " + joinArgs(L, 1) + "\n";
            writeOut(s.data(), s.size(), FOREGROUND_RED | FOREGROUND_INTENSITY);
            return 0;
        }

        int rbx_rconsoleinput(lua_State* L) {
            if (!GetConsoleWindow() && !ensureConsole()) {
                lua_pushstring(L, "");
                return 1;
            }

            HANDLE h = GetStdHandle(STD_INPUT_HANDLE);
            std::string line;
            char buf[512];

            for (;;) {
                DWORD read = 0;
                if (!ReadConsoleA(h, buf, sizeof(buf), &read, nullptr) || !read) break;

                line.append(buf, read);
                if (line.find('\n') != std::string::npos) break;
            }

            while (!line.empty() && (line.back() == '\n' || line.back() == '\r'))
                line.pop_back();

            lua_pushlstring(L, line.data(), line.size());
            return 1;
        }

        int rbx_messagebox(lua_State* L) {
            const char* text    = luaL_optstring(L, 1, "");
            const char* caption = luaL_optstring(L, 2, "Velocity");
            const auto  flags   = static_cast<UINT>(luaL_optinteger(L, 3, 0));

            lua_pushinteger(L, MessageBoxA(nullptr, text, caption, flags));
            return 1;
        }

    }

    void shutdownConsole() noexcept {
        std::lock_guard<std::mutex> lk(g_mu);
        if (g_owned && GetConsoleWindow()) FreeConsole();
        g_owned = false;
    }

    void registerConsole(lua_State* L) {
        RegisterFunction(L, rbx_rconsolecreate,   "rconsolecreate");
        RegisterFunction(L, rbx_rconsolecreate,   "consolecreate");
        RegisterFunction(L, rbx_rconsolecreate,   "rconsoleshow");
        RegisterFunction(L, rbx_rconsolecreate,   "consoleshow");

        RegisterFunction(L, rbx_rconsoledestroy,  "rconsoledestroy");
        RegisterFunction(L, rbx_rconsoledestroy,  "consoledestroy");
        RegisterFunction(L, rbx_rconsoledestroy,  "rconsolehide");
        RegisterFunction(L, rbx_rconsoledestroy,  "consolehide");

        RegisterFunction(L, rbx_rconsolesettitle, "rconsolesettitle");
        RegisterFunction(L, rbx_rconsolesettitle, "rconsolename");
        RegisterFunction(L, rbx_rconsolesettitle, "consolesettitle");
        RegisterFunction(L, rbx_rconsolesettitle, "consolename");

        RegisterFunction(L, rbx_rconsoleclear,    "rconsoleclear");
        RegisterFunction(L, rbx_rconsoleclear,    "consoleclear");

        RegisterFunction(L, rbx_rconsoleprint,    "rconsoleprint");
        RegisterFunction(L, rbx_rconsoleprint,    "consoleprint");

        RegisterFunction(L, rbx_rconsoleinfo,     "rconsoleinfo");
        RegisterFunction(L, rbx_rconsoleinfo,     "consoleinfo");

        RegisterFunction(L, rbx_rconsolewarn,     "rconsolewarn");
        RegisterFunction(L, rbx_rconsolewarn,     "consolewarn");

        RegisterFunction(L, rbx_rconsoleerr,      "rconsoleerror");
        RegisterFunction(L, rbx_rconsoleerr,      "rconsoleerr");
        RegisterFunction(L, rbx_rconsoleerr,      "consoleerr");
        RegisterFunction(L, rbx_rconsoleerr,      "consoleerror");

        RegisterFunction(L, rbx_rconsoleinput,    "rconsoleinput");
        RegisterFunction(L, rbx_rconsoleinput,    "consoleinput");

        RegisterFunction(L, rbx_messagebox,       "messagebox");
    }

}
