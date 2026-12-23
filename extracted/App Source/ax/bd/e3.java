// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.e3 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import java.util.concurrent.Callable;

public final class e3 implements Callable {

    public final String a;
    public final e4 b;

    public e3(e4 p0, String p1) {
        new Object();
        new Object().a = p1;
        new Object().b = p0;
        return;
    }

    public final Object call() {
        this.b.e.A();
        b9.T(this.b.e.Y);
        List var3 = this.b.e.Y.f0(this.a);
        return var3;
    }
}
