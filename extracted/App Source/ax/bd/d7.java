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
        super();
        this.q = p1;
        this.X = p2;
        this.Y = p3;
        this.Z = p4;
        this.n0 = p0;
        return;
    }

    public final void run() {
        ArrayList var1 = new ArrayList();
        if (this.n0.Z == null) {
            d3.m(this.n0.q.o0);
            this.n0.q.o0.o0.c("Failed to get conditional properties; not connected to service", this.q, this.X);
            d3.k(this.n0.q.r0);
            this.n0.q.r0.Y(this.Z, var1);
            return;
        }
        List var2 = this.n0.Z.i1(this.q, this.X, this.Y);
        ArrayList var3 = j9.Z(var2);
        this.n0.v();
        d3.m(this.n0.q.o0);
        this.n0.q.o0.o0.d("Failed to get conditional properties; remote exception", this.q, var4, var5);
        continue;
        d3.k(this.n0.q.r0);
        this.n0.q.r0.Y(this.Z, var3);
        throw var4;
    }
}
