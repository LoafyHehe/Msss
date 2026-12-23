// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k1.j (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k1;

import ax.bd.q4;
import ax.i1.b1;
import ax.i1.c1;
import ax.i1.l0;
import ax.i1.o0;
import ax.pp.c;
import ax.pq.d;
import ax.pr.a0;
import ax.pr.l;

public final class j implements b1 {

    public final l a;
    public final a0 b;
    public final c c;
    public final o0 d;
    public final f e;
    public final q4 f;
    public final d g;

    public j(l p0, a0 p1, c p2, o0 p3, f p4) {
        Class var1 = p0.getClass();
        Class var2 = p1.getClass();
        Class var3 = p2.getClass();
        Class var4 = p3.getClass();
        new Object();
        new Object().a = p0;
        new Object().b = p1;
        new Object().c = p2;
        new Object().d = p3;
        new Object().e = p4;
        new q4(2);
        new Object().f = new q4(2);
        d var13 = f.a();
        new Object().g = var13;
        return;
    }

    public final Object a(c1 p0, c p1) {
        if ((p1 instanceof h) == null || (p1 instanceof h) == 0) {
            // jump to target [offset 17]
        }
        if (r3 == null || r3 == 0) {
            // jump to target [offset 6]
        }
        p1.r0 = p1.r0;
        new h(this, p1);
        if (new h(this, p1).r0 == null || new h(this, p1).r0 == 0) {
            // jump to target [offset 22]
        }
        if (new h(this, p1).r0 != 1) {
            // jump to target [offset 14]
        }
        i.b(new h(this, p1).p0);
        d.u("call to 'resume' before 'invoke' with coroutine");
        return 0;
        i.b(new h(this, p1).p0);
        boolean var19 = this.f.q.get();
        if (var19 != null && var19 != 0) {
            // jump to target [offset 90]
        }
        boolean var23 = this.g.i();
        new b(this.a, this.b, this.c);
        Boolean var25 = Boolean.valueOf(var23);
        new h(this, p1).Z.Z = this;
        new h(this, p1).Z.n0 = new b(this.a, this.b, this.c);
        new h(this, p1).Z.o0 = var23;
        new h(this, p1).Z.r0 = 1;
        Object var30 = "call to 'resume' before 'invoke' with coroutine".b(new b(this.a, this.b, this.c), var25, new h(this, p1).Z);
        if (var30 != a.q) {
            // jump to target [offset 3]
        }
        return a.q;
        new b(this.a, this.b, this.c).close();
        if (0 != null && 0 != 0) {
            // jump to target [offset 10]
        }
        if (var23 == null || var23 == 0) {
            // jump to target [offset 7]
        }
        this.g.a(0);
        return var30;
        throw 0;
        0.close();
        q0.b(this.g, 0);
        throw this.g;
        if (this.g == null || this.g == 0) {
            // jump to target [offset 7]
        }
        this.g.a(0);
        throw var30;
        d.u("StorageConnection has already been disposed.");
        return 0;
    }

    public final o0 b() {
        return this.d;
    }

    public final void close() {
        this.f.q.set(1);
        Object var2 = this.e.invoke();
        return;
    }

    public final Object d(l0 p0, c p1) {
        if ((p1 instanceof i) == null || (p1 instanceof i) == 0) {
            // jump to target [offset 17]
        }
        if (r3 == null || r3 == 0) {
            // jump to target [offset 6]
        }
        p1.s0 = p1.s0;
        new i(this, p1);
        if (new i(this, p1).s0 == null || new i(this, p1).s0 == 0) {
            // jump to target [offset 50]
        }
        if (new i(this, p1).s0 == 1) {
            // jump to target [offset 30]
        }
        if (new i(this, p1).s0 != 2) {
            // jump to target [offset 22]
        }
        i.b(new i(this, p1).q0);
        d.u("call to 'resume' before 'invoke' with coroutine");
        return 0;
        i.b(new i(this, p1).q0);
        i.b(new i(this, p1).Z.p0);
        boolean var23 = this.f.q.get();
        if (var23 != null && var23 != 0) {
            // jump to target [offset 181]
        }
        a0 var27 = this.b.m();
        if (var27 == null || var27 == 0) {
            // jump to target [offset 167]
        }
        this.a.b(var27, new i(this, p1).n0);
        new i(this, p1).Z.Z = this;
        new i(this, p1).Z.n0 = new i(this, p1).Z.n0;
        new i(this, p1).Z.o0 = var27;
        new i(this, p1).Z.p0 = this.g;
        new i(this, p1).Z.s0 = new i(this, p1).Z.n0;
        Object var37 = this.g.b(new i(this, p1).Z);
        if (var37 != a.q) {
            // jump to target [offset 3]
        }
        new StringBuilder();
        String var42 = this.b.i();
        StringBuilder var43 = new StringBuilder().append(var42);
        StringBuilder var44 = new StringBuilder().append(".tmp");
        String var45 = new StringBuilder().toString();
        a0 var46 = var27.p(var45);
        this.a.f(var46, new i(this, p1).n0);
        Class var48 = var46.getClass();
        new b(this.a, var46, this.c);
        new i(this, p1).Z.Z = this;
        new i(this, p1).Z.n0 = this.g;
        new i(this, p1).Z.o0 = var46;
        new i(this, p1).Z.p0 = new b(this.a, var46, this.c);
        new i(this, p1).Z.s0 = 2;
        Object var55 = new i(this, p1).Z.n0.i(new b(this.a, var46, this.c), new i(this, p1).Z);
        if (var55 != a.q) {
            // jump to target [offset 3]
        }
        return a.q;
        new b(this.a, var46, this.c).close();
        if (0 != null && 0 != 0) {
            // jump to target [offset 33]
        }
        boolean var64 = this.a.g(var46);
        if (var64 == null || var64 == 0) {
            // jump to target [offset 17]
        }
        this.a.a(var46, this.b);
        this.g.a(0);
        return m.a;
        throw m.a;
        this.g.close();
        q0.b(m.a, this.g);
        throw m.a;
        boolean var75 = this.a.g(var46);
        if (var75 == null || var75 == 0) {
            // jump to target [offset 7]
        }
        this.a.e(var46);
        throw this.g;
        m.a.a(0);
        throw this.g;
        d.u("must have a parent path");
        return 0;
        d.u("StorageConnection has already been disposed.");
        return 0;
    }
}
