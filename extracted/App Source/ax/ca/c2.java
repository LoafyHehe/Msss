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
        c2 var3 = new c2();
        c2 var4 = var3.j(c2$c.n0);
        c2.f = var4;
        c2 var5 = new c2();
        c2 var6 = var5.j(c2$c.o0);
        c2.g = var6;
        c2 var7 = new c2();
        c2 var8 = var7.j(c2$c.p0);
        c2.h = var8;
        c2 var9 = new c2();
        c2 var10 = var9.j(c2$c.q0);
        c2.i = var10;
        c2 var11 = new c2();
        c2 var12 = var11.j(c2$c.r0);
        c2.j = var12;
        c2 var13 = new c2();
        c2 var14 = var13.j(c2$c.s0);
        c2.k = var14;
        c2 var15 = new c2();
        c2 var16 = var15.j(c2$c.t0);
        c2.l = var16;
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
        if (p0 != null) {
            c2 var1 = new c2();
            c2 var2 = var1.k(c2$c.q, p0);
            return var2;
        }
        g.l("Value is null");
        return null;
    }

    public static c2 g(r2 p0) {
        if (p0 != null) {
            c2 var1 = new c2();
            c2 var2 = var1.l(c2$c.X, p0);
            return var2;
        }
        g.l("Value is null");
        return null;
    }

    public static c2 h(b p0) {
        if (p0 != null) {
            c2 var1 = new c2();
            c2 var2 = var1.m(c2$c.Y, p0);
            return var2;
        }
        g.l("Value is null");
        return null;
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
        if (this.a == c2$c.q) {
            return this.b;
        }
        String var1 = this.a.name();
        d.t(var1, "Invalid tag: required Tag.LOOKUP_FAILED, but was Tag.");
        return null;
    }

    public boolean e() {
        if (this.a == c2$c.q) {
            return true;
        }
        return false;
    }

    public boolean equals(Object p0) {
        if (p0 == this) {
            return true;
        }
        if (p0 == null) {
            return false;
        }
        if ((p0 instanceof c2)) {
            if (this.a != p0.a) {
                return false;
            }
            int var1 = this.a.ordinal();
            switch (c2$a.a[var1]) { /* cases omitted */ }
            return false;
            return true;
            if (this.d != p0.d) {
                boolean var2 = this.d.equals(p0.d);
                if (var2) {
                } else {
                    return false;
                }
            }
            return true;
            if (this.c != p0.d.c) {
                boolean var3 = this.c.equals(p0.d.c);
                if (var3) {
                } else {
                    return false;
                }
            }
            return true;
            if (this.b != p0.d.c.b) {
                boolean var4 = this.b.equals(p0.d.c.b);
                if (var4) {
                } else {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        new Object[4][0] = this.a;
        new Object[4][1] = this.b;
        new Object[4][2] = this.c;
        new Object[4][3] = this.d;
        int var1 = Arrays.hashCode(new Object[4]);
        return var1;
    }

    public c2$c i() {
        return this.a;
    }

    public String toString() {
        String var1 = c2$b.b.j(this, false);
        return var1;
    }
}
