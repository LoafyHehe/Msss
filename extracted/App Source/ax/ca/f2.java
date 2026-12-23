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
        f2 var4 = new f2();
        f2 var5 = var4.f(f2$c.Y);
        f2.d = var5;
        f2 var7 = new f2();
        f2 var8 = var7.f(f2$c.Z);
        f2.e = var8;
        f2 var10 = new f2();
        f2 var11 = var10.f(f2$c.n0);
        f2.f = var11;
        f2 var13 = new f2();
        f2 var14 = var13.f(f2$c.o0);
        f2.g = var14;
        f2 var16 = new f2();
        f2 var17 = var16.f(f2$c.p0);
        f2.h = var17;
        f2 var19 = new f2();
        f2 var20 = var19.f(f2$c.q0);
        f2.i = var20;
        f2 var22 = new f2();
        f2 var23 = var22.f(f2$c.r0);
        f2.j = var23;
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
        if (p0 == null || p0 == 0) {
            // jump to target [offset 14]
        }
        f2 var4 = new f2();
        f2 var5 = var4.g(f2$c.X, p0);
        return var5;
        g.l("Value is null");
        return 0;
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
        if (this.a != f2$c.X) {
            // jump to target [offset 5]
        }
        return this.b;
        String var5 = this.a.name();
        d.t(var5, "Invalid tag: required Tag.INCORRECT_OFFSET, but was Tag.");
        return 0;
    }

    public boolean d() {
        if (this.a != f2$c.X) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public f2$c e() {
        return this.a;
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
        if ((p0 instanceof f2) == null || (p0 instanceof f2) == 0) {
            // jump to target [offset 39]
        }
        if (this.a == p0.a) {
            // jump to target [offset 3]
        }
        return 0;
        int var16 = this.a.ordinal();
        return 0;
        return 1;
        if (this.b == p0.b) {
            // jump to target [offset 10]
        }
        boolean var22 = this.b.equals(p0.b);
        if (var22 == null || var22 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
        return 0;
    }

    public int hashCode() {
        new Object[2][0] = this.a;
        new Object[2][1] = this.b;
        int var3 = Arrays.hashCode(new Object[2]);
        return var3;
    }

    public String toString() {
        String var1 = f2$b.b.j(this, 0);
        return var1;
    }
}
