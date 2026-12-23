// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.v7 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

public final class v7 {

    public long a;
    public long b;
    public final u7 c;
    public final x7 d;

    public v7(x7 p0) {
        super();
        this.d = p0;
        u7 var1 = new u7(this, p0.q);
        this.c = var1;
        Class var2 = p0.q.t0.getClass();
        long var3 = SystemClock.elapsedRealtime();
        this.a = var3;
        this.b = var3;
        return;
    }

    public final boolean a(long p0, boolean p1, boolean p2) {
        this.d.i();
        this.d.j();
        boolean var1 = this.d.q.a();
        if (var1) {
            d3.k(this.d.q.n0);
            Class var2 = this.d.q.t0.getClass();
            long var3 = System.currentTimeMillis();
            this.d.q.n0.y0.b(var3, r4);
        }
        if (!p1) {
            if (p1 >= 0) {
            } else {
                d3.m(this.d.q.o0);
                Long var4 = Long.valueOf((p0 - this.a), r4);
                this.d.q.o0.w0.b(var4, "Screen exposed for less than 1000 ms. Event not sent. time");
                return false;
            }
        }
        if (!p2) {
            this.b = p0;
        }
        d3.m(this.d.q.o0);
        Long var5 = Long.valueOf((p0 - this.b), r4);
        this.d.q.o0.w0.b(var5, "Recording user engagement, ms");
        Bundle var6 = new Bundle();
        var6.putLong("_et", (p0 - this.b), r4);
        boolean var7 = this.d.q.Z.w();
        d3.l(this.d.q.u0);
        j6 var8 = this.d.q.u0.o((var7 ^ 1));
        j9.b0(var8, var6, true);
        if (!p2) {
            d3.l(this.d.q.v0);
            this.d.q.v0.p("auto", "_e", var6);
        }
        this.a = p0;
        this.c.c();
        Object var9 = a1.r0.a(null);
        long var10 = var9.longValue();
        this.c.b(var10, 0);
        return true;
    }
}
