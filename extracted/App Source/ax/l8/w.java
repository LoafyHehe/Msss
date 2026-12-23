// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.l8.w (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.l8;

import ax.i8.a;
import ax.i8.h;
import ax.j8.b;

class w implements d, b$a, d$a {

    private final d$a X;
    private int Y;
    private a Z;
    private Object n0;
    private m$a o0;
    private b p0;
    private final e q;

    public w(e p0, d$a p1) {
        new Object();
        new Object().q = p0;
        new Object().X = p1;
        return;
    }

    private void b(Object p0) {
        long var1 = d.b();
        d var2 = this.q.n(p0);
        j var3 = this.q.i();
        new c(var2, p0, var3);
        h var5 = this.q.m();
        new b(this.o0.a, var5);
        this.p0 = new b(this.o0.a, var5);
        a var8 = this.q.c();
        var8.b(this.p0, new c(var2, p0, var3));
        boolean var10 = Log.isLoggable("SourceGenerator", 2);
        if (var10 == null || var10 == 0) {
            // jump to target [offset 50]
        }
        new StringBuilder("Finished encoding source to cache, key: ");
        StringBuilder var15 = new StringBuilder("Finished encoding source to cache, key: ").append(this.p0);
        StringBuilder var16 = new StringBuilder("Finished encoding source to cache, key: ").append(", data: ");
        StringBuilder var17 = new StringBuilder("Finished encoding source to cache, key: ").append(p0);
        StringBuilder var18 = new StringBuilder("Finished encoding source to cache, key: ").append(", encoder: ");
        StringBuilder var19 = new StringBuilder("Finished encoding source to cache, key: ").append(var2);
        StringBuilder var20 = new StringBuilder("Finished encoding source to cache, key: ").append(", duration: ");
        double var21 = d.a(var1, r3);
        StringBuilder var22 = new StringBuilder("Finished encoding source to cache, key: ").append(var21, var1);
        String var23 = new StringBuilder("Finished encoding source to cache, key: ").toString();
        int var24 = Log.v("SourceGenerator", var23);
        this.o0.c.b();
        List var26 = Collections.singletonList(this.o0.a);
        new a(var26, this.q, this);
        this.Z = new a(var26, this.q, this);
        return;
        this.o0.c.b();
        throw new a(var26, this.q, this);
    }

    private boolean d() {
        List var1 = this.q.f();
        int var2 = var1.size();
        if (this.Y >= var2) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public boolean a() {
        if (this.n0 == null || this.n0 == 0) {
            // jump to target [offset 7]
        }
        this.n0 = 0;
        this.b(this.n0);
        if (this.Z == null || this.Z == 0) {
            // jump to target [offset 9]
        }
        boolean var9 = this.Z.a();
        if (var9 == null || var9 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        this.Z = 0;
        this.o0 = 0;
        if (0 != null && 0 != 0) {
            // jump to target [offset 83]
        }
        boolean var19 = this.d();
        if (var19 == null || var19 == 0) {
            // jump to target [offset 77]
        }
        List var23 = this.q.f();
        this.Y = r4;
        Object var25 = var23.get(this.Y);
        this.o0 = var25;
        if (this.o0 == null || this.o0 == 0) {
            // jump to target [offset -30]
        }
        h var30 = this.q.d();
        a var31 = this.o0.c.d();
        boolean var32 = var30.c(var31);
        if (var32 != null && var32 != 0) {
            // jump to target [offset 18]
        }
        Class var36 = this.o0.c.a();
        boolean var37 = this.q.q(var36);
        if (var37 == null || var37 == 0) {
            // jump to target [offset -66]
        }
        g var41 = this.q.j();
        this.o0.c.e(var41, this);
        return 1;
    }

    public void c(Exception p0) {
        a var1 = this.o0.c.d();
        this.X.g(this.p0, p0, this.o0.c, var1);
        return;
    }

    public void cancel() {
        if (this.o0 == null || this.o0 == 0) {
            // jump to target [offset 7]
        }
        this.o0.c.cancel();
        return;
    }

    public void f(h p0, Object p1, b p2, a p3, h p4) {
        a var1 = this.o0.c.d();
        this.X.f(p0, p1, p2, var1, p0);
        return;
    }

    public void g(h p0, Exception p1, b p2, a p3) {
        a var1 = this.o0.c.d();
        this.X.g(p0, p1, p2, var1);
        return;
    }

    public void h() {
        new UnsupportedOperationException();
        throw new UnsupportedOperationException();
    }

    public void i(Object p0) {
        h var1 = this.q.d();
        if (p0 == null || p0 == 0) {
            // jump to target [offset 24]
        }
        a var5 = this.o0.c.d();
        boolean var6 = var1.c(var5);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 10]
        }
        this.n0 = p0;
        this.X.h();
        return;
        a var13 = this.o0.c.d();
        this.X.f(this.o0.a, this.X, this.o0.c, var13, this.p0);
        return;
    }
}
