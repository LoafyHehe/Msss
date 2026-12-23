// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.z0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

public final class z0 {

    public static final z0 d;
    public static final z0 e;
    private z0$c a;
    private m0 b;
    private String c;

    static {
        z0 var1 = new z0();
        z0 var2 = var1.g(z0$c.Y);
        z0.d = var2;
        z0 var4 = new z0();
        z0 var5 = var4.g(z0$c.Z);
        z0.e = var5;
        return;
    }

    private z0() {
        super();
        return;
    }

    public static m0 a(z0 p0) {
        return p0.b;
    }

    public static String b(z0 p0) {
        return p0.c;
    }

    public static z0 c() {
        z0 var1 = z0.d(0);
        return var1;
    }

    public static z0 d(String p0) {
        z0 var1 = new z0();
        z0 var2 = var1.h(z0$c.X, p0);
        return var2;
    }

    public static z0 e(m0 p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 14]
        }
        z0 var4 = new z0();
        z0 var5 = var4.i(z0$c.q, p0);
        return var5;
        g.l("Value is null");
        return 0;
    }

    private z0 g(z0$c p0) {
        z0 var1 = new z0();
        var1.a = p0;
        return var1;
    }

    private z0 h(z0$c p0, String p1) {
        z0 var1 = new z0();
        var1.a = p0;
        var1.c = p1;
        return var1;
    }

    private z0 i(z0$c p0, m0 p1) {
        z0 var1 = new z0();
        var1.a = p0;
        var1.b = p1;
        return var1;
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
        if ((p0 instanceof z0) == null || (p0 instanceof z0) == 0) {
            // jump to target [offset 64]
        }
        if (this.a == p0.a) {
            // jump to target [offset 3]
        }
        return 0;
        int var16 = this.a.ordinal();
        if (z0$a.a[var16] == 1) {
            // jump to target [offset 30]
        }
        if (z0$a.a[var16] == 2) {
            // jump to target [offset 10]
        }
        if (z0$a.a[var16] == 3) {
            // jump to target [offset 6]
        }
        if (z0$a.a[var16] == 4) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
        if (this.c == 4.c) {
            // jump to target [offset 12]
        }
        if (this.c == null || this.c == 0) {
            // jump to target [offset 9]
        }
        boolean var37 = this.c.equals(4.c);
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

    public z0$c f() {
        return this.a;
    }

    public int hashCode() {
        new Object[3][0] = this.a;
        new Object[3][1] = this.b;
        new Object[3][2] = this.c;
        int var4 = Arrays.hashCode(new Object[3]);
        return var4;
    }

    public String toString() {
        String var1 = z0$b.b.j(this, 0);
        return var1;
    }
}
