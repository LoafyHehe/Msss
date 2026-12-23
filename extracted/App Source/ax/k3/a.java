// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k3.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k3;

import ax.m2.z;

public final class a {

    private static final int[] a;
    private static final int[] b;

    static {
        a.a = new int[13];
        a.b = new int[16];
        return;
    }

    public static byte[] a(int p0, int p1, int p2) {
        array[idx] = p0;
        array[idx] = p1;
        return new byte[2];
    }

    private static int b(z p0) {
        int var1 = p0.h(5);
        if (var1 != 31) {
            // jump to target [offset 10]
        }
        int var5 = p0.h(6);
        return var5;
        return 6;
    }

    private static int c(z p0) {
        int var1 = p0.h(4);
        if (var1 != 15) {
            // jump to target [offset 22]
        }
        int var5 = p0.b();
        if (var5 < 24) {
            // jump to target [offset 7]
        }
        int var9 = p0.h(24);
        return var9;
        a0 var11 = a0.a("AAC header insufficient data", 0);
        throw var11;
        if (var5 >= 13) {
            // jump to target [offset 7]
        }
        return a.a[idx];
        a0 var17 = a0.a("AAC header wrong Sampling Frequency Index", 0);
        throw var17;
    }

    public static a$b d(z p0, boolean p1) {
        int var1 = a.b(p0);
        int var2 = a.c(p0);
        int var3 = p0.h(4);
        String var4 = d.c(var1, "mp4a.40.");
        if (var1 == 5) {
            // jump to target [offset 6]
        }
        if (var1 != 29) {
            // jump to target [offset 18]
        }
        int var11 = a.c(p0);
        int var12 = a.b(p0);
        if (var12 != 22) {
            // jump to target [offset 6]
        }
        int var16 = p0.h(4);
        if (p1 == null || p1 == 0) {
            // jump to target [offset 80]
        }
        if (var12 == 1) {
            // jump to target [offset 40]
        }
        if (var12 == 2) {
            // jump to target [offset 38]
        }
        if (var12 == 3) {
            // jump to target [offset 36]
        }
        if (var12 == 4) {
            // jump to target [offset 34]
        }
        if (var12 == 6) {
            // jump to target [offset 31]
        }
        if (var12 == 7) {
            // jump to target [offset 28]
        }
        if (var12 == 17) {
            // jump to target [offset 24]
        }
        new StringBuilder("Unsupported audio object type: ");
        StringBuilder var42 = new StringBuilder("Unsupported audio object type: ").append(var12);
        String var43 = new StringBuilder("Unsupported audio object type: ").toString();
        a0 var44 = a0.d(var43);
        throw var44;
        a.f(var44, var12, var16);
        int var47 = var44.h(2);
        if (var47 == 2) {
            // jump to target [offset 5]
        }
        if (var47 == 3) {
            // jump to target [offset 3]
        }
        new StringBuilder("Unsupported epConfig: ");
        StringBuilder var55 = new StringBuilder("Unsupported epConfig: ").append(var47);
        String var56 = new StringBuilder("Unsupported epConfig: ").toString();
        a0 var57 = a0.d(var56);
        throw var57;
        if (a.b[idx] == -1) {
            // jump to target [offset 8]
        }
        new a$b(var11, a.b[idx], var4, 0);
        return new a$b(var11, a.b[idx], var4, 0);
        a0 var64 = a0.a(0, 0);
        throw var64;
    }

    public static a$b e(byte[] p0) {
        new z(p0);
        a$b var2 = a.d(new z(p0), 0);
        return var2;
    }

    private static void f(z p0, int p1, int p2) {
        boolean var1 = p0.g();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 9]
        }
        s.h("AacUtil", "Unexpected frameLengthFlag = 1");
        boolean var6 = p0.g();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 7]
        }
        p0.r(14);
        boolean var11 = p0.g();
        if (p2 == null || p2 == 0) {
            // jump to target [offset 46]
        }
        if (p1 == 6) {
            // jump to target [offset 4]
        }
        if (p1 != 20) {
            // jump to target [offset 5]
        }
        p0.r(3);
        if (var11 == null || var11 == 0) {
            // jump to target [offset 32]
        }
        if (p1 != 22) {
            // jump to target [offset 7]
        }
        p0.r(16);
        if (p1 == 17) {
            // jump to target [offset 12]
        }
        if (p1 == 19) {
            // jump to target [offset 8]
        }
        if (p1 == 20) {
            // jump to target [offset 6]
        }
        if (p1 != 23) {
            // jump to target [offset 5]
        }
        p0.r(3);
        p0.r(1);
        return;
        d.k();
        return;
    }
}
