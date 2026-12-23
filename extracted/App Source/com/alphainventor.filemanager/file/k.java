// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.file.k (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.Fragment;
import ax.c7.h;
import ax.h7.a;
import ax.q7.c;
import ax.x6.a0;
import ax.x6.k0;
import ax.x6.o0;
import ax.x6.s1;
import java.io.File;
import java.io.InputStream;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.logging.Logger;

public class k implements c {

    private static final Logger m;
    i a;
    final AtomicInteger b;
    final String c;
    final Context d;
    String e;
    String f;
    String g;
    String h;
    String i;
    String j;
    String k;
    String l;

    static {
        Logger var1 = Logger.getLogger("FileManager.FileOperator");
        k.m = var1;
        return;
    }

    public k(Context p0, i p1) {
        super();
        AtomicInteger var1 = new AtomicInteger(0);
        this.b = var1;
        this.e = "";
        this.f = "";
        this.g = "";
        this.h = "";
        this.i = "";
        this.j = "";
        this.k = "";
        this.l = "";
        this.d = p0;
        this.a = p1;
        String var2 = p0.getString(2131951800);
        this.c = var2;
        return;
    }

    private boolean a0() {
        o0 var1 = this.T();
        boolean var2 = a.r0(var1);
        return var2;
    }

    private boolean b0(j p0) {
        o0 var1 = p0.I();
        boolean var2 = a.r0(var1);
        return var2;
    }

    public static void c(k p0) {
        p0.l0();
        return;
    }

    private void d(k p0, j p1, j p2) {
        String var1 = p1.v();
        j var2 = e0.q(p0, p1);
        long var3 = p1.i();
        if (r7 == 0) {
            p0.Q(p1);
        } else {
            boolean var5 = var2.h();
            if (var5) {
                p0.Q(var2);
                String var6 = var2.v();
                j var7 = p0.A(var6);
            }
            p0.M(p1, var7, null, null);
        }
        var4.printStackTrace();
        j var8 = p0.A(var1);
        boolean var9 = var8.h();
        if (var9) {
            b var10 = c.q("MoveTempToDst 1");
            ax.l6.i var11 = var8.G();
            String var12 = var11.A();
            b var13 = var10.g(var12);
            var13.h();
            p0.Q(var8);
            j var14 = p0.A(var1);
            boolean var15 = var14.h();
            if (var15) {
                ax.l6.i var16 = var14.G();
                if (var16 == ax.l6.i.x0) {
                    boolean var17 = t.Z1();
                    if (var17) {
                        Uri var18 = var14.E0();
                        b var19 = c.q("MoveTempToDst 2-1");
                        StringBuilder var20 = new StringBuilder();
                        ax.l6.i var21 = var14.G();
                        String var22 = var21.A();
                        var20.append(var22);
                        var20.append(":");
                        var20.append(var1);
                        var20.append(":");
                        long var23 = var14.i();
                        var20.append(var23, var14);
                        var20.append(":");
                        var20.append(true);
                        var20.append(":");
                        var20.append(var18);
                        String var24 = var20.toString();
                        b var25 = var19.g(var24);
                        var25.h();
                    } else {
                        b var26 = c.q("MoveTempToDst 2-2");
                        StringBuilder var27 = new StringBuilder();
                        ax.l6.i var28 = var14.G();
                        String var29 = var28.A();
                        var27.append(var29);
                        var27.append(":");
                        var27.append(var1);
                        var27.append(":");
                        var27.append(true);
                        String var30 = var27.toString();
                        b var31 = var26.g(var30);
                        var31.h();
                    }
                }
                a.m("Could not delete and overwrite");
                return;
            }
        }
        p0.M(p2, var14, null, null);
        return;
    }

    private void l(k p0, j p1, j p2) {
        String var1 = p1.v();
        p0.Q(p1);
        j var2 = p0.A(var1);
        boolean var3 = var2.h();
        if (var3) {
            b var4 = c.q("MoveTempToDst 1");
            ax.l6.i var5 = var2.G();
            String var6 = var5.A();
            b var7 = var4.g(var6);
            var7.h();
            p0.Q(var2);
            j var8 = p0.A(var1);
            boolean var9 = var8.h();
            if (var9) {
                ax.l6.i var10 = var8.G();
                if (var10 == ax.l6.i.x0) {
                    boolean var11 = t.Z1();
                    if (var11) {
                        Uri var12 = var8.E0();
                        b var13 = c.q("MoveTempToDst 2-1");
                        StringBuilder var14 = new StringBuilder();
                        ax.l6.i var15 = var8.G();
                        String var16 = var15.A();
                        var14.append(var16);
                        var14.append(":");
                        var14.append(var1);
                        var14.append(":");
                        long var17 = var8.i();
                        var14.append(var17, var8);
                        var14.append(":");
                        var14.append(true);
                        var14.append(":");
                        var14.append(var12);
                        String var18 = var14.toString();
                        b var19 = var13.g(var18);
                        var19.h();
                    } else {
                        b var20 = c.q("MoveTempToDst 2-2");
                        StringBuilder var21 = new StringBuilder();
                        ax.l6.i var22 = var8.G();
                        String var23 = var22.A();
                        var21.append(var23);
                        var21.append(":");
                        var21.append(var1);
                        var21.append(":");
                        var21.append(true);
                        String var24 = var21.toString();
                        b var25 = var20.g(var24);
                        var25.h();
                    }
                }
                a.m("Could not delete and overwrite");
                return;
            }
        }
        p0.M(p2, var8, null, null);
        return;
    }

    private void l0() {
        int var1 = this.b.get();
        if (var1 > 0) {
            int var2 = this.b.getAndDecrement();
            int var3 = this.b.get();
            if (var3 == 0) {
                this.a.b();
                b var4 = b.k();
                o0 var5 = this.T();
                var4.d(var5);
            } else {
                return;
            }
        }
        throw var6;
    }

    public j A(String p0) {
        boolean var1 = h1.C(p0);
        if (var1) {
            j var2 = this.a.A(p0);
            return var2;
        }
        b var3 = c.h();
        b var4 = var3.f();
        b var5 = var4.b("GFI!!!");
        b var6 = var5.j();
        StringBuilder var7 = new StringBuilder();
        ax.l6.i var8 = this.S();
        String var9 = var8.A();
        var7.append(var9);
        var7.append(":");
        var7.append(p0);
        String var10 = var7.toString();
        b var11 = var6.g(var10);
        var11.h();
        a.m("Not normalzied path in getFileInfo param");
        return null;
    }

    public InputStream B(String p0, String p1, String p2) {
        InputStream var1 = this.a.B(p0, p1, p2);
        return var1;
    }

    public boolean C(j p0) {
        boolean var1 = this.a.C(p0);
        return var1;
    }

    public List D(j p0, i$f p1) {
        boolean var1 = p0.isDirectory();
        if (var1) {
            List var2 = this.a.D(p0, p1);
            boolean var3 = this.u0(p0);
            if (var3) {
                b var4 = b.k();
                var4.m(p0, var2);
            }
            return var2;
        }
        b var5 = ax.a5.i.g("FOLICH!!!");
        StringBuilder var6 = new StringBuilder();
        ax.l6.i var7 = this.S();
        String var8 = var7.A();
        var6.append(var8);
        var6.append(":");
        boolean var9 = p0.h();
        var6.append(var9);
        String var10 = var6.toString();
        b var11 = var5.g(var10);
        var11.h();
        a.m("list children : fileinfo is not directory");
        return null;
    }

    public int E(String p0, String p1) {
        int var1 = this.a.E(p0, p1);
        return var1;
    }

    public String F(j p0) {
        String var1 = this.a.F(p0);
        return var1;
    }

    public void G(j p0) {
        boolean var1 = this.b0(p0);
        if (var1) {
            a var2 = a.U(p0);
            long var3 = var2.b0(p0);
        } else {
        }
        this.a.G(p0);
        b var4 = b.k();
        o0 var5 = this.T();
        String var6 = p0.v();
        var4.s(var5, var6);
        b var7 = b.k();
        o0 var8 = this.T();
        String var9 = p0.K();
        List var10 = var7.p(var8, var9);
        b var11 = b.k();
        var11.e(p0);
        boolean var12 = this.b0(p0);
        if (var12) {
            a var13 = a.U(p0);
            var13.t(p0, 0L, r1);
        }
        return;
        b var15 = b.k();
        o0 var16 = this.T();
        String var17 = p0.v();
        var15.s(var16, var17);
        b var18 = b.k();
        o0 var19 = this.T();
        String var20 = p0.K();
        List var21 = var18.p(var19, var20);
        b var22 = b.k();
        var22.e(p0);
        throw var14;
    }

    public InputStream H(j p0, long p1) {
        InputStream var1 = this.a.H(p0, p1, r4);
        return var1;
    }

    public void I(Activity p0, Fragment p1, c$a p2) {
        this.a.I(p0, p1, p2);
        return;
    }

    public boolean J() {
        boolean var1 = this.a.J();
        return var1;
    }

    public void K(j p0, k0 p1, String p2, long p3, Long p4, a0 p5, boolean p6, c p7, ax.c7.i p8) {
        b var1 = b.k();
        o0 var2 = this.T();
        String var3 = p0.K();
        List var4 = var1.p(var2, var3);
        b var5 = b.k();
        var5.e(p0);
        this.a.K(p0, p1, p2, p3, r5, p4, p5, p6, p7, p8);
        boolean var6 = this.b0(p0);
        if (var6) {
            a var7 = a.U(p0);
            var7.b(p0);
        }
        return;
    }

    public void L(j p0, j p1, c p2, ax.c7.i p3) {
        boolean var1 = p0.isDirectory();
        b.a(var1);
        boolean var2 = p1.h();
        if (!var2) {
            boolean var3 = p0.h();
            if (var3) {
                b var4 = b.k();
                o0 var5 = p1.I();
                String var6 = p1.K();
                List var7 = var4.p(var5, var6);
                b var8 = b.k();
                var8.e(p1);
                this.a.L(p0, p1, p2, p3);
                boolean var9 = this.b0(p1);
                if (var9) {
                    a var10 = a.U(p1);
                    var10.b(p1);
                }
                return;
            }
            b var11 = ax.a5.i.g("CP2");
            ax.l6.i var12 = this.S();
            String var13 = var12.A();
            b var14 = var11.g(var13);
            var14.h();
            t var15 = new t("Source is not exist");
            throw var15;
        }
        b var16 = c.h();
        b var17 = var16.d("CP1");
        b var18 = var17.j();
        ax.l6.i var19 = this.S();
        String var20 = var19.A();
        b var21 = var18.g(var20);
        var21.h();
        a.m("Target is aleady exist");
        return;
    }

    public void M(j p0, j p1, c p2, ax.c7.i p3) {
        ax.l6.i var1 = this.S();
        ax.l6.i var2 = p0.G();
        if (var1 == var2) {
        } else {
        }
        b.c(false);
        boolean var3 = e0.U(p0);
        if (!var3) {
            ax.l6.i var4 = p0.G();
            ax.l6.i var5 = p1.G();
            if (var4 == var5) {
            } else {
            }
            b.c(false);
        }
        boolean var6 = p0.h();
        if (var6) {
            boolean var7 = p1.h();
            if (var7) {
                b var8 = ax.a5.i.g("MV1");
                ax.l6.i var9 = this.S();
                String var10 = var9.A();
                b var11 = var8.g(var10);
                var11.h();
                boolean var12 = p0.isDirectory();
                boolean var13 = p1.isDirectory();
                if (var12 != var13) {
                }
                f var14 = new f(true);
                throw var14;
            }
            boolean var15 = this.b0(p0);
            if (var15) {
                a var16 = a.U(p0);
                long var17 = var16.b0(p0);
            } else {
            }
            this.a.M(p0, p1, p2, p3);
            boolean var18 = this.b0(p0);
            if (var18) {
                a var19 = a.U(p0);
                var19.t(p0, 0L, var5);
            } else {
                boolean var21 = this.b0(p1);
                if (var21) {
                    o0 var22 = p0.I();
                    o0 var23 = p1.I();
                    if (var22 != var23) {
                        o0 var24 = p1.I();
                        k var25 = z.e(var24);
                        String var26 = p1.v();
                        j var27 = var25.A(var26);
                    } else {
                        String var28 = p1.v();
                        j var29 = this.A(var28);
                    }
                    a var30 = a.U(var29);
                    var30.b(var29);
                }
                b var31 = b.k();
                var31.t(p0);
                b var32 = b.k();
                o0 var33 = p0.I();
                String var34 = p0.K();
                List var35 = var32.p(var33, var34);
                b var36 = b.k();
                o0 var37 = p1.I();
                String var38 = p1.K();
                List var39 = var36.p(var37, var38);
                b var40 = b.k();
                var40.e(p0);
                b var41 = b.k();
                var41.e(p1);
                return;
            }
            b var42 = b.k();
            var42.t(p0);
            b var43 = b.k();
            o0 var44 = p0.I();
            String var45 = p0.K();
            List var46 = var43.p(var44, var45);
            b var47 = b.k();
            o0 var48 = p1.I();
            String var49 = p1.K();
            List var50 = var47.p(var48, var49);
            b var51 = b.k();
            var51.e(p0);
            b var52 = b.k();
            var52.e(p1);
            throw var20;
        }
        b var53 = ax.a5.i.g("MV2");
        ax.l6.i var54 = this.S();
        String var55 = var54.A();
        b var56 = var53.g(var55);
        var56.h();
        t var57 = new t("Source file not exists");
        throw var57;
    }

    public boolean O(j p0) {
        boolean var1 = this.a.O(p0);
        if (var1) {
            b var2 = b.k();
            o0 var3 = this.T();
            String var4 = p0.K();
            List var5 = var2.p(var3, var4);
            b var6 = b.k();
            var6.e(p0);
        }
        return var1;
    }

    public boolean P() {
        boolean var1 = this.a.P();
        return var1;
    }

    public void Q(j p0) {
        boolean var1 = this.b0(p0);
        if (var1) {
            boolean var2 = p0.isDirectory();
            if (!var2) {
                long var3 = p0.i();
            } else {
            }
        }
        this.a.Q(p0);
        b var4 = b.k();
        o0 var5 = this.T();
        String var6 = p0.v();
        var4.s(var5, var6);
        b var7 = b.k();
        o0 var8 = this.T();
        String var9 = p0.K();
        List var10 = var7.p(var8, var9);
        b var11 = b.k();
        var11.e(p0);
        boolean var12 = this.b0(p0);
        if (var12) {
            a var13 = a.U(p0);
            var13.t(p0, 0L, r1);
        }
        return;
        b var15 = b.k();
        o0 var16 = this.T();
        String var17 = p0.v();
        var15.s(var16, var17);
        b var18 = b.k();
        o0 var19 = this.T();
        String var20 = p0.K();
        List var21 = var18.p(var19, var20);
        b var22 = b.k();
        var22.e(p0);
        throw var14;
    }

    public boolean R(j p0, j p1) {
        boolean var1 = this.a.R(p0, p1);
        return var1;
    }

    public ax.l6.i S() {
        ax.l6.i var1 = this.a.u();
        return var1;
    }

    public o0 T() {
        o0 var1 = this.a.v();
        return var1;
    }

    public int U() {
        int var1 = this.b.get();
        return var1;
        throw var2;
    }

    public String V() {
        String var1 = this.a.r();
        return var1;
    }

    public s1 W() {
        s1 var1 = this.a.z();
        return var1;
    }

    public j X(j p0, boolean p1) {
        ax.l6.i var1 = this.S();
        ax.l6.i var2 = p0.G();
        if (var1 == var2) {
        } else {
        }
        b.c(false);
        boolean var3 = p0.h();
        if (var3) {
            String var4 = p0.s();
            String var5 = p0.K();
            boolean var6 = p0.isDirectory();
            if (var6) {
            } else {
                int var7 = var4.lastIndexOf(46);
                if (var7 > 0) {
                    String var8 = var4.substring(0, var7);
                    String var9 = var4.substring(var7);
                }
            }
            if (p1) {
                StringBuilder var10 = g.c(var8);
                var10.append(this.c);
                String var11 = var10.toString();
                String var12 = h1.R(var5, var11);
                StringBuilder var13 = new StringBuilder();
                var13.append(var12);
                var13.append(var9);
                String var14 = var13.toString();
                j var15 = this.A(var14);
                boolean var16 = var15.h();
                if (var16) {
                    StringBuilder var17 = g.k(var12, " (");
                    var17.append(2);
                    var17.append(")");
                    var17.append(var9);
                    String var18 = var17.toString();
                    j var19 = this.A(var18);
                    continue;
                }
                return var15;
            }
            String var20 = h1.R(var5, var8);
            StringBuilder var21 = g.k(var20, " (");
            var21.append(2);
            var21.append(")");
            var21.append(var9);
            String var22 = var21.toString();
            j var23 = this.A(var22);
            boolean var24 = var23.h();
            if (!var24) {
                return var23;
            }
            continue;
        }
        return p0;
    }

    public boolean Y() {
        i var1 = this.u();
        if (!(var1 instanceof s)) {
            return false;
        }
        i var2 = this.u();
        boolean var3 = var2.k1();
        return var3;
    }

    public boolean Z() {
        boolean var1 = this.a.Y();
        return var1;
    }

    public boolean a() {
        boolean var1 = this.a.a();
        return var1;
    }

    public void b() {
        this.a.b();
        return;
    }

    public boolean c0(j p0) {
        boolean var1 = this.u0(p0);
        if (var1) {
            b var2 = b.k();
            boolean var3 = var2.f(p0);
            return var3;
        }
        return false;
    }

    public boolean d0() {
        boolean var1 = this.a.b0();
        return var1;
    }

    public boolean e(j p0, j p1) {
        boolean var1 = e0.U(p0);
        if (var1) {
            boolean var2 = e0.U(p1);
            if (var2) {
                boolean var3 = this.R(p0, p1);
                return var3;
            }
        }
        boolean var4 = e0.S(p0, p1);
        if (!var4) {
            return false;
        }
        boolean var5 = this.R(p0, p1);
        return var5;
    }

    public boolean e0(j p0) {
        boolean var1 = this.a.d0(p0);
        return var1;
    }

    public void f(String p0) {
        Uri var1 = Uri.parse(p0);
        String var2 = var1.getPath();
        if (var2 == null) {
            return;
        }
        this.a.f(var2);
        return;
    }

    public List f0(j p0) {
        List var1 = this.D(p0, i$f.q);
        return var1;
    }

    public void g() {
        this.a.g();
        return;
    }

    public List g0(j p0, i$f p1, boolean p2, boolean p3) {
        boolean var1 = this.c0(p0);
        if (var1) {
            b var2 = b.k();
            List var3 = var2.g(p0);
            if (p2) {
                if (var3 != null) {
                    ax.l6.i var4 = this.S();
                    boolean var5 = ax.l6.i.Z(var4);
                    if (var5) {
                        List var6 = this.a.k2(p0, var3, true);
                        return var6;
                    }
                }
            }
            return var3;
        }
        List var7 = this.D(p0, p1);
        if (p3) {
            if (var7 != null) {
                i var8 = this.u();
                if ((var8 instanceof s)) {
                    j var9 = s.M0(var7);
                    if (var9 != null) {
                        boolean var10 = var9.isDirectory();
                        if (!var10) {
                            i var11 = this.u();
                            List var12 = var11.L1(var9);
                            if (var12 != null) {
                                Iterator var13 = var12.iterator();
                                boolean var14 = var13.hasNext();
                                if (!var14) { break; }
                                Object var15 = var13.next();
                                Iterator var16 = var7.iterator();
                                boolean var17 = var16.hasNext();
                                if (!var17) { continue; }
                                Object var18 = var16.next();
                                String var19 = var18.s();
                                boolean var20 = var15.equals(var19);
                                if (!var20) { continue; }
                                var18.b1(t$b.Y);
                                continue;
                            }
                        }
                    }
                    Iterator var21 = var7.iterator();
                    boolean var22 = var21.hasNext();
                    if (var22) {
                        Object var23 = var21.next();
                        g var24 = g.h();
                        String var25 = var24.f(var23);
                        if (var25 == null) { continue; }
                        t$b var26 = g.c(var25);
                        var23.b1(var26);
                        continue;
                    }
                }
            }
        }
        return var7;
    }

    public void h(c$a p0) {
        this.a.h(p0);
        return;
    }

    public void h0(j p0, k p1, j p2, boolean p3, c p4, ax.c7.i p5) {
        ax.l6.i var1 = this.S();
        ax.l6.i var2 = p0.G();
        if (var1 == var2) {
        } else {
        }
        b.c(false);
        boolean var3 = p0.isDirectory();
        b.a(var3);
        boolean var4 = p0.h();
        if (var4) {
            String var5 = p2.K();
            j var6 = p1.A(var5);
            boolean var7 = h1.F(var6);
            if (!var7) {
                boolean var8 = var6.h();
                if (!var8) {
                    boolean var9 = p1.k(var6, false);
                    if (var9) {
                    } else {
                        a.m("Create target folder failed");
                        return;
                    }
                }
            }
            boolean var10 = this.e(p0, p2);
            boolean var11 = p2.h();
            if (var11) {
                boolean var12 = p2.isDirectory();
                if (!var12) {
                    boolean var13 = p1.o0();
                    if (var13) {
                        if (!var10) {
                        } else {
                            j var14 = e0.E(p1, p2);
                            continue;
                            u var17 = new u();
                            throw var17;
                        }
                    }
                }
            }
            if (var10) {
                this.M(p0, p2, p4, p5);
            } else {
                boolean var20 = p0.T();
                if (var20) {
                    this.r(p0);
                }
                if (0 != 0) {
                    k0 var21 = this.x(p0);
                    String var22 = p0.m();
                    long var23 = p0.i();
                    long var24 = p0.j();
                    Long var25 = Long.valueOf(var24, r10);
                    a0 var26 = p0.u();
                    p1.s0(p2, var21, var22, var23, r8, var25, var26, p3, p4, p5);
                    continue;
                    continue;
                }
                k0 var29 = this.x(p0);
                String var30 = p0.m();
                long var31 = p0.i();
                long var32 = p0.j();
                Long var33 = Long.valueOf(var32, p2);
                a0 var34 = p0.u();
                p1.K(p2, var29, var30, var31, r8, var33, var34, p3, p4, p5);
                if (0 != 0) {
                    if (0 == 0) {
                        String var35 = p2.v();
                        j var36 = p1.A(var35);
                        boolean var37 = var36.h();
                        if (var37) {
                            this.l(p1, p2, var36);
                        } else {
                            t var38 = new t("tmp file not exists");
                            throw var38;
                        }
                    }
                }
                if (1 != 0) {
                    this.Q(p0);
                }
                return;
                continue;
                continue;
                continue;
                continue;
                var15.printStackTrace();
                if (var14 != null) {
                    if (!(var15 instanceof f)) {
                        String var45 = p0.v();
                        j var46 = this.A(var45);
                        boolean var47 = var46.h();
                        if (var47) {
                            p1.Q(var14);
                        }
                    }
                }
                throw var15;
            }
            if (var14 != null) {
                String var48 = p0.v();
                j var49 = this.A(var48);
                boolean var50 = var49.h();
                if (var50) {
                    p1.Q(var14);
                }
            }
            throw var16;
        }
        b var51 = c.q("MVEX");
        ax.l6.i var52 = this.S();
        String var53 = var52.A();
        b var54 = var51.g(var53);
        var54.h();
        t var55 = new t("Move source file not found");
        throw var55;
    }

    public boolean i(long p0) {
        CountDownLatch var1 = new CountDownLatch(1);
        AtomicBoolean var2 = new AtomicBoolean();
        k$a var3 = new k$a(this, var2, var1);
        this.h(var3);
        if (r4 == 0) {
        }
        boolean var4 = var1.await(20000L, r7, TimeUnit.MILLISECONDS);
        boolean var5 = var2.get();
        return var5;
    }

    public boolean i0() {
        boolean var1 = this.a.f0();
        return var1;
    }

    public void j(j p0, k p1, j p2, boolean p3, boolean p4, boolean p5, c p6, ax.c7.i p7) {
        ax.l6.i var1 = this.S();
        ax.l6.i var2 = p0.G();
        if (var1 == var2) {
        } else {
        }
        b.c(false);
        boolean var3 = p0.isDirectory();
        b.a(var3);
        boolean var4 = e0.S(p0, p2);
        boolean var5 = p2.h();
        if (var5) {
            boolean var6 = p1.o0();
            if (var6) {
                if (!var4) {
                } else {
                    j var7 = e0.E(p1, p2);
                    continue;
                }
            }
        }
        if (var4) {
            this.L(p0, p2, p6, p7);
        } else {
            if (p3) {
                long var12 = p0.j();
                Long var13 = Long.valueOf(var12, 1);
            } else {
            }
            if (p4) {
                a0 var14 = p0.u();
            }
            boolean var15 = p0.T();
            if (var15) {
                this.r(p0);
            }
            if (0 != 0) {
                k0 var16 = this.x(p0);
                String var17 = p0.m();
                long var18 = p0.i();
                p1.s0(p2, var16, var17, var18, var5, null, var14, p5, p6, p7);
                continue;
            }
            k0 var19 = this.x(p0);
            String var20 = p0.m();
            long var21 = p0.i();
            p1.K(p2, var19, var20, var21, var5, null, var14, p5, p6, p7);
            if (0 != 0) {
                if (0 == 0) {
                    String var22 = p2.v();
                    j var23 = p1.A(var22);
                    boolean var24 = var23.h();
                    if (var24) {
                        this.l(p1, p2, var23);
                    } else {
                        t var27 = new t("tmp file not exists");
                        throw var27;
                        return;
                        continue;
                        continue;
                        continue;
                        continue;
                        if (0 != 0) {
                            String var34 = 0.v();
                            j var35 = p1.A(var34);
                            boolean var36 = var35.h();
                            if (var36) {
                                p1.Q(var35);
                            }
                        }
                        var8.printStackTrace();
                        throw var8;
                    }
                }
            }
        }
        if (0 != 0) {
            String var37 = 0.v();
            j var38 = p1.A(var37);
            boolean var39 = var38.h();
            if (var39) {
                p1.Q(var38);
            }
        }
        throw var9;
    }

    public a j0(String p0, int p1) {
        a var1 = this.a.h0(p0, p1);
        return var1;
    }

    public boolean k(j p0, boolean p1) {
        if (!p1) {
            boolean var1 = this.a.N(p0);
            if (var1) {
                b var2 = b.k();
                o0 var3 = this.T();
                String var4 = p0.K();
                List var5 = var2.p(var3, var4);
                b var6 = b.k();
                var6.e(p0);
                boolean var7 = this.a0();
                if (var7) {
                    String var8 = p0.v();
                    j var9 = this.A(var8);
                    o0 var10 = this.T();
                    a var11 = a.T(var10);
                    var11.b(var9);
                }
            }
            return var1;
        }
        boolean var12 = this.k(p0, false);
        if (var12) {
            return true;
        }
        String var13 = p0.K();
        boolean var14 = h1.a.equals(var13);
        if (var14) {
            return false;
        }
        j var15 = this.A(var13);
        boolean var16 = var15.h();
        if (var16) {
            return false;
        }
        boolean var17 = this.k(var15, true);
        if (var17) {
            boolean var18 = this.k(p0, false);
            if (var18) {
                return true;
            }
        }
        return false;
    }

    public void k0(boolean p0) {
        int var1 = this.b.get();
        if (var1 == 0) {
            k.m.severe("OPEROATOR RELEASED MORE THAN RETAINED!!!!!");
            b var2 = c.h();
            b var3 = var2.d("REL");
            b var4 = var3.j();
            StringBuilder var5 = new StringBuilder();
            ax.l6.i var6 = this.S();
            String var7 = var6.A();
            var5.append(var7);
            var5.append(":");
            String var8 = this.z();
            var5.append(var8);
            String var9 = var5.toString();
            b var10 = var4.g(var9);
            var10.h();
        } else {
            this.l = this.k;
            this.k = this.j;
            this.j = this.i;
            StringBuilder var12 = new StringBuilder("(");
            int var13 = this.b.get();
            var12.append(var13);
            var12.append(") ");
            String var14 = a.g();
            var12.append(var14);
            String var15 = var12.toString();
            this.i = var15;
            boolean var16 = this.J();
            if (var16) {
                k$b var17 = new k$b(this);
                o var18 = var17.i(new Long[0]);
            } else {
                this.l0();
                if (p0) {
                    i var19 = this.u();
                    if ((var19 instanceof s)) {
                        i var20 = this.u();
                        boolean var21 = var20.k1();
                        if (var21) {
                            boolean var22 = t.Z();
                            var20.J0();
                        }
                    }
                }
            }
            return;
        }
        throw var11;
    }

    public void m(j p0) {
        boolean var1 = this.P();
        if (var1) {
            this.G(p0);
            return;
        }
        boolean var2 = p0.isDirectory();
        if (var2) {
            List var3 = this.f0(p0);
            Iterator var4 = var3.iterator();
            boolean var5 = var4.hasNext();
            if (var5) {
                Object var6 = var4.next();
                this.m(var6);
                continue;
            }
            this.Q(p0);
            return;
        }
        this.Q(p0);
        return;
    }

    public void m0(j p0, j p1, c p2, ax.c7.i p3) {
        boolean var1 = p1.h();
        if (var1) {
            boolean var2 = p0.isDirectory();
            boolean var3 = p1.isDirectory();
            if (var2 != var3) {
            } else {
            }
            f var4 = new f(false);
            throw var4;
        }
        this.M(p0, p1, p2, p3);
        return;
    }

    public void n(ax.c7.i p0) {
        i var1 = this.u();
        if (!(var1 instanceof s)) {
            return;
        }
        i var2 = this.u();
        var2.H0(p0);
        return;
    }

    public void n0() {
        int var1 = this.b.getAndIncrement();
        this.h = this.g;
        this.g = this.f;
        this.f = this.e;
        StringBuilder var2 = new StringBuilder("(");
        int var3 = this.b.get();
        var2.append(var3);
        var2.append(") ");
        String var4 = a.g();
        var2.append(var4);
        String var5 = var2.toString();
        this.e = var5;
        return;
        throw var6;
    }

    public void o(j p0, String p1, boolean p2, boolean p3, h p4, c p5) {
        this.a.m(p0, p1, p2, p3, p4, p5);
        return;
    }

    public boolean o0() {
        boolean var1 = this.a.j0();
        return var1;
    }

    public void p(j p0, File p1, c p2, ax.c7.i p3) {
        k var1 = z.f(p1);
        String var2 = p1.getAbsolutePath();
        j var3 = var1.A(var2);
        boolean var4 = var3.h();
        if (var4) {
            var1.Q(var3);
            String var5 = p1.getAbsolutePath();
            j var6 = var1.A(var5);
        }
        long var7 = System.currentTimeMillis();
        long var8 = p0.j();
        if (var5 > 0) {
        } else {
        }
        this.j(p0, var1, var6, true, false, false, p2, p3);
        return;
    }

    public boolean p0() {
        boolean var1 = this.a.k0();
        return var1;
    }

    public void q(j p0, i$f p1) {
        b var1 = b.k();
        List var2 = var1.g(p0);
        if (var2 == null) {
            List var3 = this.D(p0, p1);
        }
        int var4 = var3.size();
        p0.U(var4);
        return;
    }

    public boolean q0() {
        boolean var1 = this.a.l0();
        return var1;
    }

    public void r(j p0) {
        this.a.n(p0);
        return;
    }

    public boolean r0() {
        return (this.a instanceof m1);
    }

    public void s(j p0, i$f p1) {
        List var1 = this.D(p0, p1);
        int var2 = var1.size();
        p0.U(var2);
        return;
    }

    public void s0(j p0, k0 p1, String p2, long p3, Long p4, a0 p5, boolean p6, c p7, ax.c7.i p8) {
        b var1 = b.k();
        o0 var2 = this.T();
        String var3 = p0.K();
        List var4 = var1.p(var2, var3);
        b var5 = b.k();
        var5.e(p0);
        this.a.m0(p0, p1, p2, p3, r5, p4, p5, p6, p7, p8);
        boolean var6 = this.b0(p0);
        if (var6) {
            a var7 = a.U(p0);
            var7.b(p0);
        }
        return;
    }

    public Context t() {
        return this.d;
    }

    public void t0(j p0, k p1, j p2, c p3, ax.c7.i p4) {
        boolean var1 = p2.h();
        if (var1) {
            boolean var2 = p1.o0();
            if (!var2) {
                boolean var3 = p1.p0();
                if (var3) {
                } else {
                    j var4 = e0.E(p1, p2);
                }
            }
        } else {
        }
        if (0 != 0) {
            boolean var6 = p1.o0();
            k0 var7 = this.x(p0);
            String var8 = p0.m();
            long var9 = p0.i();
            long var10 = p0.j();
            Long var11 = Long.valueOf(var10, 0);
            a0 var12 = p0.u();
            p1.s0(p2, var7, var8, var9, r6, var11, var12, 1, p3, p4);
            return;
            j var16 = e0.E(p1, p2);
            k0 var17 = this.x(var13);
            String var18 = var13.m();
            long var19 = var13.i();
            long var20 = var13.j();
            Long var21 = Long.valueOf(var20, var12);
            a0 var22 = var13.u();
            p1.K(var16, var17, var18, var19, r6, var21, var22, 1, p3, p4);
            throw var14;
        } else {
            k0 var24 = this.x(p0);
            String var25 = p0.m();
            long var26 = p0.i();
            long var27 = p0.j();
            Long var28 = Long.valueOf(var27, 0);
            a0 var29 = p0.u();
            p1.K(p2, var24, var25, var26, r6, var28, var29, 1, p3, p4);
            if (0 != 0) {
                String var30 = p2.v();
                j var31 = p1.A(var30);
                boolean var32 = var31.h();
                if (var32) {
                    long var33 = p0.i();
                    if (p0 == null) {
                        this.d(p1, p2, var31);
                        return;
                    } else {
                        this.l(p1, p2, var31);
                        return;
                        t var35 = new t("tmp file not exists");
                        throw var35;
                        continue;
                        return;
                        continue;
                        continue;
                        continue;
                    }
                }
            }
        }
        if (var4 != null) {
            p1.Q(var4);
        }
        throw var5;
    }

    public i u() {
        return this.a;
    }

    public boolean u0(j p0) {
        ax.l6.i var1 = this.S();
        boolean var2 = ax.l6.i.z0(var1, p0);
        return var2;
    }

    public long v() {
        long var1 = this.a.q();
        return var1;
    }

    public void v0(j p0, k0 p1, String p2, long p3, Long p4, a0 p5, boolean p6, c p7, ax.c7.i p8) {
        boolean var1 = p0.h();
        if (var1) {
            boolean var2 = this.o0();
            if (var2) {
            } else {
                j var3 = e0.E(this, p0);
                continue;
            }
        }
        if (1 != 0) {
            this.s0(p0, p1, p2, p3, r17, p4, p5, p6, p7, p8);
            return;
            continue;
        }
        this.K(null, p1, p2, p3, r6, p4, p5, p6, p7, p8);
        if (1 != 0) {
            String var8 = 0.v();
            j var9 = this.A(var8);
            boolean var10 = var9.h();
            if (var10) {
                this.l(this, p0, var9);
                return;
            }
            t var11 = new t("tmp file not exists");
            throw var11;
        }
        return;
        if (var3 != null) {
            this.Q(var3);
        }
        throw var4;
    }

    public String w() {
        String var1 = this.a.r();
        return var1;
    }

    public k0 x(j p0) {
        k0 var1 = this.a.s(p0);
        return var1;
    }

    public int y() {
        int var1 = this.a.t();
        return var1;
    }

    public String z() {
        StringBuilder var1 = new StringBuilder();
        var1.append(this.i);
        var1.append(":");
        var1.append(this.j);
        var1.append(":");
        var1.append(this.k);
        var1.append(":");
        var1.append(this.l);
        var1.append(" - ");
        var1.append(this.e);
        var1.append(":");
        var1.append(this.f);
        var1.append(":");
        var1.append(this.g);
        var1.append(":");
        var1.append(this.h);
        String var2 = var1.toString();
        return var2;
    }
}
