// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d6.e (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d6;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

public final class e extends BroadcastReceiver {

    public final f a;

    public e(f p0) {
        this.a = p0;
        new BroadcastReceiver();
        return;
    }

    public final void onReceive(Context p0, Intent p1) {
        Class var1 = p0.getClass();
        Class var2 = p1.getClass();
        this.a.g(p1);
        return;
    }
}
