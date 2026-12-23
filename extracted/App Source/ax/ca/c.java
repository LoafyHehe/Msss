// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

public final class c {

    private c$c a;
    private r2 b;

    private c() {
        super();
        return;
    }

    public static r2 a(c p0) {
        return p0.b;
    }

    public static c b(r2 p0) {
        if (p0 != null) {
            c var1 = new c();
            c var2 = var1.d(c$c.q, p0);
            return var2;
        }
        g.l("Value is null");
        return null;
    }

    private c d(c$c p0, r2 p1) {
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
            if (c$a.a[var1] != 1) {
                return false;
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
        String var1 = c$b.b.j(this, false);
        return var1;
    }
}
