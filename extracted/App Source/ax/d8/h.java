// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d8.h (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d8;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public final class h extends ThreadPoolExecutor implements AutoCloseable {

    private final ConcurrentHashMap q;

    public h(int p0, int p1, long p2, TimeUnit p3, BlockingQueue p4, ThreadFactory p5) {
        new ThreadPoolExecutor(p0, p1, p2, r4, p3, p4, p5);
        new ConcurrentHashMap();
        new ThreadPoolExecutor(p0, p1, p2, r4, p3, p4, p5).q = new ConcurrentHashMap();
        return;
    }

    public Runnable a(String p0) {
        Object var1 = this.q.get(p0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        Object var6 = 0.get();
        return var6;
    }

    public void afterExecute(Runnable p0, Throwable p1) {
        super.afterExecute(p0, p1);
        String var2 = p0.toString();
        Object var3 = this.q.remove(var2);
        return;
    }

    public void beforeExecute(Thread p0, Runnable p1) {
        super.beforeExecute(p0, p1);
        String var2 = p1.toString();
        new WeakReference(p1);
        Object var4 = this.q.put(var2, new WeakReference(p1));
        return;
    }

    public final void close() {
        g.a(this);
        return;
    }
}
