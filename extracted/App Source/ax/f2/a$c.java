// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.f2.a$c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.f2;

import android.content.BroadcastReceiver;
import android.content.IntentFilter;

public final class a$c {

    public final IntentFilter a;
    public final BroadcastReceiver b;
    public boolean c;
    public boolean d;

    public a$c(IntentFilter p0, BroadcastReceiver p1) {
        new Object();
        new Object().a = p0;
        new Object().b = p1;
        return;
    }

    public final String toString() {
        new StringBuilder(128);
        StringBuilder var2 = new StringBuilder(128).append("Receiver{");
        StringBuilder var3 = new StringBuilder(128).append(this.b);
        StringBuilder var4 = new StringBuilder(128).append(" filter=");
        StringBuilder var5 = new StringBuilder(128).append(this.a);
        if (this.d == null || this.d == 0) {
            // jump to target [offset 7]
        }
        StringBuilder var9 = new StringBuilder(128).append(" DEAD");
        StringBuilder var10 = new StringBuilder(128).append("}");
        String var11 = new StringBuilder(128).toString();
        return var11;
    }
}
