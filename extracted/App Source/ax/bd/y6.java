// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.y6 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

public final class y6 implements Runnable {

    public final k7 X;
    public final Object Y;
    public final Object Z;
    public final Object n0;
    public final byte q;

    public y6(k7 p0, Object p1, Object p2, Object p3, byte p4) {
        this.q = p4;
        this.Y = p1;
        this.Z = p2;
        this.n0 = p3;
        this.X = p0;
        super();
        return;
    }

    public final void run() {
        switch (this.q) { /* cases omitted */ }
        if (this.X.Z == null) {
            d3.m(this.X.q.o0);
            this.X.q.o0.o0.a("Failed to request trigger URIs; not connected to service");
        } else {
            s6 var3 = new s6(this.X, this.Y);
            this.X.Z.d0(this.Z, this.n0, var3);
            this.X.v();
        }
        d3.m(var1.q.o0);
        var1.q.o0.o0.b(var2, "Failed to request trigger URIs; remote exception");
        this.Y.notifyAll();
        return;
        throw var1;
        if (this.X.Z == null) {
            d3.m(this.X.q.o0);
            this.X.q.o0.o0.a("Discarding data. Failed to send event to service to bundle");
            d3.k(this.X.q.r0);
            this.X.q.r0.V(this.n0, null);
        } else {
            byte[] var4 = this.X.Z.n1(this.Y, this.Z);
            this.X.v();
            d3.m(this.X.q.o0);
            this.X.q.o0.o0.b(var6, "Failed to send event to the service to bundle");
            d3.k(this.X.q.r0);
            this.X.q.r0.V(this.n0, var4);
        }
        return;
        d3.k(this.X.q.r0);
        this.X.q.r0.V(this.n0, var4);
        throw var5;
    }
}
