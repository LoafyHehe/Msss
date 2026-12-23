// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.v0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

public final class v0 {

    public static final v0 g;
    public static final v0 h;
    public static final v0 i;
    public static final v0 j;
    public static final v0 k;
    public static final v0 l;
    public static final v0 m;
    public static final v0 n;
    public static final v0 o;
    public static final v0 p;
    private v0$c a;
    private m0 b;
    private r2 c;
    private r2 d;
    private s0 e;
    private r0 f;

    static {
        v0 var1 = new v0();
        v0 var2 = var1.q(v0$c.Z);
        v0.g = var2;
        v0 var3 = new v0();
        v0 var4 = var3.q(v0$c.n0);
        v0.h = var4;
        v0 var5 = new v0();
        v0 var6 = var5.q(v0$c.o0);
        v0.i = var6;
        v0 var7 = new v0();
        v0 var8 = var7.q(v0$c.p0);
        v0.j = var8;
        v0 var9 = new v0();
        v0 var10 = var9.q(v0$c.q0);
        v0.k = var10;
        v0 var11 = new v0();
        v0 var12 = var11.q(v0$c.r0);
        v0.l = var12;
        v0 var13 = new v0();
        v0 var14 = var13.q(v0$c.s0);
        v0.m = var14;
        v0 var15 = new v0();
        v0 var16 = var15.q(v0$c.t0);
        v0.n = var16;
        v0 var17 = new v0();
        v0 var18 = var17.q(v0$c.u0);
        v0.o = var18;
        v0 var19 = new v0();
        v0 var20 = var19.q(v0$c.x0);
        v0.p = var20;
        return;
    }

    private v0() {
        super();
        return;
    }

    public static m0 a(v0 p0) {
        return p0.b;
    }

    public static r2 b(v0 p0) {
        return p0.c;
    }

    public static r2 c(v0 p0) {
        return p0.d;
    }

    public static s0 d(v0 p0) {
        return p0.e;
    }

    public static r0 e(v0 p0) {
        return p0.f;
    }

    public static v0 f(r0 p0) {
        if (p0 != null) {
            v0 var1 = new v0();
            v0 var2 = var1.r(v0$c.w0, p0);
            return var2;
        }
        g.l("Value is null");
        return null;
    }

    public static v0 g(s0 p0) {
        if (p0 != null) {
            v0 var1 = new v0();
            v0 var2 = var1.s(v0$c.v0, p0);
            return var2;
        }
        g.l("Value is null");
        return null;
    }

    public static v0 h(m0 p0) {
        if (p0 != null) {
            v0 var1 = new v0();
            v0 var2 = var1.t(v0$c.q, p0);
            return var2;
        }
        g.l("Value is null");
        return null;
    }

    public static v0 i(r2 p0) {
        if (p0 != null) {
            v0 var1 = new v0();
            v0 var2 = var1.u(v0$c.X, p0);
            return var2;
        }
        g.l("Value is null");
        return null;
    }

    public static v0 p(r2 p0) {
        if (p0 != null) {
            v0 var1 = new v0();
            v0 var2 = var1.v(v0$c.Y, p0);
            return var2;
        }
        g.l("Value is null");
        return null;
    }

    private v0 q(v0$c p0) {
        v0 var1 = new v0();
        var1.a = p0;
        return var1;
    }

    private v0 r(v0$c p0, r0 p1) {
        v0 var1 = new v0();
        var1.a = p0;
        var1.f = p1;
        return var1;
    }

    private v0 s(v0$c p0, s0 p1) {
        v0 var1 = new v0();
        var1.a = p0;
        var1.e = p1;
        return var1;
    }

    private v0 t(v0$c p0, m0 p1) {
        v0 var1 = new v0();
        var1.a = p0;
        var1.b = p1;
        return var1;
    }

    private v0 u(v0$c p0, r2 p1) {
        v0 var1 = new v0();
        var1.a = p0;
        var1.c = p1;
        return var1;
    }

    private v0 v(v0$c p0, r2 p1) {
        v0 var1 = new v0();
        var1.a = p0;
        var1.d = p1;
        return var1;
    }

    public boolean equals(Object p0) {
        if (p0 == this) {
            return true;
        }
        if (p0 == null) {
            return false;
        }
        if ((p0 instanceof v0)) {
            if (this.a != p0.a) {
                return false;
            }
            int var1 = this.a.ordinal();
            switch (v0$a.a[var1]) { /* cases omitted */ }
            return false;
            return true;
            if (this.f != p0.f) {
                boolean var2 = this.f.equals(p0.f);
                if (var2) {
                } else {
                    return false;
                }
            }
            return true;
            if (this.e != p0.f.e) {
                boolean var3 = this.e.equals(p0.f.e);
                if (var3) {
                } else {
                    return false;
                }
            }
            return true;
            if (this.d != p0.f.e.d) {
                boolean var4 = this.d.equals(p0.f.e.d);
                if (var4) {
                } else {
                    return false;
                }
            }
            return true;
            if (this.c != p0.f.e.d.c) {
                boolean var5 = this.c.equals(p0.f.e.d.c);
                if (var5) {
                } else {
                    return false;
                }
            }
            return true;
            if (this.b != p0.f.e.d.c.b) {
                boolean var6 = this.b.equals(p0.f.e.d.c.b);
                if (var6) {
                } else {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        new Object[6][0] = this.a;
        new Object[6][1] = this.b;
        new Object[6][2] = this.c;
        new Object[6][3] = this.d;
        new Object[6][4] = this.e;
        new Object[6][5] = this.f;
        int var1 = Arrays.hashCode(new Object[6]);
        return var1;
    }

    public m0 j() {
        if (this.a == v0$c.q) {
            return this.b;
        }
        String var1 = this.a.name();
        d.t(var1, "Invalid tag: required Tag.FROM_LOOKUP, but was Tag.");
        return null;
    }

    public r2 k() {
        if (this.a == v0$c.X) {
            return this.c;
        }
        String var1 = this.a.name();
        d.t(var1, "Invalid tag: required Tag.FROM_WRITE, but was Tag.");
        return null;
    }

    public boolean l() {
        if (this.a == v0$c.q) {
            return true;
        }
        return false;
    }

    public boolean m() {
        if (this.a == v0$c.X) {
            return true;
        }
        return false;
    }

    public boolean n() {
        if (this.a == v0$c.s0) {
            return true;
        }
        return false;
    }

    public v0$c o() {
        return this.a;
    }

    public String toString() {
        String var1 = v0$b.b.j(this, false);
        return var1;
    }
}
