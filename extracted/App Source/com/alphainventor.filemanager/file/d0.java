// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.file.d0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import android.net.Uri;
import ax.c7.i;
import ax.q7.c;
import ax.x6.o0;
import java.io.InputStream;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

public class d0 extends s {

    private static final Object A;
    public static Uri B;
    private static HashSet C;
    private static final Object D;

    static {
        Object var1 = new Object();
        d0.A = var1;
        HashSet var2 = new HashSet();
        d0.C = var2;
        Object var3 = new Object();
        d0.D = var3;
        return;
    }

    public d0() {
        super();
        return;
    }

    public static Object X1() {
        return d0.D;
    }

    public static HashSet Y1() {
        return d0.C;
    }

    public static void Z1(o0 p0) {
        int var1 = p0.b();
        if (var1 == 0) {
            d0.a2(o0.e);
            j var2 = j.G();
            boolean var3 = var2.t0();
            if (var3) {
                d0.a2(o0.f);
            }
            return;
        }
        int var4 = p0.b();
        o0 var5 = a.r(var4);
        d0.a2(var5);
        return;
    }

    private static void a2(o0 p0) {
        long var1 = System.currentTimeMillis();
        k var2 = z.e(p0);
        String var3 = d0.f2(p0);
        j var4 = var2.A(var3);
        boolean var5 = var4.h();
        if (!var5) {
        } else {
            List var6 = var2.f0(var4);
            Iterator var7 = var6.iterator();
            boolean var8 = var7.hasNext();
            if (var8) {
                Object var9 = var7.next();
                String var10 = var9.s();
                boolean var11 = "dirs".equals(var10);
                if (!var11) {
                    boolean var12 = "files".equals(var10);
                    if (var12) {
                    } else {
                        boolean var13 = ".nomedia".equals(var10);
                        if (var13) { continue; }
                        var2.m(var9);
                        continue;
                    }
                }
                boolean var14 = var9.isDirectory();
                if (var14) {
                    List var15 = var2.f0(var9);
                    Iterator var16 = var15.iterator();
                    boolean var17 = var16.hasNext();
                    if (!var17) { continue; }
                    Object var18 = var16.next();
                    var2.m(var18);
                    continue;
                }
                var2.m(var9);
                continue;
            }
            a var19 = a.T(p0);
            var19.A0();
            a var20 = a.d0();
            var20.A0();
            i var21 = p0.d();
            if (var21 == i.x0) {
                boolean var22 = var2.C(var4);
                if (!var22) {
                    boolean var23 = d0.C.contains(p0);
                    if (!var23) {
                        String var24 = p0.e();
                        d0$b var25 = new d0$b(var1, r2, p0, var24, 0);
                        o var26 = var25.i(new Void[0]);
                        boolean var27 = d0.C.add(p0);
                    } else {
                        return;
                    }
                    throw var28;
                }
            }
            i var29 = p0.d();
            if (var29 == i.w0) {
                boolean var30 = t.A();
                if (var30) {
                    boolean var31 = d0.C.contains(p0);
                    if (!var31) {
                        String var32 = p0.e();
                        String var33 = h1.Q(var32, "/Android/obb");
                        d0$b var34 = new d0$b(var1, r2, p0, var33, 0);
                        o var35 = var34.i(new Void[0]);
                        boolean var36 = d0.C.add(p0);
                    } else {
                        return;
                    }
                    throw var37;
                }
            }
        }
        return;
        var38.printStackTrace();
        return;
    }

    public static void b2(o0 p0, boolean p1) {
        String var1 = d0.f2(p0);
        k var2 = z.e(p0);
        j var3 = var2.A(var1);
        boolean var4 = var3.h();
        if (!var4) {
            boolean var5 = var2.k(var3, false);
            if (var5) {
                if (!p1) { break; }
                b var6 = a.d("CREATE RECYCLE BIN FOLDER");
                StringBuilder var7 = g.k(var1, ",writable:");
                j var8 = j.G();
                boolean var9 = var8.k0(p0);
                var7.append(var9);
                var7.append(",useDocumentFile:");
                boolean var10 = var3.Z();
                var7.append(var10);
                var7.append(",loc:");
                i var11 = var3.G();
                String var12 = var11.A();
                var7.append(var12);
                var7.append(",location:");
                String var13 = p0.toString();
                var7.append(var13);
                var7.append(",baseloc:");
                o0 var14 = var3.s0();
                String var15 = var14.toString();
                var7.append(var15);
                String var16 = var7.toString();
                b var17 = var6.g(var16);
                var17.h();
            } else {
                a.m("Could not create Recycle Bin folder!");
                return;
                if (p1) {
                    b var18 = c.h();
                    b var19 = var18.f();
                    b var20 = var19.c("CREATE RECYCLE BIN REPORT DIR EXIST");
                    b var21 = var20.g(var1);
                    var21.h();
                }
            }
        }
        String var22 = h1.R(var1, ".nomedia");
        j var23 = var2.A(var22);
        boolean var24 = var23.h();
        if (!var24) {
            boolean var25 = var2.O(var23);
        }
        String var26 = h1.R(var1, "dirs");
        j var27 = var2.A(var26);
        boolean var28 = var27.h();
        if (!var28) {
            boolean var29 = var2.k(var27, false);
        }
        String var30 = h1.R(var1, "files");
        j var31 = var2.A(var30);
        boolean var32 = var31.h();
        if (!var32) {
            boolean var33 = var2.k(var31, false);
        }
        return;
    }

    private static o0 c2(t p0) {
        o0 var1 = p0.s0();
        i var2 = var1.d();
        int var3 = var2.ordinal();
        if (d0$a.a[var3] != 1) {
            if (d0$a.a[var3] == 2) {
            } else {
                b var4 = c.h();
                b var5 = var4.f();
                b var6 = var5.b("Invalid Recycle Bin Base location");
                b var7 = var6.j();
                StringBuilder var8 = new StringBuilder("loc:");
                o0 var9 = p0.I();
                String var10 = var9.toString();
                var8.append(var10);
                var8.append(",base:");
                String var11 = var1.toString();
                var8.append(var11);
                String var12 = var8.toString();
                b var13 = var7.g(var12);
                var13.h();
                a.m("Invalid base location");
                return null;
            }
        }
        return var1;
    }

    public static long d2(k p0, j p1, Map p2) {
        boolean var1 = p1.isDirectory();
        if (var1) {
            if (p2 != null) {
                String var2 = p1.H();
                boolean var3 = p2.containsKey(var2);
                if (var3) {
                    String var4 = p1.H();
                    Object var5 = p2.get(var4);
                    return var5.c;
                }
            }
            long var6 = d0.e2(p0, p1);
            return var6;
        }
        long var7 = p1.i();
        return var7;
    }

    private static long e2(k p0, j p1) {
        Stack var1 = new Stack();
        Object var2 = var1.push(p1);
        boolean var3 = var1.isEmpty();
        if (!var3) {
            Object var4 = var1.pop();
            boolean var5 = var4.isDirectory();
            if (var5) {
                List var6 = p0.f0(var4);
                Iterator var7 = var6.iterator();
                boolean var8 = var7.hasNext();
                if (!var8) { continue; }
                Object var9 = var7.next();
                Object var10 = var1.push(var9);
                continue;
                var11.printStackTrace();
                continue;
            }
            long var12 = var4.i();
            continue;
        }
        return 0L;
    }

    public static String f2(o0 p0) {
        String var1 = p0.e();
        boolean var2 = h1.C(var1);
        if (!var2) {
            b var3 = c.h();
            b var4 = var3.f();
            StringBuilder var5 = new StringBuilder("Not normalized root path in recycle bin :");
            String var6 = p0.e();
            var5.append(var6);
            String var7 = var5.toString();
            b var8 = var4.b(var7);
            var8.h();
        }
        String var9 = p0.e();
        String var10 = h1.R(var9, ".$recycle_bin$");
        return var10;
    }

    private static boolean i2(j p0) {
        boolean var1 = p0.isDirectory();
        if (var1) {
            return false;
        }
        String var2 = p0.s();
        String[] var3 = var2.split("_");
        if (var3.length < 4) {
            return false;
        }
        int var4 = var3[0].length();
        if (var4 != 1) {
            return false;
        }
        Long var5 = Long.valueOf(var3[1]);
        Long var6 = Long.valueOf(var3[2]);
        return true;
        return false;
    }

    public static boolean j2(j p0) {
        boolean var1 = t.q();
        if (!var1) {
            return false;
        }
        boolean var2 = e0.U(p0);
        if (!var2) {
            return false;
        }
        i var3 = p0.G();
        boolean var4 = i.e0(var3);
        if (!var4) {
            return false;
        }
        String var5 = p0.t0();
        boolean var6 = t.P0(var5);
        return var6;
    }

    public static boolean k2(j p0) {
        if ((p0 instanceof e0)) {
            boolean var1 = p0.t1();
            if (var1) {
                return true;
            }
        }
        return false;
    }

    public static boolean l2(j p0) {
        boolean var1 = t.A();
        if (var1) {
            boolean var2 = s.m1(p0);
            if (var2) {
                return true;
            }
        }
        return false;
    }

    public static boolean m2(j p0) {
        boolean var1 = t.A();
        if (var1) {
            boolean var2 = s.m1(p0);
            if (var2) {
                return true;
            }
        }
        boolean var3 = t.K();
        if (var3) {
            boolean var4 = s.l1(p0);
            if (var4) {
                return true;
            }
        }
        return false;
    }

    public static boolean n2(j p0) {
        boolean var1 = e0.U(p0);
        if (!var1) {
            return false;
        }
        String var2 = p0.N();
        boolean var3 = d0.p2(var2);
        if (var3) {
            return true;
        }
        String var4 = p0.s();
        boolean var5 = d0.o2(var4);
        return var5;
    }

    public static boolean o2(String p0) {
        boolean var1 = p0.startsWith(".$recycle_bin$");
        return var1;
    }

    public static boolean p2(String p0) {
        if (p0 != null) {
            boolean var1 = h1.I("/.$recycle_bin$", p0);
            if (var1) {
                return true;
            }
        }
        return false;
    }

    private boolean q2(j p0) {
        boolean var1 = d0.n2(p0);
        if (var1) {
            return true;
        }
        String var2 = p0.v();
        boolean var3 = var2.contains(".$recycle_bin$");
        if (var3) {
            return true;
        }
        return false;
    }

    private void r2(List p0, o0 p1) {
        String var1 = d0.f2(p1);
        j var2 = this.O0(var1, p1);
        boolean var3 = var2.h();
        if (!var3) {
        } else {
            List var4 = super.D(var2, i$f.q);
            if (var4 == null) {
            } else {
                long var5 = System.currentTimeMillis();
                Iterator var6 = var4.iterator();
                boolean var7 = var6.hasNext();
                if (var7) {
                    Object var8 = var6.next();
                    boolean var9 = var8.isDirectory();
                    if (var9) { continue; }
                    boolean var10 = d0.i2(var8);
                    if (!var10) {
                        continue;
                    }
                    e0 var11 = new e0(this, var8, p1, true);
                    String var12 = var11.s1();
                    if (var12 == null) {
                        long var13 = var8.j();
                        if (r11 < 0) {
                            b var14 = c.h();
                            b var15 = var14.f();
                            b var16 = var15.c("RECYCLED FILE PATH == null 1-1");
                            StringBuilder var17 = new StringBuilder();
                            var17.append("location:");
                            String var18 = p1.toString();
                            var17.append(var18);
                            var17.append(",size:");
                            long var19 = var8.i();
                            var17.append(var19, r10);
                            var17.append(",exists:");
                            boolean var20 = var8.h();
                            var17.append(var20);
                            var17.append(",");
                            long var21 = var8.j();
                            var17.append((var5 - var21), r10);
                            String var22 = var17.toString();
                            b var23 = var16.g(var22);
                            var23.h();
                            this.Q(var8);
                        } else {
                            b var26 = c.h();
                            b var27 = var26.f();
                            b var28 = var27.c("RECYCLED FILE PATH == null 1-2");
                            StringBuilder var29 = new StringBuilder();
                            var29.append("location:");
                            String var30 = p1.toString();
                            var29.append(var30);
                            var29.append(",size:");
                            long var31 = var8.i();
                            var29.append(var31, r10);
                            var29.append(",exists:");
                            boolean var32 = var8.h();
                            var29.append(var32);
                            var29.append(",");
                            long var33 = var8.j();
                            var29.append((var5 - var33), r10);
                            String var34 = var29.toString();
                            b var35 = var28.g(var34);
                            var35.h();
                            continue;
                            String var36 = var11.s1();
                            o0 var37 = var11.s0();
                            j var38 = this.O0(var36, var37);
                            boolean var39 = this.q2(var38);
                            if (!var39) {
                                b var40 = c.h();
                                b var41 = var40.f();
                                b var42 = var41.b("INVALID RECYCLED FILE");
                                StringBuilder var43 = new StringBuilder();
                                var43.append("location:");
                                String var44 = p1.toString();
                                var43.append(var44);
                                var43.append(",");
                                String var45 = var38.v();
                                var43.append(var45);
                                String var46 = var43.toString();
                                b var47 = var42.g(var46);
                                var47.h();
                            } else {
                                boolean var48 = var38.h();
                                if (!var48) { break; }
                                boolean var49 = p0.add(var11);
                                long var50 = var11.j();
                                if (r11 >= 0) { break; }
                                b var51 = c.h();
                                b var52 = var51.f();
                                b var53 = var52.c("RECYCLED FILE DELETED");
                                StringBuilder var54 = new StringBuilder();
                                var54.append("location:");
                                String var55 = p1.toString();
                                var54.append(var55);
                                String var56 = var54.toString();
                                b var57 = var53.g(var56);
                                var57.h();
                                this.Q(var8);
                                b var58 = c.h();
                                b var59 = var58.f();
                                b var60 = var59.c("RECYCLED FILE SKIPPED");
                                StringBuilder var61 = new StringBuilder();
                                var61.append("location:");
                                String var62 = p1.toString();
                                var61.append(var62);
                                String var63 = var61.toString();
                                b var64 = var60.g(var63);
                                var64.h();
                                String var65 = var25.getMessage();
                                if (var65 == null) { break; }
                                String var66 = var25.getMessage();
                                boolean var67 = var66.startsWith("Invalid RecycleBin Index");
                                if (!var67) { break; }
                                long var68 = var8.j();
                                if ((var5 - var21) >= 0) { break; }
                                b var69 = c.h();
                                b var70 = var69.f();
                                b var71 = var70.c("RECYCLED FILE PATH == null 2-1");
                                StringBuilder var72 = new StringBuilder();
                                var72.append("location:");
                                String var73 = p1.toString();
                                var72.append(var73);
                                var72.append(",size:");
                                long var74 = var8.i();
                                var72.append(var74, "Invalid RecycleBin Index");
                                var72.append(",exists:");
                                boolean var75 = var8.h();
                                var72.append(var75);
                                var72.append(",");
                                long var76 = var8.j();
                                var72.append((var5 - var76), "Invalid RecycleBin Index");
                                String var77 = var72.toString();
                                b var78 = var71.g(var77);
                                var78.h();
                                this.Q(var8);
                                b var79 = c.h();
                                b var80 = var79.f();
                                b var81 = var80.c("RECYCLED FILE PATH == null 2-2");
                                StringBuilder var82 = new StringBuilder();
                                var82.append("location:");
                                String var83 = p1.toString();
                                var82.append(var83);
                                var82.append(",size:");
                                long var84 = var8.i();
                                var82.append(var84, "Invalid RecycleBin Index");
                                var82.append(",exists:");
                                boolean var85 = var8.h();
                                var82.append(var85);
                                var82.append(",");
                                long var86 = var8.j();
                                var82.append((var5 - var86), "Invalid RecycleBin Index");
                                String var87 = var82.toString();
                                b var88 = var81.g(var87);
                                var88.h();
                                continue;
                            }
                        }
                    }
                    continue;
                    throw var24;
                }
            }
        }
        return;
    }

    public static d0$c s2(j p0, o0 p1) {
        k var1 = z.e(p1);
        InputStream var2 = var1.H(p0, 0L, r5);
        InputStreamReader var3 = new InputStreamReader(var2);
        BufferedReader var4 = new BufferedReader(var3);
        String var5 = var4.readLine();
        String var6 = var4.readLine();
        String var7 = var4.readLine();
        if (var5 == null) {
            if (var7 != null) {
                var4.close();
                InputStream var8 = var1.H(p0, 0L, r5);
                InputStreamReader var9 = new InputStreamReader(var8);
                BufferedReader var10 = new BufferedReader(var9);
                String var11 = var10.readLine();
                String var12 = var10.readLine();
                String var13 = var10.readLine();
            }
        }
        if (var13 != null) {
            if (var11 != null) { break; }
        }
        long var18 = System.currentTimeMillis();
        long var19 = p0.j();
        if (var8 < 0) {
            if (var8 >= 0) {
            } else {
            }
        }
        if (p1 != null) {
            b var20 = c.h();
            b var21 = var20.f();
            b var22 = var21.d("LOAD RECYCLE INDEX");
            b var23 = var22.j();
            StringBuilder var24 = new StringBuilder("exists:");
            boolean var25 = p0.h();
            var24.append(var25);
            var24.append("just mod :");
            var24.append(false);
            var24.append(",1:");
            var24.append(var11);
            var24.append(",2:");
            var24.append(var12);
            var24.append(",3:");
            var24.append(var13);
            var24.append(",base:");
            String var26 = p1.toString();
            var24.append(var26);
            String var27 = var24.toString();
            b var28 = var23.g(var27);
            var28.h();
        } else {
            b var29 = c.h();
            b var30 = var29.f();
            b var31 = var30.d("LOAD RECYCLE INDEX");
            b var32 = var31.j();
            StringBuilder var33 = new StringBuilder("exists:");
            boolean var34 = p0.h();
            var33.append(var34);
            var33.append("just mod :");
            var33.append(false);
            var33.append(",1:");
            var33.append(var11);
            var33.append(",2:");
            var33.append(var12);
            var33.append(",3:");
            var33.append(var13);
            String var35 = var33.toString();
            b var36 = var32.g(var35);
            var36.h();
        }
        d0$c var37 = new d0$c(var11, var12, var13);
        var10.close();
        return var37;
        j var38 = new j(var15);
        throw var38;
        if (var10 != null) {
            var10.close();
        }
        throw var14;
    }

    private static void t2(k p0, j p1, j p2, c p3, i p4) {
        boolean var1 = p1.isDirectory();
        b.c(var1);
        boolean var2 = p2.h();
        if (!var2) {
            boolean var3 = p0.C(p1);
            if (!var3) {
                String var4 = p1.K();
                String var5 = p2.K();
                boolean var6 = var4.equals(var5);
                if (var6) {
                } else {
                    boolean var7 = p0.k(p2, true);
                    if (var7) {
                        String var8 = p2.v();
                        j var9 = p0.A(var8);
                    } else {
                        a.m("Create folder failed in move directory");
                        return;
                        p0.M(p1, p2, p3, p4);
                        return;
                    }
                }
            }
        }
        boolean var10 = p2.isDirectory();
        if (var10) {
            List var11 = p0.f0(p1);
            Iterator var12 = var11.iterator();
            boolean var13 = var12.hasNext();
            if (var13) {
                Object var14 = var12.next();
                String var15 = p2.v();
                String var16 = var14.s();
                String var17 = h1.R(var15, var16);
                j var18 = p0.A(var17);
                boolean var19 = var14.isDirectory();
                if (var19) {
                    d0.t2(p0, var14, var18, p3, p4);
                } else {
                    p0.h0(var14, p0, var18, true, p3, p4);
                }
                continue;
            }
            return;
        }
        u var20 = new u();
        throw var20;
    }

    public static String u2(k p0, j p1, long p2) {
        long var1 = System.currentTimeMillis();
        boolean var2 = p1.isDirectory();
        if (var2) {
        } else {
        }
        o0 var3 = d0.c2(p1);
        String var4 = d0.f2(var3);
        String var5 = p1.v();
        boolean var6 = p0.C(p1);
        boolean var7 = d0.l2(p1);
        if (var6) {
            if (!var7) {
                if (var2) {
                    String var8 = h1.R(var4, "dirs");
                } else {
                    String var9 = h1.R(var4, "files");
                }
                j var10 = p0.A(var9);
                boolean var11 = var10.h();
                if (var11) { break; }
                boolean var12 = p0.k(var10, false);
                if (var12) {
                } else {
                    a.m("Could not create recycle bin taret parent!");
                    return null;
                    String var13 = p1.K();
                }
            }
        }
        StringBuilder var14 = new StringBuilder();
        var14.append(".$recycle_bin$_");
        var14.append(var1, r4);
        var14.append("_");
        var14.append(0);
        String var15 = var14.toString();
        String var16 = h1.R(var13, var15);
        j var17 = p0.A(var16);
        boolean var18 = var17.h();
        if (!var18) {
            StringBuilder var19 = new StringBuilder();
            var19.append("F");
            var19.append("_");
            var19.append(var1, r4);
            var19.append("_");
            var19.append(p2, d0.A);
            var19.append("_");
            var19.append(0);
            String var20 = var19.toString();
            String var21 = h1.R(var4, var20);
            j var22 = p0.A(var21);
            boolean var23 = var22.h();
            if (!var23) {
                d0.x2(p0, var22, var5, var16);
                p0.M(p1, var17, null, null);
                if (var2) {
                    if (!var6) {
                        d0.v2(p0, var4, var5, var16);
                    }
                }
                String var24 = var22.v();
                return var24;
                boolean var27 = e0.U(p1);
                if (var27) {
                    o0 var28 = p1.s0();
                    String var29 = var28.toString();
                } else {
                    j var30 = p0.A(var21);
                    String var31 = p1.v();
                    j var32 = p0.A(var31);
                    String var33 = var17.v();
                    j var34 = p0.A(var33);
                    String var35 = var17.v();
                    String var36 = h1.s(var35);
                    j var37 = p0.A(var36);
                    boolean var38 = var32.h();
                    Boolean var39 = Boolean.valueOf(var38);
                    boolean var40 = var34.h();
                    Boolean var41 = Boolean.valueOf(var40);
                    boolean var42 = var37.h();
                    Boolean var43 = Boolean.valueOf(var42);
                    boolean var44 = var30.h();
                    Boolean var45 = Boolean.valueOf(var44);
                    boolean var46 = d0.l2(p1);
                    Boolean var47 = Boolean.valueOf(var46);
                    continue;
                    continue;
                }
                if (0 != 0) {
                    boolean var48 = 0.booleanValue();
                    if (!var48) {
                        p0.Q(var22);
                    }
                }
                boolean var49 = d0.j2(p1);
                if (var49) {
                    e var50 = new e("Failed to move to recyclebin", var26);
                    throw var50;
                }
                b var51 = c.h();
                b var52 = var51.f();
                b var53 = var52.d("FAILED MOVE TO RECYCLE BIN AFTER WRITING INDEX FILE");
                b var54 = var53.l(var26);
                StringBuilder var55 = new StringBuilder();
                var55.append("from:");
                i var56 = p1.G();
                String var57 = var56.A();
                var55.append(var57);
                var55.append(",");
                o0 var58 = p1.s0();
                String var59 = var58.toString();
                var55.append(var59);
                var55.append(",to:");
                i var60 = var17.G();
                String var61 = var60.A();
                var55.append(var61);
                var55.append(",");
                o0 var62 = var17.s0();
                String var63 = var62.toString();
                var55.append(var63);
                var55.append(",base:");
                var55.append(var29);
                var55.append(",src:");
                var55.append(null);
                var55.append(",dst:");
                var55.append(null);
                var55.append(",index:");
                var55.append(null);
                var55.append(",parent:");
                var55.append(null);
                var55.append(",sdk:");
                var55.append(Build$VERSION.SDK_INT);
                var55.append(",ext:");
                String var64 = p1.r();
                var55.append(var64);
                var55.append(",limited:");
                var55.append(null);
                String var65 = var55.toString();
                b var66 = var54.g(var65);
                var66.h();
                j var67 = new j("Failed to move to recyclebin", var26);
                throw var67;
                j var69 = var67.A(null);
                b var70 = c.h();
                b var71 = var70.f();
                b var72 = var71.d("FAILED TO WRITE RECYCLEBIN INDEX");
                b var73 = var72.l(var68);
                StringBuilder var74 = new StringBuilder();
                var74.append(null);
                var74.append(", exists=");
                boolean var75 = var69.h();
                var74.append(var75);
                String var76 = var74.toString();
                b var77 = var73.g(var76);
                var77.h();
                throw var68;
            }
            continue;
        } else {
            continue;
        }
        throw var25;
    }

    public static void v2(k p0, String p1, String p2, String p3) {
        j var1 = p0.A(p1);
        List var2 = p0.f0(var1);
        if (var2 == null) {
        } else {
            Iterator var3 = var2.iterator();
            boolean var4 = var3.hasNext();
            if (var4) {
                Object var5 = var3.next();
                boolean var6 = var5.isDirectory();
                if (var6) { continue; }
                boolean var7 = d0.i2(var5);
                if (!var7) {
                    continue;
                }
                o0 var8 = var5.s0();
                d0$c var9 = d0.s2(var5, var8);
                if (var9.c != null) {
                    boolean var10 = h1.C(var9.c);
                    if (var10) {
                        boolean var11 = h1.J(p2, var9.c);
                        if (!var11) { break; }
                        String var12 = h1.o(p2, var9.c);
                        String var13 = h1.Q(p3, var12);
                        p0.Q(var5);
                        d0.x2(p0, var5, var9.b, var13);
                    } else {
                        b var15 = c.h();
                        b var16 = var15.f();
                        b var17 = var16.b("!! INVALID RECYCLED FILE PATH !!");
                        StringBuilder var18 = new StringBuilder();
                        var18.append("path : ");
                        var18.append(var9.c);
                        String var19 = var18.toString();
                        b var20 = var17.g(var19);
                        var20.h();
                        continue;
                    }
                }
                throw var14;
                var21.printStackTrace();
                continue;
            }
        }
        return;
        b var23 = c.h();
        b var24 = var23.d("CANT GET RECYCLE BIN INDEX DIR");
        String var25 = var22.getMessage();
        b var26 = var24.g(var25);
        var26.h();
        var22.printStackTrace();
        return;
    }

    public static void w2(k p0, e0 p1, i$f p2, c p3) {
        String var1 = p1.s1();
        j var2 = p0.A(var1);
        String var3 = p1.r1();
        j var4 = p0.A(var3);
        String var5 = p1.q1();
        j var6 = p0.A(var5);
        boolean var7 = var2.h();
        if (var7) {
            boolean var8 = var4.h();
            if (var8) {
                if (p2 != i$f.Y) { break; }
                j var9 = p0.X(var4, false);
            }
            if (p2 == i$f.Z) {
                continue;
            }
            boolean var10 = var4.isDirectory();
            boolean var11 = var2.isDirectory();
            if (var10 != var11) {
            } else {
            }
            f var12 = new f(false);
            throw var12;
            String var13 = var9.K();
            j var14 = p0.A(var13);
            boolean var15 = var14.h();
            if (!var15) {
                boolean var16 = p0.k(var14, true);
                if (var16) {
                } else {
                    a.m("Create parent failed");
                    return;
                }
            }
            boolean var17 = p1.isDirectory();
            if (var17) {
                d0.t2(p0, var2, var9, p3, null);
            } else {
                p0.h0(var2, p0, var9, true, p3, null);
            }
            p0.Q(var6);
            if (var17) {
                boolean var18 = p0.C(p1);
                if (!var18) {
                    o0 var19 = d0.c2(p1);
                    String var20 = d0.f2(var19);
                    String var21 = p1.s1();
                    String var22 = p1.r1();
                    d0.v2(p0, var20, var21, var22);
                }
            }
            return;
            throw var23;
        }
        p0.Q(var6);
        a.m("Recycled file does not exist");
        return;
    }

    private static void x2(k p0, j p1, String p2, String p3) {
        String var1 = y5.k("1\n", p2, "\n", p3);
        Charset var2 = Charset.forName("UTF-8");
        byte[] var3 = var1.getBytes(var2);
        k0 var4 = j0.e(var3);
        i var5 = p0.u();
        var5.K(p1, var4, "text/plain", r4, r5, null, false, 1, null, 0);
        return;
    }

    public InputStream B(String p0, String p1, String p2) {
        j var1 = this.A(p1);
        boolean var2 = d0.i2(var1);
        if (!var2) {
            InputStream var3 = super.B(p0, p1, p2);
            return var3;
        }
        e0 var4 = this.g2(var1);
        String var5 = var4.s1();
        String var6 = var4.r1();
        String var7 = h1.f(var6);
        String var8 = x.f(var7);
        if (var8 == null) {
        }
        InputStream var9 = this.h1(var5, var7, "application/octet-stream");
        return var9;
        InputStream var10 = b.n();
        return var10;
    }

    public List D(j p0, i$f p1) {
        boolean var1 = h1.F(p0);
        if (var1) {
            ArrayList var2 = new ArrayList();
            int var3 = this.t();
            if (var3 == 0) {
                this.r2(var2, o0.e);
                j var4 = j.G();
                boolean var5 = var4.t0();
                if (var5) {
                    this.r2(var2, o0.f);
                    return var2;
                    d.d("recyclebin sdcard root", var6);
                }
                return var2;
            }
            int var7 = this.t();
            o0 var8 = a.r(var7);
            this.r2(var2, var8);
            return var2;
        }
        List var9 = super.D(p0, p1);
        return var9;
    }

    public int E(String p0, String p1) {
        j var1 = this.A(p1);
        boolean var2 = d0.i2(var1);
        if (!var2) {
            int var3 = super.E(p0, p1);
            return var3;
        }
        e0 var4 = this.g2(var1);
        String var5 = var4.s1();
        String var6 = var4.r1();
        String var7 = h1.f(var6);
        String var8 = x.f(var7);
        if (var8 == null) {
        }
        int var9 = this.g1(p0, var5, "application/octet-stream");
        return var9;
        return -1;
    }

    public String F(j p0) {
        if (p0 == null) {
            return null;
        }
        boolean var1 = d0.k2(p0);
        if (var1) {
            String var2 = e0.c0(p0);
            return var2;
        }
        String var3 = e0.b0(p0);
        return var3;
    }

    public e0 g2(j p0) {
        boolean var1 = d0.i2(p0);
        if (var1) {
            e0 var2 = new e0(this, p0, null, true);
            return var2;
            throw var3;
        }
        a.m("invalid recycle bin index path");
        return null;
    }

    public e0 h2(String p0) {
        j var1 = this.A(p0);
        e0 var2 = this.g2(var1);
        return var2;
    }
}
