// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.r5 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import java.util.concurrent.atomic.AtomicReference;

public final class r5 implements Runnable {

    public final Object X;
    public final Object Y;
    public final byte q;

    public r5(k7 p0, j6 p1) {
        this.q = 1;
        new Object();
        new Object().X = p1;
        Object var4 = Objects.requireNonNull(p0);
        new Object().Y = p0;
        return;
    }

    public r5(z5 p0, AtomicReference p1) {
        this.q = 0;
        new Object();
        new Object().X = p0;
        new Object().Y = p1;
        return;
    }

    public final void run() {
        if (this.Y.Z != null && this.Y.Z != 0) {
            // jump to target [offset 15]
        }
        d3.m(this.Y.q.o0);
        this.Y.q.o0.o0.a("Failed to send current screen to service");
        if ("Failed to send current screen to service" != null && "Failed to send current screen to service" != 0) {
            // jump to target [offset 18]
        }
        String var9 = this.Y.q.o0.o0.q.getPackageName();
        this.Y.Z.Y(0L, r5, 0, 0, var9);
        String var11 = this.Y.q.o0.o0.q.q.getPackageName();
        this.Y.Z.Y("Failed to send current screen to service".c, r5, "Failed to send current screen to service".a, "Failed to send current screen to service".b, var11);
        this.Y.v();
        d3.m(this.Y.q.o0);
        this.Y.q.o0.o0.b(this.Y.q.o0.o0.q.q, "Failed to send current screen to the service");
        return;
        d3.k(this.Y.q.o0.o0.q.n0);
        Bundle var18 = this.Y.q.o0.o0.q.n0.w0.a();
        k7 var19 = this.Y.q.o0.o0.q.o();
        var19.i();
        var19.j();
        l9 var22 = var19.y(0);
        new y6(var19, "Failed to send current screen to the service", var22, var18, 1);
        var19.w(new y6(var19, "Failed to send current screen to the service", var22, var18, 1));
        return;
    }
}
