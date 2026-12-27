#include "opdecode.h"

#include <iostream>

#include "opcodes.h"

namespace luaudec {

OpMap identityOpMap() {
    OpMap m;
    for (int i = 0; i < 256; ++i) m.decode[i] = uint8_t(i);
    m.identity = true;
    m.description = "identity";
    return m;
}

// A proto validates when the whole code array decodes to known opcodes, the
// aux-aware stepping lands exactly on the end, and the last instruction is a
// RETURN.  Junk-inserting obfuscators still satisfy this because they emit
// real instructions; a wrong mapping almost never does.
static bool protoValidates(const Proto& p, const OpMap& map) {
    if (p.code.empty()) return true;
    size_t pc = 0;
    uint8_t lastOp = 0;
    while (pc < p.code.size()) {
        uint8_t op = map(INSN_OP(p.code[pc]));
        if (op >= OP__COUNT) return false;
        size_t len = 1 + (opInfo(op).aux ? 1 : 0);
        if (pc + len > p.code.size()) return false;
        lastOp = op;
        pc += len;
    }
    return pc == p.code.size() && lastOp == OP_RETURN;
}

size_t scoreOpMap(const Bytecode& bc, const OpMap& map) {
    size_t ok = 0;
    for (const Proto& p : bc.protos)
        if (protoValidates(p, map)) ++ok;
    return ok;
}

static OpMap affineMap(unsigned m, unsigned c) {
    // encode(op) = (op * m + c) mod 256; build the inverse table directly.
    OpMap map;
    map.identity = (m == 1 && c == 0);
    for (unsigned op = 0; op < 256; ++op) map.decode[(op * m + c) & 0xFF] = uint8_t(op);
    map.description = "affine encode(op) = (op * " + std::to_string(m) + " + " +
                      std::to_string(c) + ") mod 256";
    if (c == 0) map.description = "multiplicative encode(op) = op * " + std::to_string(m) +
                                  " mod 256";
    return map;
}

OpMap recoverOpMap(const Bytecode& bc, bool verbose) {
    const size_t total = bc.protos.size();

    OpMap id = identityOpMap();
    size_t idScore = scoreOpMap(bc, id);
    if (verbose)
        std::cerr << "opmap: identity validates " << idScore << "/" << total << " protos\n";
    if (idScore == total) return id;

    OpMap best = id;
    size_t bestScore = idScore;

    // m must be odd to be invertible mod 256.  Try pure multiplication first,
    // then the full affine space.
    for (unsigned m = 1; m < 256; m += 2) {
        OpMap cand = affineMap(m, 0);
        size_t s = scoreOpMap(bc, cand);
        if (s > bestScore) {
            bestScore = s;
            best = cand;
        }
        if (s == total) {
            if (verbose)
                std::cerr << "opmap: " << cand.description << " validates all " << total
                          << " protos\n";
            return cand;
        }
    }
    for (unsigned m = 1; m < 256; m += 2) {
        for (unsigned c = 1; c < 256; ++c) {
            OpMap cand = affineMap(m, c);
            size_t s = scoreOpMap(bc, cand);
            if (s > bestScore) {
                bestScore = s;
                best = cand;
            }
            if (s == total) {
                if (verbose)
                    std::cerr << "opmap: " << cand.description << " validates all " << total
                              << " protos\n";
                return cand;
            }
        }
    }

    if (verbose)
        std::cerr << "opmap: best candidate " << best.description << " validates " << bestScore
                  << "/" << total << " protos\n";
    if (bestScore * 100 >= total * 95) return best;  // good enough to work with
    throw std::runtime_error(
        "could not recover the opcode mapping (best " + std::to_string(bestScore) + "/" +
        std::to_string(total) + "); the encoder is not affine");
}

}  // namespace luaudec
