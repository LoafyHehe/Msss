// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.d7 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import ax.xc.i1;

public final class d7 implements Runnable {

    public final String X;
    public final l9 Y;
    public final i1 Z;
    public final k7 n0;
    public final String q;

    public d7(k7 p0, String p1, String p2, l9 p3, i1 p4) {
        new Object();
        new Object().q = p1;
        new Object().X = p2;
        new Object().Y = p3;
        new Object().Z = p4;
        new Object().n0 = p0;
        return;
    }

    public final void run() {
        new ArrayList();
        if (this.n0.Z != null && this.n0.Z != 0) {
            // jump to target [offset 23]
        }
        d3.m(this.n0.q.o0);
        this.n0.q.o0.o0.c("Failed to get conditional properties; not connected to service", this.q, this.X);
        d3.k(this.n0.q.r0);
        this.n0.q.r0.Y(this.Z, new ArrayList());
        return;
        List var10 = "Failed to get conditional properties; not connected to service".i1(this.q, this.n0.q.r0, this.Y);
        ArrayList var11 = j9.Z(var10);
        this.n0.q.o0.o0.v();
        d3.m(this.n0.q.o0);
        this.n0.q.o0.o0.d("Failed to get conditional properties; remote exception", this.q, this.n0.q.r0, this.n0.q.o0.o0);
        d3.k(this.n0.q.r0);
        this.n0.q.r0.Y(this.Z, var11);
        throw this.n0.q.r0;
    }
}
