// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.n6 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

public final class n6 implements Runnable {

    public final q6 X;
    public final long q;

    public n6(q6 p0, long p1) {
        super();
        this.q = p1;
        Object var1 = Objects.requireNonNull(p0);
        this.X = p0;
        return;
    }

    public final void run() {
        d3.j(this.X.q.w0);
        this.X.q.w0.l(this.q, r3);
        this.X.n0 = null;
        return;
    }
}
