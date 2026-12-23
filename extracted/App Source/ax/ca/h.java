// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.h (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

public final class h {

    public static final h d;
    public static final h e;
    public static final h f;
    private h$c a;
    private m0 b;
    private r2 c;

    static {
        h var1 = new h();
        h var2 = var1.j(h$c.Y);
        h.d = var2;
        h var3 = new h();
        h var4 = var3.j(h$c.Z);
        h.e = var4;
        h var5 = new h();
        h var6 = var5.j(h$c.n0);
        h.f = var6;
        return;
    }

    private h() {
        super();
        return;
    }

    public static m0 a(h p0) {
        return p0.b;
    }

    public static r2 b(h p0) {
        return p0.c;
    }

    public static h g(m0 p0) {
        if (p0 != null) {
            h var1 = new h();
            h var2 = var1.k(h$c.q, p0);
            return var2;
        }
        g.l("Value is null");
        return null;
    }

    public static h h(r2 p0) {
        if (p0 != null) {
            h var1 = new h();
            h var2 = var1.l(h$c.X, p0);
            return var2;
        }
        g.l("Value is null");
        return null;
    }

    private h j(h$c p0) {
        h var1 = new h();
        var1.a = p0;
        return var1;
    }

    private h k(h$c p0, m0 p1) {
        h var1 = new h();
        var1.a = p0;
        var1.b = p1;
        return var1;
    }

    private h l(h$c p0, r2 p1) {
        h var1 = new h();
        var1.a = p0;
        var1.c = p1;
        return var1;
    }

    public m0 c() {
        if (this.a == h$c.q) {
            return this.b;
        }
        String var1 = this.a.name();
        d.t(var1, "Invalid tag: required Tag.PATH_LOOKUP, but was Tag.");
        return null;
    }

    public r2 d() {
        if (this.a == h$c.X) {
            return this.c;
        }
        String var1 = this.a.name();
        d.t(var1, "Invalid tag: required Tag.PATH_WRITE, but was Tag.");
        return null;
    }

    public boolean e() {
        if (this.a == h$c.q) {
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
        if ((p0 instanceof h)) {
            if (this.a != p0.a) {
                return false;
            }
            int var1 = this.a.ordinal();
            if (h$a.a[var1] != 1) {
                if (h$a.a[var1] != 2) {
                    if (h$a.a[var1] != 3) {
                        if (h$a.a[var1] != 4) {
                            if (h$a.a[var1] != 5) {
                                return false;
                            }
                        }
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

    public boolean f() {
        if (this.a == h$c.X) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        new Object[3][0] = this.a;
        new Object[3][1] = this.b;
        new Object[3][2] = this.c;
        int var1 = Arrays.hashCode(new Object[3]);
        return var1;
    }

    public h$c i() {
        return this.a;
    }

    public String toString() {
        String var1 = h$b.b.j(this, false);
        return var1;
    }
}
