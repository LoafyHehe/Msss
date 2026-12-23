// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.g2.h (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.g2;

import android.os.Bundle;

public final class h implements Runnable {

    public final String X;
    public final int Y;
    public final int Z;
    public final Bundle n0;
    public final c$n o0;
    public final c$p q;

    public h(int p0, int p1, Bundle p2, c$n p3, c$p p4, String p5) {
        new Object();
        new Object().o0 = p3;
        new Object().q = p4;
        new Object().X = p5;
        new Object().Y = p0;
        new Object().Z = p1;
        new Object().n0 = p2;
        return;
    }

    public final void run() {
        IBinder var1 = this.q.a.getBinder();
        Object var2 = this.o0.a.n0.remove(var1);
        new c$f(this.o0.a, this.X, this.Y, this.Z, this.q);
        this.o0.a.o0 = new c$f(this.o0.a, this.X, this.Y, this.Z, this.q);
        c$e var5 = this.o0.a.n(this.X, this.Z, this.n0);
        new c$f(this.o0.a, this.X, this.Y, this.Z, this.q).f = var5;
        this.o0.a.o0 = 0;
        if (var5 != null && var5 != 0) {
            // jump to target [offset 48]
        }
        StringBuilder var11 = l.m("No root for client ", this.X, " from service ");
        String var12 = h.class.getName();
        StringBuilder var13 = var11.append(var12);
        String var14 = var11.toString();
        int var15 = Log.i("MBServiceCompat", var14);
        this.q.b(2, 0);
        return;
        new StringBuilder("Calling onConnectFailed() failed. Ignoring. pkg=");
        StringBuilder var19 = new StringBuilder("Calling onConnectFailed() failed. Ignoring. pkg=").append(this.X);
        String var20 = new StringBuilder("Calling onConnectFailed() failed. Ignoring. pkg=").toString();
        int var21 = Log.w("MBServiceCompat", var20);
        Object var22 = "Calling onConnectFailed() failed. Ignoring. pkg=".n0.put(var1, var20);
        var1.linkToDeath(var20, 0);
        if ("Calling onConnectFailed() failed. Ignoring. pkg=".q0 == null || "Calling onConnectFailed() failed. Ignoring. pkg=".q0 == 0) {
            // jump to target [offset 70]
        }
        Class var27 = var20.f.getClass();
        if (var20.f.a != null && var20.f.a != 0) {
            // jump to target [offset 7]
        }
        new Bundle();
        new Bundle().putInt("extra_service_version", 2);
        new Bundle();
        new Bundle().putString("data_media_item_id", "__ROOT__");
        new Bundle().putParcelable("data_media_session_token", "Calling onConnectFailed() failed. Ignoring. pkg=".q0);
        new Bundle().putBundle("data_root_hints", new Bundle());
        this.q.b(1, new Bundle());
        return;
        new StringBuilder("Calling onConnect() failed. Dropping client. pkg=");
        StringBuilder var40 = new StringBuilder("Calling onConnect() failed. Dropping client. pkg=").append(this.X);
        String var41 = new StringBuilder("Calling onConnect() failed. Dropping client. pkg=").toString();
        int var42 = Log.w("MBServiceCompat", var41);
        Object var43 = "Calling onConnectFailed() failed. Ignoring. pkg=".n0.remove(var1);
        return;
    }
}
