// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.file.k (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.Fragment;
import ax.c7.h;
import ax.c7.i;
import ax.h7.a;
import ax.l6.i;
import ax.q7.c;
import ax.x6.a0;
import ax.x6.k0;
import ax.x6.o0;
import ax.x6.s1;
import java.io.File;
import java.io.InputStream;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.logging.Logger;

public class k implements c {

    private static final Logger m;
    i a;
    final AtomicInteger b;
    final String c;
    final Context d;
    String e;
    String f;
    String g;
    String h;
    String i;
    String j;
    String k;
    String l;

    static {
        Logger var1 = Logger.getLogger("FileManager.FileOperator");
        k.m = var1;
        return;
    }

    public k(Context p0, i p1) {
        super();
        AtomicInteger var2 = new AtomicInteger(0);
        this.b = var2;
        this.e = "";
        this.f = "";
        this.g = "";
        this.h = "";
        this.i = "";
        this.j = "";
        this.k = "";
        this.l = "";
        this.d = p0;
        this.a = p1;
        String var14 = p0.getString(2131951800);
        this.c = " - Copy";
        return;
    }

    private boolean a0() {
        o0 var1 = this.T();
        boolean var2 = a.r0(var1);
        return var2;
    }

    private boolean b0(j p0) {
        o0 var1 = p0.I();
        boolean var2 = a.r0(var1);
        return var2;
    }

    public static void c(k p0) {
        p0.l0();
        return;
    }

    private void d(k p0, j p1, j p2) {
        String var1 = p1.v();
        j var2 = e0.q(p0, p1);
        long var3 = p1.i();
        if (r7 != null && r7 != 0) {
            // jump to target [offset 8]
        }
        p0.Q(p1);
        boolean var8 = var2.h();
        if (var8 == null || var8 == 0) {
            // jump to target [offset 13]
        }
        p0.Q(var2);
        String var13 = var2.v();
        j var14 = p0.A(var13);
        p0.M(p1, var14, 0, 0);
        p1.printStackTrace();
        j var17 = p0.A(var1);
        boolean var18 = var17.h();
        if (var18 == null || var18 == 0) {
            // jump to target [offset 176]
        }
        b var22 = c.q("MoveTempToDst 1");
        i var23 = var17.G();
        String var24 = var23.A();
        b var25 = var22.g(var24);
        var25.h();
        p0.Q(var17);
        j var28 = p0.A(var1);
        boolean var29 = var28.h();
        if (var29 == null || var29 == 0) {
            // jump to target [offset 138]
        }
        i var33 = var28.G();
        if (var33 != i.x0) {
            // jump to target [offset 77]
        }
        boolean var37 = t.Z1();
        if (var37 == null || var37 == 0) {
            // jump to target [offset 71]
        }
        Uri var41 = var28.E0();
        b var42 = c.q("MoveTempToDst 2-1");
        StringBuilder var43 = new StringBuilder();
        i var44 = var28.G();
        String var45 = var44.A();
        StringBuilder var46 = var43.append(var45);
        StringBuilder var47 = var43.append(":");
        StringBuilder var48 = var43.append(var1);
        StringBuilder var49 = var43.append(":");
        long var50 = var28.i();
        StringBuilder var51 = var43.append(var50, var28);
        StringBuilder var52 = var43.append(":");
        StringBuilder var53 = var43.append(0);
        StringBuilder var54 = var43.append(":");
        StringBuilder var55 = var43.append(var41);
        String var56 = var43.toString();
        b var57 = var42.g(var56);
        var57.h();
        b var59 = c.q("MoveTempToDst 2-2");
        StringBuilder var60 = new StringBuilder();
        i var61 = var28.G();
        String var62 = var61.A();
        StringBuilder var63 = var60.append(var62);
        StringBuilder var64 = var60.append(":");
        StringBuilder var65 = var60.append(var50);
        StringBuilder var66 = var60.append(":");
        StringBuilder var67 = var60.append(var56);
        String var68 = var60.toString();
        b var69 = var59.g(var68);
        var69.h();
        a.m("Could not delete and overwrite");
        return;
        "Could not delete and overwrite".M(var60, var62, var41, var41);
        return;
    }

    private void l(k p0, j p1, j p2) {
        String var1 = p1.v();
        p0.Q(p1);
        j var3 = p0.A(var1);
        boolean var4 = var3.h();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 176]
        }
        b var8 = c.q("MoveTempToDst 1");
        i var9 = var3.G();
        String var10 = var9.A();
        b var11 = var8.g(var10);
        var11.h();
        p0.Q(var3);
        j var14 = p0.A(var1);
        boolean var15 = var14.h();
        if (var15 == null || var15 == 0) {
            // jump to target [offset 138]
        }
        i var19 = var14.G();
        if (var19 != i.x0) {
            // jump to target [offset 77]
        }
        boolean var23 = t.Z1();
        if (var23 == null || var23 == 0) {
            // jump to target [offset 71]
        }
        Uri var27 = var14.E0();
        b var28 = c.q("MoveTempToDst 2-1");
        StringBuilder var29 = new StringBuilder();
        i var30 = var14.G();
        String var31 = var30.A();
        StringBuilder var32 = var29.append(var31);
        StringBuilder var33 = var29.append(":");
        StringBuilder var34 = var29.append(var1);
        StringBuilder var35 = var29.append(":");
        long var36 = var14.i();
        StringBuilder var37 = var29.append(var36, var14);
        StringBuilder var38 = var29.append(":");
        StringBuilder var39 = var29.append(0);
        StringBuilder var40 = var29.append(":");
        StringBuilder var41 = var29.append(var27);
        String var42 = var29.toString();
        b var43 = var28.g(var42);
        var43.h();
        b var45 = c.q("MoveTempToDst 2-2");
        StringBuilder var46 = new StringBuilder();
        i var47 = var14.G();
        String var48 = var47.A();
        StringBuilder var49 = var46.append(var48);
        StringBuilder var50 = var46.append(":");
        StringBuilder var51 = var46.append(var36);
        StringBuilder var52 = var46.append(":");
        StringBuilder var53 = var46.append(var42);
        String var54 = var46.toString();
        b var55 = var45.g(var54);
        var55.h();
        a.m("Could not delete and overwrite");
        return;
        "Could not delete and overwrite".M(var46, var48, var27, var27);
        return;
    }

    private void l0() {
        int var1 = this.b.get();
        if (var1 <= 0) {
            // jump to target [offset 34]
        }
        int var5 = this.b.getAndDecrement();
        int var6 = this.b.get();
        if (var6 != null && var6 != 0) {
            // jump to target [offset 21]
        }
        this.a.b();
        b var11 = b.k();
        o0 var12 = this.T();
        var11.d(var12);
        return;
        throw var11;
    }

    public j A(String p0) {
        boolean var1 = h1.C(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 9]
        }
        j var5 = this.a.A(p0);
        return var5;
        b var7 = c.h();
        b var8 = var7.f();
        b var9 = var8.b("GFI!!!");
        b var10 = var9.j();
        StringBuilder var11 = new StringBuilder();
        i var12 = this.S();
        String var13 = var12.A();
        StringBuilder var14 = var11.append(var13);
        StringBuilder var15 = var11.append(":");
        StringBuilder var16 = var11.append(var5);
        String var17 = var11.toString();
        b var18 = var10.g(var17);
        var18.h();
        a.m("Not normalzied path in getFileInfo param");
        return 0;
    }

    public InputStream B(String p0, String p1, String p2) {
        InputStream var1 = this.a.B(p0, p1, p2);
        return var1;
    }

    public boolean C(j p0) {
        boolean var1 = this.a.C(p0);
        return var1;
    }

    public List D(j p0, i$f p1) {
        boolean var1 = p0.isDirectory();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 22]
        }
        List var5 = this.a.D(p0, p1);
        boolean var6 = this.u0(p0);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 9]
        }
        b var10 = b.k();
        var10.m(p0, var5);
        return var5;
        b var13 = i.g("FOLICH!!!");
        StringBuilder var14 = new StringBuilder();
        i var15 = this.S();
        String var16 = var15.A();
        StringBuilder var17 = var14.append(var16);
        StringBuilder var18 = var14.append(":");
        boolean var19 = p0.h();
        StringBuilder var20 = var14.append(var19);
        String var21 = var14.toString();
        b var22 = var13.g(var21);
        var22.h();
        a.m("list children : fileinfo is not directory");
        return 0;
    }

    public int E(String p0, String p1) {
        int var1 = this.a.E(p0, p1);
        return var1;
    }

    public String F(j p0) {
        String var1 = this.a.F(p0);
        return var1;
    }

    public void G(j p0) {
        boolean var1 = this.b0(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 11]
        }
        a var5 = a.U(p0);
        long var6 = var5.b0(p0);
        this.a.G(p0);
        b var8 = b.k();
        o0 var9 = this.T();
        String var10 = p0.v();
        var8.s(var9, var10);
        b var12 = b.k();
        o0 var13 = this.T();
        String var14 = p0.K();
        List var15 = var12.p(var13, var14);
        b var16 = b.k();
        var16.e(p0);
        boolean var18 = this.b0(p0);
        if (var18 == null || var18 == 0) {
            // jump to target [offset 9]
        }
        a var22 = a.U(p0);
        var22.t(p0, 0L, r1);
        return;
        b var25 = b.k();
        o0 var26 = this.T();
        String var27 = p0.v();
        var25.s(var26, var27);
        b var29 = b.k();
        o0 var30 = this.T();
        String var31 = p0.K();
        List var32 = var29.p(var30, var31);
        b var33 = b.k();
        var33.e(p0);
        throw 0L;
    }

    public InputStream H(j p0, long p1) {
        InputStream var1 = this.a.H(p0, p1, r4);
        return var1;
    }

    public void I(Activity p0, Fragment p1, c$a p2) {
        this.a.I(p0, p1, p2);
        return;
    }

    public boolean J() {
        boolean var1 = this.a.J();
        return var1;
    }

    public void K(j p0, k0 p1, String p2, long p3, Long p4, a0 p5, boolean p6, c p7, i p8) {
        b var1 = b.k();
        o0 var2 = this.T();
        String var3 = p0.K();
        List var4 = var1.p(var2, var3);
        b var5 = b.k();
        var5.e(p0);
        this.a.K(p0, p1, p2, p3, r5, p4, p5, p6, p7, p8);
        boolean var8 = this.b0(p0);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 9]
        }
        a var12 = a.U(p0);
        var12.b(p0);
        return;
    }

    public void L(j p0, j p1, c p2, i p3) {
        boolean var1 = p0.isDirectory();
        b.a(var1);
        boolean var3 = p1.h();
        if (var3 != null && var3 != 0) {
            // jump to target [offset 78]
        }
        boolean var7 = p0.h();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 43]
        }
        b var11 = b.k();
        o0 var12 = p1.I();
        String var13 = p1.K();
        List var14 = var11.p(var12, var13);
        b var15 = b.k();
        var15.e(p1);
        this.a.L(p0, p1, p2, p3);
        boolean var18 = this.b0(p1);
        if (var18 == null || var18 == 0) {
            // jump to target [offset 9]
        }
        a var22 = a.U(p1);
        var22.b(p1);
        return;
        b var25 = i.g("CP2");
        i var26 = this.S();
        String var27 = var26.A();
        b var28 = var25.g(var27);
        var28.h();
        t var30 = new t("Source is not exist");
        throw var30;
        b var32 = c.h();
        b var33 = var32.d("CP1");
        b var34 = var33.j();
        i var35 = this.S();
        String var36 = var35.A();
        b var37 = var34.g(var36);
        var37.h();
        a.m("Target is aleady exist");
        return;
    }

    public void M(j p0, j p1, c p2, i p3) {
        i var1 = this.S();
        i var2 = p0.G();
        if (var1 != var2) {
            // jump to target [offset 4]
        }
        b.c(0);
        boolean var7 = e0.U(p0);
        if (var7 != null && var7 != 0) {
            // jump to target [offset 18]
        }
        i var11 = p0.G();
        i var12 = p1.G();
        if (var11 != var12) {
            // jump to target [offset 4]
        }
        b.c(0);
        boolean var17 = p0.h();
        if (var17 == null || var17 == 0) {
            // jump to target [offset 236]
        }
        boolean var21 = p1.h();
        if (var21 == null || var21 == 0) {
            // jump to target [offset 40]
        }
        b var25 = i.g("MV1");
        i var26 = this.S();
        String var27 = var26.A();
        b var28 = var25.g(var27);
        var28.h();
        boolean var30 = p0.isDirectory();
        boolean var31 = p1.isDirectory();
        if (var30 == var31) {
            // jump to target [offset 3]
        }
        f var35 = new f(1);
        throw var35;
        boolean var37 = this.b0(var30);
        if (var37 == null || var37 == 0) {
            // jump to target [offset 11]
        }
        a var41 = a.U(var30);
        long var42 = var41.b0(var30);
        this.a.M(var30, var31, var35, var27);
        boolean var44 = this.b0(var30);
        if (var44 == null || var44 == 0) {
            // jump to target [offset 12]
        }
        a var48 = a.U(var30);
        var48.t(var30, 0L, var12);
        boolean var50 = this.b0(var31);
        if (var50 == null || var50 == 0) {
            // jump to target [offset 44]
        }
        o0 var54 = var30.I();
        o0 var55 = var31.I();
        if (var54 == var55) {
            // jump to target [offset 19]
        }
        o0 var59 = var31.I();
        k var60 = z.e(var59);
        String var61 = var31.v();
        j var62 = var60.A(var61);
        String var63 = var31.v();
        j var64 = this.A(var63);
        a var65 = a.U(var64);
        var65.b(var64);
        b var67 = b.k();
        var67.t(var30);
        b var69 = b.k();
        o0 var70 = var30.I();
        String var71 = var30.K();
        List var72 = var69.p(var70, var71);
        b var73 = b.k();
        o0 var74 = var31.I();
        String var75 = var31.K();
        List var76 = var73.p(var74, var75);
        b var77 = b.k();
        var77.e(var30);
        b var79 = b.k();
        var79.e(var31);
        return;
        b var82 = b.k();
        var82.t(var79);
        b var84 = b.k();
        o0 var85 = var79.I();
        String var86 = var79.K();
        List var87 = var84.p(var85, var86);
        b var88 = b.k();
        o0 var89 = var31.I();
        String var90 = var31.K();
        List var91 = var88.p(var89, var90);
        b var92 = b.k();
        var92.e(var79);
        b var94 = b.k();
        var94.e(var31);
        throw var77;
        b var97 = i.g("MV2");
        i var98 = this.S();
        String var99 = var98.A();
        b var100 = var97.g(var99);
        var100.h();
        t var102 = new t("Source file not exists");
        throw var102;
    }

    public boolean O(j p0) {
        boolean var1 = this.a.O(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 24]
        }
        b var5 = b.k();
        o0 var6 = this.T();
        String var7 = p0.K();
        List var8 = var5.p(var6, var7);
        b var9 = b.k();
        var9.e(p0);
        return var1;
    }

    public boolean P() {
        boolean var1 = this.a.P();
        return var1;
    }

    public void Q(j p0) {
        boolean var1 = this.b0(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 13]
        }
        boolean var5 = p0.isDirectory();
        if (var5 != null && var5 != 0) {
            // jump to target [offset 7]
        }
        long var9 = p0.i();
        this.a.Q(p0);
        b var11 = b.k();
        o0 var12 = this.T();
        String var13 = p0.v();
        var11.s(var12, var13);
        b var15 = b.k();
        o0 var16 = this.T();
        String var17 = p0.K();
        List var18 = var15.p(var16, var17);
        b var19 = b.k();
        var19.e(p0);
        boolean var21 = this.b0(p0);
        if (var21 == null || var21 == 0) {
            // jump to target [offset 9]
        }
        a var25 = a.U(p0);
        var25.t(p0, 0L, r1);
        return;
        b var28 = b.k();
        o0 var29 = this.T();
        String var30 = p0.v();
        var28.s(var29, var30);
        b var32 = b.k();
        o0 var33 = this.T();
        String var34 = p0.K();
        List var35 = var32.p(var33, var34);
        b var36 = b.k();
        var36.e(p0);
        throw 0L;
    }

    public boolean R(j p0, j p1) {
        boolean var1 = this.a.R(p0, p1);
        return var1;
    }

    public i S() {
        i var1 = this.a.u();
        return var1;
    }

    public o0 T() {
        o0 var1 = this.a.v();
        return var1;
    }

    public int U() {
        int var1 = this.b.get();
        return var1;
        throw var1;
    }

    public String V() {
        String var1 = this.a.r();
        return var1;
    }

    public s1 W() {
        s1 var1 = this.a.z();
        return var1;
    }

    public j X(j p0, boolean p1) {
        i var1 = this.S();
        i var2 = p0.G();
        if (var1 != var2) {
            // jump to target [offset 4]
        }
        b.c(0);
        boolean var7 = p0.h();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 147]
        }
        String var11 = p0.s();
        String var12 = p0.K();
        boolean var13 = p0.isDirectory();
        if (var13 == null || var13 == 0) {
            // jump to target [offset 3]
        }
        int var17 = var11.lastIndexOf(46);
        if (var17 <= 0) {
            // jump to target [offset 11]
        }
        String var21 = var11.substring(0, var17);
        String var22 = var11.substring(var17);
        if (p1 == null || p1 == 0) {
            // jump to target [offset 70]
        }
        StringBuilder var26 = g.c(var21);
        StringBuilder var27 = var26.append(this.c);
        String var28 = var26.toString();
        String var29 = h1.R(var12, var28);
        StringBuilder var30 = new StringBuilder();
        StringBuilder var31 = var30.append(var29);
        StringBuilder var32 = var30.append(var22);
        String var33 = var30.toString();
        j var34 = this.A(var33);
        boolean var35 = var34.h();
        if (var35 == null || var35 == 0) {
            // jump to target [offset 27]
        }
        StringBuilder var39 = g.k(var29, " (");
        StringBuilder var40 = var39.append(2);
        StringBuilder var41 = var39.append(")");
        StringBuilder var42 = var39.append(var22);
        String var43 = var39.toString();
        j var44 = this.A(var43);
        return var44;
        String var46 = h1.R(var35, var44);
        StringBuilder var47 = g.k(var46, " (");
        StringBuilder var48 = var47.append(var35);
        StringBuilder var49 = var47.append(")");
        StringBuilder var50 = var47.append(var22);
        String var51 = var47.toString();
        j var52 = this.A(var51);
        boolean var53 = var52.h();
        if (var53 != null && var53 != 0) {
            // jump to target [offset 3]
        }
        return var52;
        return var35;
    }

    public boolean Y() {
        i var1 = this.u();
        if ((var1 instanceof s) != null && (var1 instanceof s) != 0) {
            // jump to target [offset 4]
        }
        return 0;
        i var6 = this.u();
        boolean var7 = var6.k1();
        return var7;
    }

    public boolean Z() {
        boolean var1 = this.a.Y();
        return var1;
    }

    public boolean a() {
        boolean var1 = this.a.a();
        return var1;
    }

    public void b() {
        this.a.b();
        return;
    }

    public boolean c0(j p0) {
        boolean var1 = this.u0(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 11]
        }
        b var5 = b.k();
        boolean var6 = var5.f(p0);
        return var6;
        return 0;
    }

    public boolean d0() {
        boolean var1 = this.a.b0();
        return var1;
    }

    public boolean e(j p0, j p1) {
        boolean var1 = e0.U(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 13]
        }
        boolean var5 = e0.U(p1);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 7]
        }
        boolean var9 = this.R(p0, p1);
        return var9;
        boolean var11 = e0.S(var9, p1);
        if (var11 != null && var11 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        boolean var16 = this.R(0, p1);
        return var16;
    }

    public boolean e0(j p0) {
        boolean var1 = this.a.d0(p0);
        return var1;
    }

    public void f(String p0) {
        Uri var1 = Uri.parse(p0);
        String var2 = var1.getPath();
        if (var2 != null && var2 != 0) {
            // jump to target [offset 3]
        }
        return;
        this.a.f(var2);
        return;
    }

    public List f0(j p0) {
        List var1 = this.D(p0, i$f.q);
        return var1;
    }

    public void g() {
        this.a.g();
        return;
    }

    public List g0(j p0, i$f p1, boolean p2, boolean p3) {
        boolean var1 = this.c0(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 35]
        }
        b var5 = b.k();
        List var6 = var5.g(p0);
        if (p2 == null || p2 == 0) {
            // jump to target [offset 24]
        }
        if (var6 == null || var6 == 0) {
            // jump to target [offset 22]
        }
        i var13 = this.S();
        boolean var14 = i.Z(var13);
        if (var14 == null || var14 == 0) {
            // jump to target [offset 12]
        }
        List var18 = this.a.k2(p0, var6, 1);
        return var18;
        return var6;
        List var21 = this.D(var18, var6);
        if (1 == null || 1 == 0) {
            // jump to target [offset 122]
        }
        if (var21 == null || var21 == 0) {
            // jump to target [offset 120]
        }
        i var28 = this.u();
        if ((var28 instanceof s) == null || (var28 instanceof s) == 0) {
            // jump to target [offset 112]
        }
        j var32 = s.M0(var21);
        if (var32 == null || var32 == 0) {
            // jump to target [offset 70]
        }
        boolean var36 = var32.isDirectory();
        if (var36 != null && var36 != 0) {
            // jump to target [offset 64]
        }
        i var40 = this.u();
        List var41 = var40.L1(var32);
        if (var41 == null || var41 == 0) {
            // jump to target [offset 52]
        }
        Iterator var45 = var41.iterator();
        boolean var46 = var45.hasNext();
        if (var46 == null || var46 == 0) {
            // jump to target [offset 42]
        }
        Object var50 = var45.next();
        Iterator var51 = var21.iterator();
        boolean var52 = var51.hasNext();
        if (var52 == null || var52 == 0) {
            // jump to target [offset -20]
        }
        Object var56 = var51.next();
        String var57 = var56.s();
        boolean var58 = var50.equals(var57);
        if (var58 == null || var58 == 0) {
            // jump to target [offset -20]
        }
        var56.b1(t$b.Y);
        Iterator var63 = var21.iterator();
        boolean var64 = var63.hasNext();
        if (var64 == null || var64 == 0) {
            // jump to target [offset 28]
        }
        Object var68 = var63.next();
        g var69 = g.h();
        String var70 = var69.f(var68);
        if (var70 == null || var70 == 0) {
            // jump to target [offset -20]
        }
        t$b var74 = g.c(var70);
        var68.b1(var74);
        return var21;
    }

    public void h(c$a p0) {
        this.a.h(p0);
        return;
    }

    public void h0(j p0, k p1, j p2, boolean p3, c p4, i p5) {
        i var1 = this.S();
        i var2 = p0.G();
        if (var1 != var2) {
            // jump to target [offset 4]
        }
        b.c(0);
        boolean var7 = p0.isDirectory();
        b.a(var7);
        boolean var9 = p0.h();
        if (var9 == null || var9 == 0) {
            // jump to target [offset 313]
        }
        String var13 = p2.K();
        j var14 = p1.A(var13);
        boolean var15 = h1.F(var14);
        if (var15 != null && var15 != 0) {
            // jump to target [offset 21]
        }
        boolean var19 = var14.h();
        if (var19 != null && var19 != 0) {
            // jump to target [offset 15]
        }
        boolean var23 = p1.k(var14, 0);
        if (var23 == null || var23 == 0) {
            // jump to target [offset 3]
        }
        a.m("Create target folder failed");
        return;
        boolean var29 = this.e(p0, p2);
        boolean var30 = p2.h();
        if (var30 == null || var30 == 0) {
            // jump to target [offset 42]
        }
        boolean var34 = p2.isDirectory();
        if (var34 != null && var34 != 0) {
            // jump to target [offset 30]
        }
        boolean var38 = p1.o0();
        if (var38 == null || var38 == 0) {
            // jump to target [offset 10]
        }
        if (var29 != null && var29 != 0) {
            // jump to target [offset 8]
        }
        j var45 = e0.E(p1, p2);
        u var46 = new u();
        throw var46;
        if (var46 == null || var46 == 0) {
            // jump to target [offset 22]
        }
        this.M(p0, p2, p4, p5);
        boolean var52 = p0.T();
        if (var52 == null || var52 == 0) {
            // jump to target [offset 7]
        }
        this.r(p0);
        if (0 == null || 0 == 0) {
            // jump to target [offset 44]
        }
        k0 var60 = this.x(p0);
        String var61 = p0.m();
        long var62 = p0.i();
        long var63 = p0.j();
        Long var64 = Long.valueOf(var63, r10);
        a0 var65 = p0.u();
        p1.s0(p2, var60, var61, var62, r8, var64, var65, p3, p4, p5);
        k0 var67 = this.x(p0);
        String var68 = p0.m();
        long var69 = p0.i();
        long var70 = p0.j();
        Long var71 = Long.valueOf(var70, p2);
        a0 var72 = p0.u();
        p1.K(p2, var67, var68, var69, r8, var71, var72, p3, p4, p5);
        if (0 == null || 0 == 0) {
            // jump to target [offset 36]
        }
        if (0 != null && 0 != 0) {
            // jump to target [offset 34]
        }
        String var80 = p2.v();
        j var81 = p1.A(var80);
        boolean var82 = var81.h();
        if (var82 == null || var82 == 0) {
            // jump to target [offset 6]
        }
        this.l(p1, p2, var81);
        t var87 = new t("tmp file not exists");
        throw var87;
        if (0 == null || 0 == 0) {
            // jump to target [offset 5]
        }
        this.Q(p0);
        return;
        var87.printStackTrace();
        if ("tmp file not exists" == null || "tmp file not exists" == 0) {
            // jump to target [offset 23]
        }
        if ((var87 instanceof f) != null && (var87 instanceof f) != 0) {
            // jump to target [offset 19]
        }
        String var101 = p0.v();
        j var102 = this.A(var101);
        boolean var103 = var102.h();
        if (var103 == null || var103 == 0) {
            // jump to target [offset 5]
        }
        p1.Q("tmp file not exists");
        throw var87;
        if ("tmp file not exists" == null || "tmp file not exists" == 0) {
            // jump to target [offset 19]
        }
        String var112 = var103.v();
        j var113 = this.A(var112);
        boolean var114 = var113.h();
        if (var114 == null || var114 == 0) {
            // jump to target [offset 5]
        }
        p1.Q("tmp file not exists");
        throw var87;
        b var120 = c.q("MVEX");
        // ... (12 additional opcodes)
    }

    public boolean i(long p0) {
        CountDownLatch var1 = new CountDownLatch(1);
        AtomicBoolean var2 = new AtomicBoolean();
        k$a var3 = new k$a(this, var2, var1);
        this.h(var3);
        if (r4 != null && r4 != 0) {
            // jump to target [offset 4]
        }
        boolean var8 = var1.await(20000L, r7, TimeUnit.MILLISECONDS);
        boolean var9 = var2.get();
        return var9;
    }

    public boolean i0() {
        boolean var1 = this.a.f0();
        return var1;
    }

    public void j(j p0, k p1, j p2, boolean p3, boolean p4, boolean p5, c p6, i p7) {
        i var1 = this.S();
        i var2 = p0.G();
        if (var1 != var2) {
            // jump to target [offset 4]
        }
        b.c(0);
        boolean var7 = p0.isDirectory();
        b.a(var7);
        boolean var9 = e0.S(p0, p2);
        boolean var10 = p2.h();
        if (var10 == null || var10 == 0) {
            // jump to target [offset 31]
        }
        boolean var14 = p1.o0();
        if (var14 == null || var14 == 0) {
            // jump to target [offset 8]
        }
        if (var9 != null && var9 != 0) {
            // jump to target [offset 6]
        }
        j var21 = e0.E(p1, p2);
        if (p1 == null || p1 == 0) {
            // jump to target [offset 27]
        }
        this.L(p0, p2, p6, p7);
        if (p3 == null || p3 == 0) {
            // jump to target [offset 12]
        }
        long var29 = p2.j();
        Long var30 = Long.valueOf(var29, 1);
        if (p4 == null || p4 == 0) {
            // jump to target [offset 6]
        }
        a0 var34 = p2.u();
        boolean var35 = p2.T();
        if (var35 == null || var35 == 0) {
            // jump to target [offset 7]
        }
        this.r(p0);
        if (0 == null || 0 == 0) {
            // jump to target [offset 26]
        }
        k0 var43 = this.x(p0);
        String var44 = p2.m();
        long var45 = p2.i();
        p1.s0(p2, var43, var44, var45, var21, p2, var34, p5, p6, p7);
        k0 var47 = this.x(p0);
        String var48 = p2.m();
        long var49 = p2.i();
        p1.K(p2, var47, var48, var49, var21, p2, var34, p5, p6, p7);
        if (0 == null || 0 == 0) {
            // jump to target [offset 40]
        }
        if (0 != null && 0 != 0) {
            // jump to target [offset 38]
        }
        String var57 = p2.v();
        j var58 = p1.A(var57);
        boolean var59 = var58.h();
        if (var59 == null || var59 == 0) {
            // jump to target [offset 10]
        }
        this.l(p1, p2, var58);
        t var64 = new t("tmp file not exists");
        throw var64;
        return;
        if ("tmp file not exists" == null || "tmp file not exists" == 0) {
            // jump to target [offset 19]
        }
        String var70 = "tmp file not exists".v();
        j var71 = p1.A(var70);
        boolean var72 = var71.h();
        if (var72 == null || var72 == 0) {
            // jump to target [offset 5]
        }
        p1.Q(var71);
        var64.printStackTrace();
        throw var64;
        if (var71 == null || var71 == 0) {
            // jump to target [offset 19]
        }
        String var82 = var71.v();
        j var83 = p1.A(var82);
        boolean var84 = var83.h();
        if (var84 == null || var84 == 0) {
            // jump to target [offset 5]
        }
        p1.Q(var83);
        throw var64;
    }

    public a j0(String p0, int p1) {
        a var1 = this.a.h0(p0, p1);
        return var1;
    }

    public boolean k(j p0, boolean p1) {
        if (p1 != null && p1 != 0) {
            // jump to target [offset 58]
        }
        boolean var4 = this.a.N(p0);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 49]
        }
        b var8 = b.k();
        o0 var9 = this.T();
        String var10 = p0.K();
        List var11 = var8.p(var9, var10);
        b var12 = b.k();
        var12.e(p0);
        boolean var14 = this.a0();
        if (var14 == null || var14 == 0) {
            // jump to target [offset 21]
        }
        String var18 = p0.v();
        j var19 = this.A(var18);
        o0 var20 = this.T();
        a var21 = a.T(var20);
        var21.b(var19);
        return var4;
        boolean var24 = this.k(var19, 0);
        if (var24 == null || var24 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        String var29 = var19.K();
        boolean var30 = h1.a.equals(var29);
        if (var30 == null || var30 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        j var35 = this.A(var29);
        boolean var36 = var35.h();
        if (var36 == null || var36 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var41 = this.k(var35, 1);
        if (var41 == null || var41 == 0) {
            // jump to target [offset 9]
        }
        boolean var45 = this.k(var19, 0);
        if (var45 == null || var45 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public void k0(boolean p0) {
        int var1 = this.b.get();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 65]
        }
        k.m.severe("OPEROATOR RELEASED MORE THAN RETAINED!!!!!");
        b var6 = c.h();
        b var7 = var6.d("REL");
        b var8 = var7.j();
        StringBuilder var9 = new StringBuilder();
        i var10 = this.S();
        String var11 = var10.A();
        StringBuilder var12 = var9.append(var11);
        StringBuilder var13 = var9.append(":");
        String var14 = this.z();
        StringBuilder var15 = var9.append(var14);
        String var16 = var9.toString();
        b var17 = var8.g(var16);
        var17.h();
        this.l = this.k;
        this.k = this.j;
        this.j = this.i;
        StringBuilder var22 = new StringBuilder(var17);
        int var23 = this.b.get();
        StringBuilder var24 = var22.append(var23);
        StringBuilder var25 = var22.append(") ");
        String var26 = a.g();
        StringBuilder var27 = var22.append(var26);
        String var28 = var22.toString();
        this.i = var28;
        boolean var30 = this.J();
        if (var30 == null || var30 == 0) {
            // jump to target [offset 14]
        }
        k$b var34 = new k$b(this);
        o var35 = var34.i(new Long[0]);
        this.l0();
        if (var34 == null || var34 == 0) {
            // jump to target [offset 28]
        }
        i var40 = this.u();
        if ((var40 instanceof s) == null || (var40 instanceof s) == 0) {
            // jump to target [offset 20]
        }
        i var44 = this.u();
        boolean var45 = var44.k1();
        if (var45 == null || var45 == 0) {
            // jump to target [offset 8]
        }
        boolean var49 = t.Z();
        var44.J0();
        return;
        throw var44;
    }

    public void m(j p0) {
        boolean var1 = this.P();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 6]
        }
        this.G(p0);
        return;
        boolean var7 = p0.isDirectory();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 30]
        }
        List var11 = this.f0(p0);
        Iterator var12 = var11.iterator();
        boolean var13 = var12.hasNext();
        if (var13 == null || var13 == 0) {
            // jump to target [offset 12]
        }
        Object var17 = var12.next();
        this.m(var17);
        this.Q(p0);
        return;
        this.Q(p0);
        return;
    }

    public void m0(j p0, j p1, c p2, i p3) {
        boolean var1 = p1.h();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 21]
        }
        boolean var5 = p0.isDirectory();
        boolean var6 = p1.isDirectory();
        if (var5 == var6) {
            // jump to target [offset 4]
        }
        f var10 = new f(0);
        throw var10;
        this.M(0, var6, var10, p3);
        return;
    }

    public void n(i p0) {
        i var1 = this.u();
        if ((var1 instanceof s) != null && (var1 instanceof s) != 0) {
            // jump to target [offset 3]
        }
        return;
        i var6 = this.u();
        var6.H0(p0);
        return;
    }

    public void n0() {
        int var1 = this.b.getAndIncrement();
        this.h = this.g;
        this.g = this.f;
        this.f = this.e;
        StringBuilder var5 = new StringBuilder("(");
        int var6 = this.b.get();
        StringBuilder var7 = var5.append(var6);
        StringBuilder var8 = var5.append(") ");
        String var9 = a.g();
        StringBuilder var10 = var5.append(var9);
        String var11 = var5.toString();
        this.e = var11;
        return;
        throw var11;
    }

    public void o(j p0, String p1, boolean p2, boolean p3, h p4, c p5) {
        this.a.m(p0, p1, p2, p3, p4, p5);
        return;
    }

    public boolean o0() {
        boolean var1 = this.a.j0();
        return var1;
    }

    public void p(j p0, File p1, c p2, i p3) {
        k var1 = z.f(p1);
        String var2 = p1.getAbsolutePath();
        j var3 = var1.A(var2);
        boolean var4 = var3.h();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 13]
        }
        var1.Q(var3);
        String var9 = p1.getAbsolutePath();
        j var10 = var1.A(var9);
        long var11 = System.currentTimeMillis();
        long var12 = p0.j();
        if (var9 <= 0) {
            // jump to target [offset 5]
        }
        this.j(p0, var1, var10, 1, 0, 0, p2, p3);
        return;
    }

    public boolean p0() {
        boolean var1 = this.a.k0();
        return var1;
    }

    public void q(j p0, i$f p1) {
        b var1 = b.k();
        List var2 = var1.g(p0);
        if (var2 != null && var2 != 0) {
            // jump to target [offset 6]
        }
        List var6 = this.D(p0, p1);
        int var7 = var6.size();
        p0.U(var7);
        return;
    }

    public boolean q0() {
        boolean var1 = this.a.l0();
        return var1;
    }

    public void r(j p0) {
        this.a.n(p0);
        return;
    }

    public boolean r0() {
        return (this.a instanceof m1);
    }

    public void s(j p0, i$f p1) {
        List var1 = this.D(p0, p1);
        int var2 = var1.size();
        p0.U(var2);
        return;
    }

    public void s0(j p0, k0 p1, String p2, long p3, Long p4, a0 p5, boolean p6, c p7, i p8) {
        b var1 = b.k();
        o0 var2 = this.T();
        String var3 = p0.K();
        List var4 = var1.p(var2, var3);
        b var5 = b.k();
        var5.e(p0);
        this.a.m0(p0, p1, p2, p3, r5, p4, p5, p6, p7, p8);
        boolean var8 = this.b0(p0);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 9]
        }
        a var12 = a.U(p0);
        var12.b(p0);
        return;
    }

    public Context t() {
        return this.d;
    }

    public void t0(j p0, k p1, j p2, c p3, i p4) {
        boolean var1 = p2.h();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 33]
        }
        boolean var5 = p1.o0();
        if (var5 != null && var5 != 0) {
            // jump to target [offset 22]
        }
        boolean var9 = p1.p0();
        if (var9 == null || var9 == 0) {
            // jump to target [offset 3]
        }
        j var13 = e0.E(p1, p2);
        if (1 == null || 1 == 0) {
            // jump to target [offset 101]
        }
        boolean var17 = p1.o0();
        k0 var18 = this.x(1);
        String var19 = 1.m();
        long var20 = 1.i();
        long var21 = 1.j();
        Long var22 = Long.valueOf(var21, var13);
        a0 var23 = 1.u();
        p1.s0(p2, var18, var19, var20, r6, var22, var23, 1, p3, p4);
        return;
        j var26 = e0.E(p1, p2);
        k0 var27 = this.x(var21);
        String var28 = var21.m();
        long var29 = var21.i();
        long var30 = var21.j();
        Long var31 = Long.valueOf(var30, var23);
        a0 var32 = var21.u();
        p1.K(var26, var27, var28, var29, r6, var31, var32, 1, p3, p4);
        throw var21;
        k0 var35 = this.x(var21);
        String var36 = var21.m();
        long var37 = var21.i();
        long var38 = var21.j();
        Long var39 = Long.valueOf(var38, var26);
        a0 var40 = var21.u();
        p1.K(p2, var35, var36, var37, r6, var39, var40, 1, p3, p4);
        if (var21 == null || var21 == 0) {
            // jump to target [offset 48]
        }
        String var45 = p2.v();
        j var46 = p1.A(var45);
        boolean var47 = var46.h();
        if (var47 == null || var47 == 0) {
            // jump to target [offset 23]
        }
        long var51 = var21.i();
        if (var21 != null && var21 != 0) {
            // jump to target [offset 9]
        }
        this.d(p1, p2, var46);
        return;
        this.l(p1, p2, var46);
        return;
        t var59 = new t("tmp file not exists");
        throw var59;
        return;
        if (var46 == null || var46 == 0) {
            // jump to target [offset 5]
        }
        p1.Q(var46);
        throw "tmp file not exists";
    }

    public i u() {
        return this.a;
    }

    public boolean u0(j p0) {
        i var1 = this.S();
        boolean var2 = i.z0(var1, p0);
        return var2;
    }

    public long v() {
        long var1 = this.a.q();
        return var1;
    }

    public void v0(j p0, k0 p1, String p2, long p3, Long p4, a0 p5, boolean p6, c p7, i p8) {
        boolean var1 = p0.h();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 24]
        }
        boolean var5 = this.o0();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 5]
        }
        j var9 = e0.E(this, p0);
        if (0 == null || 0 == 0) {
            // jump to target [offset 11]
        }
        this.s0(p0, p1, p2, p3, r17, p4, p5, p6, p7, p8);
        return;
        this.K(p0, p1, p2, p3, r6, p4, p5, p6, p7, p8);
        if (0 == null || 0 == 0) {
            // jump to target [offset 28]
        }
        String var19 = p0.v();
        j var20 = this.A(var19);
        boolean var21 = var20.h();
        if (var21 == null || var21 == 0) {
            // jump to target [offset 6]
        }
        this.l(this, p0, var20);
        return;
        t var27 = new t("tmp file not exists");
        throw var27;
        return;
        if (var20 == null || var20 == 0) {
            // jump to target [offset 5]
        }
        this.Q(var20);
        throw var27;
    }

    public String w() {
        String var1 = this.a.r();
        return var1;
    }

    public k0 x(j p0) {
        k0 var1 = this.a.s(p0);
        return var1;
    }

    public int y() {
        int var1 = this.a.t();
        return var1;
    }

    public String z() {
        StringBuilder var1 = new StringBuilder();
        StringBuilder var2 = var1.append(this.i);
        StringBuilder var3 = var1.append(":");
        StringBuilder var4 = var1.append(this.j);
        StringBuilder var5 = var1.append(":");
        StringBuilder var6 = var1.append(this.k);
        StringBuilder var7 = var1.append(":");
        StringBuilder var8 = var1.append(this.l);
        StringBuilder var9 = var1.append(" - ");
        StringBuilder var10 = var1.append(this.e);
        StringBuilder var11 = var1.append(":");
        StringBuilder var12 = var1.append(this.f);
        StringBuilder var13 = var1.append(":");
        StringBuilder var14 = var1.append(this.g);
        StringBuilder var15 = var1.append(":");
        StringBuilder var16 = var1.append(this.h);
        String var17 = var1.toString();
        return var17;
    }
}
