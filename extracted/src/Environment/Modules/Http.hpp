#pragma once

struct lua_State;

namespace vel::modules::http {

    int rbx_httpget(lua_State* L);
    int rbx_httppost(lua_State* L);
    int rbx_getobjects(lua_State* L);

    void registerHttp(lua_State* L);

}
