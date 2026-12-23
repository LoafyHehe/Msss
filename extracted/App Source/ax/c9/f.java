// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c9.f (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c9;

import android.graphics.drawable.Drawable;
import ax.f8.g;
import ax.i8.h;
import ax.i8.j;
import ax.i8.m;
import ax.l8.h;
import java.util.Map;

public class f implements Cloneable {

    private Map A0;
    private Class B0;
    private boolean C0;
    private Resources$Theme D0;
    private boolean E0;
    private boolean F0;
    private boolean G0;
    private boolean H0;
    private float X;
    private h Y;
    private g Z;
    private Drawable n0;
    private int o0;
    private Drawable p0;
    private int q;
    private int q0;
    private boolean r0;
    private int s0;
    private int t0;
    private h u0;
    private boolean v0;
    private boolean w0;
    private Drawable x0;
    private int y0;
    private j z0;

    public f() {
        new Object();
        new Object().X = 1065353216;
        new Object().Y = h.e;
        new Object().Z = g.Y;
        new Object().r0 = 1;
        new Object().s0 = -1;
        new Object().t0 = -1;
        a var8 = a.c();
        new Object().u0 = var8;
        new Object().w0 = 1;
        new j();
        new Object().z0 = new j();
        new HashMap();
        new Object().A0 = new HashMap();
        new Object().B0 = Object.class;
        new Object().H0 = 1;
        return;
    }

    private boolean C(int p0) {
        boolean var1 = f.D(this.q, p0);
        return var1;
    }

    private static boolean D(int p0, int p1) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    private f L() {
        if (this.C0 != null && this.C0 != 0) {
            // jump to target [offset 3]
        }
        return this;
        d.u("You cannot modify locked RequestOptions, consider clone()");
        return 0;
    }

    public static f N(h p0) {
        new f();
        f var2 = new f().M(p0);
        return var2;
    }

    public static f e(Class p0) {
        new f();
        f var2 = new f().d(p0);
        return var2;
    }

    public static f g(h p0) {
        new f();
        f var2 = new f().f(p0);
        return var2;
    }

    public final boolean A() {
        boolean var1 = this.C(8);
        return var1;
    }

    public boolean B() {
        return this.H0;
    }

    public final boolean E() {
        return this.v0;
    }

    public final boolean F() {
        boolean var1 = i.r(this.t0, this.s0);
        return var1;
    }

    public f G() {
        this.C0 = 1;
        return this;
    }

    public f H(m p0) {
        if (this.E0 == null || this.E0 == 0) {
            // jump to target [offset 11]
        }
        f var4 = this.c();
        f var5 = var4.H(p0);
        return var5;
        f var7 = this.I(Bitmap.class, var5);
        new c(var5);
        f var9 = this.I(BitmapDrawable.class, new c(var5));
        new f(var5);
        f var11 = this.I(c.class, new f(var5));
        f var12 = this.L();
        return var12;
    }

    public f I(Class p0, m p1) {
        if (this.E0 == null || this.E0 == 0) {
            // jump to target [offset 11]
        }
        f var4 = this.c();
        f var5 = var4.I(p0, p1);
        return var5;
        Object var7 = h.d(var5);
        Object var8 = h.d(p1);
        Object var9 = this.A0.put(var5, p1);
        this.w0 = 1;
        this.q = this.q;
        this.H0 = 0;
        f var13 = this.L();
        return var13;
    }

    public f J(int p0, int p1) {
        if (this.E0 == null || this.E0 == 0) {
            // jump to target [offset 11]
        }
        f var4 = this.c();
        f var5 = var4.J(p0, p1);
        return var5;
        this.t0 = var5;
        this.s0 = p1;
        this.q = this.q;
        f var10 = this.L();
        return var10;
    }

    public f K(g p0) {
        if (this.E0 == null || this.E0 == 0) {
            // jump to target [offset 11]
        }
        f var4 = this.c();
        f var5 = var4.K(p0);
        return var5;
        Object var7 = h.d(var5);
        this.Z = var7;
        this.q = this.q;
        f var10 = this.L();
        return var10;
    }

    public f M(h p0) {
        if (this.E0 == null || this.E0 == 0) {
            // jump to target [offset 11]
        }
        f var4 = this.c();
        f var5 = var4.M(p0);
        return var5;
        Object var7 = h.d(var5);
        this.u0 = var7;
        this.q = this.q;
        f var10 = this.L();
        return var10;
    }

    public f O(float p0) {
        if (this.E0 == null || this.E0 == 0) {
            // jump to target [offset 11]
        }
        f var4 = this.c();
        f var5 = var4.O(p0);
        return var5;
        if (0 < 0) {
            // jump to target [offset 21]
        }
        if (1065353216 > 0) {
            // jump to target [offset 15]
        }
        this.X = var5;
        this.q = this.q;
        f var15 = this.L();
        return var15;
        g.l("sizeMultiplier must be between 0 and 1");
        return 0;
    }

    public f P(boolean p0) {
        if (this.E0 == null || this.E0 == 0) {
            // jump to target [offset 11]
        }
        f var4 = this.c();
        f var5 = var4.P(1);
        return var5;
        this.r0 = var5;
        this.q = this.q;
        f var9 = this.L();
        return var9;
    }

    public f Q(m p0) {
        if (this.E0 == null || this.E0 == 0) {
            // jump to target [offset 11]
        }
        f var4 = this.c();
        f var5 = var4.Q(p0);
        return var5;
        f var7 = this.H(var5);
        this.v0 = 1;
        this.q = this.q;
        f var10 = this.L();
        return var10;
    }

    public f a(f p0) {
        if (this.E0 == null || this.E0 == 0) {
            // jump to target [offset 11]
        }
        f var4 = this.c();
        f var5 = var4.a(p0);
        return var5;
        boolean var7 = f.D(var5.q, 2);
        if (var7 == null || var7 == 0) {
            // jump to target [offset 6]
        }
        this.X = var5.X;
        boolean var12 = f.D(var5.q, 262144);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 6]
        }
        this.F0 = var5.F0;
        boolean var17 = f.D(var5.q, 4);
        if (var17 == null || var17 == 0) {
            // jump to target [offset 6]
        }
        this.Y = var5.Y;
        boolean var22 = f.D(var5.q, 8);
        if (var22 == null || var22 == 0) {
            // jump to target [offset 6]
        }
        this.Z = var5.Z;
        boolean var27 = f.D(var5.q, 16);
        if (var27 == null || var27 == 0) {
            // jump to target [offset 6]
        }
        this.n0 = var5.n0;
        boolean var32 = f.D(var5.q, 32);
        if (var32 == null || var32 == 0) {
            // jump to target [offset 6]
        }
        this.o0 = var5.o0;
        boolean var37 = f.D(var5.q, 64);
        if (var37 == null || var37 == 0) {
            // jump to target [offset 6]
        }
        this.p0 = var5.p0;
        boolean var42 = f.D(var5.q, 128);
        if (var42 == null || var42 == 0) {
            // jump to target [offset 6]
        }
        this.q0 = var5.q0;
        boolean var47 = f.D(var5.q, 256);
        if (var47 == null || var47 == 0) {
            // jump to target [offset 6]
        }
        this.r0 = var5.r0;
        boolean var52 = f.D(var5.q, 512);
        if (var52 == null || var52 == 0) {
            // jump to target [offset 10]
        }
        this.t0 = var5.t0;
        this.s0 = var5.s0;
        boolean var58 = f.D(var5.q, 1024);
        if (var58 == null || var58 == 0) {
            // jump to target [offset 6]
        }
        this.u0 = var5.u0;
        boolean var63 = f.D(var5.q, 4096);
        if (var63 == null || var63 == 0) {
            // jump to target [offset 6]
        }
        this.B0 = var5.B0;
        boolean var68 = f.D(var5.q, 8192);
        if (var68 == null || var68 == 0) {
            // jump to target [offset 6]
        }
        this.x0 = var5.x0;
        boolean var73 = f.D(var5.q, 16384);
        if (var73 == null || var73 == 0) {
            // jump to target [offset 6]
        }
        this.y0 = var5.y0;
        boolean var78 = f.D(var5.q, 32768);
        if (var78 == null || var78 == 0) {
            // jump to target [offset 6]
        }
        this.D0 = var5.D0;
        boolean var83 = f.D(var5.q, 65536);
        if (var83 == null || var83 == 0) {
            // jump to target [offset 6]
        }
        this.w0 = var5.w0;
        boolean var88 = f.D(var5.q, 131072);
        if (var88 == null || var88 == 0) {
            // jump to target [offset 6]
        }
        this.v0 = var5.v0;
        boolean var93 = f.D(var5.q, 2048);
        if (var93 == null || var93 == 0) {
            // jump to target [offset 13]
        }
        this.A0.putAll(var5.A0);
        this.H0 = var5.H0;
        boolean var99 = f.D(var5.q, 524288);
        if (var99 == null || var99 == 0) {
            // jump to target [offset 6]
        }
        this.G0 = var5.G0;
        if (this.w0 != null && this.w0 != 0) {
            // jump to target [offset 21]
        }
        this.A0.clear();
        this.v0 = 0;
        this.q = this.q;
        this.H0 = 1;
        this.q = this.q;
        this.z0.d(var5.z0);
        f var113 = this.L();
        return var113;
    }

    public f b() {
        if (this.C0 == null || this.C0 == 0) {
            // jump to target [offset 14]
        }
        if (this.E0 == null || this.E0 == 0) {
            // jump to target [offset 3]
        }
        d.u("You cannot auto lock an already locked options object, try clone() first");
        return 0;
        this.E0 = 1;
        f var10 = this.G();
        return var10;
    }

    public f c() {
        Object var1 = super.clone();
        new j();
        var1.z0 = new j();
        new j().d(this.z0);
        new HashMap();
        var1.A0 = new HashMap();
        new HashMap().putAll(this.A0);
        var1.C0 = 0;
        var1.E0 = 0;
        return var1;
        g.j(var1);
        return 0;
    }

    public Object clone() {
        f var1 = this.c();
        return var1;
    }

    public f d(Class p0) {
        if (this.E0 == null || this.E0 == 0) {
            // jump to target [offset 11]
        }
        f var4 = this.c();
        f var5 = var4.d(p0);
        return var5;
        Object var7 = h.d(var5);
        this.B0 = var7;
        this.q = this.q;
        f var10 = this.L();
        return var10;
    }

    public boolean equals(Object p0) {
        if ((p0 instanceof f) == null || (p0 instanceof f) == 0) {
            // jump to target [offset 172]
        }
        int var4 = Float.compare(p0.X, this.X);
        if (var4 != null && var4 != 0) {
            // jump to target [offset 160]
        }
        if (this.o0 != p0.o0) {
            // jump to target [offset 154]
        }
        boolean var11 = i.c(this.n0, p0.n0);
        if (var11 == null || var11 == 0) {
            // jump to target [offset 144]
        }
        if (this.q0 != p0.q0) {
            // jump to target [offset 138]
        }
        boolean var18 = i.c(this.p0, p0.p0);
        if (var18 == null || var18 == 0) {
            // jump to target [offset 128]
        }
        if (this.y0 != p0.y0) {
            // jump to target [offset 122]
        }
        boolean var25 = i.c(this.x0, p0.x0);
        if (var25 == null || var25 == 0) {
            // jump to target [offset 112]
        }
        if (this.r0 != p0.r0) {
            // jump to target [offset 106]
        }
        if (this.s0 != p0.s0) {
            // jump to target [offset 100]
        }
        if (this.t0 != p0.t0) {
            // jump to target [offset 94]
        }
        if (this.v0 != p0.v0) {
            // jump to target [offset 88]
        }
        if (this.w0 != p0.w0) {
            // jump to target [offset 82]
        }
        if (this.F0 != p0.F0) {
            // jump to target [offset 76]
        }
        if (this.G0 != p0.G0) {
            // jump to target [offset 70]
        }
        boolean var50 = this.Y.equals(p0.Y);
        if (var50 == null || var50 == 0) {
            // jump to target [offset 60]
        }
        if (this.Z != p0.Z) {
            // jump to target [offset 54]
        }
        boolean var57 = this.z0.equals(p0.z0);
        if (var57 == null || var57 == 0) {
            // jump to target [offset 44]
        }
        boolean var61 = this.A0.equals(p0.A0);
        if (var61 == null || var61 == 0) {
            // jump to target [offset 34]
        }
        boolean var65 = this.B0.equals(p0.B0);
        if (var65 == null || var65 == 0) {
            // jump to target [offset 24]
        }
        boolean var69 = i.c(this.u0, p0.u0);
        if (var69 == null || var69 == 0) {
            // jump to target [offset 14]
        }
        boolean var73 = i.c(this.D0, p0.D0);
        if (var73 == null || var73 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public f f(h p0) {
        if (this.E0 == null || this.E0 == 0) {
            // jump to target [offset 11]
        }
        f var4 = this.c();
        f var5 = var4.f(p0);
        return var5;
        Object var7 = h.d(var5);
        this.Y = var7;
        this.q = this.q;
        f var10 = this.L();
        return var10;
    }

    public final h h() {
        return this.Y;
    }

    public int hashCode() {
        int var1 = i.j(this.X);
        int var2 = i.l(this.o0, var1);
        int var3 = i.m(this.n0, var2);
        int var4 = i.l(this.q0, var3);
        int var5 = i.m(this.p0, var4);
        int var6 = i.l(this.y0, var5);
        int var7 = i.m(this.x0, var6);
        int var8 = i.n(this.r0, var7);
        int var9 = i.l(this.s0, var8);
        int var10 = i.l(this.t0, var9);
        int var11 = i.n(this.v0, var10);
        int var12 = i.n(this.w0, var11);
        int var13 = i.n(this.F0, var12);
        int var14 = i.n(this.G0, var13);
        int var15 = i.m(this.Y, var14);
        int var16 = i.m(this.Z, var15);
        int var17 = i.m(this.z0, var16);
        int var18 = i.m(this.A0, var17);
        int var19 = i.m(this.B0, var18);
        int var20 = i.m(this.u0, var19);
        int var21 = i.m(this.D0, var20);
        return var21;
    }

    public final int i() {
        return this.o0;
    }

    public final Drawable j() {
        return this.n0;
    }

    public final Drawable k() {
        return this.x0;
    }

    public final int l() {
        return this.y0;
    }

    public final boolean m() {
        return this.G0;
    }

    public final j n() {
        return this.z0;
    }

    public final int o() {
        return this.s0;
    }

    public final int p() {
        return this.t0;
    }

    public final Drawable q() {
        return this.p0;
    }

    public final int r() {
        return this.q0;
    }

    public final g s() {
        return this.Z;
    }

    public final Class t() {
        return this.B0;
    }

    public final h u() {
        return this.u0;
    }

    public final float v() {
        return this.X;
    }

    public final Resources$Theme w() {
        return this.D0;
    }

    public final Map x() {
        return this.A0;
    }

    public final boolean y() {
        return this.F0;
    }

    public final boolean z() {
        return this.r0;
    }
}
