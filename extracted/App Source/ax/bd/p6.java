// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.p6 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import ax.xc.i1;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;

public final class p6 implements Runnable {

    public final String X;
    public final String Y;
    public final AppMeasurementDynamiteService Z;
    public final i1 q;

    public p6(AppMeasurementDynamiteService p0, i1 p1, String p2, String p3) {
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
        l9 var2 = var1.y(false);
        d7 var3 = new d7(var1, this.X, this.Y, var2, this.q);
        var1.w(var3);
        return;
    }
}
