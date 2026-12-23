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
        Object var1 = new Object();
        f9.CREATOR = var1;
        return;
    }

    public f9(int p0, String p1, long p2, Long p3, Float p4, String p5, String p6, Double p7) {
        super();
        this.q = p0;
        this.X = p1;
        this.Y = p2;
        this.Z = p3;
        if (p0 == 1) {
            if (p4 != null) {
                double var1 = p4.doubleValue();
                Double var2 = Double.valueOf(var1, 1);
            } else {
            }
        }
        this.p0 = null;
        this.n0 = p5;
        this.o0 = p6;
        return;
    }

    public f9(long p0, Object p1, String p2, String p3) {
        super();
        k.d(p2);
        this.q = 2;
        this.X = p2;
        this.Y = p0;
        this.o0 = p3;
        if (p1 == null) {
            this.Z = null;
            this.p0 = null;
            this.n0 = null;
            return;
        }
        if ((p1 instanceof Long)) {
            this.Z = p1;
            this.p0 = null;
            this.n0 = null;
            return;
        }
        if ((p1 instanceof String)) {
            this.Z = null;
            this.p0 = null;
            this.n0 = p1;
            return;
        }
        if ((p1 instanceof Double)) {
            this.Z = null;
            this.p0 = p1;
            this.n0 = null;
            return;
        }
        g.l("User attribute given of un-supported type");
        throw 0;
    }

    public f9(h9 p0) {
        this(p0.d, r2, p0.e, p0.c, p0.b);
        return;
    }

    public final Object k() {
        if (this.Z != null) {
            return this.Z;
        }
        if (this.p0 != null) {
            return this.p0;
        }
        if (this.n0 != null) {
            return this.n0;
        }
        return null;
    }

    public final void writeToParcel(Parcel p0, int p1) {
        g9.a(this, p0);
        return;
    }
}
