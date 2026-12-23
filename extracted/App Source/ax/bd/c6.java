// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.c6 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import java.util.Map;

public final class c6 implements Runnable {

    public final int X;
    public final Exception Y;
    public final byte[] Z;
    public final Map n0;
    public final d6 q;

    public c6(d6 p0, int p1, Exception p2, byte[] p3, Map p4) {
        new Object();
        new Object().q = p0;
        new Object().X = p1;
        new Object().Y = p2;
        new Object().Z = p3;
        new Object().n0 = p4;
        return;
    }

    public final void run() {
        this.q.Y.b(this.q.Z, this.X, this.Y, this.Z, this.n0);
        return;
    }
}
