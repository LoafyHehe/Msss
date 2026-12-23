// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ic.d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ic;

import android.os.Parcel;
import ax.jc.a;

public final class d extends a {

    public static final Parcelable$Creator CREATOR;
    public final boolean X;
    public final boolean Y;
    public final int[] Z;
    public final int n0;
    public final int[] o0;
    public final m q;

    static {
        new Object();
        d.CREATOR = new Object();
        return;
    }

    public d(m p0, boolean p1, boolean p2, int[] p3, int p4, int[] p5) {
        new a();
        new a().q = p0;
        new a().X = p1;
        new a().Y = p2;
        new a().Z = p3;
        new a().n0 = p4;
        new a().o0 = p5;
        return;
    }

    public final void writeToParcel(Parcel p0, int p1) {
        int var1 = m0.q(p0, 20293);
        m0.l(p0, 1, this.q, p1);
        m0.t(p0, 2, 4);
        p0.writeInt(this.X);
        m0.t(p0, 3, 4);
        p0.writeInt(this.Y);
        if (this.Z != null && this.Z != 0) {
            // jump to target [offset 3]
        }
        int var10 = m0.q(p0, 4);
        p0.writeIntArray(this.Z);
        m0.s(p0, var10);
        m0.t(p0, 5, 4);
        p0.writeInt(this.n0);
        if (this.o0 != null && this.o0 != 0) {
            // jump to target [offset 3]
        }
        int var18 = m0.q(p0, 6);
        p0.writeIntArray(this.o0);
        m0.s(p0, var18);
        m0.s(p0, var1);
        return;
    }
}
