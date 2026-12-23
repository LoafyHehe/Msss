// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.s6 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

public final class s6 extends g1 {

    public final AtomicReference e;

    public s6(k7 p0, AtomicReference p1) {
        this.e = p1;
        super("com.google.android.gms.measurement.internal.ITriggerUrisCallback");
        return;
    }

    public final void k1(List p0) {
        this.e.set(p0);
        this.e.notifyAll();
        return;
        throw var1;
    }
}
