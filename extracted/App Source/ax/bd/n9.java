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
        super();
        this.a = p0;
        return;
    }

    public final void onReceive(Context p0, Intent p1) {
        if (p1 == null) {
            d3.m(this.a.o0);
            this.a.o0.r0.a("App receiver called with null intent");
            return;
        }
        String var1 = p1.getAction();
        if (var1 == null) {
            d3.m(this.a.o0);
            this.a.o0.r0.a("App receiver called with null action");
            return;
        }
        int var2 = var1.hashCode();
        if (var2 != -1928239649) {
            if (var2 != 1279883384) {
            } else {
                boolean var3 = var1.equals("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                if (var3) {
                    d3.m(this.a.o0);
                    this.a.o0.w0.a("[sgtm] App Receiver notified batches are available");
                    d3.m(this.a.p0);
                    f7 var4 = new f7(this, 1);
                    this.a.p0.r(var4);
                    return;
                    boolean var5 = var1.equals("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
                    if (var5) {
                        fd.a();
                        boolean var6 = this.a.Z.s(null, a1.R0);
                        if (!var6) {
                            return;
                        }
                        d3.m(this.a.o0);
                        this.a.o0.w0.a("App receiver notified triggers are available");
                        d3.m(this.a.p0);
                        g7 var7 = new g7(this.a, 1);
                        this.a.p0.r(var7);
                        return;
                    }
                }
            }
        }
        d3.m(this.a.o0);
        this.a.o0.r0.a("App receiver called with unknown action");
        return;
    }
}
