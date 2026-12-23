// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.f9 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.os.Parcel;
import ax.jc.a;

public final class f9 extends a {

    public static final Parcelable$Creator CREATOR;
    public final String X;
    public final long Y;
    public final Long Z;
    public final String n0;
    public final String o0;
    public final Double p0;
    public final int q;

    static {
        new Object();
        f9.CREATOR = new Object();
        return;
    }

    public f9(int p0, String p1, long p2, Long p3, Float p4, String p5, String p6, Double p7) {
        new a();
        new a().q = p0;
        new a().X = p1;
        new a().Y = p2;
        new a().Z = p3;
        if (p0 != 1) {
            // jump to target [offset 14]
        }
        if (p4 == null || p4 == 0) {
            // jump to target [offset 11]
        }
        double var12 = p4.doubleValue();
        Double var13 = Double.valueOf(var12, 1);
        new a().p0 = 0;
        new a().n0 = p5;
        new a().o0 = p6;
        return;
    }

    public f9(long p0, Object p1, String p2, String p3) {
        new a();
        k.d(p2);
        new a().q = 2;
        new a().X = p2;
        new a().Y = p0;
        new a().o0 = p3;
        if (p1 != null && p1 != 0) {
            // jump to target [offset 9]
        }
        new a().Z = 0;
        new a().p0 = 0;
        new a().n0 = 0;
        return;
        if ((p1 instanceof Long) == null || (p1 instanceof Long) == 0) {
            // jump to target [offset 11]
        }
        new a().Z = p1;
        new a().p0 = 0;
        new a().n0 = 0;
        return;
        if ((p1 instanceof String) == null || (p1 instanceof String) == 0) {
            // jump to target [offset 11]
        }
        new a().Z = 0;
        new a().p0 = 0;
        new a().n0 = p1;
        return;
        if ((p1 instanceof Double) == null || (p1 instanceof Double) == 0) {
            // jump to target [offset 11]
        }
        new a().Z = 0;
        new a().p0 = p1;
        new a().n0 = 0;
        return;
        g.l("User attribute given of un-supported type");
        throw 0;
    }

    public f9(h9 p0) {
        new f9(p0.d, r2, p0.e, p0.c, p0.b);
        return;
    }

    public final Object k() {
        if (this.Z == null || this.Z == 0) {
            // jump to target [offset 3]
        }
        return this.Z;
        if (this.p0 == null || this.p0 == 0) {
            // jump to target [offset 3]
        }
        return this.p0;
        if (this.n0 == null || this.n0 == 0) {
            // jump to target [offset 3]
        }
        return this.n0;
        return 0;
    }

    public final void writeToParcel(Parcel p0, int p1) {
        g9.a(this, p0);
        return;
    }
}
