// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.e7.a$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.e7;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

class a$a extends BroadcastReceiver {

    final a a;

    public a$a(a p0) {
        this.a = p0;
        new BroadcastReceiver();
        return;
    }

    public void onReceive(Context p0, Intent p1) {
        int var1 = this.a.c();
        NetworkInfo var2 = this.a.b(p0);
        this.a.q(var2);
        boolean var4 = this.a.i();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 23]
        }
        boolean var8 = this.a.k();
        if (var8 != null && var8 != 0) {
            // jump to target [offset 15]
        }
        boolean var12 = this.a.l(var1);
        if (var12 != null && var12 != 0) {
            // jump to target [offset 7]
        }
        this.a.n(p0);
        return;
    }
}
