// Recovering the opcode mapping of encoded bytecode.
//
// Roblox (and several third-party tools) run bytecode through a
// BytecodeEncoder that rewrites the opcode byte of every instruction while
// leaving operands alone.  The transform must be a bijection on 0..255, and in
// practice it is either multiplicative (op * M mod 256) or affine
// (op * M + C mod 256).  Both are recovered here by brute force, validated
// against the structure of the instruction stream itself.
#pragma once

#include <array>
#include <cstdint>
#include <string>

#include "bytecode.h"

namespace luaudec {

struct OpMap {
    std::array<uint8_t, 256> decode{};  // encoded byte -> real opcode
    bool identity = true;
    std::string description = "identity";

    uint8_t operator()(uint8_t encoded) const { return decode[encoded]; }
};

OpMap identityOpMap();

// Score = number of protos whose instruction stream is fully consistent under
// this mapping (every opcode known, aux stepping lands exactly on the end of
// the code array, and the final instruction is RETURN).
size_t scoreOpMap(const Bytecode& bc, const OpMap& map);

// Tries the identity, then all multiplicative and affine transforms, returning
// the one that validates every proto.  Throws if nothing validates.
OpMap recoverOpMap(const Bytecode& bc, bool verbose);

}  // namespace luaudec
