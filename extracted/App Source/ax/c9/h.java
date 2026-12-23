// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c9.h (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c9;

import android.graphics.drawable.Drawable;
import ax.d9.d;
import ax.d9.e;
import ax.e9.c;
import ax.f8.e;
import ax.f8.g;
import ax.h9.b;
import ax.i8.a;
import ax.l8.i;
import ax.l8.o;
import ax.l8.s;
import ax.x0.d;

public final class h implements b, d, g, a$f {

    private static final d F0;
    private static boolean G0;
    private Drawable A0;
    private Drawable B0;
    private Drawable C0;
    private int D0;
    private int E0;
    private final b X;
    private c Y;
    private e Z;
    private Object n0;
    private Class o0;
    private f p0;
    private final String q;
    private int q0;
    private int r0;
    private g s0;
    private e t0;
    private i u0;
    private c v0;
    private s w0;
    private i$d x0;
    private long y0;
    private h$b z0;

    static {
        new h$a();
        d var2 = a.d(150, new h$a());
        h.F0 = var2;
        h.G0 = 1;
        return;
    }

    public h() {
        new Object();
        int var2 = new Object().hashCode();
        String var3 = String.valueOf(var2);
        new Object().q = var3;
        b var5 = b.a();
        new Object().X = var5;
        return;
    }

    private void A(s p0) {
        this.u0.k(p0);
        this.w0 = 0;
        return;
    }

    private void B() {
        boolean var1 = this.e();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return;
        if (this.n0 != null && this.n0 != 0) {
            // jump to target [offset 7]
        }
        Drawable var9 = this.n();
        if (0 != null && 0 != 0) {
            // jump to target [offset 6]
        }
        Drawable var13 = this.m();
        if (var13 != null && var13 != 0) {
            // jump to target [offset 6]
        }
        Drawable var17 = this.o();
        this.t0.e(var17);
        return;
    }

    private boolean e() {
        if (this.Y == null || this.Y == 0) {
            // jump to target [offset 11]
        }
        boolean var4 = this.Y.a(this);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    private boolean k() {
        if (this.Y == null || this.Y == 0) {
            // jump to target [offset 11]
        }
        boolean var4 = this.Y.c(this);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    private Drawable m() {
        if (this.A0 != null && this.A0 != 0) {
            // jump to target [offset 32]
        }
        Drawable var4 = this.p0.j();
        this.A0 = var4;
        if (var4 != null && var4 != 0) {
            // jump to target [offset 22]
        }
        int var9 = this.p0.i();
        if (var9 <= 0) {
            // jump to target [offset 14]
        }
        int var13 = this.p0.i();
        Drawable var14 = this.r(var13);
        this.A0 = var14;
        return this.A0;
    }

    private Drawable n() {
        if (this.C0 != null && this.C0 != 0) {
            // jump to target [offset 32]
        }
        Drawable var4 = this.p0.k();
        this.C0 = var4;
        if (var4 != null && var4 != 0) {
            // jump to target [offset 22]
        }
        int var9 = this.p0.l();
        if (var9 <= 0) {
            // jump to target [offset 14]
        }
        int var13 = this.p0.l();
        Drawable var14 = this.r(var13);
        this.C0 = var14;
        return this.C0;
    }

    private Drawable o() {
        if (this.B0 != null && this.B0 != 0) {
            // jump to target [offset 32]
        }
        Drawable var4 = this.p0.q();
        this.B0 = var4;
        if (var4 != null && var4 != 0) {
            // jump to target [offset 22]
        }
        int var9 = this.p0.r();
        if (var9 <= 0) {
            // jump to target [offset 14]
        }
        int var13 = this.p0.r();
        Drawable var14 = this.r(var13);
        this.B0 = var14;
        return this.B0;
    }

    private void p(e p0, Object p1, Class p2, f p3, int p4, int p5, g p6, e p7, e p8, c p9, i p10, c p11) {
        this.Z = p0;
        this.n0 = p1;
        this.o0 = p2;
        this.p0 = p3;
        this.q0 = p4;
        this.r0 = p5;
        this.s0 = p6;
        this.t0 = p7;
        this.Y = p9;
        this.u0 = p10;
        this.v0 = p11;
        this.z0 = h$b.q;
        return;
    }

    private boolean q() {
        if (this.Y == null || this.Y == 0) {
            // jump to target [offset 11]
        }
        boolean var4 = this.Y.b();
        if (var4 != null && var4 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    private Drawable r(int p0) {
        if (h.G0 == null || h.G0 == 0) {
            // jump to target [offset 7]
        }
        Drawable var4 = this.t(p0);
        return var4;
        Drawable var6 = this.s(var4);
        return var6;
    }

    private Drawable s(int p0) {
        Resources var1 = this.Z.getResources();
        Resources$Theme var2 = this.p0.w();
        Drawable var3 = g$a.a(var1, p0, var2);
        return var3;
    }

    private Drawable t(int p0) {
        Drawable var1 = i.b(this.Z, p0);
        return var1;
        h.G0 = 0;
        Drawable var4 = this.s(var1);
        return var4;
    }

    private void u(String p0) {
        StringBuilder var1 = g.k(p0, " this: ");
        StringBuilder var2 = var1.append(this.q);
        String var3 = var1.toString();
        int var4 = Log.v("Request", var3);
        return;
    }

    private static int v(int p0, float p1) {
        if (p0 != -2147483648) {
            // jump to target [offset 3]
        }
        return p0;
        int var5 = Math.round(p1);
        return var5;
    }

    private void w() {
        if (this.Y == null || this.Y == 0) {
            // jump to target [offset 5]
        }
        this.Y.e(this);
        return;
    }

    public static h x(e p0, Object p1, Class p2, f p3, int p4, int p5, g p6, e p7, e p8, c p9, i p10, c p11) {
        Object var1 = h.F0.b();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 7]
        }
        new h();
        new h().p(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11);
        return new h();
    }

    private void y(o p0, int p1) {
        this.X.c();
        int var2 = this.Z.d();
        if (var2 > p1) {
            // jump to target [offset 54]
        }
        new StringBuilder("Load failed for ");
        StringBuilder var7 = new StringBuilder("Load failed for ").append(this.n0);
        StringBuilder var8 = new StringBuilder("Load failed for ").append(" with size [");
        StringBuilder var9 = new StringBuilder("Load failed for ").append(this.D0);
        StringBuilder var10 = new StringBuilder("Load failed for ").append("x");
        StringBuilder var11 = new StringBuilder("Load failed for ").append(this.E0);
        StringBuilder var12 = new StringBuilder("Load failed for ").append("]");
        String var13 = new StringBuilder("Load failed for ").toString();
        int var14 = Log.w("Glide", var13, p0);
        if (var2 > 4) {
            // jump to target [offset 5]
        }
        p0.g("Glide");
        this.x0 = 0;
        this.z0 = h$b.n0;
        this.B();
        return;
    }

    private void z(s p0, Object p1, a p2) {
        boolean var1 = this.q();
        this.z0 = h$b.Z;
        this.w0 = p0;
        int var4 = this.Z.d();
        if (var4 > 3) {
            // jump to target [offset 86]
        }
        new StringBuilder("Finished loading ");
        Class var9 = p1.getClass();
        String var10 = var9.getSimpleName();
        StringBuilder var11 = new StringBuilder("Finished loading ").append(var10);
        StringBuilder var12 = new StringBuilder("Finished loading ").append(" from ");
        StringBuilder var13 = new StringBuilder("Finished loading ").append(p2);
        StringBuilder var14 = new StringBuilder("Finished loading ").append(" for ");
        StringBuilder var15 = new StringBuilder("Finished loading ").append(this.n0);
        StringBuilder var16 = new StringBuilder("Finished loading ").append(" with size [");
        StringBuilder var17 = new StringBuilder("Finished loading ").append(this.D0);
        StringBuilder var18 = new StringBuilder("Finished loading ").append("x");
        StringBuilder var19 = new StringBuilder("Finished loading ").append(this.E0);
        StringBuilder var20 = new StringBuilder("Finished loading ").append("] in ");
        double var21 = d.a(this.y0, r2);
        StringBuilder var22 = new StringBuilder("Finished loading ").append(var21, r2);
        StringBuilder var23 = new StringBuilder("Finished loading ").append(" ms");
        String var24 = new StringBuilder("Finished loading ").toString();
        int var25 = Log.d("Glide", var24);
        b var26 = this.v0.a(p2, var1);
        this.t0.l(p1, var26);
        this.w();
        return;
    }

    public void a(s p0, a p1) {
        this.X.c();
        this.x0 = 0;
        if (p0 != null && p0 != 0) {
            // jump to target [offset 32]
        }
        new StringBuilder("Expected to receive a Resource<R> with an object of ");
        StringBuilder var7 = new StringBuilder("Expected to receive a Resource<R> with an object of ").append(this.o0);
        StringBuilder var8 = new StringBuilder("Expected to receive a Resource<R> with an object of ").append(" inside, but instead got null.");
        String var9 = new StringBuilder("Expected to receive a Resource<R> with an object of ").toString();
        new o(var9);
        this.b(new o(var9));
        return;
        Object var13 = new o(var9).get();
        if (var13 == null || var13 == 0) {
            // jump to target [offset 33]
        }
        Class var17 = var13.getClass();
        boolean var18 = this.o0.isAssignableFrom(var17);
        if (var18 != null && var18 != 0) {
            // jump to target [offset 3]
        }
        boolean var22 = this.k();
        if (var22 != null && var22 != 0) {
            // jump to target [offset 10]
        }
        this.A(new o(var9));
        this.z0 = h$b.Z;
        return;
        this.z(h$b.Z, var13, var9);
        return;
        this.A(h$b.Z);
        new StringBuilder("Expected to receive an object of ");
        StringBuilder var33 = new StringBuilder("Expected to receive an object of ").append(this.o0);
        StringBuilder var34 = new StringBuilder("Expected to receive an object of ").append(" but instead got ");
        if (var13 == null || var13 == 0) {
            // jump to target [offset 7]
        }
        Class var38 = var13.getClass();
        StringBuilder var39 = new StringBuilder("Expected to receive an object of ").append("");
        StringBuilder var40 = new StringBuilder("Expected to receive an object of ").append("{");
        StringBuilder var41 = new StringBuilder("Expected to receive an object of ").append(var13);
        StringBuilder var42 = new StringBuilder("Expected to receive an object of ").append("} inside Resource{");
        StringBuilder var43 = new StringBuilder("Expected to receive an object of ").append(h$b.Z);
        StringBuilder var44 = new StringBuilder("Expected to receive an object of ").append("}.");
        if (var13 == null || var13 == 0) {
            // jump to target [offset 3]
        }
        StringBuilder var48 = new StringBuilder("Expected to receive an object of ").append(" To indicate failure return a null Resource object, rather than a Resource object containing null data.");
        String var49 = new StringBuilder("Expected to receive an object of ").toString();
        new o(var49);
        this.b(new o(var49));
        return;
    }

    public void b(o p0) {
        this.y(p0, 5);
        return;
    }

    public void c(int p0, int p1) {
        this.X.c();
        boolean var2 = Log.isLoggable("Request", 2);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 25]
        }
        new StringBuilder("Got onSizeReady in ");
        double var7 = d.a(this.y0, r5);
        StringBuilder var8 = new StringBuilder("Got onSizeReady in ").append(var7, r5);
        String var9 = new StringBuilder("Got onSizeReady in ").toString();
        this.u(var9);
        if (this.z0 == h$b.Y) {
            // jump to target [offset 5]
        }
        this.z0 = h$b.X;
        float var15 = this.p0.v();
        int var16 = h.v(p0, var15);
        this.D0 = var16;
        int var18 = h.v(p1, var15);
        this.E0 = var18;
        boolean var20 = Log.isLoggable("Request", this);
        if (var20 == null || var20 == 0) {
            // jump to target [offset 25]
        }
        new StringBuilder("finished setup for calling load in ");
        double var25 = d.a(this.y0, r5);
        StringBuilder var26 = new StringBuilder("finished setup for calling load in ").append(var25, r5);
        String var27 = new StringBuilder("finished setup for calling load in ").toString();
        this.u(var27);
        h var29 = this.p0.u();
        Class var30 = this.p0.t();
        h var31 = this.p0.h();
        Map var32 = this.p0.x();
        boolean var33 = this.p0.E();
        boolean var34 = this.p0.B();
        j var35 = this.p0.n();
        boolean var36 = this.p0.z();
        boolean var37 = this.p0.y();
        boolean var38 = this.p0.m();
        i$d var39 = this.u0.g(this.Z, this.n0, var29, this.D0, this.E0, var30, this.o0, this.s0, var31, var32, var33, var34, var35, var36, var37, var38, this);
        this.x0 = var39;
        boolean var41 = Log.isLoggable("Request", 2);
        if (var41 == null || var41 == 0) {
            // jump to target [offset 25]
        }
        new StringBuilder("finished onSizeReady in ");
        double var46 = d.a(this.y0, 2);
        StringBuilder var47 = new StringBuilder("finished onSizeReady in ").append(var46, 2);
        String var48 = new StringBuilder("finished onSizeReady in ").toString();
        this.u(var48);
        return;
    }

    public void clear() {
        i.b();
        if (this.z0 != h$b.p0) {
            // jump to target [offset 3]
        }
        return;
        this.l();
        if (this.w0 == null || this.w0 == 0) {
            // jump to target [offset 5]
        }
        this.A(this.w0);
        boolean var11 = this.e();
        if (var11 == null || var11 == 0) {
            // jump to target [offset 11]
        }
        Drawable var15 = this.o();
        this.t0.j(var15);
        this.z0 = h$b.p0;
        return;
    }

    public boolean d() {
        boolean var1 = this.h();
        return var1;
    }

    public void f() {
        this.clear();
        this.z0 = h$b.q0;
        return;
    }

    public void g() {
        this.X.c();
        long var2 = d.b();
        this.y0 = var2;
        if (this.n0 != null && this.n0 != 0) {
            // jump to target [offset 40]
        }
        boolean var7 = i.r(this.q0, this.r0);
        if (var7 == null || var7 == 0) {
            // jump to target [offset 10]
        }
        this.D0 = this.q0;
        this.E0 = this.r0;
        Drawable var13 = this.n();
        if (var13 != null && var13 != 0) {
            // jump to target [offset 4]
        }
        new o("Received null model");
        this.y(new o("Received null model"), 3);
        return;
        if (this.z0 == h$b.X) {
            // jump to target [offset 95]
        }
        if (this.z0 != h$b.Z) {
            // jump to target [offset 10]
        }
        this.a(this.w0, a.n0);
        return;
        this.z0 = h$b.Y;
        boolean var29 = i.r(this.q0, this.r0);
        if (var29 == null || var29 == 0) {
            // jump to target [offset 10]
        }
        this.c(this.q0, this.r0);
        this.t0.b(this);
        if (this.z0 == a.n0) {
            // jump to target [offset 4]
        }
        if (this.z0 != h$b.Y) {
            // jump to target [offset 17]
        }
        boolean var41 = this.e();
        if (var41 == null || var41 == 0) {
            // jump to target [offset 11]
        }
        Drawable var45 = this.o();
        this.t0.g(var45);
        boolean var47 = Log.isLoggable("Request", 2);
        if (var47 == null || var47 == 0) {
            // jump to target [offset 25]
        }
        new StringBuilder("finished run method in ");
        double var52 = d.a(this.y0, this.z0);
        StringBuilder var53 = new StringBuilder("finished run method in ").append(var52, this.z0);
        String var54 = new StringBuilder("finished run method in ").toString();
        this.u(var54);
        return;
        g.l("Cannot restart a running request");
        return;
    }

    public boolean h() {
        if (this.z0 != h$b.Z) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public b i() {
        return this.X;
    }

    public boolean isCancelled() {
        if (this.z0 == h$b.o0) {
            // jump to target [offset 9]
        }
        if (this.z0 != h$b.p0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    public boolean isRunning() {
        if (this.z0 == h$b.X) {
            // jump to target [offset 9]
        }
        if (this.z0 != h$b.Y) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    public boolean j(b p0) {
        if ((p0 instanceof h) == null || (p0 instanceof h) == 0) {
            // jump to target [offset 54]
        }
        if (this.q0 != p0.q0) {
            // jump to target [offset 46]
        }
        if (this.r0 != p0.r0) {
            // jump to target [offset 40]
        }
        boolean var10 = i.c(this.n0, p0.n0);
        if (var10 == null || var10 == 0) {
            // jump to target [offset 30]
        }
        boolean var14 = this.o0.equals(p0.o0);
        if (var14 == null || var14 == 0) {
            // jump to target [offset 20]
        }
        boolean var18 = this.p0.equals(p0.p0);
        if (var18 == null || var18 == 0) {
            // jump to target [offset 10]
        }
        if (this.s0 != p0.s0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public void l() {
        this.X.c();
        this.t0.f(this);
        this.z0 = h$b.o0;
        if (this.x0 == null || this.x0 == 0) {
            // jump to target [offset 8]
        }
        this.x0.a();
        this.x0 = 0;
        return;
    }

    public void recycle() {
        this.Z = 0;
        this.n0 = 0;
        this.o0 = 0;
        this.p0 = 0;
        this.q0 = -1;
        this.r0 = -1;
        this.t0 = 0;
        this.Y = 0;
        this.v0 = 0;
        this.x0 = 0;
        this.A0 = 0;
        this.B0 = 0;
        this.C0 = 0;
        this.D0 = -1;
        this.E0 = -1;
        boolean var16 = h.F0.a(this);
        return;
    }
}
