// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.file.m (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import androidx.fragment.app.Fragment;
import ax.c7.h;
import ax.c7.i;
import ax.kf.a;
import ax.lf.c;
import ax.q7.c;
import ax.w6.j;
import ax.x6.a0;
import ax.x6.g1;
import ax.x6.h0;
import ax.x6.k0;
import ax.x6.s1;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.logging.Logger;

public class m extends i {

    private static final Logger n;
    private static m$c o;
    private a h;
    private String i;
    private boolean j;
    private ConcurrentHashMap k;
    private ConcurrentHashMap l;
    private m$e m;

    static {
        Logger var1 = Logger.getLogger("FileManager.GoogleDriveFileHelper");
        m.n = var1;
        return;
    }

    public m() {
        super();
        ConcurrentHashMap var2 = new ConcurrentHashMap();
        this.k = var2;
        ConcurrentHashMap var4 = new ConcurrentHashMap();
        this.l = var4;
        return;
    }

    private String A0(String p0) {
        String var1 = p0.replace("'", "\\'");
        return var1;
    }

    private String B0() {
        Context var1 = this.p();
        SharedPreferences var2 = var1.getSharedPreferences("GoogleDrivePrefs", 0);
        int var3 = this.t();
        g1 var4 = new g1(i.W0);
        String var5 = m.E0(var2, var4, var3, "account_name_");
        return var5;
    }

    private HashSet C0(ArrayList p0, String p1) {
        Stack var1 = new Stack();
        HashSet var2 = new HashSet();
        boolean var3 = var2.add(p1);
        boolean var4 = var1.add(p1);
        int var5 = var1.size();
        if (var5 <= 0) {
            // jump to target [offset 50]
        }
        Object var9 = var1.pop();
        int var10 = p0.size();
        if (0 >= var10) {
            // jump to target [offset -17]
        }
        Object var14 = p0.get(0);
        boolean var15 = var14.b.equals(var9);
        if (var15 == null || var15 == 0) {
            // jump to target [offset -16]
        }
        String var19 = var14.a.m();
        boolean var20 = var2.add(var19);
        String var21 = var14.a.m();
        boolean var22 = var1.add(var21);
        return var2;
    }

    private static String E0(SharedPreferences p0, g1 p1, int p2, String p3) {
        int var1 = i.d("version_", p2, p0, 0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 25]
        }
        StringBuilder var5 = new StringBuilder();
        StringBuilder var6 = var5.append(p3);
        StringBuilder var7 = var5.append(p2);
        String var8 = var5.toString();
        String var9 = p0.getString(var8, 0);
        m.N0(p0, p1, p2);
        return var9;
        int var12 = m.F0(var5);
        a var13 = a.a();
        String var14 = var13.b(i.W0);
        StringBuilder var15 = new StringBuilder();
        StringBuilder var16 = var15.append(var9);
        StringBuilder var17 = var15.append(p2);
        String var18 = var15.toString();
        String var19 = p0.getString(var18, 0);
        String var20 = p1.a(var12, var14, var19);
        return var20;
    }

    private static int F0(int p0) {
        if (p0 == 3) {
            // jump to target [offset 27]
        }
        if (p0 != 4) {
            // jump to target [offset 3]
        }
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        StringBuilder var11 = new StringBuilder("invalid pref version:");
        StringBuilder var12 = var11.append(p0);
        String var13 = var11.toString();
        b.g(var13);
        return 0;
    }

    private String G0(h0 p0) {
        boolean var1 = p0.g();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 23]
        }
        c var5 = p0.X();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 17]
        }
        c$f var9 = var5.r();
        if (var9 == null || var9 == 0) {
            // jump to target [offset 11]
        }
        c$f var13 = var5.r();
        String var14 = var13.k();
        if (0 != null && 0 != 0) {
            // jump to target [offset 7]
        }
        String var18 = p0.n();
        return var18;
        return 0;
    }

    private String H0(c p0) {
        List var1 = p0.q();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 31]
        }
        List var5 = p0.q();
        int var6 = var5.size();
        if (var6 <= 0) {
            // jump to target [offset 21]
        }
        List var10 = p0.q();
        Object var11 = var10.get(0);
        boolean var12 = this.M0(var11);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 3]
        }
        return "root";
        return var11;
        return "root";
    }

    public static m$c I0(Context p0) {
        if (m.o != null && m.o != 0) {
            // jump to target [offset 13]
        }
        Context var4 = p0.getApplicationContext();
        m$c var5 = new m$c(var4);
        m.o = var5;
        return var5;
    }

    private String J0(j p0) {
        String var1 = p0.Y();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 24]
        }
        String var5 = p0.K();
        j var6 = this.A(var5);
        boolean var7 = var6.h();
        if (var7 != null && var7 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        String var12 = this.G0(0);
        String var13 = this.w0(var12);
        return var13;
    }

    private h0 K0(c p0, String p1, String p2, String p3) {
        List var1 = p0.q();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 147]
        }
        List var5 = p0.q();
        int var6 = var5.size();
        if (var6 <= 0) {
            // jump to target [offset 137]
        }
        List var10 = p0.q();
        Object var11 = var10.get(0);
        boolean var12 = this.M0(var11);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 10]
        }
        h0 var16 = new h0(this, "/");
        return var16;
        if (p3 == null || p3 == 0) {
            // jump to target [offset 11]
        }
        boolean var21 = p3.equals(var16);
        if (var21 == null || var21 == 0) {
            // jump to target [offset 5]
        }
        Object var25 = this.l.get("/");
        if (var25 == null || var25 == 0) {
            // jump to target [offset 19]
        }
        boolean var29 = this.k.containsKey(var25);
        if (var29 == null || var29 == 0) {
            // jump to target [offset 11]
        }
        Object var33 = this.k.get(var25);
        return var33;
        a$c var35 = this.h.n();
        a$c$c var36 = var35.d(var33);
        a$c$c var37 = var36.A("kind,id,name,mimeType,parents,capabilities/canDownload,capabilities/canEdit,size,modifiedTime,createdTime,webContentLink,thumbnailLink,webViewLink,shortcutDetails,trashed");
        Object var38 = var37.execute();
        h0 var39 = this.K0(var38, "/", p2, p3);
        String var40 = var39.v();
        String var41 = m.S0(var38);
        String var42 = h1.R(var40, var41);
        String var43 = var39.n();
        String var44 = this.G0(var39);
        h0 var45 = new h0(this, var43, var44, var38, var42);
        Object var46 = this.k.put(var42, var45);
        String var47 = var45.n();
        String var48 = var45.v();
        Object var49 = this.l.put(var47, var48);
        return var45;
        h0 var51 = this.y0();
        return var51;
    }

    private String L0(ArrayList p0, String p1, String p2, String p3, String p4) {
        StringBuilder var1 = new StringBuilder();
        if (p1 == null || p1 == 0) {
            // jump to target [offset 112]
        }
        boolean var5 = p1.equals(p4);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 6]
        }
        StringBuilder var9 = var1.insert(0, p3);
        int var10 = p0.size();
        if (0 >= var10) {
            // jump to target [offset 37]
        }
        Object var14 = p0.get(0);
        String var15 = var14.a.m();
        boolean var16 = p1.equals(var15);
        if (var16 == null || var16 == 0) {
            // jump to target [offset -22]
        }
        String var20 = var14.a.p();
        StringBuilder var21 = var1.insert(0, var20);
        StringBuilder var22 = var1.insert(0, "/");
        if (p1 != null && p1 != 0) {
            // jump to target [offset 6]
        }
        b.e("what case is this?");
        boolean var27 = p1.equals(this.i);
        if (var27 != null && var27 != 0) {
            // jump to target [offset 40]
        }
        boolean var31 = p1.equals("root");
        if (var31 == null || var31 == 0) {
            // jump to target [offset 3]
        }
        boolean var35 = "no-parent-id".equals(p1);
        if (var35 == null || var35 == 0) {
            // jump to target [offset 11]
        }
        StringBuilder var39 = var1.insert(0, ".hidden-system-folder");
        StringBuilder var40 = var1.insert(0, "/");
        boolean var41 = p1.equals(p1);
        if (var41 == null || var41 == 0) {
            // jump to target [offset 6]
        }
        b.e("what case is this?");
        int var46 = var1.length();
        if (var46 != null && var46 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        String var51 = var1.toString();
        return var51;
    }

    private boolean M0(String p0) {
        boolean var1 = "root".equals(p0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 15]
        }
        if (this.i == null || this.i == 0) {
            // jump to target [offset 9]
        }
        boolean var8 = this.i.equals(p0);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    private static void N0(SharedPreferences p0, g1 p1, int p2) {
        StringBuilder var1 = new StringBuilder("version_");
        StringBuilder var2 = var1.append(p2);
        String var3 = var1.toString();
        int var4 = p0.getInt(var3, 0);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 4]
        }
        return;
        StringBuilder var9 = new StringBuilder("account_name_");
        StringBuilder var10 = var9.append(p2);
        String var11 = var9.toString();
        String var12 = p0.getString(var11, 0);
        if (var12 != null && var12 != 0) {
            // jump to target [offset 4]
        }
        return;
        String var17 = m.z0(p1, var12);
        boolean var18 = var12.equals(var17);
        if (var18 == null || var18 == 0) {
            // jump to target [offset 4]
        }
        return;
        SharedPreferences$Editor var23 = p0.edit();
        StringBuilder var24 = new StringBuilder("version_");
        StringBuilder var25 = var24.append(p2);
        String var26 = var24.toString();
        SharedPreferences$Editor var27 = var23.putInt(var26, 4);
        StringBuilder var28 = new StringBuilder("account_name_");
        StringBuilder var29 = var28.append(p2);
        String var30 = var28.toString();
        SharedPreferences$Editor var31 = var27.putString(var30, var17);
        StringBuilder var32 = new StringBuilder("display_name_");
        StringBuilder var33 = var32.append(p2);
        String var34 = var32.toString();
        SharedPreferences$Editor var35 = var31.remove(var34);
        var35.apply();
        return;
        throw var35;
    }

    public static String O0(String p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        String var5 = 0.replace(47, 95);
        return var5;
    }

    private List Q0(String p0) {
        ArrayList var1 = new ArrayList();
        a$c var2 = this.h.n();
        a$c$d var3 = var2.e();
        a$c$d var4 = var3.B("nextPageToken, files(kind,id,name,mimeType,parents,capabilities/canDownload,capabilities/canEdit,size,modifiedTime,createdTime,webContentLink,thumbnailLink,webViewLink,shortcutDeta");
        a$c$d var5 = var4.D(p0);
        Object var6 = var5.execute();
        List var7 = var6.k();
        Iterator var8 = var7.iterator();
        boolean var9 = var8.hasNext();
        if (var9 == null || var9 == 0) {
            // jump to target [offset 16]
        }
        Object var13 = var8.next();
        boolean var14 = var1.add(var13);
        String var15 = var6.l();
        a$c$d var16 = var5.C(var15);
        var15.printStackTrace();
        a$c$d var18 = var5.C(0);
        String var19 = var5.z();
        if (var19 == null || var19 == 0) {
            // jump to target [offset 12]
        }
        String var23 = var5.z();
        int var24 = var23.length();
        if (var24 > 0) {
            // jump to target [offset -63]
        }
        return var1;
        throw var5;
    }

    private void R0(String p0) {
        Set var1 = this.k.keySet();
        Iterator var2 = var1.iterator();
        boolean var3 = var2.hasNext();
        if (var3 == null || var3 == 0) {
            // jump to target [offset 20]
        }
        Object var7 = var2.next();
        boolean var8 = var7.startsWith(p0);
        if (var8 == null || var8 == 0) {
            // jump to target [offset -16]
        }
        Object var12 = this.k.remove(var7);
        return;
    }

    public static String S0(c p0) {
        String var1 = p0.p();
        String var2 = m.O0(var1);
        return var2;
    }

    private void T0(j p0, k0 p1, String p2, long p3, Long p4, boolean p5, boolean p6, c p7, i p8) {
        c var1 = new c();
        String var2 = p0.s();
        c var3 = var1.z(var2);
        c var4 = var1.x(p2);
        if (p4 == null || p4 == 0) {
            // jump to target [offset 22]
        }
        long var8 = p4.longValue();
        if (r4 <= 0) {
            // jump to target [offset 14]
        }
        long var12 = p4.longValue();
        i var13 = new i(var12, r8);
        c var14 = var1.y(var13);
        if (p6 == null || p6 == 0) {
            // jump to target [offset 10]
        }
        String var18 = p0.n();
        if (var18 == null || var18 == 0) {
            // jump to target [offset 4]
        }
        InputStream var22 = p1.b();
        BufferedInputStream var23 = new BufferedInputStream(var22);
        y var24 = new y(p2, var23);
        if (r0 == null || r0 == 0) {
            // jump to target [offset 22]
        }
        y var28 = var24.h(p3, r6);
        y var29 = var24.g(0);
        if (0 == null || 0 == 0) {
            // jump to target [offset 19]
        }
        String var33 = this.G0(r0);
        a$c var34 = this.h.n();
        a$c$e var35 = var34.g(var33, var1, var24);
        String var36 = this.J0(var35);
        if (var36 == null || var36 == 0) {
            // jump to target [offset 127]
        }
        List var40 = Arrays.asList(var36);
        c var41 = var1.A(var40);
        a$c var42 = this.h.n();
        a$c$b var43 = var42.c(var1, var24);
        if (p4 == null || p4 == 0) {
            // jump to target [offset 17]
        }
        long var47 = p4.longValue();
        if (0 <= 0) {
            // jump to target [offset 9]
        }
        b var51 = var43.x("setModifiedDate", Boolean.TRUE);
        b var52 = var43.m();
        b var53 = var52.n(0);
        b var54 = var52.m(1048576);
        m$a var55 = new m$a(this, p7, var22, p8, p3, r6);
        b var56 = var52.s(var55);
        Object var57 = var43.execute();
        if (p7 == null || p7 == 0) {
            // jump to target [offset 27]
        }
        boolean var61 = p7.isCancelled();
        if (var61 != null && var61 != 0) {
            // jump to target [offset 3]
        }
        a var65 = new a();
        throw var65;
        if (var55 == null || var55 == 0) {
            // jump to target [offset 8]
        }
        if (var22 == null || var22 == 0) {
            // jump to target [offset 5]
        }
        var22.close();
        return;
        j var75 = new j("GoogleDrive insert() returns null");
        throw var75;
        j var77 = new j("Dst parent not found");
        throw var77;
        if (p7 == null || p7 == 0) {
            // jump to target [offset 14]
        }
        boolean var82 = p7.isCancelled();
        if (var82 == null || var82 == 0) {
            // jump to target [offset 8]
        }
        a var86 = new a();
        throw var86;
        j var88 = this.x0("googledrive write file", var86);
        throw var88;
        if ("GoogleDrive insert() returns null" == null || "GoogleDrive insert() returns null" == 0) {
            // jump to target [offset 5]
        }
        "GoogleDrive insert() returns null".close();
        throw var88;
    }

    public static a n0(m p0) {
        return p0.h;
    }

    public static a o0(m p0, a p1) {
        p0.h = p1;
        return p1;
    }

    public static String p0(m p0, String p1) {
        p0.i = p1;
        return p1;
    }

    public static Logger q0() {
        return m.n;
    }

    public static boolean r0(m p0, boolean p1) {
        p0.j = p1;
        return p1;
    }

    public static String s0(SharedPreferences p0, g1 p1, int p2, String p3) {
        String var1 = m.E0(p0, p1, p2, p3);
        return var1;
    }

    public static String t0(g1 p0, String p1) {
        String var1 = m.z0(p0, p1);
        return var1;
    }

    private ArrayList u0() {
        ArrayList var1 = new ArrayList();
        a$c var2 = this.h.n();
        a$c$d var3 = var2.e();
        a$c$d var4 = var3.B("nextPageToken, files(id,name,parents)");
        a$c$d var5 = var4.D("trashed = false and mimeType = 'application/vnd.google-apps.folder'");
        Object var6 = var5.execute();
        List var7 = var6.k();
        Iterator var8 = var7.iterator();
        boolean var9 = var8.hasNext();
        if (var9 == null || var9 == 0) {
            // jump to target [offset 93]
        }
        Object var13 = var8.next();
        List var14 = var13.q();
        if (var14 == null || var14 == 0) {
            // jump to target [offset 57]
        }
        int var18 = var14.size();
        if (var18 != null && var18 != 0) {
            // jump to target [offset 3]
        }
        int var22 = var14.size();
        if (var22 != 1) {
            // jump to target [offset 11]
        }
        Object var26 = var14.get(0);
        StringBuilder var27 = new StringBuilder();
        StringBuilder var28 = var27.append("parent:");
        int var29 = var26.size();
        StringBuilder var30 = var27.append(var29);
        String var31 = var27.toString();
        b.g(var31);
        Object var33 = var26.get(0);
        if ("no-parent-id" == null || "no-parent-id" == 0) {
            // jump to target [offset 18]
        }
        String var37 = var13.m();
        if (var37 != null && var37 != 0) {
            // jump to target [offset 3]
        }
        m$d var41 = new m$d(var13, "no-parent-id");
        boolean var42 = var1.add(var41);
        b.f();
        String var44 = var6.l();
        a$c$d var45 = var5.C(var44);
        var44.printStackTrace();
        a$c$d var47 = var5.C(0);
        String var48 = var5.z();
        if (var48 == null || var48 == 0) {
            // jump to target [offset 12]
        }
        String var52 = var5.z();
        int var53 = var52.length();
        if (var53 > 0) {
            // jump to target [offset -140]
        }
        return var1;
    }

    private String v0(h0 p0) {
        String var1 = p0.n();
        String var2 = this.w0(var1);
        return var2;
    }

    private String w0(String p0) {
        return p0;
    }

    private j x0(String p0, Exception p1) {
        if ((p1 instanceof b) == null || (p1 instanceof b) == 0) {
            // jump to target [offset 152]
        }
        int var4 = p1.b();
        if (var4 != 403) {
            // jump to target [offset 91]
        }
        a var8 = p1.e();
        if (var8 == null || var8 == 0) {
            // jump to target [offset 85]
        }
        a var12 = p1.e();
        List var13 = var12.k();
        if (var13 == null || var13 == 0) {
            // jump to target [offset 174]
        }
        Iterator var17 = var13.iterator();
        boolean var18 = var17.hasNext();
        if (var18 == null || var18 == 0) {
            // jump to target [offset 164]
        }
        Object var22 = var17.next();
        String var23 = var22.k();
        boolean var24 = "quotaExceeded".equals(var23);
        if (var24 != null && var24 != 0) {
            // jump to target [offset 41]
        }
        boolean var28 = "storageQuotaExceeded".equals(var23);
        if (var28 == null || var28 == 0) {
            // jump to target [offset 3]
        }
        boolean var32 = "forbidden".equals(var23);
        if (var32 != null && var32 != 0) {
            // jump to target [offset 18]
        }
        boolean var36 = "insufficientPermissions".equals(var23);
        if (var36 != null && var36 != 0) {
            // jump to target [offset 10]
        }
        boolean var40 = "insufficientParentPermissions".equals(var23);
        if (var40 == null || var40 == 0) {
            // jump to target [offset -55]
        }
        e var44 = new e(p1);
        return var44;
        s var46 = new s(p1);
        return var46;
        if (var4 != var40) {
            // jump to target [offset 99]
        }
        a var51 = var17.e();
        if (var51 == null || var51 == 0) {
            // jump to target [offset 93]
        }
        a var55 = var17.e();
        List var56 = var55.k();
        if (var56 == null || var56 == 0) {
            // jump to target [offset 83]
        }
        Iterator var60 = var56.iterator();
        boolean var61 = var60.hasNext();
        if (var61 == null || var61 == 0) {
            // jump to target [offset 73]
        }
        Object var65 = var60.next();
        String var66 = var65.k();
        boolean var67 = "notFound".equals(var66);
        if (var67 == null || var67 == 0) {
            // jump to target [offset -22]
        }
        t var71 = new t(p1);
        return var71;
        if ((p1 instanceof t) == null || (p1 instanceof t) == 0) {
            // jump to target [offset 45]
        }
        String var76 = p1.c();
        int var77 = p1.b();
        if (var77 != "notFound") {
            // jump to target [offset 16]
        }
        boolean var81 = "Forbidden".equalsIgnoreCase(var76);
        if (var81 == null || var81 == 0) {
            // jump to target [offset 8]
        }
        e var85 = new e(p1);
        return var85;
        if (var77 != var67) {
            // jump to target [offset 16]
        }
        boolean var90 = "Not Found".equalsIgnoreCase(var76);
        if (var90 == null || var90 == 0) {
            // jump to target [offset 8]
        }
        t var94 = new t(p1);
        return var94;
        String var96 = p1.getMessage();
        if (var96 == null || var96 == 0) {
            // jump to target [offset 20]
        }
        String var100 = p1.getMessage();
        boolean var101 = var100.startsWith("NetworkError");
        if (var101 == null || var101 == 0) {
            // jump to target [offset 8]
        }
        q var105 = new q(p1);
        return var105;
        j var107 = d.b(var105, p1);
        return var107;
    }

    private h0 y0() {
        h0 var1 = new h0(this, "/.hidden-system-folder", 1, 1);
        return var1;
    }

    private static String z0(g1 p0, String p1) {
        a var1 = a.a();
        String var2 = var1.b(i.W0);
        String var3 = p0.e(var2, p1);
        return var3;
    }

    public j A(String p0) {
        if (this.h == null || this.h == 0) {
            // jump to target [offset 344]
        }
        boolean var4 = this.k.containsKey(p0);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 11]
        }
        Object var8 = this.k.get(p0);
        return var8;
        boolean var10 = h1.a.equals(var8);
        if (var10 == null || var10 == 0) {
            // jump to target [offset 8]
        }
        h0 var14 = new h0(this, var8);
        return var14;
        boolean var16 = "/.hidden-system-folder".equals(var8);
        if (var16 == null || var16 == 0) {
            // jump to target [offset 7]
        }
        h0 var20 = this.y0();
        return var20;
        String var22 = h1.s(var20);
        j var23 = this.A(var22);
        String var24 = h1.h(var20);
        String var25 = this.A0(var24);
        boolean var26 = var23.h();
        if (var26 == null || var26 == 0) {
            // jump to target [offset 231]
        }
        boolean var30 = var23.isDirectory();
        if (var30 == null || var30 == 0) {
            // jump to target [offset 225]
        }
        String var34 = this.G0(var23);
        StringBuilder var35 = new StringBuilder(var14);
        StringBuilder var36 = var35.append(var34);
        StringBuilder var37 = var35.append("' in parents and name = '");
        StringBuilder var38 = var35.append(var25);
        StringBuilder var39 = var35.append("' and trashed = false");
        String var40 = var35.toString();
        List var41 = this.Q0(var40);
        if (var41 == null || var41 == 0) {
            // jump to target [offset 69]
        }
        int var45 = var41.size();
        if (var45 <= 0) {
            // jump to target [offset 63]
        }
        Object var49 = var41.get(0);
        String var50 = var23.n();
        String var51 = this.G0(var23);
        h0 var52 = new h0(this, var50, var51, var49, var20);
        boolean var53 = var52.isDirectory();
        if (var53 == null || var53 == 0) {
            // jump to target [offset 33]
        }
        Object var57 = this.k.put(var20, var52);
        String var58 = var52.n();
        String var59 = var52.v();
        Object var60 = this.l.put(var58, var59);
        return var52;
        return var52;
        boolean var63 = var52.contains("_");
        if (var63 == null || var63 == 0) {
            // jump to target [offset 100]
        }
        StringBuilder var67 = new StringBuilder(var58);
        StringBuilder var68 = var67.append(var50);
        StringBuilder var69 = var67.append("' in parents and trashed = false");
        String var70 = var67.toString();
        List var71 = this.Q0(var70);
        if (var71 == null || var71 == 0) {
            // jump to target [offset 77]
        }
        int var75 = var71.size();
        if (var75 <= 0) {
            // jump to target [offset 71]
        }
        Iterator var79 = var71.iterator();
        boolean var80 = var79.hasNext();
        if (var80 == null || var80 == 0) {
            // jump to target [offset 61]
        }
        Object var84 = var79.next();
        String var85 = m.S0(var84);
        boolean var86 = var85.equals(var52);
        if (var86 == null || var86 == 0) {
            // jump to target [offset -21]
        }
        String var90 = var59.n();
        String var91 = this.G0(var59);
        h0 var92 = new h0(this, var90, var91, var84, var58);
        boolean var93 = var92.isDirectory();
        if (var93 == null || var93 == 0) {
            // jump to target [offset 20]
        }
        Object var97 = this.k.put(var58, var92);
        String var98 = var92.n();
        String var99 = var92.v();
        Object var100 = this.l.put(var98, var99);
        return var92;
        String var102 = var98.n();
        String var103 = this.G0(var98);
        h0 var104 = new h0(this, var102, var103, var58);
        return var104;
        h0 var106 = new h0(this, var104);
        return var106;
        var106.printStackTrace();
        j var109 = this.x0("GoogleDrive getFileInfo", var106);
        throw var109;
        b var111 = c.h();
        b var112 = var111.f();
        b var113 = var112.b("GoogleDrive queryFiles null");
        b var114 = var113.l(var109);
        var114.h();
        j var116 = this.x0("GoogleDrive getFileInfo null", var109);
        throw var116;
        h var118 = new h("Service is not connected!");
        throw var118;
    }

    public InputStream B(String p0, String p1, String p2) {
        if (p2 == null || p2 == 0) {
            // jump to target [offset 21]
        }
        boolean var4 = p2.startsWith("url=");
        if (var4 != null && var4 != 0) {
            // jump to target [offset 3]
        }
        String var8 = p2.substring(4);
        j var9 = this.A(var8);
        String var10 = var9.Z();
        if (var10 != null && var10 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        String var15 = var9.Z();
        q var16 = this.h.e();
        g var17 = new g(var15);
        p var18 = var16.a(var17);
        s var19 = var18.b();
        ByteArrayOutputStream var20 = new ByteArrayOutputStream();
        var19.b(var20);
        byte[] var22 = var20.toByteArray();
        ByteArrayInputStream var23 = new ByteArrayInputStream(var22);
        return var23;
        var23.printStackTrace();
        return 0;
    }

    public boolean C(j p0) {
        return 1;
    }

    public List D(j p0, i$f p1) {
        boolean var1 = p0.h();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 79]
        }
        String var5 = p0.v();
        boolean var6 = "/.hidden-system-folder".equals(var5);
        if (var6 != null && var6 != 0) {
            // jump to target [offset 61]
        }
        boolean var10 = p0.isDirectory();
        b.c(var10);
        List var12 = this.D0(p0);
        Iterator var13 = var12.iterator();
        boolean var14 = var13.hasNext();
        if (var14 == null || var14 == 0) {
            // jump to target [offset 37]
        }
        Object var18 = var13.next();
        boolean var19 = var18.isDirectory();
        if (var19 == null || var19 == 0) {
            // jump to target [offset -16]
        }
        String var23 = var18.v();
        Object var24 = this.k.put(var23, var18);
        String var25 = var18.n();
        String var26 = var18.v();
        Object var27 = this.l.put(var25, var26);
        return var12;
        e var29 = new e();
        throw var29;
        e.n();
        return 0;
    }

    public List D0(h0 p0) {
        ArrayList var1 = new ArrayList();
        String var2 = this.G0(p0);
        boolean var3 = this.a();
        if (var3 == null || var3 == 0) {
            // jump to target [offset 191]
        }
        a$c var7 = this.h.n();
        a$c$d var8 = var7.e();
        a$c$d var9 = var8.B("nextPageToken, files(kind,id,name,mimeType,parents,capabilities/canDownload,capabilities/canEdit,size,modifiedTime,createdTime,webContentLink,thumbnailLink,webViewLink,shortcutDeta");
        StringBuilder var10 = new StringBuilder("'");
        StringBuilder var11 = var10.append(var2);
        StringBuilder var12 = var10.append("' in parents and trashed = false");
        String var13 = var10.toString();
        a$c$d var14 = var9.D(var13);
        Object var15 = var14.execute();
        List var16 = var15.k();
        Iterator var17 = var16.iterator();
        boolean var18 = var17.hasNext();
        if (var18 == null || var18 == 0) {
            // jump to target [offset 52]
        }
        Object var22 = var17.next();
        String var23 = p0.n();
        String var24 = this.G0(p0);
        String var25 = p0.v();
        String var26 = m.S0(var22);
        String var27 = h1.R(var25, var26);
        h0 var28 = new h0(this, var23, var24, var22, var27);
        boolean var29 = var1.add(var28);
        String var30 = var15.l();
        a$c$d var31 = var14.C(var30);
        String var32 = var14.z();
        if (var32 == null || var32 == 0) {
            // jump to target [offset 70]
        }
        String var36 = var14.z();
        int var37 = var36.length();
        if (var37 > 0) {
            // jump to target [offset -91]
        }
        b var41 = c.h();
        b var42 = var41.f();
        b var43 = var42.d("GoogleDrive: getChildFileList : OOM");
        b var44 = var43.l(var14);
        var44.h();
        g.m(var14);
        return 0;
        b var48 = c.h();
        b var49 = var48.f();
        b var50 = var49.d("GoogleDrive: getChildFileList");
        b var51 = var50.l(var14);
        var51.h();
        g.m(var14);
        return 0;
        j var55 = this.x0("GD getChildList", var14);
        throw var55;
        return "GoogleDrive: getChildFileList";
    }

    public int E(String p0, String p1) {
        return -1;
    }

    public String F(j p0) {
        String var1 = p0.Z();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        StringBuilder var6 = new StringBuilder("url=");
        String var7 = p0.Z();
        String var8 = Uri.encode(var7);
        StringBuilder var9 = var6.append(var8);
        String var10 = var6.toString();
        boolean var11 = d0.N(p0);
        if (var11 == null || var11 == 0) {
            // jump to target [offset 7]
        }
        String var15 = e0.g0(p0, var10);
        return var15;
        return 0;
    }

    public void G(j p0) {
        if (this.h == null || this.h == 0) {
            // jump to target [offset 67]
        }
        boolean var4 = p0.h();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 41]
        }
        String var8 = p0.v();
        this.R0(var8);
        c var10 = new c();
        c var11 = var10.B(Boolean.TRUE);
        a$c var12 = this.h.n();
        String var13 = p0.n();
        a$c$e var14 = var12.f(var13, var10);
        Object var15 = var14.execute();
        return;
        t var17 = new t();
        throw var17;
        g.m(var17);
        return;
        var17.printStackTrace();
        j var22 = this.x0("GoogleDrive deleteFileRecursively", var17);
        throw var22;
        h var24 = new h("Service is not connected!");
        throw var24;
    }

    public InputStream H(j p0, long p1) {
        if (this.h == null || this.h == 0) {
            // jump to target [offset 103]
        }
        c var4 = p0.X();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 60]
        }
        String var8 = this.G0(p0);
        a$c var9 = this.h.n();
        a$c$c var10 = var9.d(var8);
        if (r3 == null || r3 == 0) {
            // jump to target [offset 33]
        }
        m var14 = var10.n();
        StringBuilder var15 = new StringBuilder("bytes=");
        StringBuilder var16 = var15.append(p1, r7);
        StringBuilder var17 = var15.append("-");
        String var18 = var15.toString();
        m var19 = var14.H(var18);
        InputStream var20 = var10.i();
        return var20;
        StringBuilder var22 = new StringBuilder(var14);
        boolean var23 = var20.h();
        StringBuilder var24 = var22.append(var23);
        String var25 = var22.toString();
        j var26 = new j(var25);
        throw var26;
        g.m(var25);
        return 0;
        j var30 = this.x0("googledrive getInputstream", 0);
        throw var30;
        h var32 = new h("Service is not connected!");
        throw var32;
    }

    public void I(Activity p0, Fragment p1, c$a p2) {
        p2.H();
        String var2 = this.B0();
        m$e var3 = new m$e(this, p1, var2, p2);
        o var4 = var3.i(new Object[0]);
        this.m = var3;
        return;
    }

    public boolean J() {
        return 0;
    }

    public void K(j p0, k0 p1, String p2, long p3, Long p4, a0 p5, boolean p6, c p7, i p8) {
        boolean var1 = p0.h();
        b.a(var1);
        this.T0(p0, p1, p2, p3, r6, p4, p6, 0, p7, p8);
        return;
    }

    public void L(j p0, j p1, c p2, i p3) {
        boolean var1 = p1.h();
        b.a(var1);
        boolean var3 = p0.h();
        if (var3 == null || var3 == 0) {
            // jump to target [offset 125]
        }
        c var7 = new c();
        long var8 = p0.j();
        if (r5 < 0) {
            // jump to target [offset 10]
        }
        i var12 = new i(var8, r2);
        c var13 = var7.y(var12);
        String var14 = p1.s();
        c var15 = var7.z(var14);
        String var16 = p0.K();
        String var17 = p1.K();
        boolean var18 = var16.equals(var17);
        if (var18 != null && var18 != 0) {
            // jump to target [offset 26]
        }
        String var22 = this.J0(p1);
        if (var22 == null || var22 == 0) {
            // jump to target [offset 14]
        }
        List var26 = Arrays.asList(var22);
        c var27 = var7.A(var26);
        a.m("Dst parent not found");
        return;
        long var30 = "Dst parent not found".i();
        a$c var31 = this.h.n();
        String var32 = this.v0(p0);
        a$c$a var33 = var31.a(var32, var7);
        Object var34 = var33.execute();
        if (var34 == null || var34 == 0) {
            // jump to target [offset 13]
        }
        if (p3 == null || p3 == 0) {
            // jump to target [offset 10]
        }
        p3.a(var30, var26, var30, var26);
        return;
        return;
        j var44 = new j("GoogleDrive copy returns null");
        throw var44;
        j var46 = this.x0("GD copyFile", var44);
        throw var46;
        t var48 = new t("not existing source file");
        throw var48;
    }

    public void M(j p0, j p1, c p2, i p3) {
        boolean var1 = p1.h();
        b.a(var1);
        boolean var3 = p0.h();
        if (var3 == null || var3 == 0) {
            // jump to target [offset 145]
        }
        boolean var7 = p0.isDirectory();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 9]
        }
        String var11 = p0.v();
        this.R0(var11);
        long var13 = p0.i();
        c var14 = new c();
        long var15 = p0.j();
        i var16 = new i(var15, r4);
        c var17 = var14.y(var16);
        String var18 = p1.s();
        c var19 = var14.z(var18);
        a$c var20 = this.h.n();
        String var21 = this.v0(p0);
        a$c$e var22 = var20.f(var21, var14);
        String var23 = p0.K();
        String var24 = p1.K();
        boolean var25 = var23.equals(var24);
        if (var25 != null && var25 != 0) {
            // jump to target [offset 41]
        }
        String var29 = this.J0(p0);
        String var30 = this.J0(p1);
        if (var30 == null || var30 == 0) {
            // jump to target [offset 23]
        }
        if (var29 == null || var29 == 0) {
            // jump to target [offset 13]
        }
        a$c$e var37 = var22.A(var30);
        a$c$e var38 = var22.C(var29);
        j var39 = new j("Source parent does not exist");
        throw var39;
        j var41 = new j("Target parent does not exist");
        throw var41;
        a$c$e var43 = var22.B("name");
        Object var44 = var22.execute();
        if (var44 == null || var44 == 0) {
            // jump to target [offset 8]
        }
        if (p3 == null || p3 == 0) {
            // jump to target [offset 5]
        }
        p3.a(var13, r1, var13, r1);
        return;
        j var53 = new j("result is null");
        throw var53;
        j var55 = this.x0("GD moveFile", var53);
        throw var55;
        e.n();
        return;
    }

    public boolean N(j p0) {
        String var1 = p0.K();
        j var2 = this.A(var1);
        boolean var3 = var2.h();
        if (var3 != null && var3 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var8 = p0.h();
        if (var8 == null || var8 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        c var13 = new c();
        String var14 = p0.s();
        c var15 = var13.z(var14);
        c var16 = var13.x("application/vnd.google-apps.folder");
        String var17 = this.G0(var2);
        List var18 = Arrays.asList(var17);
        c var19 = var13.A(var18);
        a$c var20 = this.h.n();
        a$c$b var21 = var20.b(var13);
        Object var22 = var21.execute();
        if (var22 == null || var22 == 0) {
            // jump to target [offset 47]
        }
        String var26 = p0.v();
        String var27 = var2.n();
        String var28 = this.G0(var2);
        h0 var29 = new h0(this, var27, var28, var22, var26);
        Object var30 = this.k.put(var26, var29);
        String var31 = var29.n();
        String var32 = var29.v();
        Object var33 = this.l.put(var31, var32);
        return 1;
        return 0;
        var31.printStackTrace();
        return 0;
    }

    public boolean O(j p0) {
        String var1 = p0.K();
        j var2 = this.A(var1);
        boolean var3 = var2.h();
        if (var3 != null && var3 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var8 = p0.h();
        if (var8 == null || var8 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        c var13 = new c();
        String var14 = p0.s();
        c var15 = var13.z(var14);
        String var16 = p0.m();
        c var17 = var13.x(var16);
        String var18 = this.G0(var2);
        List var19 = Arrays.asList(var18);
        c var20 = var13.A(var19);
        a$c var21 = this.h.n();
        a$c$b var22 = var21.b(var13);
        Object var23 = var22.execute();
        if (var23 == null || var23 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
        1.printStackTrace();
        return 0;
    }

    public boolean P() {
        return 1;
    }

    public List P0(String p0, ArrayList p1, String p2, String p3, String p4) {
        ArrayList var1 = new ArrayList();
        a$c var2 = this.h.n();
        a$c$d var3 = var2.e();
        a$c$d var4 = var3.B("nextPageToken, files(kind,id,name,mimeType,parents,capabilities/canDownload,capabilities/canEdit,size,modifiedTime,createdTime,webContentLink,thumbnailLink,webViewLink,shortcutDeta");
        a$c$d var5 = var4.D(p0);
        Object var6 = var5.execute();
        List var7 = var6.k();
        Iterator var8 = var7.iterator();
        boolean var9 = var8.hasNext();
        if (var9 == null || var9 == 0) {
            // jump to target [offset 97]
        }
        Object var13 = var8.next();
        String var14 = this.H0(var13);
        if (p4 == null || p4 == 0) {
            // jump to target [offset 17]
        }
        boolean var18 = p4.equals(var14);
        if (var18 == null || var18 == 0) {
            // jump to target [offset 11]
        }
        if (0 != null && 0 != 0) {
            // jump to target [offset 25]
        }
        if (p1 == null || p1 == 0) {
            // jump to target [offset 23]
        }
        String var28 = this.L0(p1, var14, p2, p3, p4);
        if (var28 == null || var28 == 0) {
            // jump to target [offset 4]
        }
        b.c(0);
        if (var28 != null && var28 != 0) {
            // jump to target [offset 18]
        }
        h0 var36 = this.K0(var13, p2, p3, p4);
        String var37 = var36.v();
        String var38 = m.S0(var13);
        String var39 = h1.R(var37, var38);
        h0 var40 = new h0(this, var14, var14, var13, var39);
        boolean var41 = var1.add(var40);
        String var42 = var6.l();
        a$c$d var43 = var5.C(var42);
        var42.printStackTrace();
        a$c$d var45 = var5.C(0);
        String var46 = var5.z();
        if (var46 == null || var46 == 0) {
            // jump to target [offset 12]
        }
        String var50 = var5.z();
        int var51 = var50.length();
        if (var51 > 0) {
            // jump to target [offset -149]
        }
        return var1;
    }

    public void Q(j p0) {
        this.G(p0);
        return;
    }

    public boolean R(j p0, j p1) {
        return 1;
    }

    public boolean a() {
        return this.j;
    }

    public void b() {
        this.k.clear();
        this.l.clear();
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
            // jump to target [offset 10]
        }
        this.o(p0, p1, p2, p3, p4, p5);
        return;
        String var6 = this.A0(p1);
        boolean var7 = h1.F(p0);
        if (var7 == null || var7 == 0) {
            // jump to target [offset 37]
        }
        StringBuilder var11 = new StringBuilder("name contains '");
        StringBuilder var12 = var11.append(var6);
        StringBuilder var13 = var11.append("' and trashed = false");
        String var14 = var11.toString();
        List var15 = this.P0(var14, 0, 0, 0, 0);
        b var16 = b.k();
        List var17 = var16.g(var15);
        if (var17 == null || var17 == 0) {
            // jump to target [offset 32]
        }
        ArrayList var21 = new ArrayList(var17);
        u var22 = u.c("Search");
        List var23 = u.g(var21, var22);
        List var24 = e0.k(var23, var14, p2, 0);
        if (var24 == null || var24 == 0) {
            // jump to target [offset 11]
        }
        boolean var28 = var24.isEmpty();
        if (var28 != null && var28 != 0) {
            // jump to target [offset 5]
        }
        p4.c0(var24, 0);
        String var33 = var15.v();
        String var34 = var15.n();
        String var35 = this.G0(var15);
        ArrayList var36 = this.u0();
        HashSet var37 = this.C0(var36, var35);
        StringBuilder var38 = new StringBuilder();
        Iterator var39 = var37.iterator();
        boolean var40 = var39.hasNext();
        if (var40 == null || var40 == 0) {
            // jump to target [offset 120]
        }
        Object var44 = var39.next();
        if (1 == null || 1 == 0) {
            // jump to target [offset 6]
        }
        StringBuilder var48 = var38.append(" or ");
        StringBuilder var49 = var38.append("'");
        StringBuilder var50 = var38.append(var44);
        StringBuilder var51 = var38.append("' in parents");
        if (0 < 300) {
            // jump to target [offset 79]
        }
        StringBuilder var55 = new StringBuilder();
        StringBuilder var56 = var55.append("name contains '");
        StringBuilder var57 = var55.append(var6);
        StringBuilder var58 = var55.append("' and (");
        String var59 = var38.toString();
        StringBuilder var60 = var55.append(var59);
        StringBuilder var61 = var55.append(") and trashed = false");
        String var62 = var55.toString();
        ArrayList var63 = new ArrayList();
        List var64 = this.P0(var62, var36, var34, var33, var35);
        boolean var65 = var63.addAll(var64);
        List var66 = e0.k(var63, 0, p2, 0);
        if (var66 == null || var66 == 0) {
            // jump to target [offset 22]
        }
        boolean var70 = var66.isEmpty();
        if (var70 != null && var70 != 0) {
            // jump to target [offset 16]
        }
        p4.c0(var66, 0);
        var38.setLength(0);
        ArrayList var76 = new ArrayList();
        int var77 = var38.length();
        if (var77 <= 0) {
            // jump to target [offset 46]
        }
        StringBuilder var81 = new StringBuilder();
        StringBuilder var82 = var81.append("name contains '");
        StringBuilder var83 = var81.append(var6);
        StringBuilder var84 = var81.append("' and (");
        String var85 = var38.toString();
        StringBuilder var86 = var81.append(var85);
        StringBuilder var87 = var81.append(") and trashed = false");
        String var88 = var81.toString();
        List var89 = this.P0(var88, var36, var34, var33, var35);
        boolean var90 = var76.addAll(var89);
        if (var76 != null && var76 != 0) {
            // jump to target [offset 4]
        }
        return;
        List var95 = e0.k(var76, 0, p2, 0);
        p4.c0(var95, 1);
        return;
        j var98 = this.x0("do search", var95);
        throw var98;
        throw var98;
    }

    public void m0(j p0, k0 p1, String p2, long p3, Long p4, a0 p5, boolean p6, c p7, i p8) {
        this.T0(p0, p1, p2, p3, r5, p4, p6, 1, p7, p8);
        return;
    }

    public void n(j p0) {
        if ((p0 instanceof h0) == null || (p0 instanceof h0) == 0) {
            // jump to target [offset 82]
        }
        boolean var4 = p0.g();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 71]
        }
        c var8 = p0.X();
        if (var8 == null || var8 == 0) {
            // jump to target [offset 62]
        }
        c$f var12 = var8.r();
        if (var12 == null || var12 == 0) {
            // jump to target [offset 56]
        }
        c$f var16 = var8.r();
        String var17 = var16.k();
        a$c var18 = this.h.n();
        a$c$c var19 = var18.d(var17);
        a$c$c var20 = var19.A("size");
        Object var21 = var20.execute();
        if (var21 == null || var21 == 0) {
            // jump to target [offset 24]
        }
        Long var25 = var21.s();
        if (var25 == null || var25 == 0) {
            // jump to target [offset 18]
        }
        Long var29 = var21.s();
        long var30 = var29.longValue();
        p0.c0(var30, var25);
        return;
        return;
        g.m(p0);
        return;
        Class var36 = p0.getClass();
        String var37 = var36.getName();
        String var38 = "Invalid File Type :".concat(var37);
        j var39 = new j(var38);
        throw var39;
    }

    public s1 z() {
        a$a var1 = this.h.m();
        a$a$a var2 = var1.a();
        a$a$a var3 = var2.A("storageQuota");
        Object var4 = var3.execute();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 72]
        }
        a$b var8 = var4.k();
        if (var8 == null || var8 == 0) {
            // jump to target [offset 66]
        }
        a$b var12 = var4.k();
        Long var13 = var12.k();
        a$b var14 = var4.k();
        Long var15 = var14.l();
        if (var13 == null || var13 == 0) {
            // jump to target [offset 22]
        }
        if (var15 == null || var15 == 0) {
            // jump to target [offset 20]
        }
        long var22 = var13.longValue();
        long var23 = var15.longValue();
        s1 var24 = new s1(var22, r3, var23, r5);
        return var24;
        StringBuilder var26 = new StringBuilder(var24);
        StringBuilder var27 = var26.append(var22);
        StringBuilder var28 = var26.append(",");
        StringBuilder var29 = var26.append(var15);
        String var30 = var26.toString();
        j var31 = new j(var30);
        throw var31;
        j var33 = new j("No storage Quota");
        throw var33;
        j var35 = this.x0("GD getStorageSpace", var33);
        throw var35;
    }
}
