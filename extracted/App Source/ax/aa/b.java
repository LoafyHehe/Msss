// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.aa.b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.aa;

public final class b {

    public static final b d;
    public static final b e;
    public static final b f;
    public static final b g;
    public static final b h;
    public static final b i;
    private b$c a;
    private String b;
    private c c;

    static {
        b var1 = new b();
        b var2 = var1.f(b$c.X);
        b.d = var2;
        b var4 = new b();
        b var5 = var4.f(b$c.Y);
        b.e = var5;
        b var7 = new b();
        b var8 = var7.f(b$c.n0);
        b.f = var8;
        b var10 = new b();
        b var11 = var10.f(b$c.o0);
        b.g = var11;
        b var13 = new b();
        b var14 = var13.f(b$c.p0);
        b.h = var14;
        b var16 = new b();
        b var17 = var16.f(b$c.q0);
        b.i = var17;
        return;
    }

    private b() {
        super();
        return;
    }

    public static String a(b p0) {
        return p0.b;
    }

    public static c b(b p0) {
        return p0.c;
    }

    public static b c(c p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 14]
        }
        b var4 = new b();
        b var5 = var4.g(b$c.Z, p0);
        return var5;
        g.l("Value is null");
        return 0;
    }

    public static b e(String p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 41]
        }
        int var4 = p0.length();
        if (var4 < 1) {
            // jump to target [offset 28]
        }
        boolean var8 = Pattern.matches("(/|ptid:).*", p0);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 14]
        }
        b var12 = new b();
        b var13 = var12.h(b$c.q, p0);
        return var13;
        g.l("String does not match pattern");
        return var12;
        g.l("String is shorter than 1");
        return var12;
        g.l("Value is null");
        return var12;
    }

    private b f(b$c p0) {
        b var1 = new b();
        var1.a = p0;
        return var1;
    }

    private b g(b$c p0, c p1) {
        b var1 = new b();
        var1.a = p0;
        var1.c = p1;
        return var1;
    }

    private b h(b$c p0, String p1) {
        b var1 = new b();
        var1.a = p0;
        var1.b = p1;
        return var1;
    }

    public b$c d() {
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
        if ((p0 instanceof b) == null || (p0 instanceof b) == 0) {
            // jump to target [offset 54]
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
            // jump to target [offset 10]
        }
        boolean var31 = this.b.equals(var22.b);
        if (var31 == null || var31 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
        return 0;
    }

    public int hashCode() {
        new Object[3][0] = this.a;
        new Object[3][1] = this.b;
        new Object[3][2] = this.c;
        int var4 = Arrays.hashCode(new Object[3]);
        int var5 = super.hashCode();
        return var5;
    }

    public String toString() {
        String var1 = b$b.b.j(this, 0);
        return var1;
    }
}
