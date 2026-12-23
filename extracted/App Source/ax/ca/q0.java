// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.q0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

public final class q0 {

    public static final q0 c;
    private q0$c a;
    private p0 b;

    static {
        q0 var1 = new q0();
        q0 var2 = var1.f(q0$c.X);
        q0.c = var2;
        return;
    }

    private q0() {
        super();
        return;
    }

    public static p0 a(q0 p0) {
        return p0.b;
    }

    public static q0 d(p0 p0) {
        if (p0 != null) {
            q0 var1 = new q0();
            q0 var2 = var1.g(q0$c.q, p0);
            return var2;
        }
        g.l("Value is null");
        return null;
    }

    private q0 f(q0$c p0) {
        q0 var1 = new q0();
        var1.a = p0;
        return var1;
    }

    private q0 g(q0$c p0, p0 p1) {
        q0 var1 = new q0();
        var1.a = p0;
        var1.b = p1;
        return var1;
    }

    public p0 b() {
        if (this.a == q0$c.q) {
            return this.b;
        }
        String var1 = this.a.name();
        d.t(var1, "Invalid tag: required Tag.METADATA, but was Tag.");
        return null;
    }

    public boolean c() {
        if (this.a == q0$c.q) {
            return true;
        }
        return false;
    }

    public q0$c e() {
        return this.a;
    }

    public boolean equals(Object p0) {
        if (p0 == this) {
            return true;
        }
        if (p0 == null) {
            return false;
        }
        if ((p0 instanceof q0)) {
            if (this.a != p0.a) {
                return false;
            }
            int var1 = this.a.ordinal();
            if (q0$a.a[var1] != 1) {
                if (q0$a.a[var1] != 2) {
                    return false;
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
        String var1 = q0$b.b.j(this, false);
        return var1;
    }
}
