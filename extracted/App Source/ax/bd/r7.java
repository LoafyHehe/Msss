// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.r7 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

public final class r7 implements Runnable {

    public final x7 X;
    public final long q;

    public r7(x7 p0, long p1) {
        super();
        this.q = p1;
        Object var1 = Objects.requireNonNull(p0);
        this.X = p0;
        return;
    }

    public final void run() {
        this.X.i();
        this.X.m();
        d3.m(this.X.q.o0);
        Long var1 = Long.valueOf(this.q, r9);
        this.X.q.o0.w0.b(var1, "Activity paused, time");
        Class var2 = this.X.p0.b.q.t0.getClass();
        long var3 = System.currentTimeMillis();
        t7 var4 = new t7(this.X.p0, var3, r7, this.q, r9);
        this.X.p0.a = var4;
        boolean var5 = this.X.p0.b.Y.postDelayed(var4, 2000L, var3);
        boolean var6 = this.X.q.Z.w();
        if (var6) {
            this.X.o0.c.c();
        }
        return;
    }
}
