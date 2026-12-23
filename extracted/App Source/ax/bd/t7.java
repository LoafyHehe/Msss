// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.t7 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

public final class t7 implements Runnable {

    public final long X;
    public final q2 Y;
    public final long q;

    public t7(q2 p0, long p1, long p2) {
        super();
        Object var2 = Objects.requireNonNull(p0);
        this.Y = p0;
        this.q = p1;
        this.X = p2;
        return;
    }

    public final void run() {
        d3.m(this.Y.b.q.p0);
        s7 var2 = new s7(this);
        this.Y.b.q.p0.r(var2);
        return;
    }
}
