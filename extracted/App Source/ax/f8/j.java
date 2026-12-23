// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.f8.j (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.f8;

import android.os.Handler;
import ax.c9.b;
import ax.c9.f;
import ax.d9.e;
import ax.z8.c;
import ax.z8.d;
import ax.z8.h;
import ax.z8.i;
import ax.z8.m;
import ax.z8.n;
import ax.z8.p;

public class j implements i {

    private static final f s0;
    private static final f t0;
    private static final f u0;
    final h X;
    private final n Y;
    private final m Z;
    private final p n0;
    private final Runnable o0;
    private final Handler p0;
    protected final c q;
    private final c q0;
    private f r0;

    static {
        f var1 = f.e(Bitmap.class);
        f var2 = var1.G();
        j.s0 = var2;
        f var4 = f.e(c.class);
        f var5 = var4.G();
        j.t0 = var5;
        f var7 = f.g(h.c);
        f var8 = var7.K(g.Z);
        f var9 = var8.P(1);
        j.u0 = var9;
        return;
    }

    public j(c p0, h p1, m p2) {
        new n();
        d var2 = p0.g();
        new j(p0, p1, p2, new n(), var2);
        return;
    }

    public j(c p0, h p1, m p2, n p3, d p4) {
        new Object();
        new p();
        new Object().n0 = new p();
        new j$a(new Object());
        new Object().o0 = new j$a(new Object());
        Looper var6 = Looper.getMainLooper();
        new Handler(var6);
        new Object().p0 = new Handler(var6);
        new Object().q = p0;
        new Object().X = p1;
        new Object().Z = p2;
        new Object().Y = p3;
        e var13 = p0.i();
        Context var14 = var13.getBaseContext();
        new j$c(p3);
        c var16 = p4.a(var14, new j$c(p3));
        new Object().q0 = var16;
        boolean var18 = i.o();
        if (var18 == null || var18 == 0) {
            // jump to target [offset 6]
        }
        boolean var22 = new Handler(var6).post(new j$a(new Object()));
        p1.b(new Object());
        p1.b(var16);
        e var25 = p0.i();
        f var26 = var25.a();
        new Object().t(var26);
        p0.n(new Object());
        return;
    }

    private void w(e p0) {
        boolean var1 = this.v(p0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 7]
        }
        this.q.o(p0);
        return;
    }

    public void a() {
        this.r();
        this.n0.a();
        return;
    }

    public i c(Class p0) {
        new i(this.q, this, p0);
        return new i(this.q, this, p0);
    }

    public void d() {
        this.n0.d();
        List var2 = this.n0.m();
        Iterator var3 = var2.iterator();
        boolean var4 = var3.hasNext();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 12]
        }
        Object var8 = var3.next();
        this.o(var8);
        this.n0.c();
        this.Y.b();
        this.X.a(this);
        this.X.a(this.q0);
        this.p0.removeCallbacks(this.o0);
        this.q.q(this);
        return;
    }

    public void k() {
        this.s();
        this.n0.k();
        return;
    }

    public i m() {
        i var1 = this.c(Bitmap.class);
        i var2 = var1.a(j.s0);
        return var2;
    }

    public i n() {
        i var1 = this.c(c.class);
        i var2 = var1.a(j.t0);
        return var2;
    }

    public void o(e p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        return;
        boolean var5 = i.p();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 6]
        }
        this.w(p0);
        return;
        new j$b(this, p0);
        boolean var12 = this.p0.post(new j$b(this, p0));
        return;
    }

    public f p() {
        return this.r0;
    }

    public k q(Class p0) {
        e var1 = this.q.i();
        k var2 = var1.b(p0);
        return var2;
    }

    public void r() {
        i.b();
        this.Y.c();
        return;
    }

    public void s() {
        i.b();
        this.Y.e();
        return;
    }

    public void t(f p0) {
        f var1 = p0.c();
        f var2 = var1.b();
        this.r0 = var2;
        return;
    }

    public String toString() {
        new StringBuilder();
        String var2 = super.toString();
        StringBuilder var3 = new StringBuilder().append(var2);
        StringBuilder var4 = new StringBuilder().append("{tracker=");
        StringBuilder var5 = new StringBuilder().append(this.Y);
        StringBuilder var6 = new StringBuilder().append(", treeNode=");
        StringBuilder var7 = new StringBuilder().append(this.Z);
        StringBuilder var8 = new StringBuilder().append("}");
        String var9 = new StringBuilder().toString();
        return var9;
    }

    public void u(e p0, b p1) {
        this.n0.n(p0);
        this.Y.f(p1);
        return;
    }

    public boolean v(e p0) {
        b var1 = p0.i();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return 1;
        boolean var6 = this.Y.a(var1);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 12]
        }
        this.n0.o(p0);
        p0.h(0);
        return 1;
        return 0;
    }
}
