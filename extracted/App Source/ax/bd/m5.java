// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.m5 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

public final class m5 implements Runnable {

    public final long X;
    public final boolean Y;
    public final z5 Z;
    public final l4 q;

    public m5(z5 p0, l4 p1, long p2, boolean p3) {
        new Object();
        new Object().q = p1;
        new Object().X = p2;
        new Object().Y = p3;
        new Object().Z = p0;
        return;
    }

    public final void run() {
        this.Z.m(this.q);
        this.Z.x(this.q, this.X, r4, this.Y);
        return;
    }
}
