// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.n1 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

public final class n1 {

    public static final n1 c;
    public static final n1 d;
    public static final n1 e;
    private n1$c a;
    private m0 b;

    static {
        n1 var1 = new n1();
        n1 var2 = var1.d(n1$c.X);
        n1.c = var2;
        n1 var3 = new n1();
        n1 var4 = var3.d(n1$c.Y);
        n1.d = var4;
        n1 var5 = new n1();
        n1 var6 = var5.d(n1$c.Z);
        n1.e = var6;
        return;
    }

    private n1() {
        super();
        return;
    }

    public static m0 a(n1 p0) {
        return p0.b;
    }

    public static n1 b(m0 p0) {
        if (p0 != null) {
            n1 var1 = new n1();
            n1 var2 = var1.e(n1$c.q, p0);
            return var2;
        }
        g.l("Value is null");
        return null;
    }

    private n1 d(n1$c p0) {
        n1 var1 = new n1();
        var1.a = p0;
        return var1;
    }

    private n1 e(n1$c p0, m0 p1) {
        n1 var1 = new n1();
        var1.a = p0;
        var1.b = p1;
        return var1;
    }

    public n1$c c() {
        return this.a;
    }

    public boolean equals(Object p0) {
        if (p0 == this) {
            return true;
        }
        if (p0 == null) {
            return false;
        }
        if ((p0 instanceof n1)) {
            if (this.a != p0.a) {
                return false;
            }
            int var1 = this.a.ordinal();
            if (n1$a.a[var1] != 1) {
                if (n1$a.a[var1] != 2) {
                    if (n1$a.a[var1] != 3) {
                        if (n1$a.a[var1] != 4) {
                            return false;
                        }
                    }
                }
                return true;
            }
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
        String var1 = n1$b.b.j(this, false);
        return var1;
    }
}
