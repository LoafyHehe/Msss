// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.kc.e (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.kc;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import ax.fc.e;
import ax.hc.v;
import ax.ic.c;
import ax.ic.f;
import ax.ic.o;

public final class e extends f {

    public final o B;

    public e(Context p0, Looper p1, c p2, o p3, v p4, v p5) {
        new f(p0, p1, 270, p2, p4, p5);
        this.B = p3;
        return;
    }

    public final int i() {
        return 203400000;
    }

    public final IInterface r(IBinder p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        IInterface var5 = 0.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        if ((var5 instanceof a) == null || (var5 instanceof a) == 0) {
            // jump to target [offset 5]
        }
        return var5;
        new a(0, "com.google.android.gms.common.internal.service.IClientTelemetryService");
        return new a(0, "com.google.android.gms.common.internal.service.IClientTelemetryService");
    }

    public final e[] t() {
        return f.b;
    }

    public final Bundle u() {
        Class var1 = this.B.getClass();
        new Bundle();
        if (this.B.q == null || this.B.q == 0) {
            // jump to target [offset 7]
        }
        new Bundle().putString("api", this.B.q);
        return new Bundle();
    }

    public final String x() {
        return "com.google.android.gms.common.internal.service.IClientTelemetryService";
    }

    public final String y() {
        return "com.google.android.gms.common.telemetry.service.START";
    }

    public final boolean z() {
        return 1;
    }
}
