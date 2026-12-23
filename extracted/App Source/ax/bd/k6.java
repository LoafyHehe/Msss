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
        super();
        this.q = p1;
        this.X = p2;
        this.Y = p3;
        this.Z = p4;
        Object var1 = Objects.requireNonNull(p0);
        this.n0 = p0;
        return;
    }

    public final void run() {
        Class var1 = this.n0.getClass();
        this.q.remove("screen_name");
        this.q.remove("screen_class");
        d3.k(this.n0.q.r0);
        Bundle var2 = this.n0.q.r0.q("screen_view", this.q, null, false);
        this.n0.s(this.X, this.Y, this.Z, false, 1, var2);
        return;
    }
}
