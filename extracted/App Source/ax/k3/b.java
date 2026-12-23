// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k3.b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k3;

import ax.j2.k;
import ax.j2.s;
import ax.m2.a0;
import ax.m2.z;
import java.nio.ByteBuffer;

public final class b {

    private static final int[] a;
    private static final int[] b;
    private static final int[] c;
    private static final int[] d;
    private static final int[] e;
    private static final int[] f;

    static {
        b.a = tmp;
        b.b = tmp;
        b.c = tmp;
        b.d = new int[8];
        b.e = new int[19];
        b.f = new int[19];
        return;
    }

    private static int a(int p0, int p1, int p2) {
        return p0;
    }

    public static int b(ByteBuffer p0) {
        int var1 = p0.position();
        int var2 = p0.limit();
        if (var1 > var2) {
            // jump to target [offset 20]
        }
        int var6 = l0.P(p0, r3);
        if (var6 != -126718022) {
            // jump to target [offset 4]
        }
        return var1;
        return -1;
    }

    private static int c(int p0, int p1) {
        if (p0 < 0) {
            // jump to target [offset 44]
        }
        if (p0 >= r2) {
            // jump to target [offset 39]
        }
        if (p1 < 0) {
            // jump to target [offset 37]
        }
        if (r0 < r3) {
            // jump to target [offset 3]
        }
        if (b.b[idx] != 44100) {
            // jump to target [offset 10]
        }
        return p1;
        if (b.f[idx] != 32000) {
            // jump to target [offset 5]
        }
        return b.e[idx];
        return b.e[idx];
        return -1;
    }

    public static s d(a0 p0, String p1, String p2, k p3) {
        new z();
        new z().m(p0);
        int var3 = new z().h(2);
        new z().r(8);
        int var5 = new z().h(3);
        int var6 = new z().h(1);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 4]
        }
        int var10 = new z().h(5);
        new z().c();
        int var12 = new z().d();
        p0.b0(var12);
        new s$b();
        s$b var15 = new s$b().j0(p1);
        s$b var16 = var15.y0("audio/ac3");
        s$b var17 = var16.T(b.d[idx]);
        s$b var18 = var17.z0(b.b[idx]);
        s$b var19 = var18.c0(p3);
        s$b var20 = var19.n0(p2);
        s$b var21 = var20.S(b.e[idx]);
        s$b var22 = var21.t0(b.e[idx]);
        s var23 = var22.P();
        return var23;
    }

    public static int e(ByteBuffer p0) {
        int var1 = p0.position();
        byte var2 = p0.get(var1);
        if (var2 <= 10) {
            // jump to target [offset 40]
        }
        int var6 = p0.position();
        byte var7 = p0.get(var6);
        if (var7 != 3) {
            // jump to target [offset 3]
        }
        int var11 = p0.position();
        byte var12 = p0.get(var11);
        return b.a[idx];
        return 1536;
    }

    public static b$b f(z p0) {
        int var1 = p0.e();
        p0.r(40);
        int var3 = p0.h(5);
        if (var3 <= 10) {
            // jump to target [offset 4]
        }
        p0.p(var1);
        if (0 == null || 0 == 0) {
            // jump to target [offset 521]
        }
        p0.r(16);
        int var12 = p0.h(2);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 11]
        }
        if (var12 == 1) {
            // jump to target [offset 7]
        }
        if (var12 == 2) {
            // jump to target [offset 3]
        }
        p0.r(3);
        int var23 = p0.h(11);
        int var24 = p0.h(2);
        if (var24 != 3) {
            // jump to target [offset 13]
        }
        int var28 = p0.h(2);
        int var29 = p0.h(2);
        int var30 = b.a(var23, b.b[idx], b.a[idx]);
        int var31 = p0.h(3);
        boolean var32 = p0.g();
        p0.r(10);
        boolean var34 = p0.g();
        if (var34 == null || var34 == 0) {
            // jump to target [offset 5]
        }
        p0.r(8);
        if (var31 != null && var31 != 0) {
            // jump to target [offset 14]
        }
        p0.r(5);
        boolean var43 = p0.g();
        if (var43 == null || var43 == 0) {
            // jump to target [offset 5]
        }
        p0.r(8);
        if (0 != 1) {
            // jump to target [offset 11]
        }
        boolean var51 = p0.g();
        if (var51 == null || var51 == 0) {
            // jump to target [offset 5]
        }
        p0.r(16);
        boolean var56 = p0.g();
        if (var56 == null || var56 == 0) {
            // jump to target [offset 281]
        }
        if (var31 <= 2) {
            // jump to target [offset 5]
        }
        p0.r(2);
        if (var56 == null || var56 == 0) {
            // jump to target [offset 9]
        }
        if (var31 <= 2) {
            // jump to target [offset 7]
        }
        p0.r(6);
        if (r17 == null || r17 == 0) {
            // jump to target [offset 5]
        }
        p0.r(6);
        if (var32 == null || var32 == 0) {
            // jump to target [offset 11]
        }
        boolean var78 = p0.g();
        if (var78 == null || var78 == 0) {
            // jump to target [offset 5]
        }
        p0.r(5);
        if (0 != null && 0 != 0) {
            // jump to target [offset 244]
        }
        boolean var86 = p0.g();
        if (var86 == null || var86 == 0) {
            // jump to target [offset 7]
        }
        p0.r(6);
        if (var31 != null && var31 != 0) {
            // jump to target [offset 11]
        }
        boolean var94 = p0.g();
        if (var94 == null || var94 == 0) {
            // jump to target [offset 5]
        }
        p0.r(6);
        boolean var99 = p0.g();
        if (var99 == null || var99 == 0) {
            // jump to target [offset 5]
        }
        p0.r(6);
        int var104 = p0.h(2);
        if (var104 != 1) {
            // jump to target [offset 7]
        }
        p0.r(5);
        if (var104 != 2) {
            // jump to target [offset 9]
        }
        p0.r(12);
        if (12 != 3) {
            // jump to target [offset 139]
        }
        int var116 = p0.h(5);
        boolean var117 = p0.g();
        if (var117 == null || var117 == 0) {
            // jump to target [offset 92]
        }
        // ... (189 additional opcodes)
    }

    public static int g(byte[] p0) {
        if (r0 >= 6) {
            // jump to target [offset 4]
        }
        return -1;
        if (-1[idx] <= 10) {
            // jump to target [offset 19]
        }
        return -1[idx];
        int var9 = b.c(4, -1[idx][idx]);
        return var9;
    }

    public static s h(a0 p0, String p1, String p2, k p3) {
        new z();
        new z().m(p0);
        int var3 = new z().h(13);
        new z().r(3);
        int var5 = new z().h(2);
        new z().r(10);
        int var7 = new z().h(3);
        int var8 = new z().h(1);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 4]
        }
        new z().r(3);
        int var13 = new z().h(4);
        new z().r(1);
        if (var13 <= 0) {
            // jump to target [offset 17]
        }
        new z().r(6);
        int var19 = new z().h(1);
        if (var19 == null || var19 == 0) {
            // jump to target [offset 4]
        }
        new z().r(1);
        int var24 = new z().b();
        if (var24 <= 7) {
            // jump to target [offset 14]
        }
        new z().r(7);
        int var29 = new z().h(1);
        if (var29 == null || var29 == 0) {
            // jump to target [offset 5]
        }
        new z().c();
        int var34 = new z().d();
        p0.b0(var34);
        new s$b();
        s$b var37 = new s$b().j0(p1);
        s$b var38 = var37.y0("audio/eac3");
        s$b var39 = var38.T(b.d[idx]);
        s$b var40 = var39.z0(b.b[idx]);
        s$b var41 = var40.c0(p3);
        s$b var42 = var41.n0(p2);
        s$b var43 = var42.t0(var3);
        s var44 = var43.P();
        return var44;
    }

    public static int i(ByteBuffer p0, int p1) {
        int var1 = p0.position();
        byte var2 = p0.get(var1);
        if (var2 != 187) {
            // jump to target [offset 4]
        }
        int var6 = p0.position();
        if (0 == null || 0 == 0) {
            // jump to target [offset 5]
        }
        byte var10 = p0.get(var6);
        return var10;
    }

    public static int j(byte[] p0) {
        if (p0[idx] != -8) {
            // jump to target [offset 49]
        }
        if (p0[idx] != 114) {
            // jump to target [offset 42]
        }
        if (p0[idx] != 111) {
            // jump to target [offset 35]
        }
        if (r4 == 186) {
            // jump to target [offset 3]
        }
        if (p0[idx] != 187) {
            // jump to target [offset 3]
        }
        if (1 == null || 1 == 0) {
            // jump to target [offset 5]
        }
        return p0[idx];
        return 1;
    }
}
