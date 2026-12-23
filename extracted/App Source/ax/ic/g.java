// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ic.g (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ic;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.HandlerThread;
import ax.fc.c;
import java.util.concurrent.Executor;

public abstract class g {

    public static final Object a;
    public static b1 b;
    public static HandlerThread c;

    static {
        new Object();
        g.a = new Object();
        return;
    }

    public static b1 a(Context p0) {
        if (g.b != null && g.b != 0) {
            // jump to target [offset 20]
        }
        Context var4 = p0.getApplicationContext();
        Looper var5 = p0.getMainLooper();
        new b1(var4, var5);
        g.b = new b1(var4, var5);
        return new b1(var4, var5);
        throw var5;
    }

    public static HandlerThread b() {
        if (g.c == null || g.c == 0) {
            // jump to target [offset 6]
        }
        return g.c;
        new HandlerThread("GoogleApiHandler", 9);
        g.c = new HandlerThread("GoogleApiHandler", 9);
        new HandlerThread("GoogleApiHandler", 9).start();
        return g.c;
        throw g.c;
    }

    public abstract c c(y0 p0, ServiceConnection p1, String p2, Executor p3);

    public abstract void d(y0 p0, ServiceConnection p1);
}
