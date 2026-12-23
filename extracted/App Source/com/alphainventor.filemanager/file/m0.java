// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.file.m0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import androidx.fragment.app.Fragment;
import ax.c7.h;
import ax.c7.i;
import ax.q7.c;
import ax.q7.o;
import ax.um.i;
import ax.w6.j;
import ax.x6.a0;
import ax.x6.g1;
import ax.x6.k0;
import ax.x6.s1;
import ax.xm.c;
import java.io.InputStream;
import java.util.List;
import java.util.logging.Logger;

public class m0 extends i {

    private static final Logger l;
    private static m0$e m;
    private i h;
    private boolean i;
    private o j;
    private j k;

    static {
        Logger var1 = Logger.getLogger("FileManager.YandexFileHelper");
        m0.l = var1;
        return;
    }

    public m0() {
        super();
        return;
    }

    public static m0$e A0(Context p0) {
        if (m0.m != null && m0.m != 0) {
            // jump to target [offset 13]
        }
        Context var4 = p0.getApplicationContext();
        m0$e var5 = new m0$e(var4);
        m0.m = var5;
        return var5;
    }

    public static boolean B0(String p0, String p1) {
        if (p1 == null || p1 == 0) {
            // jump to target [offset 25]
        }
        boolean var4 = p1.equals("0");
        if (var4 != null && var4 != 0) {
            // jump to target [offset 17]
        }
        long var8 = System.currentTimeMillis();
        int var9 = Integer.parseInt(p1);
        if (p0 == null || p0 == 0) {
            // jump to target [offset 16]
        }
        if (p0 == null || p0 == 0) {
            // jump to target [offset 10]
        }
        long var16 = System.currentTimeMillis();
        if (0L >= 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    private static void C0(i p0, long p1) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 5]
        }
        p0.a(p1, r2, p1, r2);
        return;
    }

    private void D0(i p0) {
        this.h = p0;
        if (p0 == null || p0 == 0) {
            // jump to target [offset 4]
        }
        this.i = 0;
        this.k = 0;
        return;
    }

    public static void E0(Activity p0, String p1, b$d p2) {
        String var1 = m0.x0(p0);
        boolean var2 = TextUtils.isEmpty(p1);
        if (var2 != null && var2 != 0) {
            // jump to target [offset 8]
        }
        String var6 = d.s(var1, "&login_hint=", p1);
        b var7 = b.D(p0, var6, 0, 0, 0, "https://yxb31d3cb91f694e99bc65b2ed68322b14.oauth.yandex.ru/auth/finish?platform=android", p2);
        var7.show();
        return;
        b var10 = c.h();
        b var11 = var10.d("WEBVIEW CREATE");
        b var12 = var11.l(var6);
        var12.h();
        Toast var14 = Toast.makeText(var6, 2131951934, 1);
        var14.show();
        Toast var16 = Toast.makeText(var14, 2131951934, 1);
        var16.show();
        return;
    }

    private static void F0(c p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 12]
        }
        boolean var4 = p0.isCancelled();
        if (var4 != null && var4 != 0) {
            // jump to target [offset 3]
        }
        b.j();
        return;
    }

    private void H0(c p0, c p1) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 90]
        }
        if (p0 == c.e) {
            // jump to target [offset 86]
        }
        c$b var7 = p0.b();
        if (var7 == c$b.q) {
            // jump to target [offset 78]
        }
        String var11 = p0.a();
        boolean var12 = TextUtils.isEmpty(var11);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 3]
        }
        m0.F0(p1);
        i var17 = this.z0();
        d var18 = var17.g(p0);
        boolean var19 = var18.b();
        if (var19 != null && var19 != 0) {
            // jump to target [offset 33]
        }
        boolean var23 = var18.c();
        if (var23 == null || var23 == 0) {
            // jump to target [offset 3]
        }
        String var27 = var18.a();
        StringBuilder var28 = new StringBuilder("Yandex operation failed: ");
        StringBuilder var29 = var28.append(var27);
        String var30 = var28.toString();
        j var31 = new j(var30);
        throw var31;
        Thread.sleep(2000L, "Yandex operation failed: ");
        Thread var34 = Thread.currentThread();
        var34.interrupt();
        y5.p(var31);
        return;
    }

    private void I0(j p0, k0 p1, long p2, boolean p3, c p4, i p5) {
        m0.F0(p4);
        i var2 = this.z0();
        String var3 = p0.v();
        c var4 = var2.i(var3, p3);
        i var5 = this.z0();
        m0$a var6 = new m0$a(this, p1, p2, r5);
        m0$b var7 = new m0$b(this, p5, p4);
        var5.m(var4, var6, var7);
        return;
        if (p4 == null || p4 == 0) {
            // jump to target [offset 15]
        }
        boolean var13 = p4.isCancelled();
        if (var13 != null && var13 != 0) {
            // jump to target [offset 3]
        }
        a var17 = new a(var4);
        throw var17;
        if ((var4 instanceof IOException) == null || (var4 instanceof IOException) == 0) {
            // jump to target [offset 17]
        }
        Throwable var22 = var4.getCause();
        if ((var22 instanceof j) == null || (var22 instanceof j) == 0) {
            // jump to target [offset 9]
        }
        Throwable var26 = var4.getCause();
        throw var26;
        j var28 = this.u0("yandex writeFile", var26);
        throw var28;
    }

    public static String n0(SharedPreferences p0, g1 p1, int p2) {
        String var1 = m0.w0(p0, p1, p2);
        return var1;
    }

    public static Logger o0() {
        return m0.l;
    }

    public static o p0(m0 p0) {
        return p0.j;
    }

    public static o q0(m0 p0, o p1) {
        p0.j = p1;
        return p1;
    }

    public static int r0(int p0) {
        int var1 = m0.y0(p0);
        return var1;
    }

    public static void s0(m0 p0, i p1) {
        p0.D0(p1);
        return;
    }

    private static void t0(j p0, c p1) {
        boolean var1 = p0.h();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 6]
        }
        m0.F0(p1);
        return;
        e.n();
        return;
    }

    private j u0(String p0, Exception p1) {
        if ((p1 instanceof j) == null || (p1 instanceof j) == 0) {
            // jump to target [offset 5]
        }
        return p1;
        if ((p1 instanceof g) == null || (p1 instanceof g) == 0) {
            // jump to target [offset 95]
        }
        int var8 = p1.a();
        if (var8 == 401) {
            // jump to target [offset 78]
        }
        if (var8 == 409) {
            // jump to target [offset 67]
        }
        if (var8 == 413) {
            // jump to target [offset 57]
        }
        if (var8 == 429) {
            // jump to target [offset 39]
        }
        if (var8 == 500) {
            // jump to target [offset 35]
        }
        if (var8 == 507) {
            // jump to target [offset 25]
        }
        if (var8 == 403) {
            // jump to target [offset 54]
        }
        if (var8 == 404) {
            // jump to target [offset 11]
        }
        j var33 = new j(p1);
        return var33;
        t var35 = new t(p1);
        return var35;
        s var37 = new s(p1);
        return var37;
        int var39 = var37.a();
        String var40 = String.valueOf(var39);
        y var41 = new y(var40, p1);
        return var41;
        d0 var43 = new d0(p1);
        return var43;
        f var45 = new f(0, p1);
        return var45;
        e var47 = new e(p1);
        return var47;
        j var49 = d.b(var47, p1);
        return var49;
    }

    private void v0(j p0) {
        boolean var1 = p0.h();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 35]
        }
        i var5 = this.z0();
        String var6 = p0.v();
        c var7 = var5.b(var6, 0);
        this.H0(var7, 0);
        return;
        j var10 = this.u0("yandex deleteFile", var7);
        throw var10;
        g.m(var10);
        return;
        e.n();
        return;
    }

    private static String w0(SharedPreferences p0, g1 p1, int p2) {
        String var1 = d.q("account_name_", p2, p0, 0);
        int var2 = i.d("version_", p2, p0, 0);
        if (var2 >= 4) {
            // jump to target [offset 3]
        }
        return var1;
        int var7 = m0.y0(var2);
        a var8 = a.a();
        String var9 = var8.b(i.Y0);
        String var10 = p1.a(var7, var9, var1);
        return var10;
    }

    private static String x0(Context p0) {
        g var1 = g.c(p0);
        String var2 = var1.a(i.Y0);
        Locale var3 = Locale.getDefault();
        String var4 = var3.getLanguage();
        boolean var5 = "ru".equalsIgnoreCase(var4);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 9]
        }
        String var9 = e.a("https://oauth.yandex.ru/authorize?response_type=token&client_id=", var2);
        return var9;
        String var11 = e.a("https://oauth.yandex.com/authorize?response_type=token&client_id=", var9);
        return var11;
    }

    private static int y0(int p0) {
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

    private i z0() {
        if (this.i == null || this.i == 0) {
            // jump to target [offset 5]
        }
        if (this.h == null || this.h == 0) {
            // jump to target [offset 3]
        }
        return this.h;
        h var8 = new h("Not connected : yandex");
        throw var8;
    }

    public j A(String p0) {
        String var1 = h1.V(p0);
        boolean var2 = h1.a.equals(var1);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 7]
        }
        if (this.k == null || this.k == 0) {
            // jump to target [offset 3]
        }
        return this.k;
        i var10 = this.z0();
        g$a var11 = new g$a();
        g$a var12 = var11.d(var1);
        g$a var13 = var12.e("S");
        g var14 = var13.a();
        e var15 = var10.h(var14);
        y1 var16 = new y1(this, var15, var1);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 9]
        }
        this.k = var16;
        return var16;
        return var16;
        j var23 = this.u0("yandex getFileInfo", var1);
        throw var23;
        int var25 = var2.a();
        if (var25 != 404) {
            // jump to target [offset 9]
        }
        y1 var29 = new y1(this, 0, var23);
        return var29;
        j var31 = this.u0(var29, 0);
        throw var31;
    }

    public InputStream B(String p0, String p1, String p2) {
        if (p2 == null || p2 == 0) {
            // jump to target [offset 17]
        }
        boolean var4 = p2.startsWith("url=");
        if (var4 != null && var4 != 0) {
            // jump to target [offset 3]
        }
        String var8 = p2.substring(4);
        i var9 = this.z0();
        g$a var10 = new g$a();
        g$a var11 = var10.d(var8);
        g$a var12 = var11.e("S");
        g var13 = var12.a();
        e var14 = var9.h(var13);
        String var15 = var14.h();
        boolean var16 = TextUtils.isEmpty(var15);
        if (var16 == null || var16 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        String var21 = var14.h();
        if (var21 != null && var21 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        i var26 = this.z0();
        InputStream var27 = var26.f(var21, 0L, r1);
        return var27;
    }

    public boolean C(j p0) {
        return 1;
    }

    public List D(j p0, i$f p1) {
        boolean var1 = p0.h();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 139]
        }
        boolean var5 = p0.isDirectory();
        b.c(var5);
        ArrayList var7 = new ArrayList();
        i var8 = this.z0();
        g$a var9 = new g$a();
        String var10 = p0.v();
        g$a var11 = var9.d(var10);
        Integer var12 = Integer.valueOf(1000);
        g$a var13 = var11.b(var12);
        Integer var14 = Integer.valueOf(0);
        g$a var15 = var13.c(var14);
        g$a var16 = var15.e("S");
        g var17 = var16.a();
        e var18 = var8.h(var17);
        f var19 = var18.i();
        if (var19 != null && var19 != 0) {
            // jump to target [offset 4]
        }
        List var23 = var19.a();
        if (var23 == null || var23 == 0) {
            // jump to target [offset 55]
        }
        boolean var27 = var23.isEmpty();
        if (var27 == null || var27 == 0) {
            // jump to target [offset 3]
        }
        Iterator var31 = var23.iterator();
        boolean var32 = var31.hasNext();
        if (var32 == null || var32 == 0) {
            // jump to target [offset 27]
        }
        Object var36 = var31.next();
        if (var36 == null || var36 == 0) {
            // jump to target [offset -12]
        }
        b var40 = var36.g();
        if (var40 == null || var40 == 0) {
            // jump to target [offset -18]
        }
        y1 var44 = new y1(this, var36, 0);
        boolean var45 = var7.add(var44);
        int var46 = var23.size();
        int var47 = var19.b();
        if (var47 > 0) {
            // jump to target [offset -114]
        }
        return var7;
        j var52 = this.u0("yandex listChildren", p0);
        throw var52;
        e.n();
        return 0;
    }

    public int E(String p0, String p1) {
        return -1;
    }

    public String F(j p0) {
        if ((p0 instanceof y1) == null || (p0 instanceof y1) == 0) {
            // jump to target [offset 42]
        }
        boolean var4 = p0.X();
        if (var4 != null && var4 != 0) {
            // jump to target [offset 3]
        }
        String var8 = p0.W();
        if (var8 != null && var8 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        StringBuilder var13 = new StringBuilder("url=");
        String var14 = Uri.encode(var8);
        StringBuilder var15 = var13.append(var14);
        String var16 = var13.toString();
        String var17 = e0.g0(p0, var16);
        return var17;
        return var13;
    }

    public void G(j p0) {
        this.v0(p0);
        return;
    }

    public void G0(Activity p0, Fragment p1, String p2, int p3, c$a p4) {
        m0$c var1 = new m0$c(this, p0, p2, p3, p1, p4);
        v.Y(var1);
        return;
    }

    public InputStream H(j p0, long p1) {
        boolean var1 = p0.h();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 23]
        }
        i var5 = this.z0();
        String var6 = p0.v();
        InputStream var7 = var5.e(var6, p1, r4);
        return var7;
        j var9 = this.u0("yandex getInputStream", var7);
        throw var9;
        e.n();
        return 0;
    }

    public void I(Activity p0, Fragment p1, c$a p2) {
        if (this.j == null || this.j == 0) {
            // jump to target [offset 18]
        }
        boolean var4 = this.j.isCancelled();
        if (var4 != null && var4 != 0) {
            // jump to target [offset 12]
        }
        boolean var8 = this.j.e();
        Context var9 = this.p();
        int var10 = this.t();
        m0$d var11 = new m0$d(var9, this.j, p1, this, var10, p2);
        this.j = var11;
        o var13 = var11.i(new Object[0]);
        return;
        if (p2 == null || p2 == 0) {
            // jump to target [offset 12]
        }
        p2.H();
        String var19 = this.j.getMessage();
        p2.W(0, var19);
        return;
    }

    public boolean J() {
        return 0;
    }

    public void K(j p0, k0 p1, String p2, long p3, Long p4, a0 p5, boolean p6, c p7, i p8) {
        this.I0(p0, p1, p3, r5, 0, p7, p8);
        return;
    }

    public void L(j p0, j p1, c p2, i p3) {
        m0.t0(p0, p2);
        i var2 = this.z0();
        String var3 = p0.v();
        String var4 = p1.v();
        c var5 = var2.a(var3, var4, 0);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 23]
        }
        String var9 = var5.a();
        if (var9 == null || var9 == 0) {
            // jump to target [offset 17]
        }
        this.H0(var5, p2);
        long var14 = p0.i();
        m0.C0(p3, var14, var5);
        return;
        j var17 = new j("response body null error");
        throw var17;
        j var19 = this.u0("yandex copyFile", var17);
        throw var19;
        throw var19;
    }

    public void M(j p0, j p1, c p2, i p3) {
        m0.t0(p0, p2);
        boolean var2 = p1.h();
        b.a(var2);
        i var4 = this.z0();
        String var5 = p0.v();
        String var6 = p1.v();
        c var7 = var4.l(var5, var6, 0);
        if (var7 == null || var7 == 0) {
            // jump to target [offset 23]
        }
        String var11 = var7.a();
        if (var11 == null || var11 == 0) {
            // jump to target [offset 17]
        }
        this.H0(var7, p2);
        long var16 = p0.i();
        m0.C0(p3, var16, var7);
        return;
        j var19 = new j("response body null error");
        throw var19;
        j var21 = this.u0("yandex moveFile", var19);
        throw var21;
        throw var21;
    }

    public boolean N(j p0) {
        boolean var1 = p0.h();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        i var6 = this.z0();
        String var7 = p0.v();
        c var8 = var6.k(var7);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 10]
        }
        String var12 = var8.a();
        if (var12 == null || var12 == 0) {
            // jump to target [offset 4]
        }
        return 1;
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
        this.v0(p0);
        return;
    }

    public boolean R(j p0, j p1) {
        return 1;
    }

    public boolean a() {
        if (this.i == null || this.i == 0) {
            // jump to target [offset 8]
        }
        if (this.h == null || this.h == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public void b() {
        this.i = 0;
        this.k = 0;
        return;
    }

    public boolean b0() {
        return 1;
    }

    public boolean k0() {
        return 1;
    }

    public void m(j p0, String p1, boolean p2, boolean p3, h p4, c p5) {
        this.o(p0, p1, p2, p3, p4, p5);
        return;
    }

    public void m0(j p0, k0 p1, String p2, long p3, Long p4, a0 p5, boolean p6, c p7, i p8) {
        this.I0(p0, p1, p3, r5, 1, p7, p8);
        return;
    }

    public s1 z() {
        i var1 = this.z0();
        b var2 = var1.c();
        long var3 = var2.a();
        long var4 = var2.b();
        s1 var5 = new s1(var3, r3, var4, r5);
        return var5;
        j var7 = this.u0("yandex getStorageSpace", var2);
        throw var7;
    }
}
