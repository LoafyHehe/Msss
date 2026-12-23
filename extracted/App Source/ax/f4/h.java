// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.f4.h (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.f4;

import ax.m2.a0;

final class h extends i {

    private static final byte[] o;
    private static final byte[] p;
    private boolean n;

    static {
        h.o = new byte[8];
        h.p = new byte[8];
        return;
    }

    public h() {
        new i();
        return;
    }

    private static boolean n(a0 p0, byte[] p1) {
        int var1 = p0.a();
        if (var1 >= r1) {
            // jump to target [offset 3]
        }
        return 0;
        int var6 = p0.g();
        p0.q(new byte[r1], 0, r3);
        p0.b0(var6);
        boolean var9 = Arrays.equals(new byte[r1], p1);
        return var9;
    }

    public static boolean o(a0 p0) {
        boolean var1 = h.n(p0, h.o);
        return var1;
    }

    public long f(a0 p0) {
        byte[] var1 = p0.f();
        long var2 = f0.e(var1);
        long var3 = this.c(var2, r1);
        return var3;
    }

    public boolean i(a0 p0, long p1, i$b p2) {
        boolean var1 = h.n(p0, h.o);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 66]
        }
        byte[] var5 = p0.f();
        int var6 = p0.j();
        byte[] var7 = Arrays.copyOf(var5, var6);
        int var8 = f0.c(var7);
        List var9 = f0.a(var7);
        if (p2.a == null || p2.a == 0) {
            // jump to target [offset 3]
        }
        return 1;
        new s$b();
        s$b var15 = new s$b().W("audio/ogg");
        s$b var16 = var15.y0("audio/opus");
        s$b var17 = var16.T(var8);
        s$b var18 = var17.z0(48000);
        s$b var19 = var18.k0(var9);
        s var20 = var19.P();
        p2.a = var20;
        return 1;
        boolean var23 = h.n(var20, h.p);
        if (var23 == null || var23 == 0) {
            // jump to target [offset 60]
        }
        Object var27 = a.i(p2.a);
        if (this.n == null || this.n == 0) {
            // jump to target [offset 3]
        }
        return 1;
        this.n = 1;
        var20.c0(h.p);
        p0$a var34 = p0.k(var20, 0, 0);
        x var35 = x.u(var34.b);
        y var36 = p0.d(var35);
        if (var36 != null && var36 != 0) {
            // jump to target [offset 3]
        }
        return 1;
        s$b var41 = p2.a.b();
        y var42 = var36.b(p2.a.l);
        s$b var43 = var41.r0(var42);
        s var44 = var43.P();
        p2.a = var44;
        return 1;
        Object var47 = a.i(p2.a);
        return 0;
    }

    public void l(boolean p0) {
        super.l(p0);
        if (p0 == null || p0 == 0) {
            // jump to target [offset 5]
        }
        this.n = 0;
        return;
    }
}
