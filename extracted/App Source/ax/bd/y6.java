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
        new Object();
        return;
    }

    public final void run() {
        if (this.X.Z != null && this.X.Z != 0) {
            // jump to target [offset 24]
        }
        d3.m(this.X.q.o0);
        this.X.q.o0.o0.a("Failed to request trigger URIs; not connected to service");
        new s6(this.X, this.Y);
        this.X.Z.d0(this.X.q.o0.o0, "Failed to request trigger URIs; not connected to service", new s6(this.X, this.Y));
        this.X.v();
        d3.m(this.X.q.o0);
        this.X.q.o0.o0.b(this.X.q.o0.o0, "Failed to request trigger URIs; remote exception");
        this.Y.notifyAll();
        return;
        throw this.X.q.o0.o0;
        if (this.X.Z != null && this.X.Z != 0) {
            // jump to target [offset 23]
        }
        d3.m(this.X.q.o0);
        this.X.q.o0.o0.a("Discarding data. Failed to send event to service to bundle");
        d3.k(this.X.q.r0);
        this.X.q.r0.V(this.n0, 0);
        byte[] var21 = "Discarding data. Failed to send event to service to bundle".n1(this.Y, this.Z);
        this.X.q.r0.v();
        d3.m(this.X.q.o0);
        this.X.q.o0.o0.b(this.X.q.r0, "Failed to send event to the service to bundle");
        d3.k(this.X.q.r0);
        this.X.q.r0.V(this.n0, var21);
        return;
        d3.k(this.X.q.r0);
        this.X.q.r0.V(this.n0, var21);
        throw this.X.q.r0;
    }
}
