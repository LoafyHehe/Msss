// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.file.j (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import android.content.Context;
import android.graphics.drawable.Drawable;
import ax.l6.i;
import ax.x6.a0;
import ax.x6.b;
import ax.x6.c0;
import ax.x6.o0;
import java.io.File;

public abstract class j implements Comparable, b {

    private o0 X;
    private int Y;
    private long Z;
    private int n0;
    private String o0;
    private String p0;
    private Context q;
    private c0 q0;
    private String r0;
    private String s0;

    public j(i p0) {
        super();
        Context var2 = p0.p();
        Context var3 = var2.getApplicationContext();
        this.q = var3;
        o0 var5 = p0.v();
        this.X = var5;
        this.Y = -1;
        return;
    }

    public Drawable A(Context p0, boolean p1) {
        boolean var1 = this.isDirectory();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 11]
        }
        boolean var5 = this.R();
        Drawable var6 = b.g(p0, this, var5, p1);
        return var6;
        String var8 = this.v();
        Drawable var9 = d0.g(var6, var8, p1);
        return var9;
    }

    public int B() {
        boolean var1 = this.isDirectory();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 6]
        }
        return 2131231340;
        String var6 = this.s();
        int var7 = d0.m(var6, 0);
        return var7;
    }

    public int C() {
        int var1 = this.X.b();
        return var1;
    }

    public Drawable D(Context p0) {
        Drawable var1 = this.A(p0, 1);
        return var1;
    }

    public File E() {
        Context var1 = this.q();
        File var2 = a.j(var1, this);
        String var3 = this.s();
        File var4 = new File(var2, var3);
        return var4;
    }

    public t F() {
        File var1 = this.E();
        k var2 = z.f(var1);
        String var3 = var1.getAbsolutePath();
        j var4 = var2.A(var3);
        return var4;
    }

    public i G() {
        i var1 = this.X.d();
        return var1;
    }

    public String H() {
        if (this.s0 != null && this.s0 != 0) {
            // jump to target [offset 16]
        }
        o0 var4 = this.I();
        String var5 = this.v();
        String var6 = e0.Z(var4, var5);
        this.s0 = var6;
        return var6;
    }

    public o0 I() {
        return this.X;
    }

    public String J() {
        o0 var1 = this.I();
        String var2 = this.K();
        String var3 = e0.Z(var1, var2);
        return var3;
    }

    public final String K() {
        String var1 = this.L();
        boolean var2 = h1.C(var1);
        if (var2 != null && var2 != 0) {
            // jump to target [offset 69]
        }
        b var6 = c.h();
        b var7 = var6.f();
        b var8 = var7.b("!! PARENT PATH NOT NORMALIZED !!");
        b var9 = var8.j();
        StringBuilder var10 = new StringBuilder("location :");
        i var11 = this.G();
        String var12 = var11.A();
        StringBuilder var13 = var10.append(var12);
        StringBuilder var14 = var10.append(", parent : ");
        StringBuilder var15 = var10.append(var1);
        StringBuilder var16 = var10.append(", path :");
        String var17 = this.w();
        StringBuilder var18 = var10.append(var17);
        String var19 = var10.toString();
        b var20 = var9.g(var19);
        var20.h();
        return var1;
    }

    public abstract String L();

    public String M() {
        StringBuilder var1 = new StringBuilder();
        boolean var2 = this.isDirectory();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 5]
        }
        StringBuilder var6 = var1.append(45);
        boolean var7 = this.c();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 5]
        }
        StringBuilder var11 = var1.append(45);
        boolean var12 = this.f();
        if (var12 == null || var12 == 0) {
            // jump to target [offset 4]
        }
        StringBuilder var16 = var1.append(119);
        String var17 = var1.toString();
        return var17;
    }

    public String N() {
        if (this.r0 != null && this.r0 != 0) {
            // jump to target [offset 8]
        }
        String var4 = h1.x(this);
        this.r0 = var4;
        return var4;
    }

    public int O() {
        return this.Y;
    }

    public Drawable P(Context p0) {
        Drawable var1 = this.A(p0, 0);
        return var1;
    }

    public File Q() {
        Context var1 = this.q();
        File var2 = a.m(var1, this);
        String var3 = this.s();
        File var4 = new File(var2, var3);
        return var4;
    }

    public boolean R() {
        int var1 = this.k(1);
        if (var1 <= 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public boolean S() {
        return 0;
    }

    public boolean T() {
        return 0;
    }

    public void U(int p0) {
        this.Y = p0;
        return;
    }

    public boolean o(int p0) {
        if (p0 == this.n0) {
            // jump to target [offset 11]
        }
        this.o0 = 0;
        this.p0 = 0;
        this.n0 = p0;
        return 1;
        return 0;
    }

    public String p(long p0, int p1) {
        if (r2 > 0) {
            // jump to target [offset 5]
        }
        return "";
        String var5 = v.f(this.q, "", r5, p1);
        return var5;
    }

    public Context q() {
        return this.q;
    }

    public String r() {
        String var1 = this.s();
        String var2 = h1.j(var1);
        return var2;
    }

    public final String s() {
        String var1 = this.t();
        String var2 = this.v();
        String var3 = h1.h(var2);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 176]
        }
        boolean var7 = var1.equals(var3);
        if (var7 != null && var7 != 0) {
            // jump to target [offset 170]
        }
        if ((this instanceof t) == null || (this instanceof t) == 0) {
            // jump to target [offset 119]
        }
        if (this.V0 == null || this.V0 == 0) {
            // jump to target [offset 42]
        }
        String var17 = this.V0.getAbsolutePath();
        File var18 = this.w0();
        String var19 = var18.getAbsolutePath();
        boolean var20 = var19.startsWith(var17);
        if (var20 == null || var20 == 0) {
            // jump to target [offset 26]
        }
        int var24 = var17.length();
        String var25 = var19.substring(var24);
        boolean var26 = var25.startsWith("/");
        if (var26 == null || var26 == 0) {
            // jump to target [offset 10]
        }
        String var30 = var25.substring(1);
        b var31 = i.g("GFNA LOCAL!!!");
        StringBuilder var32 = new StringBuilder();
        i var33 = this.G();
        String var34 = var33.A();
        StringBuilder var35 = var32.append(var34);
        StringBuilder var36 = var32.append(":");
        StringBuilder var37 = var32.append(var1);
        StringBuilder var38 = var32.append(":");
        a0.m(var32, var3, ":parentPath=", "null", ":dir=");
        boolean var40 = this.isDirectory();
        StringBuilder var41 = var32.append(var40);
        StringBuilder var42 = var32.append(":alt=");
        StringBuilder var43 = var32.append(var30);
        String var44 = var32.toString();
        b var45 = var31.g(var44);
        var45.h();
        if (var30 == null || var30 == 0) {
            // jump to target [offset 48]
        }
        return var30;
        b var51 = i.g("GFNA");
        StringBuilder var52 = new StringBuilder();
        i var53 = this.G();
        String var54 = var53.A();
        StringBuilder var55 = var52.append(var54);
        StringBuilder var56 = var52.append(":parentPath=");
        StringBuilder var57 = var52.append(var1);
        StringBuilder var58 = var52.append(":parentPath=");
        StringBuilder var59 = var52.append(var45);
        String var60 = var52.toString();
        b var61 = var51.g(var60);
        var61.h();
        return var1;
    }

    public abstract String t();

    public a0 u() {
        return 0;
    }

    public final String v() {
        String var1 = this.w();
        boolean var2 = h1.C(var1);
        if (var2 != null && var2 != 0) {
            // jump to target [offset 93]
        }
        StringBuilder var6 = new StringBuilder();
        i var7 = this.G();
        String var8 = var7.A();
        StringBuilder var9 = var6.append(var8);
        StringBuilder var10 = var6.append("-");
        String var11 = this.t();
        StringBuilder var12 = var6.append(var11);
        StringBuilder var13 = var6.append("-");
        StringBuilder var14 = var6.append(var1);
        String var15 = var6.toString();
        if ((this instanceof t) == null || (this instanceof t) == 0) {
            // jump to target [offset 30]
        }
        File var19 = this.w0();
        if (var19 == null || var19 == 0) {
            // jump to target [offset 21]
        }
        StringBuilder var23 = g.e(var15, "-");
        File var24 = this.w0();
        String var25 = var24.getPath();
        StringBuilder var26 = var23.append(var25);
        String var27 = var23.toString();
        b var28 = c.h();
        b var29 = var28.f();
        b var30 = var29.b("NOT NORMALIZED PATH");
        b var31 = var30.g(var27);
        var31.h();
        return var1;
    }

    public abstract String w();

    public c0 x() {
        if (this.q0 != null && this.q0 != 0) {
            // jump to target [offset 12]
        }
        String var4 = this.s();
        c0 var5 = d0.i(var4);
        this.q0 = var5;
        return var5;
    }

    public String y(int p0) {
        long var1 = this.j();
        boolean var2 = this.o(p0);
        if (r4 != null && r4 != 0) {
            // jump to target [offset 7]
        }
        if (this.p0 == null || this.p0 == 0) {
            // jump to target [offset 3]
        }
        return this.p0;
        this.Z = var1;
        String var11 = this.p(var1, r1, p0);
        this.p0 = var11;
        return var11;
    }

    public String z(boolean p0) {
        boolean var1 = this.isDirectory();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 49]
        }
        int var5 = this.k(p0);
        if (var5 < 0) {
            // jump to target [offset 26]
        }
        Resources var9 = this.q.getResources();
        Integer var10 = Integer.valueOf(var5);
        new Object[1][0] = var10;
        String var12 = var9.getQuantityString(2131820559, var5, new Object[1]);
        return var12;
        if (var12 != -1100) {
            // jump to target [offset 5]
        }
        return "";
        String var18 = this.q.getString(2131952485);
        return var18;
        long var20 = this.i();
        if (var18 != null && var18 != 0) {
            // jump to target [offset 5]
        }
        return "-";
        String var25 = e0.l(this.q, var20, 2131820559);
        return var25;
    }
}
