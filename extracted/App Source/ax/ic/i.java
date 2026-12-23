// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ic.i (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ic;

import android.os.Parcel;
import ax.jc.a;

public final class i extends a {

    public static final Parcelable$Creator CREATOR;
    public final int X;
    public final int Y;
    public final long Z;
    public final long n0;
    public final String o0;
    public final String p0;
    public final int q;
    public final int q0;
    public final int r0;

    static {
        new Object();
        i.CREATOR = new Object();
        return;
    }

    public i(int p0, int p1, int p2, long p3, long p4, String p5, String p6, int p7, int p8) {
        new a();
        new a().q = p0;
        new a().X = p1;
        new a().Y = p2;
        new a().Z = p3;
        new a().n0 = p4;
        new a().o0 = p5;
        new a().p0 = p6;
        new a().q0 = p7;
        new a().r0 = p8;
        return;
    }

    public final void writeToParcel(Parcel p0, int p1) {
        int var1 = m0.q(p0, 20293);
        m0.t(p0, 1, 4);
        p0.writeInt(this.q);
        m0.t(p0, 2, 4);
        p0.writeInt(this.X);
        m0.t(p0, 3, 4);
        p0.writeInt(this.Y);
        m0.t(p0, 4, 8);
        p0.writeLong(this.Z, r3);
        m0.t(p0, 5, 8);
        p0.writeLong(this.n0, r3);
        m0.m(p0, 6, this.o0);
        m0.m(p0, 7, this.p0);
        m0.t(p0, 8, 4);
        p0.writeInt(this.q0);
        m0.t(p0, 9, 4);
        p0.writeInt(this.r0);
        m0.s(p0, var1);
        return;
    }
}
