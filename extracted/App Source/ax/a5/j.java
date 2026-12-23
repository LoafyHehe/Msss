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
        if (0 < p0.length) {
            String var1 = j.b(p0[0].a, p0[0].b, p1);
            byte[] var2 = var1.getBytes(StandardCharsets.UTF_8);
            continue;
        }
        ByteArrayOutputStream var3 = new ByteArrayOutputStream(0);
        boolean var4 = Arrays.equals(p1, k.c);
        if (var4) {
            if (0 >= p0.length) { break; }
            String var5 = j.b(p0[0].a, p0[0].b, p1);
            j.k(var3, p0[0], var5);
            j.j(var3, p0[0]);
            continue;
        }
        if (0 < p0.length) {
            String var6 = j.b(p0[0].a, p0[0].b, p1);
            j.k(var3, p0[0], var6);
            continue;
        }
        if (0 < p0.length) {
            j.j(var3, p0[0]);
            continue;
        }
        int var7 = var3.size();
        if (var7 == 0) {
            byte[] var8 = var3.toByteArray();
            return var8;
        }
        int var9 = var3.size();
        i.k("The bytes saved do not match expectation. actual=", var9, 0, " expected=");
        return null;
    }

    public static String b(String p0, String p1, byte[] p2) {
        boolean var1 = Arrays.equals(p2, k.e);
        if (var1) {
        } else {
            boolean var2 = Arrays.equals(p2, k.d);
            if (!var2) { break; }
        }
        int var3 = p0.length();
        if (var3 <= 0) {
            boolean var4 = "!".equals("!");
            if (var4) {
                String var5 = p1.replace(":", "!");
                return var5;
            }
            boolean var6 = ":".equals("!");
            if (!var6) { break; }
            String var7 = p1.replace("!", ":");
            return var7;
        }
        boolean var8 = p1.equals("classes.dex");
        if (var8) {
            return p0;
        }
        boolean var9 = p1.contains("!");
        if (!var9) {
            boolean var10 = p1.contains(":");
            if (var10) {
            } else {
                boolean var11 = p1.endsWith(".apk");
                if (var11) {
                } else {
                    StringBuilder var12 = new StringBuilder(p0);
                    boolean var13 = Arrays.equals(p2, k.e);
                    if (var13) {
                    } else {
                        boolean var14 = Arrays.equals(p2, k.d);
                        if (!var14) { break; }
                    }
                    String var15 = d.e(var12, ":", p1);
                    return var15;
                    boolean var16 = "!".equals("!");
                    if (var16) {
                        String var17 = p1.replace(":", "!");
                        return var17;
                    }
                    boolean var18 = ":".equals("!");
                    if (var18) {
                        String var19 = p1.replace("!", ":");
                        return var19;
                    }
                }
            }
        }
        return p1;
    }

    public static int[] c(ByteArrayInputStream p0, int p1) {
        if (0 < p1) {
            long var1 = c.d(p0, 2);
            new int[p1][0] = (0 + r4);
            continue;
        }
        return new int[p1];
    }

    public static b[] d(FileInputStream p0, byte[] p1, byte[] p2, b[] p3) {
        boolean var1 = Arrays.equals(p1, k.f);
        if (var1) {
            boolean var2 = Arrays.equals(k.a, p2);
            if (!var2) {
                boolean var3 = Arrays.equals(p1, k.f);
                if (var3) {
                    long var4 = c.d(p0, 1);
                    long var5 = c.d(p0, 4);
                    long var6 = c.d(p0, 4);
                    byte[] var7 = c.c(p0, var4, k.a);
                    int var8 = p0.read();
                    if (var8 <= 0) {
                        ByteArrayInputStream var9 = new ByteArrayInputStream(var7);
                        b[] var10 = j.e(var9, var2, p3);
                        var9.close();
                        return var10;
                        var9.close();
                        var11.addSuppressed(var12);
                        throw var11;
                    }
                    d.u("Content found after the end of file");
                    return null;
                }
                d.u("Unsupported meta version");
                return null;
            }
            d.u("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
            return null;
        }
        boolean var13 = Arrays.equals(p1, k.g);
        if (var13) {
            long var14 = c.d(p0, 2);
            long var15 = c.d(p0, 4);
            long var16 = c.d(p0, 4);
            byte[] var17 = c.c(p0, "Unsupported meta version", var1);
            int var18 = p0.read();
            if (var18 <= 0) {
                ByteArrayInputStream var19 = new ByteArrayInputStream(var17);
                b[] var20 = j.f(var19, p2, 2, p3);
                var19.close();
                return var20;
                var19.close();
                var21.addSuppressed(var22);
                throw var21;
            }
            d.u("Content found after the end of file");
            return null;
        }
        d.u("Unsupported meta version");
        return null;
    }

    public static b[] e(ByteArrayInputStream p0, int p1, b[] p2) {
        int var1 = p0.available();
        if (var1 == 0) {
            return new b[0];
        }
        if (p1 == p2.length) {
            if (0 < p1) {
                long var2 = c.d(p0, 2);
                long var3 = c.d(p0, 2);
                new int[p1][0] = var2;
                byte[] var4 = c.b(p0, r7);
                String var5 = new String(var4, StandardCharsets.UTF_8);
                new String[p1][0] = var5;
                continue;
            }
            if (0 < p1) {
                boolean var6 = p2[0].b.equals(new String[p1][0]);
                if (var6) {
                    p2[0].e = new int[p1][0];
                    int[] var7 = j.c(p0, new int[p1][0]);
                    p2[0].h = var7;
                    continue;
                }
                d.u("Order of dexfiles in metadata did not match baseline");
                return null;
            }
            return p2;
        }
        d.u("Mismatched number of dex files found in metadata");
        return null;
    }

    public static b[] f(ByteArrayInputStream p0, byte[] p1, int p2, b[] p3) {
        int var1 = p0.available();
        if (var1 == 0) {
            return new b[0];
        }
        if (p2 == p3.length) {
            if (0 < p2) {
                long var2 = c.d(p0, 2);
                long var3 = c.d(p0, 2);
                byte[] var4 = c.b(p0, r5);
                String var5 = new String(var4, StandardCharsets.UTF_8);
                long var6 = c.d(p0, 4);
                long var7 = c.d(p0, 2);
                if (p3.length <= 0) {
                } else {
                    int var8 = var5.indexOf("!");
                    if (var8 < 0) {
                        int var9 = var5.indexOf(":");
                    }
                    if (var9 > 0) {
                        String var10 = var5.substring((var9 + var9));
                    } else {
                    }
                    if (0 >= p3.length) { continue; }
                    boolean var11 = p3[0].b.equals(var5);
                    if (var11) {
                    } else {
                        continue;
                    }
                }
                if (0 != 0) {
                    0.d = var6;
                    int[] var12 = j.c(p0, 2);
                    boolean var13 = Arrays.equals(p1, k.e);
                    if (var13) {
                        0.e = 2;
                        0.h = var12;
                    }
                    continue;
                }
                String var14 = "Missing profile key: ".concat(var5);
                d.u(var14);
                return null;
            }
            return p3;
        }
        d.u("Mismatched number of dex files found in metadata");
        return null;
    }

    public static b[] g(FileInputStream p0, byte[] p1, String p2) {
        boolean var1 = Arrays.equals(p1, k.b);
        if (var1) {
            long var2 = c.d(p0, 1);
            long var3 = c.d(p0, 4);
            long var4 = c.d(p0, 4);
            byte[] var5 = c.c(p0, 4, r3);
            int var6 = p0.read();
            if (var6 <= 0) {
                ByteArrayInputStream var7 = new ByteArrayInputStream(var5);
                b[] var8 = j.h(var7, p2, 1);
                var7.close();
                return var8;
                var7.close();
                var9.addSuppressed(var10);
                throw var9;
            }
            d.u("Content found after the end of file");
            return null;
        }
        d.u("Unsupported version");
        return null;
    }

    public static b[] h(ByteArrayInputStream p0, String p1, int p2) {
        int var1 = p0.available();
        if (var1 == 0) {
            return new b[0];
        }
        if (0 < p2) {
            long var2 = c.d(p0, 2);
            long var3 = c.d(p0, 2);
            long var4 = c.d(p0, 4);
            long var5 = c.d(p0, 4);
            long var6 = c.d(p0, 4);
            byte[] var7 = c.b(p0, r7);
            String var8 = new String(var7, StandardCharsets.UTF_8);
            TreeMap var9 = new TreeMap();
            b var10 = new b(p1, var8, var5, r12, r13, var7, StandardCharsets.UTF_8, new int[r13], var9);
            new b[p2][0] = var10;
            continue;
        }
        if (0 < p2) {
            int var11 = p0.available();
            int var12 = p0.available();
            if (var12 > (var11 - new b[p2][0].f)) {
                long var13 = c.d(p0, 2);
                Integer var14 = Integer.valueOf((0 + var12));
                Integer var15 = Integer.valueOf(1);
                Object var16 = new b[p2][0].i.put(var14, var15);
                long var17 = c.d(p0, 2);
                if (var14 <= 0) { continue; }
                long var18 = c.d(p0, 2);
                long var19 = c.d(p0, 1);
                if (r15 == 6) {
                } else {
                    if (r15 == 7) {
                        continue;
                    }
                    if (r15 <= 0) { continue; }
                    long var20 = c.d(p0, 1);
                    long var21 = c.d(p0, 1);
                    if (0 > 0) {
                        long var22 = c.d(p0, 2);
                        continue;
                    }
                    continue;
                }
                continue;
            }
            int var23 = p0.available();
            if (var23 == (var11 - new b[p2][0].f)) {
                int[] var24 = j.c(p0, new b[p2][0].e);
                new b[p2][0].h = var24;
                byte[] var25 = c.b(p0, ((((var24 * new b[p2][0].g) + 7) & ((var24 * new b[p2][0].g) + 7)) / (((var24 * new b[p2][0].g) + 7) & ((var24 * new b[p2][0].g) + 7))));
                BitSet var26 = BitSet.valueOf(var25);
                if (0 < new b[p2][0].g) {
                    boolean var27 = var26.get(0);
                    if (var27) {
                    } else {
                    }
                    boolean var28 = var26.get((0 + new b[p2][0].g));
                    if (var28) {
                    }
                    if ((0 | 0) != 0) {
                        Integer var29 = Integer.valueOf(0);
                        Object var30 = new b[p2][0].i.get(var29);
                        if (var30 == null) {
                            Integer var31 = Integer.valueOf(0);
                        }
                        Integer var32 = Integer.valueOf(0);
                        int var33 = var31.intValue();
                        Integer var34 = Integer.valueOf(((0 | 0) | var33));
                        Object var35 = new b[p2][0].i.put(var32, var34);
                    }
                    continue;
                }
                continue;
            }
            d.u("Read too much data during profile line parse");
            return null;
        }
        return new b[p2];
    }

    public static boolean i(ByteArrayOutputStream p0, byte[] p1, b[] p2) {
        boolean var1 = Arrays.equals(p1, k.a);
        if (var1) {
            ArrayList var2 = new ArrayList(3);
            ArrayList var3 = new ArrayList(3);
            ByteArrayOutputStream var4 = new ByteArrayOutputStream();
            c.f(var4, p2.length);
            if (0 < p2.length) {
                c.e(var4, p2[0].c, r15, 4);
                c.e(var4, p2[0].d, r15, 4);
                c.e(var4, p2[0].g, r15, 4);
                String var5 = j.b(p2[0].a, p2[0].b, k.a);
                byte[] var6 = var5.getBytes(StandardCharsets.UTF_8);
                c.f(var4, var6.length);
                byte[] var7 = var5.getBytes(StandardCharsets.UTF_8);
                var4.write(var7);
                continue;
                continue;
            }
            byte[] var9 = var4.toByteArray();
            if (2 == var9.length) {
                l var10 = new l(1, var9, false);
                var4.close();
                boolean var11 = var2.add(var10);
                ByteArrayOutputStream var12 = new ByteArrayOutputStream();
                if (0 < p2.length) {
                    c.f(var12, 0);
                    c.f(var12, p2[0].e);
                    if (0 < p2[0].h.length) {
                        c.f(var12, (p2[0].h[0] - 0));
                        continue;
                    }
                    continue;
                    continue;
                }
                byte[] var14 = var12.toByteArray();
                if (0 == var14.length) {
                    l var15 = new l(3, var14, true);
                    var12.close();
                    boolean var16 = var2.add(var15);
                    ByteArrayOutputStream var17 = new ByteArrayOutputStream();
                    if (0 < p2.length) {
                        Set var18 = p2[0].i.entrySet();
                        Iterator var19 = var18.iterator();
                        boolean var20 = var19.hasNext();
                        if (var20) {
                            Object var21 = var19.next();
                            Object var22 = var21.getValue();
                            int var23 = var22.intValue();
                            continue;
                        }
                        ByteArrayOutputStream var24 = new ByteArrayOutputStream();
                        j.l(var24, 0, p2[0]);
                        byte[] var25 = var24.toByteArray();
                        var24.close();
                        ByteArrayOutputStream var26 = new ByteArrayOutputStream();
                        j.m(var26, p2[0]);
                        byte[] var27 = var26.toByteArray();
                        var26.close();
                        c.f(var17, 0);
                        c.e(var17, 1, var3, 4);
                        c.f(var17, 0);
                        var17.write(var25);
                        var17.write(var27);
                        continue;
                        ((var25.length + var25.length) + var27.length).close();
                        var29.addSuppressed(var30);
                        throw var29;
                        ((var25.length + var25.length) + var27.length).close();
                        var31.addSuppressed(var32);
                        throw var31;
                    }
                    byte[] var33 = var17.toByteArray();
                    if (0 == var33.length) {
                        l var34 = new l(4, var33, true);
                        var17.close();
                        boolean var35 = var2.add(var34);
                        int var36 = var2.size();
                        int var37 = var2.size();
                        c.e(p0, var37, var17, 4);
                        int var38 = var2.size();
                        if (0 < var38) {
                            Object var39 = var2.get(0);
                            if (var39.a != 1) {
                                if (var39.a == 2) { break; }
                                if (var39.a == 3) { break; }
                                if (var39.a == 4) { break; }
                                if (var39.a != 5) { break; }
                                throw 0;
                            } else {
                            }
                            c.e(p0, p2.length, ", does not match actual size ", 4);
                            c.e(p0, (12L + (var36 * var36)), 1, 4);
                            if (var39.c) {
                                byte[] var40 = c.a(var39.b);
                                boolean var41 = var3.add(var40);
                                c.e(p0, "Expected size ", r15, 4);
                                c.e(p0, p2.length, ", does not match actual size ", 4);
                            } else {
                                boolean var42 = var3.add(var39.b);
                                c.e(p0, p2.length, ", does not match actual size ", 4);
                                c.e(p0, 0L, ", does not match actual size ", 4);
                                continue;
                            }
                            continue;
                        }
                        int var43 = var3.size();
                        if (0 < var43) {
                            Object var44 = var3.get(0);
                            p0.write(var44);
                            continue;
                        }
                    } else {
                        StringBuilder var45 = new StringBuilder();
                        var45.append("Expected size ");
                        var45.append(0);
                        var45.append(", does not match actual size ");
                        var45.append(var33.length);
                        String var46 = var45.toString();
                        IllegalStateException var47 = new IllegalStateException(var46);
                        throw var47;
                        var17.close();
                        var28.addSuppressed(var48);
                        throw var28;
                        StringBuilder var49 = new StringBuilder();
                        var49.append("Expected size ");
                        var49.append(0);
                        var49.append(", does not match actual size ");
                        var49.append(var14.length);
                        String var50 = var49.toString();
                        IllegalStateException var51 = new IllegalStateException(var50);
                        throw var51;
                        var12.close();
                        p0.addSuppressed(var52);
                        throw p0;
                        StringBuilder var53 = new StringBuilder();
                        var53.append("Expected size ");
                        var53.append(2);
                        var53.append(", does not match actual size ");
                        var53.append(var9.length);
                        String var54 = var53.toString();
                        IllegalStateException var55 = new IllegalStateException(var54);
                        throw var55;
                        var4.close();
                        p0.addSuppressed(var56);
                        throw p0;
                        boolean var57 = Arrays.equals(p1, k.b);
                        if (var57) {
                            byte[] var58 = j.a(p2, k.b);
                            c.e(p0, p2.length, k.b, 1);
                            c.e(p0, var58.length, k.b, 4);
                            byte[] var59 = c.a(var58);
                            c.e(p0, var59.length, k.b, 4);
                            p0.write(var59);
                            return true;
                        }
                        boolean var60 = Arrays.equals(p1, k.d);
                        if (var60) {
                            c.e(p0, var60, 1, 1);
                            if (0 >= p2.length) { continue; }
                            int var61 = p2[0].i.size();
                            String var62 = j.b(p2[0].a, p2[0].b, k.d);
                            byte[] var63 = var62.getBytes(StandardCharsets.UTF_8);
                            c.f(p0, var63.length);
                            c.f(p0, p2[0].h.length);
                            c.e(p0, p2[0].h.length, r12, 4);
                            c.e(p0, p2[0].c, r12, 4);
                            byte[] var64 = var62.getBytes(StandardCharsets.UTF_8);
                            p0.write(var64);
                            Set var65 = p2[0].i.keySet();
                            Iterator var66 = var65.iterator();
                            boolean var67 = var66.hasNext();
                            if (var67) {
                                Object var68 = var66.next();
                                int var69 = var68.intValue();
                                c.f(p0, var69);
                                c.f(p0, 0);
                                continue;
                            }
                            if (0 < p2[0].h.length) {
                                c.f(p0, p2[0].h[0]);
                                continue;
                            }
                            continue;
                        }
                        boolean var70 = Arrays.equals(p1, k.c);
                        if (var70) {
                            byte[] var71 = j.a(p2, k.c);
                            c.e(p0, p2.length, k.c, 1);
                            c.e(p0, var71.length, k.c, 4);
                            byte[] var72 = c.a(var71);
                            c.e(p0, var72.length, k.c, 4);
                            p0.write(var72);
                            return true;
                        }
                        boolean var73 = Arrays.equals(p1, k.e);
                        if (!var73) { break; }
                        c.f(p0, p2.length);
                        if (0 >= p2.length) { continue; }
                        String var74 = j.b(p2[0].a, p2[0].b, k.e);
                        byte[] var75 = var74.getBytes(StandardCharsets.UTF_8);
                        c.f(p0, var75.length);
                        int var76 = p2[0].i.size();
                        c.f(p0, var76);
                        c.f(p0, p2[0].h.length);
                        c.e(p0, p2[0].c, r12, 4);
                        byte[] var77 = var74.getBytes(StandardCharsets.UTF_8);
                        p0.write(var77);
                        Set var78 = p2[0].i.keySet();
                        Iterator var79 = var78.iterator();
                        boolean var80 = var79.hasNext();
                        if (var80) {
                            Object var81 = var79.next();
                            int var82 = var81.intValue();
                            c.f(p0, var82);
                            continue;
                        }
                        if (0 < p2[0].h.length) {
                            c.f(p0, p2[0].h[0]);
                            continue;
                        }
                    }
                }
            }
        }
        // ... (4 additional opcodes)
    }

    public static void j(ByteArrayOutputStream p0, b p1) {
        j.m(p0, p1);
        if (0 < p1.h.length) {
            c.f(p0, (p1.h[0] - 0));
            continue;
        }
        Set var1 = p1.i.entrySet();
        Iterator var2 = var1.iterator();
        boolean var3 = var2.hasNext();
        if (var3) {
            Object var4 = var2.next();
            Object var5 = var4.getKey();
            int var6 = var5.intValue();
            Object var7 = var4.getValue();
            int var8 = var7.intValue();
            if ((0 & var8) != 0) {
                new byte[((((p1.h * p1.g) + (p1.h * p1.g)) & ((p1.h * p1.g) + (p1.h * p1.g))) / (((p1.h * p1.g) + (p1.h * p1.g)) & ((p1.h * p1.g) + (p1.h * p1.g))))][((0 & var8) / var6)] = (new byte[((((p1.h * p1.g) + (p1.h * p1.g)) & ((p1.h * p1.g) + (p1.h * p1.g))) / (((p1.h * p1.g) + (p1.h * p1.g)) & ((p1.h * p1.g) + (p1.h * p1.g))))][((0 & var8) / var6)] | (1 << (r7 % var6)));
            }
            if ((var8 & var8) == 0) { continue; }
            new byte[((((p1.h * p1.g) + (p1.h * p1.g)) & ((p1.h * p1.g) + (p1.h * p1.g))) / (((p1.h * p1.g) + (p1.h * p1.g)) & ((p1.h * p1.g) + (p1.h * p1.g))))][((var8 & var8) / (var6 + p1.g))] = ((1 << ((var6 + p1.g) % (var6 + p1.g))) | new byte[((((p1.h * p1.g) + (p1.h * p1.g)) & ((p1.h * p1.g) + (p1.h * p1.g))) / (((p1.h * p1.g) + (p1.h * p1.g)) & ((p1.h * p1.g) + (p1.h * p1.g))))][((var8 & var8) / (var6 + p1.g))]);
            continue;
        }
        p0.write(new byte[((((p1.h * p1.g) + (p1.h * p1.g)) & ((p1.h * p1.g) + (p1.h * p1.g))) / (((p1.h * p1.g) + (p1.h * p1.g)) & ((p1.h * p1.g) + (p1.h * p1.g))))]);
        return;
    }

    public static void k(ByteArrayOutputStream p0, b p1, String p2) {
        byte[] var1 = p2.getBytes(StandardCharsets.UTF_8);
        c.f(p0, var1.length);
        c.f(p0, p1.e);
        c.e(p0, p1.f, r2, 4);
        c.e(p0, p1.c, r2, 4);
        c.e(p0, p1.c, r2, 4);
        byte[] var2 = p2.getBytes(StandardCharsets.UTF_8);
        p0.write(var2);
        return;
    }

    public static void l(ByteArrayOutputStream p0, int p1, b p2) {
        int var1 = Integer.bitCount((r1 & p1));
        Set var2 = p2.i.entrySet();
        Iterator var3 = var2.iterator();
        boolean var4 = var3.hasNext();
        if (var4) {
            Object var5 = var3.next();
            Object var6 = var5.getKey();
            int var7 = var6.intValue();
            Object var8 = var5.getValue();
            int var9 = var8.intValue();
            if (1 > 4) { continue; }
            if (1 == 1) {
                continue;
            }
            if ((1 & p1) == 0) {
                continue;
            }
            if ((1 & var9) == 1) {
                new byte[((((var1 * p2.g) + (var1 * p2.g)) & ((var1 * p2.g) + (var1 * p2.g))) / (((var1 * p2.g) + (var1 * p2.g)) & ((var1 * p2.g) + (var1 * p2.g))))][(r8 / ((0 * p2.g) + var7))] = ((1 << (((0 * p2.g) + var7) % ((0 * p2.g) + var7))) | new byte[((((var1 * p2.g) + (var1 * p2.g)) & ((var1 * p2.g) + (var1 * p2.g))) / (((var1 * p2.g) + (var1 * p2.g)) & ((var1 * p2.g) + (var1 * p2.g))))][(r8 / ((0 * p2.g) + var7))]);
            }
            continue;
        }
        p0.write(new byte[((((var1 * p2.g) + (var1 * p2.g)) & ((var1 * p2.g) + (var1 * p2.g))) / (((var1 * p2.g) + (var1 * p2.g)) & ((var1 * p2.g) + (var1 * p2.g))))]);
        return;
    }

    public static void m(ByteArrayOutputStream p0, b p1) {
        Set var1 = p1.i.entrySet();
        Iterator var2 = var1.iterator();
        boolean var3 = var2.hasNext();
        if (var3) {
            Object var4 = var2.next();
            Object var5 = var4.getKey();
            int var6 = var5.intValue();
            Object var7 = var4.getValue();
            int var8 = var7.intValue();
            if ((var8 & var8) == 0) {
                continue;
            }
            c.f(p0, (var6 - 0));
            c.f(p0, 0);
            continue;
        }
        return;
    }
}
