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
        new x1();
        x1 var2 = new x1().f(x1$c.q);
        x1.c = var2;
        new x1();
        x1 var5 = new x1().f(x1$c.Y);
        x1.d = var5;
        new x1();
        x1 var8 = new x1().f(x1$c.Z);
        x1.e = var8;
        new x1();
        x1 var11 = new x1().f(x1$c.n0);
        x1.f = var11;
        new x1();
        x1 var14 = new x1().f(x1$c.o0);
        x1.g = var14;
        new x1();
        x1 var17 = new x1().f(x1$c.p0);
        x1.h = var17;
        new x1();
        x1 var20 = new x1().f(x1$c.q0);
        x1.i = var20;
        new x1();
        x1 var23 = new x1().f(x1$c.r0);
        x1.j = var23;
        new x1();
        x1 var26 = new x1().f(x1$c.s0);
        x1.k = var26;
        return;
    }

    private x1() {
        new Object();
        return;
    }

    public static g2 a(x1 p0) {
        return p0.b;
    }

    public static x1 c(g2 p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 14]
        }
        new x1();
        x1 var5 = new x1().g(x1$c.X, p0);
        return var5;
        g.l("Value is null");
        return 0;
    }

    private x1 f(x1$c p0) {
        new x1();
        new x1().a = p0;
        return new x1();
    }

    private x1 g(x1$c p0, g2 p1) {
        new x1();
        new x1().a = p0;
        new x1().b = p1;
        return new x1();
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
        array[idx] = this.a;
        array[idx] = this.b;
        int var3 = Arrays.hashCode(new Object[2]);
        int var4 = super.hashCode();
        return var4;
    }

    public String toString() {
        String var1 = x1$b.b.j(this, 0);
        return var1;
    }
}
