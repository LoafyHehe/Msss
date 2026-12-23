// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.i3.o (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.i3;

import java.util.concurrent.Executor;

public final class o implements Executor {

    public final Object X;
    public final byte q;

    public o(Object p0, byte p1) {
        this.q = p1;
        this.X = p0;
        new Object();
        return;
    }

    public final void execute(Runnable p0) {
        boolean var1 = this.X.post(p0);
        return;
        boolean var3 = this.X.b(p0);
        return;
    }
}
