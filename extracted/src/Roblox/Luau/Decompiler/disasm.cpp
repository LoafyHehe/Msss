#include "disasm.h"

#include <cinttypes>
#include <cmath>
#include <cstdio>
#include <sstream>

namespace luaudec {

const char* builtinName(int id) {
    switch (id) {
        case 1: return "assert";
        case 2: return "math.abs";
        case 3: return "math.acos";
        case 4: return "math.asin";
        case 5: return "math.atan2";
        case 6: return "math.atan";
        case 7: return "math.ceil";
        case 8: return "math.cosh";
        case 9: return "math.cos";
        case 10: return "math.clamp";
        case 11: return "math.deg";
        case 12: return "math.exp";
        case 13: return "math.floor";
        case 14: return "math.fmod";
        case 15: return "math.frexp";
        case 16: return "math.ldexp";
        case 17: return "math.log10";
        case 18: return "math.log";
        case 19: return "math.max";
        case 20: return "math.min";
        case 21: return "math.modf";
        case 22: return "math.pow";
        case 23: return "math.rad";
        case 24: return "math.sinh";
        case 25: return "math.sin";
        case 26: return "math.sqrt";
        case 27: return "math.tanh";
        case 28: return "math.tan";
        case 29: return "bit32.arshift";
        case 30: return "bit32.band";
        case 31: return "bit32.bnot";
        case 32: return "bit32.bor";
        case 33: return "bit32.bxor";
        case 34: return "bit32.btest";
        case 35: return "bit32.extract";
        case 36: return "bit32.lrotate";
        case 37: return "bit32.lshift";
        case 38: return "bit32.replace";
        case 39: return "bit32.rrotate";
        case 40: return "bit32.rshift";
        case 41: return "type";
        case 42: return "string.byte";
        case 43: return "string.char";
        case 44: return "string.len";
        case 45: return "typeof";
        case 46: return "string.sub";
        case 47: return "math.sign";
        case 48: return "math.round";
        case 49: return "rawset";
        case 50: return "rawget";
        case 51: return "rawequal";
        case 52: return "table.insert";
        case 53: return "table.unpack";
        case 54: return "vector";
        case 55: return "bit32.countlz";
        case 56: return "bit32.countrz";
        case 57: return "select";
        case 58: return "rawlen";
        case 59: return "bit32.extractk";
        case 60: return "getmetatable";
        case 61: return "setmetatable";
        case 62: return "tonumber";
        case 63: return "tostring";
        case 64: return "byteswap";
        case 65: return "vector.magnitude";
        case 66: return "vector.normalize";
        case 67: return "vector.cross";
        case 68: return "vector.dot";
        case 69: return "vector.floor";
        case 70: return "vector.ceil";
        case 71: return "vector.abs";
        case 72: return "vector.sign";
        case 73: return "vector.clamp";
        case 74: return "vector.min";
        case 75: return "vector.max";
        case 76: return "math.lerp";
        default: return nullptr;
    }
}

std::string quoteString(const std::string& s) {
    std::string out = "\"";
    for (unsigned char c : s) {
        switch (c) {
            case '"': out += "\\\""; break;
            case '\\': out += "\\\\"; break;
            case '\n': out += "\\n"; break;
            case '\r': out += "\\r"; break;
            case '\t': out += "\\t"; break;
            case '\a': out += "\\a"; break;
            case '\b': out += "\\b"; break;
            case '\f': out += "\\f"; break;
            case '\v': out += "\\v"; break;
            default:
                if (c < 32 || c >= 127) {
                    char buf[8];
                    std::snprintf(buf, sizeof buf, "\\%d", int(c));
                    out += buf;
                } else {
                    out += char(c);
                }
        }
    }
    out += "\"";
    return out;
}

std::string formatNumber(double d) {
    if (std::isnan(d)) return "0/0";
    if (std::isinf(d)) return d > 0 ? "math.huge" : "-math.huge";
    if (d == double(int64_t(d)) && std::fabs(d) < 1e15) {
        char buf[32];
        std::snprintf(buf, sizeof buf, "%" PRId64, int64_t(d));
        return buf;
    }
    char buf[40];
    std::snprintf(buf, sizeof buf, "%.14g", d);
    return buf;
}

// Import ids pack up to 3 string-constant indices: count in the top 2 bits,
// then 10 bits per path element (most significant first).
std::vector<uint32_t> decodeImport(uint32_t id) {
    std::vector<uint32_t> parts;
    uint32_t count = id >> 30;
    if (count >= 1) parts.push_back((id >> 20) & 1023);
    if (count >= 2) parts.push_back((id >> 10) & 1023);
    if (count >= 3) parts.push_back(id & 1023);
    return parts;
}

std::string constantToString(const Bytecode& bc, const Proto& p, uint32_t idx) {
    if (idx >= p.k.size()) return "K?" + std::to_string(idx);
    const Constant& c = p.k[idx];
    switch (c.type) {
        case KType::Nil: return "nil";
        case KType::Boolean: return c.boolean ? "true" : "false";
        case KType::Number: return formatNumber(c.number);
        case KType::String: return quoteString(bc.str(c.stringIndex));
        case KType::Vector: {
            std::ostringstream os;
            os << "Vector3.new(" << formatNumber(c.vec[0]) << ", " << formatNumber(c.vec[1])
               << ", " << formatNumber(c.vec[2]) << ")";
            return os.str();
        }
        case KType::Import: {
            std::string s;
            for (uint32_t part : decodeImport(c.importId)) {
                if (!s.empty()) s += ".";
                if (part < p.k.size() && p.k[part].type == KType::String)
                    s += bc.str(p.k[part].stringIndex);
                else
                    s += "K" + std::to_string(part);
            }
            return s.empty() ? "<import>" : s;
        }
        case KType::Table: return "{...}";
        case KType::Closure: return "function<proto " + std::to_string(c.closureProto) + ">";
    }
    return "<k>";
}

// String constants are referenced by index in many operands; this returns the
// raw text without quotes (for field names, method names, globals).
std::string constantName(const Bytecode& bc, const Proto& p, uint32_t idx) {
    if (idx < p.k.size() && p.k[idx].type == KType::String) return bc.str(p.k[idx].stringIndex);
    return "K" + std::to_string(idx);
}

void disassembleProto(const Bytecode& bc, const Proto& p, std::ostream& out) {
    out << "proto " << p.index;
    if (p.debugNameIndex) out << " \"" << bc.str(p.debugNameIndex) << "\"";
    out << "  params=" << int(p.numparams) << " vararg=" << int(p.isVararg)
        << " ups=" << int(p.nups) << " stack=" << int(p.maxstacksize)
        << " code=" << p.code.size() << " k=" << p.k.size() << " protos=" << p.protos.size()
        << "\n";

    for (size_t i = 0; i < p.k.size(); ++i)
        out << "    K[" << i << "] = " << constantToString(bc, p, uint32_t(i)) << "\n";

    for (size_t pc = 0; pc < p.code.size();) {
        uint32_t insn = p.code[pc];
        uint8_t op = INSN_OP(insn);
        const OpInfo& info = opInfo(op);
        uint32_t aux = (info.aux && pc + 1 < p.code.size()) ? p.code[pc + 1] : 0;

        char head[32];
        std::snprintf(head, sizeof head, "  [%5zu] ", pc);
        out << head << info.name;

        int A = INSN_A(insn), B = INSN_B(insn), C = INSN_C(insn);
        int D = INSN_D(insn), E = INSN_E(insn);

        switch (op) {
            case OP_LOADK:
                out << " R" << A << " := " << constantToString(bc, p, uint32_t(D));
                break;
            case OP_LOADKX:
                out << " R" << A << " := " << constantToString(bc, p, aux);
                break;
            case OP_LOADN: out << " R" << A << " := " << D; break;
            case OP_LOADB:
                out << " R" << A << " := " << (B ? "true" : "false");
                if (C) out << "  (skip " << C << ")";
                break;
            case OP_LOADNIL: out << " R" << A << " := nil"; break;
            case OP_MOVE: out << " R" << A << " := R" << B; break;
            case OP_GETGLOBAL: out << " R" << A << " := _G[" << constantName(bc, p, aux) << "]"; break;
            case OP_SETGLOBAL: out << " _G[" << constantName(bc, p, aux) << "] := R" << A; break;
            case OP_GETUPVAL: out << " R" << A << " := U" << B; break;
            case OP_SETUPVAL: out << " U" << B << " := R" << A; break;
            case OP_CLOSEUPVALS: out << " >= R" << A; break;
            case OP_GETIMPORT:
                out << " R" << A << " := " << constantToString(bc, p, uint32_t(D));
                break;
            case OP_GETTABLE: out << " R" << A << " := R" << B << "[R" << C << "]"; break;
            case OP_SETTABLE: out << " R" << B << "[R" << C << "] := R" << A; break;
            case OP_GETTABLEKS:
                out << " R" << A << " := R" << B << "." << constantName(bc, p, aux);
                break;
            case OP_SETTABLEKS:
                out << " R" << B << "." << constantName(bc, p, aux) << " := R" << A;
                break;
            case OP_GETTABLEN: out << " R" << A << " := R" << B << "[" << (C + 1) << "]"; break;
            case OP_SETTABLEN: out << " R" << B << "[" << (C + 1) << "] := R" << A; break;
            case OP_NEWCLOSURE: out << " R" << A << " := closure(proto " << D << ")"; break;
            case OP_DUPCLOSURE:
                out << " R" << A << " := " << constantToString(bc, p, uint32_t(D));
                break;
            case OP_NAMECALL:
                out << " R" << A << ", R" << (A + 1) << " := R" << B << ":"
                    << constantName(bc, p, aux);
                break;
            case OP_CALL:
                out << " R" << A << " nargs=" << (B ? B - 1 : -1)
                    << " nres=" << (C ? C - 1 : -1);
                break;
            case OP_RETURN: out << " R" << A << " n=" << (B ? B - 1 : -1); break;
            case OP_JUMP:
            case OP_JUMPBACK: out << " -> " << (pc + 1 + D); break;
            case OP_JUMPX: out << " -> " << (pc + 1 + E); break;
            case OP_JUMPIF: out << " if R" << A << " -> " << (pc + 1 + D); break;
            case OP_JUMPIFNOT: out << " if not R" << A << " -> " << (pc + 1 + D); break;
            case OP_JUMPIFEQ:
            case OP_JUMPIFLE:
            case OP_JUMPIFLT:
            case OP_JUMPIFNOTEQ:
            case OP_JUMPIFNOTLE:
            case OP_JUMPIFNOTLT:
                out << " R" << A << " ~ R" << aux << " -> " << (pc + 1 + D);
                break;
            case OP_JUMPXEQKNIL:
                out << " R" << A << (aux >> 31 ? " ~= nil" : " == nil") << " -> " << (pc + 1 + D);
                break;
            case OP_JUMPXEQKB:
                out << " R" << A << (aux >> 31 ? " ~= " : " == ") << ((aux & 1) ? "true" : "false")
                    << " -> " << (pc + 1 + D);
                break;
            case OP_JUMPXEQKN:
            case OP_JUMPXEQKS:
                out << " R" << A << (aux >> 31 ? " ~= " : " == ")
                    << constantToString(bc, p, aux & 0xFFFFFF) << " -> " << (pc + 1 + D);
                break;
            case OP_ADD: case OP_SUB: case OP_MUL: case OP_DIV:
            case OP_MOD: case OP_POW: case OP_IDIV:
                out << " R" << A << " := R" << B << " " << info.name << " R" << C;
                break;
            case OP_ADDK: case OP_SUBK: case OP_MULK: case OP_DIVK:
            case OP_MODK: case OP_POWK: case OP_IDIVK:
                out << " R" << A << " := R" << B << " " << info.name << " "
                    << constantToString(bc, p, uint32_t(C));
                break;
            case OP_SUBRK:
                out << " R" << A << " := " << constantToString(bc, p, uint32_t(B)) << " - R" << C;
                break;
            case OP_DIVRK:
                out << " R" << A << " := " << constantToString(bc, p, uint32_t(B)) << " / R" << C;
                break;
            case OP_AND: case OP_OR:
                out << " R" << A << " := R" << B << " " << info.name << " R" << C;
                break;
            case OP_ANDK: case OP_ORK:
                out << " R" << A << " := R" << B << " " << info.name << " "
                    << constantToString(bc, p, uint32_t(C));
                break;
            case OP_NOT: out << " R" << A << " := not R" << B; break;
            case OP_MINUS: out << " R" << A << " := -R" << B; break;
            case OP_LENGTH: out << " R" << A << " := #R" << B; break;
            case OP_CONCAT: out << " R" << A << " := concat R" << B << "..R" << C; break;
            case OP_NEWTABLE:
                out << " R" << A << " := {} hash=" << (B ? (1 << (B - 1)) : 0) << " array=" << aux;
                break;
            case OP_DUPTABLE: out << " R" << A << " := table template K" << D; break;
            case OP_SETLIST:
                out << " R" << A << "[" << aux << "..] := R" << B << " n=" << (C ? C - 1 : -1);
                break;
            case OP_FORNPREP: out << " R" << A << " -> " << (pc + 1 + D); break;
            case OP_FORNLOOP: out << " R" << A << " -> " << (pc + 1 + D); break;
            case OP_FORGLOOP:
                out << " R" << A << " vars=" << (aux & 0xFF) << (aux >> 31 ? " (ipairs)" : "")
                    << " -> " << (pc + 1 + D);
                break;
            case OP_FORGPREP:
            case OP_FORGPREP_INEXT:
            case OP_FORGPREP_NEXT:
                out << " R" << A << " -> " << (pc + 1 + D);
                break;
            case OP_GETVARARGS: out << " R" << A << " n=" << (B ? B - 1 : -1); break;
            case OP_PREPVARARGS: out << " numparams=" << A; break;
            case OP_CAPTURE: {
                static const char* kinds[] = {"VAL", "REF", "UPVAL"};
                out << " " << (A < 3 ? kinds[A] : "?") << " " << B;
                break;
            }
            case OP_FASTCALL:
            case OP_FASTCALL1:
            case OP_FASTCALL2:
            case OP_FASTCALL2K:
            case OP_FASTCALL3: {
                const char* n = builtinName(A);
                out << " builtin=" << A;
                if (n) out << " (" << n << ")";
                out << " -> " << (pc + 1 + C);
                break;
            }
            case OP_FASTPCALL: {
                static const char* pf[] = {"pcall", "xpcall"};
                out << " " << (A < 2 ? pf[A] : "?") << " nargs=" << B
                    << " -> " << (pc + 1 + C);
                break;
            }
            case OP_COVERAGE: out << " hits=" << E; break;
            default:
                switch (info.fmt) {
                    case Fmt::A: out << " " << A; break;
                    case Fmt::AB: out << " " << A << " " << B; break;
                    case Fmt::ABC: out << " " << A << " " << B << " " << C; break;
                    case Fmt::AD: case Fmt::AsD: out << " " << A << " " << D; break;
                    case Fmt::sD: out << " " << D; break;
                    case Fmt::E: out << " " << E; break;
                    case Fmt::None: break;
                }
                if (op >= OP__COUNT) out << " (raw 0x" << std::hex << insn << std::dec << ")";
        }
        out << "\n";
        pc += 1 + (info.aux ? 1 : 0);
    }
}

}  // namespace luaudec
