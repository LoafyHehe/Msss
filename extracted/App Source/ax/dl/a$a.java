// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.dl.a$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.dl;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

class a$a implements ThreadFactory {

    private static final AtomicInteger e;
    private final ThreadGroup a;
    private final AtomicInteger b;
    private final String c;
    private final int d;

    static {
        new AtomicInteger(1);
        a$a.e = new AtomicInteger(1);
        return;
    }

    public a$a(int p0, String p1) {
        new Object();
        new AtomicInteger(1);
        new Object().b = new AtomicInteger(1);
        new Object().d = p0;
        Thread var5 = Thread.currentThread();
        ThreadGroup var6 = var5.getThreadGroup();
        new Object().a = var6;
        StringBuilder var8 = g.c(p1);
        int var9 = a$a.e.getAndIncrement();
        StringBuilder var10 = var8.append(var9);
        StringBuilder var11 = var8.append("-thread-");
        String var12 = var8.toString();
        new Object().c = var12;
        return;
    }

    public Thread newThread(Runnable p0) {
        new StringBuilder();
        StringBuilder var2 = new StringBuilder().append(this.c);
        int var3 = this.b.getAndIncrement();
        StringBuilder var4 = new StringBuilder().append(var3);
        String var5 = new StringBuilder().toString();
        new Thread(this.a, p0, var5, 0L, r5);
        boolean var7 = new Thread(this.a, p0, var5, 0L, r5).isDaemon();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 6]
        }
        new Thread(this.a, p0, var5, 0L, r5).setDaemon(0);
        new Thread(this.a, p0, var5, 0L, r5).setPriority(this.d);
        return new Thread(this.a, p0, var5, 0L, r5);
    }
}
