#include "Utils.hpp"

#include "../Roblox/Luau/VM/include/lua.h"
#include "../Roblox/Luau/VM/include/lualib.h"

#include "../Roblox/Luau/VM/src/lapi.h"
#include "../Roblox/Luau/VM/src/lobject.h"
#include "../Roblox/Luau/VM/src/lstate.h"
#include "../Roblox/Luau/VM/src/ltable.h"
#include "../Roblox/Luau/VM/src/lfunc.h"
#include "../Roblox/Luau/VM/src/ldo.h"
#include "../Roblox/Luau/VM/src/lgc.h"
#include "../Roblox/Luau/VM/src/lmem.h"
#include "../Roblox/Luau/VM/src/lstring.h"

#include <Roblox/Update/Client/UDataTags.h>

#include <Luau/Bytecode.h>
#include <Roblox/Update/Luau/Addresses.h>

#include <cstring>

#include <Windows.h>

namespace vel::utils {

    bool readPtr(std::uintptr_t at, std::uintptr_t& out) noexcept {
        __try {
            out = *reinterpret_cast<const std::uintptr_t*>(at);
            return true;
        }
        __except (EXCEPTION_EXECUTE_HANDLER) {
            return false;
        }
    }

    static int jobIdThunk(lua_State* L) {
        lua_getglobal(L, "game");
        lua_getfield(L, -1, "JobId");
        return 1;
    }

    static const char kJobIdThunkKey = 0;

    std::string jobId(lua_State* L) {
        const int top = lua_gettop(L);
        std::string out;

        lua_rawcheckstack(L, 4);

        void* const key = const_cast<char*>(&kJobIdThunkKey);

        lua_pushlightuserdata(L, key);
        lua_rawget(L, LUA_REGISTRYINDEX);

        if (!lua_isfunction(L, -1)) {
            lua_pop(L, 1);
            lua_pushcfunction(L, jobIdThunk, nullptr);
            lua_pushlightuserdata(L, key);
            lua_pushvalue(L, -2);
            lua_rawset(L, LUA_REGISTRYINDEX);
        }

        if (lua_pcall(L, 0, 1, 0) == LUA_OK && lua_type(L, -1) == LUA_TSTRING) {
            std::size_t len = 0;
            if (const char* s = lua_tolstring(L, -1, &len))
                out.assign(s, len);
        }

        lua_settop(L, top);
        return out;
    }

    bool isInstance(lua_State* L, int idx) {
        if (lua_type(L, idx) != LUA_TUSERDATA) return false;

        if (lua_userdatatag(L, idx) != vel::rbx::client::UDataTags::RBXInstanceTag)
            return false;

        return true;
    }

    void checkInstance(lua_State* L, int idx) {
        if (!isInstance(L, idx))
            luaL_typeerrorL(L, idx, "Instance");
    }

    bool readLuaString(TString* ts, const char*& data, std::size_t& len) noexcept {
        __try {
            if (!ts) return false;

            const char* d = ts->data;
            if (!d) return false;

            const std::size_t n = static_cast<std::size_t>(ts->len);
            if (n > (1u << 20)) return false;

            data = d;
            len = n;
            return true;
        }
        __except (EXCEPTION_EXECUTE_HANDLER) {
            return false;
        }
    }

    namespace {

        constexpr std::uint64_t kSha512K[80] = {
            0x428a2f98d728ae22ull, 0x7137449123ef65cdull, 0xb5c0fbcfec4d3b2full, 0xe9b5dba58189dbbcull,
            0x3956c25bf348b538ull, 0x59f111f1b605d019ull, 0x923f82a4af194f9bull, 0xab1c5ed5da6d8118ull,
            0xd807aa98a3030242ull, 0x12835b0145706fbeull, 0x243185be4ee4b28cull, 0x550c7dc3d5ffb4e2ull,
            0x72be5d74f27b896full, 0x80deb1fe3b1696b1ull, 0x9bdc06a725c71235ull, 0xc19bf174cf692694ull,
            0xe49b69c19ef14ad2ull, 0xefbe4786384f25e3ull, 0x0fc19dc68b8cd5b5ull, 0x240ca1cc77ac9c65ull,
            0x2de92c6f592b0275ull, 0x4a7484aa6ea6e483ull, 0x5cb0a9dcbd41fbd4ull, 0x76f988da831153b5ull,
            0x983e5152ee66dfabull, 0xa831c66d2db43210ull, 0xb00327c898fb213full, 0xbf597fc7beef0ee4ull,
            0xc6e00bf33da88fc2ull, 0xd5a79147930aa725ull, 0x06ca6351e003826full, 0x142929670a0e6e70ull,
            0x27b70a8546d22ffcull, 0x2e1b21385c26c926ull, 0x4d2c6dfc5ac42aedull, 0x53380d139d95b3dfull,
            0x650a73548baf63deull, 0x766a0abb3c77b2a8ull, 0x81c2c92e47edaee6ull, 0x92722c851482353bull,
            0xa2bfe8a14cf10364ull, 0xa81a664bbc423001ull, 0xc24b8b70d0f89791ull, 0xc76c51a30654be30ull,
            0xd192e819d6ef5218ull, 0xd69906245565a910ull, 0xf40e35855771202aull, 0x106aa07032bbd1b8ull,
            0x19a4c116b8d2d0c8ull, 0x1e376c085141ab53ull, 0x2748774cdf8eeb99ull, 0x34b0bcb5e19b48a8ull,
            0x391c0cb3c5c95a63ull, 0x4ed8aa4ae3418acbull, 0x5b9cca4f7763e373ull, 0x682e6ff3d6b2b8a3ull,
            0x748f82ee5defb2fcull, 0x78a5636f43172f60ull, 0x84c87814a1f0ab72ull, 0x8cc702081a6439ecull,
            0x90befffa23631e28ull, 0xa4506cebde82bde9ull, 0xbef9a3f7b2c67915ull, 0xc67178f2e372532bull,
            0xca273eceea26619cull, 0xd186b8c721c0c207ull, 0xeada7dd6cde0eb1eull, 0xf57d4f7fee6ed178ull,
            0x06f067aa72176fbaull, 0x0a637dc5a2c898a6ull, 0x113f9804bef90daeull, 0x1b710b35131c471bull,
            0x28db77f523047d84ull, 0x32caab7b40c72493ull, 0x3c9ebe0a15c9bebcull, 0x431d67c49c100d4cull,
            0x4cc5d4becb3e42b6ull, 0x597f299cfc657e2aull, 0x5fcb6fab3ad6faecull, 0x6c44198c4a475817ull
        };

        inline std::uint64_t rotr64(std::uint64_t x, int n) noexcept {
            return (x >> n) | (x << (64 - n));
        }

        void sha512Block(std::uint64_t h[8], const std::uint8_t* p) noexcept {
            std::uint64_t w[80];

            for (int i = 0; i < 16; ++i) {
                std::uint64_t v = 0;
                for (int b = 0; b < 8; ++b) v = (v << 8) | p[i * 8 + b];
                w[i] = v;
            }
            for (int i = 16; i < 80; ++i) {
                const std::uint64_t s0 = rotr64(w[i - 15], 1) ^ rotr64(w[i - 15], 8) ^ (w[i - 15] >> 7);
                const std::uint64_t s1 = rotr64(w[i - 2], 19) ^ rotr64(w[i - 2], 61) ^ (w[i - 2] >> 6);
                w[i] = w[i - 16] + s0 + w[i - 7] + s1;
            }

            std::uint64_t a = h[0], b = h[1], c = h[2], d = h[3];
            std::uint64_t e = h[4], f = h[5], g = h[6], k = h[7];

            for (int i = 0; i < 80; ++i) {
                const std::uint64_t S1  = rotr64(e, 14) ^ rotr64(e, 18) ^ rotr64(e, 41);
                const std::uint64_t ch  = (e & f) ^ (~e & g);
                const std::uint64_t t1  = k + S1 + ch + kSha512K[i] + w[i];
                const std::uint64_t S0  = rotr64(a, 28) ^ rotr64(a, 34) ^ rotr64(a, 39);
                const std::uint64_t maj = (a & b) ^ (a & c) ^ (b & c);
                const std::uint64_t t2  = S0 + maj;

                k = g; g = f; f = e; e = d + t1;
                d = c; c = b; b = a; a = t1 + t2;
            }

            h[0] += a; h[1] += b; h[2] += c; h[3] += d;
            h[4] += e; h[5] += f; h[6] += g; h[7] += k;
        }

    }

    std::string sha384Hex(const void* data, std::size_t size) {
        std::uint64_t h[8] = {
            0xcbbb9d5dc1059ed8ull, 0x629a292a367cd507ull, 0x9159015a3070dd17ull, 0x152fecd8f70e5939ull,
            0x67332667ffc00b31ull, 0x8eb44a8768581511ull, 0xdb0c2e0d64f98fa7ull, 0x47b5481dbefa4fa4ull
        };

        const auto* p = static_cast<const std::uint8_t*>(data);
        const std::size_t full = size / 128;

        for (std::size_t i = 0; i < full; ++i)
            sha512Block(h, p + i * 128);

        std::uint8_t tail[256] = {};
        const std::size_t rem = size - full * 128;

        if (rem) std::memcpy(tail, p + full * 128, rem);
        tail[rem] = 0x80;

        const std::size_t tailLen = (rem < 112) ? 128u : 256u;
        const std::uint64_t bits = static_cast<std::uint64_t>(size) * 8ull;

        for (int i = 0; i < 8; ++i)
            tail[tailLen - 1 - i] = static_cast<std::uint8_t>(bits >> (8 * i));

        sha512Block(h, tail);
        if (tailLen == 256) sha512Block(h, tail + 128);

        static constexpr char kHex[] = "0123456789abcdef";

        std::string out(96, '\0');
        for (int i = 0; i < 6; ++i) {
            for (int b = 0; b < 8; ++b) {
                const auto v = static_cast<std::uint8_t>(h[i] >> (56 - 8 * b));
                out[i * 16 + b * 2]     = kHex[v >> 4];
                out[i * 16 + b * 2 + 1] = kHex[v & 0x0F];
            }
        }
        return out;
    }

    std::uint8_t internalOp(int stockOp) {
        const auto* lut = reinterpret_cast<const std::uint8_t*>(
            Luau::Addresses::LuaOpcodeLookup_addr);
        return lut[static_cast<std::uint8_t>(stockOp * 227)];
    }

    void pushRaw(lua_State* L, const lua_TValue* v) {
        luaC_threadbarrier(L);
        *L->top = *v;
        incr_top(L);
    }

    Closure* closureOrLevel(lua_State* L, int idx) {
        if (lua_isfunction(L, idx)) {
            if (lua_iscfunction(L, idx))
                luaL_argerror(L, idx, "Lua function expected, got C function");
            return clvalue(luaA_toobject(L, idx));
        }

        if (!lua_isnumber(L, idx))
            luaL_argerror(L, idx, "function or level expected");

        const int level = lua_tointeger(L, idx);
        const int frames = static_cast<int>(L->ci - L->base_ci);

        if (level <= 0 || level >= frames)
            luaL_argerror(L, idx, "level out of range");

        lua_Debug ar;
        if (!lua_getinfo(L, level, "f", &ar))
            luaL_argerror(L, idx, "level out of range");

        if (!lua_isfunction(L, -1) || lua_iscfunction(L, -1)) {
            lua_pop(L, 1);
            luaL_argerror(L, idx, "level does not point at a Lua function");
        }

        Closure* cl = clvalue(luaA_toobject(L, -1));
        lua_pop(L, 1);
        return cl;
    }

    CallInfo* frameAt(lua_State* L, int level, int argIdx) {
        const int frames = static_cast<int>(L->ci - L->base_ci);

        if (level <= 0 || level >= frames)
            luaL_argerror(L, argIdx, "level out of range");

        return L->ci - level;
    }

    Proto* cloneProto(lua_State* L, Proto* src) {
        Proto* clone = luaF_newproto(L);

        clone->sizek = src->sizek;
        clone->k = luaM_newarray(L, src->sizek, TValue, src->memcat);
        for (int i = 0; i < src->sizek; ++i)
            setobj2n(L, &clone->k[i], &src->k[i]);

        clone->sizelocvars = src->sizelocvars;
        clone->locvars.Set(luaM_newarray(L, src->sizelocvars, LocVar, src->memcat));
        for (int i = 0; i < src->sizelocvars; ++i) {
            const LocVar& in = src->locvars.Get()[i];
            LocVar& out = clone->locvars.Get()[i];

            if (in.varname) {
                const char* n = getstr(in.varname);
                out.varname = luaS_newlstr(L, n, std::strlen(n));
            }
            else {
                out.varname = nullptr;
            }

            out.startpc = in.startpc;
            out.endpc = in.endpc;
            out.reg = in.reg;
        }

        clone->nups = src->nups;
        clone->sizeupvalues = 0;
        clone->numparams = src->numparams;
        clone->is_vararg = src->is_vararg;
        clone->maxstacksize = src->maxstacksize;
        clone->bytecodeid = src->bytecodeid;
        clone->linedefined = src->linedefined;

        clone->sizelineinfo = 0;
        clone->linegaplog2 = 0;

        if (src->debugname.Get()) {
            const char* n = getstr(src->debugname.Get());
            clone->debugname.Set(luaS_newlstr(L, n, std::strlen(n)));
        }

        if (src->source.Get()) {
            const char* n = getstr(src->source.Get());
            clone->source.Set(luaS_newlstr(L, n, std::strlen(n)));
        }

        clone->sizecode = 1;
        clone->code = luaM_newarray(L, clone->sizecode, Instruction, src->memcat);
        clone->code[0] = 0x10000u | internalOp(LOP_RETURN);
        clone->codeentry = clone->code;
        clone->debuginsn.Set(nullptr);

        clone->sizep = src->sizep;
        clone->p = luaM_newarray(L, src->sizep, Proto*, src->memcat);
        for (int i = 0; i < src->sizep; ++i)
            clone->p[i] = cloneProto(L, src->p[i]);

        return clone;
    }

    void pushProtoClosure(lua_State* L, Closure* owner, Proto* p) {
        Closure* cl = luaF_newLclosure(L, p->nups, owner->env, p);

        luaC_threadbarrier(L);
        L->top->value.gc = reinterpret_cast<GCObject*>(cl);
        L->top->tt = LUA_TFUNCTION;
        incr_top(L);
    }

    std::size_t calculateProtoBytesSize(const Proto* proto) {
        std::size_t size = 2 * sizeof(std::byte);

        for (auto i = 0; i < proto->sizek; i++) {
            switch (const auto currentConstant = &proto->k[i]; currentConstant->tt) {
            case LUA_TNIL:
                size += 1;
                break;
            case LUA_TSTRING: {
                const auto currentConstantString = &currentConstant->value.gc->ts;
                size += currentConstantString->len;
                break;
            }
            case LUA_TNUMBER: {
                size += sizeof(lua_Number);
                break;
            }
            case LUA_TBOOLEAN:
                size += sizeof(int);
                break;
            case LUA_TVECTOR:
                size += sizeof(float) * 3;
                break;
            case LUA_TTABLE: {
                const auto currentConstantTable = &currentConstant->value.gc->h;
                if (currentConstantTable->node != &luaH_dummynode) {
                    for (int nodeI = 0; nodeI < sizenode(currentConstantTable); nodeI++) {
                        const auto currentNode = &currentConstantTable->node[nodeI];
                        if (currentNode->key.tt != LUA_TSTRING)
                            continue;
                        const auto nodeString = &currentNode->key.value.gc->ts;
                        size += nodeString->len;
                    }
                }
                break;
            }
            case LUA_TFUNCTION: {
                const auto constantFunction = &currentConstant->value.gc->cl;
                if (constantFunction->isC) {
                    size += 1;
                    break;
                }
                size += calculateProtoBytesSize(constantFunction->l.p);
                break;
            }
            default:
                break;
            }
        }

        for (auto i = 0; i < proto->sizep; i++)
            size += calculateProtoBytesSize(proto->p[i]);

        size += proto->sizecode * sizeof(Instruction);

        return size;
    }

    std::vector<unsigned char> getProtoBytes(const Proto* proto) {
        std::vector<unsigned char> protoBytes{};
        auto protoBytesSize = calculateProtoBytesSize(proto); // Pre-Calculate size (optional)
        protoBytes.reserve(protoBytesSize); // Pre-Calculate size (optional)
        protoBytes.push_back(proto->is_vararg);
        protoBytes.push_back(proto->numparams);

        for (auto i = 0; i < proto->sizek; i++) {
            switch (const auto currentConstant = &proto->k[i]; currentConstant->tt) {
            case LUA_TNIL:
                protoBytes.push_back(0);
                break;
            case LUA_TSTRING: {
                const auto currentConstantString = &currentConstant->value.gc->ts;
                protoBytes.insert(protoBytes.end(),
                    reinterpret_cast<const char*>(currentConstantString->data),
                    reinterpret_cast<const char*>(currentConstantString->data) + currentConstantString->
                    len
                );
                break;
            }
            case LUA_TNUMBER: {
                const lua_Number* n = &currentConstant->value.n;
                protoBytes.insert(protoBytes.end(),
                    reinterpret_cast<const char*>(n),
                    reinterpret_cast<const char*>(n) + sizeof(lua_Number)
                );
                break;
            }
            case LUA_TBOOLEAN:
                protoBytes.push_back(currentConstant->value.b);
                break;
            case LUA_TVECTOR:
                protoBytes.push_back(reinterpret_cast<int*>(currentConstant->value.v)[0] & 0xff000000);
                protoBytes.push_back(reinterpret_cast<int*>(currentConstant->value.v)[0] & 0x00ff0000);
                protoBytes.push_back(reinterpret_cast<int*>(currentConstant->value.v)[0] & 0x0000ff00);
                protoBytes.push_back(reinterpret_cast<int*>(currentConstant->value.v)[0] & 0x000000ff);
                protoBytes.push_back(reinterpret_cast<int*>(currentConstant->value.v)[1] & 0xff000000);
                protoBytes.push_back(reinterpret_cast<int*>(currentConstant->value.v)[1] & 0x00ff0000);
                protoBytes.push_back(reinterpret_cast<int*>(currentConstant->value.v)[1] & 0x0000ff00);
                protoBytes.push_back(reinterpret_cast<int*>(currentConstant->value.v)[1] & 0x000000ff);
                protoBytes.push_back(currentConstant->extra[0] & 0xff000000); // z lives in extra
                protoBytes.push_back(currentConstant->extra[0] & 0x00ff0000);
                protoBytes.push_back(currentConstant->extra[0] & 0x0000ff00);
                protoBytes.push_back(currentConstant->extra[0] & 0x000000ff);
                break;
            case LUA_TTABLE: {
                const auto currentConstantTable = &currentConstant->value.gc->h;
                if (currentConstantTable->node != &luaH_dummynode) {
                    for (int nodeI = 0; nodeI < sizenode(currentConstantTable); nodeI++) {
                        const auto currentNode = &currentConstantTable->node[nodeI];
                        if (currentNode->key.tt != LUA_TSTRING)
                            continue;
                        const auto nodeString = &currentNode->key.value.gc->ts;
                        protoBytes.insert(protoBytes.end(),
                            reinterpret_cast<const char*>(nodeString->data),
                            reinterpret_cast<const char*>(nodeString->data) + nodeString->len
                        );
                    }
                }
                break;
            }
            case LUA_TFUNCTION: {
                const auto constantFunction = &currentConstant->value.gc->cl;
                if (constantFunction->isC) {
                    protoBytes.push_back('C');
                    break;
                }

                std::vector<unsigned char> functionBytes = getProtoBytes(constantFunction->l.p);
                protoBytes.insert(protoBytes.end(), functionBytes.data(), functionBytes.data() + functionBytes.size());
                break;
            }
            default:
                break;
            }
        }

        for (auto i = 0; i < proto->sizep; i++) {
            std::vector<unsigned char> currentProtoBytes = getProtoBytes(proto->p[i]);

            protoBytes.insert(protoBytes.end(), currentProtoBytes.data(),
                currentProtoBytes.data() + currentProtoBytes.size()
            );
        }


        protoBytes.insert(protoBytes.end(), reinterpret_cast<const char*>(proto->code),
            reinterpret_cast<const char*>(proto->code) + proto->sizecode * sizeof(Instruction)
        );
        return protoBytes;
    }

}
