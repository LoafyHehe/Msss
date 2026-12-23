// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.file.g (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import androidx.fragment.app.Fragment;
import ax.c7.h;
import ax.c7.i;
import ax.ca.m0;
import ax.ca.r2;
import ax.l9.j;
import ax.l9.m;
import ax.q7.c;
import ax.q9.a;
import ax.t9.a;
import ax.w6.j;
import ax.x6.a0;
import ax.x6.g1;
import ax.x6.k0;
import ax.x6.s1;
import java.io.InputStream;
import java.util.HashSet;
import java.util.List;
import java.util.logging.Logger;

public class g extends i {

    private static final Logger o;
    static g$a p;
    static final HashSet q;
    private a h;
    private g$b i;
    private c$a j;
    private boolean k;
    private boolean l;
    private String m;
    private boolean n;

    static {
        Logger var1 = Logger.getLogger("FileManager.DropboxFileHelper");
        g.o = var1;
        List var3 = Arrays.asList(var1);
        HashSet var4 = new HashSet(var3);
        g.q = var4;
        return;
    }

    public g() {
        super();
        return;
    }

    public static g$a A0(Context p0) {
        if (g.p != null && g.p != 0) {
            // jump to target [offset 13]
        }
        Context var4 = p0.getApplicationContext();
        g$a var5 = new g$a(var4);
        g.p = var5;
        return var5;
    }

    private static void B0(Context p0) {
        return;
    }

    private j C0(String p0, j p1, m0 p2) {
        boolean var1 = p2.b();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 8]
        }
        t var5 = new t(p1);
        return var5;
        boolean var7 = p2.c();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 8]
        }
        e var11 = new e(var5, p1);
        return var11;
        return 0;
    }

    private static m D0() {
        m$b var1 = m.e("FileManager/2.8.3");
        m$b var2 = var1.b(b.e);
        m var3 = var2.a();
        return var3;
    }

    private void E0(boolean p0) {
        if (this.j == null || this.j == 0) {
            // jump to target [offset 6]
        }
        this.j.W(p0, 0);
        return;
    }

    private static boolean K0(Activity p0) {
        g.B0(p0);
        g var2 = g.c(p0);
        String var3 = var2.a(i.V0);
        m var4 = g.D0();
        a.b(p0, var3, var4);
        return 1;
        b var7 = c.h();
        b var8 = var7.d("Dropbox OAuth Error");
        b var9 = var8.l(1);
        var9.h();
        return 0;
    }

    private void L0(a p0, k0 p1, long p2, Long p3, String p4, boolean p5, c p6, i p7) {
        boolean var1 = p1.a();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 5]
        }
        if (0 >= 1) {
            // jump to target [offset 167]
        }
        InputStream var8 = p1.b();
        i1 var9 = new i1(var8, 0L, r4, p2, r6, p6, p7);
        f var10 = p0.a();
        t1 var11 = var10.v(p4);
        t1 var12 = var11.e(Boolean.FALSE);
        if (p5 == null || p5 == 0) {
            // jump to target [offset 25]
        }
        t1 var16 = var12.g(s2.d);
        t1 var17 = var12.g(s2.c);
        if (p3 == null || p3 == 0) {
            // jump to target [offset 22]
        }
        long var21 = p3.longValue();
        if (r12 <= 0) {
            // jump to target [offset 14]
        }
        long var25 = p3.longValue();
        Date var26 = new Date(var25, r13);
        t1 var27 = var12.f(var26);
        if (var26 < 0) {
            // jump to target [offset 9]
        }
        Object var31 = var12.c(var9, p2, r6);
        Object var32 = var31.b(var9);
        var9.close();
        return;
        Throwable var35 = var12.getCause();
        if ((var35 instanceof a) == null || (var35 instanceof a) == 0) {
            // jump to target [offset 9]
        }
        Throwable var39 = var12.getCause();
        throw var39;
        j var41 = d.b("dropbox uploadfile", var39);
        throw var41;
        j var43 = this.u0("dropbox uploadfile", var41);
        throw var43;
        j var45 = this.u0("upload", var43);
        throw var45;
        "upload".printStackTrace();
        var9.close();
        "upload".printStackTrace();
        var9.close();
        throw var45;
        j var52 = d.b("Maxed out upload attempts to Dropbox", "upload");
        throw var52;
    }

    private j M0(String p0, j p1, r2 p2) {
        boolean var1 = p2.e();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 8]
        }
        s var5 = new s(p0, p1);
        return var5;
        boolean var7 = var5.f();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 8]
        }
        e var11 = new e(p0, p1);
        return var11;
        boolean var13 = var11.d();
        if (var13 == null || var13 == 0) {
            // jump to target [offset 8]
        }
        o var17 = new o(p0, p1);
        return var17;
        return 0;
    }

    public static String n0(SharedPreferences p0, g1 p1, int p2) {
        String var1 = g.y0(p0, p1, p2);
        return var1;
    }

    public static void o0(g p0, boolean p1) {
        p0.E0(p1);
        return;
    }

    public static boolean p0(g p0) {
        return p0.k;
    }

    public static boolean q0(g p0, boolean p1) {
        p0.k = p1;
        return p1;
    }

    public static boolean r0(Activity p0) {
        boolean var1 = g.K0(p0);
        return var1;
    }

    public static String s0(SharedPreferences p0, g1 p1, int p2) {
        String var1 = g.x0(p0, p1, p2);
        return var1;
    }

    private void t0(a p0, k0 p1, long p2, Long p3, String p4, boolean p5, c p6, i p7) {
        if (r0 >= 0) {
            // jump to target [offset 8]
        }
        b.g("File too small, use upload() instead.");
        return;
        boolean var6 = p1.a();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 5]
        }
        if (0 >= 1) {
            // jump to target [offset 326]
        }
        if (var6 == null || var6 == 0) {
            // jump to target [offset 24]
        }
        if (0 <= 0) {
            // jump to target [offset 20]
        }
        InputStream var19 = p1.c(0L, r12);
        i1 var20 = new i1(var19, 0L, r12, p2, r14, p6, p7);
        InputStream var21 = p1.b();
        i1 var22 = new i1(var21, 0L, p7, p2, r18, p6, p7);
        if (0 != null && 0 != 0) {
            // jump to target [offset 51]
        }
        f var26 = p0.a();
        l2 var27 = var26.A();
        Object var28 = var27.f(var22, 4194304L, r2);
        String var29 = var28.a();
        a2 var30 = new a2(var29, 0L, r12);
        if (var19 <= 0) {
            // jump to target [offset 20]
        }
        f var34 = p0.a();
        z1 var35 = var34.x(var30);
        Object var36 = var35.f(var22, 4194304L, this);
        a2 var37 = new a2(var29, 0L, r12);
        a$a var38 = a.a(p4);
        a$a var39 = var38.b(Boolean.FALSE);
        if (p5 == null || p5 == 0) {
            // jump to target [offset 8]
        }
        a$a var43 = var39.d(s2.d);
        a$a var44 = var39.d(s2.c);
        if (p3 == null || p3 == 0) {
            // jump to target [offset 22]
        }
        long var48 = p3.longValue();
        if (p2 <= 0) {
            // jump to target [offset 14]
        }
        long var52 = p3.longValue();
        Date var53 = new Date(var52, this);
        a$a var54 = var39.c(var53);
        a var55 = var39.a();
        f var56 = p0.a();
        e2 var57 = var56.y(var37, var55);
        Object var58 = var57.f(var22, var22, var21);
        if (var58 == null || var58 == 0) {
            // jump to target [offset 19]
        }
        long var62 = var58.f();
        if (var56 < 0) {
            // jump to target [offset 3]
        }
        j var66 = new j("The size of the uploaded file is different from the source");
        throw var66;
        var22.close();
        return;
        Throwable var70 = var66.getCause();
        if ((var70 instanceof a) == null || (var70 instanceof a) == 0) {
            // jump to target [offset 9]
        }
        Throwable var74 = var66.getCause();
        throw var74;
        j var76 = new j(var74);
        throw var76;
        j var78 = this.u0("chunk_upload", var74);
        throw var78;
        boolean var80 = var78.Y.e();
        if (var80 == null || var80 == 0) {
            // jump to target [offset 33]
        }
        f2 var84 = var78.Y.d();
        boolean var85 = var84.d();
        if (var85 == null || var85 == 0) {
            // jump to target [offset 21]
        }
        f2 var89 = var78.Y.d();
        g2 var90 = var89.b();
        long var91 = var90.a();
        var22.close();
        j var93 = new j(var78);
        throw var93;
        boolean var95 = var78.Y.d();
        if (var95 == null || var95 == 0) {
            // jump to target [offset 13]
        }
        g2 var99 = var78.Y.b();
        long var100 = var99.a();
        j var101 = new j(var78);
        throw var101;
        var22.close();
        throw var78;
        var22.close();
        j var106 = d.b("Maxed out upload attempts to Dropbox", var78);
        throw var106;
    }

    private j u0(String p0, j p1) {
        if ((p1 instanceof a) == null || (p1 instanceof a) == 0) {
            // jump to target [offset 8]
        }
        e var4 = new e(p0, p1);
        return var4;
        if ((p1 instanceof d) == null || (p1 instanceof d) == 0) {
            // jump to target [offset 19]
        }
        int var9 = p1.a();
        if (var9 != 507) {
            // jump to target [offset 8]
        }
        s var13 = new s(p0, p1);
        return var13;
        if ((p1 instanceof p) == null || (p1 instanceof p) == 0) {
            // jump to target [offset 36]
        }
        if (p1.Y == null || p1.Y == 0) {
            // jump to target [offset 29]
        }
        boolean var21 = p1.Y.c();
        if (var21 == null || var21 == 0) {
            // jump to target [offset 23]
        }
        m0 var25 = p1.Y.b();
        if (var25 == null || var25 == 0) {
            // jump to target [offset 15]
        }
        m0 var29 = p1.Y.b();
        j var30 = this.C0(p0, p1, var29);
        if (var30 == null || var30 == 0) {
            // jump to target [offset 3]
        }
        return var30;
        if ((p1 instanceof v1) == null || (p1 instanceof v1) == 0) {
            // jump to target [offset 52]
        }
        if (p1.Y == null || p1.Y == 0) {
            // jump to target [offset 45]
        }
        boolean var41 = p1.Y.d();
        if (var41 == null || var41 == 0) {
            // jump to target [offset 39]
        }
        o2 var45 = p1.Y.c();
        if (var45 == null || var45 == 0) {
            // jump to target [offset 31]
        }
        o2 var49 = p1.Y.c();
        r2 var50 = var49.a();
        if (var50 == null || var50 == 0) {
            // jump to target [offset 19]
        }
        o2 var54 = p1.Y.c();
        r2 var55 = var54.a();
        j var56 = this.M0(p0, p1, var55);
        if (var56 == null || var56 == 0) {
            // jump to target [offset 3]
        }
        return var56;
        if ((p1 instanceof w0) == null || (p1 instanceof w0) == 0) {
            // jump to target [offset 79]
        }
        if (p1.Y == null || p1.Y == 0) {
            // jump to target [offset 72]
        }
        boolean var67 = p1.Y.n();
        if (var67 == null || var67 == 0) {
            // jump to target [offset 8]
        }
        s var71 = new s(p0, p1);
        return var71;
        boolean var73 = var71.Y.l();
        if (var73 == null || var73 == 0) {
            // jump to target [offset 23]
        }
        m0 var77 = var71.Y.j();
        if (var77 == null || var77 == 0) {
            // jump to target [offset 15]
        }
        m0 var81 = var71.Y.j();
        j var82 = this.C0(p0, p1, var81);
        if (var82 == null || var82 == 0) {
            // jump to target [offset 32]
        }
        return var82;
        boolean var87 = var82.Y.m();
        if (var87 == null || var87 == 0) {
            // jump to target [offset 23]
        }
        r2 var91 = var82.Y.k();
        if (var91 == null || var91 == 0) {
            // jump to target [offset 15]
        }
        r2 var95 = var82.Y.k();
        j var96 = this.M0(p0, p1, var95);
        if (var96 == null || var96 == 0) {
            // jump to target [offset 3]
        }
        return var96;
        if ((p1 instanceof k0) == null || (p1 instanceof k0) == 0) {
            // jump to target [offset 36]
        }
        if (p1.Y == null || p1.Y == 0) {
            // jump to target [offset 29]
        }
        boolean var107 = p1.Y.d();
        if (var107 == null || var107 == 0) {
            // jump to target [offset 23]
        }
        m0 var111 = p1.Y.c();
        if (var111 == null || var111 == 0) {
            // jump to target [offset 15]
        }
        m0 var115 = p1.Y.c();
        j var116 = this.C0(p0, p1, var115);
        if (var116 == null || var116 == 0) {
            // jump to target [offset 3]
        }
        return var116;
        // ... (38 additional opcodes)
    }

    public static a v0(String p0) {
        m var1 = g.D0();
        a var2 = new a(var1, p0);
        return var2;
    }

    public static a w0(a p0) {
        m var1 = g.D0();
        a var2 = new a(var1, p0);
        return var2;
    }

    private static String x0(SharedPreferences p0, g1 p1, int p2) {
        String var1 = d.q("app_accountid_", p2, p0, 0);
        int var2 = i.d("version_", p2, p0, 0);
        if (var2 >= 4) {
            // jump to target [offset 3]
        }
        return var1;
        int var7 = g.z0(var2);
        a var8 = a.a();
        String var9 = var8.b(i.V0);
        String var10 = p1.a(var7, var9, var1);
        return var10;
    }

    private static String y0(SharedPreferences p0, g1 p1, int p2) {
        String var1 = d.q("app_email_", p2, p0, 0);
        int var2 = i.d("version_", p2, p0, 0);
        if (var2 >= 4) {
            // jump to target [offset 3]
        }
        return var1;
        int var7 = g.z0(var2);
        a var8 = a.a();
        String var9 = var8.b(i.V0);
        String var10 = p1.a(var7, var9, var1);
        return var10;
    }

    private static int z0(int p0) {
        if (p0 == 3) {
            // jump to target [offset 33]
        }
        if (p0 != 4) {
            // jump to target [offset 3]
        }
        if (p0 != 2) {
            // jump to target [offset 3]
        }
        return 2;
        if (p0 > 1) {
            // jump to target [offset 3]
        }
        return 0;
        StringBuilder var15 = new StringBuilder("invalid pref version:");
        StringBuilder var16 = var15.append(p0);
        String var17 = var15.toString();
        b.g(var17);
        return 0;
        return var15;
    }

    public j A(String p0) {
        boolean var1 = "/".equals(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 8]
        }
        q var5 = new q(this, "/");
        return var5;
        boolean var7 = this.a();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 70]
        }
        f var11 = this.h.a();
        p0 var12 = var11.j(var5);
        q var13 = new q(this, var12);
        return var13;
        var5.printStackTrace();
        j var16 = d.b("dropbox getfileinfo", var5);
        throw var16;
        if (("dropbox getfileinfo" instanceof b0) == null || ("dropbox getfileinfo" instanceof b0) == 0) {
            // jump to target [offset 29]
        }
        boolean var21 = "dropbox getfileinfo".Y.c();
        if (var21 == null || var21 == 0) {
            // jump to target [offset 18]
        }
        m0 var25 = "dropbox getfileinfo".Y.b();
        if (var25 != m0.c) {
            // jump to target [offset 8]
        }
        q var29 = new q(this, var16);
        return var29;
        j var31 = this.u0("getFileInfo", var29);
        throw var31;
        b var33 = c.h();
        b var34 = var33.f();
        b var35 = var34.b("NOT CONNECT CALL GET FILE INFO");
        b var36 = var35.j();
        var36.h();
        h var38 = new h("Not connected to server");
        throw var38;
    }

    public InputStream B(String p0, String p1, String p2) {
        if (this.h != null && this.h != 0) {
            // jump to target [offset 3]
        }
        return 0;
        f var5 = this.h.a();
        c0 var6 = var5.l(p1);
        c0 var7 = var6.d(p1.q);
        c0 var8 = var7.e(r1.Y);
        i var9 = var8.c();
        InputStream var10 = var9.b();
        return var10;
        var10.printStackTrace();
        return 0;
    }

    public boolean C(j p0) {
        return 1;
    }

    public List D(j p0, i$f p1) {
        boolean var1 = p0.h();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 149]
        }
        boolean var5 = p0.isDirectory();
        b.c(var5);
        boolean var7 = this.a();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 107]
        }
        boolean var11 = h1.F(p0);
        if (var11 == null || var11 == 0) {
            // jump to target [offset 7]
        }
        String var15 = "".v();
        ArrayList var16 = new ArrayList();
        f var17 = this.h.a();
        l0 var18 = var17.n(var15);
        List var19 = var18.b();
        if (var19 == null || var19 == 0) {
            // jump to target [offset 40]
        }
        Iterator var23 = var19.iterator();
        boolean var24 = var23.hasNext();
        if (var24 == null || var24 == 0) {
            // jump to target [offset 30]
        }
        Object var28 = var23.next();
        String var29 = var28.b();
        if (var29 != null && var29 != 0) {
            // jump to target [offset 9]
        }
        String var33 = var28.c();
        if (var33 != null && var33 != 0) {
            // jump to target [offset 3]
        }
        q var37 = new q(this, var28);
        boolean var38 = var16.add(var37);
        boolean var39 = var18.c();
        if (var39 != null && var39 != 0) {
            // jump to target [offset 3]
        }
        return var16;
        f var44 = this.h.a();
        String var45 = var18.a();
        l0 var46 = var44.p(var45);
        j var47 = this.u0("listChildren", var46);
        throw var47;
        b var49 = c.h();
        b var50 = var49.f();
        b var51 = var50.b("NOT CONNECT CALL LISTCHILDREN");
        b var52 = var51.j();
        var52.h();
        h var54 = new h("Not connected to server");
        throw var54;
        e.n();
        return 0;
    }

    public int E(String p0, String p1) {
        return -1;
    }

    public String F(j p0) {
        String var1 = p0.r();
        boolean var2 = g.q.contains(var1);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 7]
        }
        String var6 = e0.d0(p0);
        return var6;
        return 0;
    }

    public void F0() {
        if (this.k == null || this.k == 0) {
            // jump to target [offset 5]
        }
        this.l = 1;
        return;
    }

    public void G(j p0) {
        f var1 = this.h.a();
        String var2 = p0.v();
        j var3 = var1.f(var2);
        return;
        b var5 = c.h();
        b var6 = var5.f();
        b var7 = var6.b("Dropbox Delete");
        b var8 = var7.l(var1);
        StringBuilder var9 = new StringBuilder("path:");
        String var10 = p0.v();
        StringBuilder var11 = var9.append(var10);
        String var12 = var9.toString();
        b var13 = var8.g(var12);
        var13.h();
        g.m(var1);
        return;
        var13.printStackTrace();
        j var18 = this.u0("deleteFile", var13);
        throw var18;
    }

    public void G0() {
        if (this.k == null || this.k == 0) {
            // jump to target [offset 60]
        }
        if (this.l == null || this.l == 0) {
            // jump to target [offset 56]
        }
        if (this.i == null || this.i == 0) {
            // jump to target [offset 14]
        }
        o$f var10 = this.i.m();
        boolean var11 = var10.equals(o$f.Y);
        if (var11 == null || var11 == 0) {
            // jump to target [offset 40]
        }
        a var15 = a.a();
        if (var15 == null || var15 == 0) {
            // jump to target [offset 21]
        }
        Context var19 = this.p();
        g$b var20 = new g$b(var19, this, this.j, var15);
        this.i = var20;
        o var22 = var20.i(new Void[0]);
        this.j.W(0, 0);
        this.k = 0;
        this.l = 0;
        this.j = 0;
        return;
    }

    public InputStream H(j p0, long p1) {
        boolean var1 = this.a();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 150]
        }
        f var5 = this.h.a();
        String var6 = p0.v();
        n var7 = var5.h(var6);
        if (r4 <= 0) {
            // jump to target [offset 12]
        }
        c var11 = var7.b(p1, r8);
        i var12 = var7.c();
        InputStream var13 = var12.b();
        return var13;
        b var15 = l.d("dropbox path problem");
        StringBuilder var16 = new StringBuilder("path:");
        String var17 = var13.v();
        StringBuilder var18 = var16.append(var17);
        String var19 = var16.toString();
        b var20 = var15.g(var19);
        var20.h();
        String var22 = var12.getMessage();
        StringBuilder var23 = new StringBuilder("dropbox getInputStream : ");
        StringBuilder var24 = var23.append(var22);
        String var25 = var23.toString();
        j var26 = new j(var25, var12);
        throw var26;
        StringBuilder var28 = new StringBuilder(var23);
        String var29 = var26.getMessage();
        StringBuilder var30 = var28.append(var29);
        String var31 = var28.toString();
        j var32 = this.u0(var31, var26);
        throw var32;
        StringBuilder var34 = new StringBuilder(var23);
        s var35 = var32.b();
        StringBuilder var36 = var34.append(var35);
        StringBuilder var37 = var34.append(" ; ");
        String var38 = var32.getMessage();
        StringBuilder var39 = var34.append(var38);
        String var40 = var34.toString();
        j var41 = this.u0(var40, var32);
        throw var41;
        h var43 = new h("Not connected : dropbox");
        throw var43;
    }

    public void H0(a p0) {
        if (this.n == null || this.n == 0) {
            // jump to target [offset 30]
        }
        boolean var4 = TextUtils.isEmpty(this.m);
        if (var4 != null && var4 != 0) {
            // jump to target [offset 22]
        }
        g.o.fine("Use dropbox team space");
        a var9 = a.c(this.m);
        a var10 = p0.d(var9);
        this.h = var10;
        return;
        g.o.fine("Use dropbox user space");
        this.h = var10;
        return;
    }

    public void I(Activity p0, Fragment p1, c$a p2) {
        if (this.k != null && this.k != 0) {
            // jump to target [offset 263]
        }
        g1 var4 = new g1(i.V0);
        Context var5 = this.p();
        SharedPreferences var6 = var5.getSharedPreferences("DropboxPrefs", 0);
        StringBuilder var7 = new StringBuilder("version_");
        int var8 = this.t();
        StringBuilder var9 = var7.append(var8);
        String var10 = var7.toString();
        int var11 = var6.getInt(var10, 0);
        if (var11 != null && var11 != 0) {
            // jump to target [offset 43]
        }
        StringBuilder var15 = new StringBuilder("access_token_");
        int var16 = this.t();
        StringBuilder var17 = var15.append(var16);
        String var18 = var15.toString();
        String var19 = var6.getString(var18, 0);
        StringBuilder var20 = new StringBuilder("credential_");
        int var21 = this.t();
        StringBuilder var22 = var20.append(var21);
        String var23 = var20.toString();
        String var24 = var6.getString(var23, 0);
        int var25 = g.z0(var21);
        a var26 = a.a();
        String var27 = var26.b(var24);
        StringBuilder var28 = new StringBuilder("access_token_");
        int var29 = this.t();
        StringBuilder var30 = var28.append(var29);
        String var31 = var28.toString();
        String var32 = var6.getString(var31, 0);
        String var33 = var19.a(var25, var27, var32);
        int var34 = g.z0(var21);
        a var35 = a.a();
        String var36 = var35.b(var24);
        StringBuilder var37 = new StringBuilder("credential_");
        int var38 = this.t();
        StringBuilder var39 = var37.append(var38);
        String var40 = var37.toString();
        String var41 = var6.getString(var40, 0);
        String var42 = var19.a(var34, var36, var41);
        StringBuilder var43 = new StringBuilder("app_rootspaceid_");
        int var44 = this.t();
        StringBuilder var45 = var43.append(var44);
        String var46 = var43.toString();
        String var47 = var6.getString(var46, 0);
        StringBuilder var48 = new StringBuilder("app_userootspace_");
        int var49 = this.t();
        StringBuilder var50 = var48.append(var49);
        String var51 = var48.toString();
        boolean var52 = var6.getBoolean(var51, 0);
        this.I0(var47);
        this.J0(var52);
        if (var42 == null || var42 == 0) {
            // jump to target [offset 13]
        }
        Object var58 = a.f.i(var42);
        this.j = p2;
        p2.H();
        if (var33 != null && var33 != 0) {
            // jump to target [offset 22]
        }
        if (var58 != null && var58 != 0) {
            // jump to target [offset 20]
        }
        if (p0 != null && p0 != 0) {
            // jump to target [offset 6]
        }
        this.E0(0);
        boolean var71 = g.K0(p0);
        this.k = var71;
        if (var71 != null && var71 != 0) {
            // jump to target [offset 16]
        }
        this.E0(0);
        g$c var77 = new g$c(this, var71, var33, var58);
        o var78 = var77.i(new Void[0]);
        return;
    }

    public void I0(String p0) {
        this.m = p0;
        return;
    }

    public boolean J() {
        return 0;
    }

    public void J0(boolean p0) {
        this.n = p0;
        return;
    }

    public void K(j p0, k0 p1, String p2, long p3, Long p4, a0 p5, boolean p6, c p7, i p8) {
        boolean var1 = p0.h();
        b.a(var1);
        String var3 = p0.v();
        if (p0 < 0) {
            // jump to target [offset 25]
        }
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        this.t0(this.h, p1, p3, r4, p4, var3, 0, p7, p8);
        return;
        this.L0(this.h, p1, p3, r4, p4, var3, 0, p7, p8);
        return;
    }

    public void L(j p0, j p1, c p2, i p3) {
        boolean var1 = p1.h();
        b.a(var1);
        long var3 = p0.i();
        f var4 = this.h.a();
        String var5 = p0.v();
        String var6 = p1.v();
        y0 var7 = var4.b(var5, var6);
        if (var7 == null || var7 == 0) {
            // jump to target [offset 17]
        }
        p0 var11 = var7.a();
        if (var11 == null || var11 == 0) {
            // jump to target [offset 11]
        }
        if (p3 == null || p3 == 0) {
            // jump to target [offset 8]
        }
        p3.a(var3, r1, var3, r1);
        return;
        return;
        j var21 = new j("Dropbox copy returns null entry");
        throw var21;
        j var23 = this.u0("copyFile", var21);
        throw var23;
    }

    public void M(j p0, j p1, c p2, i p3) {
        boolean var1 = p1.h();
        b.a(var1);
        long var3 = p0.i();
        f var4 = this.h.a();
        String var5 = p0.v();
        String var6 = p1.v();
        y0 var7 = var4.r(var5, var6);
        if (var7 == null || var7 == 0) {
            // jump to target [offset 19]
        }
        p0 var11 = var7.a();
        if (var11 == null || var11 == 0) {
            // jump to target [offset 13]
        }
        if (p3 == null || p3 == 0) {
            // jump to target [offset 10]
        }
        p3.a(var3, r1, var3, r1);
        return;
        return;
        j var21 = new j("null result");
        throw var21;
        d.d("dropbox move", var21);
        j var24 = new j("moveFile", var21);
        throw var24;
        j var26 = this.u0("moveFile", var21);
        throw var26;
    }

    public boolean N(j p0) {
        f var1 = this.h.a();
        String var2 = p0.v();
        e var3 = var1.d(var2, 0);
        if (var3 == null || var3 == 0) {
            // jump to target [offset 12]
        }
        x var7 = var3.a();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 6]
        }
        return 1;
        return 0;
        1.printStackTrace();
        return 0;
    }

    public boolean O(j p0) {
        boolean var1 = this.l(p0);
        return var1;
    }

    public boolean P() {
        return 1;
    }

    public void Q(j p0) {
        this.G(p0);
        return;
    }

    public boolean R(j p0, j p1) {
        return 1;
    }

    public boolean a() {
        if (this.h == null || this.h == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public void b() {
        return;
    }

    public boolean b0() {
        return 1;
    }

    public boolean j0() {
        return 1;
    }

    public boolean k0() {
        return 1;
    }

    public void m(j p0, String p1, boolean p2, boolean p3, h p4, c p5) {
        if (p3 != null && p3 != 0) {
            // jump to target [offset 11]
        }
        this.o(p0, p1, p2, p3, p4, p5);
        return;
        String var6 = r0.v();
        boolean var7 = "/".equals(var6);
        if (var7 == null || var7 == 0) {
            // jump to target [offset 9]
        }
        String var11 = r0.v();
        f var12 = this.h.a();
        h1 var13 = var12.t(p1);
        e1$a var14 = e1.a();
        e1$a var15 = var14.d(var11);
        Long var16 = Long.valueOf(1000L, r1);
        e1$a var17 = var15.c(var16);
        e1$a var18 = var17.b(Boolean.TRUE);
        e1 var19 = var18.a();
        h1 var20 = var13.b(var19);
        i1 var21 = var13.a();
        ArrayList var22 = new ArrayList();
        if (var21 == null || var21 == 0) {
            // jump to target [offset 66]
        }
        List var26 = var21.a();
        if (var26 == null || var26 == 0) {
            // jump to target [offset 60]
        }
        List var30 = var21.a();
        Iterator var31 = var30.iterator();
        boolean var32 = var31.hasNext();
        if (var32 == null || var32 == 0) {
            // jump to target [offset 46]
        }
        Object var36 = var31.next();
        q0 var37 = var36.a();
        if (var37 == null || var37 == 0) {
            // jump to target [offset -16]
        }
        boolean var41 = var37.c();
        if (var41 == null || var41 == 0) {
            // jump to target [offset -22]
        }
        p0 var45 = var37.b();
        String var46 = var45.b();
        if (var46 != null && var46 != 0) {
            // jump to target [offset 9]
        }
        String var50 = var45.c();
        if (var50 != null && var50 != 0) {
            // jump to target [offset 3]
        }
        q var54 = new q(this, var45);
        boolean var55 = var22.add(var54);
        List var56 = e0.k(var22, 0, p2, 0);
        p4.c0(var56, 1);
        return;
        var56.printStackTrace();
        j var60 = this.u0("doSearch", var56);
        throw var60;
        throw var60;
    }

    public void m0(j p0, k0 p1, String p2, long p3, Long p4, a0 p5, boolean p6, c p7, i p8) {
        String var1 = p0.v();
        if (p0 < 0) {
            // jump to target [offset 8]
        }
        if (p0 != null && p0 != 0) {
            // jump to target [offset 4]
        }
        this.t0(this.h, p1, p3, r7, p4, var1, 1, p7, p8);
        return;
        this.L0(this.h, p1, p3, r7, p4, var1, 1, p7, p8);
        return;
    }

    public s1 z() {
        b var1 = this.h.b();
        h var2 = var1.b();
        g var3 = var2.a();
        boolean var4 = var3.f();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 22]
        }
        e var8 = var3.c();
        long var9 = var8.a();
        long var10 = var2.b();
        s1 var11 = new s1(var9, var4, var10, r4);
        return var11;
        boolean var13 = var9.g();
        if (var13 == null || var13 == 0) {
            // jump to target [offset 24]
        }
        j var17 = var9.d();
        long var18 = var17.a();
        j var19 = var9.d();
        long var20 = var19.b();
        s1 var21 = new s1(var18, var10, var20, var9);
        return var21;
        return 0;
        j var24 = this.u0("storagespace", 0);
        throw var24;
    }
}
