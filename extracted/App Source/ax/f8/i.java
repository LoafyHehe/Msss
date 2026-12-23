// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.f8.i (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.f8;

import ax.c9.a;
import ax.c9.b;
import ax.c9.c;
import ax.c9.f;
import ax.c9.i;
import ax.d9.e;
import java.io.File;

public class i implements Cloneable {

    protected static final f w0;
    private final j X;
    private final Class Y;
    private final f Z;
    private final c n0;
    protected f o0;
    private k p0;
    private final e q;
    private Object q0;
    private i r0;
    private Float s0;
    private boolean t0;
    private boolean u0;
    private boolean v0;

    static {
        new f();
        f var2 = new f().f(h.c);
        f var3 = var2.K(g.Z);
        f var4 = var3.P(1);
        i.w0 = var4;
        return;
    }

    public i(c p0, j p1, Class p2) {
        new Object();
        new Object().t0 = 1;
        new Object().n0 = p0;
        new Object().X = p1;
        e var5 = p0.i();
        new Object().q = var5;
        new Object().Y = p2;
        f var8 = p1.p();
        new Object().Z = var8;
        k var10 = p1.q(p2);
        new Object().p0 = var10;
        new Object().o0 = var8;
        return;
    }

    private b b(e p0) {
        g var1 = this.o0.s();
        int var2 = this.o0.p();
        int var3 = this.o0.o();
        b var4 = this.c(p0, 0, this.p0, var1, var2, var3);
        return var4;
    }

    private b c(e p0, i p1, k p2, g p3, int p4, int p5) {
        if (this.r0 == null || this.r0 == 0) {
            // jump to target [offset 128]
        }
        if (this.v0 != null && this.v0 != 0) {
            // jump to target [offset 117]
        }
        if (this.r0.t0 == null || this.r0.t0 == 0) {
            // jump to target [offset 4]
        }
        boolean var10 = this.r0.o0.A();
        if (var10 == null || var10 == 0) {
            // jump to target [offset 12]
        }
        g var14 = this.r0.o0.s();
        g var15 = this.f(p3);
        int var16 = this.r0.o0.p();
        int var17 = this.r0.o0.o();
        boolean var18 = i.r(p4, p5);
        if (var18 == null || var18 == 0) {
            // jump to target [offset 24]
        }
        boolean var22 = this.r0.o0.F();
        if (var22 != null && var22 != 0) {
            // jump to target [offset 14]
        }
        int var26 = this.o0.p();
        int var27 = this.o0.o();
        new i(p1);
        b var29 = this.k(p0, this.o0, new i(p1), p2, p3, p4, p5);
        this.v0 = 1;
        b var31 = this.r0.c(p0, new i(p1), this.r0.p0, var14, var26, var27);
        this.v0 = 0;
        new i(p1).m(var29, var31);
        return new i(p1);
        d.u("You cannot use a request as both the main request and a thumbnail, consider using clone() on the request(s) passed to thumbnail()");
        return 0;
        if (this.s0 == null || this.s0 == 0) {
            // jump to target [offset 52]
        }
        new i(p1);
        b var41 = this.k(p0, this.o0, new i(p1), p2, p3, p4, p5);
        f var42 = this.o0.c();
        float var43 = this.s0.floatValue();
        f var44 = var42.O(var43);
        g var45 = this.f(p3);
        b var46 = this.k(p0, var44, new i(p1), p2, var45, p4, p5);
        new i(p1).m(var41, var46);
        return new i(p1);
        b var49 = this.k(p0, this.o0, p1, p2, p3, p4, p5);
        return var49;
    }

    private g f(g p0) {
        int var1 = p0.ordinal();
        if (i$b.b[idx] == 1) {
            // jump to target [offset 31]
        }
        if (i$b.b[idx] == 2) {
            // jump to target [offset 25]
        }
        if (i$b.b[idx] == 3) {
            // jump to target [offset 19]
        }
        if (i$b.b[idx] != 4) {
            // jump to target [offset 3]
        }
        g var14 = this.o0.s();
        a0.o(var14, "unknown priority: ");
        return 0;
        return g.q;
        return g.X;
        return g.Y;
    }

    private i j(Object p0) {
        this.q0 = p0;
        this.u0 = 1;
        return this;
    }

    private b k(e p0, f p1, c p2, k p3, g p4, int p5, int p6) {
        f var1 = p1.G();
        i var2 = this.q.c();
        c var3 = p3.b();
        h var4 = h.x(this.q, this.q0, this.Y, p1, p5, p6, p4, p0, 0, p2, var2, var3);
        return var4;
    }

    public i a(f p0) {
        Object var1 = h.d(p0);
        f var2 = this.e();
        f var3 = var2.a(p0);
        this.o0 = var3;
        return this;
    }

    public Object clone() {
        i var1 = this.d();
        return var1;
    }

    public i d() {
        Object var1 = super.clone();
        f var2 = var1.o0.c();
        var1.o0 = var2;
        k var4 = var1.p0.a();
        var1.p0 = var4;
        return var1;
        g.j(var1);
        return 0;
    }

    public f e() {
        if (this.Z != this.o0) {
            // jump to target [offset 7]
        }
        f var4 = this.o0.c();
        return var4;
        return this.o0;
    }

    public e g(e p0) {
        i.b();
        Object var2 = h.d(p0);
        if (this.u0 == null || this.u0 == 0) {
            // jump to target [offset 78]
        }
        f var6 = this.o0.G();
        b var7 = this.b(p0);
        b var8 = p0.i();
        boolean var9 = var7.j(var8);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 45]
        }
        Object var13 = h.d(var8);
        boolean var14 = var13.h();
        if (var14 != null && var14 != 0) {
            // jump to target [offset 14]
        }
        Object var18 = h.d(var8);
        boolean var19 = var18.isRunning();
        if (var19 == null || var19 == 0) {
            // jump to target [offset 21]
        }
        var7.recycle();
        Object var24 = h.d(var8);
        boolean var25 = var24.isRunning();
        if (var25 != null && var25 != 0) {
            // jump to target [offset 5]
        }
        var8.g();
        return p0;
        this.X.o(p0);
        p0.h(var25);
        this.X.u(p0, var25);
        return p0;
        g.l("You must call #load() before calling #into()");
        return 0;
    }

    public i h(File p0) {
        i var1 = this.j(p0);
        return var1;
    }

    public i i(Object p0) {
        i var1 = this.j(p0);
        return var1;
    }

    public a l() {
        a var1 = this.m(-2147483648, -2147483648);
        return var1;
    }

    public a m(int p0, int p1) {
        Handler var1 = this.q.e();
        new d(var1, p0, p1);
        boolean var3 = i.o();
        if (var3 == null || var3 == 0) {
            // jump to target [offset 17]
        }
        Handler var7 = this.q.e();
        new i$a(this, new d(var1, p0, p1));
        boolean var9 = var7.post(new i$a(this, new d(var1, p0, p1)));
        return new d(var1, p0, p1);
        e var11 = this.g(new d(var1, p0, p1));
        return new d(var1, p0, p1);
    }
}
