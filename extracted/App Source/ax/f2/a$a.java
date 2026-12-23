// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.f2.a$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.f2;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

public final class a$a extends Handler {

    public final a a;

    public a$a(a p0, Looper p1) {
        this.a = p0;
        new Handler(p1);
        return;
    }

    public final void handleMessage(Message p0) {
        if (p0.what == 1) {
            // jump to target [offset 6]
        }
        super.handleMessage(p0);
        return;
        this.a.a();
        return;
    }
}
