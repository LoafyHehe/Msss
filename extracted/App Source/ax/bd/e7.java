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
        super();
        this.q = p1;
        this.X = p2;
        this.Y = p3;
        this.Z = p4;
        this.n0 = p5;
        this.o0 = p0;
        return;
    }

    public final void run() {
        if (this.o0.Z == null) {
            d3.m(this.o0.q.o0);
            this.o0.q.o0.o0.d("(legacy) Failed to get user properties; not connected to service", null, this.X, this.Y);
            this.q.set(Collections.EMPTY_LIST);
            this.q.notify();
            return;
        } else {
            boolean var4 = TextUtils.isEmpty(null);
            if (var4) {
                List var5 = this.o0.Z.a1(this.X, this.Y, this.n0, this.Z);
                this.q.set(var5);
            } else {
                List var6 = this.o0.Z.E(null, this.X, this.Y, this.n0);
                this.q.set(var6);
            }
            this.o0.v();
        }
        d3.m(this.o0.q.o0);
        this.o0.q.o0.o0.d("(legacy) Failed to get user properties; remote exception", var2, this.X, var3);
        this.q.set(Collections.EMPTY_LIST);
        this.q.notify();
        return;
        this.q.notify();
        throw var2;
        throw var1;
    }
}
