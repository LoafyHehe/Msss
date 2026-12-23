// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.z4 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

public final class z4 implements Runnable {

    public final long X;
    public final d1 Y;
    public final byte q;

    public z4(x7 p0, long p1) {
        this.q = 1;
        super();
        this.X = p1;
        Object var1 = Objects.requireNonNull(p0);
        this.Y = p0;
        return;
    }

    public z4(z5 p0, long p1) {
        this.q = 0;
        super();
        this.X = p1;
        Object var1 = Objects.requireNonNull(p0);
        this.Y = p0;
        return;
    }

    public final void run() {
        switch (this.q) { /* cases omitted */ }
        this.Y.i();
        this.Y.m();
        d3.m(this.Y.q.o0);
        Long var1 = Long.valueOf(this.X, r2);
        this.Y.q.o0.w0.b(var1, "Activity resumed, time");
        boolean var2 = this.Y.q.Z.s(null, a1.V0);
        if (var2) {
            boolean var3 = this.Y.q.Z.w();
            if (!var3) {
                if (!this.Y.Z) { break; }
            }
            this.Y.o0.d.i();
            this.Y.o0.c.c();
            this.Y.o0.a = this.X;
            this.Y.o0.b = this.X;
        } else {
            boolean var4 = this.Y.q.Z.w();
            if (!var4) {
                d3.k(this.Y.q.n0);
                boolean var5 = this.Y.q.n0.B0.a();
                if (!var5) { break; }
            }
            this.Y.o0.d.i();
            this.Y.o0.c.c();
            this.Y.o0.a = this.X;
            this.Y.o0.b = this.X;
        }
        this.Y.p0.b.i();
        if (this.Y.p0.a != null) {
            this.Y.p0.b.Y.removeCallbacks(this.Y.p0.a);
        }
        d3.k(this.Y.p0.b.q.n0);
        this.Y.p0.b.q.n0.B0.b(false);
        this.Y.p0.b.i();
        this.Y.p0.b.Z = false;
        boolean var6 = this.Y.p0.b.q.Z.s(null, a1.U0);
        if (var6) {
            d3.l(this.Y.p0.b.q.v0);
            if (this.Y.p0.b.q.v0.w0) {
                d3.m(this.Y.p0.b.q.o0);
                this.Y.p0.b.q.o0.w0.a("Retrying trigger URI registration in foreground");
                d3.l(this.Y.p0.b.q.v0);
                this.Y.p0.b.q.v0.G();
            }
        }
        this.Y.n0.a.i();
        boolean var7 = this.Y.n0.a.q.a();
        if (!var7) {
        } else {
            Class var8 = this.Y.n0.a.q.t0.getClass();
            long var9 = System.currentTimeMillis();
            this.Y.n0.b(var9, var7);
        }
        return;
        d3.k(this.Y.q.n0);
        this.Y.q.n0.t0.b(var9, var7);
        d3.m(this.Y.q.o0);
        Long var10 = Long.valueOf(var9, var7);
        this.Y.q.o0.v0.b(var10, "Session timeout duration set");
        return;
    }
}
