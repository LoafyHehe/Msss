// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.j0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.aa.f;

public final class j0 {

    public static final j0 d;
    private j0$c a;
    private m0 b;
    private f c;

    static {
        j0 var1 = new j0();
        j0 var2 = var1.h(j0$c.Y);
        j0.d = var2;
        return;
    }

    private j0() {
        super();
        return;
    }

    public static m0 a(j0 p0) {
        return p0.b;
    }

    public static f b(j0 p0) {
        return p0.c;
    }

    public static j0 e(m0 p0) {
        if (p0 != null) {
            j0 var1 = new j0();
            j0 var2 = var1.i(j0$c.q, p0);
            return var2;
        }
        g.l("Value is null");
        return null;
    }

    public static j0 g(f p0) {
        if (p0 != null) {
            j0 var1 = new j0();
            j0 var2 = var1.j(j0$c.X, p0);
            return var2;
        }
        g.l("Value is null");
        return null;
    }

    private j0 h(j0$c p0) {
        j0 var1 = new j0();
        var1.a = p0;
        return var1;
    }

    private j0 i(j0$c p0, m0 p1) {
        j0 var1 = new j0();
        var1.a = p0;
        var1.b = p1;
        return var1;
    }

    private j0 j(j0$c p0, f p1) {
        j0 var1 = new j0();
        var1.a = p0;
        var1.c = p1;
        return var1;
    }

    public m0 c() {
        if (this.a == j0$c.q) {
            return this.b;
        }
        String var1 = this.a.name();
        d.t(var1, "Invalid tag: required Tag.PATH, but was Tag.");
        return null;
    }

    public boolean d() {
        if (this.a == j0$c.q) {
            return true;
        }
        return false;
    }

    public boolean equals(Object p0) {
        if (p0 == this) {
            return true;
        }
        if (p0 == null) {
            return false;
        }
        if ((p0 instanceof j0)) {
            if (this.a != p0.a) {
                return false;
            }
            int var1 = this.a.ordinal();
            if (j0$a.a[var1] != 1) {
                if (j0$a.a[var1] != 2) {
                    if (j0$a.a[var1] != 3) {
                        return false;
                    }
                    return true;
                }
                if (this.c != p0.c) {
                    boolean var2 = this.c.equals(p0.c);
                    if (var2) {
                    } else {
                        return false;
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

    public j0$c f() {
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
        String var1 = j0$b.b.j(this, false);
        return var1;
    }
}
