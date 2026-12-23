// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.e7 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import java.util.concurrent.atomic.AtomicReference;

public final class e7 implements Runnable {

    public final String X;
    public final String Y;
    public final l9 Z;
    public final boolean n0;
    public final k7 o0;
    public final AtomicReference q;

    public e7(k7 p0, AtomicReference p1, String p2, String p3, l9 p4, boolean p5) {
        new Object();
        new Object().q = p1;
        new Object().X = p2;
        new Object().Y = p3;
        new Object().Z = p4;
        new Object().n0 = p5;
        new Object().o0 = p0;
        return;
    }

    public final void run() {
        if (this.o0.Z != null && this.o0.Z != 0) {
            // jump to target [offset 38]
        }
        d3.m(this.o0.q.o0);
        this.o0.q.o0.o0.d("(legacy) Failed to get user properties; not connected to service", 0, this.X, this.Y);
        this.q.set(Collections.EMPTY_LIST);
        this.q.notify();
        return;
        boolean var9 = TextUtils.isEmpty(0);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 18]
        }
        List var13 = "(legacy) Failed to get user properties; not connected to service".a1(this.X, this.Y, this.n0, this.Z);
        this.q.set(var13);
        List var15 = var13.E(0, this.X, this.Y, this.n0);
        this.q.set(var15);
        Collections.EMPTY_LIST.v();
        d3.m(this.o0.q.o0);
        this.o0.q.o0.o0.d("(legacy) Failed to get user properties; remote exception", this.q, this.X, Collections.EMPTY_LIST);
        this.q.set(Collections.EMPTY_LIST);
        this.q.notify();
        return;
        this.q.notify();
        throw this.q;
        throw this.q;
    }
}
