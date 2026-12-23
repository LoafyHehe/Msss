// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.o (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

public final class o {

    public static final o c;
    public static final o d;
    private o$c a;
    private m0 b;

    static {
        o var1 = new o();
        o var2 = var1.f(o$c.X);
        o.c = var2;
        o var4 = new o();
        o var5 = var4.f(o$c.Y);
        o.d = var5;
        return;
    }

    private o() {
        super();
        return;
    }

    public static m0 a(o p0) {
        return p0.b;
    }

    public static o d(m0 p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 14]
        }
        o var4 = new o();
        o var5 = var4.g(o$c.q, p0);
        return var5;
        g.l("Value is null");
        return 0;
    }

    private o f(o$c p0) {
        o var1 = new o();
        var1.a = p0;
        return var1;
    }

    private o g(o$c p0, m0 p1) {
        o var1 = new o();
        var1.a = p0;
        var1.b = p1;
        return var1;
    }

    public m0 b() {
        if (this.a != o$c.q) {
            // jump to target [offset 5]
        }
        return this.b;
        String var5 = this.a.name();
        d.t(var5, "Invalid tag: required Tag.PATH, but was Tag.");
        return 0;
    }

    public boolean c() {
        if (this.a != o$c.q) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public o$c e() {
        return this.a;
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
        if ((p0 instanceof o) == null || (p0 instanceof o) == 0) {
            // jump to target [offset 44]
        }
        if (this.a == p0.a) {
            // jump to target [offset 3]
        }
        return 0;
        int var16 = this.a.ordinal();
        if (o$a.a[var16] == 1) {
            // jump to target [offset 10]
        }
        if (o$a.a[var16] == 2) {
            // jump to target [offset 6]
        }
        if (o$a.a[var16] == 3) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
        if (this.b == 3.b) {
            // jump to target [offset 10]
        }
        boolean var31 = this.b.equals(3.b);
        if (var31 == null || var31 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
        return 0;
    }

    public int hashCode() {
        new Object[2][0] = this.a;
        new Object[2][1] = this.b;
        int var3 = Arrays.hashCode(new Object[2]);
        return var3;
    }

    public String toString() {
        String var1 = o$b.b.j(this, 0);
        return var1;
    }
}
