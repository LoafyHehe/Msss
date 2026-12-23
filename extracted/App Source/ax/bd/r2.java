// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.r2 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import java.util.concurrent.Callable;

public final class r2 implements Callable {

    public final u2 a;
    public final String b;

    public r2(u2 p0, String p1) {
        new Object();
        new Object().a = p0;
        new Object().b = p1;
        return;
    }

    public final Object call() {
        new t2(this.a, this.b);
        new ie(new t2(this.a, this.b));
        return new ie(new t2(this.a, this.b));
    }
}
