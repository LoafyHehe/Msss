#include "Scripting.hpp"
#include "Register.hpp"
#include "Closure.hpp"

#include "../../Execution/Execution.hpp"
#include "../../Execution/Yielder.hpp"
#include "../../core/Utils.hpp"
#include "../../core/ScopedGc.hpp"
#include "../../core/Log.hpp"

#include "../../Roblox/Luau/VM/include/lua.h"
#include "../../Roblox/Luau/VM/include/lualib.h"

#include "../../Roblox/Luau/VM/src/lapi.h"
#include "../../Roblox/Luau/VM/src/lobject.h"
#include "../../Roblox/Luau/VM/src/lstate.h"
#include "../../Roblox/Luau/VM/src/ldo.h"
#include "../../Roblox/Luau/VM/src/lgc.h"
#include "../../Roblox/Luau/VM/src/lmem.h"
#include "../../Roblox/Luau/VM/src/ltable.h"

#include "../../Roblox/Classes/Instance.hpp"
#include "../../Roblox/Luau/Decompiler/decompile.h"

#include <Roblox/Update/Client/Offsets.h>
#include <Roblox/Update/Client/Addresses.h>
#include <Roblox/Update/Client/Definitions.h>
#include <Roblox/Update/Client/Structs.h>

#include <zstd/zstd.h>

#include <cstring>
#include <memory>
#include <ctime>
#include <exception>
#include <string>
#include <utility>
#include <vector>

namespace vel::modules::scripting {

    int rbx_getgc(lua_State* L) {
        const bool includeTables = luaL_optboolean(L, 1, false);

        lua_createtable(L, 0, 0);

        struct Ctx {
            lua_State* L;
            int        index;
            bool       includeTables;
        } ctx{ L, 1, includeTables };

        const vel::ScopedSetGCThreshold pauseGC{ L->global, SIZE_MAX };

        luaC_threadbarrier(L);

        auto visitor = [](void* ud, lua_Page*, GCObject* gco) -> bool {
            auto* c = static_cast<Ctx*>(ud);
            lua_State* T = c->L;

            if (!gco) return false;
            if (isdead(T->global, gco)) return false;

            const uint8_t tt = gco->gch.tt;

            lua_rawcheckstack(T, 1);

            switch (tt) {
            case LUA_TFUNCTION: setclvalue(T, T->top, gco2cl(gco)); break;
            case LUA_TUSERDATA: setuvalue(T, T->top, gco2u(gco)); break;
            case LUA_TTHREAD:   setthvalue(T, T->top, gco2th(gco)); break;
            case LUA_TBUFFER:   setbufvalue(T, T->top, gco2buf(gco)); break;
            case LUA_TTABLE:
                if (!c->includeTables) return false;
                sethvalue(T, T->top, gco2h(gco));
                break;
            default:
                return false;
            }

            incr_top(T);
            lua_rawseti(T, -2, c->index++);
            return false;
            };

        luaM_visitgco(L, &ctx, visitor);

        return 1;
    }

    namespace {

        constexpr std::size_t kMaxBytecodeBytes = 64u * 1024u * 1024u;
        constexpr std::size_t kMaxLoadedModules = 1u << 16;

        bool sehReadPtr(std::uintptr_t at, std::uintptr_t& out) noexcept {
            __try { out = *reinterpret_cast<const std::uintptr_t*>(at); return true; }
            __except (EXCEPTION_EXECUTE_HANDLER) { out = 0; return false; }
        }

        bool sehReadI32(std::uintptr_t at, std::int32_t& out) noexcept {
            __try { out = *reinterpret_cast<const std::int32_t*>(at); return true; }
            __except (EXCEPTION_EXECUTE_HANDLER) { out = 0; return false; }
        }

        bool sehReadU8(std::uintptr_t at, std::uint8_t& out) noexcept {
            __try { out = *reinterpret_cast<const std::uint8_t*>(at); return true; }
            __except (EXCEPTION_EXECUTE_HANDLER) { out = 0; return false; }
        }

        bool sehWritePtr(std::uintptr_t* at, std::uintptr_t v) noexcept {
            __try { *at = v; return true; }
            __except (EXCEPTION_EXECUTE_HANDLER) { return false; }
        }

        bool sehCopy(void* dst, const void* src, std::size_t n) noexcept {
            __try { std::memcpy(dst, src, n); return true; }
            __except (EXCEPTION_EXECUTE_HANDLER) { return false; }
        }

        bool sameValue(const TValue* a, const TValue* b) {
            if (ttype(a) != ttype(b)) return false;

            if (ttisnumber(a)) {
                const double x = nvalue(a);
                const double y = nvalue(b);
                if (x != x || y != y) return x != x && y != y;
                return x == y;
            }

            return luaO_rawequalObj(a, b) != 0;
        }

        const char* closureName(Closure* cl) {
            if (cl->isC)
                return cl->c.debugname ? getstr(cl->c.debugname) : nullptr;

            TString* dn = cl->l.p->debugname.Get();
            return dn ? getstr(dn) : nullptr;
        }

        const TValue* upvalueAt(Closure* cl, int i) {
            if (cl->isC) return &cl->c.upvals[i];
            const TValue* r = &cl->l.uprefs[i];
            return ttisupval(r) ? upvalue(r)->v : r;
        }

        int upvalueCount(Closure* cl) {
            return cl->isC ? cl->nupvalues : cl->l.p->nups;
        }

        struct GcFilter {
            bool wantFunction = false;

            bool                hasName = false;
            std::string         name;
            bool                ignoreExecutor = true;
            std::string         hash;
            LuaTable*           env = nullptr;
            std::vector<TValue> constants;
            std::vector<TValue> upvalues;

            std::vector<TValue>                    keys;
            std::vector<TValue>                    values;
            std::vector<std::pair<TValue, TValue>> pairs;
            bool                                   hasMetatable = false;
            LuaTable*                              metatable = nullptr;
        };

        void collectValues(lua_State* L, int opts, const char* field,
                           std::vector<TValue>& out) {
            lua_getfield(L, opts, field);
            if (lua_istable(L, -1)) {
                lua_pushnil(L);
                while (lua_next(L, -2)) {
                    out.push_back(*luaA_toobject(L, -1));
                    lua_pop(L, 1);
                }
            }
            lua_pop(L, 1);
        }

        void collectPairs(lua_State* L, int opts, const char* field,
                          std::vector<std::pair<TValue, TValue>>& out) {
            lua_getfield(L, opts, field);
            if (lua_istable(L, -1)) {
                lua_pushnil(L);
                while (lua_next(L, -2)) {
                    out.emplace_back(*luaA_toobject(L, -2), *luaA_toobject(L, -1));
                    lua_pop(L, 1);
                }
            }
            lua_pop(L, 1);
        }

        LuaTable* optionalTable(lua_State* L, int opts, const char* field, bool& present) {
            present = false;
            lua_getfield(L, opts, field);
            LuaTable* t = lua_istable(L, -1) ? hvalue(luaA_toobject(L, -1)) : nullptr;
            present = t != nullptr;
            lua_pop(L, 1);
            return t;
        }

        bool matchesFunction(Closure* cl, const GcFilter& f) {
            if (f.env && cl->env != f.env) return false;

            const bool needsProto = !f.constants.empty() || !f.hash.empty();
            if (needsProto && cl->isC) return false;
            if (!f.upvalues.empty() && upvalueCount(cl) == 0) return false;

            if (f.ignoreExecutor && vel::modules::closure::isOurClosure(cl)) return false;

            if (f.hasName) {
                const char* n = closureName(cl);
                if (!n || f.name != n) return false;
            }

            if (!f.constants.empty()) {
                const Proto* p = cl->l.p;
                for (const TValue& want : f.constants) {
                    bool found = false;
                    for (int i = 0; i < p->sizek && !found; ++i)
                        found = sameValue(&p->k[i], &want);
                    if (!found) return false;
                }
            }

            if (!f.upvalues.empty()) {
                const int n = upvalueCount(cl);
                for (const TValue& want : f.upvalues) {
                    bool found = false;
                    for (int i = 0; i < n && !found; ++i)
                        found = sameValue(upvalueAt(cl, i), &want);
                    if (!found) return false;
                }
            }

            if (!f.hash.empty()) {
                const auto bytes = vel::utils::getProtoBytes(cl->l.p);
                if (bytes.empty()) return false;
                if (vel::utils::sha384Hex(bytes.data(), bytes.size()) != f.hash)
                    return false;
            }

            return true;
        }

        bool tableHasValue(LuaTable* t, const TValue& want) {
            for (int i = 0; i < t->sizearray; ++i)
                if (sameValue(&t->array[i], &want)) return true;

            const int nodes = t->node ? (1 << t->lsizenode) : 0;
            for (int i = 0; i < nodes; ++i) {
                const LuaNode* nd = &t->node[i];
                if (ttisnil(&nd->val)) continue;
                if (sameValue(&nd->val, &want)) return true;
            }
            return false;
        }

        bool matchesTable(LuaTable* t, const GcFilter& f) {
            if (f.hasMetatable && t->metatable != f.metatable) return false;

            for (const TValue& k : f.keys)
                if (luaH_get(t, &k) == luaO_nilobject) return false;

            for (const auto& kv : f.pairs) {
                const TValue* got = luaH_get(t, &kv.first);
                if (got == luaO_nilobject) return false;
                if (!sameValue(got, &kv.second)) return false;
            }

            for (const TValue& v : f.values)
                if (!tableHasValue(t, v)) return false;

            return true;
        }

        struct FilterCtx {
            lua_State*      L;
            const GcFilter* f;
            int             resultIdx;
            int             index;
            bool            returnOne;
            bool            done;
        };

        bool filterVisitor(void* ud, lua_Page*, GCObject* gco) {
            auto* c = static_cast<FilterCtx*>(ud);
            if (c->done || !gco) return false;

            lua_State* T = c->L;
            if (isdead(T->global, gco)) return false;

            const uint8_t tt = gco->gch.tt;
            if (c->f->wantFunction) {
                if (tt != LUA_TFUNCTION) return false;
                if (!matchesFunction(gco2cl(gco), *c->f)) return false;
            }
            else {
                if (tt != LUA_TTABLE) return false;
                if (!matchesTable(gco2h(gco), *c->f)) return false;
            }

            lua_rawcheckstack(T, 1);
            if (c->f->wantFunction) {
                setclvalue(T, T->top, gco2cl(gco));
            }
            else {
                sethvalue(T, T->top, gco2h(gco));
            }
            incr_top(T);

            if (c->returnOne) c->done = true;
            else              lua_rawseti(T, c->resultIdx, c->index++);

            return false;
        }

    }

    int rbx_filtergc(lua_State* L) {
        const char* kind = luaL_checkstring(L, 1);
        luaL_checktype(L, 2, LUA_TTABLE);
        const bool returnOne = luaL_optboolean(L, 3, false);

        GcFilter f;
        if (std::strcmp(kind, "function") == 0) {
            f.wantFunction = true;
        }
        else if (std::strcmp(kind, "table") != 0) {
            luaL_argerror(L, 1, "'function' and 'table' are the only filter types");
        }

        if (f.wantFunction) {
            lua_getfield(L, 2, "Name");
            if (lua_isstring(L, -1)) { f.name = lua_tostring(L, -1); f.hasName = true; }
            lua_pop(L, 1);

            lua_getfield(L, 2, "IgnoreExecutor");
            if (!lua_isnil(L, -1)) f.ignoreExecutor = lua_toboolean(L, -1) != 0;
            lua_pop(L, 1);

            lua_getfield(L, 2, "Hash");
            if (lua_isstring(L, -1)) f.hash = lua_tostring(L, -1);
            lua_pop(L, 1);

            bool hasEnv = false;
            f.env = optionalTable(L, 2, "Environment", hasEnv);

            collectValues(L, 2, "Constants", f.constants);
            collectValues(L, 2, "Upvalues", f.upvalues);
        }
        else {
            collectValues(L, 2, "Keys", f.keys);
            collectValues(L, 2, "Values", f.values);
            collectPairs(L, 2, "KeyValuePairs", f.pairs);
            f.metatable = optionalTable(L, 2, "Metatable", f.hasMetatable);
        }

        int resultIdx = 0;
        if (!returnOne) {
            lua_createtable(L, 0, 0);
            resultIdx = lua_gettop(L);
        }

        FilterCtx ctx{ L, &f, resultIdx, 1, returnOne, false };

        {
            const vel::ScopedSetGCThreshold pauseGC{ L->global, SIZE_MAX };
            luaC_threadbarrier(L);
            luaM_visitgco(L, &ctx, filterVisitor);
        }

        if (returnOne && !ctx.done) lua_pushnil(L);
        return 1;
    }

    std::string decompressBytecode(const char* data, std::size_t size) {
        static constexpr char kMagic[4] = { 'R', 'S', 'B', '1' };

        if (!data || size < 8) return {};

        std::string input(data, size);

        std::uint8_t key[4];
        std::memcpy(key, input.data(), sizeof(key));

        for (std::size_t i = 0; i < 4; ++i) {
            key[i] ^= static_cast<std::uint8_t>(kMagic[i]);
            key[i] -= static_cast<std::uint8_t>(i * 41);
        }

        for (std::size_t i = 0; i < input.size(); ++i)
            input[i] ^= static_cast<char>(key[i % 4] + i * 41);

        std::uint32_t dataSize = 0;
        std::memcpy(&dataSize, input.data() + 4, sizeof(dataSize));

        if (!dataSize) return {};

        std::string out(dataSize, '\0');

        const std::size_t got = ZSTD_decompress(
            out.data(), dataSize, input.data() + 8, input.size() - 8);

        if (ZSTD_isError(got)) return {};

        out.resize(got);
        return out;
    }

    std::uintptr_t scriptFromArg(lua_State* L, int idx) {
        vel::utils::checkInstance(L, idx);

        void* ud = lua_touserdata(L, idx);
        if (!ud) return 0;

        return *reinterpret_cast<std::uintptr_t*>(ud);
    }

    int loadStringOnto(lua_State* L,
                       const char* src, std::size_t srcLen,
                       const char* chunkName) {
        if (!vel::modules::closure::isOurThread(L)) {
            lua_pushnil(L);
            lua_pushstring(L, "loadstring is not available from this thread");
            return 2;
        }

        std::string bytecode;
        try {
            bytecode = vel::execution::compileSource(std::string(src, srcLen));
        }
        catch (const std::exception& e) {
            lua_pushnil(L);
            lua_pushstring(L, e.what());
            return 2;
        }
        catch (...) {
            lua_pushnil(L);
            lua_pushstring(L, "compile threw");
            return 2;
        }

        if (bytecode.empty()) {
            lua_pushnil(L);
            lua_pushstring(L, "compile failed");
            return 2;
        }

        if (bytecode.front() == '\0') {
            lua_pushnil(L);
            if (bytecode.size() > 1)
                lua_pushlstring(L, bytecode.data() + 1, bytecode.size() - 1);
            else
                lua_pushstring(L, "compile failed");
            return 2;
        }

        const int status = luau_load(L, chunkName,
            bytecode.data(), bytecode.size(), 0);
        if (status != 0) {
            lua_pushnil(L);
            lua_insert(L, -2);
            return 2;
        }

        vel::execution::elevateTopClosure(L);
        return 1;
    }

    int rbx_loadstring(lua_State* L) {
        luaL_checktype(L, 1, LUA_TSTRING);

        std::size_t srcLen = 0;
        const char* src = luaL_checklstring(L, 1, &srcLen);

        std::string chunkName;
        if (lua_type(L, 2) == LUA_TSTRING) {
            std::size_t n = 0;
            const char* c = luaL_checklstring(L, 2, &n);
            chunkName.assign(c, n);
        }
        else {
            chunkName = "@" + vel::utils::randomString(8);
        }

        return loadStringOnto(L, src, srcLen, chunkName.c_str());
    }

    int rbx_getloadedmodules_func(lua_State* L) {
        const bool excludeRBX = luaL_optboolean(L, 1, true);

        lua_newtable(L);

        const auto sc = L->userdata->Shared->scriptContext;
        if (!sc) return 1;

        auto* modules = reinterpret_cast<vel::rbx::typedefs::LoadedModulesList_t*>(
            sc + vel::rbx::offsets::ScriptContext::LoadedModules);

        vel::rbx::Instance coreGui;
        vel::rbx::Instance corePackages;

        if (excludeRBX) {
            const auto dm = vel::rbx::Instance(sc).parent();
            coreGui      = dm.findFirstChildOfClass("CoreGui");
            corePackages = dm.findFirstChild("CorePackages");
        }

        int idx = 0;

        const vel::ScopedSetGCThreshold pauseGC{ L->global, SIZE_MAX };

        std::size_t seen = 0;

        for (auto i = modules->begin(); i != modules->end(); ++i) {
            if (++seen > kMaxLoadedModules) break;
            if (i->expired()) continue;

            const auto modLock = i->lock();
            if (!modLock) continue;

            const vel::rbx::Instance mod(reinterpret_cast<std::uintptr_t>(modLock.get()));
            if (!mod.raw()) continue;

            if (excludeRBX && (mod.isDescendantOf(coreGui) || mod.isDescendantOf(corePackages)))
                continue;

            lua_rawcheckstack(L, 8);

            const int top = lua_gettop(L);

            if (!vel::rbx::client::definitions::PushInstance(L, modLock)) {
                lua_settop(L, top);
                continue;
            }

            if (lua_gettop(L) != top + 1 || lua_type(L, -1) != LUA_TUSERDATA) {
                lua_settop(L, top);
                continue;
            }

            lua_rawseti(L, -2, ++idx);
        }

        return 1;
    }

    std::string scriptBytecodeRaw(lua_State* L, int idx) {
        const auto scriptPtr = scriptFromArg(L, idx);
        if (!scriptPtr) return {};

        const vel::rbx::Instance script(scriptPtr);
        const auto cn = script.className();

        std::uintptr_t containerOff = 0;

        if (cn == "LocalScript" || cn == "Script")
            containerOff = vel::rbx::offsets::LocalScript::EmbeddedSourceProtectedString;
        else if (cn == "ModuleScript")
            containerOff = vel::rbx::offsets::ModuleScript::ProtectedSource;
        else
            luaL_argerror(L, idx, "expected a LocalScript, ModuleScript or Script");

        std::uintptr_t container = 0;
        if (!sehReadPtr(scriptPtr + containerOff, container) || !container) return {};

        std::uintptr_t data = 0;
        std::uintptr_t size = 0;
        if (!sehReadPtr(container + vel::rbx::offsets::ProtectedSource::Bytecode, data))
            return {};
        if (!sehReadPtr(container + vel::rbx::offsets::ProtectedSource::BytecodeSize, size))
            return {};

        if (!data || !size || size > kMaxBytecodeBytes) return {};

        std::string out;
        out.resize(size);

        if (!sehCopy(out.data(), reinterpret_cast<const void*>(data), size)) return {};

        return out;
    }

    std::string scriptBytecode(lua_State* L, int idx) {
        const auto raw = scriptBytecodeRaw(L, idx);
        if (raw.empty()) return {};

        return decompressBytecode(raw.data(), raw.size());
    }

    int rbx_getscriptbytecode(lua_State* L) {
        lua_rawcheckstack(L, 1);

        const auto bc = scriptBytecode(L, 1);
        if (bc.empty()) { lua_pushnil(L); return 1; }

        lua_pushlstring(L, bc.data(), bc.size());
        return 1;
    }

    int rbx_decompile(lua_State* L) {
        lua_rawcheckstack(L, 1);

        const auto bc = scriptBytecode(L, 1);
        if (bc.empty())
            luaL_error(L, "Bytecode was empty");

        return vel::yield::halt(L, [bc]() -> vel::yield::ResumeFn {
            auto source = std::make_shared<std::string>(
                luaudec::decompileBlob(bc.data(), bc.size()));

            return [source](lua_State* L) -> int {
                lua_pushlstring(L, source->data(), source->size());
                return 1;
            };
        });
    }

    int rbx_getscriptclosure(lua_State* L) {
        lua_rawcheckstack(L, 3);

        std::string raw = scriptBytecodeRaw(L, 1);
        if (raw.empty()) { lua_pushnil(L); return 1; }

        lua_State* co = lua_newthread(L);
        if (!co) { lua_pushnil(L); return 1; }

        luaL_sandboxthread(co);
        if (co->gt) co->gt->safeenv = false;

        vel::execution::ElevateThreadIdentity(co, 8);

        lua_pushvalue(L, 1);
        lua_xmove(L, co, 1);
        lua_setglobal(co, "script");

        //std::uintptr_t ldrKey = 0;
        //std::uintptr_t* ldrSlot = nullptr;

        //if (sehReadPtr(vel::rbx::client::addresses::GameLdrPerformanceCheck, ldrKey) && ldrKey) {
        //    ldrSlot = reinterpret_cast<std::uintptr_t*>(
        //        vel::rbx::client::definitions::RSL_TLS_Slot_get(ldrKey));
        //}

        //if (ldrSlot) sehWritePtr(ldrSlot, static_cast<std::uintptr_t>(std::time(nullptr)));

        const int status = vel::rbx::client::definitions::RbxLuauLoad(co, &raw, "", 0);

        //if (ldrSlot) sehWritePtr(ldrSlot, 0);

        if (status != 0) {
            lua_pop(L, 1);
            lua_pushnil(L);
            return 1;
        }

        Closure* cl = clvalue(luaA_toobject(co, -1));
        if (cl && !cl->isC)
            vel::execution::SetProtoCapabilities(cl->l.p, &vel::execution::MaxCapabilities);

        lua_xmove(co, L, 1);
        lua_remove(L, -2);
        return 1;
    }

    int rbx_getscripthash(lua_State* L) {
        lua_rawcheckstack(L, 1);

        const auto bc = scriptBytecode(L, 1);
        if (bc.empty()) { lua_pushnil(L); return 1; }

        const auto hex = vel::utils::sha384Hex(bc.data(), bc.size());
        lua_pushlstring(L, hex.data(), hex.size());
        return 1;
    }

    namespace {

        // Script -> thread, resolved by searching the VM's own threads rather
        // than walking Script->threadNode->LiveLuaRef. That chain no longer
        // reaches a lua_State on this build (0 hits across ~11k offset
        // combinations, on all 13 running scripts), whereas every thread still
        // carries a `source` weak_ptr back to its Script — which is exactly how
        // getrunningscripts finds them. No offset to maintain.
        lua_State* scriptThread(std::uintptr_t script, lua_State* L) {
            struct Ctx {
                std::uintptr_t script;
                lua_State*     host;
                lua_State*     found;
            } ctx{ script, L, nullptr };

            const vel::ScopedSetGCThreshold pauseGC{ L->global, SIZE_MAX };
            luaC_threadbarrier(L);

            auto visitor = [](void* ud, lua_Page*, GCObject* gco) -> bool {
                auto* c = static_cast<Ctx*>(ud);
                if (c->found || !gco) return false;
                if (gco->gch.tt != LUA_TTHREAD) return false;
                if (isdead(c->host->global, gco)) return false;

                lua_State* T = gco2th(gco);
                if (!T->userdata) return false;

                if (T->userdata->source.expired()) return false;

                const auto locked = T->userdata->source.lock();
                if (reinterpret_cast<std::uintptr_t>(locked.get()) != c->script)
                    return false;

                c->found = T;
                return false;
            };

            luaM_visitgco(L, &ctx, visitor);
            return ctx.found;
        }

        bool readModuleResult(std::uintptr_t state, lua_State*& outL,
                              std::int32_t& outRef) noexcept {
            namespace S = vel::rbx::client::structs;

            std::uint8_t status = 0;
            if (!sehReadU8(state + offsetof(S::RbxModuleVMState, status), status)) return false;
            if (status != 3) return false;

            std::uintptr_t vm = 0;
            if (!sehReadPtr(state + offsetof(S::RbxModuleVMState, vm), vm)) return false;
            if (!sehReadI32(state + offsetof(S::RbxModuleVMState, resultRef), outRef)) return false;

            outL = reinterpret_cast<lua_State*>(vm);
            return true;
        }

    }

    int rbx_getmenv(lua_State* L) {
        const auto module = scriptFromArg(L, 1);
        if (!module) { lua_pushnil(L); return 1; }

        const auto cn = vel::rbx::Instance(module).className();
        if (cn != "ModuleScript")
            luaL_argerror(L, 1, "expected a ModuleScript");

        const auto perVMState = vel::rbx::client::definitions::RBXModuleScriptVMState(
            module, L->global->mainthread);
        if (!perVMState) { lua_pushnil(L); return 1; }

        lua_State*   resultL   = nullptr;
        std::int32_t resultRef = -1;
        if (!readModuleResult(perVMState, resultL, resultRef)
            || !resultL || resultRef < 0 || resultL->global != L->global) {
            lua_pushnil(L);
            return 1;
        }

        lua_rawcheckstack(resultL, 4);
        const int savedTop = lua_gettop(resultL);
        lua_rawgeti(resultL, LUA_REGISTRYINDEX, resultRef);

        const int retType = lua_type(resultL, -1);
        bool pushedEnv = false;

        if (retType == LUA_TFUNCTION) {
            lua_getfenv(resultL, -1);
            pushedEnv = lua_type(resultL, -1) == LUA_TTABLE;
            if (!pushedEnv) lua_pop(resultL, 1);
        }
        else if (retType == LUA_TTABLE) {
            lua_pushnil(resultL);
            while (lua_next(resultL, -2) != 0) {
                if (lua_type(resultL, -1) == LUA_TFUNCTION) {
                    lua_getfenv(resultL, -1);
                    if (lua_type(resultL, -1) == LUA_TTABLE) {
                        lua_replace(resultL, -3);
                        lua_pop(resultL, 1);
                        pushedEnv = true;
                        break;
                    }
                    lua_pop(resultL, 1);
                }
                lua_pop(resultL, 1);
            }
        }

        if (pushedEnv) {
            lua_xmove(resultL, L, 1);
            lua_settop(resultL, savedTop);
            return 1;
        }

        lua_settop(resultL, savedTop);
        lua_pushnil(L);
        return 1;
    }

    int rbx_getsenv(lua_State* L) {
        const auto script = scriptFromArg(L, 1);
        if (!script) { lua_pushnil(L); return 1; }

        const auto cn = vel::rbx::Instance(script).className();
        if (cn != "LocalScript" && cn != "ModuleScript" && cn != "Script")
            luaL_argerror(L, 1, "expected a LocalScript, ModuleScript or Script");

        if (cn == "ModuleScript")
            return rbx_getmenv(L);

        auto* th = scriptThread(script, L);
        if (!th) { lua_pushnil(L); return 1; }

        lua_rawcheckstack(th, 1);
        lua_rawcheckstack(L, 1);

        lua_pushvalue(th, LUA_GLOBALSINDEX);
        lua_xmove(th, L, 1);
        return 1;
    }

    int rbx_getcallingscript(lua_State* L) {
        lua_rawcheckstack(L, 1);

        if (L->userdata && !L->userdata->source.expired() && vel::rbx::client::definitions::PushInstance(L, L->userdata->source))
            return 1;

        lua_pushnil(L);
        return 1;
    }

    int rbx_getscriptfromthread(lua_State* L) {
        luaL_checktype(L, 1, LUA_TTHREAD);
        lua_rawcheckstack(L, 1);

        lua_State* thread = lua_tothread(L, 1);

        if (thread && thread->userdata && !thread->userdata->source.expired()
            && vel::rbx::client::definitions::PushInstance(L, thread->userdata->source))
            return 1;

        lua_pushnil(L);
        return 1;
    }

    int rbx_getrunningscripts(lua_State* L) {
        lua_newtable(L);

        int32_t index = 0;
        std::set<uintptr_t> ScriptList{ };
        const uint64_t threadCount = L->userdata->Shared->allThreads.threadCount;
        auto allThreads = L->userdata->Shared->allThreads.HeadRef;

        uint64_t visited = 0;
        for (auto it = allThreads; it && visited <= threadCount; it = it->Next, ++visited) {
            auto ScriptWeakPointer = it->source;
            if (ScriptWeakPointer.expired())
                continue;

            const auto LockedScript = ScriptWeakPointer.lock();
            if (!LockedScript || !LockedScript.get())
                continue;

            uintptr_t ScriptPointer = reinterpret_cast<uintptr_t>(LockedScript.get());
            if (ScriptList.contains(ScriptPointer))
                continue;

            const int top = lua_gettop(L);

            if (!vel::rbx::client::definitions::PushInstance(L, it->source)) {
                lua_settop(L, top);
                continue;
            }

            if (lua_gettop(L) != top + 1 || lua_type(L, -1) != LUA_TUSERDATA) {
                lua_settop(L, top);
                continue;
            }

            lua_rawseti(L, -2, ++index);

            ScriptList.insert(ScriptPointer);
        };

        ScriptList.clear();

        return 1;
    }

    void registerScripting(lua_State* L) {
        RegisterFunction(L, rbx_getgc, "getgc");
        RegisterFunction(L, rbx_filtergc, "filtergc");

        RegisterFunction(L, rbx_loadstring, "loadstring");

        RegisterFunction(L, rbx_getloadedmodules_func, "getloadedmodules");

        RegisterFunction(L, rbx_getscriptbytecode, "getscriptbytecode");
        RegisterFunction(L, rbx_getscriptbytecode, "dumpstring");

        RegisterFunction(L, rbx_getscripthash, "getscripthash");

        RegisterFunction(L, rbx_getscriptclosure, "getscriptclosure");
        RegisterFunction(L, rbx_getscriptclosure, "getscriptfunction");

        RegisterFunction(L, rbx_decompile, "decompile");

        RegisterFunction(L, rbx_getcallingscript, "getcallingscript");

        RegisterFunction(L, rbx_getscriptfromthread, "getscriptfromthread");

        RegisterFunction(L, rbx_getrunningscripts, "getrunningscripts");

        RegisterFunction(L, rbx_getsenv, "getsenv");
        RegisterFunction(L, rbx_getmenv, "getmenv");
    }

}
