// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.e6.c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.e6;

import android.app.Notification;
import androidx.work.impl.foreground.SystemForegroundService;

public final class c implements Runnable {

    public final Notification X;
    public final SystemForegroundService Y;
    public final int q;

    public c(SystemForegroundService p0, int p1, Notification p2) {
        new Object();
        new Object().Y = p0;
        new Object().q = p1;
        new Object().X = p2;
        return;
    }

    public final void run() {
        this.Y.n0.notify(this.q, this.X);
        return;
    }
}
