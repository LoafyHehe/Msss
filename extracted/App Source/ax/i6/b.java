// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.i6.b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.i6;

import android.os.Handler;
import ax.g6.o;
import java.util.concurrent.ExecutorService;

public final class b implements a {

    public final o a;
    public final Handler b;
    public final b$a c;

    public b(ExecutorService p0) {
        new Object();
        Looper var2 = Looper.getMainLooper();
        new Handler(var2);
        new Object().b = new Handler(var2);
        new b$a(new Object());
        new Object().c = new b$a(new Object());
        new o(p0);
        new Object().a = new o(p0);
        return;
    }

    public final void a(Runnable p0) {
        this.a.execute(p0);
        return;
    }
}
