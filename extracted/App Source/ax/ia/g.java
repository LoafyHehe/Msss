// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ia.g (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ia;

public final class g {

    public static final g d;
    private g$c a;
    private e b;
    private j c;

    static {
        new g();
        g var2 = new g().j(g$c.Y);
        g.d = var2;
        return;
    }

    private g() {
        new Object();
        return;
    }

    public static e a(g p0) {
        return p0.b;
    }

    public static j b(g p0) {
        return p0.c;
    }

    public static g e(e p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 14]
        }
        new g();
        g var5 = new g().k(g$c.q, p0);
        return var5;
        g.l("Value is null");
        return 0;
    }

    public static g i(j p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 14]
        }
        new g();
        g var5 = new g().l(g$c.X, p0);
        return var5;
        g.l("Value is null");
        return 0;
    }

    private g j(g$c p0) {
        new g();
        new g().a = p0;
        return new g();
    }

    private g k(g$c p0, e p1) {
        new g();
        new g().a = p0;
        new g().b = p1;
        return new g();
    }

    private g l(g$c p0, j p1) {
        new g();
        new g().a = p0;
        new g().c = p1;
        return new g();
    }

    public e c() {
        if (this.a != g$c.q) {
            // jump to target [offset 5]
        }
        return this.b;
        String var5 = this.a.name();
        d.t(var5, "Invalid tag: required Tag.INDIVIDUAL, but was Tag.");
        return 0;
    }

    public j d() {
        if (this.a != g$c.X) {
            // jump to target [offset 5]
        }
        return this.c;
        String var5 = this.a.name();
        d.t(var5, "Invalid tag: required Tag.TEAM, but was Tag.");
        return 0;
    }

    public boolean equals(Object p0) {
        if (p0 != this) {
            // jump to target [offset 3]
        }
        return 1;
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        if ((p0 instanceof g) == null || (p0 instanceof g) == 0) {
            // jump to target [offset 59]
        }
        if (this.a == p0.a) {
            // jump to target [offset 3]
        }
        return 0;
        int var16 = this.a.ordinal();
        if (g$a.a[idx] == 1) {
            // jump to target [offset 25]
        }
        if (g$a.a[idx] == 2) {
            // jump to target [offset 7]
        }
        if (g$a.a[idx] == 3) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
        if (this.c == 3.c) {
            // jump to target [offset 10]
        }
        boolean var31 = this.c.equals(3.c);
        if (var31 == null || var31 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
        if (this.b == var31.b) {
            // jump to target [offset 10]
        }
        boolean var40 = this.b.equals(var31.b);
        if (var40 == null || var40 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
        return 0;
    }

    public boolean f() {
        if (this.a != g$c.q) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public boolean g() {
        if (this.a != g$c.X) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public g$c h() {
        return this.a;
    }

    public int hashCode() {
        array[idx] = this.a;
        array[idx] = this.b;
        array[idx] = this.c;
        int var4 = Arrays.hashCode(new Object[3]);
        return var4;
    }

    public String toString() {
        String var1 = g$b.b.j(this, 0);
        return var1;
    }
}
