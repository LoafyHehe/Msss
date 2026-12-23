// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c9.f (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c9;

import android.graphics.drawable.Drawable;
import ax.f8.g;
import ax.i8.j;
import ax.i8.m;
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
    private ax.l8.h Y;
    private g Z;
    private Drawable n0;
    private int o0;
    private Drawable p0;
    private int q;
    private int q0;
    private boolean r0;
    private int s0;
    private int t0;
    private ax.i8.h u0;
    private boolean v0;
    private boolean w0;
    private Drawable x0;
    private int y0;
    private j z0;

    public f() {
        super();
        this.X = 1065353216;
        this.Y = ax.l8.h.e;
        this.Z = g.Y;
        this.r0 = true;
        this.s0 = -1;
        this.t0 = -1;
        a var1 = a.c();
        this.u0 = var1;
        this.w0 = true;
        j var2 = new j();
        this.z0 = var2;
        HashMap var3 = new HashMap();
        this.A0 = var3;
        this.B0 = Object.class;
        this.H0 = true;
        return;
    }

    private boolean C(int p0) {
        boolean var1 = f.D(this.q, p0);
        return var1;
    }

    private static boolean D(int p0, int p1) {
        if ((p0 & p1) != 0) {
            return true;
        }
        return false;
    }

    private f L() {
        if (!this.C0) {
            return this;
        }
        d.u("You cannot modify locked RequestOptions, consider clone()");
        return null;
    }

    public static f N(ax.i8.h p0) {
        f var1 = new f();
        f var2 = var1.M(p0);
        return var2;
    }

    public static f e(Class p0) {
        f var1 = new f();
        f var2 = var1.d(p0);
        return var2;
    }

    public static f g(ax.l8.h p0) {
        f var1 = new f();
        f var2 = var1.f(p0);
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
        this.C0 = true;
        return this;
    }

    public f H(m p0) {
        if (this.E0) {
            f var1 = this.c();
            f var2 = var1.H(p0);
            return var2;
        }
        f var3 = this.I(Bitmap.class, p0);
        c var4 = new c(p0);
        f var5 = this.I(BitmapDrawable.class, var4);
        f var6 = new f(p0);
        f var7 = this.I(c.class, var6);
        f var8 = this.L();
        return var8;
    }

    public f I(Class p0, m p1) {
        if (this.E0) {
            f var1 = this.c();
            f var2 = var1.I(p0, p1);
            return var2;
        }
        Object var3 = ax.g9.h.d(p0);
        Object var4 = ax.g9.h.d(p1);
        Object var5 = this.A0.put(p0, p1);
        this.w0 = true;
        this.q = (this.q | 67584);
        this.H0 = false;
        f var6 = this.L();
        return var6;
    }

    public f J(int p0, int p1) {
        if (this.E0) {
            f var1 = this.c();
            f var2 = var1.J(p0, p1);
            return var2;
        }
        this.t0 = p0;
        this.s0 = p1;
        this.q = (this.q | this.q);
        f var3 = this.L();
        return var3;
    }

    public f K(g p0) {
        if (this.E0) {
            f var1 = this.c();
            f var2 = var1.K(p0);
            return var2;
        }
        Object var3 = ax.g9.h.d(p0);
        this.Z = var3;
        this.q = (this.q | this.q);
        f var4 = this.L();
        return var4;
    }

    public f M(ax.i8.h p0) {
        if (this.E0) {
            f var1 = this.c();
            f var2 = var1.M(p0);
            return var2;
        }
        Object var3 = ax.g9.h.d(p0);
        this.u0 = var3;
        this.q = (this.q | this.q);
        f var4 = this.L();
        return var4;
    }

    public f O(float p0) {
        if (this.E0) {
            f var1 = this.c();
            f var2 = var1.O(p0);
            return var2;
        }
        if (0 >= 0) {
            if (1065353216 <= 0) {
                this.X = p0;
                this.q = (this.q | this.q);
                f var3 = this.L();
                return var3;
            }
        }
        g.l("sizeMultiplier must be between 0 and 1");
        return null;
    }

    public f P(boolean p0) {
        if (this.E0) {
            f var1 = this.c();
            f var2 = var1.P(true);
            return var2;
        }
        this.r0 = (p0 ^ 1);
        this.q = (this.q | this.q);
        f var3 = this.L();
        return var3;
    }

    public f Q(m p0) {
        if (this.E0) {
            f var1 = this.c();
            f var2 = var1.Q(p0);
            return var2;
        }
        f var3 = this.H(p0);
        this.v0 = true;
        this.q = (this.q | 131072);
        f var4 = this.L();
        return var4;
    }

    public f a(f p0) {
        if (this.E0) {
            f var1 = this.c();
            f var2 = var1.a(p0);
            return var2;
        }
        boolean var3 = f.D(p0.q, 2);
        if (var3) {
            this.X = p0.X;
        }
        boolean var4 = f.D(p0.q, 262144);
        if (var4) {
            this.F0 = p0.F0;
        }
        boolean var5 = f.D(p0.q, 4);
        if (var5) {
            this.Y = p0.Y;
        }
        boolean var6 = f.D(p0.q, 8);
        if (var6) {
            this.Z = p0.Z;
        }
        boolean var7 = f.D(p0.q, 16);
        if (var7) {
            this.n0 = p0.n0;
        }
        boolean var8 = f.D(p0.q, 32);
        if (var8) {
            this.o0 = p0.o0;
        }
        boolean var9 = f.D(p0.q, 64);
        if (var9) {
            this.p0 = p0.p0;
        }
        boolean var10 = f.D(p0.q, 128);
        if (var10) {
            this.q0 = p0.q0;
        }
        boolean var11 = f.D(p0.q, 256);
        if (var11) {
            this.r0 = p0.r0;
        }
        boolean var12 = f.D(p0.q, 512);
        if (var12) {
            this.t0 = p0.t0;
            this.s0 = p0.s0;
        }
        boolean var13 = f.D(p0.q, 1024);
        if (var13) {
            this.u0 = p0.u0;
        }
        boolean var14 = f.D(p0.q, 4096);
        if (var14) {
            this.B0 = p0.B0;
        }
        boolean var15 = f.D(p0.q, 8192);
        if (var15) {
            this.x0 = p0.x0;
        }
        boolean var16 = f.D(p0.q, 16384);
        if (var16) {
            this.y0 = p0.y0;
        }
        boolean var17 = f.D(p0.q, 32768);
        if (var17) {
            this.D0 = p0.D0;
        }
        boolean var18 = f.D(p0.q, 65536);
        if (var18) {
            this.w0 = p0.w0;
        }
        boolean var19 = f.D(p0.q, 131072);
        if (var19) {
            this.v0 = p0.v0;
        }
        boolean var20 = f.D(p0.q, 2048);
        if (var20) {
            this.A0.putAll(p0.A0);
            this.H0 = p0.H0;
        }
        boolean var21 = f.D(p0.q, 524288);
        if (var21) {
            this.G0 = p0.G0;
        }
        if (!this.w0) {
            this.A0.clear();
            this.v0 = false;
            this.q = (this.q & -133121);
            this.H0 = true;
        }
        this.q = (this.q | p0.q);
        this.z0.d(p0.z0);
        f var22 = this.L();
        return var22;
    }

    public f b() {
        if (this.C0) {
            if (this.E0) {
            } else {
                d.u("You cannot auto lock an already locked options object, try clone() first");
                return null;
            }
        }
        this.E0 = true;
        f var1 = this.G();
        return var1;
    }

    public f c() {
        Object var1 = super.clone();
        j var2 = new j();
        var1.z0 = var2;
        var2.d(this.z0);
        HashMap var3 = new HashMap();
        var1.A0 = var3;
        var3.putAll(this.A0);
        var1.C0 = false;
        var1.E0 = false;
        return var1;
        g.j(var4);
        return null;
    }

    public Object clone() {
        f var1 = this.c();
        return var1;
    }

    public f d(Class p0) {
        if (this.E0) {
            f var1 = this.c();
            f var2 = var1.d(p0);
            return var2;
        }
        Object var3 = ax.g9.h.d(p0);
        this.B0 = var3;
        this.q = (this.q | this.q);
        f var4 = this.L();
        return var4;
    }

    public boolean equals(Object p0) {
        if ((p0 instanceof f)) {
            int var1 = Float.compare(p0.X, this.X);
            if (var1 == 0) {
                if (this.o0 == p0.o0) {
                    boolean var2 = i.c(this.n0, p0.n0);
                    if (var2) {
                        if (this.q0 == p0.q0) {
                            boolean var3 = i.c(this.p0, p0.p0);
                            if (var3) {
                                if (this.y0 != p0.y0) { break; }
                                boolean var4 = i.c(this.x0, p0.x0);
                                if (!var4) { break; }
                                if (this.r0 != p0.r0) { break; }
                                if (this.s0 != p0.s0) { break; }
                                if (this.t0 != p0.t0) { break; }
                                if (this.v0 != p0.v0) { break; }
                                if (this.w0 != p0.w0) { break; }
                                if (this.F0 != p0.F0) { break; }
                                if (this.G0 != p0.G0) { break; }
                                boolean var5 = this.Y.equals(p0.Y);
                                if (!var5) { break; }
                                if (this.Z != p0.Z) { break; }
                                boolean var6 = this.z0.equals(p0.z0);
                                if (!var6) { break; }
                                boolean var7 = this.A0.equals(p0.A0);
                                if (!var7) { break; }
                                boolean var8 = this.B0.equals(p0.B0);
                                if (!var8) { break; }
                                boolean var9 = i.c(this.u0, p0.u0);
                                if (!var9) { break; }
                                boolean var10 = i.c(this.D0, p0.D0);
                                if (!var10) { break; }
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public f f(ax.l8.h p0) {
        if (this.E0) {
            f var1 = this.c();
            f var2 = var1.f(p0);
            return var2;
        }
        Object var3 = ax.g9.h.d(p0);
        this.Y = var3;
        this.q = (this.q | this.q);
        f var4 = this.L();
        return var4;
    }

    public final ax.l8.h h() {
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

    public final ax.i8.h u() {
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
