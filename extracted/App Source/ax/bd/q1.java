// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.q1 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.os.IBinder;
import android.os.IInterface;
import ax.ic.b;

public final class q1 extends b {

    public final int i() {
        return 12451000;
    }

    public final IInterface r(IBinder p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        IInterface var5 = 0.queryLocalInterface("com.google.android.gms.measurement.internal.IMeasurementService");
        if ((var5 instanceof e1) == null || (var5 instanceof e1) == 0) {
            // jump to target [offset 5]
        }
        return var5;
        b1 var10 = new b1(0);
        return var10;
    }

    public final String x() {
        return "com.google.android.gms.measurement.internal.IMeasurementService";
    }

    public final String y() {
        return "com.google.android.gms.measurement.START";
    }
}
