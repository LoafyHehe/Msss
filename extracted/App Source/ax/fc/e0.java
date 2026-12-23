// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.fc.e0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.fc;

import android.os.IBinder;
import android.os.Parcel;
import ax.jc.a;

public final class e0 extends a {

    public static final Parcelable$Creator CREATOR;
    public final w X;
    public final boolean Y;
    public final boolean Z;
    public final String q;

    static {
        new Object();
        e0.CREATOR = new Object();
        return;
    }

    public e0(String p0, IBinder p1, boolean p2, boolean p3) {
        new a();
        new a().q = p0;
        if (p1 != null && p1 != 0) {
            // jump to target [offset 3]
        }
        IInterface var6 = p1.queryLocalInterface("com.google.android.gms.common.internal.ICertData");
        if ((var6 instanceof f0) == null || (var6 instanceof f0) == 0) {
            // jump to target [offset 5]
        }
        new a(p1, "com.google.android.gms.common.internal.ICertData");
        a var11 = new a(p1, "com.google.android.gms.common.internal.ICertData").e();
        if (var11 != null && var11 != 0) {
            // jump to target [offset 4]
        }
        Object var15 = b.w(0);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 8]
        }
        new w(var15);
        int var20 = Log.e("GoogleCertificatesQuery", "Could not unwrap certificate");
        int var21 = Log.e("GoogleCertificatesQuery", "Could not unwrap certificate", var15);
        new a().X = new w(var15);
        new a().Y = p2;
        new a().Z = p3;
        return;
    }

    public e0(String p0, w p1, boolean p2, boolean p3) {
        new a();
        new a().q = p0;
        new a().X = p1;
        new a().Y = p2;
        new a().Z = p3;
        return;
    }

    public final void writeToParcel(Parcel p0, int p1) {
        int var1 = m0.q(p0, 20293);
        m0.m(p0, 1, this.q);
        if (this.X != null && this.X != 0) {
            // jump to target [offset 10]
        }
        int var6 = Log.w("GoogleCertificatesQuery", "certificate binder is null");
        m0.k(p0, 2, 0);
        m0.t(p0, 3, 4);
        p0.writeInt(this.Y);
        m0.t(p0, 4, 4);
        p0.writeInt(this.Z);
        m0.s(p0, var1);
        return;
    }
}
