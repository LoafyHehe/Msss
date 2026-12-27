// Luau opcode table (luau-lang/luau Common/include/Luau/Bytecode.h).
#pragma once

#include <cstdint>

namespace luaudec {

enum Op : uint8_t {
    OP_NOP = 0,
    OP_BREAK = 1,
    OP_LOADNIL = 2,
    OP_LOADB = 3,
    OP_LOADN = 4,
    OP_LOADK = 5,
    OP_MOVE = 6,
    OP_GETGLOBAL = 7,
    OP_SETGLOBAL = 8,
    OP_GETUPVAL = 9,
    OP_SETUPVAL = 10,
    OP_CLOSEUPVALS = 11,
    OP_GETIMPORT = 12,
    OP_GETTABLE = 13,
    OP_SETTABLE = 14,
    OP_GETTABLEKS = 15,
    OP_SETTABLEKS = 16,
    OP_GETTABLEN = 17,
    OP_SETTABLEN = 18,
    OP_NEWCLOSURE = 19,
    OP_NAMECALL = 20,
    OP_CALL = 21,
    OP_RETURN = 22,
    OP_JUMP = 23,
    OP_JUMPBACK = 24,
    OP_JUMPIF = 25,
    OP_JUMPIFNOT = 26,
    OP_JUMPIFEQ = 27,
    OP_JUMPIFLE = 28,
    OP_JUMPIFLT = 29,
    OP_JUMPIFNOTEQ = 30,
    OP_JUMPIFNOTLE = 31,
    OP_JUMPIFNOTLT = 32,
    OP_ADD = 33,
    OP_SUB = 34,
    OP_MUL = 35,
    OP_DIV = 36,
    OP_MOD = 37,
    OP_POW = 38,
    OP_ADDK = 39,
    OP_SUBK = 40,
    OP_MULK = 41,
    OP_DIVK = 42,
    OP_MODK = 43,
    OP_POWK = 44,
    OP_AND = 45,
    OP_OR = 46,
    OP_ANDK = 47,
    OP_ORK = 48,
    OP_CONCAT = 49,
    OP_NOT = 50,
    OP_MINUS = 51,
    OP_LENGTH = 52,
    OP_NEWTABLE = 53,
    OP_DUPTABLE = 54,
    OP_SETLIST = 55,
    OP_FORNPREP = 56,
    OP_FORNLOOP = 57,
    OP_FORGLOOP = 58,
    OP_FORGPREP_INEXT = 59,
    OP_FASTCALL3 = 60,
    OP_FORGPREP_NEXT = 61,
    OP_NATIVECALL = 62,
    OP_GETVARARGS = 63,
    OP_DUPCLOSURE = 64,
    OP_PREPVARARGS = 65,
    OP_LOADKX = 66,
    OP_JUMPX = 67,
    OP_FASTCALL = 68,
    OP_COVERAGE = 69,
    OP_CAPTURE = 70,
    OP_SUBRK = 71,
    OP_DIVRK = 72,
    OP_FASTCALL1 = 73,
    OP_FASTCALL2 = 74,
    OP_FASTCALL2K = 75,
    OP_FORGPREP = 76,
    OP_JUMPXEQKNIL = 77,
    OP_JUMPXEQKB = 78,
    OP_JUMPXEQKN = 79,
    OP_JUMPXEQKS = 80,
    OP_IDIV = 81,
    OP_IDIVK = 82,
    // bytecode version 10+ (experimental in 0.731); listed so the disassembler
    // can step over them with the right length.
    OP_GETUDATAKS = 83,
    OP_SETUDATAKS = 84,
    OP_NAMECALLUDATA = 85,
    OP_NEWCLASSMEMBER = 86,
    OP_CALLFB = 87,
    OP_CMPPROTO = 88,
    OP_FASTPCALL = 89,
    OP_NEWCLASS = 90,
    OP_CONSTRUCT = 91,
    OP_FINCONSTRUCT = 92,
    OP__COUNT = 93,
};

// Operand layout of the primary instruction word.
enum class Fmt : uint8_t {
    None,  // no operands worth printing
    A,     // A only
    AB,
    ABC,
    AD,   // A + signed 16-bit D
    AsD,  // A + signed D used as a jump offset
    E,    // signed 24-bit
    sD,   // signed D used as a jump offset, A unused
};

struct OpInfo {
    const char* name;
    Fmt fmt;
    bool aux;  // consumes one extra instruction word
};

// Indexed by opcode.  `aux` is authoritative: the disassembler and every
// analysis pass step by 1 + aux words.
inline const OpInfo& opInfo(uint8_t op) {
    static const OpInfo table[OP__COUNT] = {
        /* 0  NOP            */ {"NOP", Fmt::None, false},
        /* 1  BREAK          */ {"BREAK", Fmt::None, false},
        /* 2  LOADNIL        */ {"LOADNIL", Fmt::A, false},
        /* 3  LOADB          */ {"LOADB", Fmt::ABC, false},
        /* 4  LOADN          */ {"LOADN", Fmt::AD, false},
        /* 5  LOADK          */ {"LOADK", Fmt::AD, false},
        /* 6  MOVE           */ {"MOVE", Fmt::AB, false},
        /* 7  GETGLOBAL      */ {"GETGLOBAL", Fmt::A, true},
        /* 8  SETGLOBAL      */ {"SETGLOBAL", Fmt::A, true},
        /* 9  GETUPVAL       */ {"GETUPVAL", Fmt::AB, false},
        /* 10 SETUPVAL       */ {"SETUPVAL", Fmt::AB, false},
        /* 11 CLOSEUPVALS    */ {"CLOSEUPVALS", Fmt::A, false},
        /* 12 GETIMPORT      */ {"GETIMPORT", Fmt::AD, true},
        /* 13 GETTABLE       */ {"GETTABLE", Fmt::ABC, false},
        /* 14 SETTABLE       */ {"SETTABLE", Fmt::ABC, false},
        /* 15 GETTABLEKS     */ {"GETTABLEKS", Fmt::ABC, true},
        /* 16 SETTABLEKS     */ {"SETTABLEKS", Fmt::ABC, true},
        /* 17 GETTABLEN      */ {"GETTABLEN", Fmt::ABC, false},
        /* 18 SETTABLEN      */ {"SETTABLEN", Fmt::ABC, false},
        /* 19 NEWCLOSURE     */ {"NEWCLOSURE", Fmt::AD, false},
        /* 20 NAMECALL       */ {"NAMECALL", Fmt::ABC, true},
        /* 21 CALL           */ {"CALL", Fmt::ABC, false},
        /* 22 RETURN         */ {"RETURN", Fmt::AB, false},
        /* 23 JUMP           */ {"JUMP", Fmt::sD, false},
        /* 24 JUMPBACK       */ {"JUMPBACK", Fmt::sD, false},
        /* 25 JUMPIF         */ {"JUMPIF", Fmt::AsD, false},
        /* 26 JUMPIFNOT      */ {"JUMPIFNOT", Fmt::AsD, false},
        /* 27 JUMPIFEQ       */ {"JUMPIFEQ", Fmt::AsD, true},
        /* 28 JUMPIFLE       */ {"JUMPIFLE", Fmt::AsD, true},
        /* 29 JUMPIFLT       */ {"JUMPIFLT", Fmt::AsD, true},
        /* 30 JUMPIFNOTEQ    */ {"JUMPIFNOTEQ", Fmt::AsD, true},
        /* 31 JUMPIFNOTLE    */ {"JUMPIFNOTLE", Fmt::AsD, true},
        /* 32 JUMPIFNOTLT    */ {"JUMPIFNOTLT", Fmt::AsD, true},
        /* 33 ADD            */ {"ADD", Fmt::ABC, false},
        /* 34 SUB            */ {"SUB", Fmt::ABC, false},
        /* 35 MUL            */ {"MUL", Fmt::ABC, false},
        /* 36 DIV            */ {"DIV", Fmt::ABC, false},
        /* 37 MOD            */ {"MOD", Fmt::ABC, false},
        /* 38 POW            */ {"POW", Fmt::ABC, false},
        /* 39 ADDK           */ {"ADDK", Fmt::ABC, false},
        /* 40 SUBK           */ {"SUBK", Fmt::ABC, false},
        /* 41 MULK           */ {"MULK", Fmt::ABC, false},
        /* 42 DIVK           */ {"DIVK", Fmt::ABC, false},
        /* 43 MODK           */ {"MODK", Fmt::ABC, false},
        /* 44 POWK           */ {"POWK", Fmt::ABC, false},
        /* 45 AND            */ {"AND", Fmt::ABC, false},
        /* 46 OR             */ {"OR", Fmt::ABC, false},
        /* 47 ANDK           */ {"ANDK", Fmt::ABC, false},
        /* 48 ORK            */ {"ORK", Fmt::ABC, false},
        /* 49 CONCAT         */ {"CONCAT", Fmt::ABC, false},
        /* 50 NOT            */ {"NOT", Fmt::AB, false},
        /* 51 MINUS          */ {"MINUS", Fmt::AB, false},
        /* 52 LENGTH         */ {"LENGTH", Fmt::AB, false},
        /* 53 NEWTABLE       */ {"NEWTABLE", Fmt::AB, true},
        /* 54 DUPTABLE       */ {"DUPTABLE", Fmt::AD, false},
        /* 55 SETLIST        */ {"SETLIST", Fmt::ABC, true},
        /* 56 FORNPREP       */ {"FORNPREP", Fmt::AsD, false},
        /* 57 FORNLOOP       */ {"FORNLOOP", Fmt::AsD, false},
        /* 58 FORGLOOP       */ {"FORGLOOP", Fmt::AsD, true},
        /* 59 FORGPREP_INEXT */ {"FORGPREP_INEXT", Fmt::AsD, false},
        /* 60 FASTCALL3      */ {"FASTCALL3", Fmt::ABC, true},
        /* 61 FORGPREP_NEXT  */ {"FORGPREP_NEXT", Fmt::AsD, false},
        /* 62 NATIVECALL     */ {"NATIVECALL", Fmt::None, false},
        /* 63 GETVARARGS     */ {"GETVARARGS", Fmt::AB, false},
        /* 64 DUPCLOSURE     */ {"DUPCLOSURE", Fmt::AD, false},
        /* 65 PREPVARARGS    */ {"PREPVARARGS", Fmt::A, false},
        /* 66 LOADKX         */ {"LOADKX", Fmt::A, true},
        /* 67 JUMPX          */ {"JUMPX", Fmt::E, false},
        /* 68 FASTCALL       */ {"FASTCALL", Fmt::ABC, false},
        /* 69 COVERAGE       */ {"COVERAGE", Fmt::E, false},
        /* 70 CAPTURE        */ {"CAPTURE", Fmt::AB, false},
        /* 71 SUBRK          */ {"SUBRK", Fmt::ABC, false},
        /* 72 DIVRK          */ {"DIVRK", Fmt::ABC, false},
        /* 73 FASTCALL1      */ {"FASTCALL1", Fmt::ABC, false},
        /* 74 FASTCALL2      */ {"FASTCALL2", Fmt::ABC, true},
        /* 75 FASTCALL2K     */ {"FASTCALL2K", Fmt::ABC, true},
        /* 76 FORGPREP       */ {"FORGPREP", Fmt::AsD, false},
        /* 77 JUMPXEQKNIL    */ {"JUMPXEQKNIL", Fmt::AsD, true},
        /* 78 JUMPXEQKB      */ {"JUMPXEQKB", Fmt::AsD, true},
        /* 79 JUMPXEQKN      */ {"JUMPXEQKN", Fmt::AsD, true},
        /* 80 JUMPXEQKS      */ {"JUMPXEQKS", Fmt::AsD, true},
        /* 81 IDIV           */ {"IDIV", Fmt::ABC, false},
        /* 82 IDIVK          */ {"IDIVK", Fmt::ABC, false},
        /* 83 GETUDATAKS     */ {"GETUDATAKS", Fmt::ABC, true},
        /* 84 SETUDATAKS     */ {"SETUDATAKS", Fmt::ABC, true},
        /* 85 NAMECALLUDATA  */ {"NAMECALLUDATA", Fmt::ABC, true},
        /* 86 NEWCLASSMEMBER */ {"NEWCLASSMEMBER", Fmt::ABC, true},
        /* 87 CALLFB         */ {"CALLFB", Fmt::ABC, true},
        /* 88 CMPPROTO       */ {"CMPPROTO", Fmt::ABC, true},
        /* 89 FASTPCALL      */ {"FASTPCALL", Fmt::ABC, false},
        /* 90 NEWCLASS       */ {"NEWCLASS", Fmt::ABC, true},
        /* 91 CONSTRUCT      */ {"CONSTRUCT", Fmt::ABC, true},
        /* 92 FINCONSTRUCT   */ {"FINCONSTRUCT", Fmt::ABC, false},
    };
    static const OpInfo unknown = {"<unknown>", Fmt::None, false};
    return op < OP__COUNT ? table[op] : unknown;
}

// Instruction field accessors.
inline uint8_t INSN_OP(uint32_t i) { return uint8_t(i & 0xFF); }
inline uint8_t INSN_A(uint32_t i) { return uint8_t((i >> 8) & 0xFF); }
inline uint8_t INSN_B(uint32_t i) { return uint8_t((i >> 16) & 0xFF); }
inline uint8_t INSN_C(uint32_t i) { return uint8_t((i >> 24) & 0xFF); }
inline int32_t INSN_D(uint32_t i) { return int32_t(i) >> 16; }
inline int32_t INSN_E(uint32_t i) { return int32_t(i) >> 8; }

// Builtin function ids used by FASTCALL (Common/include/Luau/Bytecode.h,
// LuauBuiltinFunction).  Used to name the fast path in disassembly.
const char* builtinName(int id);

}  // namespace luaudec
