// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.h0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

public final class h0 {

    public static final h0 c;
    public static final h0 d;
    private h0$c a;
    private m0 b;

    static {
        h0 var1 = new h0();
        h0 var2 = var1.d(h0$c.X);
        h0.c = var2;
        h0 var3 = new h0();
        h0 var4 = var3.d(h0$c.Y);
        h0.d = var4;
        return;
    }

    private h0() {
        super();
        return;
    }

    public static m0 a(h0 p0) {
        return p0.b;
    }

    public static h0 b(m0 p0) {
        if (p0 != null) {
            h0 var1 = new h0();
            h0 var2 = var1.e(h0$c.q, p0);
            return var2;
        }
        g.l("Value is null");
        return null;
    }

    private h0 d(h0$c p0) {
        h0 var1 = new h0();
        var1.a = p0;
        return var1;
    }

    private h0 e(h0$c p0, m0 p1) {
        h0 var1 = new h0();
        var1.a = p0;
        var1.b = p1;
        return var1;
    }

    public h0$c c() {
        return this.a;
    }

    public boolean equals(Object p0) {
        if (p0 == this) {
            return true;
        }
        if (p0 == null) {
            return false;
        }
        if ((p0 instanceof h0)) {
            if (this.a != p0.a) {
                return false;
            }
            int var1 = this.a.ordinal();
            if (h0$a.a[var1] != 1) {
                if (h0$a.a[var1] != 2) {
                    if (h0$a.a[var1] != 3) {
                        return false;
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
        String var1 = h0$b.b.j(this, false);
        return var1;
    }
}
