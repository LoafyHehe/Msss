// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d7.r$g (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d7;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

class r$g extends BroadcastReceiver {

    final r a;

    public r$g(r p0) {
        this.a = p0;
        new BroadcastReceiver();
        return;
    }

    public void onReceive(Context p0, Intent p1) {
        View var1 = r.d0(this.a);
        Runnable var2 = r.c0(this.a);
        boolean var3 = var1.removeCallbacks(var2);
        View var4 = r.d0(this.a);
        Runnable var5 = r.c0(this.a);
        boolean var6 = var4.post(var5);
        return;
    }
}
