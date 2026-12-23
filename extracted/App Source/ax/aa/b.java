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
        new b();
        b var2 = new b().f(b$c.X);
        b.d = var2;
        new b();
        b var5 = new b().f(b$c.Y);
        b.e = var5;
        new b();
        b var8 = new b().f(b$c.n0);
        b.f = var8;
        new b();
        b var11 = new b().f(b$c.o0);
        b.g = var11;
        new b();
        b var14 = new b().f(b$c.p0);
        b.h = var14;
        new b();
        b var17 = new b().f(b$c.q0);
        b.i = var17;
        return;
    }

    private b() {
        new Object();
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
        new b();
        b var5 = new b().g(b$c.Z, p0);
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
        new b();
        b var13 = new b().h(b$c.q, p0);
        return var13;
        g.l("String does not match pattern");
        return new b();
        g.l("String is shorter than 1");
        return new b();
        g.l("Value is null");
        return new b();
    }

    private b f(b$c p0) {
        new b();
        new b().a = p0;
        return new b();
    }

    private b g(b$c p0, c p1) {
        new b();
        new b().a = p0;
        new b().c = p1;
        return new b();
    }

    private b h(b$c p0, String p1) {
        new b();
        new b().a = p0;
        new b().b = p1;
        return new b();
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
        array[idx] = this.a;
        array[idx] = this.b;
        array[idx] = this.c;
        int var4 = Arrays.hashCode(new Object[3]);
        int var5 = super.hashCode();
        return var5;
    }

    public String toString() {
        String var1 = b$b.b.j(this, 0);
        return var1;
    }
}
