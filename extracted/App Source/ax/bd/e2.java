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
        new BroadcastReceiver();
        new BroadcastReceiver().a = p0;
        return;
    }

    public final void a() {
        this.a.l0();
        z2 var2 = this.a.c();
        var2.i();
        z2 var4 = this.a.c();
        var4.i();
        if (this.b != null && this.b != 0) {
            // jump to target [offset 3]
        }
        return;
        w1 var10 = this.a.b();
        var10.w0.a("Unregistering connectivity change receiver");
        this.b = 0;
        this.c = 0;
        this.a.u0.q.unregisterReceiver(this);
        return;
        w1 var16 = this.a.b();
        var16.o0.b(this.a.u0.q, "Failed to unregister the network broadcast receiver");
        return;
    }

    public final void onReceive(Context p0, Intent p1) {
        this.a.l0();
        String var2 = p1.getAction();
        w1 var3 = this.a.b();
        var3.w0.b(var2, "NetworkBroadcastReceiver received action");
        boolean var5 = "android.net.conn.CONNECTIVITY_CHANGE".equals(var2);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 30]
        }
        b9.T(this.a.X);
        boolean var10 = this.a.X.m();
        if (this.c == var10) {
            // jump to target [offset 16]
        }
        this.c = var10;
        z2 var15 = this.a.c();
        new c2(this, var10);
        var15.r(new c2(this, var10));
        return;
        w1 var19 = var15.b();
        var19.r0.b(var10, "NetworkBroadcastReceiver received unknown action");
        return;
    }
}
