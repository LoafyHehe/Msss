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
        new h0();
        h0 var2 = new h0().d(h0$c.X);
        h0.c = var2;
        new h0();
        h0 var5 = new h0().d(h0$c.Y);
        h0.d = var5;
        return;
    }

    private h0() {
        new Object();
        return;
    }

    public static m0 a(h0 p0) {
        return p0.b;
    }

    public static h0 b(m0 p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 14]
        }
        new h0();
        h0 var5 = new h0().e(h0$c.q, p0);
        return var5;
        g.l("Value is null");
        return 0;
    }

    private h0 d(h0$c p0) {
        new h0();
        new h0().a = p0;
        return new h0();
    }

    private h0 e(h0$c p0, m0 p1) {
        new h0();
        new h0().a = p0;
        new h0().b = p1;
        return new h0();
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
        if (h0$a.a[idx] == 1) {
            // jump to target [offset 10]
        }
        if (h0$a.a[idx] == 2) {
            // jump to target [offset 6]
        }
        if (h0$a.a[idx] == 3) {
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
        array[idx] = this.a;
        array[idx] = this.b;
        int var3 = Arrays.hashCode(new Object[2]);
        return var3;
    }

    public String toString() {
        String var1 = h0$b.b.j(this, 0);
        return var1;
    }
}
