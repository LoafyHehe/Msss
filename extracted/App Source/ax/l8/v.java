// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.l8.v (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.l8;

import android.os.Handler;

class v {

    private boolean a;
    private final Handler b;

    public v() {
        new Object();
        Looper var2 = Looper.getMainLooper();
        new v$a();
        new Handler(var2, new v$a());
        new Object().b = new Handler(var2, new v$a());
        return;
    }

    public void a(s p0) {
        i.b();
        if (this.a == null || this.a == 0) {
            // jump to target [offset 12]
        }
        Message var5 = this.b.obtainMessage(1, p0);
        var5.sendToTarget();
        return;
        this.a = 1;
        var5.recycle();
        this.a = 0;
        return;
    }
}
