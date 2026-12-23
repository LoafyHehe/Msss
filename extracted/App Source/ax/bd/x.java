// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.x (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

public final class x implements Runnable {

    public final Object X;
    public final Object Y;
    public final byte q;

    public x(Object p0, Object p1, byte p2) {
        this.q = p2;
        this.X = p1;
        this.Y = p0;
        new Object();
        return;
    }

    public final void run() {
        this.Y.q = 0;
        boolean var2 = this.Y.Y.z();
        if (var2 != null && var2 != 0) {
            // jump to target [offset 36]
        }
        d3.m(this.Y.Y.q.o0);
        this.Y.Y.q.o0.w0.a("Connected to service");
        this.Y.Y.i();
        this.Y.Y.Z = this.X;
        this.Y.Y.v();
        this.Y.Y.x();
        return;
        throw this.Y.Y;
        if (this.Y.Z != null && this.Y.Z != 0) {
            // jump to target [offset 15]
        }
        d3.m(this.Y.q.o0);
        this.Y.q.o0.o0.a("Failed to reset data on the service: not connected to service");
        this.Y.Z.f0(this.X);
        d3.m("Failed to reset data on the service: not connected to service".o0);
        "Failed to reset data on the service: not connected to service".o0.o0.b(this.Y.Z, "Failed to reset data on the service: remote exception");
        this.Y.q.o0.o0.v();
        return;
        this.Y.y(this.X, "Failed to reset data on the service: not connected to service".o0.o0);
        return;
        c var26 = this.X.d();
        boolean var27 = c.o();
        if (var27 == null || var27 == 0) {
            // jump to target [offset 10]
        }
        z2 var31 = this.X.c();
        var31.r(this);
        if (r7 == null || r7 == 0) {
            // jump to target [offset 3]
        }
        this.Y.c = 0L;
        if (0 == null || 0 == 0) {
            // jump to target [offset 5]
        }
        this.Y.a();
        return;
    }
}
