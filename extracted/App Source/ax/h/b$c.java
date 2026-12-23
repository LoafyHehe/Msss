// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.h.b$c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.h;

import android.os.Bundle;

class b$c implements Runnable {

    final Bundle X;
    final b Y;
    final int q;

    public b$c(b p0, int p1, Bundle p2) {
        this.Y = p0;
        new Object();
        new Object().q = p1;
        new Object().X = p2;
        return;
    }

    public void run() {
        this.Y.a(this.q, this.X);
        return;
    }
}
