// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.b4 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import ax.xc.i1;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;

public final class b4 implements Runnable {

    public final h0 X;
    public final String Y;
    public final AppMeasurementDynamiteService Z;
    public final i1 q;

    public b4(AppMeasurementDynamiteService p0, i1 p1, h0 p2, String p3) {
        new Object();
        new Object().q = p1;
        new Object().X = p2;
        new Object().Y = p3;
        new Object().Z = p0;
        return;
    }

    public final void run() {
        k7 var1 = this.Z.e.o();
        var1.i();
        var1.j();
        d3.k(var1.q.r0);
        int var5 = g.b.b(var1.q.r0.q.q, 12451000);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 26]
        }
        d3.m(var1.q.o0);
        var1.q.o0.r0.a("Not bundling data. Service unavailable or out of date");
        d3.k(var1.q.r0);
        var1.q.r0.V(this.q, new byte[0]);
        return;
        new y6("Not bundling data. Service unavailable or out of date", this.X, this.Y, this.q, 0);
        "Not bundling data. Service unavailable or out of date".w(new y6("Not bundling data. Service unavailable or out of date", this.X, this.Y, this.q, 0));
        return;
    }
}
