// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k9.k (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k9;

import android.graphics.Matrix;
import java.io.InputStream;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.xml.sax.Attributes;

class k {

    private g a;
    private g$j0 b;
    private boolean c;
    private int d;
    private boolean e;
    private k$h f;
    private StringBuilder g;
    private boolean h;
    private StringBuilder i;

    public k() {
        new Object();
        new Object().a = 0;
        new Object().b = 0;
        new Object().c = 0;
        new Object().e = 0;
        new Object().f = 0;
        new Object().g = 0;
        new Object().h = 0;
        new Object().i = 0;
        return;
    }

    private void A(g$d p0, Attributes p1) {
        int var1 = p1.getLength();
        if (0 >= var1) {
            // jump to target [offset 65]
        }
        String var5 = p1.getValue(0);
        String var6 = var5.trim();
        String var7 = p1.getLocalName(0);
        k$g var8 = k$g.c(var7);
        int var9 = var8.ordinal();
        g$p var10 = k.o0(var6);
        p0.q = var10;
        boolean var12 = var10.g();
        if (var12 != null && var12 != 0) {
            // jump to target [offset 3]
        }
        i.j("Invalid <circle> element. r cannot be negative");
        return;
        g$p var18 = k.o0(var12);
        "Invalid <circle> element. r cannot be negative".p = var18;
        g$p var20 = k.o0(var18);
        "Invalid <circle> element. r cannot be negative".o = var20;
        return;
    }

    private static Set A0(String p0) {
        new k$i(p0);
        new HashSet();
        boolean var3 = new k$i(p0).h();
        if (var3 != null && var3 != 0) {
            // jump to target [offset 13]
        }
        String var7 = new k$i(p0).r();
        boolean var8 = new HashSet().add(var7);
        new k$i(p0).A();
        return new HashSet();
    }

    private void B(g$e p0, Attributes p1) {
        int var1 = p1.getLength();
        if (0 >= var1) {
            // jump to target [offset 64]
        }
        String var5 = p1.getValue(0);
        String var6 = var5.trim();
        String var7 = p1.getLocalName(0);
        k$g var8 = k$g.c(var7);
        int var9 = var8.ordinal();
        if (k$a.b[idx] == 38) {
            // jump to target [offset 3]
        }
        boolean var13 = "objectBoundingBox".equals(var6);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 7]
        }
        p0.p = Boolean.FALSE;
        boolean var18 = "userSpaceOnUse".equals(Boolean.FALSE);
        if (var18 == null || var18 == 0) {
            // jump to target [offset 9]
        }
        p0.p = Boolean.TRUE;
        i.j("Invalid value for attribute clipPathUnits");
        return;
    }

    private static g$p[] B0(String p0) {
        new k$i(p0);
        new k$i(p0).A();
        boolean var3 = new k$i(p0).h();
        if (var3 == null || var3 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        g$p var8 = new k$i(p0).p();
        if (var8 != null && var8 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var13 = var8.g();
        if (var13 == null || var13 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        float var18 = var8.a();
        new ArrayList();
        boolean var20 = new ArrayList().add(var8);
        boolean var21 = new k$i(p0).h();
        if (var21 != null && var21 != 0) {
            // jump to target [offset 28]
        }
        boolean var25 = new k$i(p0).z();
        g$p var26 = new k$i(p0).p();
        if (var26 != null && var26 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var31 = var26.g();
        if (var31 == null || var31 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var36 = new ArrayList().add(var26);
        float var37 = var26.a();
        if (0 != null && 0 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        int var42 = new ArrayList().size();
        Object[] var43 = new ArrayList().toArray(new g$p[var42]);
        return var43;
    }

    private void C(g$g0 p0, Attributes p1) {
        int var1 = p1.getLength();
        if (0 >= var1) {
            // jump to target [offset 79]
        }
        String var5 = p1.getValue(0);
        String var6 = var5.trim();
        String var7 = p1.getLocalName(0);
        k$g var8 = k$g.c(var7);
        int var9 = var8.ordinal();
        List var10 = k.i0(var6);
        if (var10 == null || var10 == 0) {
            // jump to target [offset 6]
        }
        new HashSet(var10);
        new HashSet(0);
        p0.e(new HashSet(0));
        Set var17 = k.A0(var10);
        p0.c(var17);
        Set var19 = k.F0(var17);
        p0.l(var19);
        p0.j(var19);
        Set var22 = k.z0(var19);
        p0.g(var22);
        return;
    }

    private static g$e0$c C0(String p0) {
        boolean var1 = "butt".equals(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 5]
        }
        return g$e0$c.q;
        boolean var6 = "round".equals(g$e0$c.q);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 5]
        }
        return g$e0$c.X;
        boolean var11 = "square".equals(g$e0$c.X);
        if (var11 == null || var11 == 0) {
            // jump to target [offset 5]
        }
        return g$e0$c.Y;
        return 0;
    }

    private void D(g$l0 p0, Attributes p1) {
        int var1 = p1.getLength();
        if (0 >= var1) {
            // jump to target [offset 90]
        }
        String var5 = p1.getQName(0);
        boolean var6 = var5.equals("id");
        if (var6 != null && var6 != 0) {
            // jump to target [offset 68]
        }
        boolean var10 = var5.equals("xml:id");
        if (var10 == null || var10 == 0) {
            // jump to target [offset 3]
        }
        boolean var14 = var5.equals("xml:space");
        if (var14 == null || var14 == 0) {
            // jump to target [offset 48]
        }
        String var18 = p1.getValue(0);
        String var19 = var18.trim();
        boolean var20 = "default".equals(var19);
        if (var20 == null || var20 == 0) {
            // jump to target [offset 7]
        }
        p0.d = Boolean.FALSE;
        return;
        boolean var26 = "preserve".equals(Boolean.FALSE);
        if (var26 == null || var26 == 0) {
            // jump to target [offset 7]
        }
        p0.d = Boolean.TRUE;
        return;
        String var32 = e.a("Invalid value for \"xml:space\" attribute: ", Boolean.TRUE);
        new j(var32);
        throw new j(var32);
        String var35 = var32.getValue("Invalid value for \"xml:space\" attribute: ");
        String var36 = var35.trim();
        new j(var32).c = var36;
        return;
    }

    private static g$e0$d D0(String p0) {
        boolean var1 = "miter".equals(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 5]
        }
        return g$e0$d.q;
        boolean var6 = "round".equals(g$e0$d.q);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 5]
        }
        return g$e0$d.X;
        boolean var11 = "bevel".equals(g$e0$d.X);
        if (var11 == null || var11 == 0) {
            // jump to target [offset 5]
        }
        return g$e0$d.Y;
        return 0;
    }

    private void E(g$i p0, Attributes p1) {
        int var1 = p1.getLength();
        if (0 >= var1) {
            // jump to target [offset 83]
        }
        String var5 = p1.getValue(0);
        String var6 = var5.trim();
        String var7 = p1.getLocalName(0);
        k$g var8 = k$g.c(var7);
        int var9 = var8.ordinal();
        g$p var10 = k.o0(var6);
        p0.p = var10;
        g$p var12 = k.o0(var10);
        p0.o = var12;
        g$p var14 = k.o0(var12);
        p0.r = var14;
        boolean var16 = var14.g();
        if (var16 != null && var16 != 0) {
            // jump to target [offset 3]
        }
        i.j("Invalid <ellipse> element. ry cannot be negative");
        return;
        g$p var22 = k.o0(var16);
        "Invalid <ellipse> element. ry cannot be negative".q = var22;
        boolean var24 = var22.g();
        if (var24 != null && var24 != 0) {
            // jump to target [offset 5]
        }
        i.j("Invalid <ellipse> element. rx cannot be negative");
        return;
    }

    private static void E0(g$l0 p0, String p1) {
        String var1 = p1.replaceAll("/\\*.*?\\*/", "");
        new k$i(var1);
        String var3 = new k$i(var1).s(58);
        new k$i(var1).A();
        boolean var5 = new k$i(var1).f(58);
        if (var5 != null && var5 != 0) {
            // jump to target [offset 3]
        }
        new k$i(var1).A();
        String var10 = new k$i(var1).u(59);
        if (var10 != null && var10 != 0) {
            // jump to target [offset 3]
        }
        return;
        new k$i(var1).A();
        boolean var16 = new k$i(var1).h();
        if (var16 != null && var16 != 0) {
            // jump to target [offset 8]
        }
        boolean var20 = new k$i(var1).f(59);
        if (var20 == null || var20 == 0) {
            // jump to target [offset -41]
        }
        if (p0.f != null && p0.f != 0) {
            // jump to target [offset 9]
        }
        new g$e0();
        p0.f = new g$e0();
        k.S0(new g$e0(), var3, var10);
        new k$i(var1).A();
    }

    private void F(g$j p0, Attributes p1) {
        int var1 = p1.getLength();
        if (0 >= var1) {
            // jump to target [offset 122]
        }
        String var5 = p1.getValue(0);
        String var6 = var5.trim();
        String var7 = p1.getLocalName(0);
        k$g var8 = k$g.c(var7);
        int var9 = var8.ordinal();
        if (k$a.b[idx] == 6) {
            // jump to target [offset 66]
        }
        g$k var13 = g$k.valueOf(var6);
        p0.k = var13;
        String var15 = e.b("Invalid spreadMethod attribute. \"", var6, "\" is not a valid value.");
        new j(var15);
        throw new j(var15);
        Matrix var18 = this.J0(var6);
        new j(var15).j = var18;
        boolean var20 = "objectBoundingBox".equals(var18);
        if (var20 == null || var20 == 0) {
            // jump to target [offset 7]
        }
        new j(var15).i = Boolean.FALSE;
        boolean var25 = "userSpaceOnUse".equals(Boolean.FALSE);
        if (var25 == null || var25 == 0) {
            // jump to target [offset 7]
        }
        new j(var15).i = Boolean.TRUE;
        i.j("Invalid value for attribute gradientUnits");
        return;
        String var32 = var15.getURI("\" is not a valid value.");
        boolean var33 = "".equals(var32);
        if (var33 != null && var33 != 0) {
            // jump to target [offset 14]
        }
        String var37 = var15.getURI("\" is not a valid value.");
        boolean var38 = "http://www.w3.org/1999/xlink".equals(var37);
        if (var38 == null || var38 == 0) {
            // jump to target [offset 4]
        }
        "Invalid value for attribute gradientUnits".l = Boolean.TRUE;
        return;
    }

    private static Set F0(String p0) {
        new k$i(p0);
        new HashSet();
        boolean var3 = new k$i(p0).h();
        if (var3 != null && var3 != 0) {
            // jump to target [offset 38]
        }
        String var7 = new k$i(p0).r();
        int var8 = var7.indexOf(45);
        if (var8 == -1) {
            // jump to target [offset 7]
        }
        String var12 = var7.substring(0, var8);
        new Locale(var12, "", "");
        String var14 = new Locale(var12, "", "").getLanguage();
        boolean var15 = new HashSet().add(var14);
        new k$i(p0).A();
        return new HashSet();
    }

    private void G(g$o p0, Attributes p1) {
        int var1 = p1.getLength();
        if (0 >= var1) {
            // jump to target [offset 131]
        }
        String var5 = p1.getValue(0);
        String var6 = var5.trim();
        String var7 = p1.getLocalName(0);
        k$g var8 = k$g.c(var7);
        int var9 = var8.ordinal();
        if (k$a.b[idx] == 1) {
            // jump to target [offset 94]
        }
        if (k$a.b[idx] == 2) {
            // jump to target [offset 84]
        }
        if (k$a.b[idx] == 3) {
            // jump to target [offset 62]
        }
        if (k$a.b[idx] == 4) {
            // jump to target [offset 40]
        }
        if (k$a.b[idx] == 6) {
            // jump to target [offset 10]
        }
        if (k$a.b[idx] == 7) {
            // jump to target [offset 3]
        }
        k.w0(p0, var6);
        String var29 = p1.getURI(0);
        boolean var30 = "".equals(var29);
        if (var30 != null && var30 != 0) {
            // jump to target [offset 14]
        }
        String var34 = p1.getURI(0);
        boolean var35 = "http://www.w3.org/1999/xlink".equals(var34);
        if (var35 == null || var35 == 0) {
            // jump to target [offset 56]
        }
        p0.p = var6;
        g$p var40 = k.o0(var6);
        p0.t = var40;
        boolean var42 = var40.g();
        if (var42 != null && var42 != 0) {
            // jump to target [offset 3]
        }
        i.j("Invalid <use> element. height cannot be negative");
        return;
        g$p var48 = k.o0(var42);
        "Invalid <use> element. height cannot be negative".s = var48;
        boolean var50 = var48.g();
        if (var50 != null && var50 != 0) {
            // jump to target [offset 3]
        }
        i.j("Invalid <use> element. width cannot be negative");
        return;
        g$p var56 = k.o0(var50);
        "Invalid <use> element. width cannot be negative".r = var56;
        g$p var58 = k.o0(var56);
        "Invalid <use> element. width cannot be negative".q = var58;
        return;
    }

    private static g$e0$f G0(String p0) {
        Class var1 = p0.getClass();
        int var2 = p0.hashCode();
        boolean var3 = p0.equals("start");
        if (var3 != null && var3 != 0) {
            // jump to target [offset 3]
        }
        boolean var7 = var3.equals("end");
        if (var7 != null && var7 != 0) {
            // jump to target [offset 3]
        }
        boolean var11 = var7.equals("middle");
        if (var11 != null && var11 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        return g$e0$f.q;
        return g$e0$f.Y;
        return g$e0$f.X;
    }

    private void H(g$q p0, Attributes p1) {
        int var1 = p1.getLength();
        if (0 >= var1) {
            // jump to target [offset 60]
        }
        String var5 = p1.getValue(0);
        String var6 = var5.trim();
        String var7 = p1.getLocalName(0);
        k$g var8 = k$g.c(var7);
        int var9 = var8.ordinal();
        g$p var10 = k.o0(var6);
        p0.r = var10;
        g$p var12 = k.o0(var10);
        p0.q = var12;
        g$p var14 = k.o0(var12);
        p0.p = var14;
        g$p var16 = k.o0(var14);
        p0.o = var16;
        return;
    }

    private static g$e0$g H0(String p0) {
        Class var1 = p0.getClass();
        int var2 = p0.hashCode();
        boolean var3 = p0.equals("overline");
        if (var3 != null && var3 != 0) {
            // jump to target [offset 3]
        }
        boolean var7 = var3.equals("blink");
        if (var7 != null && var7 != 0) {
            // jump to target [offset 3]
        }
        boolean var11 = var7.equals("none");
        if (var11 != null && var11 != 0) {
            // jump to target [offset 3]
        }
        boolean var15 = var11.equals("underline");
        if (var15 != null && var15 != 0) {
            // jump to target [offset 3]
        }
        boolean var19 = var15.equals("line-through");
        if (var19 != null && var19 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        return g$e0$g.Y;
        return g$e0$g.n0;
        return g$e0$g.q;
        return g$e0$g.X;
        return g$e0$g.Z;
    }

    private void I(g$m0 p0, Attributes p1) {
        int var1 = p1.getLength();
        if (0 >= var1) {
            // jump to target [offset 60]
        }
        String var5 = p1.getValue(0);
        String var6 = var5.trim();
        String var7 = p1.getLocalName(0);
        k$g var8 = k$g.c(var7);
        int var9 = var8.ordinal();
        g$p var10 = k.o0(var6);
        p0.p = var10;
        g$p var12 = k.o0(var10);
        p0.o = var12;
        g$p var14 = k.o0(var12);
        p0.n = var14;
        g$p var16 = k.o0(var14);
        p0.m = var16;
        return;
    }

    private static g$e0$h I0(String p0) {
        Class var1 = p0.getClass();
        boolean var2 = p0.equals("ltr");
        if (var2 != null && var2 != 0) {
            // jump to target [offset 15]
        }
        boolean var6 = p0.equals("rtl");
        if (var6 != null && var6 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        return g$e0$h.X;
        return g$e0$h.q;
    }

    private void J(g$r p0, Attributes p1) {
        int var1 = p1.getLength();
        if (0 >= var1) {
            // jump to target [offset 143]
        }
        String var5 = p1.getValue(0);
        String var6 = var5.trim();
        String var7 = p1.getLocalName(0);
        k$g var8 = k$g.c(var7);
        int var9 = var8.ordinal();
        boolean var10 = "auto".equals(var6);
        if (var10 == null || var10 == 0) {
            // jump to target [offset 11]
        }
        Float var14 = Float.valueOf(2143289344);
        p0.v = var14;
        float var16 = k.f0(var14);
        Float var17 = Float.valueOf(var16);
        p0.v = var17;
        boolean var19 = "strokeWidth".equals(var17);
        if (var19 == null || var19 == 0) {
            // jump to target [offset 5]
        }
        p0.q = 0;
        boolean var24 = "userSpaceOnUse".equals(var17);
        if (var24 == null || var24 == 0) {
            // jump to target [offset 6]
        }
        p0.q = 1;
        i.j("Invalid value for attribute markerUnits");
        return;
        g$p var31 = k.o0(1);
        "Invalid value for attribute markerUnits".u = var31;
        boolean var33 = var31.g();
        if (var33 != null && var33 != 0) {
            // jump to target [offset 3]
        }
        i.j("Invalid <marker> element. markerHeight cannot be negative");
        return;
        g$p var39 = k.o0(var33);
        "Invalid <marker> element. markerHeight cannot be negative".t = var39;
        boolean var41 = var39.g();
        if (var41 != null && var41 != 0) {
            // jump to target [offset 3]
        }
        i.j("Invalid <marker> element. markerWidth cannot be negative");
        return;
        g$p var47 = k.o0(var41);
        "Invalid <marker> element. markerWidth cannot be negative".s = var47;
        g$p var49 = k.o0(var47);
        "Invalid <marker> element. markerWidth cannot be negative".r = var49;
        return;
    }

    private Matrix J0(String p0) {
        new Matrix();
        new k$i(p0);
        new k$i(p0).A();
        boolean var4 = new k$i(p0).h();
        if (var4 != null && var4 != 0) {
            // jump to target [offset 509]
        }
        String var8 = new k$i(p0).o();
        if (var8 == null || var8 == 0) {
            // jump to target [offset 491]
        }
        int var12 = var8.hashCode();
        boolean var13 = var8.equals("translate");
        if (var13 != null && var13 != 0) {
            // jump to target [offset 3]
        }
        boolean var17 = var8.equals("skewY");
        if (var17 != null && var17 != 0) {
            // jump to target [offset 3]
        }
        boolean var21 = var8.equals("skewX");
        if (var21 != null && var21 != 0) {
            // jump to target [offset 3]
        }
        boolean var25 = var8.equals("scale");
        if (var25 != null && var25 != 0) {
            // jump to target [offset 3]
        }
        boolean var29 = var8.equals("rotate");
        if (var29 != null && var29 != 0) {
            // jump to target [offset 3]
        }
        boolean var33 = var8.equals("matrix");
        if (var33 != null && var33 != 0) {
            // jump to target [offset 3]
        }
        String var37 = e.b("Invalid transform list fn: ", var8, ")");
        new j(var37);
        throw new j(var37);
        ")".A();
        float var41 = ")".n();
        float var42 = ")".x();
        ")".A();
        boolean var44 = Float.isNaN(var41);
        if (var44 != null && var44 != 0) {
            // jump to target [offset 24]
        }
        boolean var48 = ")".f(41);
        if (var48 == null || var48 == 0) {
            // jump to target [offset 18]
        }
        boolean var52 = Float.isNaN(var42);
        if (var52 == null || var52 == 0) {
            // jump to target [offset 7]
        }
        boolean var56 = var37.preTranslate(var41, 0);
        boolean var57 = var37.preTranslate(var41, var42);
        String var58 = e.a("Invalid transform list: ", new j(var37));
        new j(var58);
        throw new j(var58);
        ")".A();
        float var62 = ")".n();
        ")".A();
        boolean var64 = Float.isNaN(var62);
        if (var64 != null && var64 != 0) {
            // jump to target [offset 23]
        }
        boolean var68 = ")".f(41);
        if (var68 == null || var68 == 0) {
            // jump to target [offset 17]
        }
        double var72 = Math.toRadians(var68, var52);
        double var73 = Math.tan(var72, var52);
        boolean var74 = new j(var58).preSkew(0, var62);
        String var75 = e.a("Invalid transform list: ", var58);
        new j(var75);
        throw new j(var75);
        ")".A();
        float var79 = ")".n();
        ")".A();
        boolean var81 = Float.isNaN(var79);
        if (var81 != null && var81 != 0) {
            // jump to target [offset 23]
        }
        boolean var85 = ")".f(41);
        if (var85 == null || var85 == 0) {
            // jump to target [offset 17]
        }
        double var89 = Math.toRadians(var85, var52);
        double var90 = Math.tan(var89, var52);
        boolean var91 = new j(var75).preSkew(var79, 0);
        String var92 = e.a("Invalid transform list: ", var75);
        new j(var92);
        throw new j(var92);
        ")".A();
        float var96 = ")".n();
        float var97 = ")".x();
        ")".A();
        boolean var99 = Float.isNaN(var96);
        if (var99 != null && var99 != 0) {
            // jump to target [offset 24]
        }
        boolean var103 = ")".f(41);
        if (var103 == null || var103 == 0) {
            // jump to target [offset 18]
        }
        boolean var107 = Float.isNaN(var97);
        if (var107 == null || var107 == 0) {
            // jump to target [offset 7]
        }
        boolean var111 = new j(var92).preScale(var96, var96);
        boolean var112 = new j(var92).preScale(var96, var97);
        String var113 = e.a("Invalid transform list: ", var92);
        new j(var113);
        throw new j(var113);
        ")".A();
        float var117 = ")".n();
        float var118 = ")".x();
        float var119 = ")".x();
        ")".A();
        // ... (91 additional opcodes)
    }

    private void K(g$s p0, Attributes p1) {
        int var1 = p1.getLength();
        if (0 >= var1) {
            // jump to target [offset 163]
        }
        String var5 = p1.getValue(0);
        String var6 = var5.trim();
        String var7 = p1.getLocalName(0);
        k$g var8 = k$g.c(var7);
        int var9 = var8.ordinal();
        if (k$a.b[idx] == 1) {
            // jump to target [offset 126]
        }
        if (k$a.b[idx] == 2) {
            // jump to target [offset 116]
        }
        if (k$a.b[idx] == 3) {
            // jump to target [offset 94]
        }
        if (k$a.b[idx] == 4) {
            // jump to target [offset 72]
        }
        if (k$a.b[idx] == 43) {
            // jump to target [offset 36]
        }
        if (k$a.b[idx] == 44) {
            // jump to target [offset 4]
        }
        boolean var28 = "objectBoundingBox".equals(var6);
        if (var28 == null || var28 == 0) {
            // jump to target [offset 7]
        }
        p0.p = Boolean.FALSE;
        boolean var33 = "userSpaceOnUse".equals(Boolean.FALSE);
        if (var33 == null || var33 == 0) {
            // jump to target [offset 7]
        }
        p0.p = Boolean.TRUE;
        i.j("Invalid value for attribute maskContentUnits");
        return;
        boolean var40 = "objectBoundingBox".equals(Boolean.TRUE);
        if (var40 == null || var40 == 0) {
            // jump to target [offset 7]
        }
        "Invalid value for attribute maskContentUnits".o = Boolean.FALSE;
        boolean var45 = "userSpaceOnUse".equals(Boolean.FALSE);
        if (var45 == null || var45 == 0) {
            // jump to target [offset 7]
        }
        "Invalid value for attribute maskContentUnits".o = Boolean.TRUE;
        i.j("Invalid value for attribute maskUnits");
        return;
        g$p var52 = k.o0(Boolean.TRUE);
        "Invalid value for attribute maskUnits".t = var52;
        boolean var54 = var52.g();
        if (var54 != null && var54 != 0) {
            // jump to target [offset 3]
        }
        i.j("Invalid <mask> element. height cannot be negative");
        return;
        g$p var60 = k.o0(var54);
        "Invalid <mask> element. height cannot be negative".s = var60;
        boolean var62 = var60.g();
        if (var62 != null && var62 != 0) {
            // jump to target [offset 3]
        }
        i.j("Invalid <mask> element. width cannot be negative");
        return;
        g$p var68 = k.o0(var62);
        "Invalid <mask> element. width cannot be negative".r = var68;
        g$p var70 = k.o0(var68);
        "Invalid <mask> element. width cannot be negative".q = var70;
        return;
    }

    private void K0(InputStream p0) {
        int var1 = Log.d("SVGParser", "Falling back to SAX parser");
        SAXParserFactory var2 = SAXParserFactory.newInstance();
        var2.setFeature("http://xml.org/sax/features/external-general-entities", 0);
        var2.setFeature("http://xml.org/sax/features/external-parameter-entities", 0);
        SAXParser var5 = var2.newSAXParser();
        XMLReader var6 = var5.getXMLReader();
        new k$f(this, 0);
        var6.setContentHandler(new k$f(this, 0));
        var6.setProperty("http://xml.org/sax/properties/lexical-handler", new k$f(this, 0));
        new InputSource(p0);
        var6.parse(new InputSource(p0));
        return;
        new j("Stream error", p0);
        throw new j("Stream error", p0);
        new j("SVG parse error", p0);
        throw new j("SVG parse error", p0);
        new j("XML parser problem", p0);
        throw new j("XML parser problem", p0);
    }

    private void L(g$v p0, Attributes p1) {
        int var1 = p1.getLength();
        if (0 >= var1) {
            // jump to target [offset 70]
        }
        String var5 = p1.getValue(0);
        String var6 = var5.trim();
        String var7 = p1.getLocalName(0);
        k$g var8 = k$g.c(var7);
        int var9 = var8.ordinal();
        if (k$a.b[idx] == 8) {
            // jump to target [offset 33]
        }
        if (k$a.b[idx] == 9) {
            // jump to target [offset 3]
        }
        float var16 = k.f0(var6);
        Float var17 = Float.valueOf(var16);
        p0.p = var17;
        float var19 = var17.floatValue();
        if (var19 < 0) {
            // jump to target [offset 3]
        }
        i.j("Invalid <path> element. pathLength cannot be negative");
        return;
        g$w var25 = k.u0(var19);
        "Invalid <path> element. pathLength cannot be negative".o = var25;
        return;
    }

    private void L0(InputStream p0, boolean p1) {
        XmlPullParser var1 = Xml.newPullParser();
        new k$j(this, var1);
        var1.setFeature("http://xmlpull.org/v1/doc/features.html#process-docdecl", 0);
        var1.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", 1);
        var1.setInput(p0, 0);
        int var6 = var1.getEventType();
        if (var6 == 1) {
            // jump to target [offset 243]
        }
        if (var6 == null || var6 == 0) {
            // jump to target [offset 232]
        }
        if (var6 == 8) {
            // jump to target [offset 181]
        }
        if (var6 == 10) {
            // jump to target [offset 137]
        }
        if (var6 == 2) {
            // jump to target [offset 88]
        }
        if (var6 == 3) {
            // jump to target [offset 40]
        }
        if (var6 == 4) {
            // jump to target [offset 22]
        }
        if (var6 == 5) {
            // jump to target [offset 4]
        }
        String var31 = var1.getText();
        this.c1(var31);
        char[] var33 = var1.getTextCharacters(new int[2]);
        this.e1(var33, new int[2][idx], new int[2][idx]);
        String var35 = var1.getName();
        String var36 = var1.getPrefix();
        if (var36 == null || var36 == 0) {
            // jump to target [offset 24]
        }
        new StringBuilder();
        String var41 = var1.getPrefix();
        StringBuilder var42 = new StringBuilder().append(var41);
        StringBuilder var43 = new StringBuilder().append(var33);
        StringBuilder var44 = new StringBuilder().append(var35);
        String var45 = new StringBuilder().toString();
        String var46 = var1.getNamespace();
        String var47 = var1.getName();
        this.p(var46, var47, var45);
        String var49 = var1.getName();
        String var50 = var1.getPrefix();
        if (var50 == null || var50 == 0) {
            // jump to target [offset 24]
        }
        new StringBuilder();
        String var55 = var1.getPrefix();
        StringBuilder var56 = new StringBuilder().append(var55);
        StringBuilder var57 = new StringBuilder().append(var46);
        StringBuilder var58 = new StringBuilder().append(var49);
        String var59 = new StringBuilder().toString();
        String var60 = var1.getNamespace();
        String var61 = var1.getName();
        this.X0(var60, var61, var59, new k$j(this, var1));
        if (p1 == null || p1 == 0) {
            // jump to target [offset 88]
        }
        g$f0 var66 = this.a.m();
        if (var66 != null && var66 != 0) {
            // jump to target [offset 80]
        }
        String var70 = var1.getText();
        boolean var71 = var70.contains("<!ENTITY ");
        if (var71 == null || var71 == 0) {
            // jump to target [offset 68]
        }
        int var75 = Log.d(var61, "Switching to SAX parser to process entities");
        p0.reset();
        this.K0(p0);
        return;
        int var79 = Log.w(var61, "Detected internal entity definitions, but could not parse them.");
        return;
        new StringBuilder();
        StringBuilder var82 = new StringBuilder().append("PROC INSTR: ");
        String var83 = var1.getText();
        StringBuilder var84 = new StringBuilder().append(var83);
        String var85 = new StringBuilder().toString();
        int var86 = Log.d(var61, var85);
        String var87 = var1.getText();
        new k$i(var87);
        String var89 = new k$i(var87).r();
        Map var90 = this.x0(new k$i(var87));
        this.r(var89, var90);
        this.W0();
        int var93 = var1.nextToken();
        this.o();
        return;
        new j("Stream error", "Detected internal entity definitions, but could not parse them.");
        throw new j("Stream error", "Detected internal entity definitions, but could not parse them.");
        new j("XML parser problem", "Detected internal entity definitions, but could not parse them.");
        throw new j("XML parser problem", "Detected internal entity definitions, but could not parse them.");
    }

    private void M(g$y p0, Attributes p1) {
        int var1 = p1.getLength();
        if (0 >= var1) {
            // jump to target [offset 198]
        }
        String var5 = p1.getValue(0);
        String var6 = var5.trim();
        String var7 = p1.getLocalName(0);
        k$g var8 = k$g.c(var7);
        int var9 = var8.ordinal();
        if (k$a.b[idx] == 1) {
            // jump to target [offset 161]
        }
        if (k$a.b[idx] == 2) {
            // jump to target [offset 151]
        }
        if (k$a.b[idx] == 3) {
            // jump to target [offset 129]
        }
        if (k$a.b[idx] == 4) {
            // jump to target [offset 107]
        }
        if (k$a.b[idx] == 6) {
            // jump to target [offset 77]
        }
        Matrix var25 = this.J0(var6);
        p0.s = var25;
        boolean var27 = "objectBoundingBox".equals(var25);
        if (var27 == null || var27 == 0) {
            // jump to target [offset 8]
        }
        p0.r = Boolean.FALSE;
        boolean var32 = "userSpaceOnUse".equals(Boolean.FALSE);
        if (var32 == null || var32 == 0) {
            // jump to target [offset 8]
        }
        p0.r = Boolean.TRUE;
        i.j("Invalid value for attribute patternContentUnits");
        return;
        boolean var39 = "objectBoundingBox".equals(Boolean.TRUE);
        if (var39 == null || var39 == 0) {
            // jump to target [offset 7]
        }
        "Invalid value for attribute patternContentUnits".q = Boolean.FALSE;
        boolean var44 = "userSpaceOnUse".equals(Boolean.FALSE);
        if (var44 == null || var44 == 0) {
            // jump to target [offset 7]
        }
        "Invalid value for attribute patternContentUnits".q = Boolean.TRUE;
        i.j("Invalid value for attribute patternUnits");
        return;
        String var51 = p1.getURI(0);
        boolean var52 = "".equals(var51);
        if (var52 != null && var52 != 0) {
            // jump to target [offset 14]
        }
        String var56 = p1.getURI(0);
        boolean var57 = "http://www.w3.org/1999/xlink".equals(var56);
        if (var57 == null || var57 == 0) {
            // jump to target [offset 56]
        }
        "Invalid value for attribute patternUnits".x = Boolean.TRUE;
        g$p var62 = k.o0(Boolean.TRUE);
        "Invalid value for attribute patternUnits".w = var62;
        boolean var64 = var62.g();
        if (var64 != null && var64 != 0) {
            // jump to target [offset 3]
        }
        i.j("Invalid <pattern> element. height cannot be negative");
        return;
        g$p var70 = k.o0(var64);
        "Invalid <pattern> element. height cannot be negative".v = var70;
        boolean var72 = var70.g();
        if (var72 != null && var72 != 0) {
            // jump to target [offset 3]
        }
        i.j("Invalid <pattern> element. width cannot be negative");
        return;
        g$p var78 = k.o0(var72);
        "Invalid <pattern> element. width cannot be negative".u = var78;
        g$p var80 = k.o0(var78);
        "Invalid <pattern> element. width cannot be negative".t = var80;
        return;
    }

    private static g$e0$i M0(String p0) {
        Class var1 = p0.getClass();
        boolean var2 = p0.equals("none");
        if (var2 != null && var2 != 0) {
            // jump to target [offset 15]
        }
        boolean var6 = p0.equals("non-scaling-stroke");
        if (var6 != null && var6 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        return g$e0$i.X;
        return g$e0$i.q;
    }

    private void N(g$z p0, Attributes p1, String p2) {
        int var1 = p1.getLength();
        if (0 >= var1) {
            // jump to target [offset 144]
        }
        String var5 = p1.getLocalName(0);
        k$g var6 = k$g.c(var5);
        if (var6 != k$g.e1) {
            // jump to target [offset 128]
        }
        String var10 = p1.getValue(0);
        new k$i(var10);
        new ArrayList();
        new k$i(var10).A();
        boolean var14 = new k$i(var10).h();
        if (var14 != null && var14 != 0) {
            // jump to target [offset 69]
        }
        float var18 = new k$i(var10).n();
        boolean var19 = Float.isNaN(var18);
        if (var19 != null && var19 != 0) {
            // jump to target [offset 45]
        }
        boolean var23 = new k$i(var10).z();
        float var24 = new k$i(var10).n();
        boolean var25 = Float.isNaN(var24);
        if (var25 != null && var25 != 0) {
            // jump to target [offset 20]
        }
        boolean var29 = new k$i(var10).z();
        Float var30 = Float.valueOf(var18);
        boolean var31 = new ArrayList().add(var30);
        Float var32 = Float.valueOf(var24);
        boolean var33 = new ArrayList().add(var32);
        String var34 = e.b("Invalid <", p2, "> points attribute. There should be an even number of coordinates.");
        new j(var34);
        throw new j(var34);
        String var37 = e.b("Invalid <", p2, "> points attribute. Non-coordinate content found in list.");
        new j(var37);
        throw new j(var37);
        int var40 = new ArrayList().size();
        new j(var37).o = new float[var40];
        int var42 = new ArrayList().size();
        if (0 >= var42) {
            // jump to target [offset 22]
        }
        Object var46 = new ArrayList().get(0);
        float var47 = var46.floatValue();
        array[idx] = var47;
        return;
    }

    private static g$b N0(String p0) {
        new k$i(p0);
        new k$i(p0).A();
        float var3 = new k$i(p0).n();
        boolean var4 = new k$i(p0).z();
        float var5 = new k$i(p0).n();
        boolean var6 = new k$i(p0).z();
        float var7 = new k$i(p0).n();
        boolean var8 = new k$i(p0).z();
        float var9 = new k$i(p0).n();
        boolean var10 = Float.isNaN(var3);
        if (var10 != null && var10 != 0) {
            // jump to target [offset 48]
        }
        boolean var14 = Float.isNaN(var5);
        if (var14 != null && var14 != 0) {
            // jump to target [offset 42]
        }
        boolean var18 = Float.isNaN(var7);
        if (var18 != null && var18 != 0) {
            // jump to target [offset 36]
        }
        boolean var22 = Float.isNaN(var9);
        if (var22 != null && var22 != 0) {
            // jump to target [offset 30]
        }
        if (r4 < 0) {
            // jump to target [offset 19]
        }
        if (0 < 0) {
            // jump to target [offset 8]
        }
        new g$b(var3, var5, var7, var9);
        return new g$b(var3, var5, var7, var9);
        i.j("Invalid viewBox. height cannot be negative");
        return 0;
        i.j("Invalid viewBox. width cannot be negative");
        i.j("Invalid viewBox definition - should have four numbers");
    }

    private void O(g$q0 p0, Attributes p1) {
        int var1 = p1.getLength();
        if (0 >= var1) {
            // jump to target [offset 87]
        }
        String var5 = p1.getValue(0);
        String var6 = var5.trim();
        String var7 = p1.getLocalName(0);
        k$g var8 = k$g.c(var7);
        int var9 = var8.ordinal();
        if (k$a.b[idx] == 35) {
            // jump to target [offset 50]
        }
        if (k$a.b[idx] == 36) {
            // jump to target [offset 39]
        }
        g$p var16 = k.o0(var6);
        p0.o = var16;
        boolean var18 = var16.g();
        if (var18 != null && var18 != 0) {
            // jump to target [offset 3]
        }
        i.j("Invalid <radialGradient> element. r cannot be negative");
        return;
        g$p var24 = k.o0(var18);
        "Invalid <radialGradient> element. r cannot be negative".n = var24;
        g$p var26 = k.o0(var24);
        "Invalid <radialGradient> element. r cannot be negative".m = var26;
        g$p var28 = k.o0(var26);
        "Invalid <radialGradient> element. r cannot be negative".q = var28;
        g$p var30 = k.o0(var28);
        "Invalid <radialGradient> element. r cannot be negative".p = var30;
        return;
    }

    private void O0(Attributes p0) {
        this.l("<path>", new Object[0]);
        if (this.b == null || this.b == 0) {
            // jump to target [offset 36]
        }
        new g$v();
        new g$v().a = this.a;
        new g$v().b = this.b;
        this.D(new g$v(), p0);
        this.S(new g$v(), p0);
        this.W(new g$v(), p0);
        this.C(new g$v(), p0);
        this.L(new g$v(), p0);
        this.b.h(new g$v());
        return;
        i.j("Invalid document. Root element must be <svg>");
        return;
    }

    private void P(g$b0 p0, Attributes p1) {
        int var1 = p1.getLength();
        if (0 >= var1) {
            // jump to target [offset 140]
        }
        String var5 = p1.getValue(0);
        String var6 = var5.trim();
        String var7 = p1.getLocalName(0);
        k$g var8 = k$g.c(var7);
        int var9 = var8.ordinal();
        if (k$a.b[idx] == 1) {
            // jump to target [offset 103]
        }
        if (k$a.b[idx] == 2) {
            // jump to target [offset 93]
        }
        if (k$a.b[idx] == 3) {
            // jump to target [offset 71]
        }
        if (k$a.b[idx] == 4) {
            // jump to target [offset 49]
        }
        if (k$a.b[idx] == 10) {
            // jump to target [offset 26]
        }
        if (k$a.b[idx] == 11) {
            // jump to target [offset 3]
        }
        g$p var28 = k.o0(var6);
        p0.t = var28;
        boolean var30 = var28.g();
        if (var30 != null && var30 != 0) {
            // jump to target [offset 3]
        }
        i.j("Invalid <rect> element. ry cannot be negative");
        return;
        g$p var36 = k.o0(var30);
        "Invalid <rect> element. ry cannot be negative".s = var36;
        boolean var38 = var36.g();
        if (var38 != null && var38 != 0) {
            // jump to target [offset 3]
        }
        i.j("Invalid <rect> element. rx cannot be negative");
        return;
        g$p var44 = k.o0(var38);
        "Invalid <rect> element. rx cannot be negative".r = var44;
        boolean var46 = var44.g();
        if (var46 != null && var46 != 0) {
            // jump to target [offset 3]
        }
        i.j("Invalid <rect> element. height cannot be negative");
        return;
        g$p var52 = k.o0(var46);
        "Invalid <rect> element. height cannot be negative".q = var52;
        boolean var54 = var52.g();
        if (var54 != null && var54 != 0) {
            // jump to target [offset 3]
        }
        i.j("Invalid <rect> element. width cannot be negative");
        return;
        g$p var60 = k.o0(var54);
        "Invalid <rect> element. width cannot be negative".p = var60;
        g$p var62 = k.o0(var60);
        "Invalid <rect> element. width cannot be negative".o = var62;
        return;
    }

    private void P0(Attributes p0) {
        this.l("<pattern>", new Object[0]);
        if (this.b == null || this.b == 0) {
            // jump to target [offset 38]
        }
        new g$y();
        new g$y().a = this.a;
        new g$y().b = this.b;
        this.D(new g$y(), p0);
        this.S(new g$y(), p0);
        this.C(new g$y(), p0);
        this.Y(new g$y(), p0);
        this.M(new g$y(), p0);
        this.b.h(new g$y());
        this.b = new g$y();
        return;
        i.j("Invalid document. Root element must be <svg>");
        return;
    }

    private void Q(g$f0 p0, Attributes p1) {
        int var1 = p1.getLength();
        if (0 >= var1) {
            // jump to target [offset 99]
        }
        String var5 = p1.getValue(0);
        String var6 = var5.trim();
        String var7 = p1.getLocalName(0);
        k$g var8 = k$g.c(var7);
        int var9 = var8.ordinal();
        if (k$a.b[idx] == 1) {
            // jump to target [offset 63]
        }
        if (k$a.b[idx] == 2) {
            // jump to target [offset 53]
        }
        if (k$a.b[idx] == 3) {
            // jump to target [offset 31]
        }
        if (k$a.b[idx] == 4) {
            // jump to target [offset 9]
        }
        if (k$a.b[idx] == 5) {
            // jump to target [offset 3]
        }
        p0.u = var6;
        g$p var26 = k.o0(var6);
        p0.t = var26;
        boolean var28 = var26.g();
        if (var28 != null && var28 != 0) {
            // jump to target [offset 3]
        }
        i.j("Invalid <svg> element. height cannot be negative");
        return;
        g$p var34 = k.o0(var28);
        "Invalid <svg> element. height cannot be negative".s = var34;
        boolean var36 = var34.g();
        if (var36 != null && var36 != 0) {
            // jump to target [offset 3]
        }
        i.j("Invalid <svg> element. width cannot be negative");
        return;
        g$p var42 = k.o0(var36);
        "Invalid <svg> element. width cannot be negative".r = var42;
        g$p var44 = k.o0(var42);
        "Invalid <svg> element. width cannot be negative".q = var44;
        return;
    }

    private void Q0(Attributes p0) {
        this.l("<polygon>", new Object[0]);
        if (this.b == null || this.b == 0) {
            // jump to target [offset 38]
        }
        new g$a0();
        new g$a0().a = this.a;
        new g$a0().b = this.b;
        this.D(new g$a0(), p0);
        this.S(new g$a0(), p0);
        this.W(new g$a0(), p0);
        this.C(new g$a0(), p0);
        this.N(new g$a0(), p0, "polygon");
        this.b.h(new g$a0());
        return;
        i.j("Invalid document. Root element must be <svg>");
        return;
    }

    private void R(g$d0 p0, Attributes p1) {
        int var1 = p1.getLength();
        if (0 >= var1) {
            // jump to target [offset 40]
        }
        String var5 = p1.getValue(0);
        String var6 = var5.trim();
        String var7 = p1.getLocalName(0);
        k$g var8 = k$g.c(var7);
        int var9 = var8.ordinal();
        if (k$a.b[idx] == 37) {
            // jump to target [offset 3]
        }
        Float var13 = this.n0(var6);
        p0.h = var13;
        return;
    }

    private void R0(Attributes p0) {
        this.l("<polyline>", new Object[0]);
        if (this.b == null || this.b == 0) {
            // jump to target [offset 38]
        }
        new g$z();
        new g$z().a = this.a;
        new g$z().b = this.b;
        this.D(new g$z(), p0);
        this.S(new g$z(), p0);
        this.W(new g$z(), p0);
        this.C(new g$z(), p0);
        this.N(new g$z(), p0, "polyline");
        this.b.h(new g$z());
        return;
        i.j("Invalid document. Root element must be <svg>");
        return;
    }

    private void S(g$l0 p0, Attributes p1) {
        int var1 = p1.getLength();
        if (0 >= var1) {
            // jump to target [offset 81]
        }
        String var5 = p1.getValue(0);
        String var6 = var5.trim();
        int var7 = var6.length();
        if (var7 != null && var7 != 0) {
            // jump to target [offset 3]
        }
        String var11 = p1.getLocalName(0);
        k$g var12 = k$g.c(var11);
        int var13 = var12.ordinal();
        if (k$a.b[idx] == 45) {
            // jump to target [offset 40]
        }
        if (k$a.b[idx] == 46) {
            // jump to target [offset 29]
        }
        if (p0.e != null && p0.e != 0) {
            // jump to target [offset 9]
        }
        new g$e0();
        p0.e = new g$e0();
        String var25 = p1.getLocalName(0);
        String var26 = p1.getValue(0);
        String var27 = var26.trim();
        k.S0(new g$e0(), var25, var27);
        List var29 = b.f(new g$e0());
        p0.g = var29;
        k.E0(p0, var29);
        return;
    }

    public static void S0(g$e0 p0, String p1, String p2) {
        int var1 = p2.length();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 4]
        }
        boolean var5 = p2.equals("inherit");
        if (var5 == null || var5 == 0) {
            // jump to target [offset 4]
        }
        k$g var9 = k$g.c(p1);
        int var10 = var9.ordinal();
        g$e0$e var11 = k.y0(p2);
        p0.V0 = var11;
        if (var11 == null || var11 == 0) {
            // jump to target [offset 785]
        }
        p0.q = p0.q;
        return;
        g$e0$i var18 = k.M0(p2);
        p0.U0 = var18;
        if (var18 == null || var18 == 0) {
            // jump to target [offset 766]
        }
        p0.q = p0.q;
        return;
        Float var25 = k.r0(p2);
        p0.T0 = var25;
        p0.q = p0.q;
        return;
        boolean var29 = p2.equals("currentColor");
        if (var29 == null || var29 == 0) {
            // jump to target [offset 9]
        }
        g$g var33 = g$g.a();
        p0.S0 = var33;
        g$f var35 = k.b0(p2);
        p0.S0 = var35;
        p0.q = p0.q;
        return;
        String var39 = p0.getMessage();
        int var40 = Log.w("SVGParser", var39);
        Float var41 = k.r0(p2);
        var39.R0 = var41;
        var39.q = var39.q;
        return;
        boolean var45 = p2.equals("currentColor");
        if (var45 == null || var45 == 0) {
            // jump to target [offset 9]
        }
        g$g var49 = g$g.a();
        var39.Q0 = var49;
        g$f var51 = k.b0(p2);
        var39.Q0 = var51;
        var39.q = var39.q;
        return;
        String var55 = var39.getMessage();
        int var56 = Log.w("SVGParser", var55);
        String var57 = k.m0(p2, var39.q);
        var55.P0 = var57;
        var55.q = var55.q;
        return;
        g$e0$a var61 = k.e0(p2);
        var55.O0 = var61;
        var55.q = var55.q;
        return;
        String var65 = k.m0(p2, var55.q);
        var55.N0 = var65;
        var55.q = var55.q;
        return;
        g$c var69 = k.a0(p2);
        var55.F0 = var69;
        if (var69 == null || var69 == 0) {
            // jump to target [offset 588]
        }
        var55.q = var55.q;
        return;
        Float var76 = k.r0(p2);
        var55.M0 = var76;
        var55.q = var55.q;
        return;
        boolean var80 = p2.equals("currentColor");
        if (var80 == null || var80 == 0) {
            // jump to target [offset 9]
        }
        g$g var84 = g$g.a();
        var55.L0 = var84;
        g$f var86 = k.b0(p2);
        var55.L0 = var86;
        var55.q = var55.q;
        return;
        String var90 = var55.getMessage();
        int var91 = Log.w("SVGParser", var90);
        int var92 = p2.indexOf(124);
        if (var92 >= 0) {
            // jump to target [offset 520]
        }
        new StringBuilder("|");
        StringBuilder var97 = new StringBuilder("|").append(p2);
        StringBuilder var98 = new StringBuilder("|").append(124);
        String var99 = new StringBuilder("|").toString();
        boolean var100 = "|visible|hidden|collapse|".contains(var99);
        if (var100 != null && var100 != 0) {
            // jump to target [offset 4]
        }
        boolean var104 = p2.equals("visible");
        Boolean var105 = Boolean.valueOf(var104);
        var90.K0 = var105;
        var90.q = var90.q;
        return;
        int var109 = p2.indexOf(124);
        if (var109 >= 0) {
            // jump to target [offset 468]
        }
        new StringBuilder("|");
        StringBuilder var114 = new StringBuilder("|").append(p2);
        StringBuilder var115 = new StringBuilder("|").append(124);
        String var116 = new StringBuilder("|").toString();
        boolean var117 = "|inline|block|list-item|run-in|compact|marker|table|inline-table|table-row-group|table-header-group|table-footer-group|table-row|table-column-group|table-column|table-cell|table-ca".contains(var116);
        if (var117 != null && var117 != 0) {
            // jump to target [offset 4]
        }
        // ... (245 additional opcodes)
    }

    private void T(g$u0 p0, Attributes p1) {
        int var1 = p1.getLength();
        if (0 >= var1) {
            // jump to target [offset 59]
        }
        String var5 = p1.getValue(0);
        String var6 = var5.trim();
        String var7 = p1.getLocalName(0);
        k$g var8 = k$g.c(var7);
        int var9 = var8.ordinal();
        if (k$a.b[idx] == 6) {
            // jump to target [offset 3]
        }
        String var13 = p1.getURI(0);
        boolean var14 = "".equals(var13);
        if (var14 != null && var14 != 0) {
            // jump to target [offset 14]
        }
        String var18 = p1.getURI(0);
        boolean var19 = "http://www.w3.org/1999/xlink".equals(var18);
        if (var19 == null || var19 == 0) {
            // jump to target [offset 4]
        }
        p0.o = var6;
        return;
    }

    private void T0(Attributes p0) {
        this.l("<radialGradient>", new Object[0]);
        if (this.b == null || this.b == 0) {
            // jump to target [offset 35]
        }
        new g$q0();
        new g$q0().a = this.a;
        new g$q0().b = this.b;
        this.D(new g$q0(), p0);
        this.S(new g$q0(), p0);
        this.F(new g$q0(), p0);
        this.O(new g$q0(), p0);
        this.b.h(new g$q0());
        this.b = new g$q0();
        return;
        i.j("Invalid document. Root element must be <svg>");
        return;
    }

    private void U(g$z0 p0, Attributes p1) {
        int var1 = p1.getLength();
        if (0 >= var1) {
            // jump to target [offset 70]
        }
        String var5 = p1.getValue(0);
        String var6 = var5.trim();
        String var7 = p1.getLocalName(0);
        k$g var8 = k$g.c(var7);
        int var9 = var8.ordinal();
        if (k$a.b[idx] == 6) {
            // jump to target [offset 14]
        }
        if (k$a.b[idx] == 39) {
            // jump to target [offset 3]
        }
        g$p var16 = k.o0(var6);
        p0.p = var16;
        String var18 = p1.getURI(0);
        boolean var19 = "".equals(var18);
        if (var19 != null && var19 != 0) {
            // jump to target [offset 14]
        }
        String var23 = p1.getURI(0);
        boolean var24 = "http://www.w3.org/1999/xlink".equals(var23);
        if (var24 == null || var24 == 0) {
            // jump to target [offset 4]
        }
        p0.o = var16;
        return;
    }

    private void U0(Attributes p0) {
        this.l("<rect>", new Object[0]);
        if (this.b == null || this.b == 0) {
            // jump to target [offset 36]
        }
        new g$b0();
        new g$b0().a = this.a;
        new g$b0().b = this.b;
        this.D(new g$b0(), p0);
        this.S(new g$b0(), p0);
        this.W(new g$b0(), p0);
        this.C(new g$b0(), p0);
        this.P(new g$b0(), p0);
        this.b.h(new g$b0());
        return;
        i.j("Invalid document. Root element must be <svg>");
        return;
    }

    private void V(g$a1 p0, Attributes p1) {
        int var1 = p1.getLength();
        if (0 >= var1) {
            // jump to target [offset 71]
        }
        String var5 = p1.getValue(0);
        String var6 = var5.trim();
        String var7 = p1.getLocalName(0);
        k$g var8 = k$g.c(var7);
        int var9 = var8.ordinal();
        if (k$a.b[idx] == 1) {
            // jump to target [offset 35]
        }
        if (k$a.b[idx] == 2) {
            // jump to target [offset 25]
        }
        if (k$a.b[idx] == 19) {
            // jump to target [offset 14]
        }
        if (k$a.b[idx] == 20) {
            // jump to target [offset 3]
        }
        List var22 = k.p0(var6);
        p0.r = var22;
        List var24 = k.p0(var22);
        p0.q = var24;
        List var26 = k.p0(var24);
        p0.p = var26;
        List var28 = k.p0(var26);
        p0.o = var28;
        return;
    }

    private void V0(Attributes p0) {
        this.l("<solidColor>", new Object[0]);
        if (this.b == null || this.b == 0) {
            // jump to target [offset 29]
        }
        new g$c0();
        new g$c0().a = this.a;
        new g$c0().b = this.b;
        this.D(new g$c0(), p0);
        this.S(new g$c0(), p0);
        this.b.h(new g$c0());
        this.b = new g$c0();
        return;
        i.j("Invalid document. Root element must be <svg>");
        return;
    }

    private void W(g$n p0, Attributes p1) {
        int var1 = p1.getLength();
        if (0 >= var1) {
            // jump to target [offset 28]
        }
        String var5 = p1.getLocalName(0);
        k$g var6 = k$g.c(var5);
        if (var6 != k$g.H1) {
            // jump to target [offset 13]
        }
        String var10 = p1.getValue(0);
        Matrix var11 = this.J0(var10);
        p0.k(var11);
        return;
    }

    private void W0() {
        new g();
        this.a = new g();
        return;
    }

    private void X(g$e1 p0, Attributes p1) {
        int var1 = p1.getLength();
        if (0 >= var1) {
            // jump to target [offset 123]
        }
        String var5 = p1.getValue(0);
        String var6 = var5.trim();
        String var7 = p1.getLocalName(0);
        k$g var8 = k$g.c(var7);
        int var9 = var8.ordinal();
        if (k$a.b[idx] == 1) {
            // jump to target [offset 87]
        }
        if (k$a.b[idx] == 2) {
            // jump to target [offset 77]
        }
        if (k$a.b[idx] == 3) {
            // jump to target [offset 55]
        }
        if (k$a.b[idx] == 4) {
            // jump to target [offset 33]
        }
        if (k$a.b[idx] == 6) {
            // jump to target [offset 3]
        }
        String var25 = p1.getURI(0);
        boolean var26 = "".equals(var25);
        if (var26 != null && var26 != 0) {
            // jump to target [offset 14]
        }
        String var30 = p1.getURI(0);
        boolean var31 = "http://www.w3.org/1999/xlink".equals(var30);
        if (var31 == null || var31 == 0) {
            // jump to target [offset 56]
        }
        p0.p = var6;
        g$p var36 = k.o0(var6);
        p0.t = var36;
        boolean var38 = var36.g();
        if (var38 != null && var38 != 0) {
            // jump to target [offset 3]
        }
        i.j("Invalid <use> element. height cannot be negative");
        return;
        g$p var44 = k.o0(var38);
        "Invalid <use> element. height cannot be negative".s = var44;
        boolean var46 = var44.g();
        if (var46 != null && var46 != 0) {
            // jump to target [offset 3]
        }
        i.j("Invalid <use> element. width cannot be negative");
        return;
        g$p var52 = k.o0(var46);
        "Invalid <use> element. width cannot be negative".r = var52;
        g$p var54 = k.o0(var52);
        "Invalid <use> element. width cannot be negative".q = var54;
        return;
    }

    private void X0(String p0, String p1, String p2, Attributes p3) {
        if (this.c == null || this.c == 0) {
            // jump to target [offset 8]
        }
        this.d = this.d;
        return;
        boolean var6 = "http://www.w3.org/2000/svg".equals(this.d);
        if (var6 != null && var6 != 0) {
            // jump to target [offset 11]
        }
        boolean var10 = "".equals(this.d);
        if (var10 != null && var10 != 0) {
            // jump to target [offset 3]
        }
        return;
        int var15 = p1.length();
        if (var15 <= 0) {
            // jump to target [offset 3]
        }
        k$h var19 = k$h.c(p2);
        int var20 = var19.ordinal();
        this.c = 1;
        this.d = 1;
        return;
        this.V0(p3);
        return;
        this.Z0(p3);
        return;
        this.y(p3);
        return;
        this.j1(p3);
        return;
        this.u(p3);
        return;
        this.P0(p3);
        return;
        this.f1(p3);
        return;
        this.k(p3);
        return;
        this.e = 1;
        this.f = var19;
        return;
        this.Y0(p3);
        return;
        this.T0(p3);
        return;
        this.w(p3);
        return;
        this.x(p3);
        return;
        this.b1(p3);
        return;
        this.k1(p3);
        return;
        this.g1(p3);
        return;
        this.h1(p3);
        return;
        this.d1(p3);
        return;
        this.Q0(p3);
        return;
        this.R0(p3);
        return;
        this.v(p3);
        return;
        this.n(p3);
        return;
        this.i(p3);
        return;
        this.U0(p3);
        return;
        this.O0(p3);
        return;
        this.i1(p3);
        return;
        this.m(p3);
        return;
        this.q(p3);
        return;
        this.a1(p3);
        return;
    }

    private void Y(g$r0 p0, Attributes p1) {
        int var1 = p1.getLength();
        if (0 >= var1) {
            // jump to target [offset 47]
        }
        String var5 = p1.getValue(0);
        String var6 = var5.trim();
        String var7 = p1.getLocalName(0);
        k$g var8 = k$g.c(var7);
        int var9 = var8.ordinal();
        if (k$a.b[idx] == 7) {
            // jump to target [offset 14]
        }
        if (k$a.b[idx] == 87) {
            // jump to target [offset 3]
        }
        g$b var16 = k.N0(var6);
        p0.p = var16;
        k.w0(p0, var16);
        return;
    }

    private void Y0(Attributes p0) {
        this.l("<stop>", new Object[0]);
        if (this.b == null || this.b == 0) {
            // jump to target [offset 42]
        }
        if ((this.b instanceof g$j) == null || (this.b instanceof g$j) == 0) {
            // jump to target [offset 32]
        }
        new g$d0();
        new g$d0().a = this.a;
        new g$d0().b = this.b;
        this.D(new g$d0(), p0);
        this.S(new g$d0(), p0);
        this.R(new g$d0(), p0);
        this.b.h(new g$d0());
        this.b = new g$d0();
        return;
        i.j("Invalid document. <stop> elements are only valid inside <linearGradient> or <radialGradient> elements.");
        return;
        i.j("Invalid document. Root element must be <svg>");
        return;
    }

    private void Z(String p0) {
        new b(b$f.q0, b$u.q);
        b$r var2 = new b(b$f.q0, b$u.q).d(p0);
        this.a.a(var2);
        return;
    }

    private void Z0(Attributes p0) {
        this.l("<style>", new Object[0]);
        if (this.b == null || this.b == 0) {
            // jump to target [offset 74]
        }
        int var5 = p0.getLength();
        if (0 >= var5) {
            // jump to target [offset 46]
        }
        String var9 = p0.getValue(0);
        String var10 = var9.trim();
        String var11 = p0.getLocalName(0);
        k$g var12 = k$g.c(var11);
        int var13 = var12.ordinal();
        if (k$a.b[idx] == 88) {
            // jump to target [offset 9]
        }
        if (k$a.b[idx] == 89) {
            // jump to target [offset 3]
        }
        boolean var20 = var10.equals("text/css");
        if (var20 == null || var20 == 0) {
            // jump to target [offset 13]
        }
        boolean var24 = b.b(var10, b$f.q0);
        if (var24 == null || var24 == 0) {
            // jump to target [offset 5]
        }
        this.h = 1;
        return;
        this.c = 1;
        this.d = 1;
        return;
        i.j("Invalid document. Root element must be <svg>");
        return;
    }

    public static void a(k p0) {
        p0.W0();
        return;
    }

    private static g$c a0(String p0) {
        boolean var1 = "auto".equals(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var6 = p0.startsWith("rect(");
        if (var6 != null && var6 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        String var11 = p0.substring(5);
        new k$i(var11);
        new k$i(var11).A();
        g$p var14 = k.q0(new k$i(var11));
        boolean var15 = new k$i(var11).z();
        g$p var16 = k.q0(new k$i(var11));
        boolean var17 = new k$i(var11).z();
        g$p var18 = k.q0(new k$i(var11));
        boolean var19 = new k$i(var11).z();
        g$p var20 = k.q0(new k$i(var11));
        new k$i(var11).A();
        boolean var22 = new k$i(var11).f(41);
        if (var22 != null && var22 != 0) {
            // jump to target [offset 9]
        }
        boolean var26 = new k$i(var11).h();
        if (var26 != null && var26 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        new g$c(var14, var16, var18, var20);
        return new g$c(var14, var16, var18, var20);
    }

    private void a1(Attributes p0) {
        this.l("<svg>", new Object[0]);
        new g$f0();
        new g$f0().a = this.a;
        new g$f0().b = this.b;
        this.D(new g$f0(), p0);
        this.S(new g$f0(), p0);
        this.C(new g$f0(), p0);
        this.Y(new g$f0(), p0);
        this.Q(new g$f0(), p0);
        if (this.b != null && this.b != 0) {
            // jump to target [offset 8]
        }
        this.a.t(new g$f0());
        this.a.h(new g$f0());
        this.b = new g$f0();
        return;
    }

    public static void b(k p0, String p1, String p2, String p3, Attributes p4) {
        p0.X0(p1, p2, p3, p4);
        return;
    }

    private static g$f b0(String p0) {
        char var1 = p0.charAt(0);
        if (var1 != 35) {
            // jump to target [offset 149]
        }
        int var5 = p0.length();
        c var6 = c.b(p0, 1, var5);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 126]
        }
        int var10 = var6.a();
        if (var10 == 4) {
            // jump to target [offset 89]
        }
        if (var10 == 5) {
            // jump to target [offset 49]
        }
        if (var10 == 7) {
            // jump to target [offset 35]
        }
        if (var10 != 9) {
            // jump to target [offset 21]
        }
        int var23 = var6.d();
        int var24 = var6.d();
        new g$f(var24);
        return new g$f(var24);
        String var27 = var23.concat(new g$f(var24));
        new j(var27);
        throw new j(var27);
        int var30 = new j(var27).d();
        new g$f(var30);
        return new g$f(var30);
        int var33 = var30.d();
        new g$f(var33);
        return new g$f(var33);
        int var36 = 61440.d();
        new g$f(var36);
        return new g$f(var36);
        String var39 = var23.concat(var36);
        new j(var39);
        throw new j(var39);
        String var42 = var39.toLowerCase(Locale.US);
        boolean var43 = var42.startsWith("rgba(");
        if (var43 != null && var43 != 0) {
            // jump to target [offset 170]
        }
        boolean var47 = var42.startsWith("rgb(");
        if (var47 == null || var47 == 0) {
            // jump to target [offset 4]
        }
        boolean var51 = var42.startsWith("hsla(");
        if (var51 != null && var51 != 0) {
            // jump to target [offset 16]
        }
        boolean var55 = var42.startsWith("hsl(");
        if (var55 == null || var55 == 0) {
            // jump to target [offset 3]
        }
        g$f var59 = k.c0(var42);
        return var59;
        if (var51 == null || var51 == 0) {
            // jump to target [offset 3]
        }
        String var64 = var59.substring(4);
        new k$i(var64);
        new k$i(var64).A();
        float var67 = new k$i(var64).n();
        float var68 = new k$i(var64).d(var67);
        boolean var69 = Float.isNaN(var68);
        if (var69 != null && var69 != 0) {
            // jump to target [offset 5]
        }
        boolean var73 = new k$i(var64).f(37);
        float var74 = new k$i(var64).d(var68);
        boolean var75 = Float.isNaN(var74);
        if (var75 != null && var75 != 0) {
            // jump to target [offset 5]
        }
        boolean var79 = new k$i(var64).f(37);
        if (var51 == null || var51 == 0) {
            // jump to target [offset 52]
        }
        float var83 = new k$i(var64).d(var74);
        new k$i(var64).A();
        boolean var85 = Float.isNaN(var83);
        if (var85 != null && var85 != 0) {
            // jump to target [offset 27]
        }
        boolean var89 = new k$i(var64).f(41);
        if (var89 == null || var89 == 0) {
            // jump to target [offset 21]
        }
        int var93 = k.j(var83);
        int var94 = k.s(var67, var68, var74);
        new g$f(var93);
        return new g$f(var93);
        String var97 = "Bad hsla() colour value: ".concat(new g$f(var93));
        new j(var97);
        throw new j(var97);
        new j(var97).A();
        boolean var101 = Float.isNaN(var74);
        if (var101 != null && var101 != 0) {
            // jump to target [offset 19]
        }
        boolean var105 = new j(var97).f(41);
        if (var105 == null || var105 == 0) {
            // jump to target [offset 13]
        }
        int var109 = k.s(var67, var68, var74);
        new g$f(var109);
        return new g$f(var109);
        String var112 = "Bad hsl() colour value: ".concat(new g$f(var109));
        new j(var112);
        throw new j(var112);
        if ("Bad hsl() colour value: " == null || "Bad hsl() colour value: " == 0) {
            // jump to target [offset 3]
        }
        String var118 = var112.substring(4);
        new k$i(var118);
        new k$i(var118).A();
        // ... (92 additional opcodes)
    }

    private void b1(Attributes p0) {
        this.l("<symbol>", new Object[0]);
        if (this.b == null || this.b == 0) {
            // jump to target [offset 35]
        }
        new g$t0();
        new g$t0().a = this.a;
        new g$t0().b = this.b;
        this.D(new g$t0(), p0);
        this.S(new g$t0(), p0);
        this.C(new g$t0(), p0);
        this.Y(new g$t0(), p0);
        this.b.h(new g$t0());
        this.b = new g$t0();
        return;
        i.j("Invalid document. Root element must be <svg>");
        return;
    }

    public static void c(k p0, String p1) {
        p0.c1(p1);
        return;
    }

    private static g$f c0(String p0) {
        Integer var1 = k$c.a(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 12]
        }
        int var5 = var1.intValue();
        new g$f(var5);
        return new g$f(var5);
        String var8 = e.a("Invalid colour keyword: ", new g$f(var5));
        new j(var8);
        throw new j(var8);
    }

    private void c1(String p0) {
        if (this.c == null || this.c == 0) {
            // jump to target [offset 3]
        }
        if (this.e == null || this.e == 0) {
            // jump to target [offset 21]
        }
        if (this.g != null && this.g != 0) {
            // jump to target [offset 13]
        }
        int var10 = p0.length();
        new StringBuilder(var10);
        this.g = new StringBuilder(var10);
        StringBuilder var13 = new StringBuilder(var10).append(p0);
        return;
        if (this.h == null || this.h == 0) {
            // jump to target [offset 21]
        }
        if (this.i != null && this.i != 0) {
            // jump to target [offset 13]
        }
        int var21 = p0.length();
        new StringBuilder(var21);
        this.i = new StringBuilder(var21);
        StringBuilder var24 = new StringBuilder(var21).append(p0);
        return;
        if ((this.b instanceof g$y0) == null || (this.b instanceof g$y0) == 0) {
            // jump to target [offset 5]
        }
        this.h(p0);
        return;
    }

    public static void d(k p0, String p1, String p2, String p3) {
        p0.p(p1, p2, p3);
        return;
    }

    private static g$o0 d0(String p0) {
        Class var1 = p0.getClass();
        boolean var2 = p0.equals("none");
        if (var2 != null && var2 != 0) {
            // jump to target [offset 22]
        }
        boolean var6 = p0.equals("currentColor");
        if (var6 != null && var6 != 0) {
            // jump to target [offset 9]
        }
        g$f var10 = k.b0(p0);
        return var10;
        return 0;
        g$g var13 = g$g.a();
        return var13;
        return g$f.Y;
    }

    private void d1(Attributes p0) {
        this.l("<text>", new Object[0]);
        if (this.b == null || this.b == 0) {
            // jump to target [offset 38]
        }
        new g$w0();
        new g$w0().a = this.a;
        new g$w0().b = this.b;
        this.D(new g$w0(), p0);
        this.S(new g$w0(), p0);
        this.W(new g$w0(), p0);
        this.C(new g$w0(), p0);
        this.V(new g$w0(), p0);
        this.b.h(new g$w0());
        this.b = new g$w0();
        return;
        i.j("Invalid document. Root element must be <svg>");
        return;
    }

    public static void e(k p0) {
        p0.o();
        return;
    }

    private static g$e0$a e0(String p0) {
        boolean var1 = "nonzero".equals(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 5]
        }
        return g$e0$a.q;
        boolean var6 = "evenodd".equals(g$e0$a.q);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 5]
        }
        return g$e0$a.X;
        return 0;
    }

    private void e1(char[] p0, int p1, int p2) {
        if (this.c == null || this.c == 0) {
            // jump to target [offset 3]
        }
        if (this.e == null || this.e == 0) {
            // jump to target [offset 17]
        }
        if (this.g != null && this.g != 0) {
            // jump to target [offset 9]
        }
        new StringBuilder(p2);
        this.g = new StringBuilder(p2);
        StringBuilder var12 = new StringBuilder(p2).append(p0, p1, p2);
        return;
        if (this.h == null || this.h == 0) {
            // jump to target [offset 17]
        }
        if (this.i != null && this.i != 0) {
            // jump to target [offset 9]
        }
        new StringBuilder(p2);
        this.i = new StringBuilder(p2);
        StringBuilder var22 = new StringBuilder(p2).append(p0, p1, p2);
        return;
        if ((this.b instanceof g$y0) == null || (this.b instanceof g$y0) == 0) {
            // jump to target [offset 10]
        }
        new String(p0, p1, p2);
        this.h(new String(p0, p1, p2));
        return;
    }

    public static Map f(k p0, k$i p1) {
        Map var1 = p0.x0(p1);
        return var1;
    }

    private static float f0(String p0) {
        int var1 = p0.length();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 8]
        }
        float var5 = k.g0(p0, 0, var1);
        return var5;
        i.j("Invalid float value (empty string)");
        return 0;
    }

    private void f1(Attributes p0) {
        this.l("<textPath>", new Object[0]);
        if (this.b == null || this.b == 0) {
            // jump to target [offset 56]
        }
        new g$z0();
        new g$z0().a = this.a;
        new g$z0().b = this.b;
        this.D(new g$z0(), p0);
        this.S(new g$z0(), p0);
        this.C(new g$z0(), p0);
        this.U(new g$z0(), p0);
        this.b.h(new g$z0());
        this.b = new g$z0();
        if ((new g$z0().b instanceof g$b1) == null || (new g$z0().b instanceof g$b1) == 0) {
            // jump to target [offset 8]
        }
        new g$z0().p(new g$z0().b);
        return;
        g$b1 var19 = new g$z0().b.f();
        new g$z0().p(var19);
        return;
        i.j("Invalid document. Root element must be <svg>");
        return;
    }

    public static void g(k p0, String p1, Map p2) {
        p0.r(p1, p2);
        return;
    }

    private static float g0(String p0, int p1, int p2) {
        new d();
        float var2 = new d().b(p0, p1, p2);
        boolean var3 = Float.isNaN(var2);
        if (var3 != null && var3 != 0) {
            // jump to target [offset 3]
        }
        return var2;
        String var8 = e.a("Invalid float value: ", p0);
        new j(var8);
        throw new j(var8);
    }

    private void g1(Attributes p0) {
        this.l("<tref>", new Object[0]);
        if (this.b == null || this.b == 0) {
            // jump to target [offset 64]
        }
        if ((this.b instanceof g$y0) == null || (this.b instanceof g$y0) == 0) {
            // jump to target [offset 54]
        }
        new g$u0();
        new g$u0().a = this.a;
        new g$u0().b = this.b;
        this.D(new g$u0(), p0);
        this.S(new g$u0(), p0);
        this.C(new g$u0(), p0);
        this.T(new g$u0(), p0);
        this.b.h(new g$u0());
        if ((new g$u0().b instanceof g$b1) == null || (new g$u0().b instanceof g$b1) == 0) {
            // jump to target [offset 8]
        }
        new g$u0().p(new g$u0().b);
        return;
        g$b1 var21 = new g$u0().b.f();
        new g$u0().p(var21);
        return;
        i.j("Invalid document. <tref> elements are only valid inside <text> or <tspan> elements.");
        return;
        i.j("Invalid document. Root element must be <svg>");
        return;
    }

    private void h(String p0) {
        int var1 = this.b.i.size();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 4]
        }
        Object var5 = 0.i.get(var1);
        if ((var5 instanceof g$c1) == null || (var5 instanceof g$c1) == 0) {
            // jump to target [offset 18]
        }
        new StringBuilder();
        String var10 = d.e(new StringBuilder(), var5.c, p0);
        var5.c = var10;
        return;
        new g$c1(var10);
        this.b.h(new g$c1(var10));
        return;
    }

    private static void h0(g$e0 p0, String p1) {
        new StringBuilder("|");
        StringBuilder var2 = new StringBuilder("|").append(p1);
        StringBuilder var3 = new StringBuilder("|").append(124);
        String var4 = new StringBuilder("|").toString();
        boolean var5 = "|caption|icon|menu|message-box|small-caption|status-bar|".contains(var4);
        if (var5 != null && var5 != 0) {
            // jump to target [offset 3]
        }
        new k$i(p1);
        String var10 = new k$i(p1).s(47);
        new k$i(p1).A();
        if (var10 != null && var10 != 0) {
            // jump to target [offset 3]
        }
        return;
        if (0 == null || 0 == 0) {
            // jump to target [offset 5]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 3]
        }
        boolean var22 = var10.equals("normal");
        if (var22 == null || var22 == 0) {
            // jump to target [offset 3]
        }
        if (0 != null && 0 != 0) {
            // jump to target [offset 9]
        }
        Integer var29 = k$e.a(var10);
        if (var29 == null || var29 == 0) {
            // jump to target [offset 3]
        }
        if (0 != null && 0 != 0) {
            // jump to target [offset 9]
        }
        g$e0$b var36 = k.k0(var10);
        if (var36 == null || var36 == 0) {
            // jump to target [offset 3]
        }
        if (0 != null && 0 != 0) {
            // jump to target [offset 12]
        }
        boolean var43 = var10.equals("small-caps");
        if (var43 == null || var43 == 0) {
            // jump to target [offset 4]
        }
        g$p var47 = k.j0(var10);
        boolean var48 = new k$i(p1).f(47);
        if (var48 == null || var48 == 0) {
            // jump to target [offset 19]
        }
        new k$i(p1).A();
        String var53 = new k$i(p1).r();
        if (var53 == null || var53 == 0) {
            // jump to target [offset 7]
        }
        g$p var57 = k.o0(var53);
        return;
        new k$i(p1).A();
        String var60 = new k$i(p1).y();
        List var61 = k.i0(var60);
        p0.x0 = var61;
        p0.y0 = var47;
        if (var29 != null && var29 != 0) {
            // jump to target [offset 5]
        }
        int var67 = 400.intValue();
        Integer var68 = Integer.valueOf(var67);
        p0.z0 = var68;
        if (var36 != null && var36 != 0) {
            // jump to target [offset 4]
        }
        p0.A0 = g$e0$b.q;
        p0.q = p0.q;
        return;
    }

    private void h1(Attributes p0) {
        this.l("<tspan>", new Object[0]);
        if (this.b == null || this.b == 0) {
            // jump to target [offset 66]
        }
        if ((this.b instanceof g$y0) == null || (this.b instanceof g$y0) == 0) {
            // jump to target [offset 56]
        }
        new g$v0();
        new g$v0().a = this.a;
        new g$v0().b = this.b;
        this.D(new g$v0(), p0);
        this.S(new g$v0(), p0);
        this.C(new g$v0(), p0);
        this.V(new g$v0(), p0);
        this.b.h(new g$v0());
        this.b = new g$v0();
        if ((new g$v0().b instanceof g$b1) == null || (new g$v0().b instanceof g$b1) == 0) {
            // jump to target [offset 8]
        }
        new g$v0().p(new g$v0().b);
        return;
        g$b1 var22 = new g$v0().b.f();
        new g$v0().p(var22);
        return;
        i.j("Invalid document. <tspan> elements are only valid inside <text> or other <tspan> elements.");
        return;
        i.j("Invalid document. Root element must be <svg>");
        return;
    }

    private void i(Attributes p0) {
        this.l("<circle>", new Object[0]);
        if (this.b == null || this.b == 0) {
            // jump to target [offset 36]
        }
        new g$d();
        new g$d().a = this.a;
        new g$d().b = this.b;
        this.D(new g$d(), p0);
        this.S(new g$d(), p0);
        this.W(new g$d(), p0);
        this.C(new g$d(), p0);
        this.A(new g$d(), p0);
        this.b.h(new g$d());
        return;
        i.j("Invalid document. Root element must be <svg>");
        return;
    }

    private static List i0(String p0) {
        new k$i(p0);
        String var2 = new k$i(p0).q();
        if (var2 != null && var2 != 0) {
            // jump to target [offset 8]
        }
        String var6 = new k$i(p0).u(44);
        if (var6 != null && var6 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        if (0 != null && 0 != 0) {
            // jump to target [offset 7]
        }
        new ArrayList();
        boolean var15 = new ArrayList().add(var6);
        boolean var16 = new k$i(p0).z();
        boolean var17 = new k$i(p0).h();
        if (var17 == null || var17 == 0) {
            // jump to target [offset -32]
        }
        return new ArrayList();
    }

    private void i1(Attributes p0) {
        this.l("<use>", new Object[0]);
        if (this.b == null || this.b == 0) {
            // jump to target [offset 38]
        }
        new g$e1();
        new g$e1().a = this.a;
        new g$e1().b = this.b;
        this.D(new g$e1(), p0);
        this.S(new g$e1(), p0);
        this.W(new g$e1(), p0);
        this.C(new g$e1(), p0);
        this.X(new g$e1(), p0);
        this.b.h(new g$e1());
        this.b = new g$e1();
        return;
        i.j("Invalid document. Root element must be <svg>");
        return;
    }

    private static int j(float p0) {
        if (0 >= 0) {
            // jump to target [offset 4]
        }
        return 0;
        if (1132396544 <= 0) {
            // jump to target [offset 5]
        }
        return 255;
        int var9 = Math.round(255);
        return var9;
    }

    private static g$p j0(String p0) {
        g$p var1 = k$d.a(p0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 7]
        }
        g$p var5 = k.o0(p0);
        return var5;
        return var1;
        return 0;
    }

    private void j1(Attributes p0) {
        this.l("<view>", new Object[0]);
        if (this.b == null || this.b == 0) {
            // jump to target [offset 32]
        }
        new g$f1();
        new g$f1().a = this.a;
        new g$f1().b = this.b;
        this.D(new g$f1(), p0);
        this.C(new g$f1(), p0);
        this.Y(new g$f1(), p0);
        this.b.h(new g$f1());
        this.b = new g$f1();
        return;
        i.j("Invalid document. Root element must be <svg>");
        return;
    }

    private void k(Attributes p0) {
        this.l("<clipPath>", new Object[0]);
        if (this.b == null || this.b == 0) {
            // jump to target [offset 38]
        }
        new g$e();
        new g$e().a = this.a;
        new g$e().b = this.b;
        this.D(new g$e(), p0);
        this.S(new g$e(), p0);
        this.W(new g$e(), p0);
        this.C(new g$e(), p0);
        this.B(new g$e(), p0);
        this.b.h(new g$e());
        this.b = new g$e();
        return;
        i.j("Invalid document. Root element must be <svg>");
        return;
    }

    private static g$e0$b k0(String p0) {
        Class var1 = p0.getClass();
        int var2 = p0.hashCode();
        boolean var3 = p0.equals("normal");
        if (var3 != null && var3 != 0) {
            // jump to target [offset 3]
        }
        boolean var7 = var3.equals("italic");
        if (var7 != null && var7 != 0) {
            // jump to target [offset 3]
        }
        boolean var11 = var7.equals("oblique");
        if (var11 != null && var11 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        return g$e0$b.q;
        return g$e0$b.X;
        return g$e0$b.Y;
    }

    private void k1(Attributes p0) {
        this.l("<switch>", new Object[0]);
        if (this.b == null || this.b == 0) {
            // jump to target [offset 35]
        }
        new g$s0();
        new g$s0().a = this.a;
        new g$s0().b = this.b;
        this.D(new g$s0(), p0);
        this.S(new g$s0(), p0);
        this.W(new g$s0(), p0);
        this.C(new g$s0(), p0);
        this.b.h(new g$s0());
        this.b = new g$s0();
        return;
        i.j("Invalid document. Root element must be <svg>");
        return;
    }

    private void l(String p0, Object[] p1) {
        return;
    }

    private static Integer l0(String p0) {
        Integer var1 = k$e.a(p0);
        return var1;
    }

    private void m(Attributes p0) {
        this.l("<defs>", new Object[0]);
        if (this.b == null || this.b == 0) {
            // jump to target [offset 32]
        }
        new g$h();
        new g$h().a = this.a;
        new g$h().b = this.b;
        this.D(new g$h(), p0);
        this.S(new g$h(), p0);
        this.W(new g$h(), p0);
        this.b.h(new g$h());
        this.b = new g$h();
        return;
        i.j("Invalid document. Root element must be <svg>");
        return;
    }

    private static String m0(String p0, String p1) {
        boolean var1 = p0.equals("none");
        if (var1 == null || var1 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var6 = p0.startsWith("url(");
        if (var6 != null && var6 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var11 = p0.endsWith(")");
        if (var11 == null || var11 == 0) {
            // jump to target [offset 17]
        }
        int var15 = p0.length();
        String var16 = p0.substring(4, var15);
        String var17 = var16.trim();
        return var17;
        String var19 = var17.substring(4);
        String var20 = var19.trim();
        return var20;
    }

    private void n(Attributes p0) {
        this.l("<ellipse>", new Object[0]);
        if (this.b == null || this.b == 0) {
            // jump to target [offset 36]
        }
        new g$i();
        new g$i().a = this.a;
        new g$i().b = this.b;
        this.D(new g$i(), p0);
        this.S(new g$i(), p0);
        this.W(new g$i(), p0);
        this.C(new g$i(), p0);
        this.E(new g$i(), p0);
        this.b.h(new g$i());
        return;
        i.j("Invalid document. Root element must be <svg>");
        return;
    }

    private Float n0(String p0) {
        int var1 = p0.length();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 65]
        }
        int var5 = p0.length();
        int var6 = p0.length();
        char var7 = p0.charAt(var6);
        if (var7 != 37) {
            // jump to target [offset 5]
        }
        float var11 = k.g0(p0, 0, var5);
        if (0 == null || 0 == 0) {
            // jump to target [offset 3]
        }
        if (37 >= 0) {
            // jump to target [offset 4]
        }
        if (0 <= 0) {
            // jump to target [offset 3]
        }
        Float var21 = Float.valueOf(var11);
        return var21;
        String var23 = "Invalid offset value in <stop>: ".concat(var21);
        new j(var23, var11);
        throw new j(var23, var11);
        i.j("Invalid offset value in <stop> (empty string)");
        return 0;
    }

    private void o() {
        return;
    }

    public static g$p o0(String p0) {
        int var1 = p0.length();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 97]
        }
        int var5 = p0.length();
        char var6 = p0.charAt(r2);
        if (var6 != 37) {
            // jump to target [offset 7]
        }
        if (var5 <= 2) {
            // jump to target [offset 49]
        }
        boolean var13 = Character.isLetter(var6);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 43]
        }
        char var17 = p0.charAt(var13);
        boolean var18 = Character.isLetter(var17);
        if (var18 == null || var18 == 0) {
            // jump to target [offset 31]
        }
        String var22 = p0.substring(var5);
        String var23 = var22.toLowerCase(Locale.US);
        g$d1 var24 = g$d1.valueOf(var23);
        String var25 = "Invalid length unit specifier: ".concat(p0);
        new j(var25);
        throw new j(var25);
        float var28 = k.g0(var25, 0, new j(var25));
        new g$p(var28, "Invalid length unit specifier: ");
        return new g$p(var28, "Invalid length unit specifier: ");
        String var31 = "Invalid length value: ".concat(var25);
        new j(var31, var28);
        throw new j(var31, var28);
        i.j("Invalid length value (empty string)");
        return 0;
    }

    private void p(String p0, String p1, String p2) {
        if (this.c == null || this.c == 0) {
            // jump to target [offset 12]
        }
        this.d = this.d;
        if (this.d != null && this.d != 0) {
            // jump to target [offset 5]
        }
        this.c = 0;
        return;
        boolean var10 = "http://www.w3.org/2000/svg".equals(p0);
        if (var10 != null && var10 != 0) {
            // jump to target [offset 11]
        }
        boolean var14 = "".equals(p0);
        if (var14 != null && var14 != 0) {
            // jump to target [offset 3]
        }
        int var18 = p1.length();
        if (var18 <= 0) {
            // jump to target [offset 3]
        }
        k$h var22 = k$h.c(p2);
        int var23 = var22.ordinal();
        if (k$a.a[idx] == 1) {
            // jump to target [offset 83]
        }
        if (k$a.a[idx] == 2) {
            // jump to target [offset 80]
        }
        if (k$a.a[idx] == 4) {
            // jump to target [offset 77]
        }
        if (k$a.a[idx] == 5) {
            // jump to target [offset 74]
        }
        if (k$a.a[idx] == 13) {
            // jump to target [offset 70]
        }
        if (k$a.a[idx] == 14) {
            // jump to target [offset 66]
        }
        if (this.i == null || this.i == 0) {
            // jump to target [offset 57]
        }
        this.h = 0;
        String var46 = this.i.toString();
        this.Z(var46);
        this.i.setLength(0);
        return;
        this.e = 0;
        if (this.g == null || this.g == 0) {
            // jump to target [offset 36]
        }
        if (this.f != k$h.J0) {
            // jump to target [offset 12]
        }
        String var57 = this.g.toString();
        this.a.u(var57);
        if (this.a != k$h.o0) {
            // jump to target [offset 11]
        }
        String var62 = var57.toString();
        this.a.s(var62);
        this.g.setLength(0);
        return;
        this.b = this.b.b;
        return;
    }

    private static List p0(String p0) {
        int var1 = p0.length();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 77]
        }
        new ArrayList(1);
        new k$i(p0);
        new k$i(p0).A();
        boolean var8 = new k$i(p0).h();
        if (var8 != null && var8 != 0) {
            // jump to target [offset 56]
        }
        float var12 = new k$i(p0).n();
        boolean var13 = Float.isNaN(var12);
        if (var13 != null && var13 != 0) {
            // jump to target [offset 22]
        }
        g$d1 var17 = new k$i(p0).v();
        if (var17 != null && var17 != 0) {
            // jump to target [offset 4]
        }
        new g$p(var12, g$d1.q);
        boolean var22 = new ArrayList(1).add(new g$p(var12, g$d1.q));
        boolean var23 = new k$i(p0).z();
        String var24 = new k$i(p0).b();
        new StringBuilder("Invalid length list value: ");
        StringBuilder var26 = new StringBuilder("Invalid length list value: ").append(var24);
        String var27 = new StringBuilder("Invalid length list value: ").toString();
        new j(var27);
        throw new j(var27);
        return var27;
        i.j("Invalid length list (empty string)");
        return 0;
    }

    private void q(Attributes p0) {
        this.l("<g>", new Object[0]);
        if (this.b == null || this.b == 0) {
            // jump to target [offset 35]
        }
        new g$m();
        new g$m().a = this.a;
        new g$m().b = this.b;
        this.D(new g$m(), p0);
        this.S(new g$m(), p0);
        this.W(new g$m(), p0);
        this.C(new g$m(), p0);
        this.b.h(new g$m());
        this.b = new g$m();
        return;
        i.j("Invalid document. Root element must be <svg>");
        return;
    }

    private static g$p q0(k$i p0) {
        boolean var1 = p0.g("auto");
        if (var1 == null || var1 == 0) {
            // jump to target [offset 9]
        }
        new g$p(0);
        return new g$p(0);
        g$p var7 = new g$p(0).p();
        return var7;
    }

    private void r(String p0, Map p1) {
        boolean var1 = p0.equals("xml-stylesheet");
        if (var1 == null || var1 == 0) {
            // jump to target [offset 5]
        }
        i var5 = g.k();
        return;
    }

    private static Float r0(String p0) {
        float var1 = k.f0(p0);
        if (r1 >= 0) {
            // jump to target [offset 4]
        }
        if (r1 <= 0) {
            // jump to target [offset 4]
        }
        Float var8 = Float.valueOf(1065353216);
        return var8;
        return 0;
    }

    private static int s(float p0, float p1, float p2) {
        if (r2 < 0) {
            // jump to target [offset 3]
        }
        if (r2 >= 0) {
            // jump to target [offset 4]
        }
        if (r2 <= 0) {
            // jump to target [offset 4]
        }
        if (r2 >= 0) {
            // jump to target [offset 3]
        }
        if (0 <= 0) {
            // jump to target [offset 5]
        }
        if (1056964608 > 0) {
            // jump to target [offset 6]
        }
        float var19 = k.t(p2, 1065353216, 1065353216);
        float var20 = k.t(p2, 1065353216, p0);
        float var21 = k.t(p2, 1065353216, p0);
        int var22 = k.j(var19);
        int var23 = k.j(var20);
        int var24 = k.j(var21);
        return var24;
    }

    private static Boolean s0(String p0) {
        Class var1 = p0.getClass();
        int var2 = p0.hashCode();
        boolean var3 = p0.equals("visible");
        if (var3 != null && var3 != 0) {
            // jump to target [offset 3]
        }
        boolean var7 = var3.equals("auto");
        if (var7 != null && var7 != 0) {
            // jump to target [offset 3]
        }
        boolean var11 = var7.equals("scroll");
        if (var11 != null && var11 != 0) {
            // jump to target [offset 3]
        }
        boolean var15 = var11.equals("hidden");
        if (var15 != null && var15 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        return Boolean.TRUE;
        return Boolean.FALSE;
    }

    private static float t(float p0, float p1, float p2) {
        if (0 >= 0) {
            // jump to target [offset 3]
        }
        if (0 < 0) {
            // jump to target [offset 3]
        }
        if (1065353216 >= 0) {
            // jump to target [offset 7]
        }
        float var10 = u.c(p1, p0, p2, p0);
        return var10;
        if (1077936128 >= 0) {
            // jump to target [offset 3]
        }
        return p1;
        if (1086324736 >= 0) {
            // jump to target [offset 7]
        }
        float var19 = u.c(1082130432, p2, p1, var10);
        return var19;
    }

    private static g$o0 t0(String p0) {
        boolean var1 = p0.startsWith("url(");
        if (var1 == null || var1 == 0) {
            // jump to target [offset 61]
        }
        int var5 = p0.indexOf(")");
        if (var5 == -1) {
            // jump to target [offset 36]
        }
        String var9 = p0.substring(4, var5);
        String var10 = var9.trim();
        String var11 = p0.substring(var5);
        String var12 = var11.trim();
        int var13 = var12.length();
        if (var13 <= 0) {
            // jump to target [offset 6]
        }
        g$o0 var17 = k.d0(var12);
        new g$u(var10, var17);
        return new g$u(var10, var17);
        String var20 = new g$u(var10, var17).substring(4);
        String var21 = var20.trim();
        new g$u(var21, var17);
        return new g$u(var21, var17);
        g$o0 var24 = k.d0(var21);
        return var24;
    }

    private void u(Attributes p0) {
        this.l("<image>", new Object[0]);
        if (this.b == null || this.b == 0) {
            // jump to target [offset 38]
        }
        new g$o();
        new g$o().a = this.a;
        new g$o().b = this.b;
        this.D(new g$o(), p0);
        this.S(new g$o(), p0);
        this.W(new g$o(), p0);
        this.C(new g$o(), p0);
        this.G(new g$o(), p0);
        this.b.h(new g$o());
        this.b = new g$o();
        return;
        i.j("Invalid document. Root element must be <svg>");
        return;
    }

    private static g$w u0(String p0) {
        new k$i(p0);
        new g$w();
        boolean var3 = new k$i(p0).h();
        if (var3 == null || var3 == 0) {
            // jump to target [offset 4]
        }
        Integer var7 = new k$i(p0).l();
        int var8 = var7.intValue();
        if (var8 == 77) {
            // jump to target [offset 6]
        }
        if (var8 == 109) {
            // jump to target [offset 4]
        }
        new k$i(p0).A();
        new g$w().close();
        float var17 = new k$i(p0).n();
        boolean var18 = Float.isNaN(var17);
        if (var18 == null || var18 == 0) {
            // jump to target [offset 22]
        }
        new StringBuilder("Bad path coords for ");
        StringBuilder var23 = new StringBuilder("Bad path coords for ").append(0);
        StringBuilder var24 = new StringBuilder("Bad path coords for ").append(" path segment");
        String var25 = new StringBuilder("Bad path coords for ").toString();
        int var26 = Log.e("SVGParser", var25);
        return new g$w();
        if (var8 != 118) {
            // jump to target [offset 3]
        }
        new g$w().e(0, var17);
        float var32 = var25.n();
        float var33 = var25.d(var32);
        boolean var34 = Float.isNaN(var33);
        if (var34 == null || var34 == 0) {
            // jump to target [offset 22]
        }
        new StringBuilder("Bad path coords for ");
        StringBuilder var39 = new StringBuilder("Bad path coords for ").append(0);
        StringBuilder var40 = new StringBuilder("Bad path coords for ").append(" path segment");
        String var41 = new StringBuilder("Bad path coords for ").toString();
        int var42 = Log.e("SVGParser", var41);
        return new g$w();
        if (var8 != 116) {
            // jump to target [offset 4]
        }
        new g$w().a(0, var17, var32, var33);
        float var48 = var41.n();
        float var49 = var41.d(var48);
        float var50 = var41.d(var49);
        float var51 = var41.d(var50);
        boolean var52 = Float.isNaN(var51);
        if (var52 == null || var52 == 0) {
            // jump to target [offset 22]
        }
        new StringBuilder("Bad path coords for ");
        StringBuilder var57 = new StringBuilder("Bad path coords for ").append(var32);
        StringBuilder var58 = new StringBuilder("Bad path coords for ").append(116);
        String var59 = new StringBuilder("Bad path coords for ").toString();
        int var60 = Log.e("SVGParser", var59);
        return new g$w();
        if (var8 != 115) {
            // jump to target [offset 7]
        }
        new g$w().c(var32, 0, var48, var49, var50, var51);
        float var66 = var59.n();
        float var67 = var59.d(var66);
        float var68 = var59.d(var67);
        float var69 = var59.d(var68);
        boolean var70 = Float.isNaN(var69);
        if (var70 == null || var70 == 0) {
            // jump to target [offset 22]
        }
        new StringBuilder("Bad path coords for ");
        StringBuilder var75 = new StringBuilder("Bad path coords for ").append(var50);
        StringBuilder var76 = new StringBuilder("Bad path coords for ").append(115);
        String var77 = new StringBuilder("Bad path coords for ").toString();
        int var78 = Log.e("SVGParser", var77);
        return new g$w();
        if (var8 != 113) {
            // jump to target [offset 6]
        }
        new g$w().a(var66, var67, var68, var69);
        float var84 = var77.n();
        float var85 = var77.d(var84);
        boolean var86 = Float.isNaN(var85);
        if (var86 == null || var86 == 0) {
            // jump to target [offset 22]
        }
        new StringBuilder("Bad path coords for ");
        StringBuilder var91 = new StringBuilder("Bad path coords for ").append(var68);
        StringBuilder var92 = new StringBuilder("Bad path coords for ").append(113);
        String var93 = new StringBuilder("Bad path coords for ").toString();
        int var94 = Log.e("SVGParser", var93);
        return new g$w();
        if (var8 != 109) {
            // jump to target [offset 10]
        }
        boolean var99 = new g$w().i();
        if (var99 != null && var99 != 0) {
            // jump to target [offset 4]
        }
        new g$w().b(var84, var85);
        if (var8 != 109) {
            // jump to target [offset 3]
        }
        float var107 = var93.n();
        float var108 = var93.d(var107);
        boolean var109 = Float.isNaN(var108);
        if (var109 == null || var109 == 0) {
            // jump to target [offset 22]
        }
        new StringBuilder("Bad path coords for ");
        StringBuilder var114 = new StringBuilder("Bad path coords for ").append(var84);
        StringBuilder var115 = new StringBuilder("Bad path coords for ").append(113);
        String var116 = new StringBuilder("Bad path coords for ").toString();
        int var117 = Log.e("SVGParser", var116);
        return new g$w();
        if (76 != 76) {
            // jump to target [offset 4]
        }
        // ... (138 additional opcodes)
    }

    private void v(Attributes p0) {
        this.l("<line>", new Object[0]);
        if (this.b == null || this.b == 0) {
            // jump to target [offset 36]
        }
        new g$q();
        new g$q().a = this.a;
        new g$q().b = this.b;
        this.D(new g$q(), p0);
        this.S(new g$q(), p0);
        this.W(new g$q(), p0);
        this.C(new g$q(), p0);
        this.H(new g$q(), p0);
        this.b.h(new g$q());
        return;
        i.j("Invalid document. Root element must be <svg>");
        return;
    }

    public static e v0(String p0) {
        new k$i(p0);
        new k$i(p0).A();
        String var3 = new k$i(p0).r();
        boolean var4 = "defer".equals(var3);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 9]
        }
        new k$i(p0).A();
        String var9 = new k$i(p0).r();
        e$a var10 = k$b.a(var9);
        new k$i(p0).A();
        boolean var12 = new k$i(p0).h();
        if (var12 != null && var12 != 0) {
            // jump to target [offset 43]
        }
        String var16 = new k$i(p0).r();
        Class var17 = var16.getClass();
        boolean var18 = var16.equals("meet");
        if (var18 != null && var18 != 0) {
            // jump to target [offset 25]
        }
        boolean var22 = var16.equals("slice");
        if (var22 == null || var22 == 0) {
            // jump to target [offset 5]
        }
        String var26 = e.a("Invalid preserveAspectRatio definition: ", e$b.X);
        new j(var26);
        throw new j(var26);
        new e("Invalid preserveAspectRatio definition: ", 0);
        return new e("Invalid preserveAspectRatio definition: ", 0);
    }

    private void w(Attributes p0) {
        this.l("<linearGradient>", new Object[0]);
        if (this.b == null || this.b == 0) {
            // jump to target [offset 35]
        }
        new g$m0();
        new g$m0().a = this.a;
        new g$m0().b = this.b;
        this.D(new g$m0(), p0);
        this.S(new g$m0(), p0);
        this.F(new g$m0(), p0);
        this.I(new g$m0(), p0);
        this.b.h(new g$m0());
        this.b = new g$m0();
        return;
        i.j("Invalid document. Root element must be <svg>");
        return;
    }

    private static void w0(g$p0 p0, String p1) {
        e var1 = k.v0(p1);
        p0.o = var1;
        return;
    }

    private void x(Attributes p0) {
        this.l("<marker>", new Object[0]);
        if (this.b == null || this.b == 0) {
            // jump to target [offset 38]
        }
        new g$r();
        new g$r().a = this.a;
        new g$r().b = this.b;
        this.D(new g$r(), p0);
        this.S(new g$r(), p0);
        this.C(new g$r(), p0);
        this.Y(new g$r(), p0);
        this.J(new g$r(), p0);
        this.b.h(new g$r());
        this.b = new g$r();
        return;
        i.j("Invalid document. Root element must be <svg>");
        return;
    }

    private Map x0(k$i p0) {
        new HashMap();
        p0.A();
        String var3 = p0.s(61);
        if (var3 == null || var3 == 0) {
            // jump to target [offset 20]
        }
        boolean var7 = p0.f(61);
        String var8 = p0.q();
        Object var9 = new HashMap().put(var3, var8);
        p0.A();
        String var11 = p0.s(61);
        return new HashMap();
    }

    private void y(Attributes p0) {
        this.l("<mask>", new Object[0]);
        if (this.b == null || this.b == 0) {
            // jump to target [offset 35]
        }
        new g$s();
        new g$s().a = this.a;
        new g$s().b = this.b;
        this.D(new g$s(), p0);
        this.S(new g$s(), p0);
        this.C(new g$s(), p0);
        this.K(new g$s(), p0);
        this.b.h(new g$s());
        this.b = new g$s();
        return;
        i.j("Invalid document. Root element must be <svg>");
        return;
    }

    private static g$e0$e y0(String p0) {
        Class var1 = p0.getClass();
        int var2 = p0.hashCode();
        boolean var3 = p0.equals("optimizeSpeed");
        if (var3 != null && var3 != 0) {
            // jump to target [offset 3]
        }
        boolean var7 = var3.equals("auto");
        if (var7 != null && var7 != 0) {
            // jump to target [offset 3]
        }
        boolean var11 = var7.equals("optimizeQuality");
        if (var11 != null && var11 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        return g$e0$e.Y;
        return g$e0$e.q;
        return g$e0$e.X;
    }

    private static Set z0(String p0) {
        new k$i(p0);
        new HashSet();
        boolean var3 = new k$i(p0).h();
        if (var3 != null && var3 != 0) {
            // jump to target [offset 33]
        }
        String var7 = new k$i(p0).r();
        boolean var8 = var7.startsWith("http://www.w3.org/TR/SVG11/feature#");
        if (var8 == null || var8 == 0) {
            // jump to target [offset 12]
        }
        String var12 = var7.substring(35);
        boolean var13 = new HashSet().add(var12);
        boolean var14 = new HashSet().add("UNSUPPORTED");
        new k$i(p0).A();
        return new HashSet();
    }

    public g z(InputStream p0, boolean p1) {
        boolean var1 = p0.markSupported();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 8]
        }
        new BufferedInputStream(p0);
        new BufferedInputStream(p0).mark(3);
        int var7 = new BufferedInputStream(p0).read();
        int var8 = new BufferedInputStream(p0).read();
        new BufferedInputStream(p0).reset();
        if (var7 != 35615) {
            // jump to target [offset 13]
        }
        new GZIPInputStream(new BufferedInputStream(p0));
        new BufferedInputStream(new GZIPInputStream(new BufferedInputStream(p0)));
        new BufferedInputStream(new GZIPInputStream(new BufferedInputStream(p0))).mark(4096);
        this.L0(new BufferedInputStream(new GZIPInputStream(new BufferedInputStream(p0))), p1);
        new BufferedInputStream(new GZIPInputStream(new BufferedInputStream(p0))).close();
        int var18 = Log.e("SVGParser", "Exception thrown closing input stream");
        return this.a;
        this.a.close();
        int var21 = Log.e("SVGParser", "Exception thrown closing input stream");
        throw p1;
    }
}
