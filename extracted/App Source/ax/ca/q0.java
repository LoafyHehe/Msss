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
        if (p0 == null || p0 == 0) {
            // jump to target [offset 14]
        }
        q0 var4 = new q0();
        q0 var5 = var4.g(q0$c.q, p0);
        return var5;
        g.l("Value is null");
        return 0;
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
        if (this.a != q0$c.q) {
            // jump to target [offset 5]
        }
        return this.b;
        String var5 = this.a.name();
        d.t(var5, "Invalid tag: required Tag.METADATA, but was Tag.");
        return 0;
    }

    public boolean c() {
        if (this.a != q0$c.q) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public q0$c e() {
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
        if ((p0 instanceof q0) == null || (p0 instanceof q0) == 0) {
            // jump to target [offset 41]
        }
        if (this.a == p0.a) {
            // jump to target [offset 3]
        }
        return 0;
        int var16 = this.a.ordinal();
        if (q0$a.a[var16] == 1) {
            // jump to target [offset 7]
        }
        if (q0$a.a[var16] == 2) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
        if (this.b == 2.b) {
            // jump to target [offset 10]
        }
        boolean var28 = this.b.equals(2.b);
        if (var28 == null || var28 == 0) {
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
        String var1 = q0$b.b.j(this, 0);
        return var1;
    }
}
