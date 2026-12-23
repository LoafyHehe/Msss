// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c9.h (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c9;

import android.graphics.drawable.Drawable;
import ax.e9.c;
import ax.f8.g;
import ax.h9.b;
import ax.i8.a;
import ax.l8.i;
import ax.l8.o;
import ax.l8.s;

public final class h implements b, ax.d9.d, g, a$f {

    private static final ax.x0.d F0;
    private static boolean G0;
    private Drawable A0;
    private Drawable B0;
    private Drawable C0;
    private int D0;
    private int E0;
    private final b X;
    private c Y;
    private ax.f8.e Z;
    private Object n0;
    private Class o0;
    private f p0;
    private final String q;
    private int q0;
    private int r0;
    private g s0;
    private ax.d9.e t0;
    private i u0;
    private c v0;
    private s w0;
    private i$d x0;
    private long y0;
    private h$b z0;

    static {
        h$a var1 = new h$a();
        ax.x0.d var2 = a.d(150, var1);
        h.F0 = var2;
        h.G0 = true;
        return;
    }

    public h() {
        super();
        int var1 = this.hashCode();
        String var2 = String.valueOf(var1);
        this.q = var2;
        b var3 = b.a();
        this.X = var3;
        return;
    }

    private void A(s p0) {
        this.u0.k(p0);
        this.w0 = null;
        return;
    }

    private void B() {
        boolean var1 = this.e();
        if (!var1) {
            return;
        }
        if (this.n0 == null) {
            Drawable var2 = this.n();
        } else {
        }
        if (0 == 0) {
            Drawable var3 = this.m();
        }
        if (var3 == null) {
            Drawable var4 = this.o();
        }
        this.t0.e(var4);
        return;
    }

    private boolean e() {
        if (this.Y != null) {
            boolean var1 = this.Y.a(this);
            if (var1) {
            } else {
                return false;
            }
        }
        return true;
    }

    private boolean k() {
        if (this.Y != null) {
            boolean var1 = this.Y.c(this);
            if (var1) {
            } else {
                return false;
            }
        }
        return true;
    }

    private Drawable m() {
        if (this.A0 == null) {
            Drawable var1 = this.p0.j();
            this.A0 = var1;
            if (var1 == null) {
                int var2 = this.p0.i();
                if (var2 > 0) {
                    int var3 = this.p0.i();
                    Drawable var4 = this.r(var3);
                    this.A0 = var4;
                }
            }
        }
        return this.A0;
    }

    private Drawable n() {
        if (this.C0 == null) {
            Drawable var1 = this.p0.k();
            this.C0 = var1;
            if (var1 == null) {
                int var2 = this.p0.l();
                if (var2 > 0) {
                    int var3 = this.p0.l();
                    Drawable var4 = this.r(var3);
                    this.C0 = var4;
                }
            }
        }
        return this.C0;
    }

    private Drawable o() {
        if (this.B0 == null) {
            Drawable var1 = this.p0.q();
            this.B0 = var1;
            if (var1 == null) {
                int var2 = this.p0.r();
                if (var2 > 0) {
                    int var3 = this.p0.r();
                    Drawable var4 = this.r(var3);
                    this.B0 = var4;
                }
            }
        }
        return this.B0;
    }

    private void p(ax.f8.e p0, Object p1, Class p2, f p3, int p4, int p5, g p6, ax.d9.e p7, e p8, c p9, i p10, c p11) {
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
        if (this.Y != null) {
            boolean var1 = this.Y.b();
            if (!var1) {
            } else {
                return false;
            }
        }
        return true;
    }

    private Drawable r(int p0) {
        if (h.G0) {
            Drawable var1 = this.t(p0);
            return var1;
        }
        Drawable var2 = this.s(p0);
        return var2;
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
        h.G0 = false;
        Drawable var2 = this.s(var1);
        return var2;
    }

    private void u(String p0) {
        StringBuilder var1 = g.k(p0, " this: ");
        var1.append(this.q);
        String var2 = var1.toString();
        int var3 = Log.v("Request", var2);
        return;
    }

    private static int v(int p0, float p1) {
        if (p0 == -2147483648) {
            return p0;
        }
        int var1 = Math.round((p1 * p0));
        return var1;
    }

    private void w() {
        if (this.Y != null) {
            this.Y.e(this);
        }
        return;
    }

    public static h x(ax.f8.e p0, Object p1, Class p2, f p3, int p4, int p5, g p6, ax.d9.e p7, e p8, c p9, i p10, c p11) {
        Object var1 = h.F0.b();
        if (var1 == null) {
            h var2 = new h();
        }
        var2.p(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11);
        return var2;
    }

    private void y(o p0, int p1) {
        this.X.c();
        int var1 = this.Z.d();
        if (var1 <= p1) {
            StringBuilder var2 = new StringBuilder("Load failed for ");
            var2.append(this.n0);
            var2.append(" with size [");
            var2.append(this.D0);
            var2.append("x");
            var2.append(this.E0);
            var2.append("]");
            String var3 = var2.toString();
            int var4 = Log.w("Glide", var3, p0);
            if (var1 <= 4) {
                p0.g("Glide");
            }
        }
        this.x0 = null;
        this.z0 = h$b.n0;
        this.B();
        return;
    }

    private void z(s p0, Object p1, a p2) {
        boolean var1 = this.q();
        this.z0 = h$b.Z;
        this.w0 = p0;
        int var2 = this.Z.d();
        if (var2 <= 3) {
            StringBuilder var3 = new StringBuilder("Finished loading ");
            Class var4 = p1.getClass();
            String var5 = var4.getSimpleName();
            var3.append(var5);
            var3.append(" from ");
            var3.append(p2);
            var3.append(" for ");
            var3.append(this.n0);
            var3.append(" with size [");
            var3.append(this.D0);
            var3.append("x");
            var3.append(this.E0);
            var3.append("] in ");
            double var6 = ax.g9.d.a(this.y0, r2);
            var3.append(var6, r2);
            var3.append(" ms");
            String var7 = var3.toString();
            int var8 = Log.d("Glide", var7);
        }
        b var9 = this.v0.a(p2, var1);
        this.t0.l(p1, var9);
        this.w();
        return;
    }

    public void a(s p0, a p1) {
        this.X.c();
        this.x0 = null;
        if (p0 == null) {
            StringBuilder var1 = new StringBuilder("Expected to receive a Resource<R> with an object of ");
            var1.append(this.o0);
            var1.append(" inside, but instead got null.");
            String var2 = var1.toString();
            o var3 = new o(var2);
            this.b(var3);
            return;
        }
        Object var4 = p0.get();
        if (var4 != null) {
            Class var5 = var4.getClass();
            boolean var6 = this.o0.isAssignableFrom(var5);
            if (!var6) {
            } else {
                boolean var7 = this.k();
                if (!var7) {
                    this.A(p0);
                    this.z0 = h$b.Z;
                    return;
                }
                this.z(p0, var4, p1);
                return;
            }
        }
        this.A(p0);
        StringBuilder var8 = new StringBuilder("Expected to receive an object of ");
        var8.append(this.o0);
        var8.append(" but instead got ");
        if (var4 != null) {
            Class var9 = var4.getClass();
        } else {
        }
        var8.append("");
        var8.append("{");
        var8.append(var4);
        var8.append("} inside Resource{");
        var8.append(p0);
        var8.append("}.");
        if (var4 != null) {
        } else {
        }
        var8.append(" To indicate failure return a null Resource object, rather than a Resource object containing null data.");
        String var10 = var8.toString();
        o var11 = new o(var10);
        this.b(var11);
        return;
    }

    public void b(o p0) {
        this.y(p0, 5);
        return;
    }

    public void c(int p0, int p1) {
        this.X.c();
        boolean var1 = Log.isLoggable("Request", 2);
        if (var1) {
            StringBuilder var2 = new StringBuilder("Got onSizeReady in ");
            double var3 = ax.g9.d.a(this.y0, r5);
            var2.append(var3, r5);
            String var4 = var2.toString();
            this.u(var4);
        }
        if (this.z0 != h$b.Y) {
        } else {
            this.z0 = h$b.X;
            float var5 = this.p0.v();
            int var6 = h.v(p0, var5);
            this.D0 = var6;
            int var7 = h.v(p1, var5);
            this.E0 = var7;
            boolean var8 = Log.isLoggable("Request", 2);
            if (var8) {
                StringBuilder var9 = new StringBuilder("finished setup for calling load in ");
                double var10 = ax.g9.d.a(this.y0, r5);
                var9.append(var10, r5);
                String var11 = var9.toString();
                this.u(var11);
            }
            h var12 = this.p0.u();
            Class var13 = this.p0.t();
            h var14 = this.p0.h();
            Map var15 = this.p0.x();
            boolean var16 = this.p0.E();
            boolean var17 = this.p0.B();
            j var18 = this.p0.n();
            boolean var19 = this.p0.z();
            boolean var20 = this.p0.y();
            boolean var21 = this.p0.m();
            i$d var22 = this.u0.g(this.Z, this.n0, var12, this.D0, this.E0, var13, this.o0, this.s0, var14, var15, var16, var17, var18, var19, var20, var21, this);
            this.x0 = var22;
            boolean var23 = Log.isLoggable("Request", 2);
            if (var23) {
                StringBuilder var24 = new StringBuilder("finished onSizeReady in ");
                double var25 = ax.g9.d.a(this.y0, 2);
                var24.append(var25, 2);
                String var26 = var24.toString();
                this.u(var26);
            }
        }
        return;
    }

    public void clear() {
        i.b();
        if (this.z0 == h$b.p0) {
            return;
        }
        this.l();
        if (this.w0 != null) {
            this.A(this.w0);
        }
        boolean var1 = this.e();
        if (var1) {
            Drawable var2 = this.o();
            this.t0.j(var2);
        }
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
        long var1 = ax.g9.d.b();
        this.y0 = var1;
        if (this.n0 == null) {
            boolean var2 = i.r(this.q0, this.r0);
            if (var2) {
                this.D0 = this.q0;
                this.E0 = this.r0;
            }
            Drawable var3 = this.n();
            if (var3 == null) {
            } else {
            }
            o var4 = new o("Received null model");
            this.y(var4, 3);
            return;
        }
        if (this.z0 != h$b.X) {
            if (this.z0 == h$b.Z) {
                this.a(this.w0, a.n0);
                return;
            }
            this.z0 = h$b.Y;
            boolean var5 = i.r(this.q0, this.r0);
            if (var5) {
                this.c(this.q0, this.r0);
            } else {
                this.t0.b(this);
            }
            if (this.z0 != h$b.X) {
                if (this.z0 != h$b.Y) { break; }
            }
            boolean var6 = this.e();
            if (var6) {
                Drawable var7 = this.o();
                this.t0.g(var7);
            }
            boolean var8 = Log.isLoggable("Request", 2);
            if (var8) {
                StringBuilder var9 = new StringBuilder("finished run method in ");
                double var10 = ax.g9.d.a(this.y0, this.z0);
                var9.append(var10, this.z0);
                String var11 = var9.toString();
                this.u(var11);
            }
            return;
        }
        g.l("Cannot restart a running request");
        return;
    }

    public boolean h() {
        if (this.z0 == h$b.Z) {
            return true;
        }
        return false;
    }

    public b i() {
        return this.X;
    }

    public boolean isCancelled() {
        if (this.z0 != h$b.o0) {
            if (this.z0 == h$b.p0) {
            } else {
                return false;
            }
        }
        return true;
    }

    public boolean isRunning() {
        if (this.z0 != h$b.X) {
            if (this.z0 == h$b.Y) {
            } else {
                return false;
            }
        }
        return true;
    }

    public boolean j(b p0) {
        if ((p0 instanceof h)) {
            if (this.q0 == p0.q0) {
                if (this.r0 == p0.r0) {
                    boolean var1 = i.c(this.n0, p0.n0);
                    if (var1) {
                        boolean var2 = this.o0.equals(p0.o0);
                        if (var2) {
                            boolean var3 = this.p0.equals(p0.p0);
                            if (var3) {
                                if (this.s0 != p0.s0) { break; }
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public void l() {
        this.X.c();
        this.t0.f(this);
        this.z0 = h$b.o0;
        if (this.x0 != null) {
            this.x0.a();
            this.x0 = null;
        }
        return;
    }

    public void recycle() {
        this.Z = null;
        this.n0 = null;
        this.o0 = null;
        this.p0 = null;
        this.q0 = -1;
        this.r0 = -1;
        this.t0 = null;
        this.Y = null;
        this.v0 = null;
        this.x0 = null;
        this.A0 = null;
        this.B0 = null;
        this.C0 = null;
        this.D0 = -1;
        this.E0 = -1;
        boolean var1 = h.F0.a(this);
        return;
    }
}
