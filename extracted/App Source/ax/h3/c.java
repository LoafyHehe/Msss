// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.h3.c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.h3;

import ax.m2.j;
import java.util.concurrent.Executor;

class c implements d {

    final j X;
    final Executor q;

    public c(Executor p0, j p1) {
        this.q = p0;
        this.X = p1;
        new Object();
        return;
    }

    public void c() {
        this.X.accept(this.q);
        return;
    }

    public void execute(Runnable p0) {
        this.q.execute(p0);
        return;
    }
}
