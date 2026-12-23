// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.g2.l (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.g2;

import ax.h.b;

public final class l implements Runnable {

    public final String X;
    public final b Y;
    public final c$n Z;
    public final c$p q;

    public l(c$n p0, c$p p1, String p2, b p3) {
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
            // jump to target [offset 22]
        }
        new StringBuilder("getMediaItem for callback that isn't registered id=");
        StringBuilder var7 = new StringBuilder("getMediaItem for callback that isn't registered id=").append(this.X);
        String var8 = new StringBuilder("getMediaItem for callback that isn't registered id=").toString();
        int var9 = Log.w("MBServiceCompat", var8);
        return;
        "MBServiceCompat".a.x(this.X, var8, this.Y);
        return;
    }
}
