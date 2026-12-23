// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k9.h (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k9;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.Typeface;
import java.util.HashSet;
import java.util.List;
import java.util.Stack;

class h {

    private static HashSet i;
    private Canvas a;
    private float b;
    private g c;
    private h$h d;
    private Stack e;
    private Stack f;
    private Stack g;
    private b$q h;

    public h(Canvas p0, float p1) {
        new Object();
        new Object().h = 0;
        new Object().a = p0;
        new Object().b = p1;
        return;
    }

    private boolean A() {
        if (this.d.a.J0 == null || this.d.a.J0 == 0) {
            // jump to target [offset 7]
        }
        boolean var4 = this.d.a.J0.booleanValue();
        return var4;
        return 1;
    }

    private void A0(g$n0 p0) {
        if ((p0 instanceof g$t) == null || (p0 instanceof g$t) == 0) {
            // jump to target [offset 3]
        }
        return;
        this.S0();
        this.u(p0);
        if ((p0 instanceof g$f0) == null || (p0 instanceof g$f0) == 0) {
            // jump to target [offset 9]
        }
        this.x0(p0);
        if ((p0 instanceof g$e1) == null || (p0 instanceof g$e1) == 0) {
            // jump to target [offset 9]
        }
        this.E0(p0);
        if ((p0 instanceof g$s0) == null || (p0 instanceof g$s0) == 0) {
            // jump to target [offset 9]
        }
        this.B0(p0);
        if ((p0 instanceof g$m) == null || (p0 instanceof g$m) == 0) {
            // jump to target [offset 8]
        }
        this.q0(p0);
        if ((p0 instanceof g$o) == null || (p0 instanceof g$o) == 0) {
            // jump to target [offset 8]
        }
        this.r0(p0);
        if ((p0 instanceof g$v) == null || (p0 instanceof g$v) == 0) {
            // jump to target [offset 8]
        }
        this.t0(p0);
        if ((p0 instanceof g$b0) == null || (p0 instanceof g$b0) == 0) {
            // jump to target [offset 8]
        }
        this.w0(p0);
        if ((p0 instanceof g$d) == null || (p0 instanceof g$d) == 0) {
            // jump to target [offset 8]
        }
        this.o0(p0);
        if ((p0 instanceof g$i) == null || (p0 instanceof g$i) == 0) {
            // jump to target [offset 8]
        }
        this.p0(p0);
        if ((p0 instanceof g$q) == null || (p0 instanceof g$q) == 0) {
            // jump to target [offset 8]
        }
        this.s0(p0);
        if ((p0 instanceof g$a0) == null || (p0 instanceof g$a0) == 0) {
            // jump to target [offset 8]
        }
        this.v0(p0);
        if ((p0 instanceof g$z) == null || (p0 instanceof g$z) == 0) {
            // jump to target [offset 8]
        }
        this.u0(p0);
        if ((p0 instanceof g$w0) == null || (p0 instanceof g$w0) == 0) {
            // jump to target [offset 7]
        }
        this.D0(p0);
        this.R0();
        return;
    }

    private void B(g$k0 p0, Path p1) {
        if ((this.d.a.X instanceof g$u) == null || (this.d.a.X instanceof g$u) == 0) {
            // jump to target [offset 22]
        }
        g$n0 var4 = this.c.r(this.d.a.X.q);
        if ((var4 instanceof g$y) == null || (var4 instanceof g$y) == 0) {
            // jump to target [offset 8]
        }
        this.L(p0, p1, var4);
        return;
        this.a.drawPath(p1, this.d.d);
        return;
    }

    private void B0(g$s0 p0) {
        h.y("Switch render", new Object[0]);
        this.W0(this.d, p0);
        boolean var3 = this.A();
        if (var3 != null && var3 != 0) {
            // jump to target [offset 3]
        }
        return;
        if (p0.o == null || p0.o == 0) {
            // jump to target [offset 7]
        }
        this.a.concat(p0.o);
        this.p(p0);
        boolean var13 = this.m0();
        this.K0(p0);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 5]
        }
        this.j0(p0);
        this.U0(p0);
        return;
    }

    private void C(Path p0) {
        if (this.d.a.U0 != g$e0$i.X) {
            // jump to target [offset 73]
        }
        Matrix var4 = this.a.getMatrix();
        new Path();
        p0.transform(var4, new Path());
        new Matrix();
        this.a.setMatrix(new Matrix());
        Shader var9 = this.d.e.getShader();
        new Matrix();
        if (var9 == null || var9 == 0) {
            // jump to target [offset 16]
        }
        boolean var14 = var9.getLocalMatrix(new Matrix());
        new Matrix(new Matrix());
        boolean var16 = new Matrix(new Matrix()).postConcat(var4);
        var9.setLocalMatrix(new Matrix(new Matrix()));
        this.a.drawPath(new Path(), this.d.e);
        this.a.setMatrix(var4);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 5]
        }
        var9.setLocalMatrix(new Matrix());
        return;
        this.a.drawPath(var9, var4.e);
        return;
    }

    private void C0(g$t0 p0, g$b p1) {
        h.y("Symbol render", new Object[0]);
        if (p1.c == null || p1.c == 0) {
            // jump to target [offset 101]
        }
        if (p1.d != null && p1.d != 0) {
            // jump to target [offset 3]
        }
        if (p0.o == null || p0.o == 0) {
            // jump to target [offset 3]
        }
        this.W0(this.d, p0);
        this.d.f = p1;
        boolean var13 = this.d.a.E0.booleanValue();
        if (var13 != null && var13 != 0) {
            // jump to target [offset 17]
        }
        this.O0(this.d.f.a, this.d.f.b, this.d.f.c, this.d.f.d);
        if (p0.p == null || p0.p == 0) {
            // jump to target [offset 20]
        }
        Matrix var21 = this.o(this.d.f, p0.p, e.e);
        this.a.concat(var21);
        this.d.g = p0.p;
        this.a.translate(this.d.f.a, this.d.f.b);
        boolean var25 = this.m0();
        this.F0(p0, 1);
        if (var25 == null || var25 == 0) {
            // jump to target [offset 5]
        }
        this.j0(p0);
        this.U0(p0);
        return;
    }

    private float D(float p0, float p1, float p2, float p3) {
        return p1;
    }

    private void D0(g$w0 p0) {
        h.y("Text render", new Object[0]);
        this.W0(this.d, p0);
        boolean var3 = this.A();
        if (var3 != null && var3 != 0) {
            // jump to target [offset 4]
        }
        if (p0.s == null || p0.s == 0) {
            // jump to target [offset 7]
        }
        this.a.concat(p0.s);
        if (p0.o == null || p0.o == 0) {
            // jump to target [offset 22]
        }
        int var14 = p0.o.size();
        if (var14 != null && var14 != 0) {
            // jump to target [offset 3]
        }
        Object var18 = p0.o.get(0);
        float var19 = var18.e(this);
        if (p0.p == null || p0.p == 0) {
            // jump to target [offset 22]
        }
        int var23 = p0.p.size();
        if (var23 != null && var23 != 0) {
            // jump to target [offset 3]
        }
        Object var27 = p0.p.get(0);
        float var28 = var27.f(this);
        if (p0.q == null || p0.q == 0) {
            // jump to target [offset 22]
        }
        int var32 = p0.q.size();
        if (var32 != null && var32 != 0) {
            // jump to target [offset 3]
        }
        Object var36 = p0.q.get(0);
        float var37 = var36.e(this);
        if (p0.r == null || p0.r == 0) {
            // jump to target [offset 21]
        }
        int var41 = p0.r.size();
        if (var41 != null && var41 != 0) {
            // jump to target [offset 3]
        }
        Object var45 = p0.r.get(0);
        float var46 = var45.f(this);
        g$e0$f var47 = this.O();
        if (var47 == g$e0$f.q) {
            // jump to target [offset 14]
        }
        float var51 = this.n(p0);
        if (var47 != g$e0$f.X) {
            // jump to target [offset 5]
        }
        if (p0.h != null && p0.h != 0) {
            // jump to target [offset 33]
        }
        new h$i(this, 0, 0);
        this.E(p0, new h$i(this, 0, 0));
        float var60 = new h$i(this, 0, 0).d.width();
        float var61 = new h$i(this, 0, 0).d.height();
        new g$b(new h$i(this, 0, 0).d.left, new h$i(this, 0, 0).d.top, var60, var61);
        p0.h = new g$b(new h$i(this, 0, 0).d.left, new h$i(this, 0, 0).d.top, var60, var61);
        this.U0(p0);
        this.r(p0);
        this.p(p0);
        boolean var67 = this.m0();
        new h$f(this, 0, 0);
        this.E(p0, new h$f(this, 0, 0));
        if (var67 == null || var67 == 0) {
            // jump to target [offset 5]
        }
        this.j0(p0);
        return;
    }

    private void E(g$y0 p0, h$j p1) {
        boolean var1 = this.A();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        Iterator var5 = p0.i.iterator();
        boolean var6 = var5.hasNext();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 34]
        }
        Object var10 = var5.next();
        if ((var10 instanceof g$c1) == null || (var10 instanceof g$c1) == 0) {
            // jump to target [offset 19]
        }
        boolean var14 = var5.hasNext();
        String var15 = this.T0(var10.c, 1, var14);
        p1.b(var15);
        this.l0(var10.c, p1);
        return;
    }

    private void E0(g$e1 p0) {
        h.y("Use render", new Object[0]);
        if (p0.s == null || p0.s == 0) {
            // jump to target [offset 8]
        }
        boolean var5 = p0.s.h();
        if (var5 != null && var5 != 0) {
            // jump to target [offset 24]
        }
        if (p0.t == null || p0.t == 0) {
            // jump to target [offset 9]
        }
        boolean var12 = p0.t.h();
        if (var12 == null || var12 == 0) {
            // jump to target [offset 3]
        }
        this.W0(this.d, p0);
        boolean var17 = this.A();
        if (var17 != null && var17 != 0) {
            // jump to target [offset 3]
        }
        return;
        g$n0 var22 = p0.a.r(p0.p);
        if (var22 != null && var22 != 0) {
            // jump to target [offset 15]
        }
        array[idx] = p0.p;
        h.F("Use reference '%s' not found", new Object[1]);
        return;
        if ("Use reference '%s' not found".o == null || "Use reference '%s' not found".o == 0) {
            // jump to target [offset 7]
        }
        this.a.concat("Use reference '%s' not found".o);
        if ("Use reference '%s' not found".q == null || "Use reference '%s' not found".q == 0) {
            // jump to target [offset 7]
        }
        float var36 = "Use reference '%s' not found".q.e(this);
        if ("Use reference '%s' not found".r == null || "Use reference '%s' not found".r == 0) {
            // jump to target [offset 6]
        }
        float var40 = "Use reference '%s' not found".r.f(this);
        this.a.translate(0, var40);
        this.p("Use reference '%s' not found");
        boolean var43 = this.m0();
        this.i0("Use reference '%s' not found");
        if ((new Object[1] instanceof g$f0) == null || (new Object[1] instanceof g$f0) == 0) {
            // jump to target [offset 22]
        }
        g$b var48 = this.f0(0, 0, "Use reference '%s' not found".s, "Use reference '%s' not found".t);
        this.S0();
        this.y0(new Object[1], var48);
        this.R0();
        if ((new Object[1] instanceof g$t0) == null || (new Object[1] instanceof g$t0) == 0) {
            // jump to target [offset 44]
        }
        if ("Use reference '%s' not found".s == null || "Use reference '%s' not found".s == 0) {
            // jump to target [offset 3]
        }
        new g$p(1120403456, g$d1.r0);
        if ("Use reference '%s' not found".t == null || "Use reference '%s' not found".t == 0) {
            // jump to target [offset 3]
        }
        new g$p(1120403456, g$d1.r0);
        g$b var63 = this.f0(0, 0, new g$p(1120403456, g$d1.r0), new g$p(1120403456, g$d1.r0));
        this.S0();
        this.C0(new Object[1], var63);
        this.R0();
        this.A0(new Object[1]);
        this.h0();
        if (var43 == null || var43 == 0) {
            // jump to target [offset 5]
        }
        this.j0("Use reference '%s' not found");
        this.U0("Use reference '%s' not found");
        return;
    }

    private static void F(String p0, Object[] p1) {
        String var1 = String.format(p0, p1);
        int var2 = Log.e("SVGAndroidRenderer", var1);
        return;
    }

    private void F0(g$j0 p0, boolean p1) {
        if (p1 == null || p1 == 0) {
            // jump to target [offset 5]
        }
        this.i0(p0);
        List var5 = p0.b();
        Iterator var6 = var5.iterator();
        boolean var7 = var6.hasNext();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 12]
        }
        Object var11 = var6.next();
        this.A0(var11);
        if (p1 == null || p1 == 0) {
            // jump to target [offset 5]
        }
        this.h0();
        return;
    }

    private void G(g$y0 p0, StringBuilder p1) {
        Iterator var1 = p0.i.iterator();
        boolean var2 = var1.hasNext();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 40]
        }
        Object var6 = var1.next();
        if ((var6 instanceof g$y0) == null || (var6 instanceof g$y0) == 0) {
            // jump to target [offset 8]
        }
        this.G(var6, p1);
        if ((var6 instanceof g$c1) == null || (var6 instanceof g$c1) == 0) {
            // jump to target [offset 18]
        }
        boolean var14 = var1.hasNext();
        String var15 = this.T0(var6.c, 1, var14);
        StringBuilder var16 = p1.append(var15);
        return;
    }

    private void H(g$j p0, String p1) {
        g$n0 var1 = p0.a.r(p1);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 12]
        }
        array[idx] = p1;
        h.Z0("Gradient reference '%s' not found", new Object[1]);
        return;
        if ((var1 instanceof g$j) != null && (var1 instanceof g$j) != 0) {
            // jump to target [offset 10]
        }
        h.F("Gradient href attributes must point to other gradient elements", new Object[0]);
        return;
        if (var1 != "Gradient href attributes must point to other gradient elements") {
            // jump to target [offset 12]
        }
        array[idx] = new Object[0];
        h.F("Circular reference in gradient href attribute '%s'", new Object[1]);
        return;
        if (new Object[1].i != null && new Object[1].i != 0) {
            // jump to target [offset 6]
        }
        new Object[1].i = var1.i;
        if (new Object[1].j != null && new Object[1].j != 0) {
            // jump to target [offset 6]
        }
        new Object[1].j = var1.j;
        if (new Object[1].k != null && new Object[1].k != 0) {
            // jump to target [offset 6]
        }
        new Object[1].k = var1.k;
        boolean var31 = new Object[1].h.isEmpty();
        if (var31 == null || var31 == 0) {
            // jump to target [offset 6]
        }
        new Object[1].h = var1.h;
        if ((new Object[1] instanceof g$m0) == null || (new Object[1] instanceof g$m0) == 0) {
            // jump to target [offset 13]
        }
        this.I(new Object[1], var1);
        this.J(new Object[1], var1);
        if (var1.l == null || var1.l == 0) {
            // jump to target [offset 5]
        }
        this.H(new Object[1], var1.l);
        return;
    }

    private void H0(g$r p0, h$c p1) {
        this.S0();
        if (p0.v == null || p0.v == 0) {
            // jump to target [offset 45]
        }
        float var5 = p0.v.floatValue();
        boolean var6 = Float.isNaN(var5);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 28]
        }
        if (r2 != null && r2 != 0) {
            // jump to target [offset 8]
        }
        if (p1.d == null || p1.d == 0) {
            // jump to target [offset 23]
        }
        double var16 = Math.atan2(p1.d, r3, r4, r5);
        double var17 = Math.toDegrees(var16, r3);
        float var18 = p0.v.floatValue();
        if (p0.q == null || p0.q == 0) {
            // jump to target [offset 5]
        }
        float var22 = this.d.a.p0.b(this.b);
        h$h var23 = this.M(p0);
        this.d = var23;
        new Matrix();
        boolean var26 = new Matrix().preTranslate(p1.a, p1.b);
        boolean var27 = new Matrix().preRotate(0);
        boolean var28 = new Matrix().preScale(var22, var22);
        if (p0.r == null || p0.r == 0) {
            // jump to target [offset 7]
        }
        float var32 = p0.r.e(this);
        if (p0.s == null || p0.s == 0) {
            // jump to target [offset 7]
        }
        float var36 = p0.s.f(this);
        if (p0.t == null || p0.t == 0) {
            // jump to target [offset 7]
        }
        float var40 = p0.t.e(this);
        if (p0.u == null || p0.u == 0) {
            // jump to target [offset 6]
        }
        float var44 = p0.u.f(this);
        if (p0.p == null || p0.p == 0) {
            // jump to target [offset 162]
        }
        if (p0.o == null || p0.o == 0) {
            // jump to target [offset 3]
        }
        boolean var51 = e.e.equals(e.d);
        if (var51 != null && var51 != 0) {
            // jump to target [offset 22]
        }
        e$b var55 = e.e.b();
        if (var55 != e$b.X) {
            // jump to target [offset 8]
        }
        float var59 = Math.max(p0.p.c, p0.p.d);
        float var60 = Math.min(var59, var59);
        boolean var61 = new Matrix().preTranslate(0, 0);
        this.a.concat(new Matrix());
        e$a var63 = e.e.a();
        int var64 = var63.ordinal();
        e$a var65 = e.e.a();
        int var66 = var65.ordinal();
        if (h$a.a[idx] == 2) {
            // jump to target [offset 23]
        }
        if (h$a.a[idx] == 3) {
            // jump to target [offset 16]
        }
        if (h$a.a[idx] == 5) {
            // jump to target [offset 17]
        }
        if (h$a.a[idx] == 6) {
            // jump to target [offset 10]
        }
        if (h$a.a[idx] == 7) {
            // jump to target [offset 11]
        }
        if (h$a.a[idx] == 8) {
            // jump to target [offset 3]
        }
        boolean var85 = this.d.a.E0.booleanValue();
        if (var85 != null && var85 != 0) {
            // jump to target [offset 5]
        }
        this.O0(0, 0, 1077936128, var44);
        new Matrix().reset();
        boolean var91 = new Matrix().preScale(var59, var59);
        this.a.concat(new Matrix());
        boolean var93 = new Matrix().preTranslate(this.a, 0);
        this.a.concat(new Matrix());
        boolean var95 = this.d.a.E0.booleanValue();
        if (var95 != null && var95 != 0) {
            // jump to target [offset 5]
        }
        this.O0(0, 0, 1077936128, var44);
        boolean var100 = this.m0();
        this.F0(p0, 0);
        if (var100 == null || var100 == 0) {
            // jump to target [offset 5]
        }
        this.j0(p0);
        this.R0();
        return;
    }

    private void I(g$m0 p0, g$m0 p1) {
        if (p0.m != null && p0.m != 0) {
            // jump to target [offset 6]
        }
        p0.m = p1.m;
        if (p0.n != null && p0.n != 0) {
            // jump to target [offset 6]
        }
        p0.n = p1.n;
        if (p0.o != null && p0.o != 0) {
            // jump to target [offset 6]
        }
        p0.o = p1.o;
        if (p0.p != null && p0.p != 0) {
            // jump to target [offset 6]
        }
        p0.p = p1.p;
        return;
    }

    private void I0(g$l p0) {
        if (this.d.a.G0 != null && this.d.a.G0 != 0) {
            // jump to target [offset 12]
        }
        if (this.d.a.H0 != null && this.d.a.H0 != 0) {
            // jump to target [offset 8]
        }
        if (this.d.a.I0 != null && this.d.a.I0 != 0) {
            // jump to target [offset 4]
        }
        if (this.d.a.G0 == null || this.d.a.G0 == 0) {
            // jump to target [offset 26]
        }
        g$n0 var13 = p0.a.r(this.d.a.G0);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 5]
        }
        array[idx] = this.d.a.G0;
        h.F("Marker reference '%s' not found", new Object[1]);
        if (this.d.a.H0 == null || this.d.a.H0 == 0) {
            // jump to target [offset 26]
        }
        g$n0 var22 = p0.a.r(this.d.a.H0);
        if (var22 == null || var22 == 0) {
            // jump to target [offset 5]
        }
        array[idx] = this.d.a.H0;
        h.F("Marker reference '%s' not found", new Object[1]);
        if (this.d.a.I0 == null || this.d.a.I0 == 0) {
            // jump to target [offset 26]
        }
        g$n0 var31 = p0.a.r(this.d.a.I0);
        if (var31 == null || var31 == 0) {
            // jump to target [offset 5]
        }
        array[idx] = this.d.a.I0;
        h.F("Marker reference '%s' not found", new Object[1]);
        if ((p0 instanceof g$v) == null || (p0 instanceof g$v) == 0) {
            // jump to target [offset 16]
        }
        new h$b(this, p0.o);
        List var41 = new h$b(this, p0.o).f();
        if ((var41 instanceof g$q) == null || (var41 instanceof g$q) == 0) {
            // jump to target [offset 9]
        }
        List var45 = this.k(var41);
        List var46 = this.l(var45);
        if (var46 != null && var46 != 0) {
            // jump to target [offset 3]
        }
        int var50 = var46.size();
        if (var50 != null && var50 != 0) {
            // jump to target [offset 3]
        }
        this.d.a.I0 = 0;
        this.d.a.H0 = 0;
        this.d.a.G0 = 0;
        if (0 == null || 0 == 0) {
            // jump to target [offset 11]
        }
        Object var60 = var46.get(0);
        this.H0(0, var60);
        if (0 == null || 0 == 0) {
            // jump to target [offset 49]
        }
        int var65 = var46.size();
        if (var65 <= 2) {
            // jump to target [offset 42]
        }
        Object var69 = var46.get(0);
        Object var70 = var46.get(1);
        if (1 >= this.d.a) {
            // jump to target [offset 25]
        }
        Object var74 = var46.get(1);
        if (var70.e == null || var70.e == 0) {
            // jump to target [offset 7]
        }
        h$c var78 = this.n0(var69, var70, var74);
        this.H0(0, var70);
        if (0 == null || 0 == 0) {
            // jump to target [offset 12]
        }
        Object var83 = var46.get(var50);
        this.H0(0, var83);
        return;
    }

    private void J(g$q0 p0, g$q0 p1) {
        if (p0.m != null && p0.m != 0) {
            // jump to target [offset 6]
        }
        p0.m = p1.m;
        if (p0.n != null && p0.n != 0) {
            // jump to target [offset 6]
        }
        p0.n = p1.n;
        if (p0.o != null && p0.o != 0) {
            // jump to target [offset 6]
        }
        p0.o = p1.o;
        if (p0.p != null && p0.p != 0) {
            // jump to target [offset 6]
        }
        p0.p = p1.p;
        if (p0.q != null && p0.q != 0) {
            // jump to target [offset 6]
        }
        p0.q = p1.q;
        return;
    }

    private void J0(g$s p0, g$k0 p1, g$b p2) {
        h.y("Mask render", new Object[0]);
        if (p0.o == null || p0.o == 0) {
            // jump to target [offset 31]
        }
        boolean var5 = p0.o.booleanValue();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 25]
        }
        if (p0.s == null || p0.s == 0) {
            // jump to target [offset 7]
        }
        float var12 = p0.s.e(this);
        if (p0.t == null || p0.t == 0) {
            // jump to target [offset 7]
        }
        float var16 = p0.t.f(this);
        if (p0.s == null || p0.s == 0) {
            // jump to target [offset 7]
        }
        float var20 = p0.s.d(this, 1065353216);
        if (p0.t == null || p0.t == 0) {
            // jump to target [offset 6]
        }
        float var24 = p0.t.d(this, 1065353216);
        if (1067030938 == null || 1067030938 == 0) {
            // jump to target [offset 78]
        }
        if (1067030938 != null && 1067030938 != 0) {
            // jump to target [offset 3]
        }
        this.S0();
        h$h var32 = this.M(p0);
        this.d = var32;
        Float var34 = Float.valueOf(1065353216);
        var32.a.v0 = var34;
        boolean var36 = this.m0();
        int var37 = this.a.save();
        if (p0.p == null || p0.p == 0) {
            // jump to target [offset 27]
        }
        boolean var41 = p0.p.booleanValue();
        if (var41 == null || var41 == 0) {
            // jump to target [offset 3]
        }
        this.a.translate(p2.a, p2.b);
        this.a.scale(p2.c, p2.d);
        this.F0(p0, 0);
        this.a.restore();
        if (var36 == null || var36 == 0) {
            // jump to target [offset 5]
        }
        this.k0(p1, p2);
        this.R0();
        return;
    }

    private void K(g$y p0, String p1) {
        g$n0 var1 = p0.a.r(p1);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 12]
        }
        array[idx] = p1;
        h.Z0("Pattern reference '%s' not found", new Object[1]);
        return;
        if ((var1 instanceof g$y) != null && (var1 instanceof g$y) != 0) {
            // jump to target [offset 10]
        }
        h.F("Pattern href attributes must point to other pattern elements", new Object[0]);
        return;
        if (var1 != "Pattern href attributes must point to other pattern elements") {
            // jump to target [offset 12]
        }
        array[idx] = new Object[0];
        h.F("Circular reference in pattern href attribute '%s'", new Object[1]);
        return;
        if (new Object[1].q != null && new Object[1].q != 0) {
            // jump to target [offset 6]
        }
        new Object[1].q = var1.q;
        if (new Object[1].r != null && new Object[1].r != 0) {
            // jump to target [offset 6]
        }
        new Object[1].r = var1.r;
        if (new Object[1].s != null && new Object[1].s != 0) {
            // jump to target [offset 6]
        }
        new Object[1].s = var1.s;
        if (new Object[1].t != null && new Object[1].t != 0) {
            // jump to target [offset 6]
        }
        new Object[1].t = var1.t;
        if (new Object[1].u != null && new Object[1].u != 0) {
            // jump to target [offset 6]
        }
        new Object[1].u = var1.u;
        if (new Object[1].v != null && new Object[1].v != 0) {
            // jump to target [offset 6]
        }
        new Object[1].v = var1.v;
        if (new Object[1].w != null && new Object[1].w != 0) {
            // jump to target [offset 6]
        }
        new Object[1].w = var1.w;
        boolean var47 = new Object[1].i.isEmpty();
        if (var47 == null || var47 == 0) {
            // jump to target [offset 6]
        }
        new Object[1].i = var1.i;
        if (new Object[1].p != null && new Object[1].p != 0) {
            // jump to target [offset 6]
        }
        new Object[1].p = var1.p;
        if (new Object[1].o != null && new Object[1].o != 0) {
            // jump to target [offset 6]
        }
        new Object[1].o = var1.o;
        if (var1.x == null || var1.x == 0) {
            // jump to target [offset 5]
        }
        this.K(new Object[1], var1.x);
        return;
    }

    private void K0(g$s0 p0) {
        Locale var1 = Locale.getDefault();
        String var2 = var1.getLanguage();
        i var3 = g.k();
        List var4 = p0.b();
        Iterator var5 = var4.iterator();
        boolean var6 = var5.hasNext();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 93]
        }
        Object var10 = var5.next();
        if ((var10 instanceof g$g0) != null && (var10 instanceof g$g0) != 0) {
            // jump to target [offset 3]
        }
        String var14 = var10.d();
        if (var14 == null || var14 == 0) {
            // jump to target [offset 3]
        }
        Set var18 = var10.a();
        if (var18 == null || var18 == 0) {
            // jump to target [offset 15]
        }
        boolean var22 = var18.isEmpty();
        if (var22 != null && var22 != 0) {
            // jump to target [offset -37]
        }
        boolean var26 = var18.contains(var2);
        if (var26 != null && var26 != 0) {
            // jump to target [offset 3]
        }
        Set var30 = var10.i();
        if (var30 == null || var30 == 0) {
            // jump to target [offset 24]
        }
        if (h.i != null && h.i != 0) {
            // jump to target [offset 5]
        }
        h.V();
        boolean var38 = var30.isEmpty();
        if (var38 != null && var38 != 0) {
            // jump to target [offset -63]
        }
        boolean var42 = h.i.containsAll(var30);
        if (var42 != null && var42 != 0) {
            // jump to target [offset 3]
        }
        Set var46 = var10.m();
        if (var46 == null || var46 == 0) {
            // jump to target [offset 6]
        }
        boolean var50 = var46.isEmpty();
        Set var51 = var10.n();
        if (var51 == null || var51 == 0) {
            // jump to target [offset 6]
        }
        boolean var55 = var51.isEmpty();
        this.A0(var10);
        return;
    }

    private void L(g$k0 p0, Path p1, g$y p2) {
        if (p2.q == null || p2.q == 0) {
            // jump to target [offset 10]
        }
        boolean var4 = p2.q.booleanValue();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 4]
        }
        if (p2.x == null || p2.x == 0) {
            // jump to target [offset 5]
        }
        this.K(p2, p2.x);
        if (0 == null || 0 == 0) {
            // jump to target [offset 41]
        }
        if (p2.t == null || p2.t == 0) {
            // jump to target [offset 7]
        }
        float var18 = p2.t.e(this);
        if (p2.u == null || p2.u == 0) {
            // jump to target [offset 7]
        }
        float var22 = p2.u.f(this);
        if (p2.v == null || p2.v == 0) {
            // jump to target [offset 7]
        }
        float var26 = p2.v.e(this);
        if (p2.w == null || p2.w == 0) {
            // jump to target [offset 7]
        }
        float var30 = p2.w.f(this);
        if (0 == null || 0 == 0) {
            // jump to target [offset 7]
        }
        float var34 = 0.d(this, 1065353216);
        if (p2.u == null || p2.u == 0) {
            // jump to target [offset 7]
        }
        float var38 = p2.u.d(this, 1065353216);
        if (p2.v == null || p2.v == 0) {
            // jump to target [offset 7]
        }
        float var42 = p2.v.d(this, 1065353216);
        if (p2.w == null || p2.w == 0) {
            // jump to target [offset 7]
        }
        float var46 = p2.w.d(this, 1065353216);
        if (p0.h.d == null || p0.h.d == 0) {
            // jump to target [offset 393]
        }
        if (p0.h.d != null && p0.h.d != 0) {
            // jump to target [offset 4]
        }
        if (p2.o == null || p2.o == 0) {
            // jump to target [offset 3]
        }
        this.S0();
        boolean var57 = this.a.clipPath(p1);
        new h$h(this);
        g$e0 var59 = g$e0.a();
        this.V0(new h$h(this), var59);
        new h$h(this).a.E0 = Boolean.FALSE;
        h$h var62 = this.N(p2, new h$h(this));
        this.d = var62;
        if (p2.s == null || p2.s == 0) {
            // jump to target [offset 157]
        }
        this.a.concat(p2.s);
        new Matrix();
        boolean var69 = p2.s.invert(new Matrix());
        if (var69 == null || var69 == 0) {
            // jump to target [offset 139]
        }
        float var73 = p0.h.b();
        float var74 = p0.h.b();
        float var75 = p0.h.c();
        float var76 = p0.h.c();
        array[idx] = p0.h.a;
        array[idx] = p0.h.b;
        array[idx] = var73;
        array[idx] = p0.h.b;
        array[idx] = var74;
        array[idx] = var75;
        array[idx] = p0.h.a;
        array[idx] = var76;
        new Matrix().mapPoints(new float[8]);
        new RectF(new float[8][idx], new float[8][idx], new float[8][idx], new float[8][idx]);
        if (2 > 6) {
            // jump to target [offset 43]
        }
        if (new RectF(new float[8][idx], new float[8][idx], new float[8][idx], new float[8][idx]).left >= 0) {
            // jump to target [offset 4]
        }
        new RectF(new float[8][idx], new float[8][idx], new float[8][idx], new float[8][idx]).left = new float[8][idx];
        if (new RectF(new float[8][idx], new float[8][idx], new float[8][idx], new float[8][idx]).right <= 0) {
            // jump to target [offset 4]
        }
        new RectF(new float[8][idx], new float[8][idx], new float[8][idx], new float[8][idx]).right = new float[8][idx];
        if (new RectF(new float[8][idx], new float[8][idx], new float[8][idx], new float[8][idx]).top >= 0) {
            // jump to target [offset 4]
        }
        new RectF(new float[8][idx], new float[8][idx], new float[8][idx], new float[8][idx]).top = new float[8][idx];
        if (new RectF(new float[8][idx], new float[8][idx], new float[8][idx], new float[8][idx]).bottom <= 0) {
            // jump to target [offset 4]
        }
        new RectF(new float[8][idx], new float[8][idx], new float[8][idx], new float[8][idx]).bottom = new float[8][idx];
        new g$b(new RectF(new float[8][idx], new float[8][idx], new float[8][idx], new float[8][idx]).left, new RectF(new float[8][idx], new float[8][idx], new float[8][idx], new float[8][idx]).top, new RectF(new float[8][idx], new float[8][idx], new float[8][idx], new float[8][idx]).right, new RectF(new float[8][idx], new float[8][idx], new float[8][idx], new float[8][idx]).bottom);
        double var107 = Math.floor(new g$b(new RectF(new float[8][idx], new float[8][idx], new float[8][idx], new float[8][idx]).left, new RectF(new float[8][idx], new float[8][idx], new float[8][idx], new float[8][idx]).top, new RectF(new float[8][idx], new float[8][idx], new float[8][idx], new float[8][idx]).right, new RectF(new float[8][idx], new float[8][idx], new float[8][idx], new float[8][idx]).bottom).a, new RectF(new float[8][idx], new float[8][idx], new float[8][idx], new float[8][idx]).top);
        double var108 = Math.floor(new g$b(new RectF(new float[8][idx], new float[8][idx], new float[8][idx], new float[8][idx]).left, new RectF(new float[8][idx], new float[8][idx], new float[8][idx], new float[8][idx]).top, new RectF(new float[8][idx], new float[8][idx], new float[8][idx], new float[8][idx]).right, new RectF(new float[8][idx], new float[8][idx], new float[8][idx], new float[8][idx]).bottom).b, new RectF(new float[8][idx], new float[8][idx], new float[8][idx], new float[8][idx]).bottom);
        float var109 = new g$b(new RectF(new float[8][idx], new float[8][idx], new float[8][idx], new float[8][idx]).left, new RectF(new float[8][idx], new float[8][idx], new float[8][idx], new float[8][idx]).top, new RectF(new float[8][idx], new float[8][idx], new float[8][idx], new float[8][idx]).right, new RectF(new float[8][idx], new float[8][idx], new float[8][idx], new float[8][idx]).bottom).b();
        float var110 = new g$b(new RectF(new float[8][idx], new float[8][idx], new float[8][idx], new float[8][idx]).left, new RectF(new float[8][idx], new float[8][idx], new float[8][idx], new float[8][idx]).top, new RectF(new float[8][idx], new float[8][idx], new float[8][idx], new float[8][idx]).right, new RectF(new float[8][idx], new float[8][idx], new float[8][idx], new float[8][idx]).bottom).c();
        new g$b(0, 0, 0, 0);
        boolean var112 = this.m0();
        if (new Matrix() >= 0) {
            // jump to target [offset 121]
        }
        if (2 >= 0) {
            // jump to target [offset 112]
        }
        new g$b(0, 0, 0, 0).a = var107;
        new g$b(0, 0, 0, 0).b = var108;
        // ... (61 additional opcodes)
    }

    private void L0(g$z0 p0) {
        h.y("TextPath render", new Object[0]);
        this.W0(this.d, p0);
        boolean var3 = this.A();
        if (var3 != null && var3 != 0) {
            // jump to target [offset 4]
        }
        boolean var7 = this.Y0();
        if (var7 != null && var7 != 0) {
            // jump to target [offset 3]
        }
        g$n0 var11 = p0.a.r(p0.o);
        if (var11 != null && var11 != 0) {
            // jump to target [offset 15]
        }
        array[idx] = p0.o;
        h.F("TextPath reference '%s' not found", new Object[1]);
        return;
        new h$d(this, new Object[1].o);
        Path var19 = new h$d(this, new Object[1].o).f();
        if (new Object[1].n == null || new Object[1].n == 0) {
            // jump to target [offset 5]
        }
        var19.transform(new Object[1].n);
        new PathMeasure(var19, 0);
        if ("TextPath reference '%s' not found".p == null || "TextPath reference '%s' not found".p == 0) {
            // jump to target [offset 11]
        }
        float var28 = new PathMeasure(var19, 0).getLength();
        float var29 = "TextPath reference '%s' not found".p.d(this, var28);
        g$e0$f var30 = this.O();
        if (var30 == g$e0$f.q) {
            // jump to target [offset 14]
        }
        float var34 = this.n("TextPath reference '%s' not found");
        if (var30 != g$e0$f.X) {
            // jump to target [offset 5]
        }
        g$b1 var38 = "TextPath reference '%s' not found".f();
        this.r(var38);
        boolean var40 = this.m0();
        new h$e(this, var19, 0, 0);
        this.E("TextPath reference '%s' not found", new h$e(this, var19, 0, 0));
        if (var40 == null || var40 == 0) {
            // jump to target [offset 5]
        }
        this.j0("TextPath reference '%s' not found");
        return;
    }

    private h$h M(g$n0 p0) {
        new h$h(this);
        g$e0 var2 = g$e0.a();
        this.V0(new h$h(this), var2);
        h$h var4 = this.N(p0, new h$h(this));
        return var4;
    }

    private boolean M0() {
        float var1 = this.d.a.v0.floatValue();
        if (var1 < 0) {
            // jump to target [offset 13]
        }
        if (this.d.a.P0 == null || this.d.a.P0 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    private h$h N(g$n0 p0, h$h p1) {
        new ArrayList();
        if ((p0 instanceof g$l0) == null || (p0 instanceof g$l0) == 0) {
            // jump to target [offset 8]
        }
        new ArrayList().add(0, p0);
        if (p0.b != null && p0.b != 0) {
            // jump to target [offset 31]
        }
        int var9 = new ArrayList().size();
        if (0 >= var9) {
            // jump to target [offset 14]
        }
        Object var13 = new ArrayList().get(0);
        this.W0(p1, var13);
        p1.g = this.d.g;
        p1.f = this.d.f;
        return p1;
    }

    private void N0() {
        new h$h(this);
        this.d = new h$h(this);
        new Stack();
        this.e = new Stack();
        g$e0 var5 = g$e0.a();
        this.V0(this.d, var5);
        this.d.f = 0;
        this.d.h = 0;
        new h$h(this, this.d);
        Object var10 = this.e.push(new h$h(this, this.d));
        new Stack();
        this.g = new Stack();
        new Stack();
        this.f = new Stack();
        return;
    }

    private g$e0$f O() {
        if (this.d.a.C0 == g$e0$h.q) {
            // jump to target [offset 16]
        }
        if (this.d.a.D0 != g$e0$f.X) {
            // jump to target [offset 3]
        }
        if (this.d.a.D0 != g$e0$f.q) {
            // jump to target [offset 4]
        }
        return g$e0$f.Y;
        return g$e0$f.Y.D0;
    }

    private void O0(float p0, float p1, float p2, float p3) {
        if (this.d.a.F0 == null || this.d.a.F0 == 0) {
            // jump to target [offset 48]
        }
        float var4 = this.d.a.F0.d.e(this);
        float var5 = this.d.a.F0.a.f(this);
        float var6 = this.d.a.F0.b.e(this);
        float var7 = this.d.a.F0.c.f(this);
        boolean var8 = this.a.clipRect(p0, p1, p2, p3);
        return;
    }

    private Path$FillType P() {
        if (this.d.a.O0 == null || this.d.a.O0 == 0) {
            // jump to target [offset 9]
        }
        if (this.d.a.O0 != g$e0$a.X) {
            // jump to target [offset 5]
        }
        return Path$FillType.EVEN_ODD;
        return Path$FillType.WINDING;
    }

    private void P0(h$h p0, boolean p1, g$o0 p2) {
        if (p1 == null || p1 == 0) {
            // jump to target [offset 5]
        }
        float var4 = p0.a.Z.o0.floatValue();
        if ((p2 instanceof g$f) == null || (p2 instanceof g$f) == 0) {
            // jump to target [offset 7]
        }
        if ((p2.q instanceof g$g) == null || (p2.q instanceof g$g) == 0) {
            // jump to target [offset 25]
        }
        int var11 = h.x(p0.a.w0.q, var4);
        if (p1 == null || p1 == 0) {
            // jump to target [offset 8]
        }
        p0.d.setColor(var11);
        return;
        p0.d.e.setColor(var11);
        return;
    }

    private void Q0(boolean p0, g$c0 p1) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 61]
        }
        boolean var4 = this.W(p1.e, 2147483648L, r7);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 17]
        }
        this.d.a.X = p1.e.Q0;
        if (p1.e.Q0 == null || p1.e.Q0 == 0) {
            // jump to target [offset 3]
        }
        this.d.b = 1;
        boolean var13 = this.W(p1.e, 4294967296L, r3);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 12]
        }
        this.d.a.Z = p1.e.R0;
        boolean var18 = this.W(p1.e, 6442450944L, r1);
        if (var18 == null || var18 == 0) {
            // jump to target [offset 70]
        }
        this.P0(this.d, p0, this.d.a.X);
        return;
        boolean var24 = this.W(this.d.e, this.d, this.d.a);
        if (var24 == null || var24 == 0) {
            // jump to target [offset 17]
        }
        this.d.a.n0 = this.d.e.Q0;
        if (this.d.e.Q0 == null || this.d.e.Q0 == 0) {
            // jump to target [offset 3]
        }
        this.d.c = 1;
        boolean var33 = this.W(this.d.e, this.d.a, p1.e.R0);
        if (var33 == null || var33 == 0) {
            // jump to target [offset 12]
        }
        this.d.a.o0 = this.d.e.R0;
        boolean var38 = this.W(this.d.e, this.d.a.X, r1);
        if (var38 == null || var38 == 0) {
            // jump to target [offset 11]
        }
        this.P0(this.d, p0, this.d.a.n0);
        return;
    }

    private void R0() {
        this.a.restore();
        Object var2 = this.e.pop();
        this.d = var2;
        return;
    }

    private void S0() {
        int var1 = this.a.save();
        Object var2 = this.e.push(this.d);
        new h$h(this, this.d);
        this.d = new h$h(this, this.d);
        return;
    }

    private String T0(String p0, boolean p1, boolean p2) {
        if (this.d.h == null || this.d.h == 0) {
            // jump to target [offset 9]
        }
        String var4 = p0.replaceAll("[\\n\\t]", " ");
        return var4;
        String var6 = var4.replaceAll("\\n", "");
        String var7 = var6.replaceAll("\\t", " ");
        if ("[\\n\\t]" == null || "[\\n\\t]" == 0) {
            // jump to target [offset 8]
        }
        String var11 = var7.replaceAll("^\\s+", "");
        if (p2 == null || p2 == 0) {
            // jump to target [offset 8]
        }
        String var15 = var11.replaceAll("\\s+$", "");
        String var16 = var15.replaceAll("\\s{2,}", " ");
        return var16;
    }

    private Path$FillType U() {
        if (this.d.a.Y == null || this.d.a.Y == 0) {
            // jump to target [offset 9]
        }
        if (this.d.a.Y != g$e0$a.X) {
            // jump to target [offset 5]
        }
        return Path$FillType.EVEN_ODD;
        return Path$FillType.WINDING;
    }

    private void U0(g$k0 p0) {
        if (p0.b != null && p0.b != 0) {
            // jump to target [offset 4]
        }
        if (p0.h != null && p0.h != 0) {
            // jump to target [offset 4]
        }
        new Matrix();
        Object var8 = this.g.peek();
        boolean var9 = var8.invert(new Matrix());
        if (var9 == null || var9 == 0) {
            // jump to target [offset 166]
        }
        float var13 = p0.h.b();
        float var14 = p0.h.b();
        float var15 = p0.h.c();
        float var16 = p0.h.c();
        array[idx] = p0.h.a;
        array[idx] = p0.h.b;
        array[idx] = var13;
        array[idx] = p0.h.b;
        array[idx] = var14;
        array[idx] = var15;
        array[idx] = p0.h.a;
        array[idx] = var16;
        Matrix var25 = this.a.getMatrix();
        boolean var26 = new Matrix().preConcat(var25);
        new Matrix().mapPoints(new float[8]);
        new RectF(new float[8][idx], new float[8][idx], new float[8][idx], new float[8][idx]);
        if (2 > 6) {
            // jump to target [offset 43]
        }
        if (new RectF(new float[8][idx], new float[8][idx], new float[8][idx], new float[8][idx]).left >= 0) {
            // jump to target [offset 4]
        }
        new RectF(new float[8][idx], new float[8][idx], new float[8][idx], new float[8][idx]).left = new float[8][idx];
        if (new RectF(new float[8][idx], new float[8][idx], new float[8][idx], new float[8][idx]).right <= 0) {
            // jump to target [offset 4]
        }
        new RectF(new float[8][idx], new float[8][idx], new float[8][idx], new float[8][idx]).right = new float[8][idx];
        if (new RectF(new float[8][idx], new float[8][idx], new float[8][idx], new float[8][idx]).top >= 0) {
            // jump to target [offset 4]
        }
        new RectF(new float[8][idx], new float[8][idx], new float[8][idx], new float[8][idx]).top = new float[8][idx];
        if (new RectF(new float[8][idx], new float[8][idx], new float[8][idx], new float[8][idx]).bottom <= 0) {
            // jump to target [offset 4]
        }
        new RectF(new float[8][idx], new float[8][idx], new float[8][idx], new float[8][idx]).bottom = new float[8][idx];
        Object var48 = this.f.peek();
        if (var48.h != null && var48.h != 0) {
            // jump to target [offset 15]
        }
        g$b var52 = g$b.a(new RectF(new float[8][idx], new float[8][idx], new float[8][idx], new float[8][idx]).left, new RectF(new float[8][idx], new float[8][idx], new float[8][idx], new float[8][idx]).top, new RectF(new float[8][idx], new float[8][idx], new float[8][idx], new float[8][idx]).right, new RectF(new float[8][idx], new float[8][idx], new float[8][idx], new float[8][idx]).bottom);
        var48.h = var52;
        return;
        g$b var55 = g$b.a(new RectF(new float[8][idx], new float[8][idx], new float[8][idx], new float[8][idx]).left, var52.top, var52.right, var52.bottom);
        new RectF(new float[8][idx], new float[8][idx], new float[8][idx], new float[8][idx]).top.e(var55);
        return;
    }

    private static void V() {
        new HashSet();
        h.i = new HashSet();
        boolean var3 = new HashSet().add("Structure");
        boolean var4 = h.i.add("BasicStructure");
        boolean var5 = h.i.add("ConditionalProcessing");
        boolean var6 = h.i.add("Image");
        boolean var7 = h.i.add("Style");
        boolean var8 = h.i.add("ViewportAttribute");
        boolean var9 = h.i.add("Shape");
        boolean var10 = h.i.add("BasicText");
        boolean var11 = h.i.add("PaintAttribute");
        boolean var12 = h.i.add("BasicPaintAttribute");
        boolean var13 = h.i.add("OpacityAttribute");
        boolean var14 = h.i.add("BasicGraphicsAttribute");
        boolean var15 = h.i.add("Marker");
        boolean var16 = h.i.add("Gradient");
        boolean var17 = h.i.add("Pattern");
        boolean var18 = h.i.add("Clip");
        boolean var19 = h.i.add("BasicClip");
        boolean var20 = h.i.add("Mask");
        boolean var21 = h.i.add("View");
        return;
        throw h.i;
    }

    private void V0(h$h p0, g$e0 p1) {
        boolean var1 = this.W(p1, 4096L, r1);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 8]
        }
        p0.a.w0 = p1.w0;
        boolean var6 = this.W(p1, 2048L, p1.w0);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 8]
        }
        p0.a.v0 = p1.v0;
        boolean var11 = this.W(p1, 1L, p1.v0);
        if (var11 == null || var11 == 0) {
            // jump to target [offset 21]
        }
        p0.a.X = p1.X;
        if (p1.X == null || p1.X == 0) {
            // jump to target [offset 8]
        }
        if (p1.X == g$f.Y) {
            // jump to target [offset 4]
        }
        p0.b = 0;
        boolean var23 = this.W(p1, 4L, r4);
        if (var23 == null || var23 == 0) {
            // jump to target [offset 8]
        }
        p0.a.Z = p1.Z;
        boolean var28 = this.W(p1, 6149L, r4);
        if (var28 == null || var28 == 0) {
            // jump to target [offset 9]
        }
        this.P0(p0, 1, p0.a.X);
        boolean var33 = this.W(p1, 2L, r4);
        if (var33 == null || var33 == 0) {
            // jump to target [offset 8]
        }
        p0.a.Y = p1.Y;
        boolean var38 = this.W(p1, 8L, r4);
        if (var38 == null || var38 == 0) {
            // jump to target [offset 21]
        }
        p0.a.n0 = p1.n0;
        if (p1.n0 == null || p1.n0 == 0) {
            // jump to target [offset 8]
        }
        if (p1.n0 == g$f.Y) {
            // jump to target [offset 4]
        }
        p0.c = 0;
        boolean var50 = this.W(p1, 16L, r4);
        if (var50 == null || var50 == 0) {
            // jump to target [offset 8]
        }
        p0.a.o0 = p1.o0;
        boolean var55 = this.W(p1, 6168L, r4);
        if (var55 == null || var55 == 0) {
            // jump to target [offset 9]
        }
        this.P0(p0, 0, p0.a.n0);
        boolean var60 = this.W(p1, 34359738368L, r4);
        if (var60 == null || var60 == 0) {
            // jump to target [offset 8]
        }
        p0.a.U0 = p1.U0;
        boolean var65 = this.W(p1, 32L, r4);
        if (var65 == null || var65 == 0) {
            // jump to target [offset 17]
        }
        p0.a.p0 = p1.p0;
        float var70 = p1.p0.c(this);
        p0.e.setStrokeWidth(var70);
        boolean var72 = this.W(p1, 64L, r4);
        if (var72 == null || var72 == 0) {
            // jump to target [offset 48]
        }
        p0.a.q0 = p1.q0;
        int var77 = p1.q0.ordinal();
        if (h$a.b[idx] == 1) {
            // jump to target [offset 23]
        }
        if (h$a.b[idx] == 2) {
            // jump to target [offset 13]
        }
        if (h$a.b[idx] == 3) {
            // jump to target [offset 3]
        }
        p0.e.setStrokeCap(Paint$Cap.SQUARE);
        p0.e.setStrokeCap(Paint$Cap.ROUND);
        p0.e.setStrokeCap(Paint$Cap.BUTT);
        boolean var90 = this.W(p1, 128L, r6);
        if (var90 == null || var90 == 0) {
            // jump to target [offset 48]
        }
        p0.a.r0 = p1.r0;
        int var95 = p1.r0.ordinal();
        if (h$a.c[idx] == 1) {
            // jump to target [offset 23]
        }
        if (h$a.c[idx] == 2) {
            // jump to target [offset 13]
        }
        if (h$a.c[idx] == 3) {
            // jump to target [offset 3]
        }
        p0.e.setStrokeJoin(Paint$Join.BEVEL);
        p0.e.setStrokeJoin(Paint$Join.ROUND);
        p0.e.setStrokeJoin(Paint$Join.MITER);
        boolean var108 = this.W(p1, 256L, 2);
        if (var108 == null || var108 == 0) {
            // jump to target [offset 19]
        }
        p0.a.s0 = p1.s0;
        float var113 = p1.s0.floatValue();
        p0.e.setStrokeMiter(var113);
        boolean var115 = this.W(p1, 512L, 2);
        if (var115 == null || var115 == 0) {
            // jump to target [offset 8]
        }
        p0.a.t0 = p1.t0;
        boolean var120 = this.W(p1, 1024L, 2);
        // ... (325 additional opcodes)
    }

    private boolean W(g$e0 p0, long p1) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    private void W0(h$h p0, g$l0 p1) {
        if (p1.b != null && p1.b != 0) {
            // jump to target [offset 4]
        }
        p0.a.b(0);
        if (p1.e == null || p1.e == 0) {
            // jump to target [offset 5]
        }
        this.V0(p0, p1.e);
        boolean var9 = this.c.n();
        if (var9 == null || var9 == 0) {
            // jump to target [offset 40]
        }
        List var13 = this.c.d();
        Iterator var14 = var13.iterator();
        boolean var15 = var14.hasNext();
        if (var15 == null || var15 == 0) {
            // jump to target [offset 24]
        }
        Object var19 = var14.next();
        boolean var20 = b.l(this.h, var19.a, p1);
        if (var20 == null || var20 == 0) {
            // jump to target [offset -20]
        }
        this.V0(p0, var19.b);
        if (p1.f == null || p1.f == 0) {
            // jump to target [offset 5]
        }
        this.V0(p0, p1.f);
        return;
    }

    private void X(boolean p0, g$b p1, g$m0 p2) {
        if (p2.l == null || p2.l == 0) {
            // jump to target [offset 5]
        }
        this.H(p2, p2.l);
        if (p2.i == null || p2.i == 0) {
            // jump to target [offset 10]
        }
        boolean var8 = p2.i.booleanValue();
        if (var8 == null || var8 == 0) {
            // jump to target [offset 4]
        }
        if (p0 == null || p0 == 0) {
            // jump to target [offset 5]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 53]
        }
        g$b var18 = this.S();
        if (p2.m == null || p2.m == 0) {
            // jump to target [offset 7]
        }
        float var22 = p2.m.e(this);
        if (p2.n == null || p2.n == 0) {
            // jump to target [offset 7]
        }
        float var26 = p2.n.f(this);
        if (p2.o == null || p2.o == 0) {
            // jump to target [offset 7]
        }
        float var30 = p2.o.e(this);
        if (p2.p == null || p2.p == 0) {
            // jump to target [offset 7]
        }
        float var34 = p2.p.f(this);
        if (p2.m == null || p2.m == 0) {
            // jump to target [offset 7]
        }
        float var38 = p2.m.d(this, 1065353216);
        if (p2.n == null || p2.n == 0) {
            // jump to target [offset 7]
        }
        float var42 = p2.n.d(this, 1065353216);
        if (p2.o == null || p2.o == 0) {
            // jump to target [offset 7]
        }
        float var46 = p2.o.d(this, 1065353216);
        if (p2.p == null || p2.p == 0) {
            // jump to target [offset 7]
        }
        float var50 = p2.p.d(this, 1065353216);
        this.S0();
        h$h var52 = this.M(p2);
        this.d = var52;
        new Matrix();
        if (0 != null && 0 != 0) {
            // jump to target [offset 16]
        }
        boolean var58 = new Matrix().preTranslate(p1.a, p1.b);
        boolean var59 = new Matrix().preScale(p1.c, p1.d);
        if (p2.j == null || p2.j == 0) {
            // jump to target [offset 5]
        }
        boolean var63 = new Matrix().preConcat(p2.j);
        int var64 = p2.h.size();
        if (var64 != null && var64 != 0) {
            // jump to target [offset 15]
        }
        this.R0();
        if (p0 == null || p0 == 0) {
            // jump to target [offset 5]
        }
        this.d.b = 0;
        return;
        this.d.c = 0;
        return;
        Iterator var76 = p2.h.iterator();
        boolean var77 = var76.hasNext();
        if (var77 == null || var77 == 0) {
            // jump to target [offset 73]
        }
        Object var81 = var76.next();
        if (var81.h == null || var81.h == 0) {
            // jump to target [offset 7]
        }
        float var85 = var81.h.floatValue();
        if (0 == null || 0 == 0) {
            // jump to target [offset 10]
        }
        if (r18 < 0) {
            // jump to target [offset 3]
        }
        array[idx] = -1082130432;
        array[idx] = 0;
        this.S0();
        this.W0(this.d, var81);
        if (this.d.a.L0 != null && this.d.a.L0 != 0) {
            // jump to target [offset 4]
        }
        float var99 = this.d.a.M0.floatValue();
        int var100 = h.x(g$f.X.q, var99);
        array[idx] = var100;
        this.R0();
        if (0 != null && 0 != 0) {
            // jump to target [offset 6]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 4]
        }
        if (this.d != 1) {
            // jump to target [offset 12]
        }
        this.R0();
        this.d.d.e.setColor(new int[this.d][idx]);
        return;
        if (p2.k == null || p2.k == 0) {
            // jump to target [offset 8]
        }
        if (p2.k != g$k.X) {
            // jump to target [offset 7]
        }
        // ... (23 additional opcodes)
    }

    private void X0() {
        if ((this.d.a.S0 instanceof g$f) == null || (this.d.a.S0 instanceof g$f) == 0) {
            // jump to target [offset 7]
        }
        if ((this.d.a.S0.q instanceof g$g) == null || (this.d.a.S0.q instanceof g$g) == 0) {
            // jump to target [offset 23]
        }
        if (this.d.a.T0 == null || this.d.a.T0 == 0) {
            // jump to target [offset 10]
        }
        float var10 = this.d.a.T0.floatValue();
        int var11 = h.x(this.d.a.w0.q, var10);
        this.a.drawColor(var11);
        return;
    }

    private Path Y(g$d p0) {
        if (p0.o == null || p0.o == 0) {
            // jump to target [offset 8]
        }
        float var4 = p0.o.e(this);
        if (p0.p == null || p0.p == 0) {
            // jump to target [offset 9]
        }
        float var8 = p0.p.f(this);
        float var9 = p0.q.c(this);
        if (p0.h != null && p0.h != 0) {
            // jump to target [offset 13]
        }
        new g$b(var8, r8, 1073741824, 1073741824);
        p0.h = new g$b(var8, r8, 1073741824, 1073741824);
        new Path();
        new Path().moveTo(0, r8);
        new Path().cubicTo(1073741824, r8, r5, r14, r5, 0);
        new Path().cubicTo(r5, r14, 1073741824, r4, 0, r4);
        new Path().cubicTo(1073741824, r4, var8, r14, var8, 0);
        new Path().cubicTo(var8, r14, 1073741824, r8, 0, r8);
        new Path().close();
        return new Path();
    }

    private boolean Y0() {
        if (this.d.a.K0 == null || this.d.a.K0 == 0) {
            // jump to target [offset 7]
        }
        boolean var4 = this.d.a.K0.booleanValue();
        return var4;
        return 1;
    }

    private Path Z(g$i p0) {
        if (p0.o == null || p0.o == 0) {
            // jump to target [offset 8]
        }
        float var4 = p0.o.e(this);
        if (p0.p == null || p0.p == 0) {
            // jump to target [offset 9]
        }
        float var8 = p0.p.f(this);
        float var9 = p0.q.e(this);
        float var10 = p0.r.f(this);
        if (p0.h != null && p0.h != 0) {
            // jump to target [offset 15]
        }
        new g$b(r4, r8, r11, 1073741824);
        p0.h = new g$b(r4, r8, r11, 1073741824);
        new Path();
        new Path().moveTo(0, r8);
        new Path().cubicTo(new g$b(r4, r8, r11, 1073741824), r8, r5, r14, r5, 0);
        new Path().cubicTo(r5, r14, new g$b(r4, r8, r11, 1073741824), r6, 0, r6);
        new Path().cubicTo(new g$b(r4, r8, r11, 1073741824), r6, r4, r14, r4, 0);
        new Path().cubicTo(r4, r14, new g$b(r4, r8, r11, 1073741824), r8, 0, r8);
        new Path().close();
        return new Path();
    }

    private static void Z0(String p0, Object[] p1) {
        String var1 = String.format(p0, p1);
        int var2 = Log.w("SVGAndroidRenderer", var1);
        return;
    }

    public static void a(String p0, Object[] p1) {
        h.y(p0, p1);
        return;
    }

    private Path a0(g$q p0) {
        if (p0.o != null && p0.o != 0) {
            // jump to target [offset 4]
        }
        float var4 = 0.e(this);
        if (p0.p != null && p0.p != 0) {
            // jump to target [offset 4]
        }
        float var8 = 0.f(this);
        if (p0.q != null && p0.q != 0) {
            // jump to target [offset 4]
        }
        float var12 = 0.e(this);
        if (p0.r != null && p0.r != 0) {
            // jump to target [offset 3]
        }
        float var16 = p0.r.f(this);
        if (p0.h != null && p0.h != 0) {
            // jump to target [offset 29]
        }
        float var20 = Math.min(var4, var12);
        float var21 = Math.min(var8, var16);
        float var22 = Math.abs(r7);
        float var23 = Math.abs(r8);
        new g$b(var20, var21, var22, var23);
        p0.h = new g$b(var20, var21, var22, var23);
        new Path();
        new Path().moveTo(var4, var8);
        new Path().lineTo(var12, var16);
        return new Path();
    }

    public static boolean b(h p0) {
        boolean var1 = p0.Y0();
        return var1;
    }

    private Path b0(g$z p0) {
        new Path();
        new Path().moveTo(p0.o[idx], p0.o[idx]);
        if (2 >= 1) {
            // jump to target [offset 14]
        }
        new Path().lineTo(p0.o[idx], p0.o[idx]);
        if ((p0 instanceof g$a0) == null || (p0 instanceof g$a0) == 0) {
            // jump to target [offset 5]
        }
        new Path().close();
        if (p0.h != null && p0.h != 0) {
            // jump to target [offset 8]
        }
        g$b var14 = this.m(new Path());
        p0.h = var14;
        return new Path();
    }

    public static h$h c(h p0) {
        return p0.d;
    }

    private Path c0(g$b0 p0) {
        if (p0.s != null && p0.s != 0) {
            // jump to target [offset 9]
        }
        if (p0.t != null && p0.t != 0) {
            // jump to target [offset 5]
        }
        if (0 != null && 0 != 0) {
            // jump to target [offset 8]
        }
        float var10 = p0.t.f(this);
        if (var10 != null && var10 != 0) {
            // jump to target [offset 7]
        }
        float var14 = var10.e(this);
        float var15 = var14.e(this);
        float var16 = p0.t.f(this);
        float var17 = p0.q.e(this);
        float var18 = Math.min(var15, var17);
        float var19 = p0.r.f(this);
        float var20 = Math.min(var16, var19);
        if (p0.o == null || p0.o == 0) {
            // jump to target [offset 8]
        }
        float var24 = p0.o.e(this);
        if (p0.p == null || p0.p == 0) {
            // jump to target [offset 8]
        }
        float var28 = p0.p.f(this);
        float var29 = p0.q.e(this);
        float var30 = p0.r.f(this);
        if (p0.h != null && p0.h != 0) {
            // jump to target [offset 9]
        }
        new g$b(0, 0, var29, var30);
        p0.h = new g$b(0, 0, var29, var30);
        new Path();
        if (p0 == null || p0 == 0) {
            // jump to target [offset 6]
        }
        if (p0 != null && p0 != 0) {
            // jump to target [offset 4]
        }
        new Path().moveTo(0, r14);
        new Path().cubicTo(0, new g$b(0, 0, var29, var30), r9, 0, var29, 0);
        new Path().lineTo(var18, 0);
        new Path().cubicTo(r9, 0, var29, new g$b(0, 0, var29, var30), var29, r14);
        new Path().lineTo(var29, var20);
        new Path().cubicTo(var29, 0, r9, r15, var18, r15);
        new Path().lineTo(var29, r15);
        new Path().cubicTo(r9, r15, 0, 0, 0, var20);
        new Path().lineTo(0, r14);
        new Path().moveTo(0, 0);
        new Path().lineTo(0, 0);
        new Path().lineTo(0, r15);
        new Path().lineTo(0, r15);
        new Path().lineTo(0, 0);
        new Path().close();
        return new Path();
    }

    public static Canvas d(h p0) {
        return p0.a;
    }

    private Path d0(g$w0 p0) {
        if (p0.o == null || p0.o == 0) {
            // jump to target [offset 22]
        }
        int var4 = p0.o.size();
        if (var4 != null && var4 != 0) {
            // jump to target [offset 3]
        }
        Object var8 = p0.o.get(0);
        float var9 = var8.e(this);
        if (p0.p == null || p0.p == 0) {
            // jump to target [offset 22]
        }
        int var13 = p0.p.size();
        if (var13 != null && var13 != 0) {
            // jump to target [offset 3]
        }
        Object var17 = p0.p.get(0);
        float var18 = var17.f(this);
        if (p0.q == null || p0.q == 0) {
            // jump to target [offset 22]
        }
        int var22 = p0.q.size();
        if (var22 != null && var22 != 0) {
            // jump to target [offset 3]
        }
        Object var26 = p0.q.get(0);
        float var27 = var26.e(this);
        if (p0.r == null || p0.r == 0) {
            // jump to target [offset 21]
        }
        int var31 = p0.r.size();
        if (var31 != null && var31 != 0) {
            // jump to target [offset 3]
        }
        Object var35 = p0.r.get(0);
        float var36 = var35.f(this);
        if (this.d.a.D0 == g$e0$f.q) {
            // jump to target [offset 20]
        }
        float var40 = this.n(p0);
        if (this.d.a.D0 != g$e0$f.X) {
            // jump to target [offset 5]
        }
        if (p0.h != null && p0.h != 0) {
            // jump to target [offset 33]
        }
        new h$i(this, 0, 0);
        this.E(p0, new h$i(this, 0, 0));
        float var49 = new h$i(this, 0, 0).d.width();
        float var50 = new h$i(this, 0, 0).d.height();
        new g$b(new h$i(this, 0, 0).d.left, new h$i(this, 0, 0).d.top, var49, var50);
        p0.h = new g$b(new h$i(this, 0, 0).d.left, new h$i(this, 0, 0).d.top, var49, var50);
        new Path();
        new h$g(this, 0, 0, new Path());
        this.E(p0, new h$g(this, 0, 0, new Path()));
        return new Path();
    }

    public static void e(String p0, Object[] p1) {
        h.F(p0, p1);
        return;
    }

    private void e0(boolean p0, g$b p1, g$q0 p2) {
        if (p2.l == null || p2.l == 0) {
            // jump to target [offset 5]
        }
        this.H(p2, p2.l);
        if (p2.i == null || p2.i == 0) {
            // jump to target [offset 10]
        }
        boolean var8 = p2.i.booleanValue();
        if (var8 == null || var8 == 0) {
            // jump to target [offset 4]
        }
        if (p0 == null || p0 == 0) {
            // jump to target [offset 5]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 54]
        }
        new g$p(1112014848, g$d1.r0);
        if (p2.m == null || p2.m == 0) {
            // jump to target [offset 7]
        }
        float var22 = p2.m.e(this);
        float var23 = new g$p(1112014848, g$d1.r0).e(this);
        if (p2.n == null || p2.n == 0) {
            // jump to target [offset 7]
        }
        float var27 = p2.n.f(this);
        float var28 = new g$p(1112014848, g$d1.r0).f(this);
        if (p2.o == null || p2.o == 0) {
            // jump to target [offset 7]
        }
        float var32 = p2.o.c(this);
        float var33 = var32.c(this);
        if (p2.m == null || p2.m == 0) {
            // jump to target [offset 7]
        }
        float var37 = p2.m.d(this, 1065353216);
        if (p2.n == null || p2.n == 0) {
            // jump to target [offset 7]
        }
        float var41 = p2.n.d(this, 1065353216);
        if (p2.o == null || p2.o == 0) {
            // jump to target [offset 6]
        }
        float var45 = p2.o.d(this, 1065353216);
        this.S0();
        h$h var47 = this.M(p2);
        this.d = var47;
        new Matrix();
        if (0 != null && 0 != 0) {
            // jump to target [offset 16]
        }
        boolean var53 = new Matrix().preTranslate(p1.a, p1.b);
        boolean var54 = new Matrix().preScale(p1.c, p1.d);
        if (p2.j == null || p2.j == 0) {
            // jump to target [offset 5]
        }
        boolean var58 = new Matrix().preConcat(p2.j);
        int var59 = p2.h.size();
        if (var59 != null && var59 != 0) {
            // jump to target [offset 15]
        }
        this.R0();
        if (p0 == null || p0 == 0) {
            // jump to target [offset 5]
        }
        this.d.b = 0;
        return;
        this.d.c = 0;
        return;
        Iterator var71 = p2.h.iterator();
        boolean var72 = var71.hasNext();
        if (var72 == null || var72 == 0) {
            // jump to target [offset 75]
        }
        Object var76 = var71.next();
        if (var76.h == null || var76.h == 0) {
            // jump to target [offset 7]
        }
        float var80 = var76.h.floatValue();
        if (0 == null || 0 == 0) {
            // jump to target [offset 10]
        }
        if (r16 < 0) {
            // jump to target [offset 3]
        }
        array[idx] = -1082130432;
        array[idx] = 0;
        this.S0();
        this.W0(this.d, var76);
        if (this.d.a.L0 != null && this.d.a.L0 != 0) {
            // jump to target [offset 4]
        }
        float var94 = this.d.a.M0.floatValue();
        int var95 = h.x(g$f.X.q, var94);
        array[idx] = var95;
        this.R0();
        if (0 == null || 0 == 0) {
            // jump to target [offset 61]
        }
        if (this.d != 1) {
            // jump to target [offset 3]
        }
        if (p2.k == null || p2.k == 0) {
            // jump to target [offset 8]
        }
        if (p2.k != g$k.X) {
            // jump to target [offset 7]
        }
        if (p2.k != g$k.Y) {
            // jump to target [offset -5]
        }
        this.R0();
        new RadialGradient(1056964608, 1056964608, var45, new int[this.d], new float[this.d], Shader$TileMode.MIRROR);
        new RadialGradient(1056964608, 1056964608, var45, new int[this.d], new float[this.d], Shader$TileMode.MIRROR).setLocalMatrix(new Matrix());
        Shader var116 = this.d.d.e.setShader(new RadialGradient(1056964608, 1056964608, var45, new int[this.d], new float[this.d], Shader$TileMode.MIRROR));
        float var117 = this.d.a.Z.floatValue();
        int var118 = h.w(var117);
        this.d.d.e.setAlpha(var118);
        return;
        // ... (5 additional opcodes)
    }

    public static void f(float p0, float p1, float p2, float p3, float p4, boolean p5, boolean p6, float p7, float p8, g$x p9) {
        h.h(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9);
        return;
    }

    private g$b f0(g$p p0, g$p p1, g$p p2, g$p p3) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 7]
        }
        float var4 = p0.e(this);
        if (p1 == null || p1 == 0) {
            // jump to target [offset 6]
        }
        float var8 = p1.f(this);
        g$b var9 = this.S();
        if (p2 == null || p2 == 0) {
            // jump to target [offset 7]
        }
        float var13 = p2.e(this);
        if (p3 == null || p3 == 0) {
            // jump to target [offset 7]
        }
        float var17 = p3.f(this);
        new g$b(0, var8, var9.c, var17.d);
        return new g$b(0, var8, var9.c, var17.d);
    }

    public static void g(String p0, Object[] p1) {
        h.Z0(p0, p1);
        return;
    }

    private Path g0(g$k0 p0, boolean p1) {
        Object var1 = this.e.push(this.d);
        new h$h(this, this.d);
        this.d = new h$h(this, this.d);
        this.W0(new h$h(this, this.d), p0);
        boolean var5 = this.A();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 290]
        }
        boolean var9 = this.Y0();
        if (var9 != null && var9 != 0) {
            // jump to target [offset 4]
        }
        if ((p0 instanceof g$e1) == null || (p0 instanceof g$e1) == 0) {
            // jump to target [offset 89]
        }
        if (p1 != null && p1 != 0) {
            // jump to target [offset 9]
        }
        h.F("<use> elements inside a <clipPath> cannot reference another <use>", new Object[0]);
        g$n0 var20 = p0.a.r(p0.p);
        if (var20 != null && var20 != 0) {
            // jump to target [offset 24]
        }
        array[idx] = p0.p;
        h.F("Use reference '%s' not found", new Object[1]);
        Object var26 = this.e.pop();
        this.d = var26;
        return 0;
        if ((var20 instanceof g$k0) != null && (var20 instanceof g$k0) != 0) {
            // jump to target [offset 13]
        }
        Object var32 = this.e.pop();
        this.d = var32;
        return 0;
        Path var35 = this.g0(var20, 0);
        if (var35 != null && var35 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        if (new Object[1].h != null && new Object[1].h != 0) {
            // jump to target [offset 8]
        }
        g$b var43 = this.m(var35);
        new Object[1].h = var43;
        if (new Object[1].o == null || new Object[1].o == 0) {
            // jump to target [offset 148]
        }
        var35.transform(new Object[1].o);
        if ((var32 instanceof g$l) == null || (var32 instanceof g$l) == 0) {
            // jump to target [offset 111]
        }
        if ((var32 instanceof g$v) == null || (var32 instanceof g$v) == 0) {
            // jump to target [offset 27]
        }
        new h$d(this, var32.o);
        Path var56 = new h$d(this, var32.o).f();
        if (var32.h != null && var32.h != 0) {
            // jump to target [offset 58]
        }
        g$b var60 = this.m(var56);
        var32.h = var60;
        if ((var32 instanceof g$b0) == null || (var32 instanceof g$b0) == 0) {
            // jump to target [offset 10]
        }
        Path var65 = this.c0(var32);
        if ((var32 instanceof g$d) == null || (var32 instanceof g$d) == 0) {
            // jump to target [offset 10]
        }
        Path var69 = this.Y(var32);
        if ((var32 instanceof g$i) == null || (var32 instanceof g$i) == 0) {
            // jump to target [offset 10]
        }
        Path var73 = this.Z(var32);
        if ((var32 instanceof g$z) == null || (var32 instanceof g$z) == 0) {
            // jump to target [offset 10]
        }
        Path var77 = this.b0(var32);
        if (var43 != null && var43 != 0) {
            // jump to target [offset 3]
        }
        return var43;
        if (var32.h != null && var32.h != 0) {
            // jump to target [offset 8]
        }
        g$b var85 = this.m(var43);
        var32.h = var85;
        if (var32.n == null || var32.n == 0) {
            // jump to target [offset 5]
        }
        var43.transform(var32.n);
        Path$FillType var91 = this.P();
        var43.setFillType(var91);
        if ((var32 instanceof g$w0) == null || (var32 instanceof g$w0) == 0) {
            // jump to target [offset 58]
        }
        Path var96 = this.d0(var32);
        if (var96 != null && var96 != 0) {
            // jump to target [offset 3]
        }
        return var85;
        if (var32.s == null || var32.s == 0) {
            // jump to target [offset 5]
        }
        var96.transform(var32.s);
        Path$FillType var105 = this.P();
        var96.setFillType(var105);
        if (this.d.a.N0 == null || this.d.a.N0 == 0) {
            // jump to target [offset 15]
        }
        Path var110 = this.j(var32, var32.h);
        if (var110 == null || var110 == 0) {
            // jump to target [offset 7]
        }
        boolean var114 = var96.op(var110, Path$Op.INTERSECT);
        Object var115 = this.e.pop();
        this.d = var115;
        return var96;
        String var118 = var115.o();
        array[idx] = var118;
        h.F("Invalid %s element found in clipPath definition", new Object[var60]);
        // ... (7 additional opcodes)
    }

    private static void h(float p0, float p1, float p2, float p3, float p4, boolean p5, boolean p6, float p7, float p8, g$x p9) {
        if (r4 != null && r4 != 0) {
            // jump to target [offset 8]
        }
        if (r4 != null && r4 != 0) {
            // jump to target [offset 4]
        }
        if (r5 == null || r5 == 0) {
            // jump to target [offset 6]
        }
        if (0 != null && 0 != 0) {
            // jump to target [offset 6]
        }
        float var13 = Math.abs(p2);
        float var14 = Math.abs(p3);
        double var15 = Math.toRadians(r6, r7);
        double var16 = Math.cos(var15, r7);
        double var17 = Math.sin(var15, r7);
        if (r26 <= 0) {
            // jump to target [offset 27]
        }
        double var21 = Math.sqrt(r24, r25);
        if (p5 != p6) {
            // jump to target [offset 5]
        }
        if (4607182463836013682L >= 0) {
            // jump to target [offset 4]
        }
        double var28 = Math.sqrt(0L, r29);
        double var29 = Math.sqrt(r18, r19);
        if (p6 >= 0) {
            // jump to target [offset 5]
        }
        double var33 = Math.acos(var29, r15);
        double var34 = Math.sqrt(4607182418800017408L, r31);
        if (p6 >= 0) {
            // jump to target [offset 4]
        }
        double var38 = h.v(4607182418800017408L, r31);
        if (p6 != null && p6 != 0) {
            // jump to target [offset 9]
        }
        if (p6 <= 0) {
            // jump to target [offset 5]
        }
        if (p6 == null || p6 == 0) {
            // jump to target [offset 8]
        }
        if (p6 >= 0) {
            // jump to target [offset 4]
        }
        float[] var51 = h.i(var33, r15, 4611686018427387904L, r13);
        new Matrix();
        boolean var53 = new Matrix().postScale(var13, var14);
        boolean var54 = new Matrix().postRotate(p9);
        boolean var55 = new Matrix().postTranslate(p9, var13);
        new Matrix().mapPoints(var51);
        array[idx] = p7;
        array[idx] = p8;
        if (0 >= p7) {
            // jump to target [offset 44]
        }
        p9.c(var51[idx], var51[idx], var51[idx], var51[idx], var51[idx], var51[idx]);
        return;
        0.e(var51[idx], var51[idx]);
        return;
    }

    private void h0() {
        Object var1 = this.f.pop();
        Object var2 = this.g.pop();
        return;
    }

    private static float[] i(double p0, double p1) {
        double var1 = Math.abs(p1, r21);
        double var2 = Math.ceil(var1, r1);
        double var3 = Math.sin(r1, 4611686018427387904L);
        double var4 = Math.cos(r1, 4611686018427387904L);
        if (0 >= var2) {
            // jump to target [offset 79]
        }
        double var8 = Math.cos(4607182418800017408L, r9);
        double var9 = Math.sin(4607182418800017408L, r9);
        array[idx] = var2;
        array[idx] = new float[var4];
        double var12 = Math.cos(4607182418800017408L, r9);
        double var13 = Math.sin(4607182418800017408L, r9);
        array[idx] = var9;
        array[idx] = var9;
        array[idx] = var12;
        array[idx] = var2;
        return new float[var4];
    }

    private void i0(g$j0 p0) {
        Object var1 = this.f.push(p0);
        Matrix var2 = this.a.getMatrix();
        Object var3 = this.g.push(var2);
        return;
    }

    private Path j(g$k0 p0, g$b p1) {
        g$n0 var1 = p0.a.r(this.d.a.N0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 19]
        }
        array[idx] = this.d.a.N0;
        h.F("ClipPath reference '%s' not found", new Object[1]);
        return 0;
        Object var8 = this.e.push(this.d);
        h$h var9 = this.M(0);
        this.d = var9;
        if (0.p == null || 0.p == 0) {
            // jump to target [offset 8]
        }
        boolean var14 = 0.p.booleanValue();
        if (var14 == null || var14 == 0) {
            // jump to target [offset 3]
        }
        new Matrix();
        if (1 != null && 1 != 0) {
            // jump to target [offset 16]
        }
        boolean var22 = new Matrix().preTranslate(new Object[1].a, new Object[1].b);
        boolean var23 = new Matrix().preScale(new Object[1].c, new Object[1].d);
        if (0.o == null || 0.o == 0) {
            // jump to target [offset 5]
        }
        boolean var27 = new Matrix().preConcat(0.o);
        new Path();
        Iterator var29 = 0.i.iterator();
        boolean var30 = var29.hasNext();
        if (var30 == null || var30 == 0) {
            // jump to target [offset 27]
        }
        Object var34 = var29.next();
        if ((var34 instanceof g$k0) != null && (var34 instanceof g$k0) != 0) {
            // jump to target [offset 3]
        }
        Path var38 = this.g0(var34, 1);
        if (var38 == null || var38 == 0) {
            // jump to target [offset -23]
        }
        boolean var42 = new Path().op(var38, Path$Op.UNION);
        if (this.d.a.N0 == null || this.d.a.N0 == 0) {
            // jump to target [offset 23]
        }
        if (0.h != null && 0.h != 0) {
            // jump to target [offset 8]
        }
        g$b var49 = this.m(new Path());
        0.h = var49;
        Path var51 = this.j(0, var49);
        if (var51 == null || var51 == 0) {
            // jump to target [offset 7]
        }
        boolean var55 = new Path().op(var51, Path$Op.INTERSECT);
        new Path().transform(new Matrix());
        Object var57 = this.e.pop();
        this.d = var57;
        return new Path();
    }

    private void j0(g$k0 p0) {
        this.k0(p0, p0.h);
        return;
    }

    private List k(g$q p0) {
        if (p0.o == null || p0.o == 0) {
            // jump to target [offset 8]
        }
        float var4 = p0.o.e(this);
        if (p0.p == null || p0.p == 0) {
            // jump to target [offset 8]
        }
        float var8 = p0.p.f(this);
        if (p0.q == null || p0.q == 0) {
            // jump to target [offset 8]
        }
        float var12 = p0.q.e(this);
        if (p0.r == null || p0.r == 0) {
            // jump to target [offset 8]
        }
        float var16 = p0.r.f(this);
        new ArrayList(2);
        new h$c(this, 0, 0, r6, r7);
        boolean var19 = new ArrayList(2).add(new h$c(this, 0, 0, r6, r7));
        new h$c(this, 0, 0, r6, r7);
        boolean var21 = new ArrayList(2).add(new h$c(this, 0, 0, r6, r7));
        return new ArrayList(2);
    }

    private void k0(g$k0 p0, g$b p1) {
        if (this.d.a.P0 == null || this.d.a.P0 == 0) {
            // jump to target [offset 108]
        }
        new Paint();
        new PorterDuffXfermode(PorterDuff$Mode.DST_IN);
        Xfermode var6 = new Paint().setXfermode(new PorterDuffXfermode(PorterDuff$Mode.DST_IN));
        int var7 = this.a.saveLayer(0, new Paint(), 31);
        new Paint();
        new ColorMatrix(new float[20]);
        new ColorMatrixColorFilter(new ColorMatrix(new float[20]));
        ColorFilter var11 = new Paint().setColorFilter(new ColorMatrixColorFilter(new ColorMatrix(new float[20])));
        int var12 = this.a.saveLayer(0, new Paint(), 31);
        g$n0 var13 = this.c.r(this.d.a.P0);
        this.J0(var13, p0, p1);
        this.a.restore();
        new Paint();
        new PorterDuffXfermode(PorterDuff$Mode.DST_IN);
        Xfermode var18 = new Paint().setXfermode(new PorterDuffXfermode(PorterDuff$Mode.DST_IN));
        int var19 = this.a.saveLayer(0, new Paint(), 31);
        this.J0(var13, p0, p1);
        this.a.restore();
        this.a.restore();
        this.R0();
        return;
    }

    private List l(g$z p0) {
        if (p0.o >= 2) {
            // jump to target [offset 4]
        }
        return 0;
        new ArrayList();
        new h$c(this, 0.o[idx], 0.o[idx], 0, 0);
        if (2 >= p0.o) {
            // jump to target [offset 37]
        }
        new h$c(this, 0.o[idx], 0.o[idx], 0, 0).a(0.o[idx], 0.o[idx]);
        boolean var11 = new ArrayList().add(new h$c(this, 0.o[idx], 0.o[idx], 0, 0));
        new h$c(this, 0.o[idx], 0.o[idx], r16, r17);
        if ((0 instanceof g$a0) == null || (0 instanceof g$a0) == 0) {
            // jump to target [offset 53]
        }
        if ((0 instanceof g$a0) == null || (0 instanceof g$a0) == 0) {
            // jump to target [offset 44]
        }
        if (0.o == null || 0.o == 0) {
            // jump to target [offset 38]
        }
        new h$c(this, 0.o[idx], 0.o[idx], r16, r17).a(0.o[idx], 0.o[idx]);
        boolean var23 = new ArrayList().add(new h$c(this, 0.o[idx], 0.o[idx], r16, r17));
        new h$c(this, 0.o[idx], 0.o[idx], r16, r17);
        Object var25 = new ArrayList().get(0);
        new h$c(this, 0.o[idx], 0.o[idx], r16, r17).b(var25);
        boolean var27 = new ArrayList().add(new h$c(this, 0.o[idx], 0.o[idx], r16, r17));
        Object var28 = new ArrayList().set(0, new h$c(this, 0.o[idx], 0.o[idx], r16, r17));
        return new ArrayList();
        boolean var30 = new ArrayList().add(new h$c(this, 0.o[idx], 0.o[idx], r16, r17));
        return new ArrayList();
    }

    private void l0(g$n0 p0, h$j p1) {
        boolean var1 = p1.a(p0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 4]
        }
        if ((p0 instanceof g$z0) == null || (p0 instanceof g$z0) == 0) {
            // jump to target [offset 14]
        }
        this.S0();
        this.L0(p0);
        this.R0();
        return;
        if ((p0 instanceof g$v0) == null || (p0 instanceof g$v0) == 0) {
            // jump to target [offset 203]
        }
        h.y("TSpan render", new Object[0]);
        this.S0();
        this.W0(this.d, p0);
        boolean var18 = this.A();
        if (var18 == null || var18 == 0) {
            // jump to target [offset 176]
        }
        if (p0.o == null || p0.o == 0) {
            // jump to target [offset 9]
        }
        int var25 = p0.o.size();
        if (var25 <= 0) {
            // jump to target [offset 3]
        }
        if ((p1 instanceof h$f) == null || (p1 instanceof h$f) == 0) {
            // jump to target [offset 102]
        }
        if (0 != null && 0 != 0) {
            // jump to target [offset 8]
        }
        Object var35 = p0.o.get(0);
        float var36 = var35.e(this);
        if (p0.p == null || p0.p == 0) {
            // jump to target [offset 22]
        }
        int var40 = p0.p.size();
        if (var40 != null && var40 != 0) {
            // jump to target [offset 3]
        }
        Object var44 = p0.p.get(0);
        float var45 = var44.f(this);
        if (p0.q == null || p0.q == 0) {
            // jump to target [offset 22]
        }
        int var49 = p0.q.size();
        if (var49 != null && var49 != 0) {
            // jump to target [offset 3]
        }
        Object var53 = p0.q.get(0);
        float var54 = var53.e(this);
        if (p0.r == null || p0.r == 0) {
            // jump to target [offset 21]
        }
        int var58 = p0.r.size();
        if (var58 != null && var58 != 0) {
            // jump to target [offset 3]
        }
        Object var62 = p0.r.get(0);
        float var63 = var62.f(this);
        if (0 == null || 0 == 0) {
            // jump to target [offset 22]
        }
        g$e0$f var67 = this.O();
        if (var67 == g$e0$f.q) {
            // jump to target [offset 14]
        }
        float var71 = this.n(p0);
        if (var67 != g$e0$f.X) {
            // jump to target [offset 5]
        }
        g$b1 var75 = p0.f();
        this.r(var75);
        if ((p1 instanceof h$f) == null || (p1 instanceof h$f) == 0) {
            // jump to target [offset 11]
        }
        p1.b = var36;
        p1.c = 0;
        boolean var82 = this.m0();
        this.E(p0, p1);
        if (var82 == null || var82 == 0) {
            // jump to target [offset 5]
        }
        this.j0(p0);
        this.R0();
        return;
        if ((p0 instanceof g$u0) == null || (p0 instanceof g$u0) == 0) {
            // jump to target [offset 80]
        }
        this.S0();
        this.W0(this.d, p0);
        boolean var95 = this.A();
        if (var95 == null || var95 == 0) {
            // jump to target [offset 60]
        }
        g$b1 var99 = p0.f();
        this.r(var99);
        g$n0 var101 = p0.a.r(p0.o);
        if (var101 == null || var101 == 0) {
            // jump to target [offset 30]
        }
        if ((var101 instanceof g$y0) == null || (var101 instanceof g$y0) == 0) {
            // jump to target [offset 26]
        }
        new StringBuilder();
        this.G(var101, new StringBuilder());
        int var110 = new StringBuilder().length();
        if (var110 <= 0) {
            // jump to target [offset 21]
        }
        String var114 = new StringBuilder().toString();
        p1.b(var114);
        array[idx] = new StringBuilder().o;
        h.F("Tref reference '%s' not found", new Object[var75]);
        this.R0();
        return;
    }

    private g$b m(Path p0) {
        new RectF();
        p0.computeBounds(new RectF(), 1);
        float var3 = new RectF().width();
        float var4 = new RectF().height();
        new g$b(new RectF().left, new RectF().top, var3, var4);
        return new g$b(new RectF().left, new RectF().top, var3, var4);
    }

    private boolean m0() {
        boolean var1 = this.M0();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        float var6 = this.d.a.v0.floatValue();
        int var7 = h.w(var6);
        int var8 = this.a.saveLayerAlpha(0, var7, 31);
        Object var9 = this.e.push(this.d);
        new h$h(this, this.d);
        this.d = new h$h(this, this.d);
        if (new h$h(this, this.d).a.P0 == null || new h$h(this, this.d).a.P0 == 0) {
            // jump to target [offset 35]
        }
        g$n0 var15 = this.c.r(new h$h(this, this.d).a.P0);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 6]
        }
        if ((var15 instanceof g$s) != null && (var15 instanceof g$s) != 0) {
            // jump to target [offset 23]
        }
        array[idx] = this.d.a.P0;
        h.F("Mask reference '%s' not found", new Object[1]);
        this.d.a.P0 = 0;
        return 1;
    }

    private float n(g$y0 p0) {
        new h$k(this, 0);
        this.E(p0, new h$k(this, 0));
        return new h$k(this, 0).b;
    }

    private h$c n0(h$c p0, h$c p1, h$c p2) {
        float var1 = this.D(p1.c, p1.d, p1.a, p1.b);
        if (p1.d != null && p1.d != 0) {
            // jump to target [offset 20]
        }
        float var5 = this.D(p1.c, p1.d, p2.a, p2.b);
        if (var5 <= 0) {
            // jump to target [offset 3]
        }
        if (var5 != null && var5 != 0) {
            // jump to target [offset 15]
        }
        if (p1.c > 0) {
            // jump to target [offset 8]
        }
        if (p1.d < 0) {
            // jump to target [offset 3]
        }
        return p1;
        p1.c = p1.c;
        p1.d = p1.d;
        return p1;
    }

    private Matrix o(g$b p0, g$b p1, e p2) {
        new Matrix();
        if (p2 == null || p2 == 0) {
            // jump to target [offset 152]
        }
        e$a var5 = p2.a();
        if (var5 != null && var5 != 0) {
            // jump to target [offset 4]
        }
        boolean var9 = p2.equals(e.d);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 16]
        }
        boolean var13 = new Matrix().preTranslate(p0.a, p0.b);
        boolean var14 = new Matrix().preScale(p0.c, p0.d);
        boolean var15 = new Matrix().preTranslate(p1.a, p1.b);
        return new Matrix();
        e$b var17 = p2.b();
        if (var17 != e$b.X) {
            // jump to target [offset 7]
        }
        float var21 = Math.max(p0.c, p0.d);
        float var22 = Math.min(var21, p0.d);
        e$a var23 = p2.a();
        int var24 = var23.ordinal();
        e$a var25 = p2.a();
        int var26 = var25.ordinal();
        if (h$a.a[idx] == 2) {
            // jump to target [offset 24]
        }
        if (h$a.a[idx] == 3) {
            // jump to target [offset 16]
        }
        if (h$a.a[idx] == 5) {
            // jump to target [offset 18]
        }
        if (h$a.a[idx] == 6) {
            // jump to target [offset 10]
        }
        if (h$a.a[idx] == 7) {
            // jump to target [offset 12]
        }
        if (h$a.a[idx] == 8) {
            // jump to target [offset 3]
        }
        boolean var45 = new Matrix().preTranslate(p0.b.a, p0.b.b);
        boolean var46 = new Matrix().preScale(var22, var22);
        boolean var47 = new Matrix().preTranslate(p1.a, p1.b);
        return new Matrix();
    }

    private void o0(g$d p0) {
        h.y("Circle render", new Object[0]);
        if (p0.q == null || p0.q == 0) {
            // jump to target [offset 77]
        }
        boolean var5 = p0.q.h();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 3]
        }
        this.W0(this.d, p0);
        boolean var10 = this.A();
        if (var10 != null && var10 != 0) {
            // jump to target [offset 3]
        }
        boolean var14 = this.Y0();
        if (var14 != null && var14 != 0) {
            // jump to target [offset 3]
        }
        if (p0.n == null || p0.n == 0) {
            // jump to target [offset 7]
        }
        this.a.concat(p0.n);
        Path var22 = this.Y(p0);
        this.U0(p0);
        this.r(p0);
        this.p(p0);
        boolean var26 = this.m0();
        if (this.d.b == null || this.d.b == 0) {
            // jump to target [offset 5]
        }
        this.B(p0, var22);
        if (this.d.c == null || this.d.c == 0) {
            // jump to target [offset 5]
        }
        this.C(var22);
        if (var26 == null || var26 == 0) {
            // jump to target [offset 5]
        }
        this.j0(p0);
        return;
    }

    private void p(g$k0 p0) {
        this.q(p0, p0.h);
        return;
    }

    private void p0(g$i p0) {
        h.y("Ellipse render", new Object[0]);
        if (p0.q == null || p0.q == 0) {
            // jump to target [offset 89]
        }
        if (p0.r == null || p0.r == 0) {
            // jump to target [offset 85]
        }
        boolean var8 = p0.q.h();
        if (var8 != null && var8 != 0) {
            // jump to target [offset 79]
        }
        boolean var12 = p0.r.h();
        if (var12 == null || var12 == 0) {
            // jump to target [offset 3]
        }
        this.W0(this.d, p0);
        boolean var17 = this.A();
        if (var17 != null && var17 != 0) {
            // jump to target [offset 3]
        }
        boolean var21 = this.Y0();
        if (var21 != null && var21 != 0) {
            // jump to target [offset 3]
        }
        if (p0.n == null || p0.n == 0) {
            // jump to target [offset 7]
        }
        this.a.concat(p0.n);
        Path var29 = this.Z(p0);
        this.U0(p0);
        this.r(p0);
        this.p(p0);
        boolean var33 = this.m0();
        if (this.d.b == null || this.d.b == 0) {
            // jump to target [offset 5]
        }
        this.B(p0, var29);
        if (this.d.c == null || this.d.c == 0) {
            // jump to target [offset 5]
        }
        this.C(var29);
        if (var33 == null || var33 == 0) {
            // jump to target [offset 5]
        }
        this.j0(p0);
        return;
    }

    private void q(g$k0 p0, g$b p1) {
        if (this.d.a.N0 != null && this.d.a.N0 != 0) {
            // jump to target [offset 3]
        }
        Path var4 = this.j(p0, p1);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 7]
        }
        boolean var8 = this.a.clipPath(var4);
        return;
    }

    private void q0(g$m p0) {
        h.y("Group render", new Object[0]);
        this.W0(this.d, p0);
        boolean var3 = this.A();
        if (var3 != null && var3 != 0) {
            // jump to target [offset 3]
        }
        return;
        if (p0.o == null || p0.o == 0) {
            // jump to target [offset 7]
        }
        this.a.concat(p0.o);
        this.p(p0);
        boolean var13 = this.m0();
        this.F0(p0, 1);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 5]
        }
        this.j0(p0);
        this.U0(p0);
        return;
    }

    private void r(g$k0 p0) {
        if ((this.d.a.X instanceof g$u) == null || (this.d.a.X instanceof g$u) == 0) {
            // jump to target [offset 10]
        }
        this.z(1, p0.h, this.d.a.X);
        if ((this.d.a.n0 instanceof g$u) == null || (this.d.a.n0 instanceof g$u) == 0) {
            // jump to target [offset 10]
        }
        this.z(0, p0.h, this.d.a.n0);
        return;
    }

    private void r0(g$o p0) {
        h.y("Image render", new Object[0]);
        if (p0.s == null || p0.s == 0) {
            // jump to target [offset 226]
        }
        boolean var5 = p0.s.h();
        if (var5 != null && var5 != 0) {
            // jump to target [offset 220]
        }
        if (p0.t == null || p0.t == 0) {
            // jump to target [offset 216]
        }
        boolean var12 = p0.t.h();
        if (var12 == null || var12 == 0) {
            // jump to target [offset 4]
        }
        if (p0.p != null && p0.p != 0) {
            // jump to target [offset 4]
        }
        if (p0.o == null || p0.o == 0) {
            // jump to target [offset 3]
        }
        Bitmap var22 = this.s(p0.p);
        if (var22 != null && var22 != 0) {
            // jump to target [offset 6]
        }
        i var26 = g.k();
        return;
        int var28 = var22.getWidth();
        int var29 = var22.getHeight();
        new g$b(0, 0, var28, var29);
        this.W0(this.d, p0);
        boolean var32 = this.A();
        if (var32 != null && var32 != 0) {
            // jump to target [offset 4]
        }
        boolean var36 = this.Y0();
        if (var36 != null && var36 != 0) {
            // jump to target [offset 4]
        }
        if (p0.u == null || p0.u == 0) {
            // jump to target [offset 7]
        }
        this.a.concat(p0.u);
        if (p0.q == null || p0.q == 0) {
            // jump to target [offset 7]
        }
        float var47 = p0.q.e(this);
        if (p0.r == null || p0.r == 0) {
            // jump to target [offset 7]
        }
        float var51 = p0.r.f(this);
        float var52 = p0.s.e(this);
        float var53 = p0.t.e(this);
        new g$b(0, 0, var52, var53);
        this.d.f = new g$b(0, 0, var52, var53);
        boolean var56 = this.d.a.E0.booleanValue();
        if (var56 != null && var56 != 0) {
            // jump to target [offset 17]
        }
        this.O0(this.d.f.a, this.d.f.b, this.d.f.c, this.d.f.d);
        p0.h = this.d.f;
        this.U0(p0);
        this.p(p0);
        boolean var64 = this.m0();
        this.X0();
        int var66 = this.a.save();
        Matrix var67 = this.o(this.d.f, new g$b(0, 0, var28, var29), e.e);
        this.a.concat(var67);
        if (this.d.a.V0 != g$e0$e.Y) {
            // jump to target [offset 3]
        }
        new Paint(2);
        this.a.drawBitmap(var22, 0, 0, new Paint(2));
        this.a.restore();
        if (var64 == null || var64 == 0) {
            // jump to target [offset 5]
        }
        this.j0(p0);
        return;
    }

    private Bitmap s(String p0) {
        boolean var1 = p0.startsWith("data:");
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        int var6 = p0.length();
        if (var6 >= 14) {
            // jump to target [offset 3]
        }
        return 0;
        int var11 = p0.indexOf(44);
        if (var11 >= 12) {
            // jump to target [offset 3]
        }
        return 0;
        String var16 = p0.substring(12, var11);
        boolean var17 = ";base64".equals(var16);
        if (var17 != null && var17 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        String var22 = p0.substring(var11);
        byte[] var23 = Base64.decode(var22, 0);
        Bitmap var24 = BitmapFactory.decodeByteArray(var23, 0, var17);
        return var24;
        int var26 = Log.e("SVGAndroidRenderer", "Could not decode bad Data URL", var24);
        return 0;
    }

    private void s0(g$q p0) {
        h.y("Line render", new Object[0]);
        this.W0(this.d, p0);
        boolean var3 = this.A();
        if (var3 != null && var3 != 0) {
            // jump to target [offset 3]
        }
        boolean var7 = this.Y0();
        if (var7 != null && var7 != 0) {
            // jump to target [offset 3]
        }
        if (this.d.c != null && this.d.c != 0) {
            // jump to target [offset 3]
        }
        if (p0.n == null || p0.n == 0) {
            // jump to target [offset 7]
        }
        this.a.concat(p0.n);
        Path var18 = this.a0(p0);
        this.U0(p0);
        this.r(p0);
        this.p(p0);
        boolean var22 = this.m0();
        this.C(var18);
        this.I0(p0);
        if (var22 == null || var22 == 0) {
            // jump to target [offset 5]
        }
        this.j0(p0);
        return;
    }

    private Typeface t(String p0, Integer p1, g$e0$b p2) {
        if (p2 != g$e0$b.X) {
            // jump to target [offset 4]
        }
        int var4 = p1.intValue();
        if (var4 <= 500) {
            // jump to target [offset 8]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 4]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 4]
        }
        Class var14 = p0.getClass();
        int var15 = p0.hashCode();
        boolean var16 = p0.equals("cursive");
        if (var16 != null && var16 != 0) {
            // jump to target [offset 3]
        }
        boolean var20 = var16.equals("serif");
        if (var20 != null && var20 != 0) {
            // jump to target [offset 3]
        }
        boolean var24 = var20.equals("fantasy");
        if (var24 != null && var24 != 0) {
            // jump to target [offset 3]
        }
        boolean var28 = var24.equals("monospace");
        if (var28 != null && var28 != 0) {
            // jump to target [offset 3]
        }
        boolean var32 = var28.equals("sans-serif");
        if (var32 != null && var32 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        Typeface var37 = Typeface.create(Typeface.SANS_SERIF, 0);
        return var37;
        Typeface var39 = Typeface.create(Typeface.SERIF, 0);
        return var39;
        Typeface var41 = Typeface.create(Typeface.SANS_SERIF, 0);
        return var41;
        Typeface var43 = Typeface.create(Typeface.MONOSPACE, 0);
        return var43;
        Typeface var45 = Typeface.create(Typeface.SANS_SERIF, 0);
        return var45;
    }

    private void t0(g$v p0) {
        h.y("Path render", new Object[0]);
        if (p0.o != null && p0.o != 0) {
            // jump to target [offset 3]
        }
        this.W0(this.d, p0);
        boolean var6 = this.A();
        if (var6 != null && var6 != 0) {
            // jump to target [offset 3]
        }
        boolean var10 = this.Y0();
        if (var10 != null && var10 != 0) {
            // jump to target [offset 3]
        }
        if (this.d.c != null && this.d.c != 0) {
            // jump to target [offset 7]
        }
        if (this.d.b != null && this.d.b != 0) {
            // jump to target [offset 3]
        }
        if (p0.n == null || p0.n == 0) {
            // jump to target [offset 7]
        }
        this.a.concat(p0.n);
        new h$d(this, p0.o);
        Path var25 = new h$d(this, p0.o).f();
        if (p0.h != null && p0.h != 0) {
            // jump to target [offset 8]
        }
        g$b var29 = this.m(var25);
        p0.h = var29;
        this.U0(p0);
        this.r(p0);
        this.p(p0);
        boolean var34 = this.m0();
        if (this.d.b == null || this.d.b == 0) {
            // jump to target [offset 12]
        }
        Path$FillType var38 = this.U();
        var25.setFillType(var38);
        this.B(p0, var25);
        if (this.d.c == null || this.d.c == 0) {
            // jump to target [offset 5]
        }
        this.C(var25);
        this.I0(p0);
        if (var34 == null || var34 == 0) {
            // jump to target [offset 5]
        }
        this.j0(p0);
        return;
    }

    private void u(g$n0 p0) {
        if ((p0 instanceof g$l0) != null && (p0 instanceof g$l0) != 0) {
            // jump to target [offset 3]
        }
        if (p0.d == null || p0.d == 0) {
            // jump to target [offset 10]
        }
        boolean var7 = p0.d.booleanValue();
        this.d.h = var7;
        return;
    }

    private void u0(g$z p0) {
        h.y("PolyLine render", new Object[0]);
        this.W0(this.d, p0);
        boolean var3 = this.A();
        if (var3 != null && var3 != 0) {
            // jump to target [offset 3]
        }
        boolean var7 = this.Y0();
        if (var7 != null && var7 != 0) {
            // jump to target [offset 3]
        }
        if (this.d.c != null && this.d.c != 0) {
            // jump to target [offset 7]
        }
        if (this.d.b != null && this.d.b != 0) {
            // jump to target [offset 3]
        }
        if (p0.n == null || p0.n == 0) {
            // jump to target [offset 7]
        }
        this.a.concat(p0.n);
        if (p0.o >= 2) {
            // jump to target [offset 3]
        }
        Path var24 = this.b0(p0);
        this.U0(p0);
        Path$FillType var26 = this.U();
        var24.setFillType(var26);
        this.r(p0);
        this.p(p0);
        boolean var30 = this.m0();
        if (this.d.b == null || this.d.b == 0) {
            // jump to target [offset 5]
        }
        this.B(p0, var24);
        if (this.d.c == null || this.d.c == 0) {
            // jump to target [offset 5]
        }
        this.C(var24);
        this.I0(p0);
        if (var30 == null || var30 == 0) {
            // jump to target [offset 5]
        }
        this.j0(p0);
        return;
    }

    private static double v(double p0) {
        if (r2 >= 0) {
            // jump to target [offset 8]
        }
        return 4614256656552045848L;
        if (r2 <= 0) {
            // jump to target [offset 5]
        }
        return 0L;
        double var9 = Math.acos(0L, r4);
        return var9;
    }

    private void v0(g$a0 p0) {
        h.y("Polygon render", new Object[0]);
        this.W0(this.d, p0);
        boolean var3 = this.A();
        if (var3 != null && var3 != 0) {
            // jump to target [offset 3]
        }
        boolean var7 = this.Y0();
        if (var7 != null && var7 != 0) {
            // jump to target [offset 3]
        }
        if (this.d.c != null && this.d.c != 0) {
            // jump to target [offset 7]
        }
        if (this.d.b != null && this.d.b != 0) {
            // jump to target [offset 3]
        }
        if (p0.n == null || p0.n == 0) {
            // jump to target [offset 7]
        }
        this.a.concat(p0.n);
        if (p0.o >= 2) {
            // jump to target [offset 3]
        }
        Path var24 = this.b0(p0);
        this.U0(p0);
        this.r(p0);
        this.p(p0);
        boolean var28 = this.m0();
        if (this.d.b == null || this.d.b == 0) {
            // jump to target [offset 5]
        }
        this.B(p0, var24);
        if (this.d.c == null || this.d.c == 0) {
            // jump to target [offset 5]
        }
        this.C(var24);
        this.I0(p0);
        if (var28 == null || var28 == 0) {
            // jump to target [offset 5]
        }
        this.j0(p0);
        return;
    }

    private static int w(float p0) {
        if (p0 >= 0) {
            // jump to target [offset 4]
        }
        return 0;
        if (0 <= 255) {
            // jump to target [offset 3]
        }
        return 255;
        return 0;
    }

    private void w0(g$b0 p0) {
        h.y("Rect render", new Object[0]);
        if (p0.q == null || p0.q == 0) {
            // jump to target [offset 89]
        }
        if (p0.r == null || p0.r == 0) {
            // jump to target [offset 85]
        }
        boolean var8 = p0.q.h();
        if (var8 != null && var8 != 0) {
            // jump to target [offset 79]
        }
        boolean var12 = p0.r.h();
        if (var12 == null || var12 == 0) {
            // jump to target [offset 3]
        }
        this.W0(this.d, p0);
        boolean var17 = this.A();
        if (var17 != null && var17 != 0) {
            // jump to target [offset 3]
        }
        boolean var21 = this.Y0();
        if (var21 != null && var21 != 0) {
            // jump to target [offset 3]
        }
        if (p0.n == null || p0.n == 0) {
            // jump to target [offset 7]
        }
        this.a.concat(p0.n);
        Path var29 = this.c0(p0);
        this.U0(p0);
        this.r(p0);
        this.p(p0);
        boolean var33 = this.m0();
        if (this.d.b == null || this.d.b == 0) {
            // jump to target [offset 5]
        }
        this.B(p0, var29);
        if (this.d.c == null || this.d.c == 0) {
            // jump to target [offset 5]
        }
        this.C(var29);
        if (var33 == null || var33 == 0) {
            // jump to target [offset 5]
        }
        this.j0(p0);
        return;
    }

    private static int x(int p0, float p1) {
        int var1 = Math.round(r0);
        if (var1 >= 0) {
            // jump to target [offset 4]
        }
        if (var1 <= 0) {
            // jump to target [offset 3]
        }
        return p0;
    }

    private void x0(g$f0 p0) {
        g$b var1 = this.f0(p0.q, p0.r, p0.s, p0.t);
        this.z0(p0, var1, p0.p, p0.o);
        return;
    }

    private static void y(String p0, Object[] p1) {
        return;
    }

    private void y0(g$f0 p0, g$b p1) {
        this.z0(p0, p1, p0.p, p0.o);
        return;
    }

    private void z(boolean p0, g$b p1, g$u p2) {
        g$n0 var1 = this.c.r(p2.q);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 45]
        }
        if (p0 == null || p0 == 0) {
            // jump to target [offset 5]
        }
        array[idx] = "Stroke";
        array[idx] = p2.q;
        h.F("%s reference '%s' not found", new Object[2]);
        if (p2.X == null || p2.X == 0) {
            // jump to target [offset 8]
        }
        this.P0(this.d, p0, p2.X);
        return;
        if (p0 == null || p0 == 0) {
            // jump to target [offset 5]
        }
        this.d.b = 0;
        return;
        this.d.c = 0;
        return;
        if ((p2.q instanceof g$m0) == null || (p2.q instanceof g$m0) == 0) {
            // jump to target [offset 8]
        }
        this.X(p0, this.d, p2.q);
        return;
        if ((p2.q instanceof g$q0) == null || (p2.q instanceof g$q0) == 0) {
            // jump to target [offset 8]
        }
        this.e0(p0, this.d, p2.q);
        return;
        if ((p2.q instanceof g$c0) == null || (p2.q instanceof g$c0) == 0) {
            // jump to target [offset 7]
        }
        this.Q0(p0, p2.q);
        return;
    }

    private void z0(g$f0 p0, g$b p1, g$b p2, e p3) {
        h.y("Svg render", new Object[0]);
        if (p1.c == null || p1.c == 0) {
            // jump to target [offset 118]
        }
        if (p1.d != null && p1.d != 0) {
            // jump to target [offset 3]
        }
        if (p3 != null && p3 != 0) {
            // jump to target [offset 9]
        }
        if (p0.o == null || p0.o == 0) {
            // jump to target [offset 3]
        }
        this.W0(this.d, p0);
        boolean var15 = this.A();
        if (var15 != null && var15 != 0) {
            // jump to target [offset 3]
        }
        this.d.f = p1;
        boolean var20 = this.d.a.E0.booleanValue();
        if (var20 != null && var20 != 0) {
            // jump to target [offset 17]
        }
        this.O0(this.d.f.a, this.d.f.b, this.d.f.c, this.d.f.d);
        this.q(p0, this.d.f);
        if (p2 == null || p2 == 0) {
            // jump to target [offset 20]
        }
        Matrix var29 = this.o(this.d.f, p2, e.e);
        this.a.concat(var29);
        this.d.g = p0.p;
        this.d.translate(this.d.f.a, this.d.f.b);
        boolean var33 = this.m0();
        this.X0();
        this.F0(p0, 1);
        if (var33 == null || var33 == 0) {
            // jump to target [offset 5]
        }
        this.j0(p0);
        this.U0(p0);
        return;
    }

    public void G0(g p0, f p1) {
        if (p1 == null || p1 == 0) {
            // jump to target [offset 211]
        }
        this.c = p0;
        g$f0 var5 = p0.m();
        if (var5 != null && var5 != 0) {
            // jump to target [offset 11]
        }
        h.Z0("Nothing to render. Document is empty.", new Object[0]);
        return;
        boolean var11 = "Nothing to render. Document is empty.".d();
        if (var11 == null || var11 == 0) {
            // jump to target [offset 76]
        }
        g$l0 var15 = this.c.j("Nothing to render. Document is empty.".e);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 39]
        }
        if ((var15 instanceof g$f1) != null && (var15 instanceof g$f1) != 0) {
            // jump to target [offset 3]
        }
        if (var15.p != null && var15.p != 0) {
            // jump to target [offset 25]
        }
        new StringBuilder("View element with id \"");
        StringBuilder var26 = new StringBuilder("View element with id \"").append("Nothing to render. Document is empty.".e);
        StringBuilder var27 = new StringBuilder("View element with id \"").append("\" is missing a viewBox attribute.");
        String var28 = new StringBuilder("View element with id \"").toString();
        int var29 = Log.w("SVGAndroidRenderer", var28);
        return;
        new StringBuilder("View element with id \"");
        StringBuilder var32 = new StringBuilder("View element with id \"").append(new StringBuilder("View element with id \"").e);
        StringBuilder var33 = new StringBuilder("View element with id \"").append("\" not found.");
        String var34 = new StringBuilder("View element with id \"").toString();
        int var35 = Log.w("SVGAndroidRenderer", var34);
        return;
        boolean var37 = new StringBuilder("View element with id \"").e();
        if (var37 == null || var37 == 0) {
            // jump to target [offset 6]
        }
        boolean var41 = new StringBuilder("View element with id \"").b();
        if (var41 == null || var41 == 0) {
            // jump to target [offset 5]
        }
        boolean var45 = new StringBuilder("View element with id \"").a();
        if (var45 == null || var45 == 0) {
            // jump to target [offset 7]
        }
        var34.a(new StringBuilder("View element with id \"").a);
        boolean var50 = new StringBuilder("View element with id \"").c();
        if (var50 == null || var50 == 0) {
            // jump to target [offset 17]
        }
        new b$q();
        this.h = new b$q();
        g$l0 var56 = var34.j(new StringBuilder("View element with id \"").c);
        new b$q().a = var56;
        this.N0();
        this.u(var5);
        this.S0();
        new g$b(new StringBuilder("View element with id \"").f);
        if (var5.s == null || var5.s == 0) {
            // jump to target [offset 10]
        }
        float var65 = var5.s.d(this, new g$b(new StringBuilder("View element with id \"").f).c);
        new g$b(new StringBuilder("View element with id \"").f).c = var65;
        if (var5.t == null || var5.t == 0) {
            // jump to target [offset 10]
        }
        float var70 = var5.t.d(this, new g$b(new StringBuilder("View element with id \"").f).d);
        new g$b(new StringBuilder("View element with id \"").f).d = var70;
        this.z0(var5, new g$b(new StringBuilder("View element with id \"").f), new StringBuilder("View element with id \"").d, var5.o);
        this.R0();
        boolean var74 = new StringBuilder("View element with id \"").a();
        if (var74 == null || var74 == 0) {
            // jump to target [offset 5]
        }
        var34.b();
        return;
        g.i("renderOptions shouldn't be null");
        return;
    }

    public float Q() {
        float var1 = this.d.d.getTextSize();
        return var1;
    }

    public float R() {
        float var1 = this.d.d.getTextSize();
        return var1;
    }

    public g$b S() {
        if (this.d.g == null || this.d.g == 0) {
            // jump to target [offset 3]
        }
        return this.d.g;
        return this.d.f;
    }

    public float T() {
        return this.b;
    }
}
