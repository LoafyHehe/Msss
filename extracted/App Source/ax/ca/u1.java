// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.u1 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.aa.b;

public final class u1 {

    public static final u1 d;
    public static final u1 e;
    public static final u1 f;
    private u1$c a;
    private o2 b;
    private b c;

    static {
        u1 var1 = new u1();
        u1 var2 = var1.h(u1$c.Y);
        u1.d = var2;
        u1 var3 = new u1();
        u1 var4 = var3.h(u1$c.Z);
        u1.e = var4;
        u1 var5 = new u1();
        u1 var6 = var5.h(u1$c.n0);
        u1.f = var6;
        return;
    }

    private u1() {
        super();
        return;
    }

    public static o2 a(u1 p0) {
        return p0.b;
    }

    public static b b(u1 p0) {
        return p0.c;
    }

    public static u1 e(o2 p0) {
        if (p0 != null) {
            u1 var1 = new u1();
            u1 var2 = var1.i(u1$c.q, p0);
            return var2;
        }
        g.l("Value is null");
        return null;
    }

    public static u1 f(b p0) {
        if (p0 != null) {
            u1 var1 = new u1();
            u1 var2 = var1.j(u1$c.X, p0);
            return var2;
        }
        g.l("Value is null");
        return null;
    }

    private u1 h(u1$c p0) {
        u1 var1 = new u1();
        var1.a = p0;
        return var1;
    }

    private u1 i(u1$c p0, o2 p1) {
        u1 var1 = new u1();
        var1.a = p0;
        var1.b = p1;
        return var1;
    }

    private u1 j(u1$c p0, b p1) {
        u1 var1 = new u1();
        var1.a = p0;
        var1.c = p1;
        return var1;
    }

    public o2 c() {
        if (this.a == u1$c.q) {
            return this.b;
        }
        String var1 = this.a.name();
        d.t(var1, "Invalid tag: required Tag.PATH, but was Tag.");
        return null;
    }

    public boolean d() {
        if (this.a == u1$c.q) {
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
        if ((p0 instanceof u1)) {
            if (this.a != p0.a) {
                return false;
            }
            int var1 = this.a.ordinal();
            if (u1$a.a[var1] != 1) {
                if (u1$a.a[var1] != 2) {
                    if (u1$a.a[var1] != 3) {
                        if (u1$a.a[var1] != 4) {
                            if (u1$a.a[var1] != 5) {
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

    public u1$c g() {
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
        String var1 = u1$b.b.j(this, false);
        return var1;
    }
}
