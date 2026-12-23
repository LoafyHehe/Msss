// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.file.OneDriveFileHelper (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import androidx.fragment.app.Fragment;
import ax.c7.h;
import ax.c7.i;
import ax.nk.c;
import ax.ok.d;
import ax.pk.a1;
import ax.pk.d1;
import ax.pk.t0;
import ax.pk.x0;
import ax.q7.c;
import ax.w6.j;
import ax.x6.a0;
import ax.x6.g1;
import ax.x6.k0;
import ax.x6.s1;
import ax.x6.y0;
import ax.y6.x0;
import com.microsoft.graph.extensions.Drive;
import com.microsoft.graph.extensions.DriveItem;
import com.microsoft.graph.extensions.ItemReference;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Logger;

public class OneDriveFileHelper extends i {

    private static final Logger l;
    static OneDriveFileHelper$j m;
    static int n;
    static int o;
    private final AtomicReference h;
    private final Map i;
    private final Map j;
    private Drive k;

    static {
        Logger var1 = Logger.getLogger("FileManager.OneDriveFileHelper");
        OneDriveFileHelper.l = var1;
        OneDriveFileHelper.n = 1048576;
        OneDriveFileHelper.o = 5242880;
        return;
    }

    public OneDriveFileHelper() {
        super();
        AtomicReference var2 = new AtomicReference();
        this.h = var2;
        HashMap var4 = new HashMap();
        this.i = var4;
        HashMap var6 = new HashMap();
        this.j = var6;
        this.x0("/", "/drive/root");
        return;
    }

    private static d1 A0(Context p0) {
        g var1 = g.c(p0);
        String var2 = var1.a(i.X0);
        OneDriveFileHelper$g var3 = new OneDriveFileHelper$g(p0, var2);
        g var4 = x0.f(p0, var3);
        a0$a var5 = new a0$a();
        a0$a var6 = var5.d(var4);
        d1 var7 = var6.b();
        return var7;
    }

    private d1 D0() {
        Object var1 = this.h.get();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 3]
        }
        return var1;
        h var6 = new h("OneDrive client is null");
        throw var6;
    }

    private String E0(String p0, boolean p1) {
        String var1 = this.S0(p0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 4]
        }
        String var5 = this.L0("/drive/root");
        if (var5 != null && var5 != 0) {
            // jump to target [offset 16]
        }
        boolean var9 = this.V0(p0);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 5]
        }
        if (p1 == null || p1 == 0) {
            // jump to target [offset 3]
        }
        return "/drive/root";
        String var17 = this.h1(p0);
        return var17;
        return var9;
    }

    private static String F0(SharedPreferences p0, g1 p1, int p2) {
        String var1 = d.q("email_", p2, p0, 0);
        int var2 = i.d("version_", p2, p0, 0);
        if (var2 >= 4) {
            // jump to target [offset 3]
        }
        return var1;
        int var7 = OneDriveFileHelper.G0(var2);
        a var8 = a.a();
        String var9 = var8.b(i.X0);
        String var10 = p1.a(var7, var9, var1);
        return var10;
    }

    private static int G0(int p0) {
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

    private String H0(String p0) {
        Object var1 = this.i.get(p0);
        return var1;
        throw var1;
    }

    private ItemReference I0(String p0) {
        ItemReference var1 = new ItemReference();
        String var2 = this.E0(p0, 0);
        boolean var3 = "/drive/root".equals(var2);
        if (var3 == null || var3 == 0) {
            // jump to target [offset 48]
        }
        String var7 = this.O0();
        var1.c = var7;
        StringBuilder var9 = new StringBuilder("/drives/");
        String var10 = d.e(var9, var1.c, "/root:");
        StringBuilder var11 = new StringBuilder(var10);
        boolean var12 = "/".equals(p0);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 4]
        }
        StringBuilder var16 = var11.append("");
        String var17 = var11.toString();
        var1.g = var17;
        return var1;
        String var20 = this.B0(var12);
        var1.c = var20;
        String var22 = this.U0(var17);
        String var23 = d.s(var12, ":", var22);
        var1.g = var23;
        return var1;
    }

    private t0 J0(y0 p0, boolean p1, boolean p2) {
        DriveItem var1 = p0.W();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 24]
        }
        if (p1 != null && p1 != 0) {
            // jump to target [offset 14]
        }
        String var8 = p0.v();
        t0 var9 = this.K0(var8, 1);
        return var9;
        t var11 = new t("item not exist");
        throw var11;
        if (var1.D == null || var1.D == 0) {
            // jump to target [offset 27]
        }
        if (p2 == null || p2 == 0) {
            // jump to target [offset 25]
        }
        d1 var19 = this.D0();
        a1 var20 = var19.e(var1.D.m.c);
        t0 var21 = var20.l(var1.D.h);
        return var21;
        d1 var23 = this.D0();
        a1 var24 = var23.e(var1.m.c);
        t0 var25 = var24.l(var1.c);
        return var25;
        b var27 = c.h();
        b var28 = var27.f();
        b var29 = var28.b("Item request builder");
        b var30 = var29.l(var25);
        var30.h();
        j var32 = new j("no onedrive item", var25);
        throw var32;
    }

    private t0 K0(String p0, boolean p1) {
        String var1 = this.E0(p0, p1);
        boolean var2 = "/drive/root".equals(var1);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 7]
        }
        t0 var6 = this.R0();
        String var7 = this.B0(var6);
        String var8 = this.C0(var6);
        d1 var9 = this.D0();
        a1 var10 = var9.e(var7);
        t0 var11 = var10.l(var8);
        String var12 = this.U0(p0);
        boolean var13 = var12.isEmpty();
        if (var13 != null && var13 != 0) {
            // jump to target [offset 30]
        }
        boolean var17 = "/".equals(var12);
        if (var17 != null && var17 != 0) {
            // jump to target [offset 22]
        }
        boolean var21 = h1.C(var12);
        if (var21 == null || var21 == 0) {
            // jump to target [offset 7]
        }
        String var25 = var12.substring(1);
        String var26 = Uri.encode(var25);
        t0 var27 = var11.g(var26);
        return var27;
        return var11;
    }

    private String L0(String p0) {
        Object var1 = this.j.get(p0);
        return var1;
        throw var1;
    }

    public static OneDriveFileHelper$j M0(Context p0) {
        if (OneDriveFileHelper.m != null && OneDriveFileHelper.m != 0) {
            // jump to target [offset 13]
        }
        Context var4 = p0.getApplicationContext();
        OneDriveFileHelper$j var5 = new OneDriveFileHelper$j(var4);
        OneDriveFileHelper.m = var5;
        return var5;
    }

    private a1 Q0() {
        d1 var1 = this.D0();
        String var2 = this.O0();
        a1 var3 = var1.e(var2);
        return var3;
    }

    private t0 R0() {
        a1 var1 = this.Q0();
        t0 var2 = var1.getRoot();
        return var2;
    }

    private String S0(String p0) {
        boolean var1 = h1.C(p0);
        b.c(var1);
        String[] var3 = p0.split("/");
        if ("/" >= 2) {
            // jump to target [offset 4]
        }
        return 0;
        return 0[1];
    }

    private String U0(String p0) {
        boolean var1 = h1.C(p0);
        b.c(var1);
        int var3 = p0.indexOf("/", 1);
        if (var3 >= 0) {
            // jump to target [offset 5]
        }
        return "";
        String var8 = "".substring(var3);
        return var8;
    }

    private boolean V0(String p0) {
        String[] var1 = p0.split("/");
        if (var1 != 2) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    private boolean W0(DriveItem p0) {
        if (p0.m != null && p0.m != 0) {
            // jump to target [offset 36]
        }
        boolean var4 = p0.l.equals("root");
        if (var4 != null && var4 != 0) {
            // jump to target [offset 25]
        }
        if (p0.E != null && p0.E != 0) {
            // jump to target [offset 21]
        }
        StringBuilder var11 = new StringBuilder("no parent not root? : ");
        StringBuilder var12 = var11.append(p0.l);
        String var13 = var11.toString();
        b.e(var13);
        return 1;
        if (var11.g != null && var11.g != 0) {
            // jump to target [offset 15]
        }
        String var19 = this.O0();
        boolean var20 = var19.equals(var13.m.c);
        return var20;
        boolean var22 = var19.startsWith("/drive/root:");
        if (var22 == null || var22 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        boolean var27 = var20.m.g.startsWith("/drives/");
        if (var27 == null || var27 == 0) {
            // jump to target [offset 15]
        }
        boolean var31 = var20.m.g.contains("/root:");
        if (var31 == null || var31 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    private List X0(y0 p0) {
        ArrayList var1 = new ArrayList();
        boolean var2 = h1.F(p0);
        t0 var3 = this.J0(p0, 1, 1);
        n0 var4 = var3.b();
        m0 var5 = var4.a();
        m0 var6 = var5.f("thumbnails");
        IDriveItemCollectionPage var7 = var6.get();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 3]
        }
        b.c(0);
        List var12 = var7.b();
        Iterator var13 = var12.iterator();
        boolean var14 = var13.hasNext();
        if (var14 == null || var14 == 0) {
            // jump to target [offset 39]
        }
        Object var18 = var13.next();
        String var19 = p0.v();
        String var20 = h1.R(var19, var18.l);
        y0 var21 = new y0(this, var18, var20);
        boolean var22 = var1.add(var21);
        if (var2 == null || var2 == 0) {
            // jump to target [offset -30]
        }
        String var26 = this.y0(var18);
        p var27 = var7.a();
        if (var27 == null || var27 == 0) {
            // jump to target [offset 18]
        }
        p var31 = var7.a();
        m0 var32 = var31.a();
        IDriveItemCollectionPage var33 = var32.get();
        if (0 != null && 0 != 0) {
            // jump to target [offset -74]
        }
        return var1;
        int var38 = var1.size();
        var1.clear();
        b var40 = c.h();
        b var41 = var40.f();
        b var42 = var41.b("!! OneDrive listChildren OOM");
        b var43 = var42.l(p0);
        StringBuilder var44 = new StringBuilder("children:");
        StringBuilder var45 = var44.append(var38);
        String var46 = var44.toString();
        b var47 = var43.g(var46);
        var47.h();
        g.m(p0);
        return 0;
        b var51 = c.h();
        b var52 = var51.f();
        b var53 = var52.d("!! OneDrive listChildren NullPointError");
        b var54 = var53.l(var47);
        StringBuilder var55 = new StringBuilder("path:");
        String var56 = p0.v();
        StringBuilder var57 = var55.append(var56);
        String var58 = var55.toString();
        b var59 = var54.g(var58);
        var59.h();
        g.m(var47);
        return 0;
        j var63 = this.z0("listchildren", var59);
        throw var63;
    }

    private void Y0(String p0) {
        Context var1 = this.p();
        SharedPreferences var2 = var1.getSharedPreferences("OneDrivePrefs", 0);
        g1 var3 = new g1(i.X0);
        int var4 = this.t();
        int var5 = i.d("version_", var4, var2, 0);
        String var6 = d.q("refresh_token_", var4, var2, 0);
        if (var5 != null && var5 != 0) {
            // jump to target [offset 4]
        }
        int var10 = OneDriveFileHelper.G0(var5);
        a var11 = a.a();
        String var12 = var11.b(var6);
        String var13 = var3.a(var10, var12, var6);
        if (var5 >= 4) {
            // jump to target [offset 22]
        }
        if (var5 == null || var5 == 0) {
            // jump to target [offset 10]
        }
        if (var6 == null || var6 == 0) {
            // jump to target [offset 8]
        }
        boolean var23 = v.j(var6, var13);
        if (var23 != null && var23 != 0) {
            // jump to target [offset 12]
        }
        SharedPreferences$Editor var27 = var2.edit();
        OneDriveFileHelper.a1(var27, var3, var4, var13, p0);
        var27.apply();
        Context var30 = this.p();
        SharedPreferences var31 = var30.getSharedPreferences("com.microsoft.live", 0);
        SharedPreferences$Editor var32 = var31.edit();
        SharedPreferences$Editor var33 = var32.putString("refresh_token", var13);
        boolean var34 = var33.commit();
        return;
    }

    private static void Z0(Context p0, Activity p1, String p2, c p3) {
        Context var1 = p0.getApplicationContext();
        d1 var2 = OneDriveFileHelper.A0(var1);
        a var3 = var2.c();
        OneDriveFileHelper$h var4 = new OneDriveFileHelper$h(p3, var2, var1, p1, p2);
        var3.j(var4);
        return;
        throw r0;
    }

    private static void a1(SharedPreferences$Editor p0, g1 p1, int p2, String p3, String p4) {
        a var1 = a.a();
        String var2 = var1.b(i.X0);
        StringBuilder var3 = new StringBuilder("version_");
        StringBuilder var4 = var3.append(p2);
        String var5 = var3.toString();
        SharedPreferences$Editor var6 = p0.putInt(var5, 4);
        String var7 = d.c(p2, "refresh_token_");
        String var8 = p1.e(var2, p3);
        SharedPreferences$Editor var9 = var6.putString(var7, var8);
        String var10 = d.c(p2, "email_");
        String var11 = p1.e(var2, p4);
        SharedPreferences$Editor var12 = var9.putString(var10, var11);
        return;
    }

    private String b1(String p0, String p1) {
        d1 var1 = this.D0();
        a1 var2 = var1.e(p0);
        t0 var3 = var2.l(p1);
        s0 var4 = var3.a();
        DriveItem var5 = var4.get();
        return var5.m.g;
    }

    private void c1(d1 p0, g1 p1, x0 p2) {
        d2 var1 = p0.d();
        c2 var2 = var1.a();
        OneDriveFileHelper$a var3 = new OneDriveFileHelper$a(this, p1, p2);
        var2.b(var3);
        return;
    }

    private void d1(String p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        return;
        Object var5 = this.j.remove(p0);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 10]
        }
        Object var9 = this.i.remove(var5);
        return;
        throw var5;
    }

    private static void e1(Context p0) {
        SharedPreferences var1 = p0.getSharedPreferences("com.microsoft.live", 0);
        SharedPreferences$Editor var2 = var1.edit();
        SharedPreferences$Editor var3 = var2.remove("refresh_token");
        SharedPreferences$Editor var4 = var2.remove("cookies");
        boolean var5 = var2.commit();
        Context var6 = p0.getApplicationContext();
        CookieSyncManager var7 = CookieSyncManager.createInstance(var6);
        CookieManager var8 = CookieManager.getInstance();
        var8.removeAllCookies(0);
        var7.sync();
        return;
    }

    private void f1(d1 p0, String p1) {
        a var1 = p0.c();
        String var2 = var1.f();
        int var3 = this.t();
        g1 var4 = new g1(i.X0);
        Context var5 = this.p();
        SharedPreferences var6 = var5.getSharedPreferences("OneDrivePrefs", 0);
        SharedPreferences$Editor var7 = var6.edit();
        OneDriveFileHelper.a1(var7, var4, var3, var2, p1);
        var7.apply();
        return;
    }

    private void g1(y0 p0, long p1) {
        DriveItem var1 = new DriveItem();
        FileSystemInfo var2 = new FileSystemInfo();
        Calendar var3 = Calendar.getInstance();
        var3.setTimeInMillis(p1, r9);
        var2.e = var3;
        var1.w = var2;
        t0 var7 = this.J0(p0, 0, 1);
        s0 var8 = var7.a();
        DriveItem var9 = var8.j(var1);
        return;
        String var11 = var1.getMessage();
        if (var11 == null || var11 == 0) {
            // jump to target [offset 27]
        }
        String var15 = var1.getMessage();
        boolean var16 = var15.contains("409 :");
        if (var16 == null || var16 == 0) {
            // jump to target [offset 15]
        }
        if (0 >= 3) {
            // jump to target [offset 11]
        }
        Thread.sleep(var16, "409 :");
        j var24 = this.z0("setLastModified", var1);
        throw var24;
    }

    private String h1(String p0) {
        String var1 = this.S0(p0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 8]
        }
        b.f();
        return "/drive/root";
        t0 var7 = this.R0();
        String var8 = Uri.encode("/drive/root");
        t0 var9 = var7.g(var8);
        s0 var10 = var9.a();
        DriveItem var11 = var10.get();
        String var12 = this.y0(var11);
        return var12;
    }

    private void i1(t0 p0, k0 p1, long p2, Long p3, boolean p4, c p5, i p6) {
        AtomicReference var1 = new AtomicReference();
        OneDriveFileHelper$MyDriveItemUploadableProperties var2 = new OneDriveFileHelper$MyDriveItemUploadableProperties();
        if (p4 == null || p4 == 0) {
            // jump to target [offset 7]
        }
        var2.h = "replace";
        var2.h = "fail";
        if (p3 == null || p3 == 0) {
            // jump to target [offset 22]
        }
        FileSystemInfo var11 = new FileSystemInfo();
        Calendar var12 = Calendar.getInstance();
        long var13 = p3.longValue();
        var12.setTimeInMillis(var13, r6);
        var11.e = var12;
        var2.d = var11;
        r0 var17 = p0.k(var2);
        q0 var18 = var17.a();
        UploadSession var19 = var18.e();
        d1 var20 = this.D0();
        y var21 = new y(var19, var20, p1, p2, r7, DriveItem.class);
        ArrayList var22 = new ArrayList();
        OneDriveFileHelper$f var23 = new OneDriveFileHelper$f(this, p6, var1);
        var21.a(var22, p5, var23, var23);
        if (p5 == null || p5 == 0) {
            // jump to target [offset 18]
        }
        boolean var28 = p5.isCancelled();
        if (var28 != null && var28 != 0) {
            // jump to target [offset 3]
        }
        a var32 = new a();
        throw var32;
        Object var34 = var1.get();
        if (var34 != null && var34 != 0) {
            // jump to target [offset 3]
        }
        return;
        Object var39 = var1.get();
        j var40 = this.z0("onedrive uploadFile 2", var39);
        throw var40;
        var40.printStackTrace();
        j var43 = d.b("onedrive chunked upload", var40);
        throw var43;
        j var45 = this.z0("uploadChunk", p5);
        throw var45;
    }

    private void j1(x0 p0, k0 p1, long p2, boolean p3, c p4, i p5) {
        f var1 = new f();
        AtomicReference var2 = new AtomicReference();
        AtomicBoolean var3 = new AtomicBoolean(0);
        if (p3 == null || p3 == 0) {
            // jump to target [offset 13]
        }
        d var7 = new d("@microsoft.graph.conflictBehavior", "replace");
        List var8 = Collections.singletonList(var7);
        d var9 = new d("@microsoft.graph.conflictBehavior", "fail");
        List var10 = Collections.singletonList(var9);
        InputStream var11 = p1.b();
        OneDriveFileHelper$d var12 = new OneDriveFileHelper$d(this, p5, var1, var3, var2);
        String var13 = p0.d();
        f var14 = p0.h();
        OneDriveFileHelper$e var15 = new OneDriveFileHelper$e(this, var13, var14, var8, DriveItem.class);
        var15.s(k.n0);
        f var17 = var15.l();
        n var18 = var17.b();
        Class var19 = var15.p();
        OneDriveFileHelper$i var20 = new OneDriveFileHelper$i(var11, p2, var3, p4);
        var18.a(var15, var12, var19, var20);
        var1.b();
        if (p4 == null || p4 == 0) {
            // jump to target [offset 22]
        }
        boolean var26 = p4.isCancelled();
        if (var26 != null && var26 != 0) {
            // jump to target [offset 3]
        }
        a var30 = new a();
        throw var30;
        boolean var32 = var3.get();
        if (var32 != null && var32 != 0) {
            // jump to target [offset 74]
        }
        if (var30 >= 3) {
            // jump to target [offset 40]
        }
        boolean var39 = p1.a();
        if (var39 == null || var39 == 0) {
            // jump to target [offset 34]
        }
        Object var43 = var2.get();
        if ((var43 instanceof j) != null && (var43 instanceof j) != 0) {
            // jump to target [offset 26]
        }
        Thread.sleep(var11, this);
        d var48 = new d("@microsoft.graph.conflictBehavior", "replace");
        List var49 = Collections.singletonList(var48);
        Object var50 = var2.get();
        if (var50 == null || var50 == 0) {
            // jump to target [offset 17]
        }
        Object var54 = var2.get();
        j var55 = this.z0("onedrive uploadFile", var54);
        throw var55;
        j var57 = new j("onedrive uploadFile");
        throw var57;
        boolean var59 = var3.get();
        if (var59 == null || var59 == 0) {
            // jump to target [offset -39]
        }
        if (var11 == null || var11 == 0) {
            // jump to target [offset 26]
        }
        var11.close();
        b var67 = c.h();
        b var68 = var67.f();
        b var69 = var68.b("Onedrive close");
        b var70 = var69.l(var57);
        var70.h();
        return;
        if (var11 == null || var11 == 0) {
            // jump to target [offset 26]
        }
        var11.close();
        b var77 = c.h();
        b var78 = var77.f();
        b var79 = var78.b("Onedrive close");
        b var80 = var79.l(var70);
        var80.h();
        if (0 == null || 0 == 0) {
            // jump to target [offset 26]
        }
        0.close();
        b var86 = c.h();
        b var87 = var86.f();
        b var88 = var87.b("Onedrive close");
        b var89 = var88.l(var59);
        var89.h();
        throw var59;
    }

    private void k1(String p0, long p1, i p2) {
        URL var1 = new URL(p0);
        URLConnection var2 = var1.openConnection();
        InputStream var3 = var2.getInputStream();
        String var4 = j0.i(var3, 256);
        i var5 = n.d(var4);
        l var6 = var5.h();
        o var7 = var6.u("percentageComplete");
        if (var7 != null && var7 != 0) {
            // jump to target [offset 14]
        }
        var2.disconnect();
        int var12 = var7.q();
        if (p2 == null || p2 == 0) {
            // jump to target [offset 14]
        }
        p2.a("percentageComplete", r3, p1, r9);
        if (var12 < 100) {
            // jump to target [offset 6]
        }
        var2.disconnect();
        if (var12 >= 50) {
            // jump to target [offset 7]
        }
        Thread.sleep(250L, 50);
        var2.disconnect();
        var2.disconnect();
        throw p0;
        p0.printStackTrace();
        Thread.sleep(1250L, 250L);
        if (p2 == null || p2 == 0) {
            // jump to target [offset 5]
        }
        p2.a(p1, r9, p1, r9);
        return;
    }

    private void l1(j p0, k0 p1, String p2, long p3, Long p4, boolean p5, boolean p6, c p7, i p8) {
        String var1 = p0.K();
        y0 var2 = this.n0(var1, 0);
        boolean var3 = var2.h();
        if (var3 == null || var3 == 0) {
            // jump to target [offset 222]
        }
        t0 var7 = this.J0(p0, 0, 1);
        if (r5 != null && r5 != 0) {
            // jump to target [offset 156]
        }
        InputStream var11 = p1.b();
        Context var12 = this.p();
        File var13 = a.m(var12, p0);
        StringBuilder var14 = new StringBuilder();
        String var15 = p0.s();
        StringBuilder var16 = var14.append(var15);
        long var17 = System.currentTimeMillis();
        StringBuilder var18 = var14.append(var17, r12);
        StringBuilder var19 = var14.append(".tmp");
        String var20 = var14.toString();
        File var21 = new File(var13, var20);
        j0.f(var11, var21, -1L, r4, p7);
        k var23 = z.f(var21);
        String var24 = var21.getAbsolutePath();
        j var25 = var23.A(var24);
        long var26 = var25.i();
        k0 var27 = var23.x(var25);
        if (var23 != null && var23 != 0) {
            // jump to target [offset 26]
        }
        x0 var31 = var7.getContent();
        this.j1(var31, var27, var26, var11, p6, p7, p8);
        if (p4 == null || p4 == 0) {
            // jump to target [offset 23]
        }
        long var36 = p4.longValue();
        this.g1(p0, var36, var27);
        this.i1(var36, var27, var26, var11, p4, p6, p7, p8);
        j0.a(0);
        boolean var40 = var21.exists();
        if (var40 == null || var40 == 0) {
            // jump to target [offset 69]
        }
        boolean var44 = var21.delete();
        return;
        j0.a(var11);
        if (var11 == null || var11 == 0) {
            // jump to target [offset 11]
        }
        boolean var50 = var11.exists();
        if (var50 == null || var50 == 0) {
            // jump to target [offset 5]
        }
        boolean var54 = var11.delete();
        throw var40;
        if (var27 >= 0) {
            // jump to target [offset 30]
        }
        x0 var59 = var36.getContent();
        this.j1(var59, p1, p3, var11, p6, p7, p8);
        if (p4 == null || p4 == 0) {
            // jump to target [offset 9]
        }
        long var64 = p4.longValue();
        this.g1(p8, var64, p1);
        return;
        this.i1(var64, p1, p3, var11, p4, p6, p7, p8);
        return;
        j var69 = new j("parentPath doesn't exist");
        throw var69;
        throw var69;
        j var72 = this.z0("writeFileInternal", var69);
        throw var72;
        j var74 = d.b("onedrive upload", var72);
        throw var74;
    }

    private y0 n0(String p0, boolean p1) {
        t0 var1 = this.K0(p0, 0);
        s0 var2 = var1.a();
        if (p1 == null || p1 == 0) {
            // jump to target [offset 11]
        }
        z var6 = var2.f("thumbnails");
        DriveItem var7 = var6.get();
        y0 var8 = new y0(this, var7, p0);
        return var8;
        boolean var10 = var7.a(e.s0);
        if (var10 != null && var10 != 0) {
            // jump to target [offset 63]
        }
        String var14 = var7.getMessage();
        if (var14 == null || var14 == 0) {
            // jump to target [offset 15]
        }
        String var18 = var7.getMessage();
        boolean var19 = var18.contains("404 :");
        if (var19 == null || var19 == 0) {
            // jump to target [offset 3]
        }
        String var23 = var7.getMessage();
        if (var23 == null || var23 == 0) {
            // jump to target [offset 28]
        }
        String var27 = var7.getMessage();
        boolean var28 = var27.contains("400 :");
        if (var28 == null || var28 == 0) {
            // jump to target [offset 16]
        }
        boolean var32 = p0.endsWith(".");
        if (var32 == null || var32 == 0) {
            // jump to target [offset 8]
        }
        o var36 = new o("onedrive getfileinfo", var7);
        throw var36;
        var7.printStackTrace();
        j var39 = this.z0("onedrive getfileinfo", var7);
        throw var39;
        y0 var41 = new y0(this, var39);
        return var41;
    }

    public static String o0(SharedPreferences p0, g1 p1, int p2) {
        String var1 = OneDriveFileHelper.F0(p0, p1, p2);
        return var1;
    }

    public static AtomicReference p0(OneDriveFileHelper p0) {
        return p0.h;
    }

    public static void q0(OneDriveFileHelper p0, d1 p1, String p2) {
        p0.f1(p1, p2);
        return;
    }

    public static Drive r0(OneDriveFileHelper p0, Drive p1) {
        p0.k = p1;
        return p1;
    }

    public static void s0(OneDriveFileHelper p0, d1 p1, g1 p2, x0 p3) {
        p0.c1(p1, p2, p3);
        return;
    }

    public static void t0(Context p0) {
        OneDriveFileHelper.e1(p0);
        return;
    }

    public static d1 u0(Context p0) {
        d1 var1 = OneDriveFileHelper.A0(p0);
        return var1;
    }

    public static void v0(Context p0, Activity p1, String p2, c p3) {
        OneDriveFileHelper.Z0(p0, p1, p2, p3);
        return;
    }

    public static void w0(SharedPreferences$Editor p0, g1 p1, int p2, String p3, String p4) {
        OneDriveFileHelper.a1(p0, p1, p2, p3, p4);
        return;
    }

    private void x0(String p0, String p1) {
        Object var1 = this.j.put(p0, p1);
        Object var2 = this.i.put(p1, p0);
        return;
        throw p0;
    }

    private String y0(DriveItem p0) {
        if (p0.D == null || p0.D == 0) {
            // jump to target [offset 35]
        }
        StringBuilder var4 = new StringBuilder("/drives/");
        StringBuilder var5 = var4.append(p0.D.m.c);
        StringBuilder var6 = var4.append("/items/");
        StringBuilder var7 = var4.append(p0.D.h);
        String var8 = var4.toString();
        this.x0(p0.l, "/drive/root");
        return "/drive/root";
    }

    private j z0(String p0, d p1) {
        boolean var1 = p1.a(e.s0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 8]
        }
        t var5 = new t(p1);
        return var5;
        boolean var7 = p1.a(e.q);
        if (var7 == null || var7 == 0) {
            // jump to target [offset 8]
        }
        e var11 = new e(var5, p1);
        return var11;
        boolean var13 = p1.a(e.x0);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 8]
        }
        s var17 = new s(var5, p1);
        return var17;
        boolean var19 = p1.a(e.u0);
        if (var19 == null || var19 == 0) {
            // jump to target [offset 8]
        }
        f var23 = new f(0, p1);
        return var23;
        String var25 = p1.getMessage();
        if (var25 == null || var25 == 0) {
            // jump to target [offset 20]
        }
        String var29 = p1.getMessage();
        boolean var30 = var29.contains("404 :");
        if (var30 == null || var30 == 0) {
            // jump to target [offset 8]
        }
        t var34 = new t(p1);
        return var34;
        String var36 = p1.getMessage();
        if (var36 == null || var36 == 0) {
            // jump to target [offset 20]
        }
        String var40 = p1.getMessage();
        boolean var41 = var40.contains("507 :");
        if (var41 == null || var41 == 0) {
            // jump to target [offset 8]
        }
        s var45 = new s(var34, p1);
        return var45;
        String var47 = p1.getMessage();
        if (var47 == null || var47 == 0) {
            // jump to target [offset 20]
        }
        String var51 = p1.getMessage();
        boolean var52 = var51.contains("409 :");
        if (var52 == null || var52 == 0) {
            // jump to target [offset 8]
        }
        f var56 = new f(0, p1);
        return var56;
        String var58 = p1.getMessage();
        if (var58 == null || var58 == 0) {
            // jump to target [offset 20]
        }
        String var62 = p1.getMessage();
        boolean var63 = var62.contains("403 : Forbidden");
        if (var63 == null || var63 == 0) {
            // jump to target [offset 8]
        }
        e var67 = new e(var56, p1);
        return var67;
        String var69 = p1.getMessage();
        if (var69 == null || var69 == 0) {
            // jump to target [offset 26]
        }
        String var73 = p1.getMessage();
        boolean var74 = var73.contains("400 : Bad Request");
        if (var74 == null || var74 == 0) {
            // jump to target [offset 14]
        }
        String var78 = l.l(var56, ": 400 : Bad Request");
        j var79 = new j(var78, p1);
        return var79;
        j var81 = d.b(var78, p1);
        return var81;
    }

    public j A(String p0) {
        y0 var1 = this.n0(p0, 1);
        return var1;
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
        String var10 = var9.X();
        if (var10 != null && var10 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        String var15 = var9.X();
        URL var16 = new URL(var15);
        InputStream var17 = var16.openStream();
        return var17;
        var15.printStackTrace();
        return var17;
    }

    public String B0(String p0) {
        boolean var1 = p0.startsWith("/drives/");
        b.c(var1);
        String var3 = p0.substring(8);
        int var4 = var3.indexOf("/");
        String var5 = var3.substring(0, var4);
        return var5;
    }

    public boolean C(j p0) {
        return 1;
    }

    public String C0(String p0) {
        int var1 = p0.indexOf("/items/");
        if (var1 >= 0) {
            // jump to target [offset 14]
        }
        String var5 = "invalid path:".concat(p0);
        b.g(var5);
        return "";
        String var8 = "".substring("invalid path:");
        return var8;
    }

    public List D(j p0, i$f p1) {
        boolean var1 = p0.h();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 28]
        }
        boolean var5 = p0.isDirectory();
        b.c(var5);
        DriveItem var7 = p0.W();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 4]
        }
        b.c(0);
        List var12 = this.X0(p0);
        return var12;
        e.n();
        return 0;
    }

    public int E(String p0, String p1) {
        return -1;
    }

    public String F(j p0) {
        String var1 = p0.X();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        StringBuilder var6 = new StringBuilder("url=");
        String var7 = p0.X();
        String var8 = Uri.encode(var7);
        StringBuilder var9 = var6.append(var8);
        String var10 = var6.toString();
        String var11 = e0.g0(0, var10);
        return var11;
    }

    public void G(j p0) {
        t0 var1 = this.J0(p0, 1, 0);
        s0 var2 = var1.a();
        var2.delete();
        return;
        j var5 = this.z0("deleteRecursively", var2);
        throw var5;
    }

    public InputStream H(j p0, long p1) {
        t0 var1 = this.J0(p0, 1, 1);
        x0 var2 = var1.getContent();
        w0 var3 = var2.a();
        if (r3 == null || r3 == 0) {
            // jump to target [offset 27]
        }
        StringBuilder var7 = new StringBuilder("bytes=");
        StringBuilder var8 = var7.append(p1, r7);
        StringBuilder var9 = var7.append("-");
        String var10 = var7.toString();
        var3.addHeader("Range", var10);
        InputStream var12 = var3.get();
        return var12;
        j var14 = this.z0("getInputStream", var12);
        throw var14;
    }

    public void I(Activity p0, Fragment p1, c$a p2) {
        if (p2 == null || p2 == 0) {
            // jump to target [offset 5]
        }
        p2.H();
        Context var5 = this.p();
        SharedPreferences var6 = var5.getSharedPreferences("OneDrivePrefs", 0);
        g1 var7 = new g1(i.X0);
        int var8 = this.t();
        String var9 = OneDriveFileHelper.F0(var6, var7, var8);
        this.Y0(var9);
        AtomicBoolean var11 = new AtomicBoolean(0);
        AtomicInteger var12 = new AtomicInteger(0);
        Context var13 = this.p();
        OneDriveFileHelper$b var14 = new OneDriveFileHelper$b(this, var9, var7, p1, p2, var11, var12);
        OneDriveFileHelper.Z0(var13, p0, var9, var14);
        return;
    }

    public boolean J() {
        return 0;
    }

    public void K(j p0, k0 p1, String p2, long p3, Long p4, a0 p5, boolean p6, c p7, i p8) {
        boolean var1 = p0.h();
        b.a(var1);
        this.l1(p0, p1, p2, p3, r6, p4, p6, 0, p7, p8);
        return;
    }

    public void L(j p0, j p1, c p2, i p3) {
        boolean var1 = p1.h();
        b.a(var1);
        boolean var3 = p0.h();
        if (var3 == null || var3 == 0) {
            // jump to target [offset 91]
        }
        if (p2 == null || p2 == 0) {
            // jump to target [offset 13]
        }
        boolean var10 = p2.isCancelled();
        if (var10 != null && var10 != 0) {
            // jump to target [offset 3]
        }
        b.j();
        return;
        long var16 = p0.i();
        String var17 = p1.K();
        ItemReference var18 = this.I0(var17);
        t0 var19 = this.J0(p0, 1, 1);
        String var20 = p1.s();
        p0 var21 = var19.i(var20, var18);
        o0 var22 = var21.a();
        DriveItem var23 = var22.e();
        if (var23 == null || var23 == 0) {
            // jump to target [offset 21]
        }
        if (var23.l == null || var23.l == 0) {
            // jump to target [offset 3]
        }
        if (var23.n == null || var23.n == 0) {
            // jump to target [offset 8]
        }
        this.k1(var23.n, var16, r1, p3);
        return;
        b.f();
        return;
        Thread.sleep(1250L, var23.l);
        if (p3 == null || p3 == 0) {
            // jump to target [offset 5]
        }
        p3.a(var16, r1, var16, r1);
        return;
        j var43 = this.z0("copy", 1250L);
        throw var43;
        t var45 = new t("not existing source file");
        throw var45;
    }

    public void M(j p0, j p1, c p2, i p3) {
        boolean var1 = p1.h();
        b.a(var1);
        boolean var3 = p0.h();
        if (var3 == null || var3 == 0) {
            // jump to target [offset 112]
        }
        if (p2 == null || p2 == 0) {
            // jump to target [offset 15]
        }
        boolean var10 = p2.isCancelled();
        if (var10 != null && var10 != 0) {
            // jump to target [offset 3]
        }
        a.m("Operation cancelled");
        return;
        DriveItem var16 = new DriveItem();
        String var17 = "Operation cancelled".K();
        String var18 = p1.K();
        boolean var19 = var17.equals(var18);
        if (var19 == null || var19 == 0) {
            // jump to target [offset 11]
        }
        String var23 = p1.s();
        var16.l = var23;
        String var25 = var23.K();
        y0 var26 = this.n0(var25, 0);
        boolean var27 = var26.h();
        if (var27 == null || var27 == 0) {
            // jump to target [offset 39]
        }
        String var31 = var23.s();
        var16.l = var31;
        ItemReference var33 = this.I0(var25);
        var16.m = var33;
        t0 var35 = this.J0("Operation cancelled", 1, 0);
        s0 var36 = var35.a();
        DriveItem var37 = var36.j(var16);
        if (p3 == null || p3 == 0) {
            // jump to target [offset 9]
        }
        long var41 = "Operation cancelled".i();
        p3.a(var41, var36, var41, var36);
        return;
        j var44 = new j("Target parent does not exist");
        throw var44;
        j var46 = this.z0("move", var44);
        throw var46;
        e.n();
        return;
    }

    public boolean N(j p0) {
        String var1 = p0.K();
        y0 var2 = this.n0(var1, 0);
        boolean var3 = var2.h();
        if (var3 != null && var3 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        String var8 = p0.s();
        OneDriveFileHelper$MyDriveItem var9 = new OneDriveFileHelper$MyDriveItem();
        var9.l = var8;
        Folder var11 = new Folder();
        var9.x = var11;
        var9.U = "fail";
        t0 var14 = this.K0(var1, 0);
        n0 var15 = var14.b();
        m0 var16 = var15.a();
        DriveItem var17 = var16.c(var9);
        return 1;
        1.printStackTrace();
        return 0;
    }

    public Drive N0() {
        if (this.k == null || this.k == 0) {
            // jump to target [offset 3]
        }
        return this.k;
        b.f();
        h var6 = new h("MyDrive is null");
        throw var6;
    }

    public boolean O(j p0) {
        String var1 = p0.K();
        String var2 = p0.s();
        d var3 = new d("@microsoft.graph.conflictBehavior", "fail");
        t0 var4 = this.K0(var1, 0);
        n0 var5 = var4.b();
        String var6 = Uri.encode(var2);
        t0 var7 = var5.e(var6);
        x0 var8 = var7.getContent();
        List var9 = Collections.singletonList(var3);
        w0 var10 = var8.c(var9);
        DriveItem var11 = var10.i(0);
        return 1;
        1.printStackTrace();
        return 0;
    }

    public String O0() {
        Drive var1 = this.N0();
        return var1.c;
    }

    public boolean P() {
        return 1;
    }

    public String P0(String p0) {
        String var1 = this.H0(p0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 55]
        }
        j var5 = this.A("/");
        List var6 = this.e0(var5);
        String var7 = this.H0(p0);
        if (var7 == null || var7 == 0) {
            // jump to target [offset 3]
        }
        b var11 = c.h();
        b var12 = var11.f();
        b var13 = var12.d("ONEDRIVE LOCAL PATH NULL");
        StringBuilder var14 = new StringBuilder("remoteDrivePath : ");
        StringBuilder var15 = var14.append(var7);
        String var16 = var14.toString();
        b var17 = var13.g(var16);
        var17.h();
        j0 var19 = new j0();
        throw var19;
        boolean var21 = var14.equals(var7);
        if (var21 == null || var21 == 0) {
            // jump to target [offset 3]
        }
        return var14;
        String var26 = var14.concat(var7);
        return var26;
        j0 var28 = new j0();
        throw var28;
    }

    public void Q(j p0) {
        this.G(p0);
        String var2 = p0.v();
        boolean var3 = this.V0(var2);
        if (var3 == null || var3 == 0) {
            // jump to target [offset 13]
        }
        String var7 = p0.v();
        String var8 = this.S0(var7);
        this.d1(var8);
        return;
    }

    public boolean R(j p0, j p1) {
        i var1 = p0.G();
        if (var1 != i.X0) {
            // jump to target [offset 31]
        }
        i var5 = p1.G();
        if (var5 == i.X0) {
            // jump to target [offset 3]
        }
        String var9 = p0.v();
        String var10 = this.E0(var9, 0);
        String var11 = p1.v();
        String var12 = this.E0(var11, 1);
        boolean var13 = var10.equals(var12);
        return var13;
        return 0;
    }

    public String T0(HashMap p0, DriveItem p1) {
        if (p1.m == null || p1.m == 0) {
            // jump to target [offset 6]
        }
        if (p1.m.e != null && p1.m.e != 0) {
            // jump to target [offset 13]
        }
        boolean var7 = p1.l.equals("root");
        if (var7 == null || var7 == 0) {
            // jump to target [offset 3]
        }
        return "/";
        if (p1.m == null || p1.m == 0) {
            // jump to target [offset 246]
        }
        boolean var15 = this.W0(p1);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 94]
        }
        if (p1.m.g != null && p1.m.g != 0) {
            // jump to target [offset 40]
        }
        if (p0 == null || p0 == 0) {
            // jump to target [offset 30]
        }
        Object var25 = p0.get(p1.m.e);
        if (var25 != null && var25 != 0) {
            // jump to target [offset 28]
        }
        String var29 = this.b1(p1.m.c, p1.c);
        Object var30 = p0.put(p1.m.e, var29);
        String var31 = this.b1(p1.m.e.c, p1.c);
        if (var31 != null && var31 != 0) {
            // jump to target [offset 20]
        }
        b.e("this case is not implemented yet");
        StringBuilder var36 = new StringBuilder("/");
        StringBuilder var37 = var36.append(p1.l);
        String var38 = var36.toString();
        return var38;
        int var40 = var31.indexOf("/root:");
        String var41 = var31.substring(var40);
        String var42 = Uri.decode(var41);
        StringBuilder var43 = g.k(var42, "/");
        StringBuilder var44 = var43.append(p1.l.l);
        String var45 = var43.toString();
        return var45;
        if (p1.m.e.g == null || p1.m.e.g == 0) {
            // jump to target [offset 67]
        }
        boolean var50 = p1.m.e.g.startsWith("/drives");
        if (var50 == null || var50 == 0) {
            // jump to target [offset 59]
        }
        int var54 = p1.l.l.m.g.indexOf(":");
        String var55 = p1.l.l.m.g.substring(0, var54);
        String var56 = this.P0(var55);
        String var57 = p1.l.l.m.g.substring(var54);
        StringBuilder var58 = new StringBuilder();
        StringBuilder var59 = var58.append(var56);
        StringBuilder var60 = var58.append(var57);
        StringBuilder var61 = var58.append("/");
        StringBuilder var62 = var58.append(p1.l.l.l);
        String var63 = var58.toString();
        return var63;
        if (p1.l.l.m.g != null && p1.l.l.m.g != 0) {
            // jump to target [offset 53]
        }
        if (p1.l.l.m.e != null && p1.l.l.m.e != 0) {
            // jump to target [offset 49]
        }
        String var71 = this.O0();
        boolean var72 = var71.equals(p1.l.l.m.c);
        if (var72 != null && var72 != 0) {
            // jump to target [offset 35]
        }
        StringBuilder var76 = new StringBuilder("/drives/");
        StringBuilder var77 = var76.append(p1.l.l.m.c);
        StringBuilder var78 = var76.append("/items/");
        StringBuilder var79 = var76.append(p1.l.l.c);
        String var80 = var76.toString();
        String var81 = this.P0(var80);
        return var81;
        b.e(var58);
        StringBuilder var84 = new StringBuilder("/");
        StringBuilder var85 = var84.append(p1.l.l.c.l);
        String var86 = var84.toString();
        return var86;
        b.e(var58);
        StringBuilder var89 = new StringBuilder("/");
        StringBuilder var90 = var89.append(p1.l.l.c.l.l);
        String var91 = var89.toString();
        return var91;
    }

    public boolean a() {
        Object var1 = this.h.get();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 8]
        }
        if (this.k == null || this.k == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public void b() {
        Object var1 = this.h.get();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 55]
        }
        Object var5 = this.h.get();
        a var6 = var5.c();
        OneDriveFileHelper$c var7 = new OneDriveFileHelper$c(this);
        var6.l(var7);
        this.h.set(0);
        this.k = 0;
        return;
        b var12 = c.h();
        b var13 = var12.f();
        b var14 = var13.b("ONEDRIVE DISCONNECT");
        b var15 = var14.l(this.h);
        var15.h();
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
        t0 var6 = this.J0(p0, 1, 1);
        v0 var7 = var6.f(p1);
        u0 var8 = var7.a();
        IDriveItemSearchCollectionPage var9 = var8.get();
        ArrayList var10 = new ArrayList();
        HashMap var11 = new HashMap();
        List var12 = var9.b();
        Iterator var13 = var12.iterator();
        boolean var14 = var13.hasNext();
        if (var14 == null || var14 == 0) {
            // jump to target [offset 24]
        }
        Object var18 = var13.next();
        String var19 = this.T0(var11, var18);
        y0 var20 = new y0(this, var18, var19);
        boolean var21 = var10.add(var20);
        p var22 = var18.a();
        if (var22 == null || var22 == 0) {
            // jump to target [offset 17]
        }
        p var26 = var18.a();
        u0 var27 = var26.a();
        IDriveItemSearchCollectionPage var28 = var27.get();
        if (0 != null && 0 != 0) {
            // jump to target [offset -58]
        }
        p4.c0(var10, 1);
        return;
        j var34 = this.z0("search", 0);
        throw var34;
    }

    public void m0(j p0, k0 p1, String p2, long p3, Long p4, a0 p5, boolean p6, c p7, i p8) {
        this.l1(p0, p1, p2, p3, r5, p4, p6, 1, p7, p8);
        return;
    }

    public s1 z() {
        a1 var1 = this.Q0();
        z0 var2 = var1.a();
        Drive var3 = var2.get();
        if (var3 == null || var3 == 0) {
            // jump to target [offset 45]
        }
        if (var3.u != null && var3.u != 0) {
            // jump to target [offset 3]
        }
        if (var3.u.f == null || var3.u.f == 0) {
            // jump to target [offset 36]
        }
        if (var3.u.d != null && var3.u.d != 0) {
            // jump to target [offset 3]
        }
        long var16 = var3.u.f.longValue();
        long var17 = var3.u.f.longValue();
        long var18 = var3.u.d.longValue();
        s1 var19 = new s1(var16, var3.u.f, var17, r5);
        return var19;
        return var19;
        j var22 = this.z0("getStorageSpace", var3.u.d);
        throw var22;
    }
}
