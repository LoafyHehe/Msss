// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.h7.b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.h7;

import android.os.Looper;
import java.util.concurrent.CountDownLatch;

public class b {

    private final Thread a;
    private final CountDownLatch b;
    private Looper c;

    public b() {
        new Object();
        new b$a(new Object());
        new Thread(new b$a(new Object()));
        new Object().a = new Thread(new b$a(new Object()));
        new CountDownLatch(1);
        new Object().b = new CountDownLatch(1);
        new Object().c();
        return;
    }

    public static void a(b p0) {
        p0.d();
        return;
    }

    private void c() {
        this.a.start();
        this.b.await();
        return;
        g.j(this.b);
        return;
    }

    private void d() {
        Looper.prepare();
        Looper var2 = Looper.myLooper();
        this.c = var2;
        this.b.countDown();
        Looper.loop();
        return;
    }

    public Looper b() {
        return this.c;
    }
}
