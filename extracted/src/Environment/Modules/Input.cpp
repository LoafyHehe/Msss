#include "Input.hpp"
#include "Register.hpp"

#include "../../Roblox/Luau/VM/include/lua.h"
#include "../../Roblox/Luau/VM/include/lualib.h"

#include <algorithm>
#include <cmath>
#include <cstdint>

#include <Windows.h>
#include <intrin.h>

namespace vel::modules::input {

    namespace {

        HWND activeWindow() noexcept {
            HWND hw = GetForegroundWindow();
            if (!hw) return nullptr;

            DWORD pid = 0;
            GetWindowThreadProcessId(hw, &pid);
            return pid == static_cast<DWORD>(__readgsqword(0x40)) ? hw : nullptr;
        }

        bool active() noexcept { return activeWindow() != nullptr; }

        void send(DWORD flags, DWORD dx = 0, DWORD dy = 0, DWORD data = 0) noexcept {
            mouse_event(flags, dx, dy, data, 0);
        }

        bool scanOf(UINT vk, BYTE& scan, bool& extended) noexcept {
            const UINT sc = MapVirtualKeyW(vk, MAPVK_VK_TO_VSC_EX);
            if (!sc) return false;
            extended = ((sc >> 8) & 0xFF) == 0xE0;
            scan = static_cast<BYTE>(sc & 0xFF);
            return true;
        }

        void sendKey(UINT vk, bool up) noexcept {
            DWORD flags = up ? KEYEVENTF_KEYUP : 0;

            BYTE scan = 0;
            bool extended = false;
            scanOf(vk, scan, extended);
            if (extended) flags |= KEYEVENTF_EXTENDEDKEY;

            keybd_event(static_cast<BYTE>(vk), scan, flags, 0);
        }

        UINT checkKey(lua_State* L) {
            const lua_Integer vk = luaL_checkinteger(L, 1);
            if (vk < 1 || vk > 254)
                luaL_error(L, "invalid virtual-key code %d", static_cast<int>(vk));
            return static_cast<UINT>(vk);
        }

        int rbx_isrbxactive(lua_State* L) {
            lua_pushboolean(L, active());
            return 1;
        }

        int rbx_mouse1click(lua_State*) {
            if (active()) send(MOUSEEVENTF_LEFTDOWN | MOUSEEVENTF_LEFTUP);
            return 0;
        }

        int rbx_mouse1press(lua_State*) {
            if (active()) send(MOUSEEVENTF_LEFTDOWN);
            return 0;
        }

        int rbx_mouse1release(lua_State*) {
            if (active()) send(MOUSEEVENTF_LEFTUP);
            return 0;
        }

        int rbx_mouse2click(lua_State*) {
            if (active()) send(MOUSEEVENTF_RIGHTDOWN | MOUSEEVENTF_RIGHTUP);
            return 0;
        }

        int rbx_mouse2press(lua_State*) {
            if (active()) send(MOUSEEVENTF_RIGHTDOWN);
            return 0;
        }

        int rbx_mouse2release(lua_State*) {
            if (active()) send(MOUSEEVENTF_RIGHTUP);
            return 0;
        }

        int rbx_mousemoveabs(lua_State* L) {
            const double cx = luaL_checknumber(L, 1);
            const double cy = luaL_checknumber(L, 2);

            HWND hw = activeWindow();
            if (!hw) return 0;

            const int vx = GetSystemMetrics(SM_XVIRTUALSCREEN);
            const int vy = GetSystemMetrics(SM_YVIRTUALSCREEN);
            const int vw = GetSystemMetrics(SM_CXVIRTUALSCREEN);
            const int vh = GetSystemMetrics(SM_CYVIRTUALSCREEN);
            if (vw <= 1 || vh <= 1) return 0;

            POINT origin{ 0, 0 };
            if (!ClientToScreen(hw, &origin)) return 0;

            const double sx = static_cast<double>(origin.x) + cx;
            const double sy = static_cast<double>(origin.y) + cy;

            const double nx = std::clamp(
                (sx - vx) * 65535.0 / (vw - 1), 0.0, 65535.0);
            const double ny = std::clamp(
                (sy - vy) * 65535.0 / (vh - 1), 0.0, 65535.0);

            send(MOUSEEVENTF_ABSOLUTE | MOUSEEVENTF_MOVE | MOUSEEVENTF_VIRTUALDESK,
                 static_cast<DWORD>(std::lround(nx)),
                 static_cast<DWORD>(std::lround(ny)));
            return 0;
        }

        int rbx_mousemoverel(lua_State* L) {
            const long dx = std::lround(luaL_checknumber(L, 1));
            const long dy = std::lround(luaL_checknumber(L, 2));

            if (active())
                send(MOUSEEVENTF_MOVE,
                     static_cast<DWORD>(dx), static_cast<DWORD>(dy));
            return 0;
        }

        int rbx_mousescroll(lua_State* L) {
            const long amount = std::clamp(
                std::lround(luaL_checknumber(L, 1)), -32768L, 32767L);

            if (amount && active())
                send(MOUSEEVENTF_WHEEL, 0, 0, static_cast<DWORD>(amount));
            return 0;
        }

        int rbx_keypress(lua_State* L) {
            const UINT vk = checkKey(L);
            if (active()) sendKey(vk, false);
            return 0;
        }

        int rbx_keyrelease(lua_State* L) {
            const UINT vk = checkKey(L);
            if (active()) sendKey(vk, true);
            return 0;
        }

        int rbx_keyclick(lua_State* L) {
            const UINT vk = checkKey(L);
            if (active()) {
                sendKey(vk, false);
                sendKey(vk, true);
            }
            return 0;
        }

    }

    void registerInput(lua_State* L) {
        RegisterFunction(L, rbx_isrbxactive,   "isrbxactive");
        RegisterFunction(L, rbx_isrbxactive,   "isgameactive");
        RegisterFunction(L, rbx_isrbxactive,   "iswindowactive");
        RegisterFunction(L, rbx_mouse1click,   "mouse1click");
        RegisterFunction(L, rbx_mouse1press,   "mouse1press");
        RegisterFunction(L, rbx_mouse1release, "mouse1release");
        RegisterFunction(L, rbx_mouse2click,   "mouse2click");
        RegisterFunction(L, rbx_mouse2press,   "mouse2press");
        RegisterFunction(L, rbx_mouse2release, "mouse2release");
        RegisterFunction(L, rbx_mousemoveabs,  "mousemoveabs");
        RegisterFunction(L, rbx_mousemoverel,  "mousemoverel");
        RegisterFunction(L, rbx_mousescroll,   "mousescroll");
        RegisterFunction(L, rbx_keypress,      "keypress");
        RegisterFunction(L, rbx_keyrelease,    "keyrelease");
        RegisterFunction(L, rbx_keyclick,      "keyclick");
        RegisterFunction(L, rbx_keyclick,      "keytap");

        lua_createtable(L, 0, 16);
        RegisterFunctionInTable(L, rbx_isrbxactive,   "isrbxactive");
        RegisterFunctionInTable(L, rbx_isrbxactive,   "isgameactive");
        RegisterFunctionInTable(L, rbx_isrbxactive,   "iswindowactive");
        RegisterFunctionInTable(L, rbx_mouse1click,   "mouse1click");
        RegisterFunctionInTable(L, rbx_mouse1press,   "mouse1press");
        RegisterFunctionInTable(L, rbx_mouse1release, "mouse1release");
        RegisterFunctionInTable(L, rbx_mouse2click,   "mouse2click");
        RegisterFunctionInTable(L, rbx_mouse2press,   "mouse2press");
        RegisterFunctionInTable(L, rbx_mouse2release, "mouse2release");
        RegisterFunctionInTable(L, rbx_mousemoveabs,  "mousemoveabs");
        RegisterFunctionInTable(L, rbx_mousemoverel,  "mousemoverel");
        RegisterFunctionInTable(L, rbx_mousescroll,   "mousescroll");
        RegisterFunctionInTable(L, rbx_keypress,      "keypress");
        RegisterFunctionInTable(L, rbx_keyrelease,    "keyrelease");
        RegisterFunctionInTable(L, rbx_keyclick,      "keyclick");
        RegisterFunctionInTable(L, rbx_keyclick,      "keytap");
        lua_setglobal(L, "input");
    }

}
