// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.x1 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

public final class x1 {

    public static final x1 c;
    public static final x1 d;
    public static final x1 e;
    public static final x1 f;
    public static final x1 g;
    public static final x1 h;
    public static final x1 i;
    public static final x1 j;
    public static final x1 k;
    private x1$c a;
    private g2 b;

    static {
        x1 var1 = new x1();
        x1 var2 = var1.f(x1$c.q);
        x1.c = var2;
        x1 var4 = new x1();
        x1 var5 = var4.f(x1$c.Y);
        x1.d = var5;
        x1 var7 = new x1();
        x1 var8 = var7.f(x1$c.Z);
        x1.e = var8;
        x1 var10 = new x1();
        x1 var11 = var10.f(x1$c.n0);
        x1.f = var11;
        x1 var13 = new x1();
        x1 var14 = var13.f(x1$c.o0);
        x1.g = var14;
        x1 var16 = new x1();
        x1 var17 = var16.f(x1$c.p0);
        x1.h = var17;
        x1 var19 = new x1();
        x1 var20 = var19.f(x1$c.q0);
        x1.i = var20;
        x1 var22 = new x1();
        x1 var23 = var22.f(x1$c.r0);
        x1.j = var23;
        x1 var25 = new x1();
        x1 var26 = var25.f(x1$c.s0);
        x1.k = var26;
        return;
    }

    private x1() {
        super();
        return;
    }

    public static g2 a(x1 p0) {
        return p0.b;
    }

    public static x1 c(g2 p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 14]
        }
        x1 var4 = new x1();
        x1 var5 = var4.g(x1$c.X, p0);
        return var5;
        g.l("Value is null");
        return 0;
    }

    private x1 f(x1$c p0) {
        x1 var1 = new x1();
        var1.a = p0;
        return var1;
    }

    private x1 g(x1$c p0, g2 p1) {
        x1 var1 = new x1();
        var1.a = p0;
        var1.b = p1;
        return var1;
    }

    public g2 b() {
        if (this.a != x1$c.X) {
            // jump to target [offset 5]
        }
        return this.b;
        String var5 = this.a.name();
        d.t(var5, "Invalid tag: required Tag.INCORRECT_OFFSET, but was Tag.");
        return 0;
    }

    public boolean d() {
        if (this.a != x1$c.X) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public x1$c e() {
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
        if ((p0 instanceof x1) == null || (p0 instanceof x1) == 0) {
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
        int var4 = super.hashCode();
        return var4;
    }

    public String toString() {
        String var1 = x1$b.b.j(this, 0);
        return var1;
    }
}
