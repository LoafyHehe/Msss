// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.n9 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

public final class n9 extends BroadcastReceiver {

    public final d3 a;

    public n9(d3 p0) {
        new BroadcastReceiver();
        new BroadcastReceiver().a = p0;
        return;
    }

    public final void onReceive(Context p0, Intent p1) {
        if (p1 != null && p1 != 0) {
            // jump to target [offset 15]
        }
        d3.m(this.a.o0);
        this.a.o0.r0.a("App receiver called with null intent");
        return;
        String var7 = "App receiver called with null intent".getAction();
        if (var7 != null && var7 != 0) {
            // jump to target [offset 15]
        }
        d3.m(this.a.o0.r0.o0);
        this.a.o0.r0.o0.r0.a("App receiver called with null action");
        return;
        int var14 = "App receiver called with null action".hashCode();
        if (var14 == -1928239649) {
            // jump to target [offset 42]
        }
        if (var14 == 1279883384) {
            // jump to target [offset 3]
        }
        boolean var21 = "App receiver called with null action".equals("com.google.android.gms.measurement.BATCHES_AVAILABLE");
        if (var21 == null || var21 == 0) {
            // jump to target [offset 77]
        }
        d3.m(this.a.o0.r0.o0.r0.o0);
        this.a.o0.r0.o0.r0.o0.w0.a("[sgtm] App Receiver notified batches are available");
        d3.m(this.a.o0.r0.o0.r0.p0);
        new f7(this, 1);
        this.a.o0.r0.o0.r0.p0.r(new f7(this, 1));
        return;
        boolean var31 = new f7(this, 1).equals("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
        if (var31 == null || var31 == 0) {
            // jump to target [offset 43]
        }
        fd.a();
        boolean var36 = this.a.o0.r0.o0.r0.p0.Z.s(0, a1.R0);
        if (var36 != null && var36 != 0) {
            // jump to target [offset 3]
        }
        return;
        d3.m(this.a.o0.r0.o0.r0.p0.o0);
        this.a.o0.r0.o0.r0.p0.o0.w0.a("App receiver notified triggers are available");
        d3.m(this.a.o0.r0.o0.r0.p0.p0);
        new g7(this.a.o0.r0.o0.r0.p0, 1);
        this.a.o0.r0.o0.r0.p0.p0.r(new g7(this.a.o0.r0.o0.r0.p0, 1));
        return;
        d3.m(this.a.o0.r0.o0.r0.p0.o0);
        this.a.o0.r0.o0.r0.p0.o0.r0.a("App receiver called with unknown action");
        return;
    }
}
