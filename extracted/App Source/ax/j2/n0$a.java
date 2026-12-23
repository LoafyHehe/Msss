// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.j2.n0$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.j2;

public final class n0$a {

    private static final String f;
    private static final String g;
    private static final String h;
    private static final String i;
    public final int a;
    private final k0 b;
    private final boolean c;
    private final int[] d;
    private final boolean[] e;

    static {
        String var1 = l0.G0(0);
        n0$a.f = var1;
        String var3 = l0.G0(1);
        n0$a.g = var3;
        String var5 = l0.G0(3);
        n0$a.h = var5;
        String var7 = l0.G0(4);
        n0$a.i = var7;
        return;
    }

    public n0$a(k0 p0, boolean p1, int[] p2, boolean[] p3) {
        new Object();
        new Object().a = p0.a;
        if (p0.a != r1) {
            // jump to target [offset 7]
        }
        if (p0.a != r1) {
            // jump to target [offset 4]
        }
        a.a(0);
        new Object().b = p0;
        if (p1 == null || p1 == 0) {
            // jump to target [offset 5]
        }
        if (p0.a <= 1) {
            // jump to target [offset 3]
        }
        new Object().c = 1;
        Object var18 = p2.clone();
        new Object().d = var18;
        Object var20 = p3.clone();
        new Object().e = var20;
        return;
    }

    public k0 a() {
        return this.b;
    }

    public s b(int p0) {
        s var1 = this.b.b(p0);
        return var1;
    }

    public int c(int p0) {
        return this.d[idx];
    }

    public int d() {
        return this.b.c;
    }

    public boolean e() {
        return this.c;
    }

    public boolean equals(Object p0) {
        if (this != p0) {
            // jump to target [offset 3]
        }
        return 1;
        if (p0 == null || p0 == 0) {
            // jump to target [offset 50]
        }
        Class var8 = p0.getClass();
        if (n0$a.class == var8) {
            // jump to target [offset 3]
        }
        if (this.c != p0.c) {
            // jump to target [offset 33]
        }
        boolean var15 = this.b.equals(p0.b);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 23]
        }
        boolean var19 = Arrays.equals(this.d, p0.d);
        if (var19 == null || var19 == 0) {
            // jump to target [offset 13]
        }
        boolean var23 = Arrays.equals(this.e, p0.e);
        if (var23 == null || var23 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public boolean f() {
        boolean var1 = a.a(this.e, 1);
        return var1;
    }

    public boolean g() {
        boolean var1 = this.h(0);
        return var1;
    }

    public boolean h(boolean p0) {
        if (0 >= this.d) {
            // jump to target [offset 13]
        }
        boolean var4 = this.k(0, p0);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public int hashCode() {
        int var1 = this.b.hashCode();
        int var2 = Arrays.hashCode(this.d);
        int var3 = Arrays.hashCode(this.e);
        return var3;
    }

    public boolean i(int p0) {
        return this.e[idx];
    }

    public boolean j(int p0) {
        boolean var1 = this.k(p0, 0);
        return var1;
    }

    public boolean k(int p0, boolean p1) {
        if (this.d[idx] == 4) {
            // jump to target [offset 10]
        }
        if (p1 == null || p1 == 0) {
            // jump to target [offset 6]
        }
        if (this.d[idx] != 3) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }
}
