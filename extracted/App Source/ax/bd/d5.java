// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.d5 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

public final class d5 implements Runnable {

    public final String X;
    public final Object Y;
    public final long Z;
    public final z5 n0;
    public final String q;

    public d5(z5 p0, String p1, String p2, Object p3, long p4) {
        super();
        this.q = p1;
        this.X = p2;
        this.Y = p3;
        this.Z = p4;
        this.n0 = p0;
        return;
    }

    public final void run() {
        this.n0.t(this.Z, r2, this.Y, this.q, this.X);
        return;
    }
}
