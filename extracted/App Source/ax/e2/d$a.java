// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.e2.d$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.e2;

import java.util.concurrent.Callable;

public final class d$a implements Callable {

    public final d a;

    public d$a(d p0) {
        new Object();
        new Object().a = p0;
        return;
    }

    public final Object call() {
        this.a.Z.set(1);
        Process.setThreadPriority(10);
        Object var3 = this.a.a();
        Binder.flushPendingCommands();
        this.a.d(var3);
        return var3;
        this.a.Y.set(1);
        throw 10;
        this.a.d(var3);
        throw 10;
    }
}
