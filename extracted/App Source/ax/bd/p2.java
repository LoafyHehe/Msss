// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.p2 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import ax.fd.d;
import ax.fd.i;
import ax.jq.b;
import ax.jq.c;
import ax.pp.c;
import ax.wc.q0;
import ax.zo.a;
import java.util.List;
import java.util.Map;

public final class p2 implements y1, b, a, d, q0 {

    public Object q;

    public p2(Object p0) {
        this.q = p0;
        new Object();
        return;
    }

    public Object a() {
        if (this.q == null || this.q == 0) {
            // jump to target [offset 7]
        }
        Object var4 = this.q.a();
        return var4;
        u.k();
        return 0;
    }

    public void b(String p0, int p1, Throwable p2, byte[] p3, Map p4) {
        this.q.z(p0, p1, p2, p3, p4);
        return;
    }

    public void d(i p0) {
        Exception var1 = p0.h();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 21]
        }
        boolean var5 = p0.j();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 7]
        }
        boolean var9 = this.q.q(0);
        return;
        Object var11 = 0.i();
        this.q.f(var11);
        return;
        new h$a(var5);
        this.q.f(new h$a(var5));
        return;
    }

    public Object e(c p0, c p1) {
        if ((p1 instanceof a) == null || (p1 instanceof a) == 0) {
            // jump to target [offset 17]
        }
        if (r3 == null || r3 == 0) {
            // jump to target [offset 6]
        }
        p1.p0 = p1.p0;
        new a(this, p1);
        if (new a(this, p1).p0 == null || new a(this, p1).p0 == 0) {
            // jump to target [offset 19]
        }
        if (new a(this, p1).p0 != 1) {
            // jump to target [offset 10]
        }
        i.b(new a(this, p1).n0);
        d.u("call to 'resume' before 'invoke' with coroutine");
        return 0;
        i.b(new a(this, p1).n0);
        f var19 = new a(this, p1).a();
        new n(0, var19);
        new a(this, p1).Z = new n(0, var19);
        new a(this, p1).p0 = 1;
        Object var23 = this.q.i(new n(0, var19), new a(this, p1));
        if (var23 != a.q) {
            // jump to target [offset 3]
        }
        if (m.a != a.q) {
            // jump to target [offset 3]
        }
        return a.q;
        new n(0, var19).o();
        return m.a;
        new n(0, var19).o();
        throw m.a;
    }

    public void f(int p0, String p1, List p2, boolean p3, boolean p4) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 81]
        }
        if (p0 == 1) {
            // jump to target [offset 51]
        }
        if (p0 == 3) {
            // jump to target [offset 41]
        }
        if (p0 == 4) {
            // jump to target [offset 10]
        }
        d3.m(this.q.q.o0);
        if (p3 == null || p3 == 0) {
            // jump to target [offset 10]
        }
        d3.m(this.q.q.o0);
        if (p4 != null && p4 != 0) {
            // jump to target [offset 10]
        }
        d3.m(this.q.q.o0);
        d3.m(this.q.q.o0);
        d3.m(this.q.q.o0);
        if (p3 == null || p3 == 0) {
            // jump to target [offset 10]
        }
        d3.m(this.q.q.o0);
        if (p4 != null && p4 != 0) {
            // jump to target [offset 10]
        }
        d3.m(this.q.q.o0);
        d3.m(this.q.q.o0);
        d3.m(this.q.q.o0);
        int var34 = p2.size();
        if (var34 == 1) {
            // jump to target [offset 39]
        }
        if (var34 == 2) {
            // jump to target [offset 24]
        }
        if (var34 == 3) {
            // jump to target [offset 6]
        }
        this.q.q.o0.v0.a(p1);
        return;
        Object var46 = p2.get(0);
        Object var47 = p2.get(1);
        Object var48 = p2.get(2);
        this.q.q.o0.v0.d(p1, var46, var47, var48);
        return;
        Object var51 = var48.get(var47);
        Object var52 = var48.get(1);
        this.q.q.o0.v0.c(p1, var51, var52);
        return;
        Object var55 = var52.get(var47);
        this.q.q.o0.v0.b(var55, p1);
        return;
    }

    public Object get() {
        Class var1 = this.q.q.getClass();
        Class var2 = k0.a.getClass();
        b var3 = k0.a(this.q.q);
        return var3;
    }
}
