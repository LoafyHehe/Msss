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
        if (p0 == null) {
            return null;
        }
        IInterface var1 = p0.queryLocalInterface("com.google.android.gms.measurement.internal.IMeasurementService");
        if ((var1 instanceof e1)) {
            return var1;
        }
        b1 var2 = new b1(p0);
        return var2;
    }

    public final String x() {
        return "com.google.android.gms.measurement.internal.IMeasurementService";
    }

    public final String y() {
        return "com.google.android.gms.measurement.START";
    }
}
