// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.file.l (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.Fragment;
import ax.c7.h;
import ax.c7.i;
import ax.q7.c;
import ax.ts.e;
import ax.ts.i;
import ax.w6.j;
import ax.x6.a0;
import ax.x6.k0;
import ax.x6.m1;
import java.io.IOException;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.logging.Logger;

public class l extends i implements m1 {

    private static final Logger u;
    static l$g v;
    private SimpleDateFormat h;
    private l$d i;
    private e j;
    private final Object k;
    private l$e l;
    private String m;
    private String n;
    private String o;
    private String p;
    private boolean q;
    private boolean r;
    private int s;
    private boolean t;

    static {
        Logger var1 = Logger.getLogger("FileManager.FtpFileHelper");
        l.u = var1;
        return;
    }

    public l() {
        super();
        Object var2 = new Object();
        this.k = var2;
        this.t = 0;
        return;
    }

    public static int A0() {
        return 21;
    }

    private static int B0(int p0) {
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

    private i C0(String p0) {
        boolean var1 = "/".equals(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        String var6 = h1.h(p0);
        String var7 = h1.s(p0);
        int var8 = this.u0(this.j, var7);
        boolean var9 = q.c(var8);
        if (var9 != null && var9 != 0) {
            // jump to target [offset 19]
        }
        if (var8 != 550) {
            // jump to target [offset 3]
        }
        return 0;
        int var17 = this.j.R();
        g.g(var17, "ChangeWorkingDirectory Error :");
        return 0;
        l$a var20 = new l$a(this, "ChangeWorkingDirectory Error :");
        i[] var21 = this.j.l1(0, var20);
        if ("ChangeWorkingDirectory Error :" != null && "ChangeWorkingDirectory Error :" != 0) {
            // jump to target [offset 3]
        }
        return 0;
        return var21[0];
        b var27 = c.h();
        b var28 = var27.f();
        b var29 = var28.d("FTP ILLEGALSTATE");
        b var30 = var29.l(var21[0]);
        StringBuilder var31 = new StringBuilder("mode: ");
        int var32 = this.j.K0();
        StringBuilder var33 = var31.append(var32);
        String var34 = var31.toString();
        b var35 = var30.g(var34);
        var35.h();
        String var37 = var21[0].getMessage();
        e.f(var37, "IllegalState : ");
        return 0;
    }

    private String D0(long p0) {
        if (this.h != null && this.h != 0) {
            // jump to target [offset 22]
        }
        SimpleDateFormat var4 = new SimpleDateFormat("yyyyMMddHHmmss", Locale.US);
        this.h = var4;
        TimeZone var6 = DesugarTimeZone.getTimeZone("UTC");
        var4.setTimeZone(var6);
        Date var8 = new Date(p0, r5);
        String var9 = this.h.format(var8);
        return var9;
    }

    public static l$g E0(Context p0) {
        if (l.v != null && l.v != 0) {
            // jump to target [offset 13]
        }
        Context var4 = p0.getApplicationContext();
        l$g var5 = new l$g(var4);
        l.v = var5;
        return var5;
    }

    public static void F0(Context p0) {
        boolean var1 = l.L0();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 5]
        }
        i.a0(p0);
        return;
    }

    private boolean H0(int p0) {
        boolean var1 = q.a(p0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 11]
        }
        boolean var5 = q.b(p0);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    public static boolean I0(int p0) {
        if (p0 < 100000000) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    private static boolean L0() {
        if (Build$VERSION.SDK_INT > 28) {
            // jump to target [offset 4]
        }
        return 0;
        return 1;
    }

    public static i M0(String p0, String p1) {
        char var1 = p0.charAt(0);
        if (var1 == 32) {
            // jump to target [offset 91]
        }
        String var5 = p0.toLowerCase(Locale.ROOT);
        boolean var6 = p0.startsWith("250-modify");
        if (var6 == null || var6 == 0) {
            // jump to target [offset 12]
        }
        String var10 = p0.substring(4);
        i var11 = g.g(var10);
        return var11;
        boolean var13 = var5.startsWith("250 end");
        if (var13 == null || var13 == 0) {
            // jump to target [offset 4]
        }
        return 0;
        int var18 = 0.length();
        if (var18 < 2) {
            // jump to target [offset 50]
        }
        boolean var22 = 0.endsWith("; ");
        if (var22 == null || var22 == 0) {
            // jump to target [offset 35]
        }
        boolean var26 = 0.startsWith("Size=");
        if (var26 == null || var26 == 0) {
            // jump to target [offset 27]
        }
        boolean var30 = "/".equals(4);
        if (var30 == null || var30 == 0) {
            // jump to target [offset 21]
        }
        String[] var34 = 0.split(" ", 2);
        if (r7 != 2) {
            // jump to target [offset 14]
        }
        int var38 = var34[1].length();
        if (var38 != null && var38 != 0) {
            // jump to target [offset 6]
        }
        String var42 = e.a(0, 4);
        i var43 = g.g(var42);
        if (var43 == null || var43 == 0) {
            // jump to target [offset 3]
        }
        return var43;
        boolean var48 = var42.equals(" /");
        if (var48 == null || var48 == 0) {
            // jump to target [offset 35]
        }
        boolean var52 = "/".equals(4);
        if (var52 == null || var52 == 0) {
            // jump to target [offset 29]
        }
        i var56 = new i();
        var56.q(1);
        var56.l(4);
        Calendar var59 = Calendar.getInstance();
        var59.setTimeInMillis(0L, 1);
        var56.n(var42);
        var56.p(var59);
        return var56;
        char var64 = var42.charAt(var56);
        if (var64 == 32) {
            // jump to target [offset 6]
        }
        String var68 = " ".concat(var42);
        int var69 = var68.length();
        if (var69 < 3) {
            // jump to target [offset 15]
        }
        String var73 = var68.replaceAll("^\\s+", "");
        i var74 = g.g(var73);
        return var74;
        String var76 = e.b("Invalid server reply (MLST): '", var74, "'");
        a var77 = new a(var76);
        throw var77;
    }

    private void N0() {
        this.b();
        this.s0();
        return;
    }

    private boolean Q0(e p0, j p1, long p2, boolean p3) {
        if (r2 <= 0) {
            // jump to target [offset 41]
        }
        boolean var4 = this.T0();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 35]
        }
        boolean var8 = p0.w();
        if (var8 == null || var8 == 0) {
            // jump to target [offset 29]
        }
        if (p3 == null || p3 == 0) {
            // jump to target [offset 14]
        }
        String var15 = p1.v();
        String var16 = this.D0(p2, r7);
        int var17 = p0.X(var15, var16);
        String var18 = var15.s();
        String var19 = this.D0(var16, r7);
        int var20 = p0.X(var18, var19);
        return 1;
        return 0;
    }

    private boolean S0() {
        if (this.s != 1) {
            // jump to target [offset 4]
        }
        return 0;
        return 1;
    }

    private boolean T0() {
        boolean var1 = this.j.Z0("MFMT");
        return var1;
    }

    private boolean U0() {
        boolean var1 = this.j.Z0("MLSD");
        if (var1 != null && var1 != 0) {
            // jump to target [offset 15]
        }
        boolean var5 = this.j.Z0("MLST");
        if (var5 == null || var5 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    private boolean V0() {
        boolean var1 = this.j.Z0("MLST");
        return var1;
    }

    private void W0() {
        boolean var1 = this.a();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 15]
        }
        boolean var5 = this.j.v();
        if (var5 != null && var5 != 0) {
            // jump to target [offset 3]
        }
        if (1 == null || 1 == 0) {
            // jump to target [offset 6]
        }
        this.s0();
        return;
        boolean var14 = this.j.w1();
        var14.printStackTrace();
        if (1 == null || 1 == 0) {
            // jump to target [offset 5]
        }
        this.N0();
        return;
        throw var14;
        throw this.k;
    }

    public static int n0(int p0) {
        int var1 = l.B0(p0);
        return var1;
    }

    public static void o0(e p0) {
        l.z0(p0);
        return;
    }

    public static Logger p0() {
        return l.u;
    }

    public static e q0(l p0) {
        return p0.j;
    }

    public static l$e r0(l p0) {
        return p0.l;
    }

    private void s0() {
        Context var1 = this.p();
        int var2 = this.t();
        l$d var3 = new l$d(var1, this, var2, 0);
        o var4 = var3.h(new Object[0]);
        Object var5 = var4.l();
        return;
        var4.printStackTrace();
        return;
    }

    private boolean t0(String p0) {
        boolean var1 = p0.equals(this.n);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        int var6 = this.u0(this.j, 1);
        boolean var7 = q.c(var6);
        return var7;
    }

    private int u0(e p0, String p1) {
        String var1 = h1.P(p1);
        boolean var2 = p0.B0(var1);
        int var3 = p0.R();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 9]
        }
        if (p0 != this.j) {
            // jump to target [offset 43]
        }
        this.n = p1;
        return var3;
        if (var3 != 550) {
            // jump to target [offset 36]
        }
        boolean var15 = "/".equals(p1);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 28]
        }
        String var19 = p0.r1();
        if (var19 != null && var19 != 0) {
            // jump to target [offset 3]
        }
        boolean var23 = "/".equals(var19);
        if (var23 == null || var23 == 0) {
            // jump to target [offset 5]
        }
        return 250;
        int var28 = 250.I();
        boolean var29 = q.c(var28);
        if (var29 != null && var29 != 0) {
            // jump to target [offset -24]
        }
        return var3;
    }

    private boolean v0(String p0) {
        boolean var1 = "/".equals(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        if (p0 == null || p0 == 0) {
            // jump to target [offset 23]
        }
        boolean var9 = p0.equals(this.m);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 15]
        }
        int var13 = this.u0(this.j, p0);
        boolean var14 = q.c(var13);
        if (var14 == null || var14 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    private j w0(String p0, IOException p1) {
        j var1 = d.b(p0, p1);
        return var1;
    }

    private j x0(String p0, int p1, String p2, boolean p3) {
        StringBuilder var1 = new StringBuilder();
        StringBuilder var2 = var1.append(p0);
        StringBuilder var3 = var1.append(" (");
        StringBuilder var4 = var1.append(p2);
        StringBuilder var5 = var1.append(")");
        String var6 = var1.toString();
        if (p1 != 550) {
            // jump to target [offset 110]
        }
        if (p2 == null || p2 == 0) {
            // jump to target [offset 94]
        }
        String var13 = p2.toLowerCase();
        boolean var14 = var13.contains("no such");
        if (var14 != null && var14 != 0) {
            // jump to target [offset 76]
        }
        boolean var18 = var13.contains("not found");
        if (var18 == null || var18 == 0) {
            // jump to target [offset 3]
        }
        boolean var22 = var13.contains("access");
        if (var22 != null && var22 != 0) {
            // jump to target [offset 55]
        }
        boolean var26 = var13.contains("permission");
        if (var26 == null || var26 == 0) {
            // jump to target [offset 3]
        }
        boolean var30 = var13.contains("not empty");
        if (var30 == null || var30 == 0) {
            // jump to target [offset 8]
        }
        k var34 = new k(var6);
        return var34;
        boolean var36 = var34.contains("already exist");
        if (var36 == null || var36 == 0) {
            // jump to target [offset 9]
        }
        f var40 = new f(0);
        return var40;
        b.e(p2);
        if (p3 == null || p3 == 0) {
            // jump to target [offset 8]
        }
        t var46 = new t(var40);
        return var46;
        e var48 = new e(var40);
        return var48;
        e var50 = new e(var40);
        return var50;
        t var52 = new t(var40);
        return var52;
        if (p3 == null || p3 == 0) {
            // jump to target [offset 8]
        }
        t var57 = new t(var40);
        return var57;
        e var59 = new e(var40);
        return var59;
        if (var59 != 452) {
            // jump to target [offset 8]
        }
        s var64 = new s(var40);
        return var64;
        if (var64 != 552) {
            // jump to target [offset 8]
        }
        s var69 = new s(var40);
        return var69;
        if (var69 != 553) {
            // jump to target [offset 47]
        }
        if (p2 == null || p2 == 0) {
            // jump to target [offset 39]
        }
        String var77 = p2.toLowerCase();
        boolean var78 = var77.contains("access");
        if (var78 != null && var78 != 0) {
            // jump to target [offset 23]
        }
        boolean var82 = var77.contains("permission");
        if (var82 == null || var82 == 0) {
            // jump to target [offset 3]
        }
        boolean var86 = var77.contains("name");
        if (var86 == null || var86 == 0) {
            // jump to target [offset 14]
        }
        o var90 = new o(var40);
        return var90;
        e var92 = new e(var40);
        return var92;
        e var94 = new e(var40);
        return var94;
        if (var94 != 425) {
            // jump to target [offset 8]
        }
        q var99 = new q(var40);
        return var99;
        if (var99 != 426) {
            // jump to target [offset 8]
        }
        q var104 = new q(var40);
        return var104;
        j var106 = new j(var40);
        return var106;
    }

    private static void z0(e p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 16]
        }
        boolean var4 = p0.w();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 10]
        }
        p0.o();
        return;
        p0.printStackTrace();
        return;
    }

    public j A(String p0) {
        this.W0();
        boolean var2 = this.V0();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 131]
        }
        i var6 = this.K0(this.j, p0);
        var6.printStackTrace();
        var6.printStackTrace();
        boolean var9 = "/".equals(var6);
        if (var9 != null && var9 != 0) {
            // jump to target [offset 98]
        }
        b var13 = c.h();
        b var14 = var13.f();
        b var15 = var14.d("FTP INVALID REPLY!!!! FIX CODE FOR THIS CASE");
        b var16 = var15.l(var6);
        StringBuilder var17 = new StringBuilder();
        String var18 = this.j.S();
        StringBuilder var19 = var17.append(var18);
        StringBuilder var20 = var17.append(",path:");
        StringBuilder var21 = var17.append(var6);
        StringBuilder var22 = var17.append(" ,welcomeMessage:");
        StringBuilder var23 = var17.append(this.o);
        String var24 = var17.toString();
        b var25 = var16.g(var24);
        var25.h();
        var25.printStackTrace();
        b var28 = c.h();
        b var29 = var28.f();
        b var30 = var29.d("FTP MLST ERROR");
        b var31 = var30.l(var25);
        String var32 = this.j.S();
        b var33 = var31.g(var32);
        var33.h();
        if (0 != null && 0 != 0) {
            // jump to target [offset 8]
        }
        i var38 = this.C0(var6);
        String var39 = var38.b();
        String var40 = var39.trim();
        boolean var41 = h1.B(var40);
        if (var41 != null && var41 != 0) {
            // jump to target [offset 13]
        }
        String var45 = h1.V(var40);
        String var46 = h1.h(var45);
        var38.l(var46);
        String var48 = h1.h(var6);
        boolean var49 = var46.equals(var48);
        if (var49 != null && var49 != 0) {
            // jump to target [offset -35]
        }
        i var53 = this.C0(var6);
        if (var38 != null && var38 != 0) {
            // jump to target [offset 13]
        }
        boolean var57 = this.v0(var6);
        g0 var58 = new g0(this, var6, var57);
        return var58;
        g0 var60 = new g0(this, this.j, var38, var6, 1);
        return var60;
        throw var6;
        b var63 = c.h();
        b var64 = var63.d("PARSER ERROR");
        b var65 = var64.l(var57);
        var65.h();
        g.m(var57);
        return 0;
        g.m(var57);
        return 0;
        g.m(var57);
        return 0;
        j var73 = this.w0("FTP getfileinfo", var57);
        throw var73;
    }

    public InputStream B(String p0, String p1, String p2) {
        if (this.q == null || this.q == 0) {
            // jump to target [offset 4]
        }
        return 0;
        InputStream var5 = this.x(0, p1);
        return var5;
    }

    public boolean C(j p0) {
        return 1;
    }

    public List D(j p0, i$f p1) {
        boolean var1 = p0.h();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 172]
        }
        boolean var5 = p0.isDirectory();
        b.c(var5);
        this.W0();
        String var8 = p0.s();
        String var9 = p0.v();
        boolean var10 = this.S0();
        if (var10 == null || var10 == 0) {
            // jump to target [offset 10]
        }
        this.j.A1(1);
        int var15 = this.u0(this.j, var9);
        boolean var16 = q.c(var15);
        if (var16 == null || var16 == 0) {
            // jump to target [offset 36]
        }
        boolean var20 = this.U0();
        if (var20 == null || var20 == 0) {
            // jump to target [offset 24]
        }
        List var24 = this.J0(var8, var9, 1);
        if (var24 == null || var24 == 0) {
            // jump to target [offset 18]
        }
        return var24;
        var24.printStackTrace();
        List var30 = this.J0(var8, var9, 0);
        return var30;
        String var32 = this.j.S();
        j var33 = this.x0("FTP listChildren CWD", var24, var32, 0);
        throw var33;
        throw var33;
        g.m(var33);
        return 0;
        g.m(var33);
        return 0;
        b var40 = c.h();
        b var41 = var40.d("PARSER ERROR");
        b var42 = var41.l(var33);
        var42.h();
        g.m(var33);
        return 0;
        g.m(var33);
        return 0;
        g.m(var33);
        return 0;
        StringBuilder var50 = new StringBuilder("FTP listchildren FTPS=");
        boolean var51 = this.G0();
        StringBuilder var52 = var50.append(var51);
        String var53 = var50.toString();
        j var54 = this.w0(var53, var33);
        throw var54;
        e.n();
        return var51;
    }

    public int E(String p0, String p1) {
        return -1;
    }

    public String F(j p0) {
        if (this.q == null || this.q == 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var5 = this.c0(p0);
        if (var5 != null && var5 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        String var10 = i.T(p0);
        return var10;
    }

    public void G(j p0) {
        b.g("not support delete file recursively");
        return;
    }

    public boolean G0() {
        return (this.j instanceof l$j);
    }

    public InputStream H(j p0, long p1) {
        if (this.l == null || this.l == 0) {
            // jump to target [offset 145]
        }
        if (this.q == null || this.q == 0) {
            // jump to target [offset 11]
        }
        this.W0();
        e var8 = this.j.f();
        this.r = 1;
        if (this.r != null && this.r != 0) {
            // jump to target [offset 102]
        }
        this.R0(1);
        this.W0();
        if (this.j != this.j) {
            // jump to target [offset 5]
        }
        int var18 = this.j.c();
        if (var18 == 2) {
            // jump to target [offset 24]
        }
        boolean var22 = this.j.z1(2);
        if (var22 == null || var22 == 0) {
            // jump to target [offset 11]
        }
        this.j.b(2);
        this.j.b(0);
        this.j.C1(p1, r8);
        boolean var29 = this.j.w();
        if (var29 == null || var29 == 0) {
            // jump to target [offset 34]
        }
        String var33 = p0.v();
        InputStream var34 = this.j.v1(var33);
        if (var34 == null || var34 == 0) {
            // jump to target [offset 9]
        }
        l$f var38 = new l$f(this, this.j, var34);
        return var38;
        int var40 = this.j.R();
        String var41 = this.j.S();
        j var42 = this.x0("FTP getInputStream", var40, var41, 1);
        throw var42;
        q var44 = new q("FTP client is not connected");
        throw var44;
        throw var44;
        String var47 = this.j.getMessage();
        j var48 = new j(var47, this.j);
        throw var48;
        j var50 = this.w0("FTP getinputstream", var48);
        throw var50;
        h var52 = new h("Not connected : ftp");
        throw var52;
    }

    public void I(Activity p0, Fragment p1, c$a p2) {
        if (this.i == null || this.i == 0) {
            // jump to target [offset 16]
        }
        boolean var4 = this.i.isCancelled();
        if (var4 != null && var4 != 0) {
            // jump to target [offset 10]
        }
        boolean var8 = this.i.e();
        Context var9 = this.p();
        int var10 = this.t();
        l$d var11 = new l$d(var9, this, var10, p2);
        o var12 = var11.i(new Object[0]);
        this.i = var11;
        return;
        var11.printStackTrace();
        if (p2 == null || p2 == 0) {
            // jump to target [offset 12]
        }
        p2.H();
        String var20 = var11.getMessage();
        p2.W(0, var20);
        return;
    }

    public boolean J() {
        return 1;
    }

    public List J0(String p0, String p1, boolean p2) {
        ArrayList var1 = new ArrayList();
        if (p2 == null || p2 == 0) {
            // jump to target [offset 142]
        }
        i[] var5 = this.j.o1();
        int var6 = this.j.R();
        boolean var7 = q.c(var6);
        if (var7 != null && var7 != 0) {
            // jump to target [offset 10]
        }
        if (var6 == 425) {
            // jump to target [offset 4]
        }
        if (var6 != 426) {
            // jump to target [offset 5]
        }
        this.N0();
        return 0;
        if (0 >= r13) {
            // jump to target [offset 499]
        }
        if (var5[0] == null || var5[0] == 0) {
            // jump to target [offset 108]
        }
        String var25 = var5[0].b();
        boolean var26 = h1.D(var25);
        if (var26 != null && var26 != 0) {
            // jump to target [offset 98]
        }
        String var30 = var5[0].b();
        boolean var31 = var30.startsWith("/");
        if (var31 == null || var31 == 0) {
            // jump to target [offset 3]
        }
        String var35 = var5[0].b();
        String var36 = var35.trim();
        boolean var37 = TextUtils.isEmpty(var36);
        if (var37 != null && var37 != 0) {
            // jump to target [offset 22]
        }
        String var41 = var5[0].b();
        String var42 = h1.R(p1, var41);
        g0 var43 = new g0(this, this.j, var5[0], var42, 0);
        boolean var44 = var1.add(var43);
        b var45 = c.q("FTP EMPTY FILE NAME 1");
        StringBuilder var46 = new StringBuilder("name:");
        String var47 = var5[0].b();
        StringBuilder var48 = var46.append(var47);
        StringBuilder var49 = var46.append(",size:");
        long var50 = var5[0].d();
        StringBuilder var51 = var46.append(var50, 0);
        StringBuilder var52 = var46.append(",dir:");
        boolean var53 = var5[0].g();
        StringBuilder var54 = var46.append(var53);
        String var55 = var46.toString();
        b var56 = var45.g(var55);
        var56.h();
        p var58 = var56.d1(var50, var50);
        int var59 = this.j.R();
        if (var59 == var53) {
            // jump to target [offset 375]
        }
        if (var59 != var55) {
            // jump to target [offset 4]
        }
        ArrayList var66 = new ArrayList();
        boolean var67 = var58.g();
        if (var67 == null || var67 == 0) {
            // jump to target [offset 33]
        }
        boolean var71 = this.j.w();
        if (var71 == null || var71 == 0) {
            // jump to target [offset 19]
        }
        i[] var75 = var58.f(1);
        if (var53 <= 0) {
            // jump to target [offset -20]
        }
        if (var75[0] == null || var75[0] == 0) {
            // jump to target [offset 6]
        }
        boolean var82 = var66.add(var75[0]);
        e.g("FTP disconnected while operation");
        return var50;
        int var85 = var66.size();
        if (0 >= var85) {
            // jump to target [offset 131]
        }
        Object var89 = var66.get(0);
        if (var89 == null || var89 == 0) {
            // jump to target [offset 109]
        }
        String var93 = var89.b();
        boolean var94 = h1.D(var93);
        if (var94 != null && var94 != 0) {
            // jump to target [offset 99]
        }
        String var98 = var89.b();
        String var99 = var98.trim();
        boolean var100 = TextUtils.isEmpty(var99);
        if (var100 != null && var100 != 0) {
            // jump to target [offset 32]
        }
        String var104 = var89.b();
        String var105 = var104.trim();
        String var106 = h1.R(p1, var105);
        g0 var107 = new g0(this, this.j, var89, var106, 1);
        boolean var108 = var1.add(var107);
        b var109 = c.q("FTP EMPTY FILE NAME 2");
        StringBuilder var110 = new StringBuilder("name:");
        String var111 = var89.b();
        StringBuilder var112 = var110.append(var111);
        StringBuilder var113 = var110.append(",size:");
        long var114 = var89.d();
        StringBuilder var115 = var110.append(var114, 1);
        StringBuilder var116 = var110.append(",dir:");
        boolean var117 = var89.g();
        StringBuilder var118 = var110.append(var117);
        String var119 = var110.toString();
        b var120 = var109.g(var119);
        // ... (116 additional opcodes)
    }

    public void K(j p0, k0 p1, String p2, long p3, Long p4, a0 p5, boolean p6, c p7, i p8) {
        this.W0();
        boolean var2 = p0.h();
        b.a(var2);
        if (this.q == null || this.q == 0) {
            // jump to target [offset 16]
        }
        e var7 = this.l.f();
        this.r = 1;
        if (this.r != null && this.r != 0) {
            // jump to target [offset 371]
        }
        this.R0(1);
        if (var7 != this.j) {
            // jump to target [offset 6]
        }
        String var16 = p0.K();
        int var17 = this.u0(var7, var16);
        boolean var18 = q.c(var17);
        if (var18 == null || var18 == 0) {
            // jump to target [offset 321]
        }
        var7.a(30);
        String var23 = p0.s();
        OutputStream var24 = var7.E1(var23);
        var7.a(-1);
        if (var24 != null && var24 != 0) {
            // jump to target [offset 67]
        }
        int var29 = var7.R();
        String var30 = var7.S();
        StringBuilder var31 = new StringBuilder(0);
        StringBuilder var32 = var31.append(var29);
        StringBuilder var33 = var31.append(":");
        StringBuilder var34 = var31.append(var30);
        String var35 = var31.toString();
        l.u.severe(var35);
        boolean var37 = var7.w();
        if (var37 == null || var37 == 0) {
            // jump to target [offset 21]
        }
        int var41 = var7.R();
        boolean var42 = q.a(var41);
        if (var42 == null || var42 == 0) {
            // jump to target [offset 11]
        }
        var7.o();
        j var47 = this.x0("FTP writeFile STOR", var29, var30, 0);
        throw var47;
        InputStream var49 = p1.b();
        long var50 = j0.c(var49, var24, p3, r12, p7, p8);
        var24.close();
        boolean var52 = var7.w();
        if (var52 == null || var52 == 0) {
            // jump to target [offset 128]
        }
        boolean var56 = var7.C0();
        if (var56 == null || var56 == 0) {
            // jump to target [offset 4]
        }
        StringBuilder var60 = new StringBuilder();
        StringBuilder var61 = var60.append("FTP ERROR : ");
        int var62 = var7.R();
        StringBuilder var63 = var60.append(var62);
        StringBuilder var64 = var60.append(":");
        String var65 = var7.S();
        StringBuilder var66 = var60.append(var65);
        String var67 = var60.toString();
        j var68 = new j(var67);
        throw var68;
        var68.printStackTrace();
        l.u.fine("FTP completePendingCommand Error");
        var7.o();
        if (l.u < 0) {
            // jump to target [offset 3]
        }
        j var76 = new j("FTP ERROR : completePendingCommand error 2");
        throw var76;
        boolean var78 = var7.f();
        if (var78 == null || var78 == 0) {
            // jump to target [offset 21]
        }
        if (0 >= 20) {
            // jump to target [offset 17]
        }
        if (p7 == null || p7 == 0) {
            // jump to target [offset -93]
        }
        boolean var88 = p7.isCancelled();
        if (var88 != null && var88 != 0) {
            // jump to target [offset 3]
        }
        a var92 = new a();
        throw var92;
        var7.o();
        if (var92 < 0) {
            // jump to target [offset 3]
        }
        j var98 = new j("FTP ERROR : completePendingCommand error 1");
        throw var98;
        l.u.fine("FTP client is disconnected");
        if (l.u < 0) {
            // jump to target [offset 57]
        }
        if (p4 == null || p4 == 0) {
            // jump to target [offset 37]
        }
        long var107 = p4.longValue();
        if (l.u <= 0) {
            // jump to target [offset 27]
        }
        long var111 = p4.longValue();
        boolean var112 = this.Q0(var7, p0, var111, p4, 0);
        if (var49 == null || var49 == 0) {
            // jump to target [offset 7]
        }
        var49.close();
        if (var7 == this.j) {
            // jump to target [offset 7]
        }
        this.l.i(var7);
        // ... (49 additional opcodes)
    }

    public i K0(e p0, String p1) {
        int var1 = p0.k0(g.z0, p1);
        boolean var2 = q.c(var1);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 87]
        }
        String[] var6 = p0.T();
        if (r3 >= 2) {
            // jump to target [offset 26]
        }
        StringBuilder var10 = new StringBuilder("invalid reply : ");
        String var11 = p0.S();
        StringBuilder var12 = var10.append(var11);
        String var13 = var10.toString();
        l.u.severe(var13);
        return 0;
        boolean var16 = "invalid reply : "[1].startsWith("550");
        if (var16 == null || var16 == 0) {
            // jump to target [offset 39]
        }
        String var20 = var13.X0();
        int var21 = var13.R();
        if (var21 != 250) {
            // jump to target [offset 26]
        }
        StringBuilder var25 = new StringBuilder(var10);
        StringBuilder var26 = var25.append(var20);
        String var27 = var25.toString();
        l.u.severe(var27);
        int var29 = var13.P();
        this.N0();
        return 0;
        i var32 = l.M0(l.u, var27);
        return var32;
        return 0;
    }

    public void L(j p0, j p1, c p2, i p3) {
        if (this.q == null || this.q == 0) {
            // jump to target [offset 112]
        }
        File var4 = p0.Q();
        k var5 = z.f(var4);
        String var6 = var4.getAbsolutePath();
        j var7 = var5.A(var6);
        boolean var8 = var7.h();
        k0 var9 = this.s(p0);
        String var10 = p0.m();
        long var11 = p0.i();
        long var12 = p0.j();
        Long var13 = Long.valueOf(var12, r3);
        a0 var14 = p0.u();
        l$b var15 = new l$b(this, p3);
        var5.K(var7, var9, var10, var11, r16, var13, var14, 0, p2, var15);
        String var17 = var4.getAbsolutePath();
        j var18 = var5.A(var17);
        k0 var19 = var5.x(var18);
        String var20 = p0.m();
        long var21 = p0.i();
        long var22 = p0.j();
        Long var23 = Long.valueOf(var22, r7);
        a0 var24 = p0.u();
        l$c var25 = new l$c(this, p3);
        this.K(p1, var19, var20, var21, r5, var23, var24, 0, p2, var25);
        if (var8 != null && var8 != 0) {
            // jump to target [offset 5]
        }
        var5.Q(var18);
        return;
        k0 var32 = this.s(p0);
        String var33 = p0.m();
        long var34 = p0.i();
        long var35 = p0.j();
        Long var36 = Long.valueOf(var35, p1);
        a0 var37 = p0.u();
        this.K(p1, var32, var33, var34, r5, var36, var37, 0, p2, var25);
        return;
    }

    public void M(j p0, j p1, c p2, i p3) {
        this.W0();
        boolean var2 = p1.h();
        b.a(var2);
        long var4 = p0.i();
        String var5 = p0.v();
        String var6 = p1.v();
        boolean var7 = this.j.t1(var5, var6);
        if (var7 == null || var7 == 0) {
            // jump to target [offset 12]
        }
        if (p3 == null || p3 == 0) {
            // jump to target [offset 8]
        }
        p3.a(var4, r1, var4, r1);
        return;
        int var16 = this.j.R();
        String var17 = this.j.S();
        j var18 = this.x0("FTP moveFile", var16, var17, 1);
        throw var18;
        throw var18;
        j var21 = this.w0("FTP moveFile", var18);
        throw var21;
    }

    public boolean N(j p0) {
        this.W0();
        String var2 = p0.v();
        boolean var3 = this.j.n1(var2);
        return var3;
        throw var3;
        var3.printStackTrace();
        return 0;
    }

    public boolean O(j p0) {
        boolean var1 = this.l(p0);
        return var1;
    }

    public void O0(e p0) {
        this.j = p0;
        l$e var2 = new l$e(this);
        this.l = var2;
        return;
    }

    public boolean P() {
        return 0;
    }

    public void P0(String p0) {
        boolean var1 = TextUtils.isEmpty(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 9]
        }
        String var5 = this.y();
        this.m = var5;
        return;
        this.m = var5;
        return;
    }

    public void Q(j p0) {
        this.W0();
        String var2 = p0.K();
        boolean var3 = this.t0(var2);
        if (var3 == null || var3 == 0) {
            // jump to target [offset 74]
        }
        boolean var7 = p0.isDirectory();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 34]
        }
        String var11 = p0.s();
        boolean var12 = this.j.s1(var11);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 3]
        }
        int var16 = this.j.R();
        String var17 = this.j.S();
        j var18 = this.x0("FTP deleteFile", var16, var17, 1);
        throw var18;
        String var20 = var18.s();
        boolean var21 = var17.E0(var20);
        if (var21 == null || var21 == 0) {
            // jump to target [offset 4]
        }
        return;
        int var26 = this.j.R();
        String var27 = this.j.S();
        j var28 = this.x0("FTP deleteFile", var26, var27, 1);
        throw var28;
        j var30 = new j("deleteFile - CWD not successful");
        throw var30;
        throw var30;
        var30.printStackTrace();
        j var34 = this.w0("FTP deleteFile", var30);
        throw var34;
    }

    public boolean R(j p0, j p1) {
        return 1;
    }

    public void R0(boolean p0) {
        this.q = p0;
        return;
    }

    public boolean Y() {
        return this.t;
    }

    public boolean a() {
        if (this.j == null || this.j == 0) {
            // jump to target [offset 10]
        }
        boolean var4 = this.j.w();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public void b() {
        this.n = 0;
        l.z0(this.j);
        if (this.l == null || this.l == 0) {
            // jump to target [offset 8]
        }
        this.l.b();
        return;
        throw this.l;
    }

    public boolean d(j p0, long p1) {
        if (r3 >= 0) {
            // jump to target [offset 3]
        }
        return 0;
        if ((p0 instanceof g0) != null && (p0 instanceof g0) != 0) {
            // jump to target [offset 3]
        }
        return 0;
        this.W0();
        boolean var10 = this.Q0(this.j, p0, p1, r6, 1);
        return var10;
        throw (p0 instanceof g0);
    }

    public boolean l0() {
        if (this.q == null || this.q == 0) {
            // jump to target [offset 4]
        }
        return 0;
        return 1;
    }

    public void m(j p0, String p1, boolean p2, boolean p3, h p4, c p5) {
        this.o(p0, p1, p2, p3, p4, p5);
        return;
        throw r0;
    }

    public String r() {
        return this.m;
    }

    public void y0(String p0, String p1) {
        this.o = p0;
        this.p = p1;
        this.s = 0;
        if (p0 == null || p0 == 0) {
            // jump to target [offset 39]
        }
        boolean var7 = p0.contains("FileZilla Server");
        if (var7 == null || var7 == 0) {
            // jump to target [offset 5]
        }
        this.s = 1;
        return;
        boolean var13 = p0.contains("ESP8266");
        if (var13 == null || var13 == 0) {
            // jump to target [offset 9]
        }
        this.s = 2;
        this.R0(1);
        return;
        boolean var20 = 2.contains("lima-city.de");
        if (var20 == null || var20 == 0) {
            // jump to target [offset 4]
        }
        this.t = 1;
        return;
    }
}
