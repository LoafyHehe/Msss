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
        new Object();
        new Object().d = p0;
        new u7(new Object(), p0.q);
        new Object().c = new u7(new Object(), p0.q);
        Class var5 = p0.q.t0.getClass();
        long var6 = SystemClock.elapsedRealtime();
        new Object().a = var6;
        new Object().b = var6;
        return;
    }

    public final boolean a(long p0, boolean p1, boolean p2) {
        this.d.i();
        this.d.j();
        boolean var3 = this.d.q.a();
        if (var3 == null || var3 == 0) {
            // jump to target [offset 21]
        }
        d3.k(this.d.q.n0);
        Class var8 = this.d.q.t0.getClass();
        long var9 = System.currentTimeMillis();
        this.d.q.n0.y0.b(var9, r4);
        if (p1 != null && p1 != 0) {
            // jump to target [offset 25]
        }
        if (p1 < 0) {
            // jump to target [offset 3]
        }
        d3.m(this.d.q.o0);
        Long var18 = Long.valueOf(this.a, r4);
        this.d.q.o0.w0.b(var18, "Screen exposed for less than 1000 ms. Event not sent. time");
        return 0;
        if (p2 != null && p2 != 0) {
            // jump to target [offset 8]
        }
        this.b = 0;
        d3.m(this.d.q.o0);
        Long var26 = Long.valueOf(this.b, r4);
        this.d.q.o0.w0.b(var26, "Recording user engagement, ms");
        new Bundle();
        new Bundle().putLong("_et", this.b, r4);
        boolean var30 = this.d.q.Z.w();
        d3.l(this.d.q.u0);
        j6 var32 = this.d.q.u0.o(var30);
        j9.b0(var32, new Bundle(), 1);
        if (p2 != null && p2 != 0) {
            // jump to target [offset 14]
        }
        d3.l(this.d.q.v0);
        this.d.q.v0.p("auto", "_e", new Bundle());
        this.a = 0;
        this.c.c();
        Object var41 = a1.r0.a(0);
        long var42 = var41.longValue();
        this.c.b(var42, 0);
        return 1;
    }
}
