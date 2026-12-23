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
        if (p0 == null || p0 == 0) {
            // jump to target [offset 14]
        }
        a0 var4 = new a0();
        a0 var5 = var4.f(a0$c.q, p0);
        return var5;
        g.l("Value is null");
        return 0;
    }

    private a0 f(a0$c p0, m0 p1) {
        a0 var1 = new a0();
        var1.a = p0;
        var1.b = p1;
        return var1;
    }

    public m0 b() {
        if (this.a != a0$c.q) {
            // jump to target [offset 5]
        }
        return this.b;
        String var5 = this.a.name();
        d.t(var5, "Invalid tag: required Tag.PATH, but was Tag.");
        return 0;
    }

    public boolean c() {
        if (this.a != a0$c.q) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public a0$c e() {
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
        if ((p0 instanceof a0) == null || (p0 instanceof a0) == 0) {
            // jump to target [offset 37]
        }
        if (this.a == p0.a) {
            // jump to target [offset 3]
        }
        return 0;
        int var16 = this.a.ordinal();
        if (a0$a.a[var16] == 1) {
            // jump to target [offset 3]
        }
        return 0;
        if (this.b == p0.b) {
            // jump to target [offset 10]
        }
        boolean var24 = this.b.equals(p0.b);
        if (var24 == null || var24 == 0) {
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
        String var1 = a0$b.b.j(this, 0);
        return var1;
    }
}
