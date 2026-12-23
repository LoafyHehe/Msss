// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.a5.j (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.a5;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;

public final class j {

    public static final byte[] a;
    public static final byte[] b;

    static {
        j.a = new byte[4];
        j.b = new byte[4];
        return;
    }

    public static byte[] a(b[] p0, byte[] p1) {
        if (0 >= r0) {
            // jump to target [offset 44]
        }
        String var4 = j.b(p0[idx].a, p0[idx].b, p1);
        byte[] var5 = var4.getBytes(StandardCharsets.UTF_8);
        new ByteArrayOutputStream(0);
        boolean var7 = Arrays.equals(p1, k.c);
        if (var7 == null || var7 == 0) {
            // jump to target [offset 24]
        }
        if (0 >= var7) {
            // jump to target [offset 52]
        }
        String var14 = j.b(p0[idx].a, p0[idx].b, p1);
        j.k(new ByteArrayOutputStream(0), p0[idx], var14);
        j.j(new ByteArrayOutputStream(0), p0[idx]);
        if (0 >= var7) {
            // jump to target [offset 18]
        }
        String var20 = j.b(p0[idx].a, p0[idx].b, p1);
        j.k(new ByteArrayOutputStream(0), p0[idx], var20);
        if (0 >= p1) {
            // jump to target [offset 10]
        }
        j.j(new ByteArrayOutputStream(0), p0[idx]);
        int var26 = new ByteArrayOutputStream(0).size();
        if (var26 != 0) {
            // jump to target [offset 7]
        }
        byte[] var30 = new ByteArrayOutputStream(0).toByteArray();
        return var30;
        int var32 = new ByteArrayOutputStream(0).size();
        i.k("The bytes saved do not match expectation. actual=", var32, 0, " expected=");
        return 0;
    }

    public static String b(String p0, String p1, byte[] p2) {
        boolean var1 = Arrays.equals(p2, k.e);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 3]
        }
        boolean var5 = Arrays.equals(p2, k.d);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 4]
        }
        int var9 = p0.length();
        if (var9 > 0) {
            // jump to target [offset 24]
        }
        boolean var13 = "!".equals("!");
        if (var13 == null || var13 == 0) {
            // jump to target [offset 7]
        }
        String var17 = p1.replace(":", "!");
        return var17;
        boolean var19 = ":".equals("!");
        if (var19 == null || var19 == 0) {
            // jump to target [offset 84]
        }
        String var23 = p1.replace("!", ":");
        return var23;
        boolean var25 = p1.equals("classes.dex");
        if (var25 == null || var25 == 0) {
            // jump to target [offset 3]
        }
        return var23;
        boolean var30 = p1.contains("!");
        if (var30 != null && var30 != 0) {
            // jump to target [offset 42]
        }
        boolean var34 = p1.contains(":");
        if (var34 == null || var34 == 0) {
            // jump to target [offset 3]
        }
        boolean var38 = p1.endsWith(".apk");
        if (var38 == null || var38 == 0) {
            // jump to target [offset 3]
        }
        new StringBuilder(var23);
        boolean var43 = Arrays.equals(p2, k.e);
        if (var43 == null || var43 == 0) {
            // jump to target [offset 3]
        }
        boolean var47 = Arrays.equals(p2, k.d);
        if (var47 == null || var47 == 0) {
            // jump to target [offset 3]
        }
        String var51 = d.e(new StringBuilder(var23), ":", p1);
        return var51;
        boolean var53 = ":".equals(new StringBuilder(var23));
        if (var53 == null || var53 == 0) {
            // jump to target [offset 7]
        }
        String var57 = p1.replace(":", ":");
        return var57;
        boolean var59 = ":".equals(new StringBuilder(var23));
        if (var59 == null || var59 == 0) {
            // jump to target [offset 7]
        }
        String var63 = p1.replace(":", ":");
        return var63;
        return p1;
    }

    public static int[] c(ByteArrayInputStream p0, int p1) {
        if (0 >= p1) {
            // jump to target [offset 14]
        }
        long var4 = c.d(p0, 2);
        array[idx] = 0;
        return new int[p1];
    }

    public static b[] d(FileInputStream p0, byte[] p1, byte[] p2, b[] p3) {
        boolean var1 = Arrays.equals(p1, k.f);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 79]
        }
        boolean var5 = Arrays.equals(k.a, p2);
        if (var5 != null && var5 != 0) {
            // jump to target [offset 65]
        }
        boolean var9 = Arrays.equals(p1, k.f);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 55]
        }
        long var13 = c.d(p0, 1);
        long var14 = c.d(p0, 4);
        long var15 = c.d(p0, 4);
        byte[] var16 = c.c(p0, var13, k.a);
        int var17 = p0.read();
        if (var17 > 0) {
            // jump to target [offset 25]
        }
        new ByteArrayInputStream(var16);
        b[] var22 = j.e(new ByteArrayInputStream(var16), var5, p3);
        new ByteArrayInputStream(var16).close();
        return var22;
        new ByteArrayInputStream(var16).close();
        var22.addSuppressed(new ByteArrayInputStream(var16));
        throw var22;
        d.u("Content found after the end of file");
        return 0;
        d.u("Unsupported meta version");
        return 0;
        d.u("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
        return 0;
        boolean var34 = Arrays.equals(var22, k.g);
        if (var34 == null || var34 == 0) {
            // jump to target [offset 55]
        }
        long var38 = c.d("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher", 2);
        long var39 = c.d("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher", var15);
        long var40 = c.d("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher", var15);
        byte[] var41 = c.c("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher", "Unsupported meta version", k.a);
        int var42 = "Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher".read();
        if (var42 > 0) {
            // jump to target [offset 25]
        }
        new ByteArrayInputStream(var41);
        b[] var47 = j.f(new ByteArrayInputStream(var41), var5, 2, p3);
        new ByteArrayInputStream(var41).close();
        return var47;
        new ByteArrayInputStream(var41).close();
        var47.addSuppressed(new ByteArrayInputStream(var41));
        throw var47;
        d.u("Content found after the end of file");
        return 0;
        d.u("Unsupported meta version");
        return 0;
    }

    public static b[] e(ByteArrayInputStream p0, int p1, b[] p2) {
        int var1 = p0.available();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 5]
        }
        return new b[0];
        if (p1 != var1) {
            // jump to target [offset 72]
        }
        if (0 >= p1) {
            // jump to target [offset 31]
        }
        long var12 = c.d(new b[0], 2);
        long var13 = c.d(new b[0], 2);
        array[idx] = var12;
        byte[] var15 = c.b(new b[0], r7);
        new String(var15, StandardCharsets.UTF_8);
        array[idx] = new String(var15, StandardCharsets.UTF_8);
        if (0 >= p1) {
            // jump to target [offset 33]
        }
        boolean var21 = p2[idx].b.equals(new String[p1][idx]);
        if (var21 == null || var21 == 0) {
            // jump to target [offset 15]
        }
        p2[idx].e = new int[p1][idx];
        int[] var26 = j.c(new b[0], new int[p1][idx]);
        p2[idx].h = var26;
        d.u("Order of dexfiles in metadata did not match baseline");
        return 0;
        return p2;
        d.u("Mismatched number of dex files found in metadata");
        return 0;
    }

    public static b[] f(ByteArrayInputStream p0, byte[] p1, int p2, b[] p3) {
        int var1 = p0.available();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 5]
        }
        return new b[0];
        if (p2 != var1) {
            // jump to target [offset 118]
        }
        if (0 >= p2) {
            // jump to target [offset 114]
        }
        long var12 = c.d(new b[0], 2);
        long var13 = c.d(new b[0], 2);
        byte[] var14 = c.b(new b[0], r5);
        new String(var14, StandardCharsets.UTF_8);
        long var16 = c.d(new b[0], 4);
        long var17 = c.d(new b[0], 2);
        if (var17 > 0) {
            // jump to target [offset 4]
        }
        int var21 = new String(var14, StandardCharsets.UTF_8).indexOf("!");
        if (var21 >= 0) {
            // jump to target [offset 8]
        }
        int var25 = new String(var14, StandardCharsets.UTF_8).indexOf(":");
        if (var25 <= 0) {
            // jump to target [offset 9]
        }
        String var29 = new String(var14, StandardCharsets.UTF_8).substring(var25);
        if (0 >= r9) {
            // jump to target [offset -28]
        }
        boolean var33 = p3[idx].b.equals(new String(var14, StandardCharsets.UTF_8));
        if (var33 == null || var33 == 0) {
            // jump to target [offset 5]
        }
        if (p3[idx] == null || p3[idx] == 0) {
            // jump to target [offset 23]
        }
        p3[idx].d = var16;
        int[] var41 = j.c(new b[0], 2);
        boolean var42 = Arrays.equals(p1, k.e);
        if (var42 == null || var42 == 0) {
            // jump to target [offset 6]
        }
        p3[idx].e = 2;
        p3[idx].h = var41;
        String var48 = "Missing profile key: ".concat(var41);
        d.u(var48);
        return 0;
        return p3;
        d.u("Mismatched number of dex files found in metadata");
        return 0;
    }

    public static b[] g(FileInputStream p0, byte[] p1, String p2) {
        boolean var1 = Arrays.equals(p1, k.b);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 58]
        }
        long var5 = c.d(p0, 1);
        long var6 = c.d(p0, 4);
        long var7 = c.d(p0, 4);
        byte[] var8 = c.c(p0, 4, r3);
        int var9 = p0.read();
        if (var9 > 0) {
            // jump to target [offset 25]
        }
        new ByteArrayInputStream(var8);
        b[] var14 = j.h(new ByteArrayInputStream(var8), p2, 1);
        new ByteArrayInputStream(var8).close();
        return var14;
        new ByteArrayInputStream(var8).close();
        var14.addSuppressed(new ByteArrayInputStream(var8));
        throw var14;
        d.u("Content found after the end of file");
        return 0;
        d.u("Unsupported version");
        return 0;
    }

    public static b[] h(ByteArrayInputStream p0, String p1, int p2) {
        int var1 = p0.available();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 5]
        }
        return new b[0];
        if (0 >= p2) {
            // jump to target [offset 63]
        }
        long var9 = c.d(new b[0], 2);
        long var10 = c.d(new b[0], 2);
        long var11 = c.d(new b[0], 4);
        long var12 = c.d(new b[0], 4);
        long var13 = c.d(new b[0], 4);
        byte[] var14 = c.b(new b[0], r7);
        new String(var14, StandardCharsets.UTF_8);
        new TreeMap();
        new b(p1, new String(var14, StandardCharsets.UTF_8), var12, r12, r13, var14, StandardCharsets.UTF_8, new int[r13], new TreeMap());
        array[idx] = new b(p1, new String(var14, StandardCharsets.UTF_8), var12, r12, r13, var14, StandardCharsets.UTF_8, new int[r13], new TreeMap());
        if (0 >= p2) {
            // jump to target [offset 202]
        }
        int var22 = new b[0].available();
        int var23 = new b[0].available();
        if (var23 <= var22) {
            // jump to target [offset 78]
        }
        long var27 = c.d(new b[0], new int[r13]);
        Integer var28 = Integer.valueOf(0);
        Integer var29 = Integer.valueOf(1);
        Object var30 = new b[p2][idx].i.put(var28, var29);
        long var31 = c.d(new b[0], new int[r13]);
        if (var28 <= 0) {
            // jump to target [offset -30]
        }
        long var35 = c.d(new b[0], new int[r13]);
        long var36 = c.d(new b[0], 1);
        if (StandardCharsets.UTF_8 != 6) {
            // jump to target [offset 6]
        }
        if (StandardCharsets.UTF_8 != 7) {
            // jump to target [offset 3]
        }
        if (StandardCharsets.UTF_8 <= 0) {
            // jump to target [offset -7]
        }
        long var46 = c.d(new b[0], 1);
        long var47 = c.d(new b[0], 1);
        if (0 <= 0) {
            // jump to target [offset 8]
        }
        long var51 = c.d(new b[0], new int[r13]);
        int var52 = new b[0].available();
        if (var52 != var22) {
            // jump to target [offset 89]
        }
        int[] var56 = j.c(new b[0], new b[p2][idx].e);
        new b[p2][idx].h = var56;
        byte[] var58 = c.b(new b[0], var56);
        BitSet var59 = BitSet.valueOf(var58);
        if (0 >= new b[p2][idx].g) {
            // jump to target [offset 58]
        }
        boolean var63 = var59.get(0);
        if (var63 == null || var63 == 0) {
            // jump to target [offset 4]
        }
        boolean var67 = var59.get(var22);
        if (var67 == null || var67 == 0) {
            // jump to target [offset 4]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 34]
        }
        Integer var74 = Integer.valueOf(0);
        Object var75 = new b[p2][idx].i.get(var74);
        if (var75 != null && var75 != 0) {
            // jump to target [offset 6]
        }
        Integer var79 = Integer.valueOf(0);
        Integer var80 = Integer.valueOf(0);
        int var81 = var79.intValue();
        Integer var82 = Integer.valueOf(0);
        Object var83 = new b[p2][idx].i.put(var80, var82);
        d.u("Read too much data during profile line parse");
        return 0;
        return new b[p2];
    }

    public static boolean i(ByteArrayOutputStream p0, byte[] p1, b[] p2) {
        boolean var1 = Arrays.equals(p1, k.a);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 595]
        }
        new ArrayList(3);
        new ArrayList(3);
        new ByteArrayOutputStream();
        c.f(new ByteArrayOutputStream(), r10);
        if (0 >= r13) {
            // jump to target [offset 56]
        }
        c.e(new ByteArrayOutputStream(), p2[idx].c, r15, 4);
        c.e(new ByteArrayOutputStream(), p2[idx].d, r15, 4);
        c.e(new ByteArrayOutputStream(), p2[idx].g, r15, 4);
        String var15 = j.b(p2[idx].a, p2[idx].b, k.a);
        byte[] var16 = var15.getBytes(StandardCharsets.UTF_8);
        c.f(new ByteArrayOutputStream(), var16);
        byte[] var18 = var15.getBytes(StandardCharsets.UTF_8);
        new ByteArrayOutputStream().write(var18);
        byte[] var20 = new ByteArrayOutputStream().toByteArray();
        if (2 != 0) {
            // jump to target [offset 467]
        }
        new l(1, var20, 0);
        new ByteArrayOutputStream().close();
        boolean var26 = p0.add(new l(1, var20, 0));
        new ByteArrayOutputStream();
        if (0 >= 2) {
            // jump to target [offset 53]
        }
        c.f(new ByteArrayOutputStream(), 0);
        c.f(new ByteArrayOutputStream(), p2[idx].e);
        if (0 >= p2[idx].e) {
            // jump to target [offset 17]
        }
        c.f(new ByteArrayOutputStream(), 2);
        byte[] var37 = new ByteArrayOutputStream().toByteArray();
        if (0 != 0) {
            // jump to target [offset 349]
        }
        new l(3, var37, 1);
        new ByteArrayOutputStream().close();
        boolean var43 = p0.add(new l(3, var37, 1));
        new ByteArrayOutputStream();
        if (0 >= 2) {
            // jump to target [offset 128]
        }
        Set var48 = p2[idx].i.entrySet();
        Iterator var49 = var48.iterator();
        boolean var50 = var49.hasNext();
        if (var50 == null || var50 == 0) {
            // jump to target [offset 20]
        }
        Object var54 = var49.next();
        Object var55 = var54.getValue();
        int var56 = var55.intValue();
        new ByteArrayOutputStream();
        j.l(new ByteArrayOutputStream(), 0, p2[idx]);
        byte[] var59 = new ByteArrayOutputStream().toByteArray();
        new ByteArrayOutputStream().close();
        new ByteArrayOutputStream();
        j.m(new ByteArrayOutputStream(), p2[idx]);
        byte[] var63 = new ByteArrayOutputStream().toByteArray();
        new ByteArrayOutputStream().close();
        c.f(new ByteArrayOutputStream(), 0);
        c.e(new ByteArrayOutputStream(), 1, new ArrayList(3), 4);
        c.f(new ByteArrayOutputStream(), 0);
        new ByteArrayOutputStream().write(var59);
        new ByteArrayOutputStream().write(var63);
        new ByteArrayOutputStream().close();
        p0.addSuppressed(p0);
        throw p0;
        new ByteArrayOutputStream().close();
        p0.addSuppressed(p0);
        throw p0;
        byte[] var76 = new ByteArrayOutputStream().toByteArray();
        if (0 != 0) {
            // jump to target [offset 156]
        }
        new l(4, var76, 1);
        new ByteArrayOutputStream().close();
        boolean var82 = p0.add(new l(4, var76, 1));
        int var83 = p0.size();
        int var84 = p0.size();
        c.e(p0, var84, new ByteArrayOutputStream(), 4);
        int var86 = p0.size();
        if (0 >= var86) {
            // jump to target [offset 95]
        }
        Object var90 = p0.get(0);
        if (var90.a == 1) {
            // jump to target [offset 21]
        }
        if (var90.a == 2) {
            // jump to target [offset 17]
        }
        if (var90.a == 3) {
            // jump to target [offset 13]
        }
        if (var90.a == 4) {
            // jump to target [offset 9]
        }
        if (var90.a != 5) {
            // jump to target [offset 4]
        }
        throw 0;
        c.e(0, 5, ", does not match actual size ", 4);
        c.e(0, 12L, 1, 4);
        if (var90.c == null || var90.c == 0) {
            // jump to target [offset 25]
        }
        byte[] var112 = c.a(var90.b);
        boolean var113 = new ArrayList(3).add(var112);
        c.e(0, "Expected size ", var59, 4);
        c.e(0, 5, ", does not match actual size ", 4);
        boolean var116 = new ArrayList(3).add(var90.b);
        c.e(0, 5, ", does not match actual size ", 4);
        c.e(0, 0L, ", does not match actual size ", 4);
        int var119 = new ArrayList(3).size();
        if (0 >= var119) {
            // jump to target [offset 14]
        }
        // ... (219 additional opcodes)
    }

    public static void j(ByteArrayOutputStream p0, b p1) {
        j.m(p0, p1);
        if (0 >= r2) {
            // jump to target [offset 13]
        }
        c.f(p0, 0);
        Set var6 = p1.i.entrySet();
        Iterator var7 = var6.iterator();
        boolean var8 = var7.hasNext();
        if (var8 == null || var8 == 0) {
            // jump to target [offset 63]
        }
        Object var12 = var7.next();
        Object var13 = var12.getKey();
        int var14 = var13.intValue();
        Object var15 = var12.getValue();
        int var16 = var15.intValue();
        if (p1.h[idx] == null || p1.h[idx] == 0) {
            // jump to target [offset 14]
        }
        array[idx] = new byte[p1.h][idx];
        if (var16 == null || var16 == 0) {
            // jump to target [offset -51]
        }
        array[idx] = var14;
        p0.write(new byte[p1.h]);
        return;
    }

    public static void k(ByteArrayOutputStream p0, b p1, String p2) {
        byte[] var1 = p2.getBytes(StandardCharsets.UTF_8);
        c.f(p0, var1);
        c.f(p0, p1.e);
        c.e(p0, p1.f, r2, 4);
        c.e(p0, p1.c, r2, 4);
        c.e(p0, p1.c, r2, 4);
        byte[] var7 = p2.getBytes(StandardCharsets.UTF_8);
        p0.write(var7);
        return;
    }

    public static void l(ByteArrayOutputStream p0, int p1, b p2) {
        int var1 = Integer.bitCount(r1);
        Set var2 = p2.i.entrySet();
        Iterator var3 = var2.iterator();
        boolean var4 = var3.hasNext();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 66]
        }
        Object var8 = var3.next();
        Object var9 = var8.getKey();
        int var10 = var9.intValue();
        Object var11 = var8.getValue();
        int var12 = var11.intValue();
        if (1 > 4) {
            // jump to target [offset -36]
        }
        if (1 != 1) {
            // jump to target [offset 5]
        }
        if (4 != null && 4 != 0) {
            // jump to target [offset 3]
        }
        if (4 != 1) {
            // jump to target [offset 17]
        }
        array[idx] = 4;
        p0.write(new byte[var1]);
        return;
    }

    public static void m(ByteArrayOutputStream p0, b p1) {
        Set var1 = p1.i.entrySet();
        Iterator var2 = var1.iterator();
        boolean var3 = var2.hasNext();
        if (var3 == null || var3 == 0) {
            // jump to target [offset 43]
        }
        Object var7 = var2.next();
        Object var8 = var7.getKey();
        int var9 = var8.intValue();
        Object var10 = var7.getValue();
        int var11 = var10.intValue();
        if (var11 != null && var11 != 0) {
            // jump to target [offset 3]
        }
        c.f(p0, 0);
        c.f(p0, 0);
        return;
    }
}
