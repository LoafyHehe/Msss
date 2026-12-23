// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.fd.b0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.fd;

import ax.yc.a;
import java.util.concurrent.Executor;

public final class b0 implements Executor {

    public final a q;

    public b0() {
        new Object();
        Looper var2 = Looper.getMainLooper();
        new Handler(var2);
        Looper var4 = Looper.getMainLooper();
        new Object().q = new Handler(var2);
        return;
    }

    public final void execute(Runnable p0) {
        boolean var1 = this.q.post(p0);
        return;
    }
}
