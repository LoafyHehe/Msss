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
        r2 var4 = new r2();
        r2 var5 = var4.j(r2$c.Z);
        r2.e = var5;
        r2 var7 = new r2();
        r2 var8 = var7.j(r2$c.n0);
        r2.f = var8;
        r2 var10 = new r2();
        r2 var11 = var10.j(r2$c.o0);
        r2.g = var11;
        r2 var13 = new r2();
        r2 var14 = var13.j(r2$c.p0);
        r2.h = var14;
        r2 var16 = new r2();
        r2 var17 = var16.j(r2$c.q0);
        r2.i = var17;
        r2 var19 = new r2();
        r2 var20 = var19.j(r2$c.r0);
        r2.j = var20;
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
        if (p0 == null || p0 == 0) {
            // jump to target [offset 14]
        }
        r2 var4 = new r2();
        r2 var5 = var4.k(r2$c.X, p0);
        return var5;
        g.l("Value is null");
        return 0;
    }

    public static r2 g() {
        r2 var1 = r2.h(0);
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
        if (this.a != r2$c.n0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public boolean e() {
        if (this.a != r2$c.Z) {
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
        if ((p0 instanceof r2) == null || (p0 instanceof r2) == 0) {
            // jump to target [offset 56]
        }
        if (this.a == p0.a) {
            // jump to target [offset 3]
        }
        return 0;
        int var16 = this.a.ordinal();
        return 0;
        return 1;
        if (this.c == p0.c) {
            // jump to target [offset 10]
        }
        boolean var22 = this.c.equals(p0.c);
        if (var22 == null || var22 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
        if (this.b == var22.b) {
            // jump to target [offset 12]
        }
        if (this.b == null || this.b == 0) {
            // jump to target [offset 9]
        }
        boolean var34 = this.b.equals(var22.b);
        if (var34 == null || var34 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
        return 0;
    }

    public boolean f() {
        if (this.a != r2$c.Y) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public int hashCode() {
        new Object[3][0] = this.a;
        new Object[3][1] = this.b;
        new Object[3][2] = this.c;
        int var4 = Arrays.hashCode(new Object[3]);
        return var4;
    }

    public r2$c i() {
        return this.a;
    }

    public String toString() {
        String var1 = r2$b.b.j(this, 0);
        return var1;
    }
}
