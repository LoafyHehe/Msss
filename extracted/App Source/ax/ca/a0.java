// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.a0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

public final class a0 {

    private a0$c a;
    private m0 b;

    private a0() {
        super();
        return;
    }

    public static m0 a(a0 p0) {
        return p0.b;
    }

    public static a0 d(m0 p0) {
        if (p0 != null) {
            a0 var1 = new a0();
            a0 var2 = var1.f(a0$c.q, p0);
            return var2;
        }
        g.l("Value is null");
        return null;
    }

    private a0 f(a0$c p0, m0 p1) {
        a0 var1 = new a0();
        var1.a = p0;
        var1.b = p1;
        return var1;
    }

    public m0 b() {
        if (this.a == a0$c.q) {
            return this.b;
        }
        String var1 = this.a.name();
        d.t(var1, "Invalid tag: required Tag.PATH, but was Tag.");
        return null;
    }

    public boolean c() {
        if (this.a == a0$c.q) {
            return true;
        }
        return false;
    }

    public a0$c e() {
        return this.a;
    }

    public boolean equals(Object p0) {
        if (p0 == this) {
            return true;
        }
        if (p0 == null) {
            return false;
        }
        if ((p0 instanceof a0)) {
            if (this.a != p0.a) {
                return false;
            }
            int var1 = this.a.ordinal();
            if (a0$a.a[var1] != 1) {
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
        String var1 = a0$b.b.j(this, false);
        return var1;
    }
}
