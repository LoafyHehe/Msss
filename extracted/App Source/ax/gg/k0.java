// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.gg.k0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.gg;

import ax.fd.d;
import ax.fd.i;
import ax.fd.j;
import ax.hc.m;
import ax.yg.b;

public final class k0 implements d {

    public final Object X;
    public final Object q;

    public k0() {
        new Object();
        new AtomicInteger();
        new Object().q = new AtomicInteger();
        new AtomicInteger();
        new Object().X = new AtomicInteger();
        return;
    }

    public k0(m p0, j p1) {
        new Object();
        new Object().X = p0;
        new Object().q = p1;
        return;
    }

    public k0(b p0) {
        new Object();
        new HashMap();
        Map var3 = DesugarCollections.synchronizedMap(new HashMap());
        new Object().X = var3;
        new Object().q = p0;
        return;
    }

    public k0(String p0, String p1) {
        new Object();
        new Object().q = p0;
        new Object().X = p1;
        return;
    }

    public void d(i p0) {
        Object var1 = this.X.b.remove(this.q);
        return;
    }
}
