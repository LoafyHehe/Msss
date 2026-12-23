// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c3.u$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c3;

import ax.rf.b;

class u$a implements b {

    final u q;

    public u$a(u p0) {
        this.q = p0;
        new Object();
        return;
    }

    public void a(Throwable p0) {
        AtomicReference var1 = u.g(this.q);
        var1.set(p0);
        return;
    }

    public void b(Object p0) {
        AtomicBoolean var1 = u.f(this.q);
        var1.set(1);
        return;
    }
}
