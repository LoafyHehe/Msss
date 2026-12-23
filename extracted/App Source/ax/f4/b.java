// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.f4.b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.f4;

import ax.k3.v;
import ax.m2.a0;

final class b extends i {

    private v n;
    private b$a o;

    public b() {
        new i();
        return;
    }

    private int n(a0 p0) {
        byte[] var1 = p0.f();
        if (var1[idx] == 6) {
            // jump to target [offset 5]
        }
        if (var1[idx] != 7) {
            // jump to target [offset 8]
        }
        p0.c0(4);
        long var9 = p0.V();
        int var10 = s.j(p0, var1[idx]);
        p0.b0(0);
        return var10;
    }

    private static boolean o(byte[] p0) {
        if (p0[idx] != -1) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public static boolean p(a0 p0) {
        int var1 = p0.a();
        if (var1 < 5) {
            // jump to target [offset 23]
        }
        int var5 = p0.M();
        if (var5 != 127) {
            // jump to target [offset 15]
        }
        long var9 = p0.O();
        if (p0 != null && p0 != 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public long f(a0 p0) {
        byte[] var1 = p0.f();
        boolean var2 = b.o(var1);
        if (var2 != null && var2 != 0) {
            // jump to target [offset 5]
        }
        return -1L;
        int var7 = this.n(p0);
        return -1L;
    }

    public boolean i(a0 p0, long p1, i$b p2) {
        byte[] var1 = p0.f();
        if (this.n != null && this.n != 0) {
            // jump to target [offset 43]
        }
        new v(var1, 17);
        this.n = new v(var1, 17);
        int var7 = p0.j();
        byte[] var8 = Arrays.copyOfRange(var1, 9, var7);
        s var9 = new v(var1, 17).g(var8, 0);
        s$b var10 = var9.b();
        s$b var11 = var10.W("audio/ogg");
        s var12 = var11.P();
        p2.a = var12;
        return 1;
        if (var1[idx] != 3) {
            // jump to target [offset 20]
        }
        v$a var18 = t.g(var12);
        v var19 = this.n.b(var18);
        this.n = var19;
        new b$a(var19, var18);
        this.o = new b$a(var19, var18);
        return 1;
        boolean var24 = b.o(var1);
        if (var24 == null || var24 == 0) {
            // jump to target [offset 19]
        }
        if (this.o == null || this.o == 0) {
            // jump to target [offset 9]
        }
        this.o.d(var19, new b$a(var19, var18));
        p2.b = this.o;
        Object var33 = a.e(p2.a);
        return 0;
        return 1;
    }

    public void l(boolean p0) {
        super.l(p0);
        if (p0 == null || p0 == 0) {
            // jump to target [offset 7]
        }
        this.n = 0;
        this.o = 0;
        return;
    }
}
