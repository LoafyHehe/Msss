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
        b var3 = new b();
        b var4 = var3.f(b$c.Y);
        b.e = var4;
        b var5 = new b();
        b var6 = var5.f(b$c.n0);
        b.f = var6;
        b var7 = new b();
        b var8 = var7.f(b$c.o0);
        b.g = var8;
        b var9 = new b();
        b var10 = var9.f(b$c.p0);
        b.h = var10;
        b var11 = new b();
        b var12 = var11.f(b$c.q0);
        b.i = var12;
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
        if (p0 != null) {
            b var1 = new b();
            b var2 = var1.g(b$c.Z, p0);
            return var2;
        }
        g.l("Value is null");
        return null;
    }

    public static b e(String p0) {
        if (p0 != null) {
            int var1 = p0.length();
            if (var1 >= 1) {
                boolean var2 = Pattern.matches("(/|ptid:).*", p0);
                if (var2) {
                    b var3 = new b();
                    b var4 = var3.h(b$c.q, p0);
                    return var4;
                }
                g.l("String does not match pattern");
                return null;
            }
            g.l("String is shorter than 1");
            return null;
        }
        g.l("Value is null");
        return null;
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
        if (p0 == this) {
            return true;
        }
        if (p0 == null) {
            return false;
        }
        if ((p0 instanceof b)) {
            if (this.a != p0.a) {
                return false;
            }
            int var1 = this.a.ordinal();
            switch (b$a.a[var1]) { /* cases omitted */ }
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
                boolean var3 = this.b.equals(p0.c.b);
                if (var3) {
                } else {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        new Object[3][0] = this.a;
        new Object[3][1] = this.b;
        new Object[3][2] = this.c;
        int var1 = Arrays.hashCode(new Object[3]);
        int var2 = super.hashCode();
        return ((var2 * var2) + var1);
    }

    public String toString() {
        String var1 = b$b.b.j(this, false);
        return var1;
    }
}
