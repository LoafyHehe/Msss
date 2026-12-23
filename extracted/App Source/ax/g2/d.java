// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.g2.d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.g2;

public final class d implements Runnable {

    public final c$h X;
    public final MediaSessionCompat$Token q;

    public d(c$h p0, MediaSessionCompat$Token p1) {
        new Object();
        new Object().X = p0;
        new Object().q = p1;
        return;
    }

    public final void run() {
        boolean var1 = this.X.a.isEmpty();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 36]
        }
        b var5 = this.q.c();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 27]
        }
        int var9 = this.X.a.size();
        if (0 >= var9) {
            // jump to target [offset 20]
        }
        Object var13 = this.X.a.get(0);
        IBinder var14 = var5.asBinder();
        var13.putBinder("extra_session_binder", var14);
        this.X.a.clear();
        Object var17 = this.q.e();
        this.X.b.setSessionToken(var17);
        return;
    }
}
