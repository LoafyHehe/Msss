// ByteLab JavaBackend — PRE-LOADED DISK STREAM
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
        HashSet var3 = new HashSet();
        d0.C = var3;
        Object var5 = new Object();
        d0.D = var5;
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
        if (var1 != null && var1 != 0) {
            // jump to target [offset 23]
        }
        d0.a2(o0.e);
        j var6 = j.G();
        boolean var7 = var6.t0();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 7]
        }
        d0.a2(o0.f);
        return;
        int var13 = o0.f.b();
        o0 var14 = a.r(var13);
        d0.a2(var14);
        return;
    }

    private static void a2(o0 p0) {
        long var1 = System.currentTimeMillis();
        k var2 = z.e(p0);
        String var3 = d0.f2(p0);
        j var4 = var2.A(var3);
        boolean var5 = var4.h();
        if (var5 != null && var5 != 0) {
            // jump to target [offset 4]
        }
        List var9 = var2.f0(var4);
        Iterator var10 = var9.iterator();
        boolean var11 = var10.hasNext();
        if (var11 == null || var11 == 0) {
            // jump to target [offset 75]
        }
        Object var15 = var10.next();
        String var16 = var15.s();
        boolean var17 = "dirs".equals(var16);
        if (var17 != null && var17 != 0) {
            // jump to target [offset 23]
        }
        boolean var21 = "files".equals(var16);
        if (var21 == null || var21 == 0) {
            // jump to target [offset 3]
        }
        boolean var25 = ".nomedia".equals(var16);
        if (var25 != null && var25 != 0) {
            // jump to target [offset -39]
        }
        var2.m(var15);
        boolean var30 = var15.isDirectory();
        if (var30 == null || var30 == 0) {
            // jump to target [offset 26]
        }
        List var34 = var2.f0(var15);
        Iterator var35 = var34.iterator();
        boolean var36 = var35.hasNext();
        if (var36 == null || var36 == 0) {
            // jump to target [offset -63]
        }
        Object var40 = var35.next();
        var2.m(var40);
        var2.m(var35);
        a var43 = a.T(p0);
        var43.A0();
        a var45 = a.d0();
        var45.A0();
        i var47 = p0.d();
        if (var47 != i.x0) {
            // jump to target [offset 48]
        }
        boolean var51 = var2.C(var4);
        if (var51 != null && var51 != 0) {
            // jump to target [offset 42]
        }
        boolean var55 = d0.C.contains(p0);
        if (var55 != null && var55 != 0) {
            // jump to target [offset 27]
        }
        String var59 = p0.e();
        d0$b var60 = new d0$b(var1, r2, p0, var59, 0);
        o var61 = var60.i(new Void[0]);
        boolean var62 = d0.C.add(p0);
        return;
        throw var60;
        i var65 = var60.d();
        if (var65 != i.w0) {
            // jump to target [offset 52]
        }
        boolean var69 = t.A();
        if (var69 == null || var69 == 0) {
            // jump to target [offset 46]
        }
        boolean var73 = d0.C.contains(var60);
        if (var73 != null && var73 != 0) {
            // jump to target [offset 31]
        }
        String var77 = var60.e();
        String var78 = h1.Q(var77, "/Android/obb");
        d0$b var79 = new d0$b(var1, r2, var60, var78, 0);
        o var80 = var79.i(new Void[0]);
        boolean var81 = d0.C.add(var60);
        return;
        throw d0.C;
        return;
        d0.C.printStackTrace();
        return;
    }

    public static void b2(o0 p0, boolean p1) {
        String var1 = d0.f2(p0);
        k var2 = z.e(p0);
        j var3 = var2.A(var1);
        boolean var4 = var3.h();
        if (var4 != null && var4 != 0) {
            // jump to target [offset 107]
        }
        boolean var8 = var2.k(var3, 0);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 95]
        }
        if (p1 == null || p1 == 0) {
            // jump to target [offset 122]
        }
        b var15 = a.d("CREATE RECYCLE BIN FOLDER");
        StringBuilder var16 = g.k(var1, ",writable:");
        j var17 = j.G();
        boolean var18 = var17.k0(p0);
        StringBuilder var19 = var16.append(var18);
        StringBuilder var20 = var16.append(",useDocumentFile:");
        boolean var21 = var3.Z();
        StringBuilder var22 = var16.append(var21);
        StringBuilder var23 = var16.append(",loc:");
        i var24 = var3.G();
        String var25 = var24.A();
        StringBuilder var26 = var16.append(var25);
        StringBuilder var27 = var16.append(",location:");
        String var28 = p0.toString();
        StringBuilder var29 = var16.append(var28);
        StringBuilder var30 = var16.append(",baseloc:");
        o0 var31 = var3.s0();
        String var32 = var31.toString();
        StringBuilder var33 = var16.append(var32);
        String var34 = var16.toString();
        b var35 = var15.g(var34);
        var35.h();
        a.m("Could not create Recycle Bin folder!");
        return;
        if (var15 == null || var15 == 0) {
            // jump to target [offset 23]
        }
        b var42 = c.h();
        b var43 = var42.f();
        b var44 = var43.c("CREATE RECYCLE BIN REPORT DIR EXIST");
        b var45 = var44.g(var1);
        var45.h();
        String var47 = h1.R(var1, ".nomedia");
        j var48 = var2.A(var47);
        boolean var49 = var48.h();
        if (var49 != null && var49 != 0) {
            // jump to target [offset 5]
        }
        boolean var53 = var2.O(var48);
        String var54 = h1.R(var1, "dirs");
        j var55 = var2.A(var54);
        boolean var56 = var55.h();
        if (var56 != null && var56 != 0) {
            // jump to target [offset 5]
        }
        boolean var60 = var2.k(var55, 0);
        String var61 = h1.R(var1, "files");
        j var62 = var2.A(var61);
        boolean var63 = var62.h();
        if (var63 != null && var63 != 0) {
            // jump to target [offset 5]
        }
        boolean var67 = var2.k(var62, 0);
        return;
    }

    private static o0 c2(t p0) {
        o0 var1 = p0.s0();
        i var2 = var1.d();
        int var3 = var2.ordinal();
        if (d0$a.a[var3] == 1) {
            // jump to target [offset 72]
        }
        if (d0$a.a[var3] != 2) {
            // jump to target [offset 3]
        }
        b var10 = c.h();
        b var11 = var10.f();
        b var12 = var11.b("Invalid Recycle Bin Base location");
        b var13 = var12.j();
        StringBuilder var14 = new StringBuilder("loc:");
        o0 var15 = p0.I();
        String var16 = var15.toString();
        StringBuilder var17 = var14.append(var16);
        StringBuilder var18 = var14.append(",base:");
        String var19 = var1.toString();
        StringBuilder var20 = var14.append(var19);
        String var21 = var14.toString();
        b var22 = var13.g(var21);
        var22.h();
        a.m("Invalid base location");
        return 0;
        return var1;
    }

    public static long d2(k p0, j p1, Map p2) {
        boolean var1 = p1.isDirectory();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 32]
        }
        if (p2 == null || p2 == 0) {
            // jump to target [offset 25]
        }
        String var8 = p1.H();
        boolean var9 = p2.containsKey(var8);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 15]
        }
        String var13 = p1.H();
        Object var14 = p2.get(var13);
        return var14.c;
        long var16 = d0.e2(var14.c, p1);
        return var16;
        long var18 = p1.i();
        return var18;
    }

    private static long e2(k p0, j p1) {
        Stack var1 = new Stack();
        Object var2 = var1.push(p1);
        boolean var3 = var1.isEmpty();
        if (var3 != null && var3 != 0) {
            // jump to target [offset 50]
        }
        Object var7 = var1.pop();
        boolean var8 = var7.isDirectory();
        if (var8 == null || var8 == 0) {
            // jump to target [offset 31]
        }
        List var12 = p0.f0(var7);
        Iterator var13 = var12.iterator();
        boolean var14 = var13.hasNext();
        if (var14 == null || var14 == 0) {
            // jump to target [offset -30]
        }
        Object var18 = var13.next();
        Object var19 = var1.push(var18);
        var13.printStackTrace();
        long var21 = var13.i();
        return var21;
    }

    public static String f2(o0 p0) {
        String var1 = p0.e();
        boolean var2 = h1.C(var1);
        if (var2 != null && var2 != 0) {
            // jump to target [offset 35]
        }
        b var6 = c.h();
        b var7 = var6.f();
        StringBuilder var8 = new StringBuilder("Not normalized root path in recycle bin :");
        String var9 = p0.e();
        StringBuilder var10 = var8.append(var9);
        String var11 = var8.toString();
        b var12 = var7.b(var11);
        var12.h();
        String var14 = p0.e();
        String var15 = h1.R(var14, ".$recycle_bin$");
        return var15;
    }

    private static boolean i2(j p0) {
        boolean var1 = p0.isDirectory();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        String var6 = p0.s();
        String[] var7 = var6.split("_");
        if ("_" >= 4) {
            // jump to target [offset 3]
        }
        return 0;
        int var12 = var7[0].length();
        if (var12 == 1) {
            // jump to target [offset 3]
        }
        return 0;
        Long var17 = Long.valueOf(var7[1]);
        Long var18 = Long.valueOf(var7[2]);
        return 1;
        return 0;
    }

    public static boolean j2(j p0) {
        boolean var1 = t.q();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var6 = e0.U(p0);
        if (var6 != null && var6 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        i var11 = p0.G();
        boolean var12 = i.e0(var11);
        if (var12 != null && var12 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        String var17 = p0.t0();
        boolean var18 = t.P0(var17);
        return var18;
    }

    public static boolean k2(j p0) {
        if ((p0 instanceof e0) == null || (p0 instanceof e0) == 0) {
            // jump to target [offset 12]
        }
        boolean var4 = p0.t1();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public static boolean l2(j p0) {
        boolean var1 = t.A();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 10]
        }
        boolean var5 = s.m1(p0);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public static boolean m2(j p0) {
        boolean var1 = t.A();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 9]
        }
        boolean var5 = s.m1(p0);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        boolean var10 = t.K();
        if (var10 == null || var10 == 0) {
            // jump to target [offset 9]
        }
        boolean var14 = s.l1(p0);
        if (var14 == null || var14 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public static boolean n2(j p0) {
        boolean var1 = e0.U(p0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        String var6 = 0.N();
        boolean var7 = d0.p2(var6);
        if (var7 == null || var7 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        String var12 = 1.s();
        boolean var13 = d0.o2(var12);
        return var13;
    }

    public static boolean o2(String p0) {
        boolean var1 = p0.startsWith(".$recycle_bin$");
        return var1;
    }

    public static boolean p2(String p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 12]
        }
        boolean var4 = h1.I("/.$recycle_bin$", p0);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    private boolean q2(j p0) {
        boolean var1 = d0.n2(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        String var6 = p0.v();
        boolean var7 = var6.contains(".$recycle_bin$");
        if (var7 == null || var7 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    private void r2(List p0, o0 p1) {
        String var1 = d0.f2(p1);
        j var2 = this.O0(var1, p1);
        boolean var3 = var2.h();
        if (var3 != null && var3 != 0) {
            // jump to target [offset 4]
        }
        List var7 = super.D(var2, i$f.q);
        if (0 != null && 0 != 0) {
            // jump to target [offset 4]
        }
        long var11 = System.currentTimeMillis();
        Iterator var12 = 0.iterator();
        boolean var13 = var12.hasNext();
        if (var13 == null || var13 == 0) {
            // jump to target [offset 611]
        }
        Object var17 = var12.next();
        boolean var18 = var17.isDirectory();
        if (var18 != null && var18 != 0) {
            // jump to target [offset -16]
        }
        boolean var22 = d0.i2(var17);
        if (var22 != null && var22 != 0) {
            // jump to target [offset 3]
        }
        e0 var26 = new e0(this, var17, p1, 1);
        String var27 = var26.s1();
        if (var27 != null && var27 != 0) {
            // jump to target [offset 185]
        }
        long var31 = var17.j();
        if (r11 >= 0) {
            // jump to target [offset 92]
        }
        b var35 = c.h();
        b var36 = var35.f();
        b var37 = var36.c("RECYCLED FILE PATH == null 1-1");
        StringBuilder var38 = new StringBuilder();
        StringBuilder var39 = var38.append("location:");
        String var40 = p1.toString();
        StringBuilder var41 = var38.append(var40);
        StringBuilder var42 = var38.append(",size:");
        long var43 = var17.i();
        StringBuilder var44 = var38.append(var43, r10);
        StringBuilder var45 = var38.append(",exists:");
        boolean var46 = var17.h();
        StringBuilder var47 = var38.append(var46);
        StringBuilder var48 = var38.append(",");
        long var49 = var17.j();
        StringBuilder var50 = var38.append(var49, r10);
        String var51 = var38.toString();
        b var52 = var37.g(var51);
        var52.h();
        this.Q(var17);
        b var55 = c.h();
        b var56 = var55.f();
        b var57 = var56.c("RECYCLED FILE PATH == null 1-2");
        StringBuilder var58 = new StringBuilder();
        StringBuilder var59 = var58.append("location:");
        String var60 = p1.toString();
        StringBuilder var61 = var58.append(var60);
        StringBuilder var62 = var58.append(",size:");
        long var63 = var17.i();
        StringBuilder var64 = var58.append(var63, r10);
        StringBuilder var65 = var58.append(",exists:");
        boolean var66 = var17.h();
        StringBuilder var67 = var58.append(var66);
        StringBuilder var68 = var58.append(",");
        long var69 = var17.j();
        StringBuilder var70 = var58.append(var69, r10);
        String var71 = var58.toString();
        b var72 = var57.g(var71);
        var72.h();
        String var74 = var72.s1();
        o0 var75 = var72.s0();
        j var76 = this.O0(var74, var75);
        boolean var77 = this.q2(var76);
        if (var77 != null && var77 != 0) {
            // jump to target [offset 58]
        }
        b var81 = c.h();
        b var82 = var81.f();
        b var83 = var82.b("INVALID RECYCLED FILE");
        StringBuilder var84 = new StringBuilder();
        StringBuilder var85 = var84.append("location:");
        String var86 = p1.toString();
        StringBuilder var87 = var84.append(var86);
        StringBuilder var88 = var84.append(",");
        String var89 = var76.v();
        StringBuilder var90 = var84.append(var89);
        String var91 = var84.toString();
        b var92 = var83.g(var91);
        var92.h();
        boolean var94 = var91.h();
        if (var94 == null || var94 == 0) {
            // jump to target [offset 7]
        }
        boolean var98 = p0.add(var92);
        long var99 = var92.j();
        if (r11 >= 0) {
            // jump to target [offset 49]
        }
        b var103 = c.h();
        b var104 = var103.f();
        b var105 = var104.c("RECYCLED FILE DELETED");
        StringBuilder var106 = new StringBuilder();
        StringBuilder var107 = var106.append("location:");
        String var108 = p1.toString();
        StringBuilder var109 = var106.append(var108);
        String var110 = var106.toString();
        b var111 = var105.g(var110);
        var111.h();
        this.Q(var17);
        b var114 = c.h();
        b var115 = var114.f();
        b var116 = var115.c("RECYCLED FILE SKIPPED");
        StringBuilder var117 = new StringBuilder();
        StringBuilder var118 = var117.append("location:");
        String var119 = p1.toString();
        StringBuilder var120 = var117.append(var119);
        // ... (99 additional opcodes)
    }

    public static d0$c s2(j p0, o0 p1) {
        k var1 = z.e(p1);
        InputStream var2 = var1.H(p0, 0L, r5);
        InputStreamReader var3 = new InputStreamReader(var2);
        BufferedReader var4 = new BufferedReader(var3);
        String var5 = var4.readLine();
        String var6 = var4.readLine();
        String var7 = var4.readLine();
        if (var5 != null && var5 != 0) {
            // jump to target [offset 33]
        }
        if (var7 == null || var7 == 0) {
            // jump to target [offset 31]
        }
        var4.close();
        InputStream var15 = var1.H(p0, 0L, r5);
        InputStreamReader var16 = new InputStreamReader(var15);
        BufferedReader var17 = new BufferedReader(var16);
        String var18 = var17.readLine();
        String var19 = var17.readLine();
        String var20 = var17.readLine();
        if (var20 == null || var20 == 0) {
            // jump to target [offset 4]
        }
        if (var18 != null && var18 != 0) {
            // jump to target [offset 177]
        }
        long var27 = System.currentTimeMillis();
        long var28 = p0.j();
        if (var15 >= 0) {
            // jump to target [offset 8]
        }
        if (var15 < 0) {
            // jump to target [offset 4]
        }
        if (p1 == null || p1 == 0) {
            // jump to target [offset 78]
        }
        b var38 = c.h();
        b var39 = var38.f();
        b var40 = var39.d("LOAD RECYCLE INDEX");
        b var41 = var40.j();
        StringBuilder var42 = new StringBuilder("exists:");
        boolean var43 = p0.h();
        StringBuilder var44 = var42.append(var43);
        StringBuilder var45 = var42.append("just mod :");
        StringBuilder var46 = var42.append(0);
        StringBuilder var47 = var42.append(",1:");
        StringBuilder var48 = var42.append(var18);
        StringBuilder var49 = var42.append(",2:");
        StringBuilder var50 = var42.append(var19);
        StringBuilder var51 = var42.append(",3:");
        StringBuilder var52 = var42.append(var20);
        StringBuilder var53 = var42.append(",base:");
        String var54 = p1.toString();
        StringBuilder var55 = var42.append(var54);
        String var56 = var42.toString();
        b var57 = var41.g(var56);
        var57.h();
        b var59 = c.h();
        b var60 = var59.f();
        b var61 = var60.d(var41);
        b var62 = var61.j();
        StringBuilder var63 = new StringBuilder("exists:");
        boolean var64 = var57.h();
        StringBuilder var65 = var63.append(var64);
        StringBuilder var66 = var63.append("just mod :");
        StringBuilder var67 = var63.append(0);
        StringBuilder var68 = var63.append(",1:");
        StringBuilder var69 = var63.append(var18);
        StringBuilder var70 = var63.append(",2:");
        StringBuilder var71 = var63.append(var19);
        StringBuilder var72 = var63.append(",3:");
        StringBuilder var73 = var63.append(var20);
        String var74 = var63.toString();
        b var75 = var62.g(var74);
        var75.h();
        d0$c var77 = new d0$c(var18, var19, var20);
        var17.close();
        return var77;
        j var80 = new j(var77);
        throw var80;
        if (var17 == null || var17 == 0) {
            // jump to target [offset 5]
        }
        var17.close();
        throw var77;
    }

    private static void t2(k p0, j p1, j p2, c p3, i p4) {
        boolean var1 = p1.isDirectory();
        b.c(var1);
        boolean var3 = p2.h();
        if (var3 != null && var3 != 0) {
            // jump to target [offset 49]
        }
        boolean var7 = p0.C(p1);
        if (var7 != null && var7 != 0) {
            // jump to target [offset 39]
        }
        String var11 = p1.K();
        String var12 = p2.K();
        boolean var13 = var11.equals(var12);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 3]
        }
        boolean var17 = p0.k(p2, 1);
        if (var17 == null || var17 == 0) {
            // jump to target [offset 11]
        }
        String var21 = p2.v();
        j var22 = p0.A(var21);
        a.m("Create folder failed in move directory");
        return;
        "Create folder failed in move directory".M(p1, var22, p3, p4);
        return;
        boolean var27 = var22.isDirectory();
        if (var27 == null || var27 == 0) {
            // jump to target [offset 65]
        }
        List var31 = "Create folder failed in move directory".f0(p1);
        Iterator var32 = var31.iterator();
        boolean var33 = var32.hasNext();
        if (var33 == null || var33 == 0) {
            // jump to target [offset 50]
        }
        Object var37 = var32.next();
        String var38 = var22.v();
        String var39 = var37.s();
        String var40 = h1.R(var38, var39);
        j var41 = "Create folder failed in move directory".A(var40);
        boolean var42 = var37.isDirectory();
        if (var42 == null || var42 == 0) {
            // jump to target [offset 9]
        }
        d0.t2("Create folder failed in move directory", var37, var41, p3, p4);
        "Create folder failed in move directory".h0(var37, "Create folder failed in move directory", var41, 1, p3, p4);
        return;
        u var49 = new u();
        throw var49;
    }

    public static String u2(k p0, j p1, long p2) {
        long var1 = System.currentTimeMillis();
        boolean var2 = p1.isDirectory();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 5]
        }
        o0 var6 = d0.c2(p1);
        String var7 = d0.f2(var6);
        String var8 = p1.v();
        boolean var9 = p0.C(p1);
        boolean var10 = d0.l2(p1);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 42]
        }
        if (var10 != null && var10 != 0) {
            // jump to target [offset 40]
        }
        if (var2 == null || var2 == 0) {
            // jump to target [offset 9]
        }
        String var20 = h1.R(var7, "dirs");
        String var21 = h1.R(var7, "files");
        j var22 = p0.A(var21);
        boolean var23 = var22.h();
        if (var23 != null && var23 != 0) {
            // jump to target [offset 19]
        }
        boolean var27 = p0.k(var22, 0);
        if (var27 == null || var27 == 0) {
            // jump to target [offset 3]
        }
        a.m("Could not create recycle bin taret parent!");
        return 0;
        String var33 = p1.K();
        StringBuilder var34 = new StringBuilder();
        StringBuilder var35 = var34.append(".$recycle_bin$_");
        StringBuilder var36 = var34.append(var1, r4);
        StringBuilder var37 = var34.append("_");
        StringBuilder var38 = var34.append(0);
        String var39 = var34.toString();
        String var40 = h1.R(var33, var39);
        j var41 = p0.A(var40);
        boolean var42 = var41.h();
        if (var42 != null && var42 != 0) {
            // jump to target [offset 467]
        }
        StringBuilder var46 = new StringBuilder();
        StringBuilder var47 = var46.append("F");
        StringBuilder var48 = var46.append("_");
        StringBuilder var49 = var46.append(var1, r4);
        StringBuilder var50 = var46.append("_");
        StringBuilder var51 = var46.append(p2, d0.A);
        StringBuilder var52 = var46.append("_");
        StringBuilder var53 = var46.append(0);
        String var54 = var46.toString();
        String var55 = h1.R(var7, var54);
        j var56 = p0.A(var55);
        boolean var57 = var56.h();
        if (var57 != null && var57 != 0) {
            // jump to target [offset 398]
        }
        d0.x2(p0, var56, var8, var40);
        p0.M(p1, var41, 0, 0);
        if ("Could not create recycle bin taret parent!" == null || "Could not create recycle bin taret parent!" == 0) {
            // jump to target [offset 7]
        }
        if (var9 != null && var9 != 0) {
            // jump to target [offset 5]
        }
        d0.v2(p0, var7, var8, var40);
        String var70 = var56.v();
        return var70;
        boolean var72 = e0.U(p1);
        if (var72 == null || var72 == 0) {
            // jump to target [offset 20]
        }
        o0 var76 = p1.s0();
        String var77 = var76.toString();
        j var78 = p0.A(var55);
        String var79 = p1.v();
        j var80 = p0.A(var79);
        String var81 = var41.v();
        j var82 = p0.A(var81);
        String var83 = var41.v();
        String var84 = h1.s(var83);
        j var85 = p0.A(var84);
        boolean var86 = var80.h();
        Boolean var87 = Boolean.valueOf(var86);
        boolean var88 = var82.h();
        Boolean var89 = Boolean.valueOf(var88);
        boolean var90 = var85.h();
        Boolean var91 = Boolean.valueOf(var90);
        boolean var92 = var78.h();
        Boolean var93 = Boolean.valueOf(var92);
        boolean var94 = d0.l2(p1);
        Boolean var95 = Boolean.valueOf(var94);
        if (0 == null || 0 == 0) {
            // jump to target [offset 11]
        }
        boolean var99 = 0.booleanValue();
        if (var99 != null && var99 != 0) {
            // jump to target [offset 5]
        }
        p0.Q(var78);
        boolean var104 = d0.j2(p1);
        if (var104 == null || var104 == 0) {
            // jump to target [offset 10]
        }
        e var108 = new e("Failed to move to recyclebin", var70);
        throw var108;
        b var110 = c.h();
        b var111 = var110.f();
        b var112 = var111.d("FAILED MOVE TO RECYCLE BIN AFTER WRITING INDEX FILE");
        b var113 = var112.l(var70);
        StringBuilder var114 = new StringBuilder();
        StringBuilder var115 = var114.append("from:");
        i var116 = "Failed to move to recyclebin".G();
        String var117 = var116.A();
        StringBuilder var118 = var114.append(var117);
        StringBuilder var119 = var114.append(",");
        o0 var120 = "Failed to move to recyclebin".s0();
        // ... (98 additional opcodes)
    }

    public static void v2(k p0, String p1, String p2, String p3) {
        j var1 = p0.A(p1);
        List var2 = p0.f0(var1);
        if (var2 != null && var2 != 0) {
            // jump to target [offset 4]
        }
        Iterator var6 = var2.iterator();
        boolean var7 = var6.hasNext();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 122]
        }
        Object var11 = var6.next();
        boolean var12 = var11.isDirectory();
        if (var12 != null && var12 != 0) {
            // jump to target [offset -18]
        }
        boolean var16 = d0.i2(var11);
        if (var16 != null && var16 != 0) {
            // jump to target [offset 3]
        }
        o0 var20 = var11.s0();
        d0$c var21 = d0.s2(var11, var20);
        if (var21.c == null || var21.c == 0) {
            // jump to target [offset 77]
        }
        boolean var25 = h1.C(var21.c);
        if (var25 == null || var25 == 0) {
            // jump to target [offset 31]
        }
        boolean var29 = h1.J(p2, var21.c);
        if (var29 == null || var29 == 0) {
            // jump to target [offset 63]
        }
        String var33 = h1.o(p2, var21.c);
        String var34 = h1.Q(p3, var33);
        p0.Q(var11);
        d0.x2(p0, var11, var21.b, var34);
        b var37 = c.h();
        b var38 = var37.f();
        b var39 = var38.b("!! INVALID RECYCLED FILE PATH !!");
        StringBuilder var40 = new StringBuilder();
        StringBuilder var41 = var40.append("path : ");
        StringBuilder var42 = var40.append(var21.b.c);
        String var43 = var40.toString();
        b var44 = var39.g(var43);
        var44.h();
        throw var44;
        var44.printStackTrace();
        return;
        b var49 = c.h();
        b var50 = var49.d("CANT GET RECYCLE BIN INDEX DIR");
        String var51 = p0.getMessage();
        b var52 = var50.g(var51);
        var52.h();
        p0.printStackTrace();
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
        if (var7 == null || var7 == 0) {
            // jump to target [offset 129]
        }
        boolean var11 = var4.h();
        if (var11 == null || var11 == 0) {
            // jump to target [offset 11]
        }
        if (p2 != i$f.Y) {
            // jump to target [offset 8]
        }
        j var18 = p0.X(var4, 0);
        if (p2 != i$f.Z) {
            // jump to target [offset 3]
        }
        boolean var22 = var18.isDirectory();
        boolean var23 = var2.isDirectory();
        if (var22 == var23) {
            // jump to target [offset 3]
        }
        f var27 = new f(0);
        throw var27;
        String var29 = var18.K();
        j var30 = var27.A(var29);
        boolean var31 = var30.h();
        if (var31 != null && var31 != 0) {
            // jump to target [offset 15]
        }
        boolean var35 = var27.k(var30, 0);
        if (var35 == null || var35 == 0) {
            // jump to target [offset 3]
        }
        a.m("Create parent failed");
        return;
        boolean var41 = var22.isDirectory();
        if (var41 == null || var41 == 0) {
            // jump to target [offset 8]
        }
        d0.t2("Create parent failed", var2, var18, p3, 0);
        "Create parent failed".h0(var2, "Create parent failed", var18, 1, p3, 0);
        "Create parent failed".Q(var6);
        if (var41 == null || var41 == 0) {
            // jump to target [offset 27]
        }
        boolean var51 = "Create parent failed".C(var22);
        if (var51 != null && var51 != 0) {
            // jump to target [offset 21]
        }
        o0 var55 = d0.c2(var22);
        String var56 = d0.f2(var55);
        String var57 = var22.s1();
        String var58 = var22.r1();
        d0.v2("Create parent failed", var56, var57, var58);
        return;
        throw 0;
        var56.Q(var6);
        a.m("Recycled file does not exist");
        return;
    }

    private static void x2(k p0, j p1, String p2, String p3) {
        String var1 = y5.k("1\n", p2, "\n", p3);
        Charset var2 = Charset.forName("UTF-8");
        byte[] var3 = var1.getBytes(var2);
        k0 var4 = j0.e(var3);
        i var5 = p0.u();
        var5.K(p1, var4, "text/plain", r4, r5, 0, 0, 1, 0, 0);
        return;
    }

    public InputStream B(String p0, String p1, String p2) {
        j var1 = this.A(p1);
        boolean var2 = d0.i2(var1);
        if (var2 != null && var2 != 0) {
            // jump to target [offset 7]
        }
        InputStream var6 = super.B(p0, p1, p2);
        return var6;
        e0 var8 = this.g2(var1);
        String var9 = var8.s1();
        String var10 = var8.r1();
        String var11 = h1.f(var10);
        String var12 = x.f(var11);
        if (var12 != null && var12 != 0) {
            // jump to target [offset 4]
        }
        InputStream var16 = this.h1(var9, var11, "application/octet-stream");
        return var16;
        InputStream var18 = b.n();
        return var18;
    }

    public List D(j p0, i$f p1) {
        boolean var1 = h1.F(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 53]
        }
        ArrayList var5 = new ArrayList();
        int var6 = this.t();
        if (var6 != null && var6 != 0) {
            // jump to target [offset 30]
        }
        this.r2(var5, o0.e);
        j var11 = j.G();
        boolean var12 = var11.t0();
        if (var12 == null || var12 == 0) {
            // jump to target [offset 14]
        }
        this.r2(var5, o0.f);
        return var5;
        d.d("recyclebin sdcard root", o0.f);
        return var5;
        int var20 = this.t();
        o0 var21 = a.r(var20);
        this.r2(var5, var21);
        return var5;
        List var24 = super.D(var5, var21);
        return var24;
    }

    public int E(String p0, String p1) {
        j var1 = this.A(p1);
        boolean var2 = d0.i2(var1);
        if (var2 != null && var2 != 0) {
            // jump to target [offset 7]
        }
        int var6 = super.E(p0, p1);
        return var6;
        e0 var8 = this.g2(var1);
        String var9 = var8.s1();
        String var10 = var8.r1();
        String var11 = h1.f(var10);
        String var12 = x.f(var11);
        if (var12 != null && var12 != 0) {
            // jump to target [offset 4]
        }
        int var16 = this.g1(var6, var9, "application/octet-stream");
        return var16;
        return -1;
    }

    public String F(j p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        boolean var5 = d0.k2(0);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 7]
        }
        String var9 = e0.c0(0);
        return var9;
        String var11 = e0.b0(var9);
        return var11;
    }

    public e0 g2(j p0) {
        boolean var1 = d0.i2(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 18]
        }
        e0 var5 = new e0(this, p0, 0, 1);
        return var5;
        throw p0;
        a.m("invalid recycle bin index path");
        return 0;
    }

    public e0 h2(String p0) {
        j var1 = this.A(p0);
        e0 var2 = this.g2(var1);
        return var2;
    }
}
