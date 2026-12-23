// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.x5 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import ax.o8.a;

public final class x5 {

    public static void a(a p0) {
        if (Build$VERSION.SDK_INT <= 23) {
            // jump to target [offset 9]
        }
        ForkJoinPool var4 = ForkJoinPool.commonPool();
        if (p0 != var4) {
            // jump to target [offset 3]
        }
        boolean var8 = p0.isTerminated();
        if (var8 != null && var8 != 0) {
            // jump to target [offset 34]
        }
        p0.shutdown();
        if (var8 != null && var8 != 0) {
            // jump to target [offset 19]
        }
        boolean var16 = p0.awaitTermination(1L, r4, TimeUnit.DAYS);
        if (0 != null && 0 != 0) {
            // jump to target [offset -12]
        }
        List var20 = p0.shutdownNow();
        if (1 == null || 1 == 0) {
            // jump to target [offset 9]
        }
        Thread var24 = Thread.currentThread();
        var24.interrupt();
        return;
    }
}
