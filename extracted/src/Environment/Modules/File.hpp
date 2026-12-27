#pragma once

struct lua_State;

namespace vel::modules::file {

    void initFilesystem();
    void registerFile(lua_State* L);

}
