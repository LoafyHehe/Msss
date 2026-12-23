// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.f3 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import ax.xc.i1;

public final class f3 implements Runnable {

    public final Object X;
    public final Object Y;
    public final byte q;

    public f3(k7 p0, l9 p1) {
        this.q = 2;
        new Object();
        new Object().X = p1;
        Object var4 = Objects.requireNonNull(p0);
        new Object().Y = p0;
        return;
    }

    public f3(z5 p0, i1 p1) {
        this.q = 1;
        new Object();
        new Object().X = p1;
        Object var4 = Objects.requireNonNull(p0);
        new Object().Y = p0;
        return;
    }

    public f3(Object p0, Object p1, byte p2) {
        this.q = p2;
        this.X = p1;
        this.Y = p0;
        new Object();
        return;
    }

    public final void run() {
        Object var1 = this.X.i();
        this.Y.Y.b(var1);
        return;
        throw this.Y.Y;
        if (this.Y.Z != null && this.Y.Z != 0) {
            // jump to target [offset 15]
        }
        d3.m(this.Y.q.o0);
        this.Y.q.o0.o0.a("Failed to send consent settings to service");
        "Failed to send consent settings to service".w1(this.X);
        this.Y.q.o0.o0.v();
        d3.m(this.Y.q.o0);
        this.Y.q.o0.o0.b(this.Y.q.o0.o0, "Failed to send consent settings to the service");
        return;
        d3.l(this.Y.q.q0);
        d3.k(this.Y.q.q0.q.n0);
        l4 var17 = this.Y.q.q0.q.n0.p();
        boolean var18 = var17.i(k4.Y);
        if (var18 != null && var18 != 0) {
            // jump to target [offset 16]
        }
        d3.m(this.Y.q.q0.q.o0);
        this.Y.q.q0.q.o0.t0.a("Analytics storage consent denied; will not get session id");
        d3.k(this.Y.q.q0.q.n0);
        Class var25 = 0.t0.getClass();
        long var26 = System.currentTimeMillis();
        boolean var27 = this.Y.q.q0.q.n0.s(var26, "Analytics storage consent denied; will not get session id");
        if (var27 != null && var27 != 0) {
            // jump to target [offset -18]
        }
        d3.k(this.Y.q.q0.q.n0);
        long var32 = this.Y.q.q0.q.n0.z0.a();
        if (r8 != null && r8 != 0) {
            // jump to target [offset 3]
        }
        d3.k(this.Y.q.q0.q.n0);
        long var37 = this.Y.q.q0.q.n0.z0.a();
        Long var38 = Long.valueOf(var37, "Analytics storage consent denied; will not get session id");
        if (var38 == null || var38 == 0) {
            // jump to target [offset 19]
        }
        d3.k(this.Y.q.r0);
        long var43 = var38.longValue();
        this.Y.q.r0.T(this.X, var43, "Analytics storage consent denied; will not get session id");
        this.X.W0(0);
        d3.m(this.Y.q.r0.q.o0);
        this.Y.q.r0.q.o0.o0.b(this.X, "getSessionId failed with exception");
        return;
        this.Y.e.A();
        this.Y.e.X(this.X);
        return;
    }
}
