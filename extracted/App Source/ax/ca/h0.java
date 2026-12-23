// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.h0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

public final class h0 {

    public static final h0 c;
    public static final h0 d;
    private h0$c a;
    private m0 b;

    static {
        h0 var1 = new h0();
        h0 var2 = var1.d(h0$c.X);
        h0.c = var2;
        h0 var4 = new h0();
        h0 var5 = var4.d(h0$c.Y);
        h0.d = var5;
        return;
    }

    private h0() {
        super();
        return;
    }

    public static m0 a(h0 p0) {
        return p0.b;
    }

    public static h0 b(m0 p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 14]
        }
        h0 var4 = new h0();
        h0 var5 = var4.e(h0$c.q, p0);
        return var5;
        g.l("Value is null");
        return 0;
    }

    private h0 d(h0$c p0) {
        h0 var1 = new h0();
        var1.a = p0;
        return var1;
    }

    private h0 e(h0$c p0, m0 p1) {
        h0 var1 = new h0();
        var1.a = p0;
        var1.b = p1;
        return var1;
    }

    public h0$c c() {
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
        if ((p0 instanceof h0) == null || (p0 instanceof h0) == 0) {
            // jump to target [offset 44]
        }
        if (this.a == p0.a) {
            // jump to target [offset 3]
        }
        return 0;
        int var16 = this.a.ordinal();
        if (h0$a.a[var16] == 1) {
            // jump to target [offset 10]
        }
        if (h0$a.a[var16] == 2) {
            // jump to target [offset 6]
        }
        if (h0$a.a[var16] == 3) {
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
        String var1 = h0$b.b.j(this, 0);
        return var1;
    }
}
