// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.j2.i0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.j2;

import android.util.Pair;

public abstract class i0 {

    public static final i0 a;
    private static final String b;
    private static final String c;
    private static final String d;

    static {
        new i0$a();
        i0.a = new i0$a();
        String var3 = l0.G0(0);
        i0.b = var3;
        String var5 = l0.G0(1);
        i0.c = var5;
        String var7 = l0.G0(2);
        i0.d = var7;
        return;
    }

    public i0() {
        new Object();
        return;
    }

    public int a(boolean p0) {
        boolean var1 = this.q();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 4]
        }
        return -1;
        return 0;
    }

    public abstract int b(Object p0);

    public int c(boolean p0) {
        boolean var1 = this.q();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 4]
        }
        return -1;
        int var6 = this.p();
        return var6;
    }

    public final int d(int p0, i0$b p1, i0$c p2, int p3, boolean p4) {
        i0$b var1 = this.f(p0, p1);
        i0$c var2 = this.n(var1.c, p2);
        if (var2.o != p0) {
            // jump to target [offset 17]
        }
        int var6 = this.e(var1.c, p3, p4);
        if (var6 != -1) {
            // jump to target [offset 3]
        }
        return -1;
        i0$c var11 = this.n(var6, p2);
        return var11.n;
        return var11.n;
    }

    public int e(int p0, int p1, boolean p2) {
        if (p1 == null || p1 == 0) {
            // jump to target [offset 25]
        }
        if (p1 == 1) {
            // jump to target [offset 22]
        }
        if (p1 != 2) {
            // jump to target [offset 15]
        }
        int var10 = this.c(p2);
        if (p0 != var10) {
            // jump to target [offset 7]
        }
        int var14 = this.a(p2);
        return var14;
        return var14;
        u.k();
        return 0;
        int var19 = this.c(p2);
        if (0 != var19) {
            // jump to target [offset 4]
        }
        return -1;
        return -1;
    }

    public boolean equals(Object p0) {
        if (this != p0) {
            // jump to target [offset 3]
        }
        return 1;
        if ((p0 instanceof i0) != null && (p0 instanceof i0) != 0) {
            // jump to target [offset 3]
        }
        return 0;
        int var9 = p0.p();
        int var10 = this.p();
        if (var9 != var10) {
            // jump to target [offset 121]
        }
        int var14 = p0.i();
        int var15 = this.i();
        if (var14 == var15) {
            // jump to target [offset 3]
        }
        new i0$c();
        new i0$b();
        new i0$c();
        new i0$b();
        int var23 = this.p();
        if (0 >= var23) {
            // jump to target [offset 20]
        }
        i0$c var27 = this.n(0, new i0$c());
        i0$c var28 = p0.n(0, new i0$c());
        boolean var29 = var27.equals(var28);
        if (var29 != null && var29 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        int var34 = this.i();
        if (0 >= var34) {
            // jump to target [offset 20]
        }
        i0$b var38 = this.g(0, new i0$b(), 1);
        i0$b var39 = p0.g(0, new i0$b(), 1);
        boolean var40 = var38.equals(var39);
        if (var40 != null && var40 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        int var45 = this.a(1);
        int var46 = p0.a(1);
        if (var45 == var46) {
            // jump to target [offset 3]
        }
        return 0;
        int var51 = this.c(1);
        int var52 = p0.c(1);
        if (var51 == var52) {
            // jump to target [offset 3]
        }
        return 0;
        if (var45 == var51) {
            // jump to target [offset 15]
        }
        int var60 = this.e(var45, 0, 1);
        int var61 = p0.e(var45, 0, 1);
        if (var60 == var61) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
        return 0;
    }

    public final i0$b f(int p0, i0$b p1) {
        i0$b var1 = this.g(p0, p1, 0);
        return var1;
    }

    public abstract i0$b g(int p0, i0$b p1, boolean p2);

    public i0$b h(Object p0, i0$b p1) {
        int var1 = this.b(p0);
        i0$b var2 = this.g(var1, p1, 1);
        return var2;
    }

    public int hashCode() {
        new i0$c();
        new i0$b();
        int var3 = this.p();
        int var4 = this.p();
        if (0 >= var4) {
            // jump to target [offset 16]
        }
        i0$c var8 = this.n(0, new i0$c());
        int var9 = var8.hashCode();
        int var10 = this.i();
        int var11 = this.i();
        if (0 >= var11) {
            // jump to target [offset 16]
        }
        i0$b var15 = this.g(0, new i0$b(), 1);
        int var16 = var15.hashCode();
        int var17 = this.a(1);
        if (var17 == -1) {
            // jump to target [offset 10]
        }
        int var21 = this.e(var17, 0, 1);
        return var10;
    }

    public abstract int i();

    public final Pair j(i0$c p0, i0$b p1, int p2, long p3) {
        Pair var1 = this.k(p0, p1, p2, p3, r5, 0L, r7);
        Object var2 = a.e(var1);
        return var2;
    }

    public final Pair k(i0$c p0, i0$b p1, int p2, long p3, long p4) {
        int var1 = this.p();
        int var2 = a.c(p2, 0, var1);
        i0$c var3 = this.o(p2, p0, p4, r11);
        if (p2 != null && p2 != 0) {
            // jump to target [offset 12]
        }
        long var7 = p0.c();
        if (p2 != null && p2 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        i0$b var12 = this.f(0.n, p1);
        if (0.n >= 0.o) {
            // jump to target [offset 22]
        }
        if (r2 == null || r2 == 0) {
            // jump to target [offset 16]
        }
        i0$b var19 = this.f(p1.e, p1);
        if (r3 > 0) {
            // jump to target [offset 4]
        }
        i0$b var23 = this.g(p1.e, p1, 1);
        if (1 == null || 1 == 0) {
            // jump to target [offset 9]
        }
        long var27 = Math.min(var7, r9, p1.d, var19.e);
        long var28 = Math.max(0L, r11, var27, r9);
        Object var29 = a.e(p1.b);
        Long var30 = Long.valueOf(var28, var27);
        Pair var31 = Pair.create(var29, var30);
        return var31;
    }

    public int l(int p0, int p1, boolean p2) {
        if (p1 == null || p1 == 0) {
            // jump to target [offset 25]
        }
        if (p1 == 1) {
            // jump to target [offset 22]
        }
        if (p1 != 2) {
            // jump to target [offset 15]
        }
        int var10 = this.a(p2);
        if (p0 != var10) {
            // jump to target [offset 7]
        }
        int var14 = this.c(p2);
        return var14;
        return var14;
        u.k();
        return 0;
        int var19 = this.a(p2);
        if (0 != var19) {
            // jump to target [offset 4]
        }
        return -1;
        return -1;
    }

    public abstract Object m(int p0);

    public final i0$c n(int p0, i0$c p1) {
        i0$c var1 = this.o(p0, p1, 0L, r1);
        return var1;
    }

    public abstract i0$c o(int p0, i0$c p1, long p2);

    public abstract int p();

    public final boolean q() {
        int var1 = this.p();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public final boolean r(int p0, i0$b p1, i0$c p2, int p3, boolean p4) {
        int var1 = this.d(p0, p1, p2, p3, p4);
        if (var1 != -1) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }
}
