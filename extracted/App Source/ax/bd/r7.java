// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.r7 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

public final class r7 implements Runnable {

    public final x7 X;
    public final long q;

    public r7(x7 p0, long p1) {
        new Object();
        new Object().q = p1;
        Object var3 = Objects.requireNonNull(p0);
        new Object().X = p0;
        return;
    }

    public final void run() {
        this.X.i();
        this.X.m();
        d3.m(this.X.q.o0);
        Long var4 = Long.valueOf(this.q, r9);
        this.X.q.o0.w0.b(var4, "Activity paused, time");
        Class var6 = this.X.p0.b.q.t0.getClass();
        long var7 = System.currentTimeMillis();
        new t7(this.X.p0, var7, r7, this.q, r9);
        this.X.p0.a = new t7(this.X.p0, var7, r7, this.q, r9);
        boolean var10 = this.X.p0.b.Y.postDelayed(new t7(this.X.p0, var7, r7, this.q, r9), 2000L, var7);
        boolean var11 = this.X.q.Z.w();
        if (var11 == null || var11 == 0) {
            // jump to target [offset 9]
        }
        this.X.o0.c.c();
        return;
    }
}
