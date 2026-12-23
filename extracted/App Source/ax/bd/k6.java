// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.k6 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.os.Bundle;

public final class k6 implements Runnable {

    public final j6 X;
    public final j6 Y;
    public final long Z;
    public final q6 n0;
    public final Bundle q;

    public k6(q6 p0, Bundle p1, j6 p2, j6 p3, long p4) {
        new Object();
        new Object().q = p1;
        new Object().X = p2;
        new Object().Y = p3;
        new Object().Z = p4;
        Object var6 = Objects.requireNonNull(p0);
        new Object().n0 = p0;
        return;
    }

    public final void run() {
        Class var1 = this.n0.getClass();
        this.q.remove("screen_name");
        this.q.remove("screen_class");
        d3.k(this.n0.q.r0);
        Bundle var5 = this.n0.q.r0.q("screen_view", this.q, 0, 0);
        this.n0.s(this.X, this.Y, this.Z, 0, 1, var5);
        return;
    }
}
