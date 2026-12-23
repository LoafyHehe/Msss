// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.hc.q (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.hc;

import android.os.Handler;
import ax.uc.i;
import java.util.concurrent.Executor;

public final class q implements Executor {

    public final Handler q;

    public q(i p0) {
        new Object();
        new Object().q = p0;
        return;
    }

    public final void execute(Runnable p0) {
        boolean var1 = this.q.post(p0);
        return;
    }
}
