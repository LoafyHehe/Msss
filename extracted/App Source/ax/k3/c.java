// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k3.c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k3;

import ax.j2.k;
import ax.j2.s;
import ax.m2.a0;
import ax.m2.z;
import java.nio.ByteBuffer;

public final class c {

    private static final int[] a;

    static {
        c.a = new int[14];
        return;
    }

    private static String a(int p0, int p1, int p2) {
        Integer var1 = Integer.valueOf(p0);
        Integer var2 = Integer.valueOf(p1);
        Integer var3 = Integer.valueOf(p2);
        array[idx] = var1;
        array[idx] = var2;
        array[idx] = var3;
        String var7 = l0.G("ac-4.%02d.%02d.%02d", new Object[3]);
        return var7;
    }

    public static void b(int p0, a0 p1) {
        p1.X(7);
        byte[] var2 = p1.f();
        array[idx] = -84;
        array[idx] = 64;
        array[idx] = -1;
        array[idx] = -1;
        array[idx] = 3;
        array[idx] = 3;
        array[idx] = p0;
        return;
    }

    private static int c(int p0, boolean p1, int p2) {
        int var1 = c.d(p0);
        if (p0 == 11) {
            // jump to target [offset 16]
        }
        if (p0 == 12) {
            // jump to target [offset 12]
        }
        if (p0 == 13) {
            // jump to target [offset 8]
        }
        if (p0 != 14) {
            // jump to target [offset 3]
        }
        return var1;
        if (p1 != null && p1 != 0) {
            // jump to target [offset 4]
        }
        if (p2 == null || p2 == 0) {
            // jump to target [offset 9]
        }
        if (p2 == 1) {
            // jump to target [offset 3]
        }
        return var1;
        return var1;
        return var1;
    }

    private static int d(int p0) {
        return -1;
        return 24;
        return 14;
        return 13;
        return 12;
        return 11;
        return 8;
        return 7;
        return 6;
        return 5;
        return 3;
        return 2;
        return 1;
    }

    public static s e(a0 p0, String p1, String p2, k p3) {
        new z();
        new z().m(p0);
        int var3 = new z().b();
        int var4 = new z().h(3);
        if (var4 > 1) {
            // jump to target [offset 766]
        }
        int var8 = new z().h(7);
        boolean var9 = new z().g();
        if (var9 == null || var9 == 0) {
            // jump to target [offset 6]
        }
        new z().r(4);
        int var14 = new z().h(9);
        if (var8 <= 1) {
            // jump to target [offset 44]
        }
        if (var4 == null || var4 == 0) {
            // jump to target [offset 23]
        }
        boolean var21 = new z().g();
        if (var21 == null || var21 == 0) {
            // jump to target [offset 36]
        }
        new z().r(16);
        boolean var26 = new z().g();
        if (var26 == null || var26 == 0) {
            // jump to target [offset 27]
        }
        new z().r(128);
        new StringBuilder("Invalid AC-4 DSI version: ");
        StringBuilder var32 = new StringBuilder("Invalid AC-4 DSI version: ").append(var4);
        String var33 = new StringBuilder("Invalid AC-4 DSI version: ").toString();
        a0 var34 = a0.d(var33);
        throw var34;
        if (var4 != 1) {
            // jump to target [offset 19]
        }
        boolean var39 = c.l(var34);
        if (var39 == null || var39 == 0) {
            // jump to target [offset 6]
        }
        var34.c();
        a0 var44 = a0.d("Invalid AC-4 DSI bitrate.");
        throw var44;
        new c$b(0);
        if (0 >= var14) {
            // jump to target [offset 506]
        }
        if (var4 != null && var4 != 0) {
            // jump to target [offset 24]
        }
        boolean var53 = var44.g();
        int var54 = var44.h(5);
        int var55 = var44.h(5);
        int var56 = var44.h(0);
        int var57 = var44.h(0);
        if (var57 != 255) {
            // jump to target [offset 7]
        }
        int var61 = var44.h(0);
        if (var56 <= var55) {
            // jump to target [offset 13]
        }
        var44.r(var57);
        int var66 = var44.b();
        int var67 = var44.h(4);
        if (var67 != 31) {
            // jump to target [offset 4]
        }
        new c$b(0).f = var56;
        if (0 != null && 0 != 0) {
            // jump to target [offset 9]
        }
        if (0 != null && 0 != 0) {
            // jump to target [offset 7]
        }
        if (var67 != 6) {
            // jump to target [offset 5]
        }
        int var81 = var44.h(1);
        new c$b(0).g = var81;
        boolean var83 = var44.g();
        if (var83 == null || var83 == 0) {
            // jump to target [offset 6]
        }
        var44.r(5);
        var44.r(2);
        if (var4 != 1) {
            // jump to target [offset 7]
        }
        if (var56 == 1) {
            // jump to target [offset 7]
        }
        if (var56 != 2) {
            // jump to target [offset 3]
        }
        var44.r(5);
        var44.r(5);
        var44.r(10);
        if (var4 != 1) {
            // jump to target [offset 106]
        }
        if (var56 <= 0) {
            // jump to target [offset 8]
        }
        boolean var107 = var44.g();
        new c$b(0).a = var107;
        if (new c$b(0).a == null || new c$b(0).a == 0) {
            // jump to target [offset 48]
        }
        if (var56 == 1) {
            // jump to target [offset 5]
        }
        if (var56 != 2) {
            // jump to target [offset 36]
        }
        int var118 = var44.h(5);
        if (var118 < 0) {
            // jump to target [offset 6]
        }
        // ... (279 additional opcodes)
    }

    public static int f(ByteBuffer p0) {
        int var1 = p0.position();
        ByteBuffer var2 = p0.get(new byte[16]);
        Buffer var3 = p0.position(var1);
        new z(new byte[16]);
        c$c var5 = c.g(new z(new byte[16]));
        return var5.e;
    }

    public static c$c g(z p0) {
        int var1 = p0.h(16);
        int var2 = p0.h(16);
        if (var2 != 65535) {
            // jump to target [offset 10]
        }
        int var6 = p0.h(24);
        if (var1 != 44097) {
            // jump to target [offset 4]
        }
        int var10 = p0.h(2);
        if (var10 != 3) {
            // jump to target [offset 7]
        }
        int var14 = c.k(p0, 2);
        int var15 = p0.h(10);
        boolean var16 = p0.g();
        if (var16 == null || var16 == 0) {
            // jump to target [offset 11]
        }
        int var20 = p0.h(3);
        if (var20 <= 0) {
            // jump to target [offset 5]
        }
        p0.r(2);
        boolean var25 = p0.g();
        if (var25 == null || var25 == 0) {
            // jump to target [offset 6]
        }
        int var29 = p0.h(4);
        if (44100 != 44100) {
            // jump to target [offset 12]
        }
        if (var29 != 13) {
            // jump to target [offset 8]
        }
        if (44100 != 48000) {
            // jump to target [offset 46]
        }
        if (c.a[idx] >= 13) {
            // jump to target [offset 41]
        }
        if (var15 == 1) {
            // jump to target [offset 25]
        }
        if (var15 == c.a) {
            // jump to target [offset 16]
        }
        if (var15 == 3) {
            // jump to target [offset 19]
        }
        if (var15 == 4) {
            // jump to target [offset 3]
        }
        if (c.a[idx] == 3) {
            // jump to target [offset 6]
        }
        if (c.a[idx] == 8) {
            // jump to target [offset 4]
        }
        if (c.a[idx] != 11) {
            // jump to target [offset 15]
        }
        if (c.a[idx] == 8) {
            // jump to target [offset -3]
        }
        if (c.a[idx] != 11) {
            // jump to target [offset 8]
        }
        if (c.a[idx] == 3) {
            // jump to target [offset -8]
        }
        if (c.a[idx] != 8) {
            // jump to target [offset 3]
        }
        new c$c(var10, 2, 44100, var6, 0, 0);
        return new c$c(var10, 2, 44100, var6, 0, 0);
    }

    public static int h(byte[] p0, int p1) {
        if (r0 >= 7) {
            // jump to target [offset 4]
        }
        return -1;
        if (-1[idx] != 65535) {
            // jump to target [offset 23]
        }
        if (p1 != 44097) {
            // jump to target [offset 4]
        }
        return -1[idx];
    }

    private static void i(z p0, c$b p1) {
        int var1 = p0.h(5);
        p0.r(2);
        boolean var3 = p0.g();
        if (var3 == null || var3 == 0) {
            // jump to target [offset 5]
        }
        p0.r(5);
        if (var1 < 7) {
            // jump to target [offset 9]
        }
        if (var1 > 10) {
            // jump to target [offset 5]
        }
        p0.q();
        boolean var15 = p0.g();
        if (var15 == null || var15 == 0) {
            // jump to target [offset 34]
        }
        int var19 = p0.h(3);
        if (p1.b != -1) {
            // jump to target [offset 15]
        }
        if (var1 < 0) {
            // jump to target [offset 13]
        }
        if (var1 > 15) {
            // jump to target [offset 9]
        }
        if (var19 == null || var19 == 0) {
            // jump to target [offset 5]
        }
        if (var19 != 1) {
            // jump to target [offset 4]
        }
        p1.b = var1;
        boolean var36 = p0.g();
        if (var36 == null || var36 == 0) {
            // jump to target [offset 5]
        }
        c.m(p0);
        return;
    }

    private static void j(z p0, c$b p1) {
        p0.r(2);
        boolean var2 = p0.g();
        int var3 = p0.h(8);
        if (0 >= var3) {
            // jump to target [offset 54]
        }
        p0.r(2);
        boolean var8 = p0.g();
        if (var8 == null || var8 == 0) {
            // jump to target [offset 6]
        }
        p0.r(5);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 8]
        }
        p0.r(24);
        boolean var17 = p0.g();
        if (var17 == null || var17 == 0) {
            // jump to target [offset 20]
        }
        boolean var21 = p0.g();
        if (var21 != null && var21 != 0) {
            // jump to target [offset 5]
        }
        p0.r(4);
        int var26 = p0.h(6);
        p1.c = var26;
        p0.r(4);
        boolean var29 = p0.g();
        if (var29 == null || var29 == 0) {
            // jump to target [offset 15]
        }
        p0.r(3);
        boolean var34 = p0.g();
        if (var34 == null || var34 == 0) {
            // jump to target [offset 5]
        }
        c.m(p0);
        return;
    }

    private static int k(z p0, int p1) {
        int var1 = p0.h(p1);
        boolean var2 = p0.g();
        if (var2 != null && var2 != 0) {
            // jump to target [offset 3]
        }
        return var1;
    }

    private static boolean l(z p0) {
        int var1 = p0.b();
        if (var1 >= 66) {
            // jump to target [offset 4]
        }
        return 0;
        0.r(66);
        return 1;
    }

    private static void m(z p0) {
        int var1 = p0.h(6);
        if (var1 < 2) {
            // jump to target [offset 12]
        }
        if (var1 > 42) {
            // jump to target [offset 8]
        }
        p0.r(var1);
        return;
        Integer var10 = Integer.valueOf(var1);
        array[idx] = var10;
        String var12 = String.format("Invalid language tag bytes number: %d. Must be between 2 and 42.", new Object[1]);
        a0 var13 = a0.d(var12);
        throw var13;
    }
}
