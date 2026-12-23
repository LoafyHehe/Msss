// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        Context var1 = p0.p();
        Context var2 = var1.getApplicationContext();
        this.q = var2;
        o0 var3 = p0.v();
        this.X = var3;
        this.Y = -1;
        return;
    }

    public Drawable A(Context p0, boolean p1) {
        boolean var1 = this.isDirectory();
        if (var1) {
            boolean var2 = this.R();
            Drawable var3 = b.g(p0, this, var2, p1);
            return var3;
        }
        String var4 = this.v();
        Drawable var5 = d0.g(p0, var4, p1);
        return var5;
    }

    public int B() {
        boolean var1 = this.isDirectory();
        if (var1) {
            return 2131231340;
        }
        String var2 = this.s();
        int var3 = d0.m(var2, false);
        return var3;
    }

    public int C() {
        int var1 = this.X.b();
        return var1;
    }

    public Drawable D(Context p0) {
        Drawable var1 = this.A(p0, true);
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
        if (this.s0 == null) {
            o0 var1 = this.I();
            String var2 = this.v();
            String var3 = e0.Z(var1, var2);
            this.s0 = var3;
        }
        return var3;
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
        if (!var2) {
            b var3 = c.h();
            b var4 = var3.f();
            b var5 = var4.b("!! PARENT PATH NOT NORMALIZED !!");
            b var6 = var5.j();
            StringBuilder var7 = new StringBuilder("location :");
            i var8 = this.G();
            String var9 = var8.A();
            var7.append(var9);
            var7.append(", parent : ");
            var7.append(var1);
            var7.append(", path :");
            String var10 = this.w();
            var7.append(var10);
            String var11 = var7.toString();
            b var12 = var6.g(var11);
            var12.h();
        }
        return var1;
    }

    public abstract String L();

    public String M() {
        StringBuilder var1 = new StringBuilder();
        boolean var2 = this.isDirectory();
        if (var2) {
        } else {
        }
        var1.append(45);
        boolean var3 = this.c();
        if (var3) {
        } else {
        }
        var1.append(45);
        boolean var4 = this.f();
        if (var4) {
        }
        var1.append(119);
        String var5 = var1.toString();
        return var5;
    }

    public String N() {
        if (this.r0 == null) {
            String var1 = h1.x(this);
            this.r0 = var1;
        }
        return var1;
    }

    public int O() {
        return this.Y;
    }

    public Drawable P(Context p0) {
        Drawable var1 = this.A(p0, false);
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
        int var1 = this.k(true);
        if (var1 > 0) {
            return true;
        }
        return false;
    }

    public boolean S() {
        return false;
    }

    public boolean T() {
        return false;
    }

    public void U(int p0) {
        this.Y = p0;
        return;
    }

    public boolean o(int p0) {
        if (p0 != this.n0) {
            this.o0 = null;
            this.p0 = null;
            this.n0 = p0;
            return true;
        }
        return false;
    }

    public String p(long p0, int p1) {
        if (r2 <= 0) {
            return "";
        }
        String var1 = v.f(this.q, p0, r5, p1);
        return var1;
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
        if (var1 != null) {
            boolean var4 = var1.equals(var3);
            if (!var4) {
                if ((this instanceof t)) {
                    if (this.V0 != null) {
                        String var5 = this.V0.getAbsolutePath();
                        File var6 = this.w0();
                        String var7 = var6.getAbsolutePath();
                        boolean var8 = var7.startsWith(var5);
                        if (!var8) { break; }
                        int var9 = var5.length();
                        String var10 = var7.substring(var9);
                        boolean var11 = var10.startsWith("/");
                        if (!var11) { break; }
                        String var12 = var10.substring(1);
                    } else {
                    }
                    b var13 = i.g("GFNA LOCAL!!!");
                    StringBuilder var14 = new StringBuilder();
                    i var15 = this.G();
                    String var16 = var15.A();
                    var14.append(var16);
                    var14.append(":");
                    var14.append(var1);
                    var14.append(":");
                    a0.m(var14, var3, ":parentPath=", "null", ":dir=");
                    boolean var17 = this.isDirectory();
                    var14.append(var17);
                    var14.append(":alt=");
                    var14.append(null);
                    String var18 = var14.toString();
                    b var19 = var13.g(var18);
                    var19.h();
                    if (0 == 0) { break; }
                    return null;
                }
                b var20 = i.g("GFNA");
                StringBuilder var21 = new StringBuilder();
                i var22 = this.G();
                String var23 = var22.A();
                var21.append(var23);
                var21.append(":");
                var21.append(var1);
                var21.append(":");
                var21.append(var3);
                String var24 = var21.toString();
                b var25 = var20.g(var24);
                var25.h();
            }
        }
        return var1;
    }

    public abstract String t();

    public a0 u() {
        return null;
    }

    public final String v() {
        String var1 = this.w();
        boolean var2 = h1.C(var1);
        if (!var2) {
            StringBuilder var3 = new StringBuilder();
            i var4 = this.G();
            String var5 = var4.A();
            var3.append(var5);
            var3.append("-");
            String var6 = this.t();
            var3.append(var6);
            var3.append("-");
            var3.append(var1);
            String var7 = var3.toString();
            if ((this instanceof t)) {
                File var8 = this.w0();
                if (var8 != null) {
                    StringBuilder var9 = g.e(var7, "-");
                    File var10 = this.w0();
                    String var11 = var10.getPath();
                    var9.append(var11);
                    String var12 = var9.toString();
                }
            }
            b var13 = c.h();
            b var14 = var13.f();
            b var15 = var14.b("NOT NORMALIZED PATH");
            b var16 = var15.g(var12);
            var16.h();
        }
        return var1;
    }

    public abstract String w();

    public c0 x() {
        if (this.q0 == null) {
            String var1 = this.s();
            c0 var2 = d0.i(var1);
            this.q0 = var2;
        }
        return var2;
    }

    public String y(int p0) {
        long var1 = this.j();
        boolean var2 = this.o(p0);
        if (r4 == 0) {
            if (this.p0 != null) {
                return this.p0;
            }
        }
        this.Z = var1;
        String var3 = this.p(var1, r1, p0);
        this.p0 = var3;
        return var3;
    }

    public String z(boolean p0) {
        boolean var1 = this.isDirectory();
        if (var1) {
            int var2 = this.k(p0);
            if (var2 >= 0) {
                Resources var3 = this.q.getResources();
                Integer var4 = Integer.valueOf(var2);
                new Object[1][0] = var4;
                String var5 = var3.getQuantityString(2131820559, var2, new Object[1]);
                return var5;
            }
            if (var2 == -1100) {
                return "";
            }
            String var6 = this.q.getString(2131952485);
            return var6;
        }
        long var7 = this.i();
        if (!p0) {
            return "-";
        }
        String var8 = e0.l(this.q, var7, r1);
        return var8;
    }
}
