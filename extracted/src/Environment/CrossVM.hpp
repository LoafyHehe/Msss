#pragma once

#include <cstdint>
#include <unordered_map>

struct lua_State;

namespace vel::crossvm {

    // Marshals values between two global_States. lua_xmove is undefined across
    // VMs, so every value is rebuilt on the destination: primitives by value,
    // Instances re-pushed through the destination's own cache (identity is
    // preserved), tables deep-copied to a FRESH identity with cycles and shared
    // subtables intact, C closures re-minted around the same raw fn pointer.
    // Lua closures, threads and foreign userdata become nil — their GC objects
    // belong to the source VM and cannot be reused.
    class ArgBatch {
    public:
        explicit ArgBatch(lua_State* dst) noexcept : dst_(dst) {}
        ~ArgBatch();

        ArgBatch(const ArgBatch&) = delete;
        ArgBatch& operator=(const ArgBatch&) = delete;

        void push(lua_State* src, int srcIdx);

    private:
        lua_State*                          dst_;
        std::unordered_map<const void*, int> seen_;
    };

}
