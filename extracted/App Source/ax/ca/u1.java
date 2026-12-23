// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.u1 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.aa.b;

public final class u1 {

    public static final u1 d;
    public static final u1 e;
    public static final u1 f;
    private u1$c a;
    private o2 b;
    private b c;

    static {
        u1 var1 = new u1();
        u1 var2 = var1.h(u1$c.Y);
        u1.d = var2;
        u1 var4 = new u1();
        u1 var5 = var4.h(u1$c.Z);
        u1.e = var5;
        u1 var7 = new u1();
        u1 var8 = var7.h(u1$c.n0);
        u1.f = var8;
        return;
    }

    private u1() {
        super();
        return;
    }

    public static o2 a(u1 p0) {
        return p0.b;
    }

    public static b b(u1 p0) {
        return p0.c;
    }

    public static u1 e(o2 p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 14]
        }
        u1 var4 = new u1();
        u1 var5 = var4.i(u1$c.q, p0);
        return var5;
        g.l("Value is null");
        return 0;
    }

    public static u1 f(b p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 14]
        }
        u1 var4 = new u1();
        u1 var5 = var4.j(u1$c.X, p0);
        return var5;
        g.l("Value is null");
        return 0;
    }

    private u1 h(u1$c p0) {
        u1 var1 = new u1();
        var1.a = p0;
        return var1;
    }

    private u1 i(u1$c p0, o2 p1) {
        u1 var1 = new u1();
        var1.a = p0;
        var1.b = p1;
        return var1;
    }

    private u1 j(u1$c p0, b p1) {
        u1 var1 = new u1();
        var1.a = p0;
        var1.c = p1;
        return var1;
    }

    public o2 c() {
        if (this.a != u1$c.q) {
            // jump to target [offset 5]
        }
        return this.b;
        String var5 = this.a.name();
        d.t(var5, "Invalid tag: required Tag.PATH, but was Tag.");
        return 0;
    }

    public boolean d() {
        if (this.a != u1$c.q) {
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
        if ((p0 instanceof u1) == null || (p0 instanceof u1) == 0) {
            // jump to target [offset 65]
        }
        if (this.a == p0.a) {
            // jump to target [offset 3]
        }
        return 0;
        int var16 = this.a.ordinal();
        if (u1$a.a[var16] == 1) {
            // jump to target [offset 31]
        }
        if (u1$a.a[var16] == 2) {
            // jump to target [offset 13]
        }
        if (u1$a.a[var16] == 3) {
            // jump to target [offset 9]
        }
        if (u1$a.a[var16] == 4) {
            // jump to target [offset 6]
        }
        if (u1$a.a[var16] == 5) {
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

    public u1$c g() {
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
        String var1 = u1$b.b.j(this, 0);
        return var1;
    }
}
