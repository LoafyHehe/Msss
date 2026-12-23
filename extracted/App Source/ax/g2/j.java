// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.g2.j (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.g2;

import android.os.Bundle;
import android.os.IBinder;

public final class j implements Runnable {

    public final String X;
    public final IBinder Y;
    public final Bundle Z;
    public final c$n n0;
    public final c$p q;

    public j(c$n p0, c$p p1, String p2, IBinder p3, Bundle p4) {
        new Object();
        new Object().n0 = p0;
        new Object().q = p1;
        new Object().X = p2;
        new Object().Y = p3;
        new Object().Z = p4;
        return;
    }

    public final void run() {
        IBinder var1 = this.q.a.getBinder();
        Object var2 = this.n0.a.n0.get(var1);
        if (var2 != null && var2 != 0) {
            // jump to target [offset 22]
        }
        new StringBuilder("addSubscription for callback that isn't registered id=");
        StringBuilder var7 = new StringBuilder("addSubscription for callback that isn't registered id=").append(this.X);
        String var8 = new StringBuilder("addSubscription for callback that isn't registered id=").toString();
        int var9 = Log.w("MBServiceCompat", var8);
        return;
        "MBServiceCompat".a.f(this.X, var8, this.Y, this.Z);
        return;
    }
}
