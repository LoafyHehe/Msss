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
        c2 var1 = new c2();
        c2 var2 = var1.j(c2$c.Z);
        c2.e = var2;
        c2 var4 = new c2();
        c2 var5 = var4.j(c2$c.n0);
        c2.f = var5;
        c2 var7 = new c2();
        c2 var8 = var7.j(c2$c.o0);
        c2.g = var8;
        c2 var10 = new c2();
        c2 var11 = var10.j(c2$c.p0);
        c2.h = var11;
        c2 var13 = new c2();
        c2 var14 = var13.j(c2$c.q0);
        c2.i = var14;
        c2 var16 = new c2();
        c2 var17 = var16.j(c2$c.r0);
        c2.j = var17;
        c2 var19 = new c2();
        c2 var20 = var19.j(c2$c.s0);
        c2.k = var20;
        c2 var22 = new c2();
        c2 var23 = var22.j(c2$c.t0);
        c2.l = var23;
        return;
    }

    private c2() {
        super();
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
        c2 var4 = new c2();
        c2 var5 = var4.k(c2$c.q, p0);
        return var5;
        g.l("Value is null");
        return 0;
    }

    public static c2 g(r2 p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 14]
        }
        c2 var4 = new c2();
        c2 var5 = var4.l(c2$c.X, p0);
        return var5;
        g.l("Value is null");
        return 0;
    }

    public static c2 h(b p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 14]
        }
        c2 var4 = new c2();
        c2 var5 = var4.m(c2$c.Y, p0);
        return var5;
        g.l("Value is null");
        return 0;
    }

    private c2 j(c2$c p0) {
        c2 var1 = new c2();
        var1.a = p0;
        return var1;
    }

    private c2 k(c2$c p0, f2 p1) {
        c2 var1 = new c2();
        var1.a = p0;
        var1.b = p1;
        return var1;
    }

    private c2 l(c2$c p0, r2 p1) {
        c2 var1 = new c2();
        var1.a = p0;
        var1.c = p1;
        return var1;
    }

    private c2 m(c2$c p0, b p1) {
        c2 var1 = new c2();
        var1.a = p0;
        var1.d = p1;
        return var1;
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
        new Object[4][0] = this.a;
        new Object[4][1] = this.b;
        new Object[4][2] = this.c;
        new Object[4][3] = this.d;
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
