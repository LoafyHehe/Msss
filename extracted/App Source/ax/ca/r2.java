// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.r2 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

public final class r2 {

    public static final r2 d;
    public static final r2 e;
    public static final r2 f;
    public static final r2 g;
    public static final r2 h;
    public static final r2 i;
    public static final r2 j;
    private r2$c a;
    private String b;
    private q2 c;

    static {
        r2 var1 = new r2();
        r2 var2 = var1.j(r2$c.Y);
        r2.d = var2;
        r2 var3 = new r2();
        r2 var4 = var3.j(r2$c.Z);
        r2.e = var4;
        r2 var5 = new r2();
        r2 var6 = var5.j(r2$c.n0);
        r2.f = var6;
        r2 var7 = new r2();
        r2 var8 = var7.j(r2$c.o0);
        r2.g = var8;
        r2 var9 = new r2();
        r2 var10 = var9.j(r2$c.p0);
        r2.h = var10;
        r2 var11 = new r2();
        r2 var12 = var11.j(r2$c.q0);
        r2.i = var12;
        r2 var13 = new r2();
        r2 var14 = var13.j(r2$c.r0);
        r2.j = var14;
        return;
    }

    private r2() {
        super();
        return;
    }

    public static String a(r2 p0) {
        return p0.b;
    }

    public static q2 b(r2 p0) {
        return p0.c;
    }

    public static r2 c(q2 p0) {
        if (p0 != null) {
            r2 var1 = new r2();
            r2 var2 = var1.k(r2$c.X, p0);
            return var2;
        }
        g.l("Value is null");
        return null;
    }

    public static r2 g() {
        r2 var1 = r2.h(null);
        return var1;
    }

    public static r2 h(String p0) {
        r2 var1 = new r2();
        r2 var2 = var1.l(r2$c.q, p0);
        return var2;
    }

    private r2 j(r2$c p0) {
        r2 var1 = new r2();
        var1.a = p0;
        return var1;
    }

    private r2 k(r2$c p0, q2 p1) {
        r2 var1 = new r2();
        var1.a = p0;
        var1.c = p1;
        return var1;
    }

    private r2 l(r2$c p0, String p1) {
        r2 var1 = new r2();
        var1.a = p0;
        var1.b = p1;
        return var1;
    }

    public boolean d() {
        if (this.a == r2$c.n0) {
            return true;
        }
        return false;
    }

    public boolean e() {
        if (this.a == r2$c.Z) {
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
        if ((p0 instanceof r2)) {
            if (this.a != p0.a) {
                return false;
            }
            int var1 = this.a.ordinal();
            switch (r2$a.a[var1]) { /* cases omitted */ }
            return false;
            return true;
            if (this.c != p0.c) {
                boolean var2 = this.c.equals(p0.c);
                if (var2) {
                } else {
                    return false;
                }
            }
            return true;
            if (this.b != p0.c.b) {
                if (this.b != null) {
                    boolean var3 = this.b.equals(p0.c.b);
                    if (var3) {
                    } else {
                        return false;
                    }
                }
            }
            return true;
        }
        return false;
    }

    public boolean f() {
        if (this.a == r2$c.Y) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        new Object[3][0] = this.a;
        new Object[3][1] = this.b;
        new Object[3][2] = this.c;
        int var1 = Arrays.hashCode(new Object[3]);
        return var1;
    }

    public r2$c i() {
        return this.a;
    }

    public String toString() {
        String var1 = r2$b.b.j(this, false);
        return var1;
    }
}
