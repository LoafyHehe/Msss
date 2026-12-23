// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k3.a0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k3;

import ax.m2.a0;
import java.util.List;

public final class a0 {

    public final List a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;
    public final int l;
    public final int m;
    public final float n;
    public final int o;
    public final String p;
    public final g$k q;

    private a0(List p0, int p1, int p2, int p3, int p4, int p5, int p6, int p7, int p8, int p9, int p10, int p11, int p12, float p13, int p14, String p15, g$k p16) {
        new Object();
        new Object().a = p0;
        new Object().b = p1;
        new Object().c = p2;
        new Object().d = p3;
        new Object().e = p4;
        new Object().f = p5;
        new Object().g = p6;
        new Object().h = p7;
        new Object().i = p8;
        new Object().j = p9;
        new Object().k = p10;
        new Object().l = p11;
        new Object().m = p12;
        new Object().n = p13;
        new Object().o = p14;
        new Object().p = p15;
        new Object().q = p16;
        return;
    }

    public static a0 a(a0 p0) {
        a0 var1 = a0.b(p0, 0, 0);
        return var1;
    }

    private static a0 b(a0 p0, boolean p1, g$k p2) {
        if (p1 == null || p1 == 0) {
            // jump to target [offset 9]
        }
        p0.c0(4);
        p0.c0(21);
        int var6 = p0.M();
        int var7 = p0.M();
        int var8 = p0.g();
        if (0 >= var7) {
            // jump to target [offset 28]
        }
        p0.c0(1);
        int var13 = p0.U();
        if (0 >= var13) {
            // jump to target [offset 15]
        }
        int var17 = p0.U();
        p0.c0(var17);
        p0.b0(var8);
        if (0 >= var7) {
            // jump to target [offset 236]
        }
        int var23 = p0.M();
        int var24 = p0.U();
        if (0 >= var24) {
            // jump to target [offset 207]
        }
        int var28 = p0.U();
        System.arraycopy(g.a, 0, new byte[0], 0, var6);
        byte[] var30 = p0.f();
        int var31 = p0.g();
        System.arraycopy(var30, var31, new byte[0], 0, var28);
        if (var23 != 32) {
            // jump to target [offset 14]
        }
        if (0 != null && 0 != 0) {
            // jump to target [offset 12]
        }
        g$k var39 = g.y(new byte[0], 0, 32);
        if (var23 != 33) {
            // jump to target [offset 107]
        }
        if (0 != null && 0 != 0) {
            // jump to target [offset 105]
        }
        g$h var46 = g.u(new byte[0], 0, 33, var39);
        if (var46.c == null || var46.c == 0) {
            // jump to target [offset 33]
        }
        String var50 = g.h(var46.c.a, var46.c.b, var46.c.c, var46.c.d, var46.c.e, var46.c.f);
        if (var23 != 39) {
            // jump to target [offset -6]
        }
        if (0 != null && 0 != 0) {
            // jump to target [offset -8]
        }
        g$g var57 = g.t(new byte[0], 0, 39);
        if (var57 == null || var57 == 0) {
            // jump to target [offset -16]
        }
        if (var39 == null || var39 == 0) {
            // jump to target [offset -18]
        }
        Object var64 = var39.b.get(0);
        if (var57.d != var64.b) {
            // jump to target [offset 5]
        }
        p0.c0(var28);
        if (0 != null && 0 != 0) {
            // jump to target [offset 6]
        }
        List var72 = Collections.singletonList(new byte[0]);
        new a0(Collections.EMPTY_LIST, 0, -1, var46.h, var46.i, var46.j, var46.k, -1, -1, var46.n, var46.o, var46.p, 5, var46.l, var46.c.e, var50, var39);
        return new a0(Collections.EMPTY_LIST, 0, -1, var46.h, var46.i, var46.j, var46.k, -1, -1, var46.n, var46.o, var46.p, 5, var46.l, var46.c.e, var50, var39);
        if (p1 == null || p1 == 0) {
            // jump to target [offset 5]
        }
        String var78 = "Error parsing".concat("HEVC config");
        a0 var79 = a0.a(var78, var72);
        throw var79;
    }

    public static a0 c(a0 p0, g$k p1) {
        a0 var1 = a0.b(p0, 1, p1);
        return var1;
    }
}
