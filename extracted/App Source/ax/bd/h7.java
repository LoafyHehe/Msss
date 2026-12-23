// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.h7 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import androidx.work.Worker;
import ax.h6.c;

public final class h7 implements Runnable {

    public final Object X;
    public final byte q;

    public h7(Worker p0, c p1) {
        this.q = 2;
        new Object();
        new Object().X = p1;
        return;
    }

    public h7(d1 p0, byte p1) {
        this.q = p1;
        this.X = p0;
        new Object();
        return;
    }

    public final void run() {
        new IllegalStateException("Expedited WorkRequests require a Worker to provide an implementation for \n `getForegroundInfo()`");
        throw new IllegalStateException("Expedited WorkRequests require a Worker to provide an implementation for \n `getForegroundInfo()`");
        boolean var3 = this.X.j(new IllegalStateException("Expedited WorkRequests require a Worker to provide an implementation for \n `getForegroundInfo()`"));
        return;
        this.X.E();
        return;
        this.X.o();
        return;
    }
}
