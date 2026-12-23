// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.l2 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import ax.xc.p0;
import java.util.concurrent.atomic.AtomicReference;

public final class l2 implements Runnable {

    public final Object X;
    public final Object Y;
    public final byte q;

    public l2(m2 p0, p0 p1, m2 p2) {
        this.q = 0;
        new Object();
        new Object().X = p1;
        new Object().Y = p0;
        return;
    }

    public l2(z5 p0, AtomicReference p1) {
        this.q = 1;
        new Object();
        new Object().X = p1;
        Object var4 = Objects.requireNonNull(p0);
        new Object().Y = p0;
        return;
    }

    public l2(Object p0, Object p1, byte p2) {
        this.q = p2;
        this.X = p0;
        this.Y = p1;
        new Object();
        return;
    }

    public final void run() {
        if (this.X.a == null || this.X.a == 0) {
            // jump to target [offset 5]
        }
        this.X.a.c(this.Y);
        return;
        int var6 = Log.v("FA", "[sgtm] AppMeasurementJobService processed last Scion upload request.");
        this.X.a.c(this.Y);
        return;
        l1 var9 = this.Y.q.q();
        String var10 = var9.o();
        long var11 = this.Y.q.Z.p(var10, a1.d0);
        Long var12 = Long.valueOf(var11, this.Y.q.Z);
        this.X.set(var12);
        this.X.notify();
        return;
        this.X.notify();
        throw this.X;
        throw this.X;
        d3.m(this.Y.X.a.p0);
        this.Y.X.a.p0.i();
        new Bundle();
        new Bundle().putString("package_name", this.Y.q);
        Bundle var23 = this.X.p0(new Bundle());
        if (var23 != null && var23 != 0) {
            // jump to target [offset 32]
        }
        d3.m(this.Y.X.a.o0);
        this.Y.X.a.o0.o0.a("Install Referrer Service returned a null response");
        d3.m(this.Y.X.a.o0);
        String var30 = this.Y.X.a.o0.o0.getMessage();
        this.Y.X.a.o0.o0.b(var30, "Exception occurred while retrieving the Install Referrer");
        d3.m(this.Y.X.a.p0);
        this.Y.X.a.p0.i();
        new IllegalStateException("Unexpected call on client side");
        throw new IllegalStateException("Unexpected call on client side");
    }
}
