#pragma once

#include "../../Roblox/Luau/VM/include/lua.h"
#include "../../Roblox/Luau/VM/include/lualib.h"

namespace vel::modules::closure { void markOurs(lua_State* L, int idx); }

#define RegisterFunction(l, func, name) \
        lua_pushcclosure(l, func, nullptr, 0); \
        ::vel::modules::closure::markOurs(l, -1); \
        lua_setglobal(l, name)

#define RegisterFunctionInTable(l, func, name) \
        lua_pushcclosure(l, func, nullptr, 0); \
        lua_setfield(l, -2, name)
