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
        new h();
        h var2 = new h().j(h$c.Y);
        h.d = var2;
        new h();
        h var5 = new h().j(h$c.Z);
        h.e = var5;
        new h();
        h var8 = new h().j(h$c.n0);
        h.f = var8;
        return;
    }

    private h() {
        new Object();
        return;
    }

    public static m0 a(h p0) {
        return p0.b;
    }

    public static r2 b(h p0) {
        return p0.c;
    }

    public static h g(m0 p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 14]
        }
        new h();
        h var5 = new h().k(h$c.q, p0);
        return var5;
        g.l("Value is null");
        return 0;
    }

    public static h h(r2 p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 14]
        }
        new h();
        h var5 = new h().l(h$c.X, p0);
        return var5;
        g.l("Value is null");
        return 0;
    }

    private h j(h$c p0) {
        new h();
        new h().a = p0;
        return new h();
    }

    private h k(h$c p0, m0 p1) {
        new h();
        new h().a = p0;
        new h().b = p1;
        return new h();
    }

    private h l(h$c p0, r2 p1) {
        new h();
        new h().a = p0;
        new h().c = p1;
        return new h();
    }

    public m0 c() {
        if (this.a != h$c.q) {
            // jump to target [offset 5]
        }
        return this.b;
        String var5 = this.a.name();
        d.t(var5, "Invalid tag: required Tag.PATH_LOOKUP, but was Tag.");
        return 0;
    }

    public r2 d() {
        if (this.a != h$c.X) {
            // jump to target [offset 5]
        }
        return this.c;
        String var5 = this.a.name();
        d.t(var5, "Invalid tag: required Tag.PATH_WRITE, but was Tag.");
        return 0;
    }

    public boolean e() {
        if (this.a != h$c.q) {
            // jump to target [offset 4]
        }
        return 1;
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
        if ((p0 instanceof h) == null || (p0 instanceof h) == 0) {
            // jump to target [offset 65]
        }
        if (this.a == p0.a) {
            // jump to target [offset 3]
        }
        return 0;
        int var16 = this.a.ordinal();
        if (h$a.a[idx] == 1) {
            // jump to target [offset 31]
        }
        if (h$a.a[idx] == 2) {
            // jump to target [offset 13]
        }
        if (h$a.a[idx] == 3) {
            // jump to target [offset 9]
        }
        if (h$a.a[idx] == 4) {
            // jump to target [offset 6]
        }
        if (h$a.a[idx] == 5) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
        if (this.c == 5.c) {
            // jump to target [offset 10]
        }
        boolean var37 = this.c.equals(5.c);
        if (var37 == null || var37 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
        if (this.b == var37.b) {
            // jump to target [offset 10]
        }
        boolean var46 = this.b.equals(var37.b);
        if (var46 == null || var46 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
        return 0;
    }

    public boolean f() {
        if (this.a != h$c.X) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public int hashCode() {
        array[idx] = this.a;
        array[idx] = this.b;
        array[idx] = this.c;
        int var4 = Arrays.hashCode(new Object[3]);
        return var4;
    }

    public h$c i() {
        return this.a;
    }

    public String toString() {
        String var1 = h$b.b.j(this, 0);
        return var1;
    }
}
