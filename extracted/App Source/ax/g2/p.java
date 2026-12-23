// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.g2.p (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.g2;

import android.os.Bundle;
import ax.h.b;

public final class p implements Runnable {

    public final String X;
    public final Bundle Y;
    public final b Z;
    public final c$n n0;
    public final c$p q;

    public p(c$n p0, c$p p1, String p2, Bundle p3, b p4) {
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
            // jump to target [offset 30]
        }
        new StringBuilder("sendCustomAction for callback that isn't registered action=");
        StringBuilder var7 = new StringBuilder("sendCustomAction for callback that isn't registered action=").append(this.X);
        StringBuilder var8 = new StringBuilder("sendCustomAction for callback that isn't registered action=").append(", extras=");
        StringBuilder var9 = new StringBuilder("sendCustomAction for callback that isn't registered action=").append(this.Y);
        String var10 = new StringBuilder("sendCustomAction for callback that isn't registered action=").toString();
        int var11 = Log.w("MBServiceCompat", var10);
        return;
        "MBServiceCompat".a.v(this.X, this.Y, var10, this.Z);
        return;
    }
}
