#pragma once

#include <string>
#include <string_view>

#include <Roblox/Update/Client/Definitions.h>

struct lua_State;
struct Proto;

namespace vel::execution {

    inline uintptr_t MaxCapabilities = (0x200000000000003FLL | vel::rbx::client::definitions::CAPABILITY_MAGIC_CONSTANT) | (1ull << 63);

    int64_t GetIdentityCapabilities(int32_t identity);
    bool SetThreadIdentity(lua_State* L, int32_t Identity);
    bool ElevateThreadIdentity(lua_State* L, int32_t Identity);

    std::string compileSource(std::string src);

    void SetProtoCapabilities(Proto* proto, uintptr_t* capFlags);


    void elevateTopClosure(lua_State* L);

    bool execute(std::string source);
    bool execute(std::string source, std::string chunkName);

}
