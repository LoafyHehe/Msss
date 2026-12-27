#pragma once

struct lua_State;

namespace vel::modules::filedialog {
    void registerFileDialog(lua_State* L);
}
