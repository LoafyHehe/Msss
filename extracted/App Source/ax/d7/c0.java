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
        new Object();
        new Object().q = p0;
        new Object().X = p1;
        new Object().Y = p2;
        new Object().Z = p3;
        new Object().n0 = p4;
        return;
    }

    public final void run() {
        q1.e(this.q, this.X, this.Y, this.Z, this.n0);
        return;
    }
}
