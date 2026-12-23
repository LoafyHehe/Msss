// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.h6.a$f (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.h6;

import ax.rf.e;

public final class a$f implements Runnable {

    public final e X;
    public final c q;

    public a$f(c p0, e p1) {
        new Object();
        new Object().q = p0;
        new Object().X = p1;
        return;
    }

    public final void run() {
        if (this.q.q == this) {
            // jump to target [offset 3]
        }
        Object var4 = a.f(this.X);
        boolean var5 = a.o0.b(this.q, this, var4);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 7]
        }
        a.b(this.q);
        return;
    }
}
