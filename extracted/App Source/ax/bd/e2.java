// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.e2 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

public final class e2 extends BroadcastReceiver {

    public final b9 a;
    public boolean b;
    public boolean c;

    public e2(b9 p0) {
        super();
        this.a = p0;
        return;
    }

    public final void a() {
        this.a.l0();
        z2 var1 = this.a.c();
        var1.i();
        z2 var2 = this.a.c();
        var2.i();
        if (!this.b) {
            return;
        }
        w1 var3 = this.a.b();
        var3.w0.a("Unregistering connectivity change receiver");
        this.b = false;
        this.c = false;
        this.a.u0.q.unregisterReceiver(this);
        return;
        w1 var5 = this.a.b();
        var5.o0.b(var4, "Failed to unregister the network broadcast receiver");
        return;
    }

    public final void onReceive(Context p0, Intent p1) {
        this.a.l0();
        String var1 = p1.getAction();
        w1 var2 = this.a.b();
        var2.w0.b(var1, "NetworkBroadcastReceiver received action");
        boolean var3 = "android.net.conn.CONNECTIVITY_CHANGE".equals(var1);
        if (var3) {
            b9.T(this.a.X);
            boolean var4 = this.a.X.m();
            if (this.c != var4) {
                this.c = var4;
                z2 var5 = this.a.c();
                c2 var6 = new c2(this, var4);
                var5.r(var6);
            }
            return;
        }
        w1 var7 = this.a.b();
        var7.r0.b(var1, "NetworkBroadcastReceiver received unknown action");
        return;
    }
}
