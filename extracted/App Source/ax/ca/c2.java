// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.c2 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.aa.b;

public final class c2 {

    public static final c2 e;
    public static final c2 f;
    public static final c2 g;
    public static final c2 h;
    public static final c2 i;
    public static final c2 j;
    public static final c2 k;
    public static final c2 l;
    private c2$c a;
    private f2 b;
    private r2 c;
    private b d;

    static {
        new c2();
        c2 var2 = new c2().j(c2$c.Z);
        c2.e = var2;
        new c2();
        c2 var5 = new c2().j(c2$c.n0);
        c2.f = var5;
        new c2();
        c2 var8 = new c2().j(c2$c.o0);
        c2.g = var8;
        new c2();
        c2 var11 = new c2().j(c2$c.p0);
        c2.h = var11;
        new c2();
        c2 var14 = new c2().j(c2$c.q0);
        c2.i = var14;
        new c2();
        c2 var17 = new c2().j(c2$c.r0);
        c2.j = var17;
        new c2();
        c2 var20 = new c2().j(c2$c.s0);
        c2.k = var20;
        new c2();
        c2 var23 = new c2().j(c2$c.t0);
        c2.l = var23;
        return;
    }

    private c2() {
        new Object();
        return;
    }

    public static f2 a(c2 p0) {
        return p0.b;
    }

    public static r2 b(c2 p0) {
        return p0.c;
    }

    public static b c(c2 p0) {
        return p0.d;
    }

    public static c2 f(f2 p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 14]
        }
        new c2();
        c2 var5 = new c2().k(c2$c.q, p0);
        return var5;
        g.l("Value is null");
        return 0;
    }

    public static c2 g(r2 p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 14]
        }
        new c2();
        c2 var5 = new c2().l(c2$c.X, p0);
        return var5;
        g.l("Value is null");
        return 0;
    }

    public static c2 h(b p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 14]
        }
        new c2();
        c2 var5 = new c2().m(c2$c.Y, p0);
        return var5;
        g.l("Value is null");
        return 0;
    }

    private c2 j(c2$c p0) {
        new c2();
        new c2().a = p0;
        return new c2();
    }

    private c2 k(c2$c p0, f2 p1) {
        new c2();
        new c2().a = p0;
        new c2().b = p1;
        return new c2();
    }

    private c2 l(c2$c p0, r2 p1) {
        new c2();
        new c2().a = p0;
        new c2().c = p1;
        return new c2();
    }

    private c2 m(c2$c p0, b p1) {
        new c2();
        new c2().a = p0;
        new c2().d = p1;
        return new c2();
    }

    public f2 d() {
        if (this.a != c2$c.q) {
            // jump to target [offset 5]
        }
        return this.b;
        String var5 = this.a.name();
        d.t(var5, "Invalid tag: required Tag.LOOKUP_FAILED, but was Tag.");
        return 0;
    }

    public boolean e() {
        if (this.a != c2$c.q) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public boolean equals(Object p0) {
        if (p0 != this) {
            // jump to target [offset 3]
        }
        return 1;
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        if ((p0 instanceof c2) == null || (p0 instanceof c2) == 0) {
            // jump to target [offset 69]
        }
        if (this.a == p0.a) {
            // jump to target [offset 3]
        }
        return 0;
        int var16 = this.a.ordinal();
        return 0;
        return 1;
        if (this.d == p0.d) {
            // jump to target [offset 10]
        }
        boolean var22 = this.d.equals(p0.d);
        if (var22 == null || var22 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
        if (this.c == var22.c) {
            // jump to target [offset 10]
        }
        boolean var31 = this.c.equals(var22.c);
        if (var31 == null || var31 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
        if (this.b == var31.b) {
            // jump to target [offset 10]
        }
        boolean var40 = this.b.equals(var31.b);
        if (var40 == null || var40 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
        return 0;
    }

    public int hashCode() {
        array[idx] = this.a;
        array[idx] = this.b;
        array[idx] = this.c;
        array[idx] = this.d;
        int var5 = Arrays.hashCode(new Object[4]);
        return var5;
    }

    public c2$c i() {
        return this.a;
    }

    public String toString() {
        String var1 = c2$b.b.j(this, 0);
        return var1;
    }
}
