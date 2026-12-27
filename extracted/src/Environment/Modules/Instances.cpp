#include "Instances.hpp"
#include "Register.hpp"

#include "../../Roblox/Classes/Instance.hpp"
#include "../../core/Utils.hpp"
#include "../../core/Log.hpp"
#include "../../core/ScopedGc.hpp"

#include "../../Roblox/Luau/VM/include/lua.h"
#include "../../Roblox/Luau/VM/include/lualib.h"

#include "../../Roblox/Luau/VM/src/lapi.h"
#include "../../Roblox/Luau/VM/src/lobject.h"
#include "../../Roblox/Luau/VM/src/lstate.h"
#include "../../Roblox/Luau/VM/src/ldo.h"
#include "../../Roblox/Luau/VM/src/lgc.h"
#include "../../Roblox/Luau/VM/src/lmem.h"

#include <Roblox/Update/Client/Offsets.h>
#include <Roblox/Update/Client/Addresses.h>
#include <Roblox/Update/Client/Definitions.h>

#include <cstdint>
#include <cstdio>
#include <unordered_set>
#include <vector>

#include <Windows.h>

namespace vel::modules::instances {

    namespace {

        enum class Filter { All, NilParented, Scripts };

        struct Kind {
            LuaTable*    mt  = nullptr;
            std::uint8_t tag = 0;
            int          len = 0;
        };

        struct WalkCtx {
            global_State*        g;
            std::vector<Udata*>  found;
        };

        bool safeRead(std::uintptr_t at, std::uintptr_t& out) noexcept {
            __try {
                out = *reinterpret_cast<const std::uintptr_t*>(at);
                return true;
            }
            __except (EXCEPTION_EXECUTE_HANDLER) {
                return false;
            }
        }

        constexpr std::int32_t kRunContextClient = 2;

        bool isClientRunContext(lua_State* L, std::uintptr_t instance) noexcept { // disabled temp
            int originalStack = lua_gettop(L);

            lua_pushstring(L, "RunContext");

            std::int32_t value = 0;
            bool result = vel::rbx::readEnumProperty(L, -1, instance, value) && value == kRunContextClient;

            lua_settop(L, originalStack);

            return result;
        }

        std::uintptr_t payloadOf(const Udata* u) noexcept {
            if (u->len < static_cast<int>(sizeof(void*)))
                return 0;

            const auto raw = *reinterpret_cast<const std::uintptr_t*>(u->data);
            if (!raw || (raw & 7u))
                return 0;

            return raw;
        }

        bool probeKind(lua_State* L, Kind& out) {
            lua_rawcheckstack(L, 1);
            lua_getglobal(L, "game");

            bool ok = false;

            if (lua_type(L, -1) == LUA_TUSERDATA) {
                const Udata* u = uvalue(luaA_toobject(L, -1));

                if (u->metatable.Get() && payloadOf(u)) {
                    out.mt  = u->metatable.Get();
                    out.tag = u->tag;
                    out.len = u->len;
                    ok = true;
                }
            }

            lua_pop(L, 1);
            return ok;
        }

        bool collect(void* ud, lua_Page*, GCObject* gco) {
            auto* c = static_cast<WalkCtx*>(ud);

            if (!gco || gco->gch.tt != LUA_TUSERDATA) return false;
            if (isdead(c->g, gco)) return false;

            c->found.push_back(gco2u(gco));
            return false;
        }

        int enumerate(lua_State* L, Filter filter) {
            Kind kind;
            const bool haveKind = probeKind(L, kind);

            lua_newtable(L);
            if (!haveKind) return 1;

            WalkCtx ctx{ L->global, {} };

            const vel::ScopedSetGCThreshold pauseGC{ L->global, SIZE_MAX };

            luaM_visitgco(L, &ctx, collect);

            std::unordered_set<std::uintptr_t> seen;
            seen.reserve(ctx.found.size());

            lua_rawcheckstack(L, 2);
            luaC_threadbarrier(L);

            int idx = 0;

            for (Udata* u : ctx.found) {
                if (u->tag != kind.tag || u->len != kind.len) continue;
                if (u->metatable.Get() != kind.mt)            continue;

                const auto ptr = payloadOf(u);
                if (!ptr) continue;

                const auto cn = vel::rbx::Instance(ptr).className();
                if (cn.empty()) continue;

                if (filter == Filter::Scripts) {
                    if (cn != "LocalScript" && cn != "ModuleScript" && cn != "Script")
                        continue;
                    if (cn == "Script" && !isClientRunContext(L, ptr))
                        continue;
                }
                else if (filter == Filter::NilParented) {
                    std::uintptr_t par = 0;
                    if (!safeRead(ptr + vel::rbx::offsets::Instance::Parent, par)) continue;
                    if (par != 0) continue;
                }

                if (!seen.insert(ptr).second) continue;

                setuvalue(L, L->top, u);
                incr_top(L);
                lua_rawseti(L, -2, ++idx);
            }

            return 1;
        }

        bool looksLikePtr(std::uintptr_t p) noexcept {
            return p >= 0x10000 && p < 0x7FFFFFFFFFFFull && (p & 7u) == 0;
        }

        // The client's own setGenericCallback (sub_1619A50) shows the shape:
        //
        //   member = *(int*)(descriptor + 0x80) + object - 0x1F0
        //   if (!object) member = *(int*)(descriptor + 0x80)   // absolute
        //   impl   = *(member + 0x38)                          // std::function
        //
        // The 0x1F0 is a subobject bias for that family's `object`; the async
        // setter (sub_D16B70) applies none, and other families use their own.
        // So rather than branching on a family flag, try each interpretation
        // and keep the one that actually resolves.
        //
        // Trying is safe because the walk has to terminate at a LiveLuaRef
        // whose +0x28 is a lua_State* belonging to OUR global_State. A wrong
        // interpretation does not survive that.
        bool resolveCallbackRef(std::uintptr_t instance, std::uintptr_t descriptor,
                                void* expectedGlobal, int& outRef) noexcept {
            namespace off = vel::rbx::offsets;

            __try {
                const auto raw = descriptor + off::CallbackDescriptor::CallbackMember;

                const std::int32_t memberOffset = *reinterpret_cast<std::int32_t*>(raw);

                if (memberOffset <= 0) return false;

                const auto member = static_cast<std::uintptr_t>(memberOffset);
                const auto bias   = off::CallbackDescriptor::AsyncMember;

                std::uintptr_t bases[3];
                int nbases = 0;

                bases[nbases++] = instance + member;
                if (member > bias) bases[nbases++] = instance + member - bias;
                bases[nbases++] = member;

                const std::uintptr_t captures[2] = {
                    off::StdFunction::AsyncCapture,
                    off::StdFunction::SyncCapture,
                };

                for (int i = 0; i < nbases; ++i) {
                    const auto impl = *reinterpret_cast<std::uintptr_t*>(
                        bases[i] + off::StdFunction::Impl);
                    if (!looksLikePtr(impl)) continue;

                    for (auto cap : captures) {
                        const auto inner = *reinterpret_cast<std::uintptr_t*>(impl + cap);
                        if (!looksLikePtr(inner)) continue;

                        const auto innerImpl = *reinterpret_cast<std::uintptr_t*>(
                            inner + off::StdFunction::Impl);
                        if (!looksLikePtr(innerImpl)) continue;

                        // the capture is either the LiveLuaRef directly, or a
                        // State holding one
                        std::uintptr_t lives[3];
                        int nlives = 0;

                        for (auto lc : captures) {
                            const auto c = *reinterpret_cast<std::uintptr_t*>(innerImpl + lc);
                            if (!looksLikePtr(c)) continue;

                            lives[nlives++] = c;
                            if (nlives < 3) {
                                const auto viaState = *reinterpret_cast<std::uintptr_t*>(
                                    c + off::StdFunction::SyncLiveRef);
                                if (looksLikePtr(viaState)) lives[nlives++] = viaState;
                            }
                            if (nlives >= 3) break;
                        }

                        for (int k = 0; k < nlives; ++k) {
                            auto* refState = *reinterpret_cast<lua_State**>(
                                lives[k] + off::LiveLuaRef::Thread);
                            if (!looksLikePtr(reinterpret_cast<std::uintptr_t>(refState)))
                                continue;
                            if (reinterpret_cast<void*>(refState->global) != expectedGlobal)
                                continue;

                            const auto ref = *reinterpret_cast<std::int32_t*>(
                                lives[k] + off::LiveLuaRef::ObjectRef);
                            if (ref <= 0) continue;

                            outRef = ref;
                            return true;
                        }
                    }
                }
                return false;
            }
            __except (EXCEPTION_EXECUTE_HANDLER) {
                return false;
            }
        }

    }

    int rbx_compareinstances(lua_State* L) {
        vel::utils::checkInstance(L, 1);
        vel::utils::checkInstance(L, 2);

        const auto a = *reinterpret_cast<std::uintptr_t*>(lua_touserdata(L, 1));
        const auto b = *reinterpret_cast<std::uintptr_t*>(lua_touserdata(L, 2));

        lua_pushboolean(L, a != 0 && a == b);
        return 1;
    }

    int rbx_cloneref(lua_State* L) {
        luaL_checktype(L, 1, LUA_TUSERDATA);

        vel::utils::checkInstance(L, 1);

        auto originalData = lua_touserdata(L, 1);
        uintptr_t userData = *(uintptr_t*)originalData;

        if (!userData) { lua_pushvalue(L, 1); return 1; }

        lua_rawcheckstack(L, 5);

        lua_pushlightuserdata(L, (void*)vel::rbx::client::addresses::InstanceBridgePush);
        lua_rawget(L, LUA_REGISTRYINDEX); // 1

        if (!lua_istable(L, -1)) {
            lua_pop(L, 1);
            lua_pushvalue(L, 1);
            return 1;
        }

        lua_pushlightuserdata(L, (void*)userData);
        lua_rawget(L, -2); // 2

        lua_pushlightuserdata(L, (void*)userData);
        lua_pushnil(L);
        lua_rawset(L, -4); // 2

        vel::rbx::client::definitions::InstanceBridgePush(L, originalData); // 3

        lua_pushlightuserdata(L, (void*)userData);
        lua_pushvalue(L, -3);
        lua_rawset(L, -5); // 3

        if (lua_getmetatable(L, 1))
            lua_setmetatable(L, -2);

        lua_remove(L, -2); // 2
        lua_remove(L, -2); // 1

        return 1;
    }

    int rbx_getinstances(lua_State* L) {
        return enumerate(L, Filter::All);
    }

    int rbx_getnilinstances(lua_State* L) {
        return enumerate(L, Filter::NilParented);
    }

    int rbx_getscripts(lua_State* L) {
        return enumerate(L, Filter::Scripts);
    }

    int rbx_firetouchinterest(lua_State* L) {
        luaL_checktype(L, 1, LUA_TUSERDATA);
        luaL_checktype(L, 2, LUA_TUSERDATA);
        luaL_checkany(L, 3);

        vel::utils::checkInstance(L, 1);
        vel::utils::checkInstance(L, 2);

        if (!lua_isnumber(L, 3) && !lua_isboolean(L, 3))
            luaL_error(L, "invalid argument #3 (%s expected, got %s)", "number or bool", luaL_typename(L, 3));

        int toggle = lua_isboolean(L, 3) ? lua_toboolean(L, 3) : lua_tonumber(L, 3);

        uintptr_t instance1 = *reinterpret_cast<uintptr_t*>(lua_touserdata(L, 1));
        uintptr_t instance2 = *reinterpret_cast<uintptr_t*>(lua_touserdata(L, 2));

        uintptr_t primitive1 = *reinterpret_cast<uintptr_t*>(instance1 + vel::rbx::offsets::BasePart::Primitive);
        uintptr_t primitive2 = *reinterpret_cast<uintptr_t*>(instance2 + vel::rbx::offsets::BasePart::Primitive);

        uintptr_t world = *reinterpret_cast<uintptr_t*>(primitive1 + vel::rbx::offsets::Primitive::World);

        vel::rbx::client::definitions::RbxReportTouchEvent(world, primitive1, primitive2, toggle, true);
        return 0;
    };

    int rbx_getcallbackvalue(lua_State* L) {
        luaL_checktype(L, 1, LUA_TUSERDATA);
        luaL_checktype(L, 2, LUA_TSTRING);

        vel::utils::checkInstance(L, 1);

        const auto instance = *reinterpret_cast<std::uintptr_t*>(lua_touserdata(L, 1));
        const char* member  = lua_tostring(L, 2);

        if (!instance) { lua_pushnil(L); return 1; }

        std::uintptr_t classDesc = 0;
        if (!vel::utils::readPtr(instance + vel::rbx::offsets::Instance::ClassDescriptor, classDesc)
            || !classDesc) {
            lua_pushnil(L);
            return 1;
        }

        const auto entry = vel::rbx::findDescriptorEntry(L, 2, classDesc);
        if (!entry) { lua_pushnil(L); return 1; }

        std::uintptr_t descriptor = 0;
        if (!vel::utils::readPtr(entry, descriptor) || !descriptor) {
            lua_pushnil(L);
            return 1;
        }

        std::uintptr_t kind = 0;
        if (!vel::utils::readPtr(entry + vel::rbx::offsets::DescriptorEntry::Kind, kind)) {
            lua_pushnil(L);
            return 1;
        }

        if (static_cast<std::int32_t>(kind & 0xFFFFFFFFu) != 4) {
            const auto cls = vel::rbx::Instance(instance).className();

            char msg[256];
            std::snprintf(msg, sizeof(msg), "%.*s.%s is not a callback",
                static_cast<int>(cls.size()), cls.data(), member);

            luaL_argerrorL(L, 2, msg);
        }

        int ref = 0;
        if (!resolveCallbackRef(instance, descriptor,
                                reinterpret_cast<void*>(L->global), ref)) {
            lua_pushnil(L);
            return 1;
        }

        lua_rawcheckstack(L, 1);
        lua_getref(L, ref);

        if (!lua_isfunction(L, -1)) {
            lua_pop(L, 1);
            lua_pushnil(L);
        }
        return 1;
    }


    int rbx_gethui(lua_State* L) {
        lua_getglobal(L, "game");

        lua_getfield(L, -1, "GetService");
        lua_pushvalue(L, -2);
        lua_pushstring(L, "CoreGui");
        lua_call(L, 2, 1);

        lua_getfield(L, -1, "RobloxGui");

        lua_remove(L, -2);
        lua_remove(L, -2);
        return 1;
    }

    void registerInstances(lua_State* L) {
        RegisterFunction(L, rbx_getinstances,    "getinstances");
        RegisterFunction(L, rbx_getnilinstances, "getnilinstances");
        RegisterFunction(L, rbx_getscripts,      "getscripts");

        RegisterFunction(L, rbx_compareinstances, "compareinstances");

        RegisterFunction(L, rbx_firetouchinterest, "firetouchinterest");

        RegisterFunction(L, rbx_getcallbackvalue, "getcallbackvalue");
        RegisterFunction(L, rbx_getcallbackvalue, "getcallbackmember");

        RegisterFunction(L, rbx_cloneref, "cloneref");
        RegisterFunction(L, rbx_cloneref, "clonereference");

        RegisterFunction(L, rbx_gethui, "gethui");
        RegisterFunction(L, rbx_gethui, "get_hidden_gui");

    }

}
