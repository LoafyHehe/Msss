// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k3.m (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k3;

import ax.j2.k;
import ax.j2.s;
import ax.m2.z;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;

public final class m {

    private static final int[] a;
    private static final int[] b;
    private static final int[] c;
    private static final int[] d;
    private static final int[] e;
    private static final int[] f;
    private static final int[] g;
    private static final int[] h;
    private static final int[] i;

    static {
        m.a = new int[16];
        m.b = new int[16];
        m.c = new int[29];
        m.d = new int[16];
        m.e = tmp;
        m.f = tmp;
        m.g = tmp;
        m.h = tmp;
        m.i = tmp;
        return;
    }

    private static void a(byte[] p0, int p1) {
        int var1 = l0.v(p0, 0, r0, 65535);
        if (p0[idx] != var1) {
            // jump to target [offset 3]
        }
        return;
        a0 var6 = a0.a("CRC check failed", 0);
        throw var6;
    }

    public static int b(byte[] p0) {
        if (p0[idx] == -2) {
            // jump to target [offset 71]
        }
        if (p0[idx] == -1) {
            // jump to target [offset 51]
        }
        if (p0[idx] == 31) {
            // jump to target [offset 23]
        }
        if (p0[idx][idx][idx] == null || p0[idx][idx][idx] == 0) {
            // jump to target [offset 6]
        }
        return p0[idx][idx][idx][idx];
    }

    public static int c(int p0) {
        if (p0 == 2147385345) {
            // jump to target [offset 59]
        }
        if (p0 == -25230976) {
            // jump to target [offset 54]
        }
        if (p0 == 536864768) {
            // jump to target [offset 49]
        }
        if (p0 != -14745368) {
            // jump to target [offset 3]
        }
        if (p0 == 1683496997) {
            // jump to target [offset 36]
        }
        if (p0 != 622876772) {
            // jump to target [offset 3]
        }
        if (p0 == 1078008818) {
            // jump to target [offset 23]
        }
        if (p0 != -233094848) {
            // jump to target [offset 3]
        }
        if (p0 == 1908687592) {
            // jump to target [offset 10]
        }
        if (p0 != -398277519) {
            // jump to target [offset 3]
        }
        return 0;
        return 4;
        return 3;
        return 2;
        return 1;
    }

    private static z d(byte[] p0) {
        if (p0[idx] == 127) {
            // jump to target [offset 87]
        }
        if (p0[idx] == 100) {
            // jump to target [offset 83]
        }
        if (p0[idx] == 64) {
            // jump to target [offset 79]
        }
        if (p0[idx] != 113) {
            // jump to target [offset 3]
        }
        byte[] var13 = Arrays.copyOf(p0, p0[idx]);
        boolean var14 = m.e(var13);
        if (var14 == null || var14 == 0) {
            // jump to target [offset 21]
        }
        if (0 >= 113) {
            // jump to target [offset 15]
        }
        array[idx] = var13[idx];
        array[idx] = var13[idx];
        new z(var13);
        if (var13[idx] != 31) {
            // jump to target [offset 29]
        }
        new z(var13);
        int var28 = new z(var13).b();
        if (var28 < 16) {
            // jump to target [offset 16]
        }
        new z(var13).r(2);
        int var33 = new z(var13).h(14);
        new z(var13).f(var33, 14);
        new z(var13).n(var13);
        return new z(var13);
        new z(var13);
        return new z(var13);
    }

    private static boolean e(byte[] p0) {
        if (p0[idx] == -2) {
            // jump to target [offset 19]
        }
        if (p0[idx] == -1) {
            // jump to target [offset 16]
        }
        if (p0[idx] == 37) {
            // jump to target [offset 12]
        }
        if (p0[idx] == -14) {
            // jump to target [offset 8]
        }
        if (p0[idx] != -24) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    public static int f(ByteBuffer p0) {
        int var1 = p0.getInt(0);
        if (var1 == -233094848) {
            // jump to target [offset 122]
        }
        int var5 = p0.getInt(0);
        if (var5 != -398277519) {
            // jump to target [offset 3]
        }
        int var9 = p0.getInt(0);
        if (var9 != 622876772) {
            // jump to target [offset 5]
        }
        return 4096;
        int var14 = 4096.position();
        byte var15 = 4096.get(var14);
        if (var15 == -2) {
            // jump to target [offset 67]
        }
        if (var15 == -1) {
            // jump to target [offset 47]
        }
        if (var15 == 31) {
            // jump to target [offset 24]
        }
        byte var25 = 4096.get(var15);
        byte var26 = 4096.get(var14);
        byte var27 = var26.get(var25);
        byte var28 = var26.get(var14);
        byte var29 = var28.get(var27);
        byte var30 = var28.get(var14);
        byte var31 = var30.get(var29);
        byte var32 = var30.get(var14);
        return var32;
        return 1024;
    }

    public static int g(byte[] p0) {
        if (p0[idx] == -2) {
            // jump to target [offset 39]
        }
        if (p0[idx] == -1) {
            // jump to target [offset 28]
        }
        if (p0[idx] == 31) {
            // jump to target [offset 15]
        }
        return p0[idx][idx][idx][idx];
    }

    public static s h(byte[] p0, String p1, String p2, int p3, String p4, k p5) {
        z var1 = m.d(p0);
        var1.r(60);
        int var3 = var1.h(6);
        int var4 = var1.h(4);
        int var5 = var1.h(5);
        if (var5 < r4) {
            // jump to target [offset 4]
        }
        var1.r(10);
        int var10 = var1.h(2);
        if (var10 <= 0) {
            // jump to target [offset 4]
        }
        new s$b();
        s$b var15 = new s$b().j0(p1);
        s$b var16 = var15.W(p4);
        s$b var17 = var16.y0("audio/vnd.dts");
        s$b var18 = var17.S(m.c[idx]);
        s$b var19 = var18.T(m.a[idx]);
        s$b var20 = var19.z0(m.b[idx]);
        s$b var21 = var20.c0(p5);
        s$b var22 = var21.n0(p2);
        s$b var23 = var22.w0(p3);
        s var24 = var23.P();
        return var24;
    }

    public static m$b i(byte[] p0) {
        z var1 = m.d(p0);
        var1.r(40);
        int var3 = var1.h(2);
        boolean var4 = var1.g();
        if (var4 != null && var4 != 0) {
            // jump to target [offset 7]
        }
        var1.r(12);
        int var9 = var1.h(20);
        boolean var10 = var1.g();
        if (var10 == null || var10 == 0) {
            // jump to target [offset 95]
        }
        int var14 = var1.h(2);
        int var15 = var1.h(3);
        boolean var16 = var1.g();
        if (var16 == null || var16 == 0) {
            // jump to target [offset 7]
        }
        var1.r(36);
        int var21 = var1.h(3);
        int var22 = var1.h(3);
        if (var21 != 1) {
            // jump to target [offset 53]
        }
        if (var22 != 1) {
            // jump to target [offset 51]
        }
        int var29 = var1.h(var3);
        if (0 >= var3) {
            // jump to target [offset 13]
        }
        if (r15 != 1) {
            // jump to target [offset 5]
        }
        var1.r(8);
        boolean var37 = var1.g();
        if (var37 == null || var37 == 0) {
            // jump to target [offset 24]
        }
        var1.r(2);
        int var42 = var1.h(2);
        int var43 = var1.h(2);
        if (0 >= var43) {
            // jump to target [offset 8]
        }
        var1.r(var42);
        a0 var48 = a0.d("Multiple audio presentations or assets not supported");
        throw var48;
        var48.r(20);
        var48.r(12);
        if (var10 == null || var10 == 0) {
            // jump to target [offset 59]
        }
        boolean var55 = var48.g();
        if (var55 == null || var55 == 0) {
            // jump to target [offset 5]
        }
        var48.r(4);
        boolean var60 = var48.g();
        if (var60 == null || var60 == 0) {
            // jump to target [offset 7]
        }
        var48.r(24);
        boolean var65 = var48.g();
        if (var65 == null || var65 == 0) {
            // jump to target [offset 12]
        }
        int var69 = var48.h(10);
        var48.s(var69);
        var48.r(5);
        int var72 = var48.h(4);
        int var73 = var48.h(8);
        if (var10 == null || var10 == 0) {
            // jump to target [offset 50]
        }
        if (-1 == null || -1 == 0) {
            // jump to target [offset 34]
        }
        if (-1 == 1) {
            // jump to target [offset 28]
        }
        if (-1 != 2) {
            // jump to target [offset 6]
        }
        new StringBuilder("Unsupported reference clock code in DTS HD header: ");
        StringBuilder var87 = new StringBuilder("Unsupported reference clock code in DTS HD header: ").append(-1);
        String var88 = new StringBuilder("Unsupported reference clock code in DTS HD header: ").toString();
        a0 var89 = a0.a(var88, 0);
        throw var89;
        long var91 = l0.r1(0, -2147483647, 1000000L, 12, 8, var10);
        new m$b("audio/vnd.dts.hd;profile=lbr", -1, -2147483647, r12, var91, 0, 0, 0);
        return new m$b("audio/vnd.dts.hd;profile=lbr", -1, -2147483647, r12, var91, 0, 0, 0);
    }

    public static int j(byte[] p0) {
        z var1 = m.d(p0);
        var1.r(42);
        boolean var3 = var1.g();
        if (var3 == null || var3 == 0) {
            // jump to target [offset 5]
        }
        int var7 = var1.h(8);
        return var7;
    }

    public static m$b k(byte[] p0, AtomicInteger p1) {
        z var1 = m.d(p0);
        int var2 = var1.h(32);
        if (var2 != 1078008818) {
            // jump to target [offset 4]
        }
        int var6 = m.m(var1, m.e, 1);
        if (0 == null || 0 == 0) {
            // jump to target [offset 137]
        }
        boolean var10 = var1.g();
        if (var10 == null || var10 == 0) {
            // jump to target [offset 124]
        }
        m.a(p0, var6);
        int var15 = var1.h(2);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 31]
        }
        if (var15 == 1) {
            // jump to target [offset 26]
        }
        if (var15 != 2) {
            // jump to target [offset 5]
        }
        new StringBuilder("Unsupported base duration index in DTS UHD header: ");
        StringBuilder var26 = new StringBuilder("Unsupported base duration index in DTS UHD header: ").append(384);
        String var27 = new StringBuilder("Unsupported base duration index in DTS UHD header: ").toString();
        a0 var28 = a0.a(var27, 0);
        throw var28;
        int var30 = var28.h(3);
        int var31 = var28.h(2);
        if (var31 == null || var31 == 0) {
            // jump to target [offset 33]
        }
        if (var31 == 1) {
            // jump to target [offset 27]
        }
        if (var31 != 2) {
            // jump to target [offset 6]
        }
        new StringBuilder("Unsupported clock rate index in DTS UHD header: ");
        StringBuilder var42 = new StringBuilder("Unsupported clock rate index in DTS UHD header: ").append(48000);
        String var43 = new StringBuilder("Unsupported clock rate index in DTS UHD header: ").toString();
        a0 var44 = a0.a(var43, 0);
        throw var44;
        boolean var46 = var44.g();
        if (var46 == null || var46 == 0) {
            // jump to target [offset 7]
        }
        var44.r(36);
        int var51 = var44.h(2);
        long var52 = l0.r1(r9, r10, 1000000L, r12, r13, r14);
        a0 var53 = a0.d("Only supports full channel mask-based audio presentation");
        throw var53;
        if (0 >= "Unsupported clock rate index in DTS UHD header: ") {
            // jump to target [offset 12]
        }
        int var58 = m.m(var53, m.f, 1);
        if ("Unsupported clock rate index in DTS UHD header: " == null || "Unsupported clock rate index in DTS UHD header: " == 0) {
            // jump to target [offset 14]
        }
        int var62 = m.m(var53, m.g, 1);
        p1.set(var62);
        int var64 = p1.get();
        if (var64 == null || var64 == 0) {
            // jump to target [offset 8]
        }
        int var68 = m.m(var53, m.h, 1);
        new m$b("audio/vnd.dts.uhd;profile=p2", 2, -2147483647, r12, var52, r14, 0, 0);
        return new m$b("audio/vnd.dts.uhd;profile=p2", 2, -2147483647, r12, var52, r14, 0, 0);
    }

    public static int l(byte[] p0) {
        z var1 = m.d(p0);
        var1.r(32);
        int var3 = m.m(var1, m.i, 1);
        return var3;
    }

    private static int m(z p0, int[] p1, boolean p2) {
        if (0 >= 3) {
            // jump to target [offset 13]
        }
        boolean var4 = p0.g();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 7]
        }
        if (p2 == null || p2 == 0) {
            // jump to target [offset 15]
        }
        if (0 >= 0) {
            // jump to target [offset 11]
        }
        int var14 = p0.h(p1[idx]);
        return var14;
    }
}
