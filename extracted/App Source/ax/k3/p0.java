// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k3.p0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k3;

import ax.j2.y;
import ax.m2.a0;
import ax.nf.x;
import java.util.List;

public final class p0 {

    public static int[] a(int p0) {
        if (p0 == 3) {
            // jump to target [offset 41]
        }
        if (p0 == 5) {
            // jump to target [offset 32]
        }
        if (p0 == 6) {
            // jump to target [offset 23]
        }
        if (p0 == 7) {
            // jump to target [offset 14]
        }
        if (p0 == 8) {
            // jump to target [offset 4]
        }
        return 0;
        return new int[8];
        return new int[8];
        return new int[8];
        return tmp;
        return tmp;
    }

    public static int b(int p0) {
        if (p0 <= 0) {
            // jump to target [offset 7]
        }
        return 0;
    }

    private static long c(long p0, long p1) {
        double var1 = Math.pow(p0, r3, 4607182418800017408L, r1);
        double var2 = Math.floor(var1, r3);
        return var2;
    }

    public static y d(List p0) {
        new ArrayList();
        int var2 = p0.size();
        if (0 >= var2) {
            // jump to target [offset 78]
        }
        Object var6 = p0.get(0);
        String[] var7 = l0.A1(var6, "=");
        if (r5 == 2) {
            // jump to target [offset 8]
        }
        b.g("Failed to parse Vorbis comment: ", var6, "VorbisUtil");
        boolean var12 = "Failed to parse Vorbis comment: "[idx].equals("METADATA_BLOCK_PICTURE");
        if (var12 == null || var12 == 0) {
            // jump to target [offset 28]
        }
        byte[] var16 = Base64.decode("Failed to parse Vorbis comment: "[idx], 0);
        new a0(var16);
        a var18 = a.d(new a0(var16));
        boolean var19 = new ArrayList().add(var18);
        s.i("VorbisUtil", "Failed to parse vorbis picture", var18);
        new a("Failed to parse vorbis picture"[idx], "Failed to parse vorbis picture"[idx]);
        boolean var22 = new ArrayList().add(new a("Failed to parse vorbis picture"[idx], "Failed to parse vorbis picture"[idx]));
        boolean var23 = new ArrayList().isEmpty();
        if (var23 == null || var23 == 0) {
            // jump to target [offset 4]
        }
        new y(new ArrayList());
        return new y(new ArrayList());
    }

    public static x e(byte[] p0) {
        new a0(p0);
        new a0(p0).c0(1);
        int var3 = new a0(p0).a();
        if (var3 <= 0) {
            // jump to target [offset 14]
        }
        int var7 = new a0(p0).n();
        if (var7 != 255) {
            // jump to target [offset 8]
        }
        new a0(p0).c0(1);
        int var12 = new a0(p0).M();
        int var13 = new a0(p0).a();
        if (var13 <= 0) {
            // jump to target [offset 14]
        }
        int var17 = new a0(p0).n();
        if (var17 != 255) {
            // jump to target [offset 8]
        }
        new a0(p0).c0(1);
        int var22 = new a0(p0).M();
        int var23 = new a0(p0).g();
        System.arraycopy(p0, var23, new byte[var12], 0, var12);
        System.arraycopy(p0, var23, new byte[var22], 0, var22);
        x var26 = x.B(new byte[var12], new byte[var22]);
        return var26;
    }

    private static void f(o0 p0) {
        int var1 = p0.d(6);
        if (0 >= var1) {
            // jump to target [offset 158]
        }
        int var5 = p0.d(16);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 114]
        }
        if (var5 != 1) {
            // jump to target [offset 92]
        }
        int var12 = p0.d(5);
        if (0 >= var12) {
            // jump to target [offset 14]
        }
        int var16 = p0.d(4);
        array[idx] = var16;
        if (var16 <= -1) {
            // jump to target [offset 3]
        }
        if (0 >= var16) {
            // jump to target [offset 33]
        }
        int var24 = p0.d(3);
        array[idx] = var24;
        int var26 = p0.d(2);
        if (var26 <= 0) {
            // jump to target [offset 5]
        }
        p0.e(8);
        if (0 >= r14) {
            // jump to target [offset 8]
        }
        p0.e(8);
        p0.e(var26);
        int var36 = p0.d(4);
        if (0 >= var12) {
            // jump to target [offset 67]
        }
        if (0 >= 0) {
            // jump to target [offset 8]
        }
        p0.e(var36);
        new StringBuilder("floor type greater than 1 not decodable: ");
        StringBuilder var45 = new StringBuilder("floor type greater than 1 not decodable: ").append(new int[var12]);
        String var46 = new StringBuilder("floor type greater than 1 not decodable: ").toString();
        a0 var47 = a0.a(var46, 0);
        throw var47;
        var47.e(0);
        var47.e(var12);
        var47.e(var12);
        var47.e(0);
        var47.e(0);
        int var54 = var47.d(var36);
        if (0 >= var54) {
            // jump to target [offset 8]
        }
        var47.e(0);
        return;
    }

    private static void g(int p0, o0 p1) {
        int var1 = p1.d(6);
        if (0 >= var1) {
            // jump to target [offset 123]
        }
        int var5 = p1.d(16);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 22]
        }
        new StringBuilder("mapping type other than 0 not supported: ");
        StringBuilder var10 = new StringBuilder("mapping type other than 0 not supported: ").append(var5);
        String var11 = new StringBuilder("mapping type other than 0 not supported: ").toString();
        s.c("VorbisUtil", var11);
        boolean var13 = p1.c();
        if (var13 == null || var13 == 0) {
            // jump to target [offset 8]
        }
        int var17 = p1.d(4);
        boolean var18 = p1.c();
        if (var18 == null || var18 == 0) {
            // jump to target [offset 29]
        }
        int var22 = p1.d(8);
        if (0 >= var22) {
            // jump to target [offset 21]
        }
        int var26 = p0.b(r9);
        p1.e(var26);
        int var28 = p0.b(r9);
        p1.e(var28);
        int var30 = p1.d(2);
        if (var30 != null && var30 != 0) {
            // jump to target [offset 31]
        }
        if (1 <= 1) {
            // jump to target [offset 11]
        }
        if (0 >= p0) {
            // jump to target [offset 8]
        }
        p1.e(4);
        if (0 >= 1) {
            // jump to target [offset 14]
        }
        p1.e(8);
        p1.e(8);
        p1.e(8);
        a0 var47 = a0.a("to reserved bits must be zero after mapping coupling steps", 0);
        throw var47;
        return;
    }

    private static p0$b[] h(o0 p0) {
        int var1 = p0.d(6);
        if (0 >= var1) {
            // jump to target [offset 32]
        }
        boolean var5 = p0.c();
        int var6 = p0.d(16);
        int var7 = p0.d(16);
        int var8 = p0.d(8);
        new p0$b(var5, var6, var7, var8);
        array[idx] = new p0$b(var5, var6, var7, var8);
        return new p0$b[var1];
    }

    private static void i(o0 p0) {
        int var1 = p0.d(6);
        if (0 >= var1) {
            // jump to target [offset 96]
        }
        int var5 = p0.d(16);
        if (var5 > 2) {
            // jump to target [offset 79]
        }
        p0.e(24);
        p0.e(24);
        p0.e(24);
        int var12 = p0.d(6);
        p0.e(8);
        if (0 >= var12) {
            // jump to target [offset 28]
        }
        int var17 = p0.d(3);
        boolean var18 = p0.c();
        if (var18 == null || var18 == 0) {
            // jump to target [offset 8]
        }
        int var22 = p0.d(5);
        array[idx] = 0;
        if (0 >= var12) {
            // jump to target [offset 21]
        }
        if (0 >= 8) {
            // jump to target [offset 15]
        }
        if (new int[var12][idx] == null || new int[var12][idx] == 0) {
            // jump to target [offset 5]
        }
        p0.e(8);
        a0 var34 = a0.a("residueType greater than 2 is not decodable", 0);
        throw var34;
        return;
    }

    public static p0$a j(a0 p0) {
        p0$a var1 = p0.k(p0, 1, 1);
        return var1;
    }

    public static p0$a k(a0 p0, boolean p1, boolean p2) {
        if (p1 == null || p1 == 0) {
            // jump to target [offset 6]
        }
        boolean var4 = p0.o(3, p0, 0);
        long var5 = p0.C();
        String var6 = p0.J(3);
        int var7 = var6.length();
        long var8 = p0.C();
        if (r7 >= 0) {
            // jump to target [offset 23]
        }
        long var12 = p0.C();
        String var13 = p0.J(r6);
        array[idx] = var13;
        int var15 = var13.length();
        if (p2 == null || p2 == 0) {
            // jump to target [offset 19]
        }
        int var19 = p0.M();
        if (var19 == null || var19 == 0) {
            // jump to target [offset 3]
        }
        a0 var23 = a0.a("framing bit expected to be set", 0);
        throw var23;
        new p0$a(0, new String[r4], var7);
        return new p0$a(0, new String[r4], var7);
    }

    public static p0$c l(a0 p0) {
        boolean var1 = p0.o(1, p0, 0);
        int var2 = p0.D();
        int var3 = p0.M();
        int var4 = p0.D();
        int var5 = p0.z();
        if (var5 > 0) {
            // jump to target [offset 3]
        }
        int var9 = p0.z();
        if (var9 > 0) {
            // jump to target [offset 3]
        }
        int var13 = p0.z();
        if (var13 > 0) {
            // jump to target [offset 3]
        }
        int var17 = p0.M();
        double var18 = Math.pow(4611686018427387904L, r12, r9, r10);
        double var19 = Math.pow(4611686018427387904L, r12, r13, r14);
        int var20 = p0.M();
        if (var20 <= 0) {
            // jump to target [offset 4]
        }
        byte[] var24 = p0.f();
        int var25 = p0.j();
        byte[] var26 = Arrays.copyOf(var24, var25);
        new p0$c(var2, var3, var4, -1, -1, -1, var18, var19, 0, var26);
        return new p0$c(var2, var3, var4, -1, -1, -1, var18, var19, 0, var26);
    }

    public static p0$b[] m(a0 p0, int p1) {
        boolean var1 = p0.o(5, p0, 0);
        int var2 = p0.M();
        byte[] var3 = p0.f();
        new o0(var3);
        int var5 = p0.g();
        new o0(var3).e(var5);
        if (0 >= var2) {
            // jump to target [offset 8]
        }
        p0.n(new o0(var3));
        int var11 = new o0(var3).d(6);
        if (0 >= var11) {
            // jump to target [offset 20]
        }
        int var15 = new o0(var3).d(16);
        if (var15 != null && var15 != 0) {
            // jump to target [offset 5]
        }
        a0 var19 = a0.a("placeholder of time domain transforms not zeroed out", 0);
        throw var19;
        p0.f(new o0(var3));
        p0.i(new o0(var3));
        p0.g(p1, new o0(var3));
        p0$b[] var24 = p0.h(new o0(var3));
        boolean var25 = new o0(var3).c();
        if (var25 == null || var25 == 0) {
            // jump to target [offset 3]
        }
        return var24;
        a0 var30 = a0.a("framing bit after modes not set as expected", 0);
        throw var30;
    }

    private static void n(o0 p0) {
        int var1 = p0.d(24);
        if (var1 != 5653314) {
            // jump to target [offset 137]
        }
        int var5 = p0.d(16);
        int var6 = p0.d(24);
        boolean var7 = p0.c();
        if (var7 != null && var7 != 0) {
            // jump to target [offset 26]
        }
        boolean var11 = p0.c();
        if (0 >= var6) {
            // jump to target [offset 37]
        }
        if (var11 == null || var11 == 0) {
            // jump to target [offset 12]
        }
        boolean var18 = p0.c();
        if (var18 == null || var18 == 0) {
            // jump to target [offset 9]
        }
        p0.e(5);
        p0.e(5);
        p0.e(5);
        if (0 >= var6) {
            // jump to target [offset 14]
        }
        int var28 = p0.b(var11);
        int var29 = p0.d(var28);
        int var30 = p0.d(4);
        if (var30 > 2) {
            // jump to target [offset 51]
        }
        if (var30 == 1) {
            // jump to target [offset 6]
        }
        if (var30 != 2) {
            // jump to target [offset 3]
        }
        return;
        p0.e(32);
        p0.e(32);
        int var43 = p0.d(4);
        p0.e(1);
        if (var30 != 1) {
            // jump to target [offset 14]
        }
        if (var5 == null || var5 == 0) {
            // jump to target [offset 9]
        }
        long var51 = p0.c(1, var30, var6, var5);
        p0.e(var5);
        return;
        new StringBuilder("lookup type greater than 2 not decodable: ");
        StringBuilder var55 = new StringBuilder("lookup type greater than 2 not decodable: ").append(var30);
        String var56 = new StringBuilder("lookup type greater than 2 not decodable: ").toString();
        a0 var57 = a0.a(var56, 1);
        throw var57;
        new StringBuilder("expected code book to start with [0x56, 0x43, 0x42] at ");
        int var60 = var57.b();
        StringBuilder var61 = new StringBuilder("expected code book to start with [0x56, 0x43, 0x42] at ").append(var60);
        String var62 = new StringBuilder("expected code book to start with [0x56, 0x43, 0x42] at ").toString();
        a0 var63 = a0.a(var62, 1);
        throw var63;
    }

    public static boolean o(int p0, a0 p1, boolean p2) {
        int var1 = p1.a();
        if (var1 >= 7) {
            // jump to target [offset 28]
        }
        if (p2 == null || p2 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        new StringBuilder("too short header: ");
        int var10 = p1.a();
        StringBuilder var11 = new StringBuilder("too short header: ").append(var10);
        String var12 = new StringBuilder("too short header: ").toString();
        a0 var13 = a0.a(var12, 0);
        throw var13;
        int var15 = var10.M();
        if (var15 == var13) {
            // jump to target [offset 28]
        }
        if ("too short header: " == null || "too short header: " == 0) {
            // jump to target [offset 3]
        }
        return 0;
        new StringBuilder("expected header type ");
        String var24 = Integer.toHexString(var13);
        StringBuilder var25 = new StringBuilder("expected header type ").append(var24);
        String var26 = new StringBuilder("expected header type ").toString();
        a0 var27 = a0.a(var26, 0);
        throw var27;
        int var29 = new StringBuilder("expected header type ").M();
        if (var29 != 118) {
            // jump to target [offset 45]
        }
        int var33 = new StringBuilder("expected header type ").M();
        if (var33 != 111) {
            // jump to target [offset 37]
        }
        int var37 = new StringBuilder("expected header type ").M();
        if (var37 != 114) {
            // jump to target [offset 29]
        }
        int var41 = new StringBuilder("expected header type ").M();
        if (var41 != 98) {
            // jump to target [offset 21]
        }
        int var45 = new StringBuilder("expected header type ").M();
        if (var45 != 105) {
            // jump to target [offset 13]
        }
        int var49 = new StringBuilder("expected header type ").M();
        if (var49 == 115) {
            // jump to target [offset 3]
        }
        return 1;
        if ("expected header type " == null || "expected header type " == 0) {
            // jump to target [offset 3]
        }
        return 0;
        a0 var58 = a0.a("expected characters 'vorbis'", 0);
        throw var58;
    }
}
