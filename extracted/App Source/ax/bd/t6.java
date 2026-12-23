// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.t6 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import java.util.concurrent.atomic.AtomicReference;

public final class t6 extends j1 {

    public final AtomicReference e;
    public final k7 f;

    public t6(k7 p0, AtomicReference p1) {
        this.e = p1;
        this.f = p0;
        super("com.google.android.gms.measurement.internal.IUploadBatchesCallback");
        return;
    }

    public final void A0(l8 p0) {
        d3.m(this.f.q.o0);
        int var1 = p0.q.size();
        Integer var2 = Integer.valueOf(var1);
        this.f.q.o0.w0.b(var2, "[sgtm] Got upload batches from service. count");
        this.e.set(p0);
        this.e.notifyAll();
        return;
        throw var3;
    }
}
