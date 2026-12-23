// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.z0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

public final class z0 {

    public static final z0 d;
    public static final z0 e;
    private z0$c a;
    private m0 b;
    private String c;

    static {
        z0 var1 = new z0();
        z0 var2 = var1.g(z0$c.Y);
        z0.d = var2;
        z0 var3 = new z0();
        z0 var4 = var3.g(z0$c.Z);
        z0.e = var4;
        return;
    }

    private z0() {
        super();
        return;
    }

    public static m0 a(z0 p0) {
        return p0.b;
    }

    public static String b(z0 p0) {
        return p0.c;
    }

    public static z0 c() {
        z0 var1 = z0.d(null);
        return var1;
    }

    public static z0 d(String p0) {
        z0 var1 = new z0();
        z0 var2 = var1.h(z0$c.X, p0);
        return var2;
    }

    public static z0 e(m0 p0) {
        if (p0 != null) {
            z0 var1 = new z0();
            z0 var2 = var1.i(z0$c.q, p0);
            return var2;
        }
        g.l("Value is null");
        return null;
    }

    private z0 g(z0$c p0) {
        z0 var1 = new z0();
        var1.a = p0;
        return var1;
    }

    private z0 h(z0$c p0, String p1) {
        z0 var1 = new z0();
        var1.a = p0;
        var1.c = p1;
        return var1;
    }

    private z0 i(z0$c p0, m0 p1) {
        z0 var1 = new z0();
        var1.a = p0;
        var1.b = p1;
        return var1;
    }

    public boolean equals(Object p0) {
        if (p0 == this) {
            return true;
        }
        if (p0 == null) {
            return false;
        }
        if ((p0 instanceof z0)) {
            if (this.a != p0.a) {
                return false;
            }
            int var1 = this.a.ordinal();
            if (z0$a.a[var1] != 1) {
                if (z0$a.a[var1] != 2) {
                    if (z0$a.a[var1] != 3) {
                        if (z0$a.a[var1] != 4) {
                            return false;
                        }
                    }
                    return true;
                }
                if (this.c != p0.c) {
                    if (this.c != null) {
                        boolean var2 = this.c.equals(p0.c);
                        if (var2) {
                        } else {
                            return false;
                        }
                    }
                }
                return true;
            }
            if (this.b != p0.b) {
                boolean var3 = this.b.equals(p0.b);
                if (var3) {
                } else {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    public z0$c f() {
        return this.a;
    }

    public int hashCode() {
        new Object[3][0] = this.a;
        new Object[3][1] = this.b;
        new Object[3][2] = this.c;
        int var1 = Arrays.hashCode(new Object[3]);
        return var1;
    }

    public String toString() {
        String var1 = z0$b.b.j(this, false);
        return var1;
    }
}
