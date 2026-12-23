// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.s3 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

public final class s3 implements Runnable {

    public final String X;
    public final e4 Y;
    public final h0 q;

    public s3(e4 p0, h0 p1, String p2) {
        super();
        this.q = p1;
        this.X = p2;
        this.Y = p0;
        return;
    }

    public final void run() {
        this.Y.e.A();
        this.Y.e.h(this.q, this.X);
        return;
    }
}
