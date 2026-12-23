// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.hc.u (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.hc;

import ax.bd.p2;

public final class u implements Runnable {

    public final p2 q;

    public u(p2 p0) {
        new Object();
        new Object().q = p0;
        return;
    }

    public final void run() {
        Class var1 = this.q.q.f.getClass();
        String var2 = var1.getName();
        String var3 = var2.concat(" disconnecting because it was signed out.");
        this.q.q.f.d(var3);
        return;
    }
}
