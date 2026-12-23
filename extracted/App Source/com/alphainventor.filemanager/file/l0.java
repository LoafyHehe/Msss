// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.file.l0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.Fragment;
import ax.c7.h;
import ax.c7.i;
import ax.km.a;
import ax.lm.a;
import ax.q7.c;
import ax.q7.o;
import ax.u6.o;
import ax.w6.j;
import ax.x6.a0;
import ax.x6.k0;
import ax.x6.s1;
import java.io.InputStream;
import java.util.List;
import java.util.logging.Logger;

public class l0 extends i {

    private static final Logger u;
    private static l0$c v;
    boolean h;
    String i;
    String j;
    boolean k;
    String l;
    String m;
    a n;
    protected o o;
    j p;
    int q;
    private boolean r;
    private Integer s;
    private Boolean t;

    static {
        Logger var1 = Logger.getLogger("FileManager.WebDAVFileHelper");
        l0.u = var1;
        return;
    }

    public l0() {
        super();
        return;
    }

    public static int A0() {
        return 443;
    }

    private static int C0(int p0) {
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

    public static l0$c E0(Context p0) {
        if (l0.v != null && l0.v != 0) {
            // jump to target [offset 13]
        }
        Context var4 = p0.getApplicationContext();
        l0$c var5 = new l0$c(var4);
        l0.v = var5;
        return var5;
    }

    private boolean I0() {
        Context var1 = this.p();
        SharedPreferences var2 = var1.getSharedPreferences("WebDAVPrefs", 0);
        StringBuilder var3 = new StringBuilder("expectcontinue_");
        int var4 = this.t();
        StringBuilder var5 = var3.append(var4);
        String var6 = var3.toString();
        boolean var7 = this.z0();
        boolean var8 = var2.getBoolean(var6, var7);
        return var8;
    }

    private static String N0(o p0) {
        String var1 = l0.r0(p0);
        String var2 = p0.f();
        boolean var3 = TextUtils.isEmpty(var2);
        if (var3 != null && var3 != 0) {
            // jump to target [offset 15]
        }
        String var7 = p0.f();
        String var8 = h1.V(var7);
        String var9 = l.l(var1, var8);
        return var9;
        return var1;
    }

    public static void O0(Context p0) {
        if (Build$VERSION.SDK_INT >= 29) {
            // jump to target [offset 5]
        }
        i.a0(p0);
        return;
    }

    private boolean R0(int p0) {
        if (p0 == ServerType.TYPE_COMMON) {
            // jump to target [offset 9]
        }
        if (p0 != ServerType.TYPE_NGINX) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    private void S0(boolean p0) {
        Context var1 = this.p();
        SharedPreferences var2 = var1.getSharedPreferences("WebDAVPrefs", 0);
        SharedPreferences$Editor var3 = var2.edit();
        StringBuilder var4 = new StringBuilder("expectcontinue_");
        int var5 = this.t();
        StringBuilder var6 = var4.append(var5);
        String var7 = var4.toString();
        SharedPreferences$Editor var8 = var3.putBoolean(var7, p0);
        var8.apply();
        return;
    }

    private void X0(j p0, k0 p1, String p2, long p3, Long p4, boolean p5, c p6, i p7, boolean p8) {
        boolean var1 = p0.h();
        b.a(var1);
        a var3 = this.K0(p3, r6);
        if (var3 != null && var3 != 0) {
            // jump to target [offset 6]
        }
        a var7 = this.y0();
        InputStream var8 = p1.b();
        String var9 = this.L0(p0);
        i1 var10 = new i1(var8, 0L, r4, p3, r6, p6, p7);
        var7.c(var9, var10, p2, p8, p3, r6, p4);
        boolean var12 = this.I0();
        if (var12 == p8) {
            // jump to target [offset 8]
        }
        this.S0(p8);
        this.r = 1;
        return;
        Throwable var19 = var12.getCause();
        if ((var19 instanceof a) != null && (var19 instanceof a) != 0) {
            // jump to target [offset 80]
        }
        int var23 = var12.b();
        if (var23 == 408) {
            // jump to target [offset 10]
        }
        Throwable var27 = var12.getCause();
        if ((var27 instanceof SocketTimeoutException) == null || (var27 instanceof SocketTimeoutException) == 0) {
            // jump to target [offset 28]
        }
        if (this.r != null && this.r != 0) {
            // jump to target [offset 24]
        }
        this.r = 1;
        this.X0(p0, p1, p2, p3, r6, p4, p5, p6, p7, r11);
        return;
        Throwable var37 = var12.getCause();
        if (var37 == null || var37 == 0) {
            // jump to target [offset 25]
        }
        Throwable var41 = var12.getCause();
        Throwable var42 = var41.getCause();
        if ((var42 instanceof a) == null || (var42 instanceof a) == 0) {
            // jump to target [offset 13]
        }
        Throwable var46 = var12.getCause();
        Throwable var47 = var46.getCause();
        throw var47;
        j var49 = this.t0("webdav writeFile", var12);
        throw var49;
        Throwable var51 = var12.getCause();
        throw var51;
    }

    public static int n0(int p0) {
        int var1 = l0.C0(p0);
        return var1;
    }

    public static String o0(o p0) {
        String var1 = l0.r0(p0);
        return var1;
    }

    public static Logger p0() {
        return l0.u;
    }

    public static String q0(o p0) {
        String var1 = l0.N0(p0);
        return var1;
    }

    private static String r0(o p0) {
        boolean var1 = p0.o();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 31]
        }
        StringBuilder var5 = new StringBuilder("https://");
        String var6 = p0.d();
        StringBuilder var7 = var5.append(var6);
        StringBuilder var8 = var5.append(":");
        int var9 = p0.h();
        StringBuilder var10 = var5.append(var9);
        String var11 = var5.toString();
        return var11;
        StringBuilder var13 = new StringBuilder("http://");
        String var14 = var11.d();
        StringBuilder var15 = var13.append(var14);
        StringBuilder var16 = var13.append(":");
        int var17 = var11.h();
        StringBuilder var18 = var13.append(var17);
        String var19 = var13.toString();
        return var19;
    }

    private int x0(String p0) {
        int var1 = p0.indexOf("://");
        int var2 = p0.indexOf("/", var1);
        return var2;
    }

    private boolean z0() {
        if (this.i == null || this.i == 0) {
            // jump to target [offset 12]
        }
        boolean var4 = this.i.startsWith("https://magentacloud.de");
        if (var4 == null || var4 == 0) {
            // jump to target [offset 4]
        }
        return 0;
        return 1;
    }

    public j A(String p0) {
        boolean var1 = p0.equals("/");
        if (var1 == null || var1 == 0) {
            // jump to target [offset 7]
        }
        if (this.p == null || this.p == 0) {
            // jump to target [offset 3]
        }
        return this.p;
        a var9 = this.y0();
        if (var9 == null || var9 == 0) {
            // jump to target [offset 69]
        }
        List var13 = this.Q0(var9, p0, 0, 0);
        int var14 = var13.size();
        if (var14 != null && var14 != 0) {
            // jump to target [offset 10]
        }
        x1 var18 = new x1(this, p0);
        return var18;
        if (this.k != null && this.k != 0) {
            // jump to target [offset 30]
        }
        boolean var23 = this.R0(this.q);
        if (var23 == null || var23 == 0) {
            // jump to target [offset 19]
        }
        Object var27 = var13.get(0);
        String var28 = var27.k();
        if (var28 == null || var28 == 0) {
            // jump to target [offset 7]
        }
        this.w0(var28, this.j, p0);
        this.k = 1;
        Object var34 = var13.get(0);
        x1 var35 = new x1(this, var34);
        if (var18 == null || var18 == 0) {
            // jump to target [offset 4]
        }
        this.p = var35;
        return var35;
        h var41 = new h("Not connected : webdav");
        throw var41;
        int var43 = var41.b();
        if (var43 != 404) {
            // jump to target [offset 8]
        }
        x1 var47 = new x1(this, p0);
        return var47;
        j var49 = this.t0("webdav getfileinfo", var47);
        throw var49;
    }

    public InputStream B(String p0, String p1, String p2) {
        if (this.q != ServerType.TYPE_NEXTCLOUD) {
            // jump to target [offset 34]
        }
        if (p2 == null || p2 == 0) {
            // jump to target [offset 32]
        }
        boolean var7 = p2.equalsIgnoreCase("haspreview=true");
        if (var7 == null || var7 == 0) {
            // jump to target [offset 24]
        }
        String var11 = this.F0();
        int var12 = this.J0();
        String var13 = x.p1(var11, var12, p1);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 8]
        }
        InputStream var17 = this.D0(var13, 0L, ServerType.TYPE_NEXTCLOUD);
        return var17;
        InputStream var19 = this.x(var17, var13);
        return var19;
    }

    public String B0(String p0) {
        int var1 = this.x0(p0);
        String var2 = p0.substring(0, var1);
        String var3 = p0.substring(var1);
        Uri var4 = Uri.parse(var2);
        Uri$Builder var5 = new Uri$Builder();
        String var6 = var4.getScheme();
        Uri$Builder var7 = var5.scheme(var6);
        String var8 = var4.getEncodedAuthority();
        Uri$Builder var9 = var5.encodedAuthority(var8);
        Uri$Builder var10 = var5.path(var3);
        Uri var11 = var5.build();
        String var12 = var11.toString();
        return var12;
    }

    public boolean C(j p0) {
        return 1;
    }

    public List D(j p0, i$f p1) {
        boolean var1 = p0.h();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 132]
        }
        boolean var5 = p0.isDirectory();
        b.c(var5);
        ArrayList var7 = new ArrayList();
        a var8 = this.y0();
        if (var8 == null || var8 == 0) {
            // jump to target [offset 58]
        }
        String var12 = p0.v();
        List var13 = this.Q0(var8, var12, 1, 1);
        Iterator var14 = var13.iterator();
        boolean var15 = var14.hasNext();
        if (var15 == null || var15 == 0) {
            // jump to target [offset 38]
        }
        Object var19 = var14.next();
        String var20 = var19.k();
        String var21 = this.u0(var20);
        String var22 = p0.v();
        boolean var23 = var22.equals(var21);
        if (var23 == null || var23 == 0) {
            // jump to target [offset 3]
        }
        x1 var27 = new x1(this, var19);
        boolean var28 = var7.add(var27);
        return var7;
        b var30 = c.h();
        b var31 = var30.f();
        b var32 = var31.b("NULL DAV CLIENT!");
        b var33 = var32.j();
        StringBuilder var34 = new StringBuilder(var14);
        boolean var35 = this.a();
        StringBuilder var36 = var34.append(var35);
        String var37 = var34.toString();
        b var38 = var33.g(var37);
        var38.h();
        h var40 = new h("No dav client is available");
        throw var40;
        j var42 = this.t0("webdav listChildren", var40);
        throw var42;
        e.n();
        return 0;
    }

    public InputStream D0(String p0, long p1) {
        if (r2 == null || r2 == 0) {
            // jump to target [offset 32]
        }
        HashMap var4 = new HashMap();
        StringBuilder var5 = new StringBuilder("bytes=");
        StringBuilder var6 = var5.append(p1, r6);
        StringBuilder var7 = var5.append("-");
        String var8 = var5.toString();
        Object var9 = var4.put("Range", var8);
        a var10 = this.y0();
        if (var10 == null || var10 == 0) {
            // jump to target [offset 23]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 9]
        }
        InputStream var17 = var10.h(p0, 0);
        return var17;
        InputStream var19 = var10.a(var17);
        return var19;
        j var21 = this.t0("webdav getinputstream", var19);
        throw var21;
        h var23 = new h("Not connected : webdav");
        throw var23;
    }

    public int E(String p0, String p1) {
        return -1;
    }

    public String F(j p0) {
        if (this.q != ServerType.TYPE_NEXTCLOUD) {
            // jump to target [offset 45]
        }
        boolean var4 = d0.N(p0);
        if (var4 != null && var4 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var9 = p0.X();
        if (var9 == null || var9 == 0) {
            // jump to target [offset 9]
        }
        String var13 = e0.g0(p0, "haspreview=true");
        return var13;
        Context var15 = this.p();
        a var16 = a.e(var15);
        boolean var17 = var16.m();
        if (var17 == null || var17 == 0) {
            // jump to target [offset 7]
        }
        String var21 = e0.d0(var13);
        return var21;
        return 0;
        boolean var24 = this.c0(var21);
        if (var24 != null && var24 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        String var29 = i.T(var21);
        return var29;
    }

    public String F0() {
        String var1 = x.g1(this.i);
        return var1;
    }

    public void G(j p0) {
        a var1 = this.y0();
        String var2 = this.L0(p0);
        var1.delete(var2);
        return;
        Throwable var5 = var2.getCause();
        if ((var5 instanceof ProtocolException) == null || (var5 instanceof ProtocolException) == 0) {
            // jump to target [offset 45]
        }
        Throwable var9 = var2.getCause();
        String var10 = var9.getMessage();
        if (var10 == null || var10 == 0) {
            // jump to target [offset 35]
        }
        Throwable var14 = var2.getCause();
        String var15 = var14.getMessage();
        boolean var16 = var15.contains("HTTP 204");
        if (var16 != null && var16 != 0) {
            // jump to target [offset 18]
        }
        Throwable var20 = var2.getCause();
        String var21 = var20.getMessage();
        boolean var22 = var21.contains("HTTP 205");
        if (var22 == null || var22 == 0) {
            // jump to target [offset 3]
        }
        return;
        var2.printStackTrace();
        j var28 = this.t0("webdav deleteRecursively", var2);
        throw var28;
    }

    public String G0(j p0) {
        String var1 = p0.v();
        boolean var2 = p0.isDirectory();
        String var3 = this.H0(var1, var2);
        return var3;
    }

    public InputStream H(j p0, long p1) {
        String var1 = this.L0(p0);
        InputStream var2 = this.D0(var1, p1, r3);
        return var2;
    }

    public String H0(String p0, boolean p1) {
        StringBuilder var1 = new StringBuilder();
        String var2 = d.e(var1, this.l, p0);
        if (p1 == null || p1 == 0) {
            // jump to target [offset 6]
        }
        String var6 = h1.P(var2);
        String var7 = this.B0(var6);
        return var7;
    }

    public void I(Activity p0, Fragment p1, c$a p2) {
        if (this.o == null || this.o == 0) {
            // jump to target [offset 18]
        }
        boolean var4 = this.o.isCancelled();
        if (var4 != null && var4 != 0) {
            // jump to target [offset 12]
        }
        boolean var8 = this.o.e();
        int var9 = this.t();
        o var10 = this.v0(this.o, p1, this, var9, p2);
        o var11 = var10.i(new Object[0]);
        this.o = var10;
        return;
        this.o.printStackTrace();
        if (p2 == null || p2 == 0) {
            // jump to target [offset 12]
        }
        p2.H();
        String var19 = this.o.getMessage();
        p2.W(0, var19);
        return;
    }

    public boolean J() {
        return 0;
    }

    public int J0() {
        if (this.s != null && this.s != 0) {
            // jump to target [offset 21]
        }
        Context var4 = this.p();
        float var5 = v.s(var4);
        Integer var6 = Integer.valueOf(var5);
        this.s = var6;
        int var8 = var6.intValue();
        return var8;
    }

    public void K(j p0, k0 p1, String p2, long p3, Long p4, a0 p5, boolean p6, c p7, i p8) {
        boolean var1 = this.I0();
        this.X0(p0, p1, p2, p3, r5, p4, p6, p7, p8, var1);
        return;
    }

    public a K0(long p0) {
        return 0;
    }

    public void L(j p0, j p1, c p2, i p3) {
        boolean var1 = p1.h();
        b.a(var1);
        long var3 = p0.i();
        a var4 = this.y0();
        if (this.m != null && this.m != 0) {
            // jump to target [offset 22]
        }
        String var8 = this.L0(p0);
        String var9 = this.L0(p1);
        long var10 = p0.j();
        var4.d(var8, var9, var10, r6, 0);
        String var12 = this.L0(var3);
        String var13 = this.G0(p1);
        long var14 = var3.j();
        var4.d(var12, var13, var14, r6, 0);
        if (p3 == null || p3 == 0) {
            // jump to target [offset 5]
        }
        p3.a(var3, r1, var3, r1);
        return;
        j var21 = this.t0("webdav copyFile", var3);
        throw var21;
    }

    public String L0(j p0) {
        String var1 = p0.v();
        boolean var2 = p0.isDirectory();
        String var3 = this.M0(var1, var2);
        return var3;
    }

    public void M(j p0, j p1, c p2, i p3) {
        boolean var1 = p1.h();
        b.a(var1);
        long var3 = p0.i();
        a var4 = this.y0();
        if (this.m != null && this.m != 0) {
            // jump to target [offset 24]
        }
        String var8 = this.L0(p0);
        String var9 = p1.v();
        boolean var10 = p0.isDirectory();
        String var11 = this.M0(var9, var10);
        var4.e(var8, var11, 0);
        String var13 = this.L0(var11);
        String var14 = var9.v();
        boolean var15 = var11.isDirectory();
        String var16 = this.H0(var14, var15);
        var4.e(var13, var16, 0);
        if (p3 == null || p3 == 0) {
            // jump to target [offset 5]
        }
        p3.a(var3, r1, var3, r1);
        return;
        j var23 = this.t0("webdav moveFile", var16);
        throw var23;
    }

    public String M0(String p0, boolean p1) {
        StringBuilder var1 = new StringBuilder();
        String var2 = d.e(var1, this.i, p0);
        if (p1 == null || p1 == 0) {
            // jump to target [offset 6]
        }
        String var6 = h1.P(var2);
        String var7 = this.B0(var6);
        return var7;
    }

    public boolean N(j p0) {
        a var1 = this.y0();
        String var2 = p0.v();
        String var3 = this.M0(var2, 1);
        var1.k(var3);
        return 1;
        var3.printStackTrace();
        return 0;
    }

    public boolean O(j p0) {
        boolean var1 = this.l(p0);
        return var1;
    }

    public boolean P() {
        return 1;
    }

    public boolean P0() {
        if (this.i != null && this.i != 0) {
            // jump to target [offset 3]
        }
        return 0;
        if (this.t != null && this.t != 0) {
            // jump to target [offset 27]
        }
        boolean var8 = this.i.startsWith("https://webdav.pcloud.com");
        if (var8 != null && var8 != 0) {
            // jump to target [offset 12]
        }
        boolean var12 = this.i.startsWith("https://ewebdav.pcloud.com");
        if (var12 == null || var12 == 0) {
            // jump to target [offset 3]
        }
        Boolean var16 = Boolean.valueOf(1);
        this.t = var16;
        boolean var18 = var16.booleanValue();
        return var18;
    }

    public void Q(j p0) {
        this.G(p0);
        return;
    }

    public List Q0(a p0, String p1, int p2, boolean p3) {
        if (p2 != null && p2 != 0) {
            // jump to target [offset 84]
        }
        boolean var4 = this.P0();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 78]
        }
        boolean var8 = "/".equals(p1);
        if (var8 != null && var8 != 0) {
            // jump to target [offset 70]
        }
        ArrayList var12 = new ArrayList();
        String var13 = h1.s(p1);
        String var14 = this.M0(var13, p3);
        List var15 = p0.f(var14, 1);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 49]
        }
        Iterator var19 = var15.iterator();
        boolean var20 = var19.hasNext();
        if (var20 == null || var20 == 0) {
            // jump to target [offset 39]
        }
        Object var24 = var19.next();
        String var25 = var24.k();
        if (var25 == null || var25 == 0) {
            // jump to target [offset -16]
        }
        String var29 = var24.k();
        String var30 = this.u0(var29);
        if (var30 == null || var30 == 0) {
            // jump to target [offset -26]
        }
        boolean var34 = var30.equals(p1);
        if (var34 == null || var34 == 0) {
            // jump to target [offset -32]
        }
        boolean var38 = var12.add(var24);
        var24.printStackTrace();
        return var12;
        String var41 = this.M0(p1, var24);
        List var42 = var19.f(var41, var12);
        return var42;
    }

    public boolean R(j p0, j p1) {
        return 1;
    }

    public void T0(boolean p0) {
        this.h = p0;
        return;
    }

    public void U0(a p0) {
        this.T0(1);
        this.n = p0;
        return;
    }

    public void V0(int p0) {
        this.q = p0;
        return;
    }

    public void W0(String p0, String p1) {
        this.i = p0;
        this.j = p1;
        return;
    }

    public boolean a() {
        return this.h;
    }

    public void b() {
        return;
    }

    public boolean b0() {
        if (this.q != ServerType.TYPE_NEXTCLOUD) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public boolean f0() {
        return 0;
    }

    public boolean l(j p0) {
        boolean var1 = super.l(p0);
        return var1;
    }

    public void m(j p0, String p1, boolean p2, boolean p3, h p4, c p5) {
        this.o(p0, p1, p2, p3, p4, p5);
        return;
    }

    public void s0() {
        Context var1 = this.p();
        SharedPreferences var2 = var1.getSharedPreferences("WebDAVPrefs", 0);
        SharedPreferences$Editor var3 = var2.edit();
        StringBuilder var4 = new StringBuilder("expectcontinue_");
        int var5 = this.t();
        StringBuilder var6 = var4.append(var5);
        String var7 = var4.toString();
        SharedPreferences$Editor var8 = var3.remove(var7);
        var8.apply();
        this.r = 0;
        return;
    }

    public j t0(String p0, a p1) {
        int var1 = p1.b();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 43]
        }
        if (var1 == 413) {
            // jump to target [offset 33]
        }
        if (var1 == 507) {
            // jump to target [offset 23]
        }
        j var11 = new j(p1);
        return var11;
        t var13 = new t(p1);
        return var13;
        e var15 = new e(p1);
        return var15;
        s var17 = new s(p1);
        return var17;
        d0 var19 = new d0(p1);
        return var19;
        j var21 = d.b(var19, p1);
        return var21;
    }

    public String u0(String p0) {
        URI var1 = new URI(p0);
        String var2 = var1.getPath();
        Uri var3 = Uri.parse(p0);
        String var4 = var3.getPath();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 124]
        }
        if (this.m == null || this.m == 0) {
            // jump to target [offset 51]
        }
        boolean var11 = var4.startsWith(this.m);
        if (var11 == null || var11 == 0) {
            // jump to target [offset 13]
        }
        int var15 = this.m.length();
        String var16 = var4.substring(var15);
        b var17 = c.q("WEBDAV PATH ERROR 1");
        StringBuilder var18 = l.m("url:", var15, ",prefix:");
        StringBuilder var19 = var18.append(this.j);
        StringBuilder var20 = var18.append(",rawPath:");
        StringBuilder var21 = var18.append(var16);
        String var22 = var18.toString();
        b var23 = var17.g(var22);
        a.m("Unknown URL");
        return 0;
        boolean var26 = TextUtils.isEmpty(this.j);
        if (var26 != null && var26 != 0) {
            // jump to target [offset 53]
        }
        boolean var30 = var16.startsWith(this.j);
        if (var30 == null || var30 == 0) {
            // jump to target [offset 13]
        }
        int var34 = this.j.length();
        String var35 = var16.substring(var34);
        b var36 = c.q("WEBDAV PATH ERROR 2");
        StringBuilder var37 = l.m("url:", var34, this.j);
        StringBuilder var38 = var37.append(this.j);
        StringBuilder var39 = var37.append(",rawPath:");
        StringBuilder var40 = var37.append(var35);
        String var41 = var37.toString();
        b var42 = var36.g(var41);
        a.m("Unknown URL");
        return 0;
        String var45 = h1.V(var35);
        return var45;
        b var47 = l.d("WEBDAV PATH NULL");
        StringBuilder var48 = l.m("url:", var45, this.j);
        StringBuilder var49 = var48.append(this.i);
        StringBuilder var50 = var48.append(",");
        StringBuilder var51 = var48.append(this.j);
        String var52 = var48.toString();
        b var53 = var47.g(var52);
        j var54 = new j();
        throw var54;
    }

    public o v0(Activity p0, Fragment p1, l0 p2, int p3, c$a p4) {
        Context var1 = this.p();
        int var2 = this.t();
        l0$b var3 = new l0$b(var1, this, var2, p4);
        return var3;
    }

    public void w0(String p0, String p1, String p2) {
        URI var1 = new URI(p0);
        String var2 = var1.getPath();
        Uri var3 = Uri.parse(p0);
        String var4 = var3.getPath();
        if (var4 != null && var4 != 0) {
            // jump to target [offset 39]
        }
        b var8 = l.d("WEBDAV PATH NULL DETCT PROXY");
        StringBuilder var9 = l.m("url:", p0, ",prefix:");
        StringBuilder var10 = var9.append(this.i);
        StringBuilder var11 = var9.append(",");
        StringBuilder var12 = var9.append(this.j);
        String var13 = var9.toString();
        b var14 = var8.g(var13);
        return;
        int var16 = ",prefix:".lastIndexOf(this.j);
        if (var16 >= 0) {
            // jump to target [offset 4]
        }
        if (var8 == null || var8 == 0) {
            // jump to target [offset 10]
        }
        boolean var23 = ",prefix:".startsWith(var8);
        if (var23 == null || var23 == 0) {
            // jump to target [offset 4]
        }
        String var27 = ",prefix:".substring(0, var16);
        boolean var28 = TextUtils.isEmpty(var27);
        if (var28 == null || var28 == 0) {
            // jump to target [offset 30]
        }
        boolean var32 = TextUtils.isEmpty(var8);
        if (var32 == null || var32 == 0) {
            // jump to target [offset 12]
        }
        l0.u.fine("case 1");
        this.m = 0;
        l0.u.fine("case 2");
        this.m = "";
        boolean var40 = l0.u.equals(var8);
        if (var40 == null || var40 == 0) {
            // jump to target [offset 12]
        }
        l0.u.fine("case 3");
        this.m = 0;
        l0.u.fine("case 4");
        this.m = l0.u;
        if (this.m == null || this.m == 0) {
            // jump to target [offset 76]
        }
        StringBuilder var51 = l.m("WebDAV proxy detected : ", var8, " -> ");
        StringBuilder var52 = var51.append(this.m);
        String var53 = var51.toString();
        l0.u.fine(var53);
        boolean var55 = TextUtils.isEmpty(this.j);
        if (var55 != null && var55 != 0) {
            // jump to target [offset 31]
        }
        int var59 = this.i.lastIndexOf(this.j);
        String var60 = this.i.substring(0, var59);
        StringBuilder var61 = new StringBuilder(var60);
        StringBuilder var62 = var61.append(this.m);
        String var63 = var61.toString();
        this.l = var63;
        StringBuilder var65 = g.c(var61);
        StringBuilder var66 = var65.append(this.m);
        String var67 = var65.toString();
        this.l = var67;
        return;
    }

    public a y0() {
        return this.n;
    }

    public s1 z() {
        if (this.q != ServerType.TYPE_NEXTCLOUD) {
            // jump to target [offset 25]
        }
        a var4 = this.y0();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 11]
        }
        String var8 = this.F0();
        s1 var9 = x.l1(var4, var8);
        return var9;
        h var11 = new h("Not connected : webdav");
        throw var11;
        return 0;
    }
}
