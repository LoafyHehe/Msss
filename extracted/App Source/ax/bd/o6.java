// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.o6 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

public final class o6 implements Runnable {

    public final long X;
    public final q6 Y;
    public final j6 q;

    public o6(q6 p0, j6 p1, long p2) {
        super();
        this.q = p1;
        this.X = p2;
        Object var1 = Objects.requireNonNull(p0);
        this.Y = p0;
        return;
    }

    public final void run() {
        this.Y.m(this.q, false, this.X, r1);
        this.Y.n0 = null;
        k7 var1 = this.Y.q.o();
        var1.i();
        var1.j();
        r5 var2 = new r5(var1, null);
        var1.w(var2);
        return;
    }
}
