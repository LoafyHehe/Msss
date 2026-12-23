// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k4.a$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k4;

import ax.l2.a;
import ax.m2.a0;

final class a$a {

    private final a0 a;
    private final int[] b;
    private boolean c;
    private int d;
    private int e;
    private int f;
    private int g;
    private int h;
    private int i;

    public a$a() {
        new Object();
        new a0();
        new Object().a = new a0();
        new Object().b = new int[256];
        return;
    }

    public static void a(a$a p0, a0 p1, int p2) {
        p0.g(p1, p2);
        return;
    }

    public static void b(a$a p0, a0 p1, int p2) {
        p0.e(p1, p2);
        return;
    }

    public static void c(a$a p0, a0 p1, int p2) {
        p0.f(p1, p2);
        return;
    }

    private void e(a0 p0, int p1) {
        if (p1 >= 4) {
            // jump to target [offset 3]
        }
        p0.c0(3);
        int var5 = p0.M();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 4]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 33]
        }
        if (r2 >= 7) {
            // jump to target [offset 3]
        }
        int var15 = p0.P();
        if (var15 >= 4) {
            // jump to target [offset 3]
        }
        int var19 = p0.U();
        this.h = var19;
        int var21 = p0.U();
        this.i = var21;
        this.a.X(var15);
        int var24 = this.a.g();
        int var25 = this.a.j();
        if (var24 >= var25) {
            // jump to target [offset 24]
        }
        if (this.a <= 0) {
            // jump to target [offset 22]
        }
        int var32 = Math.min(this.a, var25);
        byte[] var33 = this.a.f();
        p0.q(var33, var24, var32);
        this.a.b0(var24);
        return;
    }

    private void f(a0 p0, int p1) {
        if (p1 >= 19) {
            // jump to target [offset 3]
        }
        return;
        int var5 = p0.U();
        this.d = var5;
        int var7 = p0.U();
        this.e = var7;
        p0.c0(11);
        int var10 = p0.U();
        this.f = var10;
        int var12 = p0.U();
        this.g = var12;
        return;
    }

    private void g(a0 p0, int p1) {
        if (r1 == 2) {
            // jump to target [offset 3]
        }
        return;
        p0.c0(2);
        Arrays.fill(this.b, 0);
        if (0 >= this.b) {
            // jump to target [offset 96]
        }
        int var10 = p0.M();
        int var11 = p0.M();
        int var12 = p0.M();
        int var13 = p0.M();
        int var14 = p0.M();
        int var15 = l0.p(4608992865850220347L, 0, 255);
        int var16 = l0.p(var11, 0, 255);
        int var17 = l0.p(4610659197712347431L, 0, 255);
        array[idx] = var16;
        this.c = 1;
        return;
    }

    public a d() {
        if (this.d == null || this.d == 0) {
            // jump to target [offset 201]
        }
        if (this.e == null || this.e == 0) {
            // jump to target [offset 197]
        }
        if (this.h == null || this.h == 0) {
            // jump to target [offset 193]
        }
        if (this.i == null || this.i == 0) {
            // jump to target [offset 189]
        }
        int var13 = this.a.j();
        if (var13 == null || var13 == 0) {
            // jump to target [offset 181]
        }
        int var17 = this.a.g();
        int var18 = this.a.j();
        if (var17 != var18) {
            // jump to target [offset 167]
        }
        if (this.c != null && this.c != 0) {
            // jump to target [offset 4]
        }
        this.a.b0(0);
        if (0 >= this.h) {
            // jump to target [offset 68]
        }
        int var29 = this.a.M();
        if (var29 == null || var29 == 0) {
            // jump to target [offset 12]
        }
        array[idx] = this.b[idx];
        int var34 = this.a.M();
        if (var34 == null || var34 == 0) {
            // jump to target [offset -26]
        }
        if (r5 != null && r5 != 0) {
            // jump to target [offset 5]
        }
        int var41 = this.a.M();
        if (var34 != null && var34 != 0) {
            // jump to target [offset 5]
        }
        int var45 = this.a.M();
        Arrays.fill(new int[this.h], r5, r5, this.b[idx]);
        Bitmap var47 = Bitmap.createBitmap(new int[this.h], this.h, this.i, Bitmap$Config.ARGB_8888);
        new a$b();
        a$b var49 = new a$b().f(var47);
        a$b var50 = var49.k(this.f);
        a$b var51 = var50.l(0);
        a$b var52 = var51.h(this.g, 0);
        a$b var53 = var52.i(0);
        a$b var54 = var53.n(this.h);
        a$b var55 = var54.g(this.i);
        a var56 = var55.a();
        return var56;
        return 0;
    }

    public void h() {
        this.d = 0;
        this.e = 0;
        this.f = 0;
        this.g = 0;
        this.h = 0;
        this.i = 0;
        this.a.X(0);
        this.c = 0;
        return;
    }
}
