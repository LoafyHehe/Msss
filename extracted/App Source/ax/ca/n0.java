// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.n0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

public final class n0 {

    public static final n0 c;
    private n0$c a;
    private o0 b;

    static {
        new n0();
        n0 var2 = new n0().d(n0$c.q);
        n0.c = var2;
        return;
    }

    private n0() {
        new Object();
        return;
    }

    public static o0 a(n0 p0) {
        return p0.b;
    }

    public static n0 b(o0 p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 14]
        }
        new n0();
        n0 var5 = new n0().e(n0$c.X, p0);
        return var5;
        g.l("Value is null");
        return 0;
    }

    private n0 d(n0$c p0) {
        new n0();
        new n0().a = p0;
        return new n0();
    }

    private n0 e(n0$c p0, o0 p1) {
        new n0();
        new n0().a = p0;
        new n0().b = p1;
        return new n0();
    }

    public n0$c c() {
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
        if ((p0 instanceof n0) == null || (p0 instanceof n0) == 0) {
            // jump to target [offset 40]
        }
        if (this.a == p0.a) {
            // jump to target [offset 3]
        }
        return 0;
        int var16 = this.a.ordinal();
        if (n0$a.a[idx] == 1) {
            // jump to target [offset 20]
        }
        if (n0$a.a[idx] == 2) {
            // jump to target [offset 3]
        }
        return 0;
        if (this.b == p0.b) {
            // jump to target [offset 10]
        }
        boolean var27 = this.b.equals(p0.b);
        if (var27 == null || var27 == 0) {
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
        String var1 = n0$b.b.j(this, 0);
        return var1;
    }
}
