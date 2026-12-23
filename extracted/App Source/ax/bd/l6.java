// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.l6 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

public final class l6 implements Runnable {

    public final j6 X;
    public final long Y;
    public final boolean Z;
    public final q6 n0;
    public final j6 q;

    public l6(q6 p0, j6 p1, j6 p2, long p3, boolean p4) {
        super();
        this.q = p1;
        this.X = p2;
        this.Y = p3;
        this.Z = p4;
        this.n0 = p0;
        return;
    }

    public final void run() {
        this.n0.s(this.q, this.X, this.Y, r4, this.Z, 0);
        return;
    }
}
