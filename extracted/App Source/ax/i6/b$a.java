// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.i6.b$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.i6;

import java.util.concurrent.Executor;

public final class b$a implements Executor {

    public final b q;

    public b$a(b p0) {
        new Object();
        new Object().q = p0;
        return;
    }

    public final void execute(Runnable p0) {
        boolean var1 = this.q.b.post(p0);
        return;
    }
}
