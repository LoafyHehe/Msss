// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.k9 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.os.Bundle;
import ax.xc.o1;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;

public final class k9 implements p4 {

    public final o1 a;
    public final AppMeasurementDynamiteService b;

    public k9(AppMeasurementDynamiteService p0, o1 p1) {
        new Object();
        new Object().b = p0;
        new Object().a = p1;
        return;
    }

    public final void a(long p0, Bundle p1, String p2, String p3) {
        this.a.Z(p0, r2, p1, p2, p3);
        return;
        if (this.b.e == null || this.b.e == 0) {
            // jump to target [offset 14]
        }
        d3.m(this.b.e.o0);
        this.b.e.o0.r0.b(this.a, "Event listener threw exception");
        return;
    }
}
