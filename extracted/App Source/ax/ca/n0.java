// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.n0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

public final class n0 {

    public static final n0 c;
    private n0$c a;
    private o0 b;

    static {
        n0 var1 = new n0();
        n0 var2 = var1.d(n0$c.q);
        n0.c = var2;
        return;
    }

    private n0() {
        super();
        return;
    }

    public static o0 a(n0 p0) {
        return p0.b;
    }

    public static n0 b(o0 p0) {
        if (p0 != null) {
            n0 var1 = new n0();
            n0 var2 = var1.e(n0$c.X, p0);
            return var2;
        }
        g.l("Value is null");
        return null;
    }

    private n0 d(n0$c p0) {
        n0 var1 = new n0();
        var1.a = p0;
        return var1;
    }

    private n0 e(n0$c p0, o0 p1) {
        n0 var1 = new n0();
        var1.a = p0;
        var1.b = p1;
        return var1;
    }

    public n0$c c() {
        return this.a;
    }

    public boolean equals(Object p0) {
        if (p0 == this) {
            return true;
        }
        if (p0 == null) {
            return false;
        }
        if ((p0 instanceof n0)) {
            if (this.a != p0.a) {
                return false;
            }
            int var1 = this.a.ordinal();
            if (n0$a.a[var1] != 1) {
                if (n0$a.a[var1] != 2) {
                    return false;
                }
                if (this.b != p0.b) {
                    boolean var2 = this.b.equals(p0.b);
                    if (var2) {
                    } else {
                        return false;
                    }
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
        String var1 = n0$b.b.j(this, false);
        return var1;
    }
}
