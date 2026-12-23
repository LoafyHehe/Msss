// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.file.i0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.Fragment;
import ax.c7.h;
import ax.c7.i;
import ax.h7.a;
import ax.q7.c;
import ax.w6.j;
import ax.x6.a0;
import ax.x6.k0;
import ax.x6.m1;
import ax.x6.o0;
import ax.x6.p1;
import ax.x6.q1;
import ax.x6.r1;
import ax.x6.s1;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.logging.Logger;

public class i0 extends i implements m1 {

    public static final String n;
    private static final Logger o;
    private static i0$b p;
    private h0 h;
    private boolean i;
    private String j;
    r1 k;
    p1 l;
    q1 m;

    static {
        Logger var1 = Logger.getLogger("FileManager.SmbFileHelper");
        i0.o = var1;
        return;
    }

    public i0() {
        super();
        return;
    }

    private String A0() {
        Context var1 = this.p();
        SharedPreferences var2 = var1.getSharedPreferences("SMBPrefs", 0);
        StringBuilder var3 = new StringBuilder("lastResolvedIp_");
        int var4 = this.t();
        StringBuilder var5 = var3.append(var4);
        String var6 = var3.toString();
        String var7 = var2.getString(var6, 0);
        return var7;
    }

    private static String B0(String p0) {
        int var1 = p0.indexOf("/", 1);
        if (var1 != -1) {
            // jump to target [offset 7]
        }
        String var5 = p0.substring(1);
        return var5;
        String var7 = var5.substring(1, var1);
        return var7;
    }

    public static String E0(String p0, String p1) {
        String var1 = l.l(p0, p1);
        return var1;
    }

    private boolean F0() {
        Context var1 = this.p();
        SharedPreferences var2 = var1.getSharedPreferences("SMBPrefs", 0);
        StringBuilder var3 = new StringBuilder("hostConcatDomain_");
        int var4 = this.t();
        StringBuilder var5 = var3.append(var4);
        String var6 = var3.toString();
        boolean var7 = var2.getBoolean(var6, 0);
        return var7;
    }

    public static boolean G0(String p0) {
        boolean var1 = "/".equals(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var6 = p0.startsWith("/");
        if (var6 != null && var6 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        int var11 = p0.indexOf("/", 1);
        if (var11 >= 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    private void I0(boolean p0) {
        Context var1 = this.p();
        SharedPreferences var2 = var1.getSharedPreferences("SMBPrefs", 0);
        SharedPreferences$Editor var3 = var2.edit();
        StringBuilder var4 = new StringBuilder("hostConcatDomain_");
        int var5 = this.t();
        StringBuilder var6 = var4.append(var5);
        String var7 = var4.toString();
        SharedPreferences$Editor var8 = var3.putBoolean(var7, p0);
        var3.apply();
        return;
    }

    private void K0(String p0) {
        Context var1 = this.p();
        SharedPreferences var2 = var1.getSharedPreferences("SMBPrefs", 0);
        SharedPreferences$Editor var3 = var2.edit();
        StringBuilder var4 = new StringBuilder("lastResolvedIp_");
        int var5 = this.t();
        StringBuilder var6 = var4.append(var5);
        String var7 = var4.toString();
        SharedPreferences$Editor var8 = var3.putString(var7, p0);
        var3.apply();
        return;
    }

    private boolean M0() {
        if (this.h.a == i0$c.q) {
            // jump to target [offset 9]
        }
        if (this.h.a != i0$c.X) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    private boolean N0() {
        if (this.h.a == i0$c.Y) {
            // jump to target [offset 9]
        }
        if (this.h.a != i0$c.X) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    private void O0(j p0, k0 p1, long p2, Long p3, boolean p4, c p5, i p6) {
        boolean var1 = this.M0();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 19]
        }
        OutputStream var5 = this.l.h(p0, p4);
        OutputStream var6 = this.m.q(this.l, var5);
        InputStream var7 = p1.b();
        long var8 = j0.c(var7, var5, p2, r5, p5, p6);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 11]
        }
        var5.close();
        this.m.printStackTrace();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 7]
        }
        var7.close();
        if (p3 == null || p3 == 0) {
            // jump to target [offset 9]
        }
        long var21 = p3.longValue();
        boolean var22 = this.d(this.l, var21, p2);
        return;
        if ((this.m instanceof z0) == null || (this.m instanceof z0) == 0) {
            // jump to target [offset 28]
        }
        j var27 = p1.a("smb1 writeFile", this.m);
        Class var28 = var27.getClass();
        boolean var29 = j.class.equals(var28);
        if (var29 == null || var29 == 0) {
            // jump to target [offset 3]
        }
        throw var27;
        boolean var34 = this.M0();
        if (var34 != null && var34 != 0) {
            // jump to target [offset 15]
        }
        Throwable var38 = this.m.getCause();
        if ((var38 instanceof f0) == null || (var38 instanceof f0) == 0) {
            // jump to target [offset 7]
        }
        j var42 = q1.g(this.m);
        throw var42;
        j var44 = this.t0("smb write file", var42);
        throw var44;
        if (var5 == null || var5 == 0) {
            // jump to target [offset 11]
        }
        var5.close();
        this.m.printStackTrace();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 5]
        }
        var5.close();
        throw var44;
    }

    public static int n0(int p0) {
        int var1 = i0.w0(p0);
        return var1;
    }

    public static void o0(i0 p0) {
        p0.u0();
        return;
    }

    public static boolean p0(i0 p0) {
        boolean var1 = p0.F0();
        return var1;
    }

    public static void q0(i0 p0, boolean p1) {
        p0.I0(p1);
        return;
    }

    public static String r0(i0 p0) {
        String var1 = p0.A0();
        return var1;
    }

    public static void s0(i0 p0, String p1) {
        p0.K0(p1);
        return;
    }

    private j t0(String p0, IOException p1) {
        Throwable var1 = p1.getCause();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 25]
        }
        if ((var1 instanceof TimeoutException) == null || (var1 instanceof TimeoutException) == 0) {
            // jump to target [offset 8]
        }
        q var8 = new q(p0, p1);
        return var8;
        Throwable var10 = var8.getCause();
        if (var8 == var10) {
            // jump to target [offset 7]
        }
        Throwable var14 = var8.getCause();
        j var15 = d.b(p0, p1);
        return var15;
    }

    private void u0() {
        if (this.m == null || this.m == 0) {
            // jump to target [offset 5]
        }
        this.m.l();
        return;
    }

    private static int w0(int p0) {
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

    public static i0$b y0(Context p0) {
        if (i0.p != null && i0.p != 0) {
            // jump to target [offset 13]
        }
        Context var4 = p0.getApplicationContext();
        i0$b var5 = new i0$b(var4);
        i0.p = var5;
        return var5;
    }

    public j A(String p0) {
        r1 var1 = this.x0(p0);
        return var1;
    }

    public InputStream B(String p0, String p1, String p2) {
        InputStream var1 = this.x(p0, p1);
        return var1;
    }

    public boolean C(j p0) {
        return 1;
    }

    public h0 C0() {
        return this.h;
    }

    public List D(j p0, i$f p1) {
        boolean var1 = p0.h();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 29]
        }
        boolean var5 = p0.isDirectory();
        b.c(var5);
        boolean var7 = this.M0();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 9]
        }
        List var11 = this.l.n(p0);
        return var11;
        List var13 = this.m.w(var11);
        return var13;
        e.n();
        return 0;
    }

    public String D0(String p0) {
        String var1 = this.v0();
        String var2 = i0.E0(var1, p0);
        return var2;
    }

    public int E(String p0, String p1) {
        return -1;
    }

    public String F(j p0) {
        boolean var1 = this.c0(p0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        String var6 = i.T(0);
        return var6;
    }

    public void G(j p0) {
        b.g("not support delete file recursively");
        return;
    }

    public InputStream H(j p0, long p1) {
        h0 var1 = this.C0();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 37]
        }
        boolean var5 = this.N0();
        if (var5 != null && var5 != 0) {
            // jump to target [offset 9]
        }
        InputStream var9 = this.l.f(p0, p1, r5);
        return var9;
        InputStream var11 = this.m.p(var9, p1, r5);
        return var11;
        boolean var13 = this.M0();
        if (var13 == null || var13 == 0) {
            // jump to target [offset 9]
        }
        InputStream var17 = this.l.f(var11, p1, r5);
        return var17;
        throw this.l;
        h var20 = new h("Not connected to server");
        throw var20;
    }

    public void H0(boolean p0) {
        this.i = p0;
        return;
    }

    public void I(Activity p0, Fragment p1, c$a p2) {
        Context var1 = this.p();
        int var2 = this.t();
        i0$a var3 = new i0$a(var1, this, p2, var2);
        o var4 = var3.i(new String[0]);
        return;
        var3.printStackTrace();
        if (p2 == null || p2 == 0) {
            // jump to target [offset 12]
        }
        p2.H();
        String var11 = var3.getMessage();
        p2.W(0, var11);
        return;
    }

    public boolean J() {
        return 0;
    }

    public void J0(String p0) {
        boolean var1 = TextUtils.isEmpty(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 11]
        }
        String var5 = this.y();
        this.j = var5;
        this.k = 0;
        return;
        this.j = var5;
        this.k = 0;
        return;
    }

    public void K(j p0, k0 p1, String p2, long p3, Long p4, a0 p5, boolean p6, c p7, i p8) {
        boolean var1 = p0.h();
        b.a(var1);
        this.O0(p0, p1, p3, r4, p4, 0, p7, p8);
        return;
    }

    public void L(j p0, j p1, c p2, i p3) {
        k0 var1 = this.s(p0);
        String var2 = p0.m();
        long var3 = p0.i();
        long var4 = p0.j();
        Long var5 = Long.valueOf(var4, r1);
        a0 var6 = p0.u();
        this.K(p1, var1, var2, var3, r5, var5, var6, 0, p2, p3);
        return;
    }

    public void L0(h0 p0) {
        this.H0(1);
        this.h = p0;
        if (p0.a == i0$c.q) {
            // jump to target [offset 6]
        }
        if (p0.a != i0$c.X) {
            // jump to target [offset 11]
        }
        this.l.q(p0.c, p0.d);
        if (this.m == null || this.m == 0) {
            // jump to target [offset 11]
        }
        this.m.F(p0.h, p0.g, p0.i);
        return;
    }

    public void M(j p0, j p1, c p2, i p3) {
        boolean var1 = p1.h();
        b.a(var1);
        long var3 = p0.i();
        boolean var4 = this.M0();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 8]
        }
        this.l.o(p0, p1);
        this.m.x(p0, p1);
        if (p3 == null || p3 == 0) {
            // jump to target [offset 5]
        }
        p3.a(var3, r1, var3, r1);
        return;
    }

    public boolean N(j p0) {
        boolean var1 = this.M0();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 9]
        }
        boolean var5 = this.l.c(p0);
        return var5;
        boolean var7 = this.m.i(var5);
        return var7;
    }

    public boolean O(j p0) {
        boolean var1 = this.M0();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 9]
        }
        boolean var5 = this.l.b(p0);
        return var5;
        boolean var7 = this.m.h(var5);
        return var7;
    }

    public boolean P() {
        return 0;
    }

    public void Q(j p0) {
        boolean var1 = this.M0();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 8]
        }
        this.l.d(p0);
        return;
        this.m.k(p0);
        return;
    }

    public boolean R(j p0, j p1) {
        i var1 = p0.G();
        if (var1 != i.R0) {
            // jump to target [offset 45]
        }
        i var5 = p1.G();
        if (var5 == i.R0) {
            // jump to target [offset 3]
        }
        String var9 = p0.K();
        String var10 = p1.K();
        boolean var11 = "/".equals(var9);
        if (var11 != null && var11 != 0) {
            // jump to target [offset 22]
        }
        boolean var15 = "/".equals(var10);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 3]
        }
        String var19 = i0.B0(var9);
        String var20 = i0.B0(var10);
        boolean var21 = var19.equals(var20);
        return var21;
        return 0;
    }

    public void Z(Context p0, o0 p1) {
        super.Z(p0, p1);
        p1 var2 = new p1(this);
        this.l = var2;
        boolean var4 = t.i();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 9]
        }
        q1 var8 = new q1(this);
        this.m = var8;
        return;
    }

    public boolean a() {
        return this.i;
    }

    public void b() {
        this.H0(0);
        this.u0();
        return;
    }

    public boolean d(j p0, long p1) {
        if (r3 >= 0) {
            // jump to target [offset 3]
        }
        return 0;
        if ((p0 instanceof r1) != null && (p0 instanceof r1) != 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var9 = this.M0();
        if (var9 == null || var9 == 0) {
            // jump to target [offset 10]
        }
        this.l.p(p0, p1, r7);
        this.m.E(p0, p1, r7);
        return 1;
        1.printStackTrace();
        return 0;
    }

    public boolean d0(j p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var5 = h1.F(p0);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    public boolean f0() {
        return 0;
    }

    public a h0(String p0, int p1) {
        boolean var1 = this.a();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 56]
        }
        boolean var5 = this.M0();
        if (var5 != null && var5 != 0) {
            // jump to target [offset 9]
        }
        a var9 = this.m.D(p0, p1);
        return var9;
        String var11 = h1.f(var9);
        StringBuilder var12 = new StringBuilder("SMB1 does not support proxy file :");
        StringBuilder var13 = var12.append(this.h.a);
        StringBuilder var14 = var12.append(",");
        StringBuilder var15 = var12.append(var11);
        String var16 = var12.toString();
        b.g(var16);
        t var18 = new t("SMB1 does not support proxy file.");
        throw var18;
        h var20 = new h("Not connected to server");
        throw var20;
    }

    public boolean j0() {
        return 0;
    }

    public boolean k0() {
        return 0;
    }

    public void m(j p0, String p1, boolean p2, boolean p3, h p4, c p5) {
        this.o(p0, p1, p2, p3, p4, p5);
        return;
        throw r0;
    }

    public void m0(j p0, k0 p1, String p2, long p3, Long p4, a0 p5, boolean p6, c p7, i p8) {
        this.O0(p0, p1, p3, r5, p4, 1, p7, p8);
        return;
    }

    public String r() {
        return this.j;
    }

    public String v0() {
        return this.h.d;
    }

    public r1 x0(String p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 45]
        }
        b var4 = c.h();
        b var5 = var4.d("SMBGFI!!!:");
        b var6 = var5.j();
        StringBuilder var7 = new StringBuilder("smbtype:");
        String var8 = this.h.a.name();
        StringBuilder var9 = var7.append(var8);
        String var10 = var7.toString();
        b var11 = var6.g(var10);
        var11.h();
        boolean var13 = p0.equals(this.j);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 7]
        }
        if (this.k == null || this.k == 0) {
            // jump to target [offset 3]
        }
        return this.k;
        h0 var21 = this.C0();
        if (var21 == null || var21 == 0) {
            // jump to target [offset 26]
        }
        boolean var25 = this.M0();
        if (var25 == null || var25 == 0) {
            // jump to target [offset 9]
        }
        r1 var29 = this.l.e(p0);
        r1 var30 = this.m.o(var29);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 4]
        }
        this.k = var30;
        return var30;
        String var36 = h1.f(var30);
        b var37 = c.h();
        b var38 = var37.f();
        b var39 = var38.b("NOT CONNECT CALL GET FILE INFO");
        b var40 = var39.j();
        StringBuilder var41 = new StringBuilder("ext:");
        StringBuilder var42 = var41.append(var36);
        String var43 = var41.toString();
        b var44 = var40.g(var43);
        var44.h();
        h var46 = new h("Not connected to server");
        throw var46;
    }

    public s1 z0(j p0) {
        boolean var1 = this.M0();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 9]
        }
        s1 var5 = this.l.i(p0);
        return var5;
        s1 var7 = this.m.s(var5);
        return var7;
    }
}
