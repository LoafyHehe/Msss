// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ic.c0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ic;

import android.os.IBinder;
import android.os.Parcel;
import ax.fc.c;
import ax.jc.a;

public final class c0 extends a {

    public static final Parcelable$Creator CREATOR;
    public final IBinder X;
    public final c Y;
    public final boolean Z;
    public final boolean n0;
    public final int q;

    static {
        new Object();
        c0.CREATOR = new Object();
        return;
    }

    public c0(int p0, IBinder p1, c p2, boolean p3, boolean p4) {
        new a();
        new a().q = p0;
        new a().X = p1;
        new a().Y = p2;
        new a().Z = p3;
        new a().n0 = p4;
        return;
    }

    public final boolean equals(Object p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        if (this != p0) {
            // jump to target [offset 3]
        }
        if ((p0 instanceof c0) != null && (p0 instanceof c0) != 0) {
            // jump to target [offset 3]
        }
        boolean var10 = this.Y.equals(p0.Y);
        if (var10 == null || var10 == 0) {
            // jump to target [offset 60]
        }
        if (this.X != null && this.X != 0) {
            // jump to target [offset 4]
        }
        IInterface var17 = this.X.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
        if ((var17 instanceof h) == null || (var17 instanceof h) == 0) {
            // jump to target [offset 5]
        }
        new a(this.X, "com.google.android.gms.common.internal.IAccountAccessor");
        if (p0.X != null && p0.X != 0) {
            // jump to target [offset 3]
        }
        IInterface var25 = p0.X.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
        if ((var25 instanceof h) == null || (var25 instanceof h) == 0) {
            // jump to target [offset 5]
        }
        new a(p0.X, "com.google.android.gms.common.internal.IAccountAccessor");
        boolean var30 = j.a(new a(this.X, "com.google.android.gms.common.internal.IAccountAccessor"), new a(p0.X, "com.google.android.gms.common.internal.IAccountAccessor"));
        if (var30 == null || var30 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public final void writeToParcel(Parcel p0, int p1) {
        int var1 = m0.q(p0, 20293);
        m0.t(p0, 1, 4);
        p0.writeInt(this.q);
        m0.k(p0, 2, this.X);
        m0.l(p0, 3, this.Y, p1);
        m0.t(p0, 4, 4);
        p0.writeInt(this.Z);
        m0.t(p0, 5, 4);
        p0.writeInt(this.n0);
        m0.s(p0, var1);
        return;
    }
}
