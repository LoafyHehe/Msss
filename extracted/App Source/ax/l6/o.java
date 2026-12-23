// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.l6.o (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.l6;

import android.content.Context;

public class o {

    private static boolean a;

    public static void a(Context p0) {
        o.e(p0);
        return;
    }

    public static void b(Context p0) {
        o.d(p0);
        return;
    }

    public static void c(Context p0) {
        if (Build$VERSION.SDK_INT < 28) {
            // jump to target [offset 11]
        }
        Looper var4 = Looper.getMainLooper();
        Handler var5 = Handler.createAsync(var4);
        Looper var6 = Looper.getMainLooper();
        new Handler(var6);
        new Random();
        int var9 = Math.max(1000, 1);
        int var10 = new Random().nextInt(var9);
        new n(p0, 0);
        boolean var12 = new Handler(var6).postDelayed(new n(p0, 0), 0, r4);
        return;
    }

    private static void d(Context p0) {
        o.g(p0);
        return;
    }

    private static void e(Context p0) {
        new Object();
        c.b(p0, new Object(), c.a, 0);
        return;
    }

    public static void f(Context p0) {
        if (Build$VERSION.SDK_INT >= 24) {
            // jump to target [offset 3]
        }
        if (o.a != null && o.a != 0) {
            // jump to target [offset 8]
        }
        o.a = 1;
        o.c(p0);
        return;
    }

    private static void g(Context p0) {
        new LinkedBlockingQueue();
        new ThreadPoolExecutor(0, 1, 0L, r4, TimeUnit.MILLISECONDS, new LinkedBlockingQueue());
        new q0(p0, 4);
        new ThreadPoolExecutor(0, 1, 0L, r4, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new q0(p0, 4));
        return;
    }
}
