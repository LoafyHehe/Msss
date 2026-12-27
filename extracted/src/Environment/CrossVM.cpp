#include "CrossVM.hpp"

#include "../core/Utils.hpp"

#include "../Roblox/Luau/VM/include/lua.h"
#include "../Roblox/Luau/VM/include/lualib.h"

#include "../Roblox/Luau/VM/src/lapi.h"
#include "../Roblox/Luau/VM/src/lobject.h"
#include "../Roblox/Luau/VM/src/lstate.h"

#include <Roblox/Update/Client/Definitions.h>
#include <Roblox/Update/Client/UDataTags.h>

#include <string>

namespace vel::crossvm {

    namespace {

        int absIndex(lua_State* L, int idx) {
            return idx < 0 ? lua_gettop(L) + idx + 1 : idx;
        }

        void marshalValue(lua_State* src, int srcIdx, lua_State* dst,
                          std::unordered_map<const void*, int>& seen);

        void marshalTable(lua_State* src, int srcIdx, lua_State* dst,
                          std::unordered_map<const void*, int>& seen) {
            const int absSrc = absIndex(src, srcIdx);

            // A source table already marshalled in this batch resolves to the
            // same destination twin, so cycles terminate and `t.a == t.b`
            // still holds on the far side.
            const void* srcPtr = lua_topointer(src, absSrc);
            if (srcPtr) {
                const auto it = seen.find(srcPtr);
                if (it != seen.end()) {
                    lua_getref(dst, it->second);
                    return;
                }
            }

            lua_newtable(dst);
            const int dstAbs = lua_gettop(dst);

            if (srcPtr) {
                lua_pushvalue(dst, dstAbs);
                seen[srcPtr] = lua_ref(dst, -1);
                lua_pop(dst, 1);
            }

            lua_pushnil(src);
            while (lua_next(src, absSrc) != 0) {
                marshalValue(src, -2, dst, seen);
                marshalValue(src, -1, dst, seen);
                lua_rawset(dst, dstAbs);
                lua_pop(src, 1);
            }
        }

        void marshalValue(lua_State* src, int srcIdx, lua_State* dst,
                          std::unordered_map<const void*, int>& seen) {
            switch (lua_type(src, srcIdx)) {
            case LUA_TNIL:
                lua_pushnil(dst);
                break;

            case LUA_TBOOLEAN:
                lua_pushboolean(dst, lua_toboolean(src, srcIdx));
                break;

            case LUA_TNUMBER:
                lua_pushnumber(dst, lua_tonumber(src, srcIdx));
                break;

            case LUA_TVECTOR: {
                const float* v = lua_tovector(src, srcIdx);
                if (v) lua_pushvector(dst, v[0], v[1], v[2]);
                else   lua_pushnil(dst);
                break;
            }

            case LUA_TSTRING: {
                std::size_t len = 0;
                const char* s = lua_tolstring(src, srcIdx, &len);
                lua_pushlstring(dst, s ? s : "", s ? len : 0);
                break;
            }

            case LUA_TUSERDATA:
                // The userdata block IS the {Instance*, control} shared_ptr the
                // bridge expects. Passing the raw Instance* instead makes the
                // client dereference into its vtable and crash.
                if (vel::utils::isInstance(src, srcIdx)) {
                    if (void* ud = lua_touserdata(src, srcIdx))
                        vel::rbx::client::definitions::InstanceBridgePush(dst, ud);
                    else
                        lua_pushnil(dst);
                }
                else {
                    lua_pushnil(dst);
                }
                break;

            case LUA_TTABLE:
                marshalTable(src, srcIdx, dst, seen);
                break;

            case LUA_TFUNCTION: {
                // A C closure is just code plus upvalues, so it can be rebuilt
                // on the destination around the same fn pointer. A Lua closure
                // cannot — its Proto tree lives on the source VM's GC.
                const int absSrc = absIndex(src, srcIdx);
                Closure* cl = clvalue(luaA_toobject(src, absSrc));
                if (!cl || !cl->isC) { lua_pushnil(dst); break; }

                const int nups = cl->nupvalues;
                for (int i = 0; i < nups; ++i) {
                    lua_getupvalue(src, absSrc, i + 1);
                    marshalValue(src, -1, dst, seen);
                    lua_pop(src, 1);
                }

                lua_pushcclosure(dst, cl->c.f, nullptr, nups);
                break;
            }

            default:
                lua_pushnil(dst);
                break;
            }
        }

    }

    ArgBatch::~ArgBatch() {
        for (const auto& [ptr, ref] : seen_) lua_unref(dst_, ref);
    }

    void ArgBatch::push(lua_State* src, int srcIdx) {
        marshalValue(src, srcIdx, dst_, seen_);
    }

}
