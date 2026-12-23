// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.f8.i$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.f8;

import ax.c9.d;

class i$a implements Runnable {

    final i X;
    final d q;

    public i$a(i p0, d p1) {
        this.X = p0;
        this.q = p1;
        new Object();
        return;
    }

    public void run() {
        boolean var1 = this.q.isCancelled();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 9]
        }
        e var5 = this.X.g(this.q);
        return;
    }
}
