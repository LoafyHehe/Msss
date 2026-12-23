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
        super();
        this.X = p1;
        Object var1 = Objects.requireNonNull(p0);
        this.Y = p0;
        return;
    }

    public f3(z5 p0, i1 p1) {
        this.q = 1;
        super();
        this.X = p1;
        Object var1 = Objects.requireNonNull(p0);
        this.Y = p0;
        return;
    }

    public f3(Object p0, Object p1, byte p2) {
        this.q = p2;
        this.X = p1;
        this.Y = p0;
        super();
        return;
    }

    public final void run() {
        switch (this.q) { /* cases omitted */ }
        Object var1 = this.X.i();
        this.Y.Y.b(var1);
        return;
        throw var2;
        if (this.Y.Z == null) {
            d3.m(this.Y.q.o0);
            this.Y.q.o0.o0.a("Failed to send consent settings to service");
        } else {
            this.Y.Z.w1(this.X);
            this.Y.v();
            d3.m(this.Y.q.o0);
            this.Y.q.o0.o0.b(var3, "Failed to send consent settings to the service");
        }
        return;
        d3.l(this.Y.q.q0);
        d3.k(this.Y.q.q0.q.n0);
        l4 var4 = this.Y.q.q0.q.n0.p();
        boolean var5 = var4.i(k4.Y);
        if (!var5) {
            d3.m(this.Y.q.q0.q.o0);
            this.Y.q.q0.q.o0.t0.a("Analytics storage consent denied; will not get session id");
        } else {
            d3.k(this.Y.q.q0.q.n0);
            Class var6 = this.Y.q.q0.q.t0.getClass();
            long var7 = System.currentTimeMillis();
            boolean var8 = this.Y.q.q0.q.n0.s(var7);
            if (var8) { continue; }
            d3.k(this.Y.q.q0.q.n0);
            long var9 = this.Y.q.q0.q.n0.z0.a();
            if (Long.compare(var9, 0L) == 0) {
                continue;
            }
            d3.k(this.Y.q.q0.q.n0);
            long var10 = this.Y.q.q0.q.n0.z0.a();
            Long var11 = Long.valueOf(var10);
        }
        if (var11 != null) {
            d3.k(this.Y.q.r0);
            long var12 = var11.longValue();
            this.Y.q.r0.T(this.X, var12);
        } else {
            this.X.W0(null);
            d3.m(this.Y.q.o0);
            this.Y.q.o0.o0.b(var13, "getSessionId failed with exception");
        }
        return;
        this.Y.e.A();
        this.Y.e.X(this.X);
        return;
    }
}
