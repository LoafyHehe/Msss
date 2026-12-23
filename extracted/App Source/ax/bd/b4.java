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
        super();
        this.q = p1;
        this.X = p2;
        this.Y = p3;
        this.Z = p0;
        return;
    }

    public final void run() {
        k7 var1 = this.Z.e.o();
        var1.i();
        var1.j();
        d3.k(var1.q.r0);
        int var2 = g.b.b(var1.q.r0.q.q, 12451000);
        if (var2 != 0) {
            d3.m(var1.q.o0);
            var1.q.o0.r0.a("Not bundling data. Service unavailable or out of date");
            d3.k(var1.q.r0);
            var1.q.r0.V(this.q, new byte[0]);
            return;
        }
        y6 var3 = new y6(var1, this.X, this.Y, this.q, 0);
        var1.w(var3);
        return;
    }
}
