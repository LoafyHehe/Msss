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
        c var3 = new c();
        c var4 = var3.d(c$c.Y);
        c.d = var4;
        c var5 = new c();
        c var6 = var5.d(c$c.Z);
        c.e = var6;
        c var7 = new c();
        c var8 = var7.d(c$c.n0);
        c.f = var8;
        c var9 = new c();
        c var10 = var9.d(c$c.o0);
        c.g = var10;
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
        if (p0 != null) {
            c var1 = new c();
            c var2 = var1.e(c$c.q, p0);
            return var2;
        }
        g.l("Value is null");
        return null;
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
        if (p0 == this) {
            return true;
        }
        if (p0 == null) {
            return false;
        }
        if ((p0 instanceof c)) {
            if (this.a != p0.a) {
                return false;
            }
            int var1 = this.a.ordinal();
            switch (c$a.a[var1]) { /* cases omitted */ }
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
        return var1;
    }

    public String toString() {
        String var1 = c$b.b.j(this, false);
        return var1;
    }
}
