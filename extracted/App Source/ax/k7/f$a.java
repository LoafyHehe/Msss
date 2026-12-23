// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k7.f$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k7;

import java.util.concurrent.Executor;

class f$a implements Executor {

    final f q;

    public f$a(f p0) {
        this.q = p0;
        new Object();
        return;
    }

    public void execute(Runnable p0) {
        Handler var1 = f.a(this.q);
        boolean var2 = var1.post(p0);
        return;
    }
}
