// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d7.c0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d7;

import ax.n.e;
import java.util.function.Consumer;

public final class c0 implements Runnable {

    public final e X;
    public final String Y;
    public final String Z;
    public final Consumer n0;
    public final int q;

    public c0(int p0, e p1, String p2, String p3, Consumer p4) {
        super();
        this.q = p0;
        this.X = p1;
        this.Y = p2;
        this.Z = p3;
        this.n0 = p4;
        return;
    }

    public final void run() {
        q1.e(this.q, this.X, this.Y, this.Z, this.n0);
        return;
    }
}
