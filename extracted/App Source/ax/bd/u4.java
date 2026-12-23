// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.u4 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import java.util.concurrent.Executor;

public final class u4 implements Executor {

    public final z5 q;

    public u4(z5 p0) {
        new Object();
        new Object().q = p0;
        return;
    }

    public final void execute(Runnable p0) {
        d3.m(this.q.q.p0);
        this.q.q.p0.r(p0);
        return;
    }
}
