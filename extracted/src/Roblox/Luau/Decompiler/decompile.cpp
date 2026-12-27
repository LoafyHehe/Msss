// Luau decompiler: expression reconstruction + control-flow structuring.
//
// Per proto the pipeline is:
//   1. decode instructions into a pc-indexed table (aux folded into the entry)
//   2. resolve jump targets
//   3. CFG liveness, so a definition that outlives its basic block becomes a
//      real binding instead of being inlined away
//   4. walk the code recursively, propagating an ast::ExprP per register and
//      building ast::Stat nodes
//
// Registers hold syntax nodes, not rendered text, so structural questions
// (method call vs call, side-effect freedom, operator precedence, table layout)
// are answered by inspecting the tree instead of searching strings.
#include "decompile.h"

#include <algorithm>
#include <bitset>
#include <cctype>
#include <cstdio>
#include <cstdlib>
#include <cstring>
#include <set>
#include <sstream>
#include <unordered_map>
#include <unordered_set>
#include <string>
#include <vector>

#include <mutex>

#include "DecompilerAst.h"
#include "disasm.h"
#include "opcodes.h"
#include "opdecode.h"

namespace luaudec {
namespace {

namespace A = ast;
using A::Block;
using A::ExprP;
using A::StatP;

// Luau register operands are a single byte, so a proto can never touch more.
constexpr size_t kMaxRegs = 256;

bool isIdent(const std::string& s) {
    if (s.empty() || !(std::isalpha((unsigned char)s[0]) || s[0] == '_')) return false;
    for (char c : s)
        if (!(std::isalnum((unsigned char)c) || c == '_')) return false;
    static const std::set<std::string> kw = {
        "and",  "break", "do",    "else",  "elseif", "end",   "false", "for",
        "function", "if", "in",   "local", "nil",    "not",   "or",    "repeat",
        "return", "then", "true", "until", "while"};
    return kw.find(s) == kw.end();
}

struct Instr {
    uint8_t op = 0;
    int A = 0, B = 0, C = 0, D = 0, E = 0;
    uint32_t aux = 0;
    size_t len = 1;
    size_t target = 0;
    bool branches = false;
    bool conditional = false;
};

StatP stat(A::StatKind k) {
    auto s = std::make_shared<A::Stat>();
    s->kind = k;
    return s;
}
StatP comment(const std::string& text) {
    StatP s = stat(A::StatKind::Comment);
    s->text = text;
    return s;
}

static bool pureOperandOp(uint8_t op);

// Registers written / read by one instruction.  Over-approximating the read set
// is safe here: it only costs an extra named local in the output.
void regEffects(const Instr& in, int maxstack, std::vector<int>& defs, std::vector<int>& uses) {
    defs.clear();
    uses.clear();
    auto def = [&](int r) { defs.push_back(r); };
    auto use = [&](int r) { uses.push_back(r); };

    switch (in.op) {
        case OP_LOADNIL: case OP_LOADB: case OP_LOADN: case OP_LOADK:
        case OP_LOADKX: case OP_GETGLOBAL: case OP_GETIMPORT: case OP_GETUPVAL:
        case OP_NEWTABLE: case OP_DUPTABLE: case OP_NEWCLOSURE: case OP_DUPCLOSURE:
            def(in.A);
            break;
        case OP_MOVE: case OP_NOT: case OP_MINUS: case OP_LENGTH:
        case OP_GETTABLEKS: case OP_GETTABLEN:
        case OP_ADDK: case OP_SUBK: case OP_MULK: case OP_DIVK:
        case OP_MODK: case OP_POWK: case OP_IDIVK: case OP_ANDK: case OP_ORK:
            def(in.A);
            use(in.B);
            break;
        case OP_GETTABLE:
        case OP_ADD: case OP_SUB: case OP_MUL: case OP_DIV: case OP_MOD:
        case OP_POW: case OP_IDIV: case OP_AND: case OP_OR:
            def(in.A);
            use(in.B);
            use(in.C);
            break;
        case OP_SUBRK: case OP_DIVRK:
            def(in.A);
            use(in.C);
            break;
        case OP_CONCAT:
            def(in.A);
            for (int r = in.B; r <= in.C; ++r) use(r);
            break;
        case OP_SETGLOBAL: case OP_SETUPVAL:
            use(in.A);
            break;
        case OP_SETTABLE:
            use(in.A); use(in.B); use(in.C);
            break;
        case OP_SETTABLEKS: case OP_SETTABLEN:
            use(in.A); use(in.B);
            break;
        case OP_NAMECALL:
            def(in.A); def(in.A + 1);
            use(in.B);
            break;
        case OP_CALL:
        case OP_CALLFB: {
            int nargs = in.B - 1, nres = in.C - 1;
            use(in.A);
            if (nargs < 0) { for (int r = in.A + 1; r < maxstack; ++r) use(r); }
            else { for (int i = 0; i < nargs; ++i) use(in.A + 1 + i); }
            if (nres < 0) { for (int r = in.A; r < maxstack; ++r) def(r); }
            else { for (int i = 0; i < nres; ++i) def(in.A + i); }
            break;
        }
        case OP_RETURN: {
            int n = in.B - 1;
            if (n < 0) { for (int r = in.A; r < maxstack; ++r) use(r); }
            else { for (int i = 0; i < n; ++i) use(in.A + i); }
            break;
        }
        case OP_GETVARARGS: {
            int n = in.B - 1;
            if (n < 0) { for (int r = in.A; r < maxstack; ++r) def(r); }
            else { for (int i = 0; i < n; ++i) def(in.A + i); }
            break;
        }
        case OP_SETLIST: {
            use(in.A);
            int n = in.C - 1;
            if (n < 0) { for (int r = in.B; r < maxstack; ++r) use(r); }
            else { for (int i = 0; i < n; ++i) use(in.B + i); }
            break;
        }
        case OP_JUMPIF: case OP_JUMPIFNOT:
        case OP_JUMPXEQKNIL: case OP_JUMPXEQKB: case OP_JUMPXEQKN: case OP_JUMPXEQKS:
            use(in.A);
            break;
        case OP_JUMPIFEQ: case OP_JUMPIFLE: case OP_JUMPIFLT:
        case OP_JUMPIFNOTEQ: case OP_JUMPIFNOTLE: case OP_JUMPIFNOTLT:
            use(in.A);
            use(int(in.aux));
            break;
        case OP_FORNPREP: case OP_FORNLOOP:
            use(in.A); use(in.A + 1); use(in.A + 2);
            def(in.A + 2);
            break;
        case OP_FORGPREP: case OP_FORGPREP_INEXT: case OP_FORGPREP_NEXT:
            use(in.A); use(in.A + 1); use(in.A + 2);
            break;
        case OP_FORGLOOP: {
            use(in.A); use(in.A + 1); use(in.A + 2);
            int nvars = int(in.aux & 0xFF);
            for (int i = 0; i < nvars; ++i) def(in.A + 3 + i);
            break;
        }
        case OP_CAPTURE:
            if (in.A == 0 || in.A == 1) use(in.B);  // VAL / REF capture a register
            break;
        default:
            break;
    }
}

// Shared across every proto so nested functions never shadow an outer name.
// `next` remembers how far each prefix has been probed; without it every
// allocation rescanned from 1 and naming became quadratic in the local count.
struct NamePool {
    std::unordered_set<std::string> used;
    std::unordered_map<std::string, int> next;
};

class ProtoDecompiler {
public:
    ProtoDecompiler(const Bytecode& bc, const Proto& p, int depth, NamePool& names,
                    std::vector<std::string> upvalNames = {})
        : bc_(bc), p_(p), depth_(depth), names_(names),
          upvals_(std::move(upvalNames)) {}

    Block run();

private:
    const Bytecode& bc_;
    const Proto& p_;
    int depth_;
    NamePool& names_;
    std::vector<std::string> upvals_;  // resolved names, by upvalue index

    std::vector<Instr> ins_;
    std::vector<bool> isStart_;
    std::vector<bool> jumpTarget_;
    std::vector<int> blockId_;
    std::vector<int> defReads_;
    std::vector<bool> defEscapes_;
    std::vector<std::bitset<kMaxRegs>> liveIn_;
    size_t curPc_ = 0;
    size_t loopExit_ = SIZE_MAX;  // pc just past the innermost loop
    // Per-pc set of registers that carry a value across an enclosing loop's
    // back edge.  Such a def is read again by the next iteration, so it must
    // stay bound to one name -- inlining it would lose the carry.
    std::vector<std::bitset<kMaxRegs>> carriedAt_;
    int multretBase_ = -1;        // base register of the last multret producer
    std::vector<ExprP> tableNode_;   // constructor a register was built from
    std::vector<size_t> tableDefPc_; // where that constructor was created
    std::vector<char> regKindStable_; // every def of this register has one flavour
    // regEffects is pure, so decode it once per instruction instead of
    // recomputing it on every analysis pass.
    std::vector<std::vector<int>> effDefs_, effUses_;

    std::vector<ExprP> reg_;
    std::vector<std::string> regName_;
    // Registers declareEscaping pre-named for a cross-branch (live-out) binding.
    // Their name must survive the inline-and-clear optimisation, or the final
    // write in one arm loses the shared binding and mints a stray local.
    std::vector<bool> hoisted_;

    void decode();
    void analyseLiveness();

    ExprP constantExpr(uint32_t idx) const;
    std::string constantString(uint32_t idx) const;

    ExprP& R(int i) {
        if (i < 0) i = 0;
        if (size_t(i) >= reg_.size()) reg_.resize(i + 1);
        return reg_[i];
    }
    ExprP use(int i) {
        ExprP& e = R(i);
        return e ? e : A::nil();
    }
    std::string name(int i) {
        if (size_t(i) >= regName_.size()) regName_.resize(i + 1);
        return regName_[i];
    }
    void setName(int i, const std::string& n) {
        if (size_t(i) >= regName_.size()) regName_.resize(i + 1);
        regName_[i] = n;
    }
    bool hoisted(int i) const { return size_t(i) < hoisted_.size() && hoisted_[i]; }
    void setHoisted(int i, bool v) {
        if (size_t(i) >= hoisted_.size()) hoisted_.resize(i + 1, false);
        hoisted_[i] = v;
    }
    ExprP upvalueRef(int index) const {
        if (index >= 0 && size_t(index) < upvals_.size() && !upvals_[index].empty())
            return A::name(upvals_[index]);
        return A::upvalue(index);
    }
    // Forces a register to have a stable name so a child closure can
    // capture it; a pending expression is materialised here.
    std::string bindName(int reg, Block& out);
    std::string uniqueName(const std::string& base);
    // The locvars debug table records the source name of every local, scoped by
    // pc range.  Using it turns v15/k6/k7 back into count/k/v.
    std::string debugLocalName(int reg, size_t pc) const {
        for (const LocalVar& lv : p_.locvars)
            if (int(lv.reg) == reg && pc >= lv.startpc && pc < lv.endpc) {
                const std::string& nm = bc_.str(lv.nameIndex);
                if (!nm.empty()) return nm;
            }
        return std::string();
    }
    std::string suggestName(const ExprP& e);

    void assign(int reg, ExprP value, Block& out);
    void declareEscaping(size_t from, size_t to, Block& out);

    // A name minted inside a nested block is scoped to that block.  Snapshot the
    // register state around the emission so those names do not stay current
    // afterwards -- otherwise a later sibling assigns to an out-of-scope
    // identifier, which Lua turns into a global.  Registers that legitimately
    // outlive the block were named by declareEscaping *before* the snapshot, so
    // they survive the restore.
    void emitNested(size_t from, size_t to, Block& body) {
        std::vector<std::string> savedNames = regName_;
        std::vector<ExprP> savedRegs = reg_;
        emitRange(from, to, body);
        regName_ = savedNames;
        reg_ = savedRegs;
    }
    ExprP condition(const Instr& in, bool invert);
    // True when `target` is a RETURN carrying no values, i.e. the branch is
    // an early exit rather than unstructured control flow.
    bool returnsAt(size_t target) const {
        if (target >= ins_.size()) return true;   // falls off the end
        return isStart_[target] && ins_[target].op == OP_RETURN &&
               ins_[target].B == 1;
    }
    // A forward branch target that begins a straight-line `return <values>`
    // block -- pure value-producing ops then a RETURN, with nothing else
    // branching into the middle -- is a guard-clause body.  Returns the pc just
    // past the RETURN, or 0 when the target is not such a block.  Lets a
    // value-carrying or nested short-circuit guard reconstruct as
    // `if cond then return ... end` instead of stranding the return after the
    // condition eval (which the plain if path would otherwise structure as the
    // then-body, orphaning the real function body).
    size_t valueReturnEnd(size_t target) const {
        if (target >= ins_.size() || !isStart_[target]) return 0;
        size_t q = target;
        for (int steps = 0; steps < 16 && q < ins_.size(); ++steps) {
            if (!isStart_[q]) return 0;
            if (q != target && jumpTarget_[q]) return 0;
            const Instr& n = ins_[q];
            if (n.op == OP_RETURN) return q + n.len;
            if (n.branches || !pureOperandOp(n.op)) return 0;
            q += n.len;
        }
        return 0;
    }
    std::shared_ptr<A::FunctionBody> closureBody(uint32_t protoIndex,
                                                const std::vector<std::string>& upvalNames);
    void emitRange(size_t from, size_t to, Block& out);
    size_t emitStatement(size_t pc, Block& out);
};

void ProtoDecompiler::decode() {
    size_t n = p_.code.size();
    ins_.assign(n, Instr{});
    isStart_.assign(n, false);
    jumpTarget_.assign(n + 1, false);

    for (size_t pc = 0; pc < n;) {
        uint32_t w = p_.code[pc];
        Instr in;
        in.op = INSN_OP(w);
        in.A = INSN_A(w);
        in.B = INSN_B(w);
        in.C = INSN_C(w);
        in.D = INSN_D(w);
        in.E = INSN_E(w);
        const OpInfo& info = opInfo(in.op);
        in.len = 1 + (info.aux ? 1 : 0);
        if (info.aux && pc + 1 < n) in.aux = p_.code[pc + 1];

        switch (in.op) {
            case OP_JUMP:
            case OP_JUMPBACK:
                in.branches = true;
                in.target = size_t(long(pc) + 1 + in.D);
                break;
            case OP_JUMPX:
                in.branches = true;
                in.target = size_t(long(pc) + 1 + in.E);
                break;
            case OP_JUMPIF:
            case OP_JUMPIFNOT:
                in.branches = in.conditional = true;
                in.target = size_t(long(pc) + 1 + in.D);
                break;
            // NOTE: for jumps carrying an AUX word the offset is measured from
            // pc + 1; the aux word counts inside the jump distance.
            case OP_JUMPIFEQ:
            case OP_JUMPIFLE:
            case OP_JUMPIFLT:
            case OP_JUMPIFNOTEQ:
            case OP_JUMPIFNOTLE:
            case OP_JUMPIFNOTLT:
            case OP_JUMPXEQKNIL:
            case OP_JUMPXEQKB:
            case OP_JUMPXEQKN:
            case OP_JUMPXEQKS:
                in.branches = in.conditional = true;
                in.target = size_t(long(pc) + 1 + in.D);
                break;
            case OP_FORNPREP:
            case OP_FORNLOOP:
            case OP_FORGPREP:
            case OP_FORGPREP_INEXT:
            case OP_FORGPREP_NEXT:
            case OP_FORGLOOP:
                in.branches = true;
                in.target = size_t(long(pc) + 1 + in.D);
                break;
            default:
                break;
        }
        ins_[pc] = in;
        isStart_[pc] = true;
        pc += in.len;
    }
    for (size_t pc = 0; pc < n; ++pc)
        if (isStart_[pc] && ins_[pc].branches && ins_[pc].target <= n)
            jumpTarget_[ins_[pc].target] = true;

    // A register the compiler reuses for, say, a closure and later a string
    // must not keep a closure-flavoured name: `fn8 = "text"` reads as a bug.
    // Record which registers hold one kind of value throughout.
    effDefs_.assign(n, {});
    effUses_.assign(n, {});
    for (size_t pc = 0; pc < n; ++pc)
        if (isStart_[pc]) regEffects(ins_[pc], int(p_.maxstacksize) + 1, effDefs_[pc], effUses_[pc]);

    regKindStable_.assign(kMaxRegs, 1);
    std::vector<int> seen(kMaxRegs, -1);
    for (size_t pc = 0; pc < n; ++pc) {
        if (!isStart_[pc]) continue;
        uint8_t op = ins_[pc].op;
        int kind = 0;
        if (op == OP_NEWCLOSURE || op == OP_DUPCLOSURE) kind = 1;
        else if (op == OP_NEWTABLE || op == OP_DUPTABLE) kind = 2;
        const std::vector<int>& ds = effDefs_[pc];
        for (int r : ds) {
            if (r < 0 || r >= int(kMaxRegs)) continue;
            if (seen[r] == -1) seen[r] = kind;
            else if (seen[r] != kind) regKindStable_[r] = 0;
        }
    }
}

// Backward dataflow over the CFG.  A linear scan cannot see that both arms of
// an if/else write the same register on different paths, and would drop the
// then-arm's assignment as dead.
void ProtoDecompiler::analyseLiveness() {
    size_t n = ins_.size();
    blockId_.assign(n, 0);
    defReads_.assign(n, 0);
    defEscapes_.assign(n, false);
    if (n == 0) return;

    std::vector<char> leader(n + 1, 0);
    leader[0] = 1;
    for (size_t pc = 0; pc < n; ++pc) {
        if (!isStart_[pc]) continue;
        const Instr& in = ins_[pc];
        if (in.branches) {
            if (in.target < n) leader[in.target] = 1;
            if (pc + in.len < n) leader[pc + in.len] = 1;
        }
    }
    std::vector<size_t> blockStart;
    int blk = -1;
    for (size_t pc = 0; pc < n; ++pc) {
        if (leader[pc] && isStart_[pc]) {
            ++blk;
            blockStart.push_back(pc);
        }
        blockId_[pc] = blk < 0 ? 0 : blk;
    }
    if (blockStart.empty()) blockStart.push_back(0);
    const size_t nb = blockStart.size();
    std::vector<size_t> blockEnd(nb);
    for (size_t b = 0; b < nb; ++b) blockEnd[b] = (b + 1 < nb) ? blockStart[b + 1] : n;

    std::vector<std::vector<int>> succ(nb);
    for (size_t b = 0; b < nb; ++b) {
        size_t last = blockStart[b];
        for (size_t q = blockStart[b]; q < blockEnd[b]; ++q)
            if (isStart_[q]) last = q;
        if (!isStart_[last]) continue;
        const Instr& in = ins_[last];
        size_t fall = last + in.len;
        auto add = [&](size_t t) {
            if (t < n) succ[b].push_back(blockId_[t]);
        };
        switch (in.op) {
            case OP_RETURN: break;
            case OP_JUMP: case OP_JUMPX: case OP_JUMPBACK: add(in.target); break;
            default:
                if (in.branches) { add(in.target); add(fall); }
                else add(fall);
        }
    }

    const int maxstack = int(p_.maxstacksize) + 1;
    std::vector<std::bitset<kMaxRegs>> useB(nb), defB(nb), liveIn(nb), liveOut(nb);
    std::vector<int> defs, uses;
    auto inRange = [](int r) { return r >= 0 && r < int(kMaxRegs); };

    for (size_t b = 0; b < nb; ++b)
        for (size_t pc = blockStart[b]; pc < blockEnd[b]; ++pc) {
            if (!isStart_[pc]) continue;
            for (int r : effUses_[pc])
                if (inRange(r) && !defB[b].test(r)) useB[b].set(r);
            for (int r : effDefs_[pc])
                if (inRange(r)) defB[b].set(r);
        }

    bool changed = true;
    size_t rounds = 0;
    while (changed && rounds++ < nb + 8) {
        changed = false;
        for (size_t i = nb; i-- > 0;) {
            std::bitset<kMaxRegs> out;
            for (int s : succ[i]) out |= liveIn[s];
            std::bitset<kMaxRegs> in = useB[i] | (out & ~defB[i]);
            if (out != liveOut[i] || in != liveIn[i]) {
                liveOut[i] = out;
                liveIn[i] = in;
                changed = true;
            }
        }
    }
    liveIn_ = liveIn;

    // Loop-carried registers.  A backward branch marks a loop whose body is the
    // contiguous pc range [target, branch].  A register written in that range
    // and already live at the header is read by a later iteration.  OR-ing per
    // pc makes nested loops fall out for free.
    carriedAt_.assign(ins_.size(), std::bitset<kMaxRegs>());
    for (size_t pc = 0; pc < ins_.size(); ++pc) {
        if (!isStart_[pc] || !ins_[pc].branches) continue;
        size_t head = ins_[pc].target;
        if (head > pc || head >= ins_.size()) continue;   // forward branch
        size_t end = pc + ins_[pc].len;
        if (blockId_[head] < 0 || size_t(blockId_[head]) >= liveIn_.size()) continue;
        const std::bitset<kMaxRegs>& atHead = liveIn_[blockId_[head]];
        std::bitset<kMaxRegs> carried;
        for (size_t q = head; q < end; ++q) {
            if (!isStart_[q]) continue;
            for (int r : effDefs_[q])
                if (r >= 0 && r < int(kMaxRegs) && atHead.test(r)) carried.set(r);
        }
        if (carried.none()) continue;
        for (size_t q = head; q < end; ++q) carriedAt_[q] |= carried;
    }

    // NOTE: propagation deliberately stops at the basic block.  Widening it to
    // a chain of blocks joined by a single edge in both directions was tried
    // and is unsatisfiable by construction here: a leader is created both at
    // every jump target and after every branch, so a block either ends in a
    // branch (a conditional has two successors; an unconditional jump does not
    // land on b+1) or ends because its successor is a jump target -- which
    // gives that successor a second predecessor.  Going further needs real
    // reaching-definitions, not a structural shortcut.

    // Set LUAUDEC_DIAG to report why definitions fail to propagate.
    const bool diag = std::getenv("LUAUDEC_DIAG") != nullptr;
    size_t nMultiPred = 0;
    if (diag) {
        std::vector<int> predCount(nb, 0);
        for (size_t b = 0; b < nb; ++b)
            for (int s : succ[b])
                if (s >= 0 && size_t(s) < nb) ++predCount[s];
        for (size_t b = 0; b < nb; ++b)
            if (predCount[b] > 1) ++nMultiPred;
    }
    size_t dInline = 0, dDead = 0, dEscLive = 0, dEscDep = 0;

    std::vector<int> d2, u2;
    for (size_t pc = 0; pc < n; ++pc) {
        if (!isStart_[pc]) continue;
        const std::vector<int>& defs0 = effDefs_[pc];
        if (defs0.size() != 1) continue;
        int r = defs0[0];
        if (!inRange(r)) continue;
        const std::vector<int>& deps = effUses_[pc];

        int b = blockId_[pc];
        int reads = 0;
        bool redefinedInBlock = false, depClobbered = false, consumed = false;
        for (size_t q = pc + ins_[pc].len; q < blockEnd[b]; ++q) {
            if (!isStart_[q]) continue;
            const std::vector<int>& d2 = effDefs_[q];
            const std::vector<int>& u2 = effUses_[q];
            bool readsHere = false;
            for (int ur : u2)
                if (ur == r) {
                    ++reads;
                    readsHere = true;
                }
            // Only writes that happen *before* the value is consumed can
            // invalidate it.  An instruction reads its operands before writing
            // its result, so `r = r.field` -- which both reads and kills r --
            // must not count as clobbering its own dependency, and neither does
            // anything after the value has already been used.
            if (!consumed && !readsHere) {
                for (int dr : d2)
                    for (int dep : deps)
                        if (dr == dep) depClobbered = true;
            }
            if (readsHere) consumed = true;
            bool kills = false;
            for (int dr : d2)
                if (dr == r) kills = true;
            if (kills) { redefinedInBlock = true; break; }
        }
        defReads_[pc] = reads;
        // last write to r in the block, and r is still live on exit
        bool escLive = !redefinedInBlock && liveOut[b].test(r);
        defEscapes_[pc] = escLive || depClobbered;
        if (diag) {
            if (depClobbered) ++dEscDep;
            else if (escLive) ++dEscLive;
            else if (reads == 1) ++dInline;
            else ++dDead;
        }
    }

    // ---- cross-block propagation: reaching definitions + dominance -------
    // The block-local rule above is conservative: a value read in a later block
    // is marked escaping even when exactly one use exists and the defining
    // block dominates it.  This pass only ever *relaxes* that, and bails out
    // wholesale on anything it cannot prove, so the verified block-local
    // behaviour is the floor.
    size_t dProp = 0;
    if (nb > 1 && nb <= 2000) {
        std::vector<std::vector<int>> preds(nb);
        for (size_t b = 0; b < nb; ++b)
            for (int s : succ[b])
                if (s >= 0 && size_t(s) < nb) preds[s].push_back(int(b));

        // dominators: dom[b] = {b} union intersection of dom[preds]
        const size_t W = (nb + 63) / 64;
        std::vector<uint64_t> dom(nb * W, ~0ull);
        for (size_t w = 0; w < W; ++w) dom[w] = 0;
        dom[0] = 1ull;
        bool changedDom = true;
        size_t domRounds = 0;
        std::vector<uint64_t> tmp(W);
        while (changedDom && domRounds++ < nb + 8) {
            changedDom = false;
            for (size_t b = 1; b < nb; ++b) {
                bool first = true;
                for (int pb : preds[b]) {
                    if (first) {
                        for (size_t w = 0; w < W; ++w) tmp[w] = dom[size_t(pb) * W + w];
                        first = false;
                    } else {
                        for (size_t w = 0; w < W; ++w) tmp[w] &= dom[size_t(pb) * W + w];
                    }
                }
                if (first)
                    for (size_t w = 0; w < W; ++w) tmp[w] = 0;
                tmp[b / 64] |= 1ull << (b % 64);
                for (size_t w = 0; w < W; ++w)
                    if (dom[b * W + w] != tmp[w]) {
                        dom[b * W + w] = tmp[w];
                        changedDom = true;
                    }
            }
        }
        auto dominates = [&](size_t a, size_t b) {
            return ((dom[b * W + a / 64] >> (a % 64)) & 1ull) != 0;
        };

        // reaching definitions, three-valued: -1 none, -2 several, else def pc
        const int RD_NONE = -1, RD_MULTI = -2;
        std::vector<int> rin(nb * kMaxRegs, RD_NONE), rout(nb * kMaxRegs, RD_NONE);
        std::vector<int> cur(kMaxRegs);
        bool converged = false;
        for (size_t round = 0; round < 24 && !converged; ++round) {
            converged = true;
            for (size_t b = 0; b < nb; ++b) {
                for (size_t r = 0; r < kMaxRegs; ++r) {
                    int m = RD_NONE;
                    bool first = true;
                    for (int pb : preds[b]) {
                        int v = rout[size_t(pb) * kMaxRegs + r];
                        if (v == RD_NONE) continue;  // undefined on that path
                        if (first) { m = v; first = false; }
                        else if (m != v) m = RD_MULTI;
                    }
                    if (rin[b * kMaxRegs + r] != m) {
                        rin[b * kMaxRegs + r] = m;
                        converged = false;
                    }
                }
                for (size_t r = 0; r < kMaxRegs; ++r) cur[r] = rin[b * kMaxRegs + r];
                for (size_t q = blockStart[b]; q < blockEnd[b]; ++q) {
                    if (!isStart_[q]) continue;
                    for (int dr : effDefs_[q])
                        if (dr >= 0 && dr < int(kMaxRegs)) cur[dr] = int(q);
                }
                for (size_t r = 0; r < kMaxRegs; ++r)
                    if (rout[b * kMaxRegs + r] != cur[r]) {
                        rout[b * kMaxRegs + r] = cur[r];
                        converged = false;
                    }
            }
        }

        if (converged) {
            // du-chains: attribute every use to its unique reaching definition
            std::vector<int> useCnt(n, 0);
            std::vector<size_t> useAt(n, 0);
            for (size_t b = 0; b < nb; ++b) {
                for (size_t r = 0; r < kMaxRegs; ++r) cur[r] = rin[b * kMaxRegs + r];
                for (size_t q = blockStart[b]; q < blockEnd[b]; ++q) {
                    if (!isStart_[q]) continue;
                    for (int ur : effUses_[q])  // reads resolve before writes
                        if (ur >= 0 && ur < int(kMaxRegs) && cur[ur] >= 0) {
                            ++useCnt[size_t(cur[ur])];
                            useAt[size_t(cur[ur])] = q;
                        }
                    for (int dr : effDefs_[q])
                        if (dr >= 0 && dr < int(kMaxRegs)) cur[dr] = int(q);
                }
            }

            auto isMemRead = [](uint8_t op) {
                return op == OP_GETTABLE || op == OP_GETTABLEKS || op == OP_GETTABLEN ||
                       op == OP_GETGLOBAL || op == OP_GETIMPORT || op == OP_GETUPVAL;
            };
            auto mutatesState = [](uint8_t op) {
                return op == OP_SETTABLE || op == OP_SETTABLEKS || op == OP_SETTABLEN ||
                       op == OP_SETGLOBAL || op == OP_SETUPVAL || op == OP_SETLIST ||
                       op == OP_CALL || op == OP_CALLFB || op == OP_NAMECALL;
            };

            for (size_t pc = 0; pc < n; ++pc) {
                if (!isStart_[pc] || !defEscapes_[pc]) continue;
                regEffects(ins_[pc], maxstack, defs, uses);
                if (defs.size() != 1 || useCnt[pc] != 1) continue;
                int r = defs[0];
                size_t u = useAt[pc];
                // the emitter walks pcs in order, so a use behind the
                // definition cannot pick the value up
                if (u <= pc) continue;
                size_t bd = size_t(blockId_[pc]), bu = size_t(blockId_[u]);
                if (bd == bu || !dominates(bd, bu)) continue;

                uint8_t dop = ins_[pc].op;
                if (dop == OP_CALL || dop == OP_CALLFB || dop == OP_NAMECALL ||
                    dop == OP_NEWCLOSURE || dop == OP_DUPCLOSURE ||
                    dop == OP_GETVARARGS)
                    continue;  // never relocate a side effect

                // Nothing between the definition and its use may overwrite the
                // register or anything the expression reads.  Scanning pcs
                // (rather than CFG paths) is deliberate: it mirrors exactly
                // what the emitter does when it carries the node forward.
                bool blocked = false;
                bool mem = isMemRead(dop);
                for (size_t q = pc + ins_[pc].len; q < u && !blocked; ++q) {
                    if (!isStart_[q]) continue;
                    if (mem && mutatesState(ins_[q].op)) blocked = true;
                    for (int dr : effDefs_[q]) {
                        if (dr == r) blocked = true;
                        for (int dep : effUses_[pc])
                            if (dr == dep) blocked = true;
                    }
                }
                if (blocked) continue;

                defEscapes_[pc] = false;
                defReads_[pc] = 1;
                ++dProp;
            }
        }
    }

    if (diag && n > 2000) {
        std::fprintf(stderr,
                     "proto %u: blocks=%zu multipred=%zu | defs inline=%zu dead=%zu escLive=%zu escDep=%zu propagated=%zu\n",
                     p_.index, nb, nMultiPred, dInline, dDead, dEscLive, dEscDep, dProp);
    }
}

std::string ProtoDecompiler::constantString(uint32_t idx) const {
    if (idx < p_.k.size() && p_.k[idx].type == KType::String)
        return bc_.str(p_.k[idx].stringIndex);
    return "K" + std::to_string(idx);
}

ExprP ProtoDecompiler::constantExpr(uint32_t idx) const {
    if (idx >= p_.k.size()) return A::raw("K?" + std::to_string(idx));
    const Constant& c = p_.k[idx];
    switch (c.type) {
        case KType::Nil: return A::nil();
        case KType::Boolean: return A::boolean(c.boolean);
        case KType::Number: return A::number(c.number);
        case KType::Integer: return A::number(double(c.integer));
        case KType::String: return A::string(bc_.str(c.stringIndex));
        case KType::Import: {
            // an import path is a chain of string constants: build real
            // Global/Index nodes so later passes can pattern-match on it
            std::vector<uint32_t> parts = decodeImport(c.importId);
            ExprP e;
            for (uint32_t part : parts) {
                std::string s = (part < p_.k.size() && p_.k[part].type == KType::String)
                                    ? bc_.str(p_.k[part].stringIndex)
                                    : "K" + std::to_string(part);
                e = e ? A::index(e, A::string(s)) : A::global(s);
            }
            return e ? e : A::raw("<import>");
        }
        case KType::Vector:
            return A::call(A::index(A::global("Vector3"), A::string("new")),
                           {A::number(c.vec[0]), A::number(c.vec[1]), A::number(c.vec[2])});
        default:
            return A::raw(constantToString(bc_, p_, idx));
    }
}

std::string ProtoDecompiler::uniqueName(const std::string& base) {
    // Sanitize first: if the debug info hands us a keyword or a string with
    // non-identifier characters ("(for index)" style compiler synthetics,
    // obfuscated "end"/"then"/etc.), rewrite to a safe form BEFORE dedup so
    // every downstream emitter sees a valid identifier.
    std::string b;
    if (base.empty()) {
        b = "v";
    } else if (isIdent(base)) {
        b = base;
    } else {
        // Keep the informational value where we can: filter to [A-Za-z0-9_],
        // ensure a leading non-digit, and if the result is still empty or a
        // keyword append '_' until it isn't.
        for (char c : base) {
            if (std::isalnum((unsigned char)c) || c == '_') b += c;
            else if (c == ' ' || c == '(' || c == ')') { /* drop */ }
            else b += '_';
        }
        if (b.empty() || std::isdigit((unsigned char)b[0])) b.insert(b.begin(), '_');
        while (!isIdent(b)) b += '_';
    }

    bool generic = (b == "v" || b == "t" || b == "fn" || b == "i" || b == "k");
    // a descriptive name may use itself when still free
    if (!generic && names_.used.insert(b).second) return b;
    int& next = names_.next[b];
    for (;;) {
        std::string cand = b + std::to_string(++next);
        if (names_.used.insert(cand).second) return cand;
    }
}

// Picks a readable identifier by matching the shape of the bound expression --
// a Call whose callee is Instance.new / :GetService with a string argument, or
// a field access -- rather than searching rendered text for substrings.
std::string ProtoDecompiler::suggestName(const ExprP& e) {
    if (!e) return "v";
    switch (e->kind) {
        case A::ExprKind::Table: return "t";
        case A::ExprKind::Function:
            if (e->func && !e->func->name.empty()) return e->func->name;
            return "fn";
        case A::ExprKind::Index:
            if (e->b && e->b->kind == A::ExprKind::String && isIdent(e->b->str))
                return e->b->str;
            return "v";
        case A::ExprKind::MethodCall: {
            static const std::set<std::string> byArg = {"GetService", "WaitForChild",
                                                        "FindFirstChild"};
            if (byArg.count(e->method) && !e->args.empty() &&
                e->args[0]->kind == A::ExprKind::String && isIdent(e->args[0]->str))
                return e->args[0]->str;
            return "v";
        }
        case A::ExprKind::Call: {
            // Instance.new("Sound") -> Sound ; require(x) -> the module name
            const ExprP& callee = e->a;
            if (callee && callee->kind == A::ExprKind::Index && callee->b &&
                callee->b->kind == A::ExprKind::String && callee->b->str == "new" &&
                !e->args.empty() && e->args[0]->kind == A::ExprKind::String &&
                isIdent(e->args[0]->str))
                return e->args[0]->str;
            return "v";
        }
        default:
            return "v";
    }
}

std::string ProtoDecompiler::bindName(int reg, Block& out) {
    if (!name(reg).empty()) return name(reg);
    ExprP v = use(reg);
    std::string nm = uniqueName(suggestName(v));
    setName(reg, nm);
    StatP s = stat(A::StatKind::LocalDecl);
    s->names = {nm};
    if (v->kind == A::ExprKind::Function && v->func) {
        s->func = v->func;
        s->func->name = nm;
    } else {
        s->values = {v};
    }
    out.push_back(s);
    R(reg) = A::name(nm);
    return nm;
}

void ProtoDecompiler::assign(int reg, ExprP value, Block& out) {
    if (!value) value = A::nil();

    // A closure the compiler gave a name is a named function in the source, so
    // it gets its own binding even when its only use is an immediate call --
    // otherwise it renders as `(function() ... end)()`.  Genuinely anonymous
    // closures (callbacks to pcall, task.spawn) still inline at the call site.
    bool namedClosure = value->kind == A::ExprKind::Function && value->func &&
                        !value->func->name.empty();
    // A loop-carried def is read by the next iteration; that read is not in
    // defReads_, so without this it looks single-use and gets inlined away.
    bool carried = curPc_ < carriedAt_.size() && size_t(reg) < kMaxRegs &&
                   carriedAt_[curPc_].test(reg);
    bool inlineable = curPc_ < defReads_.size() && defReads_[curPc_] == 1 &&
                      !defEscapes_[curPc_] && !namedClosure && !carried;
    bool dead = curPc_ < defReads_.size() && defReads_[curPc_] == 0 &&
                !defEscapes_[curPc_] && !value->hasSideEffects() &&
                value->kind != A::ExprKind::Function && !carried;

    // Checked before the named-register case on purpose.  A register that once
    // held an escaping value keeps its name, and testing the name first meant
    // every later definition of it became an assignment -- which is what broke
    // accessor chains: `r = game; r = r.Players; r = r.LocalPlayer` came out as
    // three statements instead of one expression.  When the new value dies
    // inside this block nothing outside can observe the register, so it is safe
    // to propagate it and drop the stale binding.
    if (inlineable || dead) {
        // Keep a declareEscaping-hoisted name: the register backs a binding both
        // arms of a branch write and the merge reads, so clearing it here would
        // make the final write in this arm mint a stray local instead of
        // assigning the shared binding.
        if (!hoisted(reg)) setName(reg, "");
        R(reg) = value;
        return;
    }
    // A named closure is a definition, not an update, so a register the
    // compiler reused for several of them needs a fresh binding each time --
    // assigning to the previous name would alias every method to the first one.
    if (!name(reg).empty() && (carried || !namedClosure)) {
        // register backs a binding that outlives this block: assign to it
        StatP s = stat(A::StatKind::Assign);
        s->targets = {A::name(name(reg))};
        s->values = {value};
        out.push_back(s);
        R(reg) = A::name(name(reg));
        return;
    }
    std::string base = suggestName(value);
    if ((base == "fn" || base == "t") && size_t(reg) < regKindStable_.size() &&
        !regKindStable_[reg])
        base = "v";
    std::string dbgNm = debugLocalName(reg, curPc_);
    std::string nm = uniqueName(dbgNm.empty() ? base : dbgNm);
    setName(reg, nm);
    setHoisted(reg, false);   // a genuinely new local supersedes any hoisted binding
    StatP s = stat(A::StatKind::LocalDecl);
    s->names = {nm};
    if (value->kind == A::ExprKind::Function && value->func) {
        s->func = value->func;   // renders as `local function nm(...)`
        s->func->name = nm;
    } else {
        s->values = {value};
    }
    out.push_back(s);
    R(reg) = A::name(nm);
}

void ProtoDecompiler::declareEscaping(size_t from, size_t to, Block& out) {
    if (to >= ins_.size() || blockId_[to] < 0 || size_t(blockId_[to]) >= liveIn_.size()) return;
    const std::bitset<kMaxRegs>& liveAfter = liveIn_[blockId_[to]];

    std::bitset<kMaxRegs> written;
    for (size_t pc = from; pc < to && pc < ins_.size(); ++pc) {
        if (!isStart_[pc]) continue;
        for (int r : effDefs_[pc])
            if (r >= 0 && r < int(kMaxRegs)) written.set(r);
    }

    std::vector<std::string> decl;
    for (size_t r = 0; r < kMaxRegs; ++r) {
        if (!written.test(r) || !liveAfter.test(r)) continue;
        if (!name(int(r)).empty()) continue;
        std::string nm = uniqueName("v");
        setName(int(r), nm);
        setHoisted(int(r), true);
        R(int(r)) = A::name(nm);
        decl.push_back(nm);
    }
    if (!decl.empty()) {
        StatP s = stat(A::StatKind::LocalDecl);
        s->names = decl;
        out.push_back(s);
    }
}

static bool pureOperandOp(uint8_t op) {
    switch (op) {
        case OP_LOADK: case OP_LOADKX: case OP_LOADN: case OP_LOADB:
        case OP_LOADNIL: case OP_MOVE: case OP_GETGLOBAL: case OP_GETIMPORT:
        case OP_GETUPVAL: case OP_GETTABLE: case OP_GETTABLEKS:
        case OP_GETTABLEN: case OP_NOT: case OP_MINUS: case OP_LENGTH:
        case OP_ADD: case OP_SUB: case OP_MUL: case OP_DIV: case OP_MOD:
        case OP_POW: case OP_IDIV: case OP_ADDK: case OP_SUBK:
        case OP_MULK: case OP_DIVK: case OP_MODK: case OP_POWK:
        case OP_IDIVK: case OP_SUBRK: case OP_DIVRK: case OP_CONCAT: case OP_NAMECALL: case OP_CALL: case OP_CALLFB:
            return true;
        default:
            return false;
    }
}

ExprP ProtoDecompiler::condition(const Instr& in, bool invert) {
    auto cmp = [&](const char* t, const char* f, ExprP l, ExprP r) {
        return A::binop(invert ? f : t, l, r);
    };
    switch (in.op) {
        case OP_JUMPIF:
            return invert ? A::unop("not", use(in.A)) : use(in.A);
        case OP_JUMPIFNOT:
            return invert ? use(in.A) : A::unop("not", use(in.A));
        case OP_JUMPIFEQ: return cmp("==", "~=", use(in.A), use(int(in.aux)));
        case OP_JUMPIFNOTEQ: return cmp("~=", "==", use(in.A), use(int(in.aux)));
        case OP_JUMPIFLE: return cmp("<=", ">", use(in.A), use(int(in.aux)));
        case OP_JUMPIFNOTLE: return cmp(">", "<=", use(in.A), use(int(in.aux)));
        case OP_JUMPIFLT: return cmp("<", ">=", use(in.A), use(int(in.aux)));
        case OP_JUMPIFNOTLT: return cmp(">=", "<", use(in.A), use(int(in.aux)));
        case OP_JUMPXEQKNIL: {
            bool ne = (in.aux >> 31) != 0;
            return cmp(ne ? "~=" : "==", ne ? "==" : "~=", use(in.A), A::nil());
        }
        case OP_JUMPXEQKB: {
            bool ne = (in.aux >> 31) != 0;
            return cmp(ne ? "~=" : "==", ne ? "==" : "~=", use(in.A),
                       A::boolean((in.aux & 1) != 0));
        }
        case OP_JUMPXEQKN:
        case OP_JUMPXEQKS: {
            bool ne = (in.aux >> 31) != 0;
            return cmp(ne ? "~=" : "==", ne ? "==" : "~=", use(in.A),
                       constantExpr(in.aux & 0x00FFFFFFu));
        }
        default:
            return A::raw("true --[[unmodelled condition]]");
    }
}

std::shared_ptr<A::FunctionBody> ProtoDecompiler::closureBody(
    uint32_t protoIndex, const std::vector<std::string>& upvalNames) {
    auto fn = std::make_shared<A::FunctionBody>();
    if (protoIndex >= bc_.protos.size()) {
        fn->isVararg = true;
        fn->body.push_back(comment("missing proto " + std::to_string(protoIndex)));
        return fn;
    }
    const Proto& sp = bc_.protos[protoIndex];
    for (int i = 0; i < sp.numparams; ++i) fn->params.push_back("a" + std::to_string(i));
    fn->isVararg = sp.isVararg != 0;
    // The compiler records the source name of every function when debug info
    // survives; prefer it over an invented one.
    if (sp.debugNameIndex) {
        std::string dbg = bc_.str(sp.debugNameIndex);
        if (isIdent(dbg)) fn->name = dbg;
    }

    if (depth_ >= 40) {
        fn->body.push_back(comment("nesting limit reached at proto " +
                                   std::to_string(protoIndex)));
        return fn;
    }
    ProtoDecompiler sub(bc_, sp, depth_ + 1, names_, upvalNames);
    fn->body = sub.run();
    return fn;
}

size_t ProtoDecompiler::emitStatement(size_t pc, Block& out) {
    const Instr& in = ins_[pc];
    curPc_ = pc;
    size_t next = pc + in.len;

    switch (in.op) {
        // no source-level effect.  FASTCALL*/FASTPCALL is a fast path that jumps
        // over the equivalent CALL; the CALL carries the real semantics.
        case OP_NOP: case OP_BREAK: case OP_COVERAGE: case OP_PREPVARARGS:
        case OP_NATIVECALL: case OP_CLOSEUPVALS: case OP_CAPTURE:
        case OP_FASTCALL: case OP_FASTCALL1: case OP_FASTCALL2:
        case OP_FASTCALL2K: case OP_FASTCALL3: case OP_FASTPCALL:
            return next;

        case OP_LOADNIL: assign(in.A, A::nil(), out); return next;
        case OP_LOADB:
            assign(in.A, A::boolean(in.B != 0), out);
            return in.C ? next + in.C : next;
        case OP_LOADN: assign(in.A, A::number(in.D), out); return next;
        case OP_LOADK: assign(in.A, constantExpr(uint32_t(in.D)), out); return next;
        case OP_LOADKX: assign(in.A, constantExpr(in.aux), out); return next;
        case OP_MOVE: assign(in.A, use(in.B), out); return next;

        case OP_GETGLOBAL: assign(in.A, A::global(constantString(in.aux)), out); return next;
        case OP_SETGLOBAL: {
            StatP s = stat(A::StatKind::Assign);
            s->targets = {A::global(constantString(in.aux))};
            s->values = {use(in.A)};
            out.push_back(s);
            return next;
        }
        case OP_GETIMPORT: assign(in.A, constantExpr(uint32_t(in.D)), out); return next;
        case OP_GETUPVAL: assign(in.A, upvalueRef(in.B), out); return next;
        case OP_SETUPVAL: {
            StatP s = stat(A::StatKind::Assign);
            s->targets = {upvalueRef(in.B)};
            s->values = {use(in.A)};
            out.push_back(s);
            return next;
        }

        case OP_GETTABLE: assign(in.A, A::index(use(in.B), use(in.C)), out); return next;
        case OP_GETTABLEKS:
            assign(in.A, A::index(use(in.B), A::string(constantString(in.aux))), out);
            return next;
        case OP_GETTABLEN:
            assign(in.A, A::index(use(in.B), A::number(in.C + 1)), out);
            return next;
        case OP_SETTABLE: case OP_SETTABLEKS: case OP_SETTABLEN: {
            ExprP key = in.op == OP_SETTABLE      ? use(in.C)
                        : in.op == OP_SETTABLEKS  ? A::string(constantString(in.aux))
                                                  : A::number(in.C + 1);
            StatP s = stat(A::StatKind::Assign);
            s->targets = {A::index(use(in.B), key)};
            s->values = {use(in.A)};
            out.push_back(s);
            return next;
        }

        case OP_NEWTABLE:
        case OP_DUPTABLE: {
            // Rebuild a constructor by absorbing the run of stores that follows,
            // together with the pure instructions producing the stored values.
            const int treg = in.A;
            const int maxstack = int(p_.maxstacksize) + 1;
            std::vector<A::TableEntry> entries;

            // DUPTABLE clones a constant template.  For the version-7 form the
            // template carries values as well as keys, and those fields are the
            // bulk of a config table -- dropping them loses most of the source.
            if (in.op == OP_DUPTABLE && uint32_t(in.D) < p_.k.size()) {
                const Constant& tpl = p_.k[uint32_t(in.D)];
                for (size_t i = 0; i < tpl.tableKeys.size(); ++i) {
                    int32_t vi = i < tpl.tableValues.size() ? tpl.tableValues[i] : -1;
                    if (vi < 0) continue;  // filled in at runtime by a store
                    entries.push_back({constantExpr(tpl.tableKeys[i]),
                                       constantExpr(uint32_t(vi))});
                }
            }

            // A store to a key the template already set replaces it rather than
            // appending a duplicate.
            auto upsert = [&entries](ExprP key, ExprP value) {
                if (key && key->kind == A::ExprKind::String) {
                    for (A::TableEntry& en : entries)
                        if (en.key && en.key->kind == A::ExprKind::String &&
                            en.key->str == key->str) {
                            en.value = value;
                            return;
                        }
                }
                entries.push_back({key, value});
            };
            std::vector<int> d2, u2;
            uint32_t arrayNext = 1;
            size_t q = next;

            while (q < ins_.size() && isStart_[q] && !jumpTarget_[q]) {
                const Instr& n2 = ins_[q];
                if (n2.branches) break;

                if ((n2.op == OP_SETTABLEKS || n2.op == OP_SETTABLEN ||
                     n2.op == OP_SETTABLE) && n2.B == treg) {
                    // A table cannot refer to itself inside its own
                    // constructor: `t.__index = t` reads the register while it
                    // still holds the unbound constructor, so folding it yields
                    // `__index = nil` -- which in Lua omits the key entirely and
                    // silently breaks metatable dispatch.  Leave it a statement.
                    if (n2.A == treg || (n2.op == OP_SETTABLE && n2.C == treg))
                        break;
                    ExprP key = n2.op == OP_SETTABLEKS ? A::string(constantString(n2.aux))
                                : n2.op == OP_SETTABLEN ? A::number(n2.C + 1)
                                                        : use(n2.C);
                    upsert(key, use(n2.A));
                    q += n2.len;
                    continue;
                }
                if (n2.op == OP_SETLIST && n2.A == treg && n2.aux == arrayNext) {
                    int count = n2.C - 1;
                    if (count >= 0) {
                        for (int i = 0; i < count; ++i) entries.push_back({nullptr, use(n2.B + i)});
                        arrayNext += uint32_t(count);
                        q += n2.len;
                        continue;
                    }
                    // C == 0 means "up to the top of the stack": the tail comes
                    // from a preceding multret producer, whose base register
                    // marks the last value.  A call or `...` in final position
                    // expands in a Lua constructor, so it renders as itself.
                    if (multretBase_ >= n2.B) {
                        for (int rr = n2.B; rr <= multretBase_; ++rr)
                            entries.push_back({nullptr, use(rr)});
                        q += n2.len;
                    }
                    break;  // nothing can follow a multret expansion
                }

                // only absorb writes to scratch registers above the table that
                // never touch the table itself, so effects can't be reordered
                regEffects(n2, maxstack, d2, u2);
                if (d2.empty()) break;
                bool touches = false;
                for (int r : d2)
                    if (r <= treg) touches = true;
                for (int r : u2)
                    if (r == treg) touches = true;
                if (touches) break;

                // Absorb this only if it feeds a later store into the table.
                // Without the check the fold ran past the end of the
                // constructor and swallowed whole function definitions, which
                // then got emitted before the table they were supposed to
                // follow.
                bool feedsStore = false;
                for (size_t w = q; w < ins_.size() && isStart_[w] && !jumpTarget_[w]; ) {
                    const Instr& n3 = ins_[w];
                    if (n3.branches) break;
                    if (((n3.op == OP_SETTABLEKS || n3.op == OP_SETTABLEN ||
                          n3.op == OP_SETTABLE) && n3.B == treg) ||
                        (n3.op == OP_SETLIST && n3.A == treg)) {
                        feedsStore = true;
                        break;
                    }
                    w += n3.len;
                }
                if (!feedsStore) break;

                size_t saved = curPc_;
                size_t before = out.size();
                size_t adv = emitStatement(q, out);
                curPc_ = saved;
                if (adv <= q) break;

                // A multret producer feeding the SETLIST that closes this
                // constructor must stay an expression: `{1, f()}` relies on the
                // call expanding in final position, which a bound local cannot
                // do.  It has already been emitted as a binding, so undo that
                // and keep the expression in the register instead.
                bool producesMultret = ((n2.op == OP_CALL || n2.op == OP_CALLFB) && n2.C == 0) ||
                                       (n2.op == OP_GETVARARGS && n2.B == 0);
                if (producesMultret && adv < ins_.size() && isStart_[adv] &&
                    ins_[adv].op == OP_SETLIST && ins_[adv].A == treg &&
                    ins_[adv].C == 0 && out.size() == before + 1 &&
                    out[before]->kind == A::StatKind::LocalDecl &&
                    out[before]->values.size() == 1 && !out[before]->func) {
                    ExprP kept = out[before]->values[0];
                    out.resize(before);
                    setName(n2.A, "");
                    R(n2.A) = kept;
                }
                q = adv;
            }
            curPc_ = pc;
            ExprP built = A::table(entries);
            assign(in.A, built, out);
            if (size_t(in.A) < tableNode_.size()) {
                tableNode_[in.A] = built;
                tableDefPc_[in.A] = pc;
            }
            return q;
        }

        case OP_SETLIST: {
            // Not adjacent to its NEWTABLE, so it cannot fold into a
            // constructor; emit the stores it actually performs.
            int count = in.C - 1;
            int last = count >= 0 ? in.B + count - 1 : multretBase_;

            // Adjacency is not the real requirement -- what matters is that the
            // table is still an unbound constructor and this store appends
            // exactly at its end.  Matching `aux` against the entries modelled
            // so far is the check: if anything else touched the table in
            // between, the indices no longer line up and we fall through to
            // plain stores.  This recovers constructors the obfuscator split
            // apart with jump targets.
            ExprP target;
            if (last >= in.B) {
                ExprP live = R(in.A);
                ExprP built = size_t(in.A) < tableNode_.size() ? tableNode_[in.A] : nullptr;
                auto appendsAtEnd = [&](const ExprP& t) {
                    return t && t->kind == A::ExprKind::Table &&
                           in.aux == uint32_t(t->entries.size()) + 1;
                };
                if (name(in.A).empty() && appendsAtEnd(live)) {
                    target = live;  // still an unbound expression
                } else if (appendsAtEnd(built)) {
                    // Already bound to a local.  Folding rewrites that binding
                    // in place, which is only sound if nothing observed the
                    // table in between -- so require that no instruction
                    // between its construction and here reads or rewrites the
                    // register.
                    bool untouched = true;
                    size_t from = tableDefPc_[in.A];
                    from += (from < ins_.size() && isStart_[from]) ? ins_[from].len : 1;
                    std::vector<int> ds, us;
                    std::bitset<kMaxRegs> definedBetween;
                    for (size_t q2 = from; q2 < pc && untouched; ++q2) {
                        if (!isStart_[q2]) continue;
                        regEffects(ins_[q2], int(p_.maxstacksize) + 1, ds, us);
                        for (int rr : us)
                            if (rr == in.A) untouched = false;
                        for (int rr : ds) {
                            if (rr == in.A) untouched = false;
                            if (rr >= 0 && rr < int(kMaxRegs)) definedBetween.set(rr);
                        }
                    }
                    // An appended value produced after the constructor was
                    // emitted is only safe if it inlines.  If it took a binding,
                    // that declaration sits below the constructor, so folding it
                    // in would read a name that does not exist yet.
                    for (int rr = in.B; rr <= last && untouched; ++rr)
                        if (rr >= 0 && rr < int(kMaxRegs) && definedBetween.test(rr) &&
                            !name(rr).empty())
                            untouched = false;
                    if (untouched) target = built;
                }
            }
            if (target) {
                for (int rr = in.B; rr <= last; ++rr)
                    target->entries.push_back({nullptr, use(rr)});
                return next;
            }

            if (last < in.B) {
                out.push_back(comment("array store into " + A::renderExpr(use(in.A)) +
                                      " from register " + std::to_string(in.B) +
                                      " up to the top of the stack"));
                return next;
            }
            uint32_t idx = in.aux;
            for (int rr = in.B; rr <= last; ++rr) {
                StatP s = stat(A::StatKind::Assign);
                s->targets = {A::index(use(in.A), A::number(double(idx++)))};
                s->values = {use(rr)};
                out.push_back(s);
            }
            return next;
        }

        case OP_NEWCLOSURE:
        case OP_DUPCLOSURE: {
            uint32_t protoIdx = 0;
            if (in.op == OP_NEWCLOSURE) {
                if (size_t(in.D) < p_.protos.size()) protoIdx = p_.protos[in.D];
            } else {
                uint32_t k = uint32_t(in.D);
                if (k < p_.k.size() && p_.k[k].type == KType::Closure)
                    protoIdx = p_.k[k].closureProto;
            }
            // The CAPTURE pseudo-instructions after a closure say where each of
            // its upvalues comes from: VAL/REF take a parent register, UPVAL
            // forwards one of our own upvalues.  Resolving them here is what
            // lets the child print `cfg` instead of `upval0`.
            const Proto* sp = protoIdx < bc_.protos.size() ? &bc_.protos[protoIdx] : nullptr;
            std::vector<std::string> upNames;
            std::vector<std::string> notes;
            std::string selfName;  // set when the closure captures its own slot

            size_t q = next;
            for (int slot = 0; q < ins_.size() && isStart_[q] && ins_[q].op == OP_CAPTURE;
                 ++slot) {
                const Instr& cap = ins_[q];
                int kind = cap.A;
                std::string nm;
                const char* how = kind == 0 ? "copy" : (kind == 1 ? "ref" : "upvalue");

                if (kind == 2) {
                    nm = (size_t(cap.B) < upvals_.size() && !upvals_[cap.B].empty())
                             ? upvals_[cap.B]
                             : "upval" + std::to_string(cap.B);
                } else if (cap.B == in.A) {
                    // Recursive capture of the closure's own register.  The name
                    // has to exist before the body is built so `local function f`
                    // can refer to itself -- which means reading the proto's
                    // debug name here rather than leaving it to closureBody().
                    if (selfName.empty()) {
                        std::string dbg =
                            (sp && sp->debugNameIndex) ? bc_.str(sp->debugNameIndex) : "";
                        selfName = uniqueName(isIdent(dbg) ? dbg : "fn");
                    }
                    nm = selfName;
                } else {
                    nm = bindName(cap.B, out);
                }

                // a real name from debug info always wins
                if (sp && sp->hasDebugInfo && size_t(slot) < sp->upvalueNames.size() &&
                    sp->upvalueNames[slot]) {
                    std::string dbg = bc_.str(sp->upvalueNames[slot]);
                    if (isIdent(dbg)) nm = dbg;
                }

                upNames.push_back(nm);
                notes.push_back(nm + " (" + how + ")");
                q += cap.len;
            }

            auto fn = closureBody(protoIdx, upNames);
            if (!notes.empty()) {
                fn->note = "Upvalues: ";
                for (size_t i = 0; i < notes.size(); ++i)
                    fn->note += (i ? ", " : "") + notes[i];
            }

            curPc_ = pc;
            if (!selfName.empty()) {
                // `local function` binds the name before the body, so the
                // self-capture resolves correctly
                setName(in.A, selfName);
                fn->name = selfName;
                StatP s = stat(A::StatKind::LocalDecl);
                s->names = {selfName};
                s->func = fn;
                out.push_back(s);
                R(in.A) = A::name(selfName);
            } else {
                assign(in.A, A::function(fn), out);
            }
            return q;
        }

        case OP_NAMECALL: {
            // Leaves a method-call node with no arguments; the following CALL
            // fills them in.  This is a node kind, not a ':' in a string.
            R(in.A) = A::methodCall(use(in.B), constantString(in.aux), {});
            R(in.A + 1) = use(in.B);
            setName(in.A, "");
            setName(in.A + 1, "");
            return next;
        }

        case OP_CALL:
        case OP_CALLFB: {
            // CALLFB (bytecode v11+) carries the same operand layout as CALL:
            // A/B/C encode func-reg/argcount+1/retcount+1. The AUX word holds
            // an inliner feedback-slot id which the disassembler steps over
            // and we ignore for source-level reconstruction.
            int nargs = in.B - 1, nres = in.C - 1;
            ExprP callee = use(in.A);
            // Whether this CALL consumes a NAMECALL is a property of the
            // bytecode, not of the AST: the *result* of a zero-argument method
            // call is itself a MethodCall with no arguments, so shape-matching
            // mistakes `obj:foo()()` for a single call and drops the outer one.
            // The register's defining instruction settles it.
            bool isMethod = false;
            for (size_t q = pc; q-- > 0;) {
                if (!isStart_[q]) continue;
                bool defsA = false;
                for (int r : effDefs_[q])
                    if (r == in.A) defsA = true;
                if (defsA) {
                    isMethod = ins_[q].op == OP_NAMECALL;
                    break;
                }
            }
            int firstArg = in.A + (isMethod ? 2 : 1);
            int count = nargs < 0 ? 0 : (isMethod ? nargs - 1 : nargs);

            std::vector<ExprP> args;
            for (int i = 0; i < count; ++i) args.push_back(use(firstArg + i));
            if (nargs < 0) {
                // "arguments up to the top of the stack": the tail comes from a
                // preceding multret producer, whose base register is the last
                // argument.  Emitting a bare `...` here dropped every argument
                // of calls like bit32.bxor(acc, string.byte(s, i)).
                if (multretBase_ >= firstArg) {
                    for (int r = firstArg; r <= multretBase_; ++r) args.push_back(use(r));
                } else {
                    args.push_back(A::vararg());
                }
            }

            ExprP callExpr = isMethod ? A::methodCall(callee->a, callee->method, args)
                                      : A::call(callee, args);

            if (nres == 0) {
                StatP s = stat(A::StatKind::ExprStat);
                s->values = {callExpr};
                out.push_back(s);
            } else if (nres == 1 || nres < 0) {
                if (nres < 0) multretBase_ = in.A;
                setName(in.A, "");
                assign(in.A, callExpr, out);
            } else {
                StatP s = stat(A::StatKind::LocalDecl);
                for (int i = 0; i < nres; ++i) {
                    std::string nm = uniqueName("v");
                    setName(in.A + i, nm);
                    R(in.A + i) = A::name(nm);
                    s->names.push_back(nm);
                }
                s->values = {callExpr};
                out.push_back(s);
            }
            return next;
        }

        case OP_RETURN: {
            StatP s = stat(A::StatKind::Return);
            int n = in.B - 1;
            if (n < 0) {
                // B == 0 means "return R[A] up to the top of the stack".  The
                // top is the multret producer's base, exactly as OP_CALL and
                // OP_SETLIST read it -- without this every value between A and
                // that producer is silently dropped from the return.
                if (multretBase_ >= in.A)
                    for (int r = in.A; r <= multretBase_; ++r)
                        s->values.push_back(use(r));
                else
                    s->values = {use(in.A)};
            }
            else
                for (int i = 0; i < n; ++i) s->values.push_back(use(in.A + i));
            out.push_back(s);
            return next;
        }

        case OP_GETVARARGS: {
            int n = in.B - 1;
            if (n <= 0) {
                multretBase_ = in.A;
                setName(in.A, "");
                R(in.A) = A::vararg();
            } else {
                StatP s = stat(A::StatKind::LocalDecl);
                for (int i = 0; i < n; ++i) {
                    std::string nm = uniqueName("v");
                    setName(in.A + i, nm);
                    R(in.A + i) = A::name(nm);
                    s->names.push_back(nm);
                }
                s->values = {A::vararg()};
                out.push_back(s);
            }
            return next;
        }

        case OP_CONCAT: {
            // luaV_concat folds the register range right-to-left, matching
            // Lua's right-associative `..`.  Building it left-to-right gives
            // `(a .. b) .. c`, which needs parentheses and dispatches __concat
            // in the wrong order.
            ExprP e = use(in.C);
            for (int i = in.C - 1; i >= in.B; --i) e = A::binop("..", use(i), e);
            assign(in.A, e, out);
            return next;
        }
        case OP_NOT: assign(in.A, A::unop("not", use(in.B)), out); return next;
        case OP_MINUS: assign(in.A, A::unop("-", use(in.B)), out); return next;
        case OP_LENGTH: assign(in.A, A::unop("#", use(in.B)), out); return next;

        case OP_ADD: case OP_SUB: case OP_MUL: case OP_DIV:
        case OP_MOD: case OP_POW: case OP_IDIV:
        case OP_ADDK: case OP_SUBK: case OP_MULK: case OP_DIVK:
        case OP_MODK: case OP_POWK: case OP_IDIVK:
        case OP_AND: case OP_OR: case OP_ANDK: case OP_ORK: {
            const char* o = "+";
            bool konst = false;
            switch (in.op) {
                case OP_ADD: o = "+"; break;
                case OP_SUB: o = "-"; break;
                case OP_MUL: o = "*"; break;
                case OP_DIV: o = "/"; break;
                case OP_MOD: o = "%"; break;
                case OP_IDIV: o = "//"; break;
                case OP_POW: o = "^"; break;
                case OP_AND: o = "and"; break;
                case OP_OR: o = "or"; break;
                case OP_ADDK: o = "+"; konst = true; break;
                case OP_SUBK: o = "-"; konst = true; break;
                case OP_MULK: o = "*"; konst = true; break;
                case OP_DIVK: o = "/"; konst = true; break;
                case OP_MODK: o = "%"; konst = true; break;
                case OP_IDIVK: o = "//"; konst = true; break;
                case OP_POWK: o = "^"; konst = true; break;
                case OP_ANDK: o = "and"; konst = true; break;
                case OP_ORK: o = "or"; konst = true; break;
                default: break;
            }
            ExprP rhs = konst ? constantExpr(uint32_t(in.C)) : use(in.C);
            assign(in.A, A::binop(o, use(in.B), rhs), out);
            return next;
        }
        case OP_SUBRK:
            assign(in.A, A::binop("-", constantExpr(uint32_t(in.B)), use(in.C)), out);
            return next;
        case OP_DIVRK:
            assign(in.A, A::binop("/", constantExpr(uint32_t(in.B)), use(in.C)), out);
            return next;

        default:
            out.push_back(comment("[" + std::to_string(pc) + "] unhandled " +
                                  opInfo(in.op).name));
            return next;
    }
}

void ProtoDecompiler::emitRange(size_t from, size_t to, Block& out) {
    size_t pc = from;
    size_t guard = 0;
    const size_t guardLimit = (to > from ? to - from : 0) * 4 + 64;

    while (pc < to && pc < ins_.size()) {
        if (++guard > guardLimit) {
            out.push_back(comment("structuring gave up at " + std::to_string(pc)));
            return;
        }
        if (!isStart_[pc]) { ++pc; continue; }
        const Instr& in = ins_[pc];

        // numeric for ------------------------------------------------------
        if (in.op == OP_FORNPREP && in.target > pc && in.target <= to) {
            size_t bodyStart = pc + in.len, exit = in.target, last = bodyStart;
            for (size_t q = bodyStart; q < exit; q += isStart_[q] ? ins_[q].len : 1)
                if (isStart_[q]) last = q;
            size_t bodyEnd = (isStart_[last] && ins_[last].op == OP_FORNLOOP) ? last : exit;

            StatP s = stat(A::StatKind::NumericFor);
            // The loop bounds are materialised into registers before
            // FORNPREP and have already been emitted as bindings.  Fold them
            // back into the header so it reads `for i = 1, #t, 1` rather than
            // naming three throwaway locals that exist only in the VM.
            auto foldBound = [&](int reg) -> ExprP {
                if (!out.empty() && out.back() &&
                    out.back()->kind == A::StatKind::LocalDecl && !out.back()->func &&
                    out.back()->names.size() == 1 && out.back()->values.size() == 1 &&
                    out.back()->names[0] == name(reg)) {
                    ExprP v = out.back()->values[0];
                    out.pop_back();
                    setName(reg, "");
                    return v;
                }
                return use(reg);
            };
            // unwind in emission order: step was bound last, then limit
            ExprP stepE = foldBound(in.A + 1);
            ExprP limitE = foldBound(in.A);
            ExprP startE = foldBound(in.A + 2);
            s->limit = limitE;
            s->step = stepE;
            s->start = startE;
            std::string dbg = debugLocalName(in.A + 2, bodyStart);
            std::string var = uniqueName(dbg.empty() ? "i" : dbg.c_str());
            s->names = {var};
            declareEscaping(bodyStart, exit, out);
            setName(in.A + 2, var);
            R(in.A + 2) = A::name(var);
            {
                size_t saved = loopExit_;
                loopExit_ = exit;
                emitNested(bodyStart, bodyEnd, s->body);
                loopExit_ = saved;
            }
            out.push_back(s);
            pc = exit;
            continue;
        }

        // generic for ------------------------------------------------------
        if ((in.op == OP_FORGPREP || in.op == OP_FORGPREP_INEXT ||
             in.op == OP_FORGPREP_NEXT) && in.target > pc && in.target <= to) {
            size_t loopPc = in.target, bodyStart = pc + in.len;
            int nvars = 2;
            if (loopPc < ins_.size() && isStart_[loopPc] && ins_[loopPc].op == OP_FORGLOOP)
                nvars = std::max(1, int(ins_[loopPc].aux & 0xFF));

            StatP s = stat(A::StatKind::GenericFor);
            // FORGPREP consumes the (iterator, state, control) triple a call
            // like `pairs(t)` leaves in A..A+2.  That call has already been
            // emitted as a multi-name binding; fold it back into the header so
            // the loop reads `for k, v in pairs(t) do` rather than exposing VM
            // plumbing that has no source-level existence.
            bool folded = false;
            if (!out.empty() && out.back() &&
                out.back()->kind == A::StatKind::LocalDecl && !out.back()->func &&
                out.back()->values.size() == 1 && !out.back()->names.empty() &&
                out.back()->names.size() <= 3 &&
                out.back()->names[0] == name(in.A)) {
                s->iter = {out.back()->values[0]};
                for (size_t i = 0; i < out.back()->names.size(); ++i)
                    setName(in.A + int(i), "");
                out.pop_back();
                folded = true;
            }
            if (!folded) s->iter = {use(in.A)};
            declareEscaping(bodyStart, loopPc, out);
            for (int i = 0; i < nvars; ++i) {
                std::string dbg = debugLocalName(in.A + 3 + i, bodyStart);
                std::string nm = uniqueName(dbg.empty() ? "k" : dbg.c_str());
                setName(in.A + 3 + i, nm);
                R(in.A + 3 + i) = A::name(nm);
                s->names.push_back(nm);
            }
            {
                size_t saved = loopExit_;
                loopExit_ = (loopPc < ins_.size() && isStart_[loopPc])
                                ? loopPc + ins_[loopPc].len : to;
                emitNested(bodyStart, loopPc, s->body);
                loopExit_ = saved;
            }
            out.push_back(s);
            pc = (loopPc < ins_.size() && isStart_[loopPc]) ? loopPc + ins_[loopPc].len : to;
            continue;
        }

        // while ------------------------------------------------------------
        if (in.conditional && in.target > pc && in.target <= to) {
            size_t exit = in.target, last = pc + in.len;
            for (size_t q = pc + in.len; q < exit; q += isStart_[q] ? ins_[q].len : 1)
                if (isStart_[q]) last = q;
            if (last < exit && isStart_[last] && ins_[last].op == OP_JUMPBACK &&
                ins_[last].target <= pc) {
                StatP s = stat(A::StatKind::While);
                s->cond = condition(in, /*invert=*/true);
                declareEscaping(pc + in.len, last, out);
                {
                    // Without this the body cannot recognise a `break`: a jump
                    // to the loop exit falls through to the generic handler and
                    // renders as an inert guard, so the loop never terminates.
                    size_t saved = loopExit_;
                    loopExit_ = exit;
                    emitNested(pc + in.len, last, s->body);
                    loopExit_ = saved;
                }
                out.push_back(s);
                pc = exit;
                continue;
            }
        }

        // repeat ... until cond --------------------------------------------
        // Detected at the loop header rather than at the back edge: by the time
        // we reach the jump the body statements have already been emitted, and
        // they need to land inside the Repeat node.  A conditional branch back
        // to pc is unambiguous -- a `while` loop closes with an *unconditional*
        // JUMPBACK, so the two shapes never collide.
        {
            size_t backPc = 0;
            bool found = false;
            for (size_t q = pc; q < to && q < ins_.size(); q += isStart_[q] ? ins_[q].len : 1) {
                if (!isStart_[q]) continue;
                if (ins_[q].conditional && ins_[q].target == pc) {
                    backPc = q;
                    found = true;
                }
            }
            if (found && backPc > pc) {
                const Instr& back = ins_[backPc];
                StatP s = stat(A::StatKind::Repeat);
                declareEscaping(pc, backPc + back.len, out);
                size_t savedExit = loopExit_;
                loopExit_ = backPc + back.len;
                emitNested(pc, backPc, s->body);
                loopExit_ = savedExit;
                // the branch is taken to continue looping, so the `until`
                // expression is the condition under which it is *not* taken
                s->cond = condition(back, /*invert=*/true);
                out.push_back(s);
                pc = backPc + back.len;
                continue;
            }
        }

        // while with a multi-instruction condition ---------------------------
        // Shape: <cond eval> ; guard -> exit ; <body> ; JUMPBACK -> pc
        // The condition evaluation runs every iteration, so when it needs
        // statements it cannot be lifted into `while cond do`; the exact
        // equivalent is `while true do <cond> if <exit> then break end ...`.
        {
            size_t backPc = 0;
            bool haveBack = false;
            for (size_t q = pc; q < to && q < ins_.size(); q += isStart_[q] ? ins_[q].len : 1) {
                if (!isStart_[q]) continue;
                if (ins_[q].op == OP_JUMPBACK && ins_[q].target == pc) {
                    backPc = q;
                    haveBack = true;
                    break;
                }
            }
            if (haveBack && backPc > pc) {
                const size_t exitPc = backPc + ins_[backPc].len;
                // a guard is any conditional inside the loop that branches to
                // the instruction after it; `backPc` means "none left"
                auto findGuard = [&](size_t from) -> size_t {
                    for (size_t q = from; q < backPc; q += isStart_[q] ? ins_[q].len : 1) {
                        if (!isStart_[q]) continue;
                        if (ins_[q].conditional && ins_[q].target == exitPc) return q;
                    }
                    return backPc;
                };

                StatP s = stat(A::StatKind::While);
                declareEscaping(pc, exitPc, out);
                size_t savedExit = loopExit_;
                loopExit_ = exitPc;
                size_t g1 = findGuard(pc);

                if (g1 >= backPc) {
                    // no exit branch: `while true do ... end`
                    s->cond = A::boolean(true);
                    emitNested(pc, backPc, s->body);
                } else {
                    Block preamble;
                    emitRange(pc, g1, preamble);
                    ExprP cond = condition(ins_[g1], /*invert=*/true);
                    ExprP exitCond = condition(ins_[g1], /*invert=*/false);
                    size_t cursor = g1 + ins_[g1].len;
                    Block bodyPrefix;

                    // `while a and b do` compiles to a chain of guards that all
                    // branch to the same exit.  Lua's `and` short-circuits the
                    // same way, so they can be folded -- but only while the
                    // range between two guards emits no statements, since a
                    // statement cannot live inside an `and` and hoisting it
                    // would evaluate it unconditionally.
                    while (true) {
                        size_t g = findGuard(cursor);
                        if (g >= backPc) break;
                        Block seg;
                        emitRange(cursor, g, seg);
                        if (!seg.empty()) {
                            // not foldable: those statements open the body and
                            // this guard stays an ordinary in-body branch
                            bodyPrefix = std::move(seg);
                            cursor = g;
                            break;
                        }
                        cond = A::binop("and", cond, condition(ins_[g], /*invert=*/true));
                        // De Morgan: exiting means any guard failed
                        exitCond = A::binop("or", exitCond, condition(ins_[g], false));
                        cursor = g + ins_[g].len;
                    }

                    if (preamble.empty()) {
                        s->cond = cond;
                    } else {
                        // the condition needs statements, which must re-run each
                        // iteration, so they cannot be lifted above the loop
                        s->cond = A::boolean(true);
                        s->body = std::move(preamble);
                        StatP brk = stat(A::StatKind::If);
                        brk->cond = exitCond;
                        brk->body.push_back(stat(A::StatKind::Break));
                        s->body.push_back(brk);
                    }
                    for (StatP& st : bodyPrefix) s->body.push_back(st);
                    emitNested(cursor, backPc, s->body);
                }
                loopExit_ = savedExit;
                out.push_back(s);
                pc = exitPc;
                continue;
            }
        }

        // break -------------------------------------------------------------
        // A jump to the innermost loop's exit is a `break`.  Without this it
        // would render as an inert `if ... -- jump to N`, which reads as if
        // control fell through -- the opposite of what it does.
        if (loopExit_ != SIZE_MAX && in.branches && in.target == loopExit_) {
            if (in.conditional) {
                StatP s = stat(A::StatKind::If);
                s->cond = condition(in, /*invert=*/false);
                s->body.push_back(stat(A::StatKind::Break));
                out.push_back(s);
            } else {
                out.push_back(stat(A::StatKind::Break));
            }
            pc += in.len;
            continue;
        }

        // boolean materialisation ------------------------------------------
        // `x = a < b` compiles to a branch over a pair of LOADB.  Honouring the
        // skip count alone discarded the second one, leaving an empty `if` and
        // an unconditional assignment -- output that says the wrong thing.
        if (in.conditional && in.target > pc && in.target <= to) {
            size_t fall = pc + in.len;
            size_t jump = in.target;
            if (fall < ins_.size() && isStart_[fall] && ins_[fall].op == OP_LOADB &&
                ins_[fall].C > 0 && jump < ins_.size() && isStart_[jump] &&
                ins_[jump].op == OP_LOADB && ins_[jump].C == 0 &&
                ins_[fall].A == ins_[jump].A && fall + ins_[fall].len == jump &&
                fall + ins_[fall].len + ins_[fall].C == jump + ins_[jump].len) {
                bool whenFall = ins_[fall].B != 0;   // value if the branch is not taken
                bool whenJump = ins_[jump].B != 0;   // value if it is
                ExprP e;
                if (whenFall && !whenJump) e = condition(in, /*invert=*/true);
                else if (!whenFall && whenJump) e = condition(in, /*invert=*/false);
                if (e) {
                    curPc_ = jump;
                    assign(ins_[jump].A, e, out);
                    pc = jump + ins_[jump].len;
                    continue;
                }
            }
        }

        // and / or ----------------------------------------------------------
        // A run of guards testing the same register and branching to the same
        // merge point is one n-ary short-circuit expression.  Collect the whole
        // run, then fold every operand into a single tree.
        if ((in.op == OP_JUMPIF || in.op == OP_JUMPIFNOT) && in.target > pc &&
            in.target <= to) {
            const uint8_t gop = in.op;
            const int reg = in.A;
            const size_t T = in.target;

            auto pureLoader = [](uint8_t op) {
                switch (op) {
                    case OP_LOADK: case OP_LOADKX: case OP_LOADN: case OP_LOADB:
                    case OP_LOADNIL: case OP_MOVE: case OP_GETGLOBAL: case OP_GETIMPORT:
                    case OP_GETUPVAL: case OP_GETTABLE: case OP_GETTABLEKS:
                    case OP_GETTABLEN: case OP_NOT: case OP_MINUS: case OP_LENGTH:
                    case OP_ADD: case OP_SUB: case OP_MUL: case OP_DIV: case OP_MOD:
                    case OP_POW: case OP_IDIV: case OP_ADDK: case OP_SUBK:
                    case OP_MULK: case OP_DIVK: case OP_MODK: case OP_POWK:
                    case OP_IDIVK: case OP_SUBRK: case OP_DIVRK: case OP_CONCAT: case OP_NAMECALL: case OP_CALL: case OP_CALLFB:
                        return true;
                    default:
                        return false;
                }
            };

            std::vector<size_t> guards;
            bool ok = true;
            size_t lastDef = pc;
            for (size_t q = pc; q < T && ok;) {
                if (!isStart_[q]) { ++q; continue; }
                if (q != pc && jumpTarget_[q]) { ok = false; break; }
                const Instr& n2 = ins_[q];
                if (n2.conditional) {
                    // every guard in the run must agree on operator, register
                    // and destination, or this is not one expression
                    if (n2.op != gop || n2.A != reg || n2.target != T) { ok = false; break; }
                    guards.push_back(q);
                } else if (n2.branches || !pureLoader(n2.op)) {
                    ok = false;
                    break;
                } else {
                    for (int dr : effDefs_[q])
                        if (dr == reg) lastDef = q;
                }
                q += n2.len;
            }
            // the final operand must land in the same register
            if (ok && (guards.empty() || lastDef <= guards.back())) ok = false;

            // `cond and f()` and `if cond then f() end` compile to identical
            // bytecode; only the fate of the result distinguishes them.  When
            // the value is dead the expression form is wrong -- folding drops
            // the guard and leaves the call running unconditionally -- so hand
            // these to statement structuring instead.
            // Deadness is a property of the chain's result at the merge, not
            // of its last def: `CALL R nres=0` yields nothing, so the def that
            // feeds it still looks read.  Liveness at T is the real test.
            bool resultLive = T >= ins_.size();
            if (T < ins_.size() && blockId_[T] >= 0 &&
                size_t(blockId_[T]) < liveIn_.size())
                resultLive = liveIn_[blockId_[T]].test(size_t(reg));
            if (ok && !guards.empty() && !resultLive) {
                for (size_t q2 = guards[0]; q2 < T; ++q2) {
                    if (!isStart_[q2]) continue;
                    const uint8_t o = ins_[q2].op;
                    if (o == OP_CALL || o == OP_CALLFB || o == OP_NAMECALL) { ok = false; break; }
                }
            }

            if (ok) {
                const char* op = (gop == OP_JUMPIF) ? "or" : "and";

                // Pops a binding of `reg` that was just emitted and yields its
                // value instead.  Operands of a short-circuit chain must stay
                // expressions: a binding would be evaluated unconditionally.
                auto takeOperand = [&](size_t before) {
                    if (out.size() == before + 1 && out[before] && !out[before]->func &&
                        out[before]->values.size() == 1 &&
                        (out[before]->kind == A::StatKind::LocalDecl ||
                         out[before]->kind == A::StatKind::Assign)) {
                        ExprP v = out[before]->values[0];
                        out.resize(before);
                        setName(reg, "");
                        R(reg) = v;
                    }
                    return use(reg);
                };

                // the first operand was emitted before the chain was recognised
                ExprP acc = takeOperand(out.empty() ? 0 : out.size() - 1);
                size_t cursor = guards[0] + ins_[guards[0]].len;
                for (size_t i = 0; i < guards.size(); ++i) {
                    size_t segEnd = (i + 1 < guards.size()) ? guards[i + 1] : T;

                    // Emit the operand, then unwrap it: a binding here would be
                    // evaluated unconditionally, which is exactly what
                    // short-circuiting forbids.
                    size_t before = out.size();
                    emitRange(cursor, segEnd, out);
                    acc = A::binop(op, acc, takeOperand(before));
                    if (i + 1 < guards.size()) cursor = guards[i + 1] + ins_[guards[i + 1]].len;
                }
                // Hand the finished chain to assign() rather than forcing it
                // inline: if the result is read more than once it must be bound,
                // or the whole expression is re-evaluated at every use.
                setName(reg, "");
                curPc_ = lastDef;
                assign(reg, acc, out);
                pc = T;
                continue;
            }
        }

        if (in.conditional && in.target > pc && in.target <= to) {
            std::vector<size_t> gs;
            size_t X = in.target, Y = 0, q = pc;
            bool ok = true;
            while (q < to) {
                if (!isStart_[q]) { ++q; continue; }
                if (q != pc && jumpTarget_[q]) { ok = false; break; }
                const Instr& n2 = ins_[q];
                // FASTCALL*/FASTPCALL is a VM fast path that jumps over the generic
                // call it precedes; both paths produce the same value, so it carries
                // no source-level effect and must not end the operand run.
                if (n2.op == OP_FASTCALL || n2.op == OP_FASTCALL1 ||
                    n2.op == OP_FASTCALL2 || n2.op == OP_FASTCALL2K ||
                    n2.op == OP_FASTCALL3 || n2.op == OP_FASTPCALL) {
                    q += n2.len;
                    continue;
                }
                if (n2.conditional) {
                    gs.push_back(q);
                    if (n2.target != X) { Y = n2.target; q += n2.len; break; }
                } else if (n2.branches || !pureOperandOp(n2.op)) {
                    ok = false;
                    break;
                }
                q += n2.len;
            }
            if (ok && Y != 0 && gs.size() >= 2) {
                const size_t altStart = X < Y ? X : Y;
                const size_t merge = X < Y ? Y : X;
                const int rd = ins_[gs.back()].A;
                bool shape = (q == altStart) && merge > altStart && merge <= to &&
                             isStart_[altStart] && altStart + ins_[altStart].len == merge &&
                             pureOperandOp(ins_[altStart].op) &&
                             !ins_[altStart].branches && !ins_[altStart].conditional;
                bool wrote = false;
                if (shape)
                    for (int r : effDefs_[altStart]) {
                        if (r != rd) shape = false;
                        else wrote = true;
                    }
                if (shape && wrote) {
                    auto unwrap = [&](size_t before, int reg) {
                        if (out.size() == before + 1 && out[before] && !out[before]->func &&
                            out[before]->values.size() == 1 &&
                            (out[before]->kind == A::StatKind::LocalDecl ||
                             out[before]->kind == A::StatKind::Assign)) {
                            ExprP v = out[before]->values[0];
                            out.resize(before);
                            setName(reg, "");
                            R(reg) = v;
                        }
                    };
                    ExprP acc;
                    const char* conn = "and";
                    size_t cursor = pc;
                    for (size_t i = 0; i < gs.size(); ++i) {
                        const size_t g = gs[i];
                        if (g > cursor) {
                            size_t before = out.size();
                            emitRange(cursor, g, out);
                            unwrap(before, ins_[g].A);
                        }
                        const bool toAlt = ins_[g].target == altStart;
                        ExprP operand = (i + 1 == gs.size() && !toAlt)
                                            ? use(ins_[g].A)
                                            : condition(ins_[g], toAlt);
                        acc = acc ? A::binop(conn, acc, operand) : operand;
                        conn = toAlt ? "and" : "or";
                        cursor = g + ins_[g].len;
                    }
                    size_t before = out.size();
                    emitRange(altStart, merge, out);
                    unwrap(before, rd);
                    acc = A::binop("or", acc, use(rd));
                    setName(rd, "");
                    curPc_ = gs.back();
                    assign(rd, acc, out);
                    pc = merge;
                    continue;
                }
            }
        }

        // two-target condition chain -----------------------------------------
        if (in.conditional && in.target > pc && in.target <= to) {
            auto pureOperand = [](uint8_t op) {
                switch (op) {
                    case OP_LOADK: case OP_LOADKX: case OP_LOADN: case OP_LOADB:
                    case OP_LOADNIL: case OP_MOVE: case OP_GETGLOBAL: case OP_GETIMPORT:
                    case OP_GETUPVAL: case OP_GETTABLE: case OP_GETTABLEKS:
                    case OP_GETTABLEN: case OP_NOT: case OP_MINUS: case OP_LENGTH:
                    case OP_ADD: case OP_SUB: case OP_MUL: case OP_DIV: case OP_MOD:
                    case OP_POW: case OP_IDIV: case OP_ADDK: case OP_SUBK:
                    case OP_MULK: case OP_DIVK: case OP_MODK: case OP_POWK:
                    case OP_IDIVK: case OP_SUBRK: case OP_DIVRK: case OP_CONCAT: case OP_NAMECALL: case OP_CALL: case OP_CALLFB:
                        return true;
                    default:
                        return false;
                }
            };

            std::vector<size_t> gs;
            const size_t X = in.target;
            size_t Y = 0, q = pc;
            bool ok = true;
            while (q < to) {
                if (!isStart_[q]) { ++q; continue; }
                if (q != pc && jumpTarget_[q]) { ok = false; break; }
                const Instr& n2 = ins_[q];
                if (n2.conditional) {
                    gs.push_back(q);
                    if (n2.target != X) {  // the closing guard
                        Y = n2.target;
                        q += n2.len;
                        break;
                    }
                } else if (n2.branches || !pureOperand(n2.op)) {
                    ok = false;
                    break;
                }
                q += n2.len;
            }

            if (ok && Y != 0 && gs.size() >= 2 && q == X && Y > pc && Y <= to) {
                // the closing guard decides which target is the body
                size_t Tt, Ff;
                if (ins_[gs.back()].op == OP_JUMPIF) { Tt = Y; Ff = X; }
                else { Ff = Y; Tt = X; }

                ExprP acc;
                const char* conn = "and";
                size_t cursor = pc;
                for (size_t i = 0; i < gs.size(); ++i) {
                    size_t g = gs[i];
                    size_t before = out.size();
                    if (g > cursor) emitRange(cursor, g, out);
                    // an operand must stay an expression or short-circuiting is lost
                    if (out.size() == before + 1 && out[before] && !out[before]->func &&
                        out[before]->values.size() == 1 &&
                        (out[before]->kind == A::StatKind::LocalDecl ||
                         out[before]->kind == A::StatKind::Assign)) {
                        ExprP v = out[before]->values[0];
                        out.resize(before);
                        setName(ins_[g].A, "");
                        R(ins_[g].A) = v;
                    }
                    bool toFalse = ins_[g].target == Ff;
                    ExprP operand = condition(ins_[g], /*invert=*/toFalse);
                    acc = acc ? A::binop(conn, acc, operand) : operand;
                    conn = toFalse ? "and" : "or";
                    cursor = g + ins_[g].len;
                }

                StatP st = stat(A::StatKind::If);
                if (Tt > Ff) {
                    st->cond = A::unop("not", acc);
                    declareEscaping(Ff, Tt, out);
                    emitNested(Ff, Tt, st->body);
                    out.push_back(st);
                    pc = Tt;
                } else {
                    st->cond = acc;
                    declareEscaping(Tt, Ff, out);
                    emitNested(Tt, Ff, st->body);
                    out.push_back(st);
                    pc = Ff;
                }
                continue;
            }
        }

        // Nested short-circuit guard: a forward conditional whose taken branch
        // is a `return <values>` block AND whose fall-through holds a
        // conditional that jumps PAST that block -- the `A or (B and C)` shape.
        // The plain if/if-else path would structure the fall-through condition
        // eval as the then-body and strand the return; decompose into
        // sequential guards instead.  A simple fall-through (another return) is
        // left to if/if-else, which renders it as `if not cond then return end`
        // without re-emitting -- and thus duplicating -- the jump target.
        if (in.conditional && in.target > pc) {
            if (size_t rend = valueReturnEnd(in.target)) {
                bool nested = false;
                for (size_t q = pc + in.len; q < in.target;) {
                    if (!isStart_[q]) { ++q; continue; }
                    if (ins_[q].conditional && ins_[q].target > in.target) {
                        nested = true;
                        break;
                    }
                    q += ins_[q].len;
                }
                if (nested) {
                    StatP s = stat(A::StatKind::If);
                    s->cond = condition(in, /*invert=*/false);
                    emitNested(in.target, rend, s->body);
                    out.push_back(s);
                    pc += in.len;
                    continue;
                }
            }
        }

        // Fold a run of conditionals that all jump to the SAME else-target into
        // one `and` condition: `JUMPIFNOT A -> E; JUMPIFNOT B -> E; <body>; E:`
        // is `if A and B then <body> [else ...]`.  The chain/value handlers above
        // need a closing guard or a pure body; this covers an effectful then-body
        // guarded by several ANDed conditions, which otherwise nests.  Only pure
        // operand ops may sit between the conditionals, and nothing may branch
        // into the middle; anything else falls through to the plain handler.
        if (in.conditional && in.target > pc && in.target <= to) {
            const size_t elseTgt = in.target;
            std::vector<size_t> conds = {pc};
            bool ok = true;
            for (size_t q = pc + in.len; q < elseTgt;) {
                if (!isStart_[q]) { ++q; continue; }
                if (jumpTarget_[q]) { ok = false; break; }
                const Instr& n2 = ins_[q];
                if (n2.conditional) {
                    if (n2.target != elseTgt) { ok = false; break; }
                    conds.push_back(q);
                    q += n2.len;
                    continue;
                }
                if (n2.branches || !pureOperandOp(n2.op)) break;  // real then-body
                q += n2.len;
            }
            if (ok && conds.size() >= 2) {
                // Snapshot so a non-inlinable operand (which would hoist its
                // computation out of the short-circuit) rolls back cleanly.
                const size_t outStart = out.size();
                std::vector<ExprP> savedReg = reg_;
                std::vector<std::string> savedName = regName_;
                std::vector<bool> savedHoist = hoisted_;

                ExprP cond;
                size_t cursor = pc;
                bool clean = true;
                for (size_t g : conds) {
                    if (g > cursor) {
                        size_t before = out.size();
                        emitRange(cursor, g, out);
                        // Only fold when the operand computation inlines naturally
                        // into the condition.  If emitRange left a statement, the
                        // register is read again -- in the body, or it was
                        // reassigned (ChatSettings = require(ChatSettings)) -- so
                        // folding would orphan the body's reference or duplicate a
                        // call.  Bail and let the plain handler nest it instead.
                        if (out.size() != before) { clean = false; break; }
                    }
                    ExprP c = condition(ins_[g], /*invert=*/true);
                    cond = cond ? A::binop("and", cond, c) : c;
                    cursor = g + ins_[g].len;
                }
                if (clean) {
                    size_t thenStart = cursor, thenEnd = elseTgt, tail = thenStart;
                    for (size_t q = thenStart; q < thenEnd;) {
                        if (!isStart_[q]) { ++q; continue; }
                        tail = q;
                        size_t nxt = q + ins_[q].len;
                        if ((ins_[q].op == OP_JUMP || ins_[q].op == OP_JUMPX) && nxt < thenEnd &&
                            !jumpTarget_[nxt])
                            break;
                        q = nxt;
                    }
                    bool hasElse = tail < thenEnd && isStart_[tail] && ins_[tail].op == OP_JUMP &&
                                   ins_[tail].target > thenEnd && ins_[tail].target <= to;
                    size_t elseEnd = hasElse ? ins_[tail].target : 0;

                    StatP s = stat(A::StatKind::If);
                    s->cond = cond;
                    declareEscaping(thenStart, hasElse ? elseEnd : thenEnd, out);
                    emitNested(thenStart, hasElse ? tail : thenEnd, s->body);
                    if (hasElse) emitNested(thenEnd, elseEnd, s->elseBody);
                    out.push_back(s);
                    pc = hasElse ? elseEnd : thenEnd;
                    continue;
                }
                // operand didn't inline: roll back and fall through to the plain
                // if/if-else handler, preserving short-circuit semantics.
                out.resize(outStart);
                reg_ = savedReg;
                regName_ = savedName;
                hoisted_ = savedHoist;
            }
        }

        // if / if-else -----------------------------------------------------
        if (in.conditional && in.target > pc && in.target <= to) {
            size_t thenStart = pc + in.len, thenEnd = in.target, tail = thenStart;
            // The arm ends at its last *reachable* instruction.  An
            // unconditional jump terminates it, and anything following that no
            // branch targets is dead -- taking the literal last instruction
            // instead strands the real terminator and loses the else arm.
            for (size_t q = thenStart; q < thenEnd;) {
                if (!isStart_[q]) { ++q; continue; }
                tail = q;
                size_t nxt = q + ins_[q].len;
                if ((ins_[q].op == OP_JUMP || ins_[q].op == OP_JUMPX) && nxt < thenEnd &&
                    !jumpTarget_[nxt])
                    break;
                q = nxt;
            }
            bool hasElse = tail < thenEnd && isStart_[tail] && ins_[tail].op == OP_JUMP &&
                           ins_[tail].target > thenEnd && ins_[tail].target <= to;
            size_t elseEnd = hasElse ? ins_[tail].target : 0;

            StatP s = stat(A::StatKind::If);
            s->cond = condition(in, /*invert=*/true);
            declareEscaping(thenStart, hasElse ? elseEnd : thenEnd, out);
            emitNested(thenStart, hasElse ? tail : thenEnd, s->body);
            if (hasElse) emitNested(thenEnd, elseEnd, s->elseBody);
            out.push_back(s);
            pc = hasElse ? elseEnd : thenEnd;
            continue;
        }

        // plain jumps ------------------------------------------------------
        if (in.op == OP_JUMP || in.op == OP_JUMPX || in.op == OP_JUMPBACK) {
            if (in.target > pc && in.target <= to) { pc = in.target; continue; }
            if (in.target > pc && returnsAt(in.target)) {
                out.push_back(stat(A::StatKind::Return));
            } else {
                out.push_back(comment("jump to " + std::to_string(in.target) +
                                      (in.target <= pc ? " (back edge / loop)"
                                                       : " (out of range)")));
            }
            pc += in.len;
            continue;
        }
        // A conditional whose target lies past the end of this range skips the
        // remainder of the block.  Structuring it as `if <continue> then
        // <rest of block> end` puts the guarded code inside the branch, where
        // the old fallback left it stranded after `end` -- reading as though
        // it ran unconditionally.
        if (in.conditional && in.target >= to && pc + in.len < to) {
            StatP s = stat(A::StatKind::If);
            s->cond = condition(in, /*invert=*/true);
            declareEscaping(pc + in.len, to, out);
            emitNested(pc + in.len, to, s->body);
            if (in.target > to)
                s->body.push_back(comment("branch continues at " +
                                          std::to_string(in.target)));
            out.push_back(s);
            pc = to;
            continue;
        }

        if (in.conditional) {
            StatP s = stat(A::StatKind::If);
            s->cond = condition(in, false);
            // A branch out of the enclosing range that lands on a valueless
            // RETURN is the `if cond then return end` guard, not something
            // unstructurable.
            if (returnsAt(in.target))
                s->body.push_back(stat(A::StatKind::Return));
            else
                s->body.push_back(comment("jump to " + std::to_string(in.target)));
            out.push_back(s);
            pc += in.len;
            continue;
        }

        pc = emitStatement(pc, out);
    }
}

Block ProtoDecompiler::run() {
    decode();
    analyseLiveness();
    size_t regs = std::max<size_t>(size_t(p_.maxstacksize) + 16, kMaxRegs);
    reg_.assign(regs, nullptr);
    regName_.assign(regs, std::string());
    hoisted_.assign(regs, false);
    tableNode_.assign(regs, nullptr);
    tableDefPc_.assign(regs, 0);

    for (int i = 0; i < p_.numparams; ++i) {
        std::string nm = "a" + std::to_string(i);
        setName(i, nm);
        R(i) = A::name(nm);
    }

    Block out;
    emitRange(0, p_.code.size(), out);
    // Luau always terminates a proto with RETURN, whether or not the source
    // said so.  A trailing valueless return carries no information.
    if (!out.empty() && out.back() && out.back()->kind == A::StatKind::Return &&
        out.back()->values.empty())
        out.pop_back();
    return out;
}

}  // namespace

std::string decompile(const Bytecode& bc, uint32_t protoIndex) {
    const Proto& p = bc.protos[protoIndex];
    NamePool names;
    ProtoDecompiler d(bc, p, 0, names);
    Block body = d.run();

    std::ostringstream os;
    os << "-- decompiled by Velocity decompiler v1.0.3\n\n";

    // light paragraph grouping around function definitions and closing blocks
    ast::pruneDeadDecls(body);
    std::istringstream is(ast::renderBlock(body, 0));
    std::string line, prev;
    bool first = true;
    while (std::getline(is, line)) {
        std::string t = line;
        size_t nb = t.find_first_not_of(' ');
        if (nb != std::string::npos) t = t.substr(nb);
        bool wantBlank = (t.rfind("local function ", 0) == 0) ||
                         (prev == "end" && t != "end" && t != "else" &&
                          t.rfind("elseif", 0) != 0 && t.rfind("until", 0) != 0);
        if (wantBlank && !first && !prev.empty()) os << "\n";
        os << line << "\n";
        prev = t;
        first = false;
    }
    return os.str();
}

std::string decompileBlob(const void* data, size_t size) {
    try {
        if (data == nullptr || size == 0) return "-- no bytecode supplied\n";

        Bytecode bc = parseBytecode(static_cast<const uint8_t*>(data), size);

        // Roblox and several third-party tools rewrite the opcode byte.  The
        // mapping is fixed for a given producer, so remember the last one that
        // worked and try it before paying for a full recovery.
        static std::mutex cacheLock;
        static OpMap cached = identityOpMap();
        OpMap map;
        {
            std::lock_guard<std::mutex> guard(cacheLock);
            map = cached;
        }
        if (scoreOpMap(bc, map) != bc.protos.size()) {
            map = recoverOpMap(bc, /*verbose=*/false);
            std::lock_guard<std::mutex> guard(cacheLock);
            cached = map;
        }

        if (!map.identity) {
            for (Proto& p : bc.protos)
                for (size_t pc = 0; pc < p.code.size();) {
                    uint8_t op = map(INSN_OP(p.code[pc]));
                    p.code[pc] = (p.code[pc] & 0xFFFFFF00u) | op;
                    pc += 1 + (opInfo(op).aux ? 1 : 0);
                }
        }
        return decompile(bc, bc.mainId);
    } catch (const std::exception& e) {
        return std::string("-- decompilation failed: ") + e.what() + "\n";
    } catch (...) {
        return "-- decompilation failed: unknown error\n";
    }
}

}  // namespace luaudec
