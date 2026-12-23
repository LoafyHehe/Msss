// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.x5 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import ax.o8.a;

public final class x5 {

    public static void a(a p0) {
        if (Build$VERSION.SDK_INT > 23) {
            ForkJoinPool var1 = ForkJoinPool.commonPool();
            if (p0 == var1) {
            } else {
                boolean var2 = p0.isTerminated();
                if (!var2) {
                    p0.shutdown();
                    if (!var2) {
                        boolean var3 = p0.awaitTermination(1L, r4, TimeUnit.DAYS);
                        continue;
                        if (0 != 0) { continue; }
                        List var4 = p0.shutdownNow();
                        continue;
                    }
                    if (0 != 0) {
                        Thread var5 = Thread.currentThread();
                        var5.interrupt();
                    }
                }
            }
        }
        return;
    }
}
