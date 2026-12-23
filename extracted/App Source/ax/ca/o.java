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
        o var3 = new o();
        o var4 = var3.f(o$c.Y);
        o.d = var4;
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
        if (p0 != null) {
            o var1 = new o();
            o var2 = var1.g(o$c.q, p0);
            return var2;
        }
        g.l("Value is null");
        return null;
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
        if (this.a == o$c.q) {
            return this.b;
        }
        String var1 = this.a.name();
        d.t(var1, "Invalid tag: required Tag.PATH, but was Tag.");
        return null;
    }

    public boolean c() {
        if (this.a == o$c.q) {
            return true;
        }
        return false;
    }

    public o$c e() {
        return this.a;
    }

    public boolean equals(Object p0) {
        if (p0 == this) {
            return true;
        }
        if (p0 == null) {
            return false;
        }
        if ((p0 instanceof o)) {
            if (this.a != p0.a) {
                return false;
            }
            int var1 = this.a.ordinal();
            if (o$a.a[var1] != 1) {
                if (o$a.a[var1] != 2) {
                    if (o$a.a[var1] != 3) {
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
        String var1 = o$b.b.j(this, false);
        return var1;
    }
}
