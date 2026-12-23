// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.h (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.os.Parcel;
import ax.jc.a;

public final class h extends a {

    public static final Parcelable$Creator CREATOR;
    public String X;
    public f9 Y;
    public long Z;
    public boolean n0;
    public String o0;
    public final h0 p0;
    public String q;
    public long q0;
    public h0 r0;
    public final long s0;
    public final h0 t0;

    static {
        Object var1 = new Object();
        h.CREATOR = var1;
        return;
    }

    public h(h p0) {
        super();
        k.g(p0);
        this.q = p0.q;
        this.X = p0.X;
        this.Y = p0.Y;
        this.Z = p0.Z;
        this.n0 = p0.n0;
        this.o0 = p0.o0;
        this.p0 = p0.p0;
        this.q0 = p0.q0;
        this.r0 = p0.r0;
        this.s0 = p0.s0;
        this.t0 = p0.t0;
        return;
    }

    public h(String p0, String p1, f9 p2, long p3, boolean p4, String p5, h0 p6, long p7, h0 p8, long p9, h0 p10) {
        super();
        this.q = p0;
        this.X = p1;
        this.Y = p2;
        this.Z = p3;
        this.n0 = p4;
        this.o0 = p5;
        this.p0 = p6;
        this.q0 = p7;
        this.r0 = p8;
        this.s0 = p9;
        this.t0 = p10;
        return;
    }

    public final void writeToParcel(Parcel p0, int p1) {
        int var1 = m0.q(p0, 20293);
        m0.m(p0, 2, this.q);
        m0.m(p0, 3, this.X);
        m0.l(p0, 4, this.Y, p1);
        m0.t(p0, 5, 8);
        p0.writeLong(this.Z, r4);
        m0.t(p0, 6, 4);
        p0.writeInt(this.n0);
        m0.m(p0, 7, this.o0);
        m0.l(p0, 8, this.p0, p1);
        m0.t(p0, 9, 8);
        p0.writeLong(this.q0, this.o0);
        m0.l(p0, 10, this.r0, p1);
        m0.t(p0, 11, 8);
        p0.writeLong(this.s0, this.r0);
        m0.l(p0, 12, this.t0, p1);
        m0.s(p0, var1);
        return;
    }
}
