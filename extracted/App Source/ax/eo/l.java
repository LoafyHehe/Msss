// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.eo.l (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.eo;

import android.view.View;

public final class l implements Runnable {

    public final Object X;
    public final byte q;

    public l(View p0, byte p1) {
        this.q = p1;
        this.X = p0;
        new Object();
        return;
    }

    public l(d$f p0, Throwable p1) {
        this.q = 1;
        new Object();
        new Object().X = p0;
        return;
    }

    public final void run() {
        boolean var1 = this.X.requestFocus();
        new m(this.X, 0);
        boolean var3 = this.X.post(new m(this.X, 0));
        return;
        this.X.z();
        return;
        this.X.a.a();
        return;
        this.X.R1();
        return;
    }
}
