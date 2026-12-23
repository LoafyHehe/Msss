// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.f2 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

public final class f2 {

    public static final f2 c;
    public static final f2 d;
    public static final f2 e;
    public static final f2 f;
    public static final f2 g;
    public static final f2 h;
    public static final f2 i;
    public static final f2 j;
    private f2$c a;
    private g2 b;

    static {
        f2 var1 = new f2();
        f2 var2 = var1.f(f2$c.q);
        f2.c = var2;
        f2 var3 = new f2();
        f2 var4 = var3.f(f2$c.Y);
        f2.d = var4;
        f2 var5 = new f2();
        f2 var6 = var5.f(f2$c.Z);
        f2.e = var6;
        f2 var7 = new f2();
        f2 var8 = var7.f(f2$c.n0);
        f2.f = var8;
        f2 var9 = new f2();
        f2 var10 = var9.f(f2$c.o0);
        f2.g = var10;
        f2 var11 = new f2();
        f2 var12 = var11.f(f2$c.p0);
        f2.h = var12;
        f2 var13 = new f2();
        f2 var14 = var13.f(f2$c.q0);
        f2.i = var14;
        f2 var15 = new f2();
        f2 var16 = var15.f(f2$c.r0);
        f2.j = var16;
        return;
    }

    private f2() {
        super();
        return;
    }

    public static g2 a(f2 p0) {
        return p0.b;
    }

    public static f2 c(g2 p0) {
        if (p0 != null) {
            f2 var1 = new f2();
            f2 var2 = var1.g(f2$c.X, p0);
            return var2;
        }
        g.l("Value is null");
        return null;
    }

    private f2 f(f2$c p0) {
        f2 var1 = new f2();
        var1.a = p0;
        return var1;
    }

    private f2 g(f2$c p0, g2 p1) {
        f2 var1 = new f2();
        var1.a = p0;
        var1.b = p1;
        return var1;
    }

    public g2 b() {
        if (this.a == f2$c.X) {
            return this.b;
        }
        String var1 = this.a.name();
        d.t(var1, "Invalid tag: required Tag.INCORRECT_OFFSET, but was Tag.");
        return null;
    }

    public boolean d() {
        if (this.a == f2$c.X) {
            return true;
        }
        return false;
    }

    public f2$c e() {
        return this.a;
    }

    public boolean equals(Object p0) {
        if (p0 == this) {
            return true;
        }
        if (p0 == null) {
            return false;
        }
        if ((p0 instanceof f2)) {
            if (this.a != p0.a) {
                return false;
            }
            int var1 = this.a.ordinal();
            switch (f2$a.a[var1]) { /* cases omitted */ }
            return false;
            return true;
            if (this.b != p0.b) {
                boolean var2 = this.b.equals(p0.b);
                if (var2) {
                } else {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        new Object[2][0] = this.a;
        new Object[2][1] = this.b;
        int var1 = Arrays.hashCode(new Object[2]);
        return var1;
    }

    public String toString() {
        String var1 = f2$b.b.j(this, false);
        return var1;
    }
}
