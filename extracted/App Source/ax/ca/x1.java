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
        x1 var3 = new x1();
        x1 var4 = var3.f(x1$c.Y);
        x1.d = var4;
        x1 var5 = new x1();
        x1 var6 = var5.f(x1$c.Z);
        x1.e = var6;
        x1 var7 = new x1();
        x1 var8 = var7.f(x1$c.n0);
        x1.f = var8;
        x1 var9 = new x1();
        x1 var10 = var9.f(x1$c.o0);
        x1.g = var10;
        x1 var11 = new x1();
        x1 var12 = var11.f(x1$c.p0);
        x1.h = var12;
        x1 var13 = new x1();
        x1 var14 = var13.f(x1$c.q0);
        x1.i = var14;
        x1 var15 = new x1();
        x1 var16 = var15.f(x1$c.r0);
        x1.j = var16;
        x1 var17 = new x1();
        x1 var18 = var17.f(x1$c.s0);
        x1.k = var18;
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
        if (p0 != null) {
            x1 var1 = new x1();
            x1 var2 = var1.g(x1$c.X, p0);
            return var2;
        }
        g.l("Value is null");
        return null;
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
        if (this.a == x1$c.X) {
            return this.b;
        }
        String var1 = this.a.name();
        d.t(var1, "Invalid tag: required Tag.INCORRECT_OFFSET, but was Tag.");
        return null;
    }

    public boolean d() {
        if (this.a == x1$c.X) {
            return true;
        }
        return false;
    }

    public x1$c e() {
        return this.a;
    }

    public boolean equals(Object p0) {
        if (p0 == this) {
            return true;
        }
        if (p0 == null) {
            return false;
        }
        if ((p0 instanceof x1)) {
            if (this.a != p0.a) {
                return false;
            }
            int var1 = this.a.ordinal();
            switch (x1$a.a[var1]) { /* cases omitted */ }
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
        int var2 = super.hashCode();
        return ((var2 * var2) + var1);
    }

    public String toString() {
        String var1 = x1$b.b.j(this, false);
        return var1;
    }
}
