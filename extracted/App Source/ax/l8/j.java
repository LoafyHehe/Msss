// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.l8.j (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.l8;

import android.os.Handler;
import ax.c9.g;
import ax.h9.b;
import ax.i8.a;
import ax.i8.h;
import ax.o8.a;
import ax.x0.d;
import java.util.List;

class j implements f$b, a$f {

    private static final j$a D0;
    private static final Handler E0;
    private n A0;
    private f B0;
    private boolean C0;
    private final b X;
    private final d Y;
    private final j$a Z;
    private final k n0;
    private final a o0;
    private final a p0;
    private final List q;
    private final a q0;
    private h r0;
    private boolean s0;
    private boolean t0;
    private s u0;
    private a v0;
    private boolean w0;
    private o x0;
    private boolean y0;
    private List z0;

    static {
        new j$a();
        j.D0 = new j$a();
        Looper var3 = Looper.getMainLooper();
        new j$b();
        new Handler(var3, new j$b());
        j.E0 = new Handler(var3, new j$b());
        return;
    }

    public j(a p0, a p1, a p2, k p3, d p4) {
        new j(p0, p1, p2, p3, p4, j.D0);
        return;
    }

    public j(a p0, a p1, a p2, k p3, d p4, j$a p5) {
        new Object();
        new ArrayList(2);
        new Object().q = new ArrayList(2);
        b var4 = b.a();
        new Object().X = var4;
        new Object().o0 = p0;
        new Object().p0 = p1;
        new Object().q0 = p2;
        new Object().n0 = p3;
        new Object().Y = p4;
        new Object().Z = p5;
        return;
    }

    private void e(g p0) {
        if (this.z0 != null && this.z0 != 0) {
            // jump to target [offset 10]
        }
        new ArrayList(2);
        this.z0 = new ArrayList(2);
        boolean var6 = new ArrayList(2).contains(p0);
        if (var6 != null && var6 != 0) {
            // jump to target [offset 7]
        }
        boolean var10 = this.z0.add(p0);
        return;
    }

    private a g() {
        if (this.t0 == null || this.t0 == 0) {
            // jump to target [offset 5]
        }
        return this.q0;
        return this.p0;
    }

    private boolean m(g p0) {
        if (this.z0 == null || this.z0 == 0) {
            // jump to target [offset 10]
        }
        boolean var4 = this.z0.contains(p0);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    private void n(boolean p0) {
        i.b();
        this.q.clear();
        this.r0 = 0;
        this.A0 = 0;
        this.u0 = 0;
        if (this.z0 == null || this.z0 == 0) {
            // jump to target [offset 5]
        }
        this.z0.clear();
        this.y0 = 0;
        this.C0 = 0;
        this.w0 = 0;
        this.B0.B(p0);
        this.B0 = 0;
        this.x0 = 0;
        this.v0 = 0;
        boolean var17 = this.Y.a(this);
        return;
    }

    public void a(s p0, a p1) {
        this.u0 = p0;
        this.v0 = p1;
        Message var3 = j.E0.obtainMessage(1, this);
        var3.sendToTarget();
        return;
    }

    public void b(o p0) {
        this.x0 = p0;
        Message var2 = j.E0.obtainMessage(2, this);
        var2.sendToTarget();
        return;
    }

    public void c(f p0) {
        a var1 = this.g();
        var1.execute(p0);
        return;
    }

    public void d(g p0) {
        i.b();
        this.X.c();
        if (this.w0 == null || this.w0 == 0) {
            // jump to target [offset 10]
        }
        p0.a(this.A0, this.v0);
        return;
        if (this.y0 == null || this.y0 == 0) {
            // jump to target [offset 8]
        }
        p0.b(this.x0);
        return;
        boolean var13 = this.q.add(p0);
        return;
    }

    public void f() {
        if (this.y0 != null && this.y0 != 0) {
            // jump to target [offset 26]
        }
        if (this.w0 != null && this.w0 != 0) {
            // jump to target [offset 22]
        }
        if (this.C0 == null || this.C0 == 0) {
            // jump to target [offset 3]
        }
        this.C0 = 1;
        this.B0.j();
        this.n0.b(this, this.r0);
        return;
    }

    public void h() {
        this.X.c();
        if (this.C0 == null || this.C0 == 0) {
            // jump to target [offset 14]
        }
        this.n0.b(this, this.r0);
        this.n(0);
        return;
        d.u("Not cancelled");
        return;
    }

    public b i() {
        return this.X;
    }

    public void j() {
        this.X.c();
        if (this.C0 == null || this.C0 == 0) {
            // jump to target [offset 6]
        }
        this.n(0);
        return;
        boolean var7 = this.q.isEmpty();
        if (var7 != null && var7 != 0) {
            // jump to target [offset 57]
        }
        if (this.y0 != null && this.y0 != 0) {
            // jump to target [offset 47]
        }
        this.y0 = 1;
        this.n0.d(this.r0, 0);
        Iterator var16 = this.q.iterator();
        boolean var17 = var16.hasNext();
        if (var17 == null || var17 == 0) {
            // jump to target [offset 20]
        }
        Object var21 = var16.next();
        boolean var22 = this.m(var21);
        if (var22 != null && var22 != 0) {
            // jump to target [offset -16]
        }
        var21.b(this.x0);
        this.n(0);
        return;
        d.u("Already failed once");
        return;
        d.u("Received an exception without any callbacks to notify");
        return;
    }

    public void k() {
        this.X.c();
        if (this.C0 == null || this.C0 == 0) {
            // jump to target [offset 11]
        }
        this.u0.recycle();
        this.n(0);
        return;
        boolean var8 = this.q.isEmpty();
        if (var8 != null && var8 != 0) {
            // jump to target [offset 85]
        }
        if (this.w0 != null && this.w0 != 0) {
            // jump to target [offset 75]
        }
        n var15 = this.Z.a(this.u0, this.s0);
        this.A0 = var15;
        this.w0 = 1;
        var15.a();
        this.n0.d(this.r0, this.A0);
        Iterator var20 = this.q.iterator();
        boolean var21 = var20.hasNext();
        if (var21 == null || var21 == 0) {
            // jump to target [offset 27]
        }
        Object var25 = var20.next();
        boolean var26 = this.m(var25);
        if (var26 != null && var26 != 0) {
            // jump to target [offset -16]
        }
        this.A0.a();
        var25.a(this.A0, this.v0);
        this.A0.d();
        this.n(0);
        return;
        d.u("Already have resource");
        return;
        d.u("Received a resource without any callbacks to notify");
        return;
    }

    public j l(h p0, boolean p1, boolean p2) {
        this.r0 = p0;
        this.s0 = p1;
        this.t0 = p2;
        return this;
    }

    public void o(g p0) {
        i.b();
        this.X.c();
        if (this.w0 != null && this.w0 != 0) {
            // jump to target [offset 24]
        }
        if (this.y0 == null || this.y0 == 0) {
            // jump to target [offset 3]
        }
        boolean var9 = this.q.remove(p0);
        boolean var10 = this.q.isEmpty();
        if (var10 == null || var10 == 0) {
            // jump to target [offset 5]
        }
        this.f();
        return;
        this.e(var10);
        return;
    }

    public void p(f p0) {
        this.B0 = p0;
        boolean var2 = p0.H();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 5]
        }
        a var6 = this.g();
        var6.execute(p0);
        return;
    }
}
