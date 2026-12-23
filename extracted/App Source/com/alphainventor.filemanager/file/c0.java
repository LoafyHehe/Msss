// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.file.c0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import androidx.fragment.app.Fragment;
import ax.c7.h;
import ax.c7.i;
import ax.nl.a;
import ax.nl.v;
import ax.nl.x;
import ax.q7.c;
import ax.w6.j;
import ax.x6.a0;
import ax.x6.g1;
import ax.x6.k0;
import ax.x6.s1;
import java.io.InputStream;
import java.util.List;
import java.util.logging.Logger;

public class c0 extends i {

    private static final Logger l;
    private static final String m;
    private static c0$d n;
    private a h;
    private x i;
    private v j;
    private final Object k;

    static {
        Logger var1 = Logger.getLogger("FileManager.PCloudFileHelper");
        c0.l = var1;
        String var3 = StandardCharsets.UTF_8.name();
        c0.m = var3;
        return;
    }

    public c0() {
        super();
        Object var2 = new Object();
        this.k = var2;
        return;
    }

    public static c0$d A0(Context p0) {
        if (c0.n != null && c0.n != 0) {
            // jump to target [offset 13]
        }
        Context var4 = p0.getApplicationContext();
        c0$d var5 = new c0$d(var4);
        c0.n = var5;
        return var5;
    }

    private v B0() {
        if (this.j != null && this.j != 0) {
            // jump to target [offset 29]
        }
        Context var4 = this.p();
        float var5 = v.s(var4);
        if (var5 <= 1024) {
            // jump to target [offset 4]
        }
        v var9 = new v(1024, 1024);
        this.j = var9;
        return var9;
        return 1024;
    }

    private boolean C0(int p0) {
        if (p0 == 2055) {
            // jump to target [offset 21]
        }
        if (p0 == 2001) {
            // jump to target [offset 17]
        }
        if (p0 == 2002) {
            // jump to target [offset 13]
        }
        if (p0 == 2009) {
            // jump to target [offset 9]
        }
        if (p0 != 2005) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    private static void D0(i p0, long p1, long p2) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 5]
        }
        p0.a(p1, r2, p2, r4);
        return;
    }

    private static void E0(SharedPreferences$Editor p0, g1 p1, int p2, String p3, String p4, String p5) {
        a var1 = a.a();
        String var2 = var1.b(i.Z0);
        StringBuilder var3 = new StringBuilder("version_");
        StringBuilder var4 = var3.append(p2);
        String var5 = var3.toString();
        SharedPreferences$Editor var6 = p0.putInt(var5, 4);
        String var7 = d.c(p2, "token_");
        String var8 = p1.e(var2, p3);
        SharedPreferences$Editor var9 = var6.putString(var7, var8);
        String var10 = d.c(p2, "accountid_");
        String var11 = p1.e(var2, p4);
        SharedPreferences$Editor var12 = var9.putString(var10, var11);
        String var13 = d.c(p2, "email_");
        String var14 = p1.e(var2, p5);
        SharedPreferences$Editor var15 = var12.putString(var13, var14);
        return;
    }

    private void F0(a p0, x p1) {
        this.h = p0;
        this.i = p1;
        return;
        throw p0;
    }

    private static void G0(c p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 15]
        }
        boolean var4 = p0.isCancelled();
        if (var4 != null && var4 != 0) {
            // jump to target [offset 3]
        }
        b var8 = new b();
        throw var8;
        return;
    }

    private void H0(j p0, k0 p1, String p2, long p3, Long p4, boolean p5, c p6, i p7) {
        if (p5 != null && p5 != 0) {
            // jump to target [offset 9]
        }
        boolean var4 = p0.h();
        b.a(var4);
        this.t0();
        if (p6 == null || p6 == 0) {
            // jump to target [offset 13]
        }
        boolean var10 = p6.isCancelled();
        if (var10 != null && var10 != 0) {
            // jump to target [offset 3]
        }
        b.j();
        return;
        if (r2 >= 0) {
            // jump to target [offset 18]
        }
        this.J0(p0, p1, p2, p4, p5, p6, p7);
        return;
        this.I0(p0, p1, p2, p3, r16, p4, p5, p6, p7);
        return;
    }

    private void I0(j p0, k0 p1, String p2, long p3, Long p4, boolean p5, c p6, i p7) {
        c0$a var1 = new c0$a(this, p6, p1, p3, r7);
        if (p4 == null || p4 == 0) {
            // jump to target [offset 20]
        }
        long var5 = p4.longValue();
        Date var6 = new Date(var5, p1);
        a var7 = new a(p7);
        w$a var8 = w.a();
        if (p5 == null || p5 == 0) {
            // jump to target [offset 5]
        }
        w$a var12 = var8.b(p5);
        String var13 = p0.K();
        String var14 = this.w0(var13);
        String var15 = p0.s();
        w var16 = var8.a();
        h var17 = this.h.e(var14, var15, var1, var6, var7, var16);
        Object var18 = var17.execute();
        if (p5 != null && p5 != 0) {
            // jump to target [offset 35]
        }
        if (var18 == null || var18 == 0) {
            // jump to target [offset 33]
        }
        String var25 = var18.name();
        if (var25 == null || var25 == 0) {
            // jump to target [offset 27]
        }
        String var29 = var18.name();
        String var30 = p0.s();
        boolean var31 = var29.equals(var30);
        if (var31 == null || var31 == 0) {
            // jump to target [offset 3]
        }
        boolean var35 = var18.g();
        f var36 = new f(var35);
        throw var36;
        return;
        j var39 = this.u0("writeFile", var36);
        throw var39;
        boolean var41 = d.d(var39, b.class);
        if (var41 == null || var41 == 0) {
            // jump to target [offset 8]
        }
        a var45 = new a(var39);
        throw var45;
        j var47 = this.u0(var45, var39);
        throw var47;
        throw var47;
    }

    private void J0(j p0, k0 p1, String p2, Long p3, boolean p4, c p5, i p6) {
        InputStream var1 = p1.b();
        Context var2 = this.p();
        File var3 = a.m(var2, p0);
        StringBuilder var4 = new StringBuilder();
        String var5 = p0.s();
        StringBuilder var6 = var4.append(var5);
        long var7 = System.currentTimeMillis();
        StringBuilder var8 = var4.append(var7, r6);
        StringBuilder var9 = var4.append(".tmp");
        String var10 = var4.toString();
        File var11 = new File(var3, var10);
        j0.f(var1, var11, -1L, r6, p5);
        k var13 = z.f(var11);
        String var14 = var11.getAbsolutePath();
        j var15 = var13.A(var14);
        k0 var16 = var13.x(var15);
        long var17 = var11.length();
        this.I0(p0, var16, p2, var17, r8, p3, p4, p5, p6);
        j0.a(0);
        boolean var20 = var11.exists();
        if (var20 == null || var20 == 0) {
            // jump to target [offset 5]
        }
        boolean var24 = var11.delete();
        return;
        j var26 = this.u0("pcloud upload unknown size", var20);
        throw var26;
        throw var26;
        throw var26;
        j0.a(var11);
        if (var11 == null || var11 == 0) {
            // jump to target [offset 11]
        }
        boolean var34 = var11.exists();
        if (var34 == null || var34 == 0) {
            // jump to target [offset 5]
        }
        boolean var38 = var11.delete();
        throw var26;
    }

    public static void n0(i p0, long p1, long p2) {
        c0.D0(p0, p1, r2, p2, r4);
        return;
    }

    public static void o0(c p0) {
        c0.G0(p0);
        return;
    }

    public static void p0(c0 p0, a p1, x p2) {
        p0.F0(p1, p2);
        return;
    }

    public static String q0(SharedPreferences p0, g1 p1, int p2) {
        String var1 = c0.y0(p0, p1, p2);
        return var1;
    }

    public static String r0(SharedPreferences p0, g1 p1, int p2) {
        String var1 = c0.x0(p0, p1, p2);
        return var1;
    }

    public static void s0(SharedPreferences$Editor p0, g1 p1, int p2, String p3, String p4, String p5) {
        c0.E0(p0, p1, p2, p3, p4, p5);
        return;
    }

    private void t0() {
        boolean var1 = this.a();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 3]
        }
        return;
        h var6 = new h("Not connected");
        throw var6;
    }

    private j u0(String p0, Exception p1) {
        if ((p1 instanceof b) == null || (p1 instanceof b) == 0) {
            // jump to target [offset 81]
        }
        int var4 = p1.a();
        if (var4 == 2003) {
            // jump to target [offset 64]
        }
        if (var4 == 1000) {
            // jump to target [offset 60]
        }
        if (var4 != 2007) {
            // jump to target [offset 3]
        }
        boolean var14 = this.C0(var4);
        if (var14 == null || var14 == 0) {
            // jump to target [offset 8]
        }
        t var18 = new t();
        return var18;
        if (var4 != 2008) {
            // jump to target [offset 8]
        }
        s var23 = new s(p1);
        return var23;
        if (var4 != 2006) {
            // jump to target [offset 8]
        }
        k var28 = new k();
        return var28;
        if (var4 != 2004) {
            // jump to target [offset 9]
        }
        f var33 = new f(0);
        return var33;
        if (var4 != 2028) {
            // jump to target [offset 39]
        }
        l var38 = new l(0);
        return var38;
        e var40 = new e(0);
        return var40;
        if ((0 instanceof a) == null || (0 instanceof a) == 0) {
            // jump to target [offset 23]
        }
        int var45 = 0.a();
        String var46 = u.j("Error (", var45, ")");
        i var47 = new i(var46, 0);
        return var47;
        j var49 = d.b(var46, 0);
        return var49;
    }

    private void v0(j p0, boolean p1) {
        this.t0();
        boolean var2 = p0.h();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 59]
        }
        String var6 = p0.v();
        String var7 = this.w0(var6);
        boolean var8 = p0.isDirectory();
        if (var8 == null || var8 == 0) {
            // jump to target [offset 9]
        }
        h var12 = this.h.k(var7, p1);
        h var13 = this.h.h(var7);
        Object var14 = var13.execute();
        if (var14 == null || var14 == 0) {
            // jump to target [offset 9]
        }
        boolean var18 = var14.booleanValue();
        if (var18 == null || var18 == 0) {
            // jump to target [offset 3]
        }
        return;
        j var23 = new j("Failed to delete");
        throw var23;
        j var25 = this.u0("deleteFile", var23);
        throw var25;
        e.n();
        return;
    }

    private String w0(String p0) {
        String var1 = URLEncoder.encode(p0, c0.m);
        return var1;
    }

    private static String x0(SharedPreferences p0, g1 p1, int p2) {
        String var1 = d.q("accountid_", p2, p0, 0);
        int var2 = i.d("version_", p2, p0, 0);
        if (var2 >= 4) {
            // jump to target [offset 3]
        }
        return var1;
        int var7 = c0.z0(var2);
        a var8 = a.a();
        String var9 = var8.b(i.Z0);
        String var10 = p1.a(var7, var9, var1);
        return var10;
    }

    private static String y0(SharedPreferences p0, g1 p1, int p2) {
        String var1 = d.q("email_", p2, p0, 0);
        int var2 = i.d("version_", p2, p0, 0);
        if (var2 >= 4) {
            // jump to target [offset 3]
        }
        return var1;
        int var7 = c0.z0(var2);
        a var8 = a.a();
        String var9 = var8.b(i.Z0);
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
        this.t0();
        boolean var2 = h1.a.equals(p0);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 8]
        }
        e1 var6 = new e1(this, p0);
        return var6;
        String var8 = this.w0(p0);
        h var9 = this.h.m(var8);
        Object var10 = var9.execute();
        long var11 = var10.l();
        String var12 = e1.Z(var11, r3);
        e1 var13 = new e1(this, var12, var10, p0);
        return var13;
        if ((var10 instanceof b) == null || (var10 instanceof b) == 0) {
            // jump to target [offset 31]
        }
        int var18 = var10.a();
        boolean var19 = this.C0(var18);
        if (var19 == null || var19 == 0) {
            // jump to target [offset 18]
        }
        String var23 = h1.s(p0);
        j var24 = this.A(var23);
        e1 var25 = new e1(this, var24, p0);
        return var25;
        j var27 = this.u0("getFileInfo", var10);
        throw var27;
    }

    public InputStream B(String p0, String p1, String p2) {
        if (p2 == null || p2 == 0) {
            // jump to target [offset 17]
        }
        boolean var4 = p2.startsWith("fileid=");
        if (var4 != null && var4 != 0) {
            // jump to target [offset 3]
        }
        String var8 = p2.substring(7);
        j var9 = this.A(var8);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 9]
        }
        boolean var13 = var9.h();
        if (var13 != null && var13 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        String var18 = var9.n();
        if (this.h != null && this.h != 0) {
            // jump to target [offset 3]
        }
        return 0;
        if (var18 == null || var18 == 0) {
            // jump to target [offset 50]
        }
        boolean var26 = var18.isEmpty();
        if (var26 != null && var26 != 0) {
            // jump to target [offset 44]
        }
        char var30 = var18.charAt(0);
        if (var30 == 102) {
            // jump to target [offset 3]
        }
        long var34 = e1.X(var18);
        if (r2 >= 0) {
            // jump to target [offset 3]
        }
        return 0;
        v var39 = this.B0();
        h var40 = this.h.b(var34, var30, var39, 1);
        Object var41 = var40.execute();
        InputStream var42 = var41.O0();
        return var42;
    }

    public boolean C(j p0) {
        return 1;
    }

    public List D(j p0, i$f p1) {
        boolean var1 = p0.h();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 135]
        }
        if (this.h != null && this.h != 0) {
            // jump to target [offset 44]
        }
        boolean var8 = this.a();
        if (this.h != null && this.h != 0) {
            // jump to target [offset 4]
        }
        StringBuilder var12 = new StringBuilder("FolderApi == null:connected = ");
        StringBuilder var13 = var12.append(var8);
        StringBuilder var14 = var12.append(":");
        StringBuilder var15 = var12.append(0);
        String var16 = var12.toString();
        j var17 = new j(var16);
        d.c(var17);
        throw var17;
        boolean var20 = var16.isDirectory();
        b.c(var20);
        ArrayList var22 = new ArrayList();
        String var23 = var16.v();
        String var24 = this.w0(var23);
        h var25 = this.h.l(var24);
        Object var26 = var25.execute();
        List var27 = var26.b();
        Iterator var28 = var27.iterator();
        boolean var29 = var28.hasNext();
        if (var29 == null || var29 == 0) {
            // jump to target [offset 35]
        }
        Object var33 = var28.next();
        String var34 = var16.v();
        String var35 = var33.name();
        String var36 = h1.R(var34, var35);
        String var37 = var16.n();
        e1 var38 = new e1(this, var37, var33, var36);
        boolean var39 = var22.add(var38);
        return var22;
        j var41 = this.u0("listChildren", var16);
        throw var41;
        e.n();
        return 0;
    }

    public int E(String p0, String p1) {
        return -1;
    }

    public String F(j p0) {
        boolean var1 = p0.Y();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 29]
        }
        StringBuilder var5 = new StringBuilder("fileid=");
        String var6 = p0.n();
        String var7 = Uri.encode(var6);
        StringBuilder var8 = var5.append(var7);
        String var9 = var5.toString();
        String var10 = e0.g0(p0, var9);
        return var10;
        return 0;
    }

    public void G(j p0) {
        this.v0(p0, 1);
        return;
    }

    public InputStream H(j p0, long p1) {
        boolean var1 = p0.h();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 178]
        }
        this.t0();
        s var6 = p0.W();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 162]
        }
        m$a var10 = m.b();
        m$a var11 = var10.c(1);
        m$a var12 = var11.d(1);
        m var13 = var12.a();
        String var14 = p0.v();
        String var15 = this.w0(var14);
        h var16 = this.h.f(var15, var13);
        Object var17 = var16.execute();
        if (var17 == null || var17 == 0) {
            // jump to target [offset 11]
        }
        URL var21 = var17.a();
        if (var21 == null || var21 == 0) {
            // jump to target [offset 96]
        }
        URLConnection var25 = var21.openConnection();
        if (this.h <= 0) {
            // jump to target [offset 24]
        }
        StringBuilder var29 = new StringBuilder("bytes=");
        StringBuilder var30 = var29.append(p1, r9);
        StringBuilder var31 = var29.append("-");
        String var32 = var29.toString();
        var25.setRequestProperty("Range", var32);
        int var34 = var25.getResponseCode();
        if (this.h <= 0) {
            // jump to target [offset 25]
        }
        if (var34 != 206) {
            // jump to target [offset 3]
        }
        StringBuilder var41 = new StringBuilder("Range request failed: ");
        StringBuilder var42 = var41.append(var34);
        String var43 = var41.toString();
        IOException var44 = new IOException(var43);
        throw var44;
        if (var43 < 200) {
            // jump to target [offset 11]
        }
        if (var43 >= 300) {
            // jump to target [offset 7]
        }
        InputStream var52 = var44.getInputStream();
        return var52;
        StringBuilder var54 = new StringBuilder("HTTP status: ");
        StringBuilder var55 = var54.append(var43);
        String var56 = var54.toString();
        IOException var57 = new IOException(var56);
        throw var57;
        j var59 = new j("No pCloud download URL");
        throw var59;
        j var61 = this.u0("getInputStream", var59);
        throw var61;
        throw var61;
        e.n();
        return var29;
        e.n();
        return var29;
    }

    public void I(Activity p0, Fragment p1, c$a p2) {
        if (p2 == null || p2 == 0) {
            // jump to target [offset 5]
        }
        p2.H();
        int var5 = this.t();
        AtomicBoolean var6 = new AtomicBoolean(0);
        AtomicInteger var7 = new AtomicInteger(0);
        Context var8 = this.p();
        SharedPreferences var9 = var8.getSharedPreferences("PCloudCloudPrefs", 0);
        g1 var10 = new g1(i.Z0);
        String var11 = c0.x0(var9, var10, var5);
        String var12 = c0.y0(var9, var10, var5);
        StringBuilder var13 = new StringBuilder("version_");
        StringBuilder var14 = var13.append(var5);
        String var15 = var13.toString();
        int var16 = var9.getInt(var15, 0);
        StringBuilder var17 = new StringBuilder("token_");
        StringBuilder var18 = var17.append(var5);
        String var19 = var17.toString();
        String var20 = var9.getString(var19, 0);
        if (var16 != null && var16 != 0) {
            // jump to target [offset 4]
        }
        int var24 = c0.z0(var16);
        a var25 = a.a();
        String var26 = var25.b(i.Z0);
        String var27 = var10.a(var24, var26, var20);
        if (var16 >= 4) {
            // jump to target [offset 30]
        }
        if (var16 == null || var16 == 0) {
            // jump to target [offset 16]
        }
        if (var20 == null || var20 == 0) {
            // jump to target [offset 14]
        }
        boolean var37 = v.j(var20, var27);
        if (var37 != null && var37 != 0) {
            // jump to target [offset 20]
        }
        SharedPreferences$Editor var41 = var9.edit();
        c0.E0(var41, var10, var5, var27, var11, var12);
        var41.apply();
        StringBuilder var44 = new StringBuilder("apihost_");
        StringBuilder var45 = var44.append(var5);
        String var46 = var44.toString();
        String var47 = var9.getString(var46, 0);
        boolean var48 = TextUtils.isEmpty(var27);
        if (var48 != null && var48 != 0) {
            // jump to target [offset 8]
        }
        boolean var52 = TextUtils.isEmpty(var47);
        if (var52 == null || var52 == 0) {
            // jump to target [offset 7]
        }
        a$a var56 = o.a();
        c var57 = e.c(var27);
        a$a var58 = var56.b(var57);
        a$a var59 = var58.c(var47);
        a var60 = var59.a();
        h var61 = var60.j();
        c0$b var62 = new c0$b(this, var60, var5, p1, var6, var7, p2, p0);
        var61.f0(var62);
        return;
        this.F0(0, 0);
        this.g0(p2, 0, 0);
        return;
        this.F0(0, 0);
        this.g0(p2, 0, 0);
        return;
    }

    public boolean J() {
        return 0;
    }

    public void K(j p0, k0 p1, String p2, long p3, Long p4, a0 p5, boolean p6, c p7, i p8) {
        this.H0(p0, p1, p2, p3, p4, p4, 0, p7, p8);
        return;
    }

    public void L(j p0, j p1, c p2, i p3) {
        boolean var1 = p0.h();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 64]
        }
        this.t0();
        String var6 = p0.v();
        String var7 = this.w0(var6);
        String var8 = p1.v();
        String var9 = this.w0(var8);
        h var10 = this.h.d(var7, var9, 0);
        Object var11 = var10.execute();
        if (var11 == null || var11 == 0) {
            // jump to target [offset 15]
        }
        if (p3 == null || p3 == 0) {
            // jump to target [offset 12]
        }
        long var18 = p0.i();
        p3.a(var18, var11, var18, var11);
        return;
        return;
        j var22 = new j("No copied file");
        throw var22;
        j var24 = this.u0("copyFile", var22);
        throw var24;
        e.n();
        return;
    }

    public void M(j p0, j p1, c p2, i p3) {
        boolean var1 = p1.h();
        b.a(var1);
        boolean var3 = p0.h();
        if (var3 == null || var3 == 0) {
            // jump to target [offset 80]
        }
        this.t0();
        String var8 = p0.v();
        String var9 = this.w0(var8);
        String var10 = p1.v();
        String var11 = this.w0(var10);
        boolean var12 = p0.isDirectory();
        if (var12 == null || var12 == 0) {
            // jump to target [offset 25]
        }
        h var16 = this.h.c(var9, var11);
        Object var17 = var16.execute();
        if (var17 == null || var17 == 0) {
            // jump to target [offset 3]
        }
        j var21 = new j("No moved Folder");
        throw var21;
        h var23 = this.h.i(var9, "No moved Folder");
        Object var24 = var23.execute();
        if (var24 == null || var24 == 0) {
            // jump to target [offset 3]
        }
        return;
        j var29 = new j("No moved file");
        throw var29;
        j var31 = this.u0("moveFile", var29);
        throw var31;
        e.n();
        return;
    }

    public boolean N(j p0) {
        boolean var1 = this.a();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        String var6 = p0.v();
        String var7 = this.w0(var6);
        h var8 = this.h.n(var7);
        Object var9 = var8.execute();
        if (var9 != null && var9 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        String var14 = p0.s();
        String var15 = var9.name();
        boolean var16 = var14.equals(var15);
        if (var16 != null && var16 != 0) {
            // jump to target [offset 6]
        }
        boolean var20 = var9.delete();
        return 0;
        return 1;
        return 0;
    }

    public boolean O(j p0) {
        boolean var1 = this.a();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var6 = p0.h();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        String var11 = p0.K();
        String var12 = this.w0(var11);
        String var13 = p0.s();
        h var14 = this.h.a(var12, var13, l.a, w.c);
        Object var15 = var14.execute();
        if (var15 != null && var15 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        String var20 = p0.s();
        String var21 = var15.name();
        boolean var22 = var20.equals(var21);
        if (var22 != null && var22 != 0) {
            // jump to target [offset 6]
        }
        boolean var26 = var15.delete();
        return 0;
        return 1;
        return 0;
    }

    public boolean P() {
        return 1;
    }

    public void Q(j p0) {
        this.v0(p0, 0);
        return;
    }

    public boolean R(j p0, j p1) {
        return 1;
    }

    public boolean a() {
        if (this.h == null || this.h == 0) {
            // jump to target [offset 4]
        }
        return 0;
        throw 0;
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
            // jump to target [offset 6]
        }
        this.o(p0, p1, p2, p3, p4, p5);
        return;
        this.t0();
        this.o(p0, p1, p2, p3, p4, p5);
        return;
    }

    public void m0(j p0, k0 p1, String p2, long p3, Long p4, a0 p5, boolean p6, c p7, i p8) {
        this.H0(p0, p1, p2, p3, p4, p4, 1, p7, p8);
        return;
    }

    public s1 z() {
        this.t0();
        h var2 = this.h.j();
        Object var3 = var2.execute();
        if (var3 == null || var3 == 0) {
            // jump to target [offset 20]
        }
        long var7 = var3.a();
        long var8 = var3.c();
        s1 var9 = new s1(var7, r3, var8, r5);
        return var9;
        j var11 = new j("No pCloud user info");
        throw var11;
        j var13 = this.u0("getStorageSpace", var11);
        throw var13;
        throw var13;
    }
}
