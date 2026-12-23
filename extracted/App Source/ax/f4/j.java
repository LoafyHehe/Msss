// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.f4.j (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.f4;

import ax.m2.a0;

final class j extends i {

    private j$a n;
    private int o;
    private boolean p;
    private p0$c q;
    private p0$a r;

    public j() {
        new i();
        return;
    }

    public static void n(a0 p0, long p1) {
        int var1 = p0.b();
        int var2 = p0.j();
        if (var1 >= var2) {
            // jump to target [offset 20]
        }
        byte[] var6 = p0.f();
        int var7 = p0.j();
        byte[] var8 = Arrays.copyOf(var6, var7);
        p0.Y(var8);
        int var10 = p0.j();
        p0.a0(var10);
        byte[] var12 = p0.f();
        int var13 = p0.j();
        array[idx] = r4;
        int var15 = p0.j();
        array[idx] = 8;
        int var17 = p0.j();
        array[idx] = 16;
        int var19 = p0.j();
        array[idx] = p1;
        return;
    }

    private static int o(byte p0, j$a p1) {
        int var1 = j.p(p0, p1.e, 1);
        if (p1.d[idx].a != null && p1.d[idx].a != 0) {
            // jump to target [offset 5]
        }
        return p1.a.g;
        return p1.a.h;
    }

    public static int p(byte p0, int p1, int p2) {
        return p0;
    }

    public static boolean r(a0 p0) {
        boolean var1 = p0.o(1, p0, 1);
        return var1;
        return 0;
    }

    public void e(long p0) {
        super.e(p0, r6);
        if (r3 == null || r3 == 0) {
            // jump to target [offset 4]
        }
        this.p = 0;
        if (this.q == null || this.q == 0) {
            // jump to target [offset 4]
        }
        this.o = this.q.g;
        return;
    }

    public long f(a0 p0) {
        byte[] var1 = p0.f();
        if (var1[idx] != 1) {
            // jump to target [offset 5]
        }
        return -1L;
        byte[] var6 = p0.f();
        Object var7 = a.i(this.n);
        int var8 = j.o(var6[idx], var7);
        if (this.p == null || this.p == 0) {
            // jump to target [offset 7]
        }
        j.n(p0, this.p, r4);
        this.p = 1;
        this.o = var8;
        return this.p;
    }

    public boolean i(a0 p0, long p1, i$b p2) {
        if (this.n == null || this.n == 0) {
            // jump to target [offset 9]
        }
        Object var4 = a.e(p2.a);
        return 0;
        j$a var6 = this.q(0);
        this.n = var6;
        if (var6 != null && var6 != 0) {
            // jump to target [offset 3]
        }
        return 1;
        new ArrayList();
        boolean var13 = new ArrayList().add(var6.a.j);
        boolean var14 = new ArrayList().add(var6.c);
        x var15 = x.u(var6.b.b);
        y var16 = p0.d(var15);
        new s$b();
        s$b var18 = new s$b().W("audio/ogg");
        s$b var19 = var18.y0("audio/vorbis");
        s$b var20 = var19.S(var6.a.e);
        s$b var21 = var20.t0(var6.a.d);
        s$b var22 = var21.T(var6.a.b);
        s$b var23 = var22.z0(var6.a.c);
        s$b var24 = var23.k0(new ArrayList());
        s$b var25 = var24.r0(var16);
        s var26 = var25.P();
        p2.a = var26;
        return 1;
    }

    public void l(boolean p0) {
        super.l(p0);
        if (p0 == null || p0 == 0) {
            // jump to target [offset 9]
        }
        this.n = 0;
        this.q = 0;
        this.r = 0;
        this.o = 0;
        this.p = 0;
        return;
    }

    public j$a q(a0 p0) {
        if (this.q != null && this.q != 0) {
            // jump to target [offset 9]
        }
        p0$c var4 = p0.l(p0);
        this.q = var4;
        return 0;
        if (this.r != null && this.r != 0) {
            // jump to target [offset 9]
        }
        p0$a var10 = p0.j(var4);
        this.r = var10;
        return 0;
        int var13 = var10.j();
        byte[] var14 = var10.f();
        int var15 = var10.j();
        System.arraycopy(var14, 0, new byte[var13], 0, var15);
        p0$b[] var17 = p0.m(var10, this.q.b);
        int var18 = p0.b(var10);
        new j$a(this.q, this.r, new byte[var13], var17, var18);
        return new j$a(this.q, this.r, new byte[var13], var17, var18);
    }
}
