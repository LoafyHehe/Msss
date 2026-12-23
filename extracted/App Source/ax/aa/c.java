// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.aa.c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.aa;

public final class c {

    public static final c c;
    public static final c d;
    public static final c e;
    public static final c f;
    public static final c g;
    private c$c a;
    private String b;

    static {
        c var1 = new c();
        c var2 = var1.d(c$c.X);
        c.c = var2;
        c var4 = new c();
        c var5 = var4.d(c$c.Y);
        c.d = var5;
        c var7 = new c();
        c var8 = var7.d(c$c.Z);
        c.e = var8;
        c var10 = new c();
        c var11 = var10.d(c$c.n0);
        c.f = var11;
        c var13 = new c();
        c var14 = var13.d(c$c.o0);
        c.g = var14;
        return;
    }

    private c() {
        super();
        return;
    }

    public static String a(c p0) {
        return p0.b;
    }

    public static c b(String p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 14]
        }
        c var4 = new c();
        c var5 = var4.e(c$c.q, p0);
        return var5;
        g.l("Value is null");
        return 0;
    }

    private c d(c$c p0) {
        c var1 = new c();
        var1.a = p0;
        return var1;
    }

    private c e(c$c p0, String p1) {
        c var1 = new c();
        var1.a = p0;
        var1.b = p1;
        return var1;
    }

    public c$c c() {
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
        if ((p0 instanceof c) == null || (p0 instanceof c) == 0) {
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
        String var1 = c$b.b.j(this, 0);
        return var1;
    }
}
