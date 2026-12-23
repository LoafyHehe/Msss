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
        new Object();
        new Object().q = p1;
        new Object().X = p2;
        Object var4 = Objects.requireNonNull(p0);
        new Object().Y = p0;
        return;
    }

    public final void run() {
        this.Y.m(this.q, 0, this.X, r1);
        this.Y.n0 = 0;
        k7 var3 = this.Y.q.o();
        var3.i();
        var3.j();
        new r5(var3, 0);
        var3.w(new r5(var3, 0));
        return;
    }
}
