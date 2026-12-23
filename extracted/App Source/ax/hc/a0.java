// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.hc.a0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.hc;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

public final class a0 extends BroadcastReceiver {

    public Context a;
    public final r0 b;

    public a0(r0 p0) {
        new BroadcastReceiver();
        new BroadcastReceiver().b = p0;
        return;
    }

    public final void onReceive(Context p0, Intent p1) {
        Uri var1 = p1.getData();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 7]
        }
        String var5 = var1.getSchemeSpecificPart();
        boolean var6 = "com.google.android.gms".equals(0);
        if (var6 != null && var6 != 0) {
            // jump to target [offset 3]
        }
        return;
        throw 0;
    }
}
