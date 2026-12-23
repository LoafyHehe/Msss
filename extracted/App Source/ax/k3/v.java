// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k3.v (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k3;

import ax.j2.s;
import ax.j2.y;
import java.util.List;

public final class v {

    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final long j;
    public final v$a k;
    private final y l;

    private v(int p0, int p1, int p2, int p3, int p4, int p5, int p6, long p7, v$a p8, y p9) {
        new Object();
        new Object().a = p0;
        new Object().b = p1;
        new Object().c = p2;
        new Object().d = p3;
        new Object().e = p4;
        int var7 = v.j(p4);
        new Object().f = var7;
        new Object().g = p5;
        new Object().h = p6;
        int var11 = v.e(p6);
        new Object().i = var11;
        new Object().j = p7;
        new Object().k = p8;
        new Object().l = p9;
        return;
    }

    public v(byte[] p0, int p1) {
        new Object();
        new z(p0);
        new z(p0).p(p1);
        int var4 = new z(p0).h(16);
        new Object().a = var4;
        int var6 = new z(p0).h(16);
        new Object().b = var6;
        int var8 = new z(p0).h(24);
        new Object().c = var8;
        int var10 = new z(p0).h(24);
        new Object().d = var10;
        int var12 = new z(p0).h(20);
        new Object().e = var12;
        int var14 = v.j(var12);
        new Object().f = var14;
        int var16 = new z(p0).h(3);
        new Object().g = var16;
        int var18 = new z(p0).h(5);
        new Object().h = var18;
        int var20 = v.e(var18);
        new Object().i = var20;
        long var22 = new z(p0).j(36);
        new Object().j = var22;
        new Object().k = 0;
        new Object().l = 0;
        return;
    }

    private static int e(int p0) {
        if (p0 == 8) {
            // jump to target [offset 34]
        }
        if (p0 == 12) {
            // jump to target [offset 28]
        }
        if (p0 == 16) {
            // jump to target [offset 22]
        }
        if (p0 == 20) {
            // jump to target [offset 16]
        }
        if (p0 == 24) {
            // jump to target [offset 10]
        }
        if (p0 == 32) {
            // jump to target [offset 4]
        }
        return -1;
        return 7;
        return 6;
        return 5;
        return 4;
        return 2;
        return 1;
    }

    private static int j(int p0) {
        return -1;
        return 3;
        return 2;
        return 11;
        return 1;
        return 10;
        return 9;
        return 8;
        return 7;
        return 6;
        return 5;
        return 4;
    }

    public v a(List p0) {
        new y(p0);
        y var2 = this.h(new y(p0));
        new v(this.a, this.b, this.c, this.d, this.e, this.g, this.h, this.j, r10, this.k, var2);
        return new v(this.a, this.b, this.c, this.d, this.e, this.g, this.h, this.j, r10, this.k, var2);
    }

    public v b(v$a p0) {
        new v(this.a, this.b, this.c, this.d, this.e, this.g, this.h, this.j, r9, p0, this.l);
        return new v(this.a, this.b, this.c, this.d, this.e, this.g, this.h, this.j, r9, p0, this.l);
    }

    public v c(List p0) {
        y var1 = p0.d(p0);
        y var2 = this.h(var1);
        new v(this.a, this.b, this.c, this.d, this.e, this.g, this.h, this.j, r9, this.k, var2);
        return new v(this.a, this.b, this.c, this.d, this.e, this.g, this.h, this.j, r9, this.k, var2);
    }

    public long d() {
        if (this.d <= 0) {
            // jump to target [offset 14]
        }
        return this.d;
        if (this.a != this.b) {
            // jump to target [offset 6]
        }
        if (this.a <= 0) {
            // jump to target [offset 4]
        }
    }

    public long f() {
        if (r4 != null && r4 != 0) {
            // jump to target [offset 8]
        }
        return -9223372036854775807L;
        return -9223372036854775807L;
    }

    public s g(byte[] p0, y p1) {
        array[idx] = -128;
        if (this.d <= 0) {
            // jump to target [offset 3]
        }
        y var5 = this.h(p1);
        new s$b();
        s$b var7 = new s$b().y0("audio/flac");
        s$b var8 = var7.o0(-1);
        s$b var9 = var8.T(this.g);
        s$b var10 = var9.z0(this.e);
        int var11 = l0.j0(this.h);
        s$b var12 = var10.s0(var11);
        List var13 = Collections.singletonList(p0);
        s$b var14 = var12.k0(var13);
        s$b var15 = var14.r0(var5);
        s var16 = var15.P();
        return var16;
    }

    public y h(y p0) {
        if (this.l != null && this.l != 0) {
            // jump to target [offset 3]
        }
        return p0;
        y var5 = this.l.b(p0);
        return var5;
    }

    public long i(long p0) {
        long var1 = l0.q(r2, r3, 0L, r5, r6, r7);
        return var1;
    }
}
