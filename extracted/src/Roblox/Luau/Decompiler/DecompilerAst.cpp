#include <cstdlib>
#include "DecompilerAst.h"

#include <cctype>
#include <cinttypes>
#include <cmath>
#include <cstdio>
#include <set>
#include <sstream>

namespace luaudec {
namespace ast {
namespace {

int precedence(const ExprP& e) {
    if (!e) return 99;
    switch (e->kind) {
        case ExprKind::Binop: {
            const std::string& o = e->op;
            if (o == "or") return 1;
            if (o == "and") return 2;
            if (o == "<" || o == ">" || o == "<=" || o == ">=" || o == "~=" || o == "==")
                return 3;
            if (o == "..") return 4;
            if (o == "+" || o == "-") return 5;
            if (o == "*" || o == "/" || o == "//" || o == "%") return 6;
            if (o == "^") return 8;
            return 5;
        }
        case ExprKind::Unop:
            return 7;
        default:
            return 99;  // atoms never need parentheses
    }
}

// `..` and `^` associate to the right; everything else to the left.
bool rightAssociative(const std::string& op) { return op == ".." || op == "^"; }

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

std::string quote(const std::string& s) {
    std::string out = "\"";
    for (unsigned char c : s) {
        switch (c) {
            case '"': out += "\\\""; break;
            case '\\': out += "\\\\"; break;
            case '\n': out += "\\n"; break;
            case '\r': out += "\\r"; break;
            case '\t': out += "\\t"; break;
            default:
                if (c < 32 || c >= 127) {
                    char buf[8];
                    // Lua consumes up to three digits after a backslash, so an
                    // unpadded escape followed by an ASCII digit merges into a
                    // single byte.  Always emit three digits.
                    std::snprintf(buf, sizeof buf, "\\%03d", int(c));
                    out += buf;
                } else {
                    out += char(c);
                }
        }
    }
    return out + "\"";
}

std::string formatNumber(double d) {
    if (std::isnan(d)) return "0/0";
    if (std::isinf(d)) return d > 0 ? "math.huge" : "-math.huge";
    if (d == double(int64_t(d)) && std::fabs(d) < 1e15) {
        char buf[32];
        std::snprintf(buf, sizeof buf, "%" PRId64, int64_t(d));
        return buf;
    }
    // %.14g is compact but lossy: re-parse it and widen only when the shorter
    // form names a different double, so ordinary numbers stay readable.
    char buf[40];
    std::snprintf(buf, sizeof buf, "%.14g", d);
    if (std::strtod(buf, nullptr) != d)
        std::snprintf(buf, sizeof buf, "%.17g", d);
    return buf;
}

std::string render(const ExprP& e, int parentPrec, int indent = 0);
std::string renderBlockInner(const Block& b, int indent);

void renderInto(std::string& out, const ExprP& e, int parentPrec, int indent);

void renderPrimaryInto(std::string& out, const ExprP& e, int indent) {
    if (!e) { out += "nil"; return; }
    switch (e->kind) {
        case ExprKind::Name:
        case ExprKind::Global:
        case ExprKind::Upvalue:
        case ExprKind::Index:
        case ExprKind::Call:
        case ExprKind::MethodCall:
            renderInto(out, e, 0, indent);
            return;
        default:
            out += '(';
            renderInto(out, e, 0, indent);
            out += ')';
    }
}

void renderArgsInto(std::string& out, const std::vector<ExprP>& args, int indent) {
    for (size_t i = 0; i < args.size(); ++i) {
        if (i) out += ", ";
        renderInto(out, args[i], 0, indent);
    }
}

void renderInto(std::string& out, const ExprP& e, int parentPrec, int indent) {
    if (!e) { out += "nil"; return; }
    switch (e->kind) {
        case ExprKind::Nil: out += "nil"; return;
        case ExprKind::Boolean: out += e->boolean ? "true" : "false"; return;
        case ExprKind::Number: out += formatNumber(e->number); return;
        case ExprKind::String: out += quote(e->str); return;
        case ExprKind::Vararg: out += "..."; return;
        case ExprKind::Name:
        case ExprKind::Raw: out += e->str; return;
        case ExprKind::Global:
            // GETGLOBAL/SETGLOBAL pull the identifier straight from the
            // constant pool; a keyword or non-identifier there would emit as
            // a bare token the parser rejects. Fall back to _G["…"] which is
            // semantically the same reference.
            if (isIdent(e->str)) out += e->str;
            else { out += "_G["; out += quote(e->str); out += ']'; }
            return;
        case ExprKind::Upvalue:
            out += "upval";
            out += std::to_string(e->upvalIndex);
            return;

        case ExprKind::Index:
            renderPrimaryInto(out, e->a, indent);
            if (e->b && e->b->kind == ExprKind::String && isIdent(e->b->str)) {
                out += '.';
                out += e->b->str;
            } else {
                out += '[';
                renderInto(out, e->b, 0, indent);
                out += ']';
            }
            return;

        case ExprKind::Call:
            renderPrimaryInto(out, e->a, indent);
            out += '(';
            renderArgsInto(out, e->args, indent);
            out += ')';
            return;

        case ExprKind::MethodCall:
            // Colon-call sugar `obj:method(args)` requires the method name to
            // be a valid identifier. When the NAMECALL aux is a keyword or
            // non-identifier string, degrade to explicit `obj["…"](obj, args)`
            // which threads the same `self` argument.
            if (isIdent(e->method)) {
                renderPrimaryInto(out, e->a, indent);
                out += ':';
                out += e->method;
                out += '(';
                renderArgsInto(out, e->args, indent);
                out += ')';
            } else {
                renderPrimaryInto(out, e->a, indent);
                out += '[';
                out += quote(e->method);
                out += "](";
                renderPrimaryInto(out, e->a, indent);
                if (!e->args.empty()) {
                    out += ", ";
                    renderArgsInto(out, e->args, indent);
                }
                out += ')';
            }
            return;

        case ExprKind::Binop: {
            int p = precedence(e);
            bool paren = p < parentPrec;
            if (paren) out += '(';
            renderInto(out, e->a, rightAssociative(e->op) ? p + 1 : p, indent);
            out += ' ';
            out += e->op;
            out += ' ';
            renderInto(out, e->b, rightAssociative(e->op) ? p : p + 1, indent);
            if (paren) out += ')';
            return;
        }
        case ExprKind::Unop: {
            int p = precedence(e);
            bool paren = p < parentPrec;
            if (paren) out += '(';
            out += e->op;
            if (e->op == "not") out += ' ';
            // Unary "-" applied to something that itself renders starting with
            // '-' collapses into "--", which Luau parses as a line comment and
            // silently drops the rest of the line. Direct cases: -(-x) from
            // neg(neg(x)); -(-1)/-math.huge from a negative Number constant.
            // Nested case: -(-1.5 ^ 2) - ^ is the ONE binop with precedence
            // above unary minus (8 vs 7), so its Binop wrapper doesn't force
            // parens and its LHS renders bare; if the LHS itself starts with
            // '-' we hit the same collapse. Recurse into Binops whose
            // precedence >= unary-minus precedence (currently only ^).
            if (e->op == "-" && e->a) {
                auto startsWithMinus = [](auto self, const ExprP& x) -> bool {
                    if (!x) return false;
                    if (x->kind == ExprKind::Unop && x->op == "-") return true;
                    if (x->kind == ExprKind::Number && x->number < 0) return true;
                    if (x->kind == ExprKind::Binop && precedence(x) >= 7)
                        return self(self, x->a);
                    return false;
                };
                if (startsWithMinus(startsWithMinus, e->a)) out += ' ';
            }
            renderInto(out, e->a, p, indent);
            if (paren) out += ')';
            return;
        }

        case ExprKind::Table: {
            if (e->entries.empty()) { out += "{}"; return; }
            out += "{";
            for (size_t i = 0; i < e->entries.size(); ++i) {
                if (i) out += ", ";
                const TableEntry& en = e->entries[i];
                if (en.key) {
                    if (en.key->kind == ExprKind::String && isIdent(en.key->str)) {
                        out += en.key->str;
                        out += " = ";
                    } else {
                        out += '[';
                        renderInto(out, en.key, 0, indent);
                        out += "] = ";
                    }
                }
                renderInto(out, en.value, 0, indent);
            }
            out += "}";
            return;
        }

        case ExprKind::Function: {
            out += "function(";
            if (e->func) {
                for (size_t i = 0; i < e->func->params.size(); ++i) {
                    if (i) out += ", ";
                    out += e->func->params[i];
                }
                if (e->func->isVararg)
                    out += e->func->params.empty() ? "..." : ", ...";
            }
            out += ')';
            if (e->func && !e->func->note.empty()) {
                out += " --[[ ";
                out += e->func->note;
                out += " ]]";
            }
            out += "\n";
            if (e->func) out += renderBlockInner(e->func->body, indent + 1);
            out.append(size_t(indent) * 4, ' ');
            out += "end";
            return;
        }
    }
    out += "nil";
}

// Thin wrapper so the statement layer keeps its existing signature.
std::string render(const ExprP& e, int parentPrec, int indent) {
    std::string out;
    renderInto(out, e, parentPrec, indent);
    return out;
}

struct Writer {
    std::ostringstream os;
    // renderBlockInto arms this at the start of every statement in a block.
    // If the very first thing the stmt writes to the line is '(', the parser
    // would fuse it into the previous statement's tail as a call chain
    // (Lua's classic "a = f\n(g)()" -> "a = f(g)()" ambiguity). Emitting a
    // leading ';' here breaks that fusion; ';' is always a valid empty
    // statement so it's safe to insert unconditionally when the guard fires.
    bool needStmtGuard = false;
    void line(int indent, const std::string& text) {
        for (int i = 0; i < indent; ++i) os << "    ";
        if (needStmtGuard && !text.empty() && text[0] == '(') os << ';';
        os << text << "\n";
        needStmtGuard = false;
    }
};

void renderStat(Writer& w, const StatP& s, int indent);

void renderBlockInto(Writer& w, const Block& b, int indent) {
    for (size_t i = 0; i < b.size(); ++i) {
        // Only arm after the first stmt - there's no prior tail to fuse into.
        w.needStmtGuard = (i > 0);
        renderStat(w, b[i], indent);
    }
    w.needStmtGuard = false;
}

std::string renderBlockInner(const Block& b, int indent) {
    Writer w;
    renderBlockInto(w, b, indent);
    return w.os.str();
}

// Table constructors are broken one entry per line once the single-line form
// gets long.  Because layout happens here rather than inside the node, the same
// subtree renders correctly at any depth.
bool renderTableMultiline(Writer& w, const std::string& prefix, const ExprP& t, int indent) {
    if (!t || t->kind != ExprKind::Table || t->entries.size() < 2) return false;
    std::string oneLine = prefix + render(t, 0, indent);
    if (oneLine.size() + size_t(indent) * 4 <= 96) return false;

    w.line(indent, prefix + "{");
    for (size_t i = 0; i < t->entries.size(); ++i) {
        const TableEntry& en = t->entries[i];
        std::string entry;
        if (en.key) {
            if (en.key->kind == ExprKind::String && isIdent(en.key->str))
                entry = en.key->str + " = ";
            else
                entry = "[" + render(en.key, 0, indent) + "] = ";
        }
        if (en.value && en.value->kind == ExprKind::Table && en.value->entries.size() >= 2 &&
            renderTableMultiline(w, entry, en.value, indent + 1)) {
            continue;  // nested constructor laid out recursively
        }
        entry += render(en.value, 0, indent);
        if (i + 1 < t->entries.size()) entry += ",";
        w.line(indent + 1, entry);
    }
    w.line(indent, "}");
    return true;
}

void renderFunction(Writer& w, const std::string& prefix,
                    const std::shared_ptr<FunctionBody>& fn, int indent) {
    std::string params;
    for (size_t i = 0; i < fn->params.size(); ++i) {
        if (i) params += ", ";
        params += fn->params[i];
    }
    if (fn->isVararg) params += params.empty() ? "..." : ", ...";
    std::string note = fn->note.empty() ? "" : " --[[ " + fn->note + " ]]";
    w.line(indent, prefix + "(" + params + ")" + note);
    renderBlockInto(w, fn->body, indent + 1);
    w.line(indent, "end");
}

std::string joinExprs(const std::vector<ExprP>& v, int indent) {
    std::string s;
    for (size_t i = 0; i < v.size(); ++i) {
        if (i) s += ", ";
        s += render(v[i], 0, indent);
    }
    return s;
}

std::string joinNames(const std::vector<std::string>& v) {
    std::string s;
    for (size_t i = 0; i < v.size(); ++i) {
        if (i) s += ", ";
        s += v[i];
    }
    return s;
}

void renderStat(Writer& w, const StatP& s, int indent) {
    if (!s) return;
    switch (s->kind) {
        case StatKind::Comment: {
            // Comment text can carry embedded newlines when callers include a
            // rendered expression (renderExpr of a Function walks its body,
            // one stmt per line). Emitting that raw would end the `--` line
            // comment at the first \n and the tail bytes would become live
            // source. Prefix each line separately.
            const std::string& t = s->text;
            size_t off = 0;
            for (;;) {
                size_t nl = t.find('\n', off);
                w.line(indent, "-- " + t.substr(off, nl - off));
                if (nl == std::string::npos) break;
                off = nl + 1;
            }
            return;
        }

        case StatKind::LocalDecl: {
            if (s->func) {
                renderFunction(w, "local function " + joinNames(s->names), s->func, indent);
                return;
            }
            std::string head = "local " + joinNames(s->names);
            if (s->values.empty()) {
                w.line(indent, head);
                return;
            }
            if (s->values.size() == 1 &&
                renderTableMultiline(w, head + " = ", s->values[0], indent))
                return;
            if (s->values.size() == 1 && s->values[0] &&
                s->values[0]->kind == ExprKind::Function && s->values[0]->func) {
                renderFunction(w, head + " = function", s->values[0]->func, indent);
                return;
            }
            w.line(indent, head + " = " + joinExprs(s->values, indent));
            return;
        }

        case StatKind::Assign: {
            std::string head = joinExprs(s->targets, indent);
            if (s->values.size() == 1 &&
                renderTableMultiline(w, head + " = ", s->values[0], indent))
                return;
            if (s->values.size() == 1 && s->values[0] &&
                s->values[0]->kind == ExprKind::Function && s->values[0]->func) {
                renderFunction(w, head + " = function", s->values[0]->func, indent);
                return;
            }
            w.line(indent, head + " = " + joinExprs(s->values, indent));
            return;
        }

        case StatKind::ExprStat:
            if (!s->values.empty()) w.line(indent, render(s->values[0], 0, indent));
            return;

        case StatKind::Return:
            w.line(indent, s->values.empty() ? "return" : "return " + joinExprs(s->values, indent));
            return;

        case StatKind::Break:
            w.line(indent, "break");
            return;

        case StatKind::If:
            w.line(indent, "if " + render(s->cond, 0, indent) + " then");
            renderBlockInto(w, s->body, indent + 1);
            if (!s->elseBody.empty()) {
                w.line(indent, "else");
                renderBlockInto(w, s->elseBody, indent + 1);
            }
            w.line(indent, "end");
            return;

        case StatKind::While:
            w.line(indent, "while " + render(s->cond, 0, indent) + " do");
            renderBlockInto(w, s->body, indent + 1);
            w.line(indent, "end");
            return;

        case StatKind::Repeat:
            w.line(indent, "repeat");
            renderBlockInto(w, s->body, indent + 1);
            w.line(indent, "until " + render(s->cond, 0, indent));
            return;

        case StatKind::NumericFor: {
            std::string head = "for " + joinNames(s->names) + " = " + render(s->start, 0, indent) +
                               ", " + render(s->limit, 0, indent);
            if (s->step && !(s->step->kind == ExprKind::Number && s->step->number == 1))
                head += ", " + render(s->step, 0, indent);
            w.line(indent, head + " do");
            renderBlockInto(w, s->body, indent + 1);
            w.line(indent, "end");
            return;
        }

        case StatKind::GenericFor:
            w.line(indent, "for " + joinNames(s->names) + " in " + joinExprs(s->iter, indent) + " do");
            renderBlockInto(w, s->body, indent + 1);
            w.line(indent, "end");
            return;
    }
}

}  // namespace

// ---- constructors -------------------------------------------------------
static ExprP make(ExprKind k) {
    auto e = std::make_shared<Expr>();
    e->kind = k;
    return e;
}

ExprP nil() { return make(ExprKind::Nil); }
ExprP boolean(bool v) {
    auto e = make(ExprKind::Boolean);
    e->boolean = v;
    return e;
}
ExprP number(double v) {
    auto e = make(ExprKind::Number);
    e->number = v;
    return e;
}
ExprP string(std::string v) {
    auto e = make(ExprKind::String);
    e->str = std::move(v);
    return e;
}
ExprP vararg() { return make(ExprKind::Vararg); }
ExprP name(std::string n) {
    auto e = make(ExprKind::Name);
    e->str = std::move(n);
    return e;
}
ExprP global(std::string n) {
    auto e = make(ExprKind::Global);
    e->str = std::move(n);
    return e;
}
ExprP upvalue(int index) {
    auto e = make(ExprKind::Upvalue);
    e->upvalIndex = index;
    return e;
}
ExprP index(ExprP obj, ExprP key) {
    auto e = make(ExprKind::Index);
    e->a = std::move(obj);
    e->b = std::move(key);
    return e;
}
ExprP call(ExprP callee, std::vector<ExprP> args) {
    auto e = make(ExprKind::Call);
    e->a = std::move(callee);
    e->args = std::move(args);
    return e;
}
ExprP methodCall(ExprP object, std::string method, std::vector<ExprP> args) {
    auto e = make(ExprKind::MethodCall);
    e->a = std::move(object);
    e->method = std::move(method);
    e->args = std::move(args);
    return e;
}
ExprP table(std::vector<TableEntry> entries) {
    auto e = make(ExprKind::Table);
    e->entries = std::move(entries);
    return e;
}
ExprP binop(std::string op, ExprP l, ExprP r) {
    auto e = make(ExprKind::Binop);
    e->op = std::move(op);
    e->a = std::move(l);
    e->b = std::move(r);
    return e;
}
ExprP unop(std::string op, ExprP operand) {
    auto e = make(ExprKind::Unop);
    e->op = std::move(op);
    e->a = std::move(operand);
    return e;
}
ExprP function(std::shared_ptr<FunctionBody> body) {
    auto e = make(ExprKind::Function);
    e->func = std::move(body);
    return e;
}
ExprP raw(std::string text) {
    auto e = make(ExprKind::Raw);
    e->str = std::move(text);
    return e;
}

std::string renderExpr(const ExprP& e) { return render(e, 0, 0); }

std::string renderBlock(const Block& block, int indent) {
    Writer w;
    renderBlockInto(w, block, indent);
    return w.os.str();
}

namespace {

bool blockUses(const Block& b, const std::string& n);

bool fnUses(const std::shared_ptr<FunctionBody>& f, const std::string& n) {
    if (!f) return false;
    // `note` carries captured upvalue names, which are real references even
    // when the body mentions them only as upvalue slots.
    size_t p = f->note.find(n);
    while (p != std::string::npos) {
        bool lb = p == 0 || !(std::isalnum((unsigned char)f->note[p - 1]) || f->note[p - 1] == '_');
        size_t e = p + n.size();
        bool rb = e >= f->note.size() || !(std::isalnum((unsigned char)f->note[e]) || f->note[e] == '_');
        if (lb && rb) return true;
        p = f->note.find(n, p + 1);
    }
    return blockUses(f->body, n);
}

bool exprUses(const ExprP& e, const std::string& n) {
    if (!e) return false;
    if (e->kind == ExprKind::Name && e->str == n) return true;
    if (exprUses(e->a, n) || exprUses(e->b, n)) return true;
    for (const ExprP& x : e->args)
        if (exprUses(x, n)) return true;
    for (const TableEntry& t : e->entries)
        if (exprUses(t.key, n) || exprUses(t.value, n)) return true;
    return fnUses(e->func, n);
}

bool statUses(const StatP& s, const std::string& n) {
    if (!s) return false;
    for (const ExprP& x : s->values)
        if (exprUses(x, n)) return true;
    for (const ExprP& x : s->targets)
        if (exprUses(x, n)) return true;
    for (const ExprP& x : s->iter)
        if (exprUses(x, n)) return true;
    if (exprUses(s->cond, n) || exprUses(s->start, n) || exprUses(s->limit, n) ||
        exprUses(s->step, n))
        return true;
    if (blockUses(s->body, n) || blockUses(s->elseBody, n)) return true;
    return fnUses(s->func, n);
}

bool blockUses(const Block& b, const std::string& n) {
    for (const StatP& s : b)
        if (statUses(s, n)) return true;
    return false;
}

}  // namespace

void pruneDeadDecls(Block& b) {
    for (size_t i = 0; i < b.size(); ++i) {
        if (!b[i]) continue;
        pruneDeadDecls(b[i]->body);
        pruneDeadDecls(b[i]->elseBody);
        if (b[i]->func) pruneDeadDecls(b[i]->func->body);
        if (b[i]->kind != StatKind::LocalDecl || !b[i]->values.empty() || b[i]->func)
            continue;
        std::vector<std::string> keep;
        for (const std::string& nm : b[i]->names) {
            bool used = false;
            for (size_t j = i + 1; j < b.size() && !used; ++j)
                if (statUses(b[j], nm)) used = true;
            if (used) keep.push_back(nm);
        }
        if (keep.empty()) {
            b.erase(b.begin() + std::ptrdiff_t(i));
            --i;
        } else {
            b[i]->names = keep;
        }
    }
}

}  // namespace ast
}  // namespace luaudec
