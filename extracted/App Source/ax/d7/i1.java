// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d7.i1 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d7;

import ax.n.e;
import java.util.concurrent.atomic.AtomicBoolean;

public final class i1 implements Runnable {

    public final r X;
    public final String Y;
    public final AtomicBoolean Z;
    public final e q;

    public i1(e p0, r p1, String p2, AtomicBoolean p3) {
        super();
        this.q = p0;
        this.X = p1;
        this.Y = p2;
        this.Z = p3;
        return;
    }

    public final void run() {
        q1.r(this.q, this.X, this.Y, this.Z);
        return;
    }
}
