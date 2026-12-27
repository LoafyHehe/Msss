// Syntax tree for reconstructed Luau.
//
// The decompiler originally propagated rendered strings through registers,
// which meant structural questions had to be answered by substring search --
// "is this a method call" became text.find(':'), "does this have side effects"
// became text.find('('), and laying out a table constructor meant re-parsing
// the string it had just built.  Those are all exact properties of the tree,
// so the tree is what registers hold now.
//
// Nodes are shared: inlining a single-use definition into its consumer aliases
// the same node rather than copying text, so a later pass can still rewrite it
// in one place.
#pragma once

#include <memory>
#include <string>
#include <utility>
#include <vector>

namespace luaudec {
namespace ast {

struct Expr;
struct Stat;
using ExprP = std::shared_ptr<Expr>;
using StatP = std::shared_ptr<Stat>;
using Block = std::vector<StatP>;

enum class ExprKind {
    Nil,
    Boolean,
    Number,
    String,
    Vararg,
    Name,        // a local, parameter, or any already-bound identifier
    Global,      // free variable read from the environment
    Upvalue,
    Index,       // obj[key]
    Call,        // callee(args)
    MethodCall,  // object:method(args)
    Function,    // closure literal
    Table,       // constructor
    Binop,
    Unop,
    Raw,         // escape hatch: pre-rendered text the tree cannot model yet
};

struct TableEntry {
    ExprP key;    // null for positional array entries
    ExprP value;
};

struct FunctionBody {
    std::vector<std::string> params;
    bool isVararg = false;
    std::string name;  // empty for anonymous
    std::string note;  // e.g. "Upvalues: cfg (copy), state (ref)"
    Block body;
};

struct Expr {
    ExprKind kind = ExprKind::Nil;

    bool boolean = false;
    double number = 0;
    std::string str;              // String literal payload, or Name/Global/Raw text
    int upvalIndex = 0;

    ExprP a, b;                   // Index: object/key.  Binop: lhs/rhs.  Unop: a.
    std::string op;               // Binop / Unop operator text
    std::vector<ExprP> args;      // Call / MethodCall arguments
    std::string method;           // MethodCall name
    std::vector<TableEntry> entries;
    std::shared_ptr<FunctionBody> func;

    // True when evaluating this expression can affect program state, so it must
    // not be discarded even if its value is unused.  This is a structural fact,
    // not a guess about the rendered text.
    bool hasSideEffects() const {
        switch (kind) {
            case ExprKind::Call:
            case ExprKind::MethodCall:
            case ExprKind::Raw:
                return true;
            case ExprKind::Index:
                return (a && a->hasSideEffects()) || (b && b->hasSideEffects());
            case ExprKind::Binop:
                return (a && a->hasSideEffects()) || (b && b->hasSideEffects());
            case ExprKind::Unop:
                return a && a->hasSideEffects();
            case ExprKind::Table: {
                for (const TableEntry& e : entries)
                    if ((e.key && e.key->hasSideEffects()) ||
                        (e.value && e.value->hasSideEffects()))
                        return true;
                return false;
            }
            default:
                return false;
        }
    }
};

enum class StatKind {
    LocalDecl,    // local a, b [= e...]
    Assign,       // targets... = values...
    ExprStat,     // a call evaluated for effect
    If,           // cond / thenBlock / elseBlock
    While,
    Repeat,
    NumericFor,
    GenericFor,
    Return,
    Break,
    Comment,      // decompiler annotation, rendered as `-- text`
};

struct Stat {
    StatKind kind = StatKind::Comment;

    std::vector<std::string> names;  // LocalDecl / for-loop control variables
    std::vector<ExprP> targets;      // Assign
    std::vector<ExprP> values;       // LocalDecl / Assign / Return
    ExprP cond;
    ExprP start, limit, step;        // NumericFor
    std::vector<ExprP> iter;         // GenericFor
    Block body, elseBody;
    std::string text;                // Comment
    std::shared_ptr<FunctionBody> func;  // LocalDecl of a named function
};

// ---- constructors -------------------------------------------------------
ExprP nil();
ExprP boolean(bool v);
ExprP number(double v);
ExprP string(std::string v);
ExprP vararg();
ExprP name(std::string n);
ExprP global(std::string n);
ExprP upvalue(int index);
ExprP index(ExprP obj, ExprP key);
ExprP call(ExprP callee, std::vector<ExprP> args);
ExprP methodCall(ExprP object, std::string method, std::vector<ExprP> args);
ExprP table(std::vector<TableEntry> entries);
ExprP binop(std::string op, ExprP l, ExprP r);
ExprP unop(std::string op, ExprP operand);
ExprP function(std::shared_ptr<FunctionBody> body);
ExprP raw(std::string text);

// ---- rendering ----------------------------------------------------------
// Lays out a block as Luau source.  Indentation, parenthesisation and line
// breaking are all decided here from the tree, so nothing has to be baked into
// the nodes and a subtree can be spliced anywhere without reformatting.
std::string renderBlock(const Block& block, int indent);

// Drops bare `local v` declarations nothing in the block ends up referencing.
// Structural rather than heuristic: a name survives only if some later
// statement, nested block, or closure actually mentions it.
void pruneDeadDecls(Block& block);
std::string renderExpr(const ExprP& e);

}  // namespace ast
}  // namespace luaudec
