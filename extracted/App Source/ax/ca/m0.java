// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.m0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

public final class m0 {

    public static final m0 c;
    public static final m0 d;
    public static final m0 e;
    public static final m0 f;
    public static final m0 g;
    public static final m0 h;
    public static final m0 i;
    private m0$c a;
    private String b;

    static {
        m0 var1 = new m0();
        m0 var2 = var1.g(m0$c.X);
        m0.c = var2;
        m0 var4 = new m0();
        m0 var5 = var4.g(m0$c.Y);
        m0.d = var5;
        m0 var7 = new m0();
        m0 var8 = var7.g(m0$c.Z);
        m0.e = var8;
        m0 var10 = new m0();
        m0 var11 = var10.g(m0$c.n0);
        m0.f = var11;
        m0 var13 = new m0();
        m0 var14 = var13.g(m0$c.o0);
        m0.g = var14;
        m0 var16 = new m0();
        m0 var17 = var16.g(m0$c.p0);
        m0.h = var17;
        m0 var19 = new m0();
        m0 var20 = var19.g(m0$c.q0);
        m0.i = var20;
        return;
    }

    private m0() {
        super();
        return;
    }

    public static String a(m0 p0) {
        return p0.b;
    }

    public static m0 d() {
        m0 var1 = m0.e(0);
        return var1;
    }

    public static m0 e(String p0) {
        m0 var1 = new m0();
        m0 var2 = var1.h(m0$c.q, p0);
        return var2;
    }

    private m0 g(m0$c p0) {
        m0 var1 = new m0();
        var1.a = p0;
        return var1;
    }

    private m0 h(m0$c p0, String p1) {
        m0 var1 = new m0();
        var1.a = p0;
        var1.b = p1;
        return var1;
    }

    public boolean b() {
        if (this.a != m0$c.X) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public boolean c() {
        if (this.a != m0$c.n0) {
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
        if ((p0 instanceof m0) == null || (p0 instanceof m0) == 0) {
            // jump to target [offset 41]
        }
        if (this.a == p0.a) {
            // jump to target [offset 3]
        }
        return 0;
        int var16 = this.a.ordinal();
        return 0;
        return 1;
        if (this.b == p0.b) {
            // jump to target [offset 12]
        }
        if (this.b == null || this.b == 0) {
            // jump to target [offset 9]
        }
        boolean var25 = this.b.equals(p0.b);
        if (var25 == null || var25 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
        return 0;
    }

    public m0$c f() {
        return this.a;
    }

    public int hashCode() {
        new Object[2][0] = this.a;
        new Object[2][1] = this.b;
        int var3 = Arrays.hashCode(new Object[2]);
        return var3;
    }

    public String toString() {
        String var1 = m0$b.b.j(this, 0);
        return var1;
    }
}
