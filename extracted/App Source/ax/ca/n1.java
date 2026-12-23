// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.n1 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

public final class n1 {

    public static final n1 c;
    public static final n1 d;
    public static final n1 e;
    private n1$c a;
    private m0 b;

    static {
        new n1();
        n1 var2 = new n1().d(n1$c.X);
        n1.c = var2;
        new n1();
        n1 var5 = new n1().d(n1$c.Y);
        n1.d = var5;
        new n1();
        n1 var8 = new n1().d(n1$c.Z);
        n1.e = var8;
        return;
    }

    private n1() {
        new Object();
        return;
    }

    public static m0 a(n1 p0) {
        return p0.b;
    }

    public static n1 b(m0 p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 14]
        }
        new n1();
        n1 var5 = new n1().e(n1$c.q, p0);
        return var5;
        g.l("Value is null");
        return 0;
    }

    private n1 d(n1$c p0) {
        new n1();
        new n1().a = p0;
        return new n1();
    }

    private n1 e(n1$c p0, m0 p1) {
        new n1();
        new n1().a = p0;
        new n1().b = p1;
        return new n1();
    }

    public n1$c c() {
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
        if ((p0 instanceof n1) == null || (p0 instanceof n1) == 0) {
            // jump to target [offset 47]
        }
        if (this.a == p0.a) {
            // jump to target [offset 3]
        }
        return 0;
        int var16 = this.a.ordinal();
        if (n1$a.a[idx] == 1) {
            // jump to target [offset 13]
        }
        if (n1$a.a[idx] == 2) {
            // jump to target [offset 9]
        }
        if (n1$a.a[idx] == 3) {
            // jump to target [offset 6]
        }
        if (n1$a.a[idx] == 4) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
        if (this.b == 4.b) {
            // jump to target [offset 10]
        }
        boolean var34 = this.b.equals(4.b);
        if (var34 == null || var34 == 0) {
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
        String var1 = n1$b.b.j(this, 0);
        return var1;
    }
}
