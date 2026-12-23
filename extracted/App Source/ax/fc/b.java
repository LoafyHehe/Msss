// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.fc.b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.fc;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import java.util.concurrent.LinkedBlockingQueue;

public final class b implements ServiceConnection {

    public final LinkedBlockingQueue X;
    public boolean q;

    public b() {
        new Object();
        new Object().q = 0;
        new LinkedBlockingQueue();
        new Object().X = new LinkedBlockingQueue();
        return;
    }

    public final IBinder a() {
        k.f("BlockingServiceConnection.getService() called on main thread");
        if (this.q != null && this.q != 0) {
            // jump to target [offset 14]
        }
        this.q = 1;
        Object var6 = this.X.take();
        return var6;
        d.u("Cannot call get on this connection more than once");
        return 0;
    }

    public final IBinder b() {
        k.f("BlockingServiceConnection.getServiceWithTimeout() called on main thread");
        if (this.q != null && this.q != 0) {
            // jump to target [offset 28]
        }
        this.q = 1;
        Object var6 = this.X.poll(10000L, r2, TimeUnit.MILLISECONDS);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 3]
        }
        return var6;
        new TimeoutException("Timed out waiting for the service connection");
        throw new TimeoutException("Timed out waiting for the service connection");
        d.u("Cannot call get on this connection more than once");
        return 0;
    }

    public final void onServiceConnected(ComponentName p0, IBinder p1) {
        boolean var1 = this.X.add(p1);
        return;
    }

    public final void onServiceDisconnected(ComponentName p0) {
        return;
    }
}
