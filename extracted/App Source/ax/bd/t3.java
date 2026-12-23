// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.t3 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import java.util.concurrent.Callable;

public final class t3 implements Callable {

    public final e4 a;

    public t3(e4 p0, h0 p1, String p2) {
        new Object();
        new Object().a = p0;
        return;
    }

    public final Object call() {
        this.a.e.A();
        b9.T(this.a.e.q0);
        this.a.e.q0.i();
        new IllegalStateException("Unexpected call on client side");
        throw new IllegalStateException("Unexpected call on client side");
    }
}
