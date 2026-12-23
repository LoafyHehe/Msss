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
        super();
        this.X = p1;
        this.Y = p0;
        return;
    }

    public l2(z5 p0, AtomicReference p1) {
        this.q = 1;
        super();
        this.X = p1;
        Object var1 = Objects.requireNonNull(p0);
        this.Y = p0;
        return;
    }

    public l2(Object p0, Object p1, byte p2) {
        this.q = p2;
        this.X = p0;
        this.Y = p1;
        super();
        return;
    }

    public final void run() {
        switch (this.q) { /* cases omitted */ }
        if (this.X.a != null) {
            this.X.a.c(this.Y);
        }
        return;
        int var1 = Log.v("FA", "[sgtm] AppMeasurementJobService processed last Scion upload request.");
        this.X.a.c(this.Y);
        return;
        l1 var2 = this.Y.q.q();
        String var3 = var2.o();
        long var4 = this.Y.q.Z.p(var3, a1.d0);
        Long var5 = Long.valueOf(var4, this.Y.q.Z);
        this.X.set(var5);
        this.X.notify();
        return;
        this.X.notify();
        throw var7;
        throw var6;
        d3.m(this.Y.X.a.p0);
        this.Y.X.a.p0.i();
        Bundle var8 = new Bundle();
        var8.putString("package_name", this.Y.q);
        Bundle var9 = this.X.p0(var8);
        if (var9 == null) {
            d3.m(this.Y.X.a.o0);
            this.Y.X.a.o0.o0.a("Install Referrer Service returned a null response");
            d3.m(this.Y.X.a.o0);
            String var11 = var10.getMessage();
            this.Y.X.a.o0.o0.b(var11, "Exception occurred while retrieving the Install Referrer");
        }
        d3.m(this.Y.X.a.p0);
        this.Y.X.a.p0.i();
        IllegalStateException var12 = new IllegalStateException("Unexpected call on client side");
        throw var12;
    }
}
