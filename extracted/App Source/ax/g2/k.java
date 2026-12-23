// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.g2.k (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.g2;

import android.os.IBinder;

public final class k implements Runnable {

    public final String X;
    public final IBinder Y;
    public final c$n Z;
    public final c$p q;

    public k(c$n p0, c$p p1, String p2, IBinder p3) {
        new Object();
        new Object().Z = p0;
        new Object().q = p1;
        new Object().X = p2;
        new Object().Y = p3;
        return;
    }

    public final void run() {
        IBinder var1 = this.q.a.getBinder();
        Object var2 = this.Z.a.n0.get(var1);
        if (var2 != null && var2 != 0) {
            // jump to target [offset 20]
        }
        new StringBuilder("removeSubscription for callback that isn't registered id=");
        StringBuilder var7 = new StringBuilder("removeSubscription for callback that isn't registered id=").append(this.X);
        String var8 = new StringBuilder("removeSubscription for callback that isn't registered id=").toString();
        int var9 = Log.w("MBServiceCompat", var8);
        return;
        boolean var11 = "removeSubscription for callback that isn't registered id=".a.z(this.X, var8, this.Y);
        if (var11 != null && var11 != 0) {
            // jump to target [offset 24]
        }
        new StringBuilder("removeSubscription called for ");
        StringBuilder var16 = new StringBuilder("removeSubscription called for ").append(this.X);
        StringBuilder var17 = new StringBuilder("removeSubscription called for ").append(" which is not subscribed");
        String var18 = new StringBuilder("removeSubscription called for ").toString();
        int var19 = Log.w("MBServiceCompat", var18);
        return;
    }
}
