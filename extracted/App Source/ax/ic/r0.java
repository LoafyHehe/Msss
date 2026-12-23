// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ic.r0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ic;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

public final class r0 implements ServiceConnection {

    public final b X;
    public final int q;

    public r0(b p0, int p1) {
        new Object();
        new Object().X = p0;
        new Object().q = p1;
        return;
    }

    public final void onServiceConnected(ComponentName p0, IBinder p1) {
        if (p1 != null && p1 != 0) {
            // jump to target [offset 6]
        }
        b.B(this.X);
        return;
        IInterface var6 = p1.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
        if (var6 == null || var6 == 0) {
            // jump to target [offset 11]
        }
        if ((var6 instanceof h0) == null || (var6 instanceof h0) == 0) {
            // jump to target [offset 7]
        }
        new h0(p1);
        this.X.i = new h0(p1);
        new t0(this.X, 0, 0);
        Message var16 = this.X.f.obtainMessage(7, this.q, -1, new t0(this.X, 0, 0));
        boolean var17 = this.X.f.sendMessage(var16);
        return;
        throw var16;
    }

    public final void onServiceDisconnected(ComponentName p0) {
        this.X.i = 0;
        Message var2 = this.X.f.obtainMessage(6, this.q, 1);
        boolean var3 = this.X.f.sendMessage(var2);
        return;
        throw this.X.f;
    }
}
