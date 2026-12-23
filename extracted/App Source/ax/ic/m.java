// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ic.m (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ic;

import android.os.Parcel;
import ax.jc.a;

public final class m extends a {

    public static final Parcelable$Creator CREATOR;
    public final boolean X;
    public final boolean Y;
    public final int Z;
    public final int n0;
    public final int q;

    static {
        new Object();
        m.CREATOR = new Object();
        return;
    }

    public m(int p0, boolean p1, boolean p2, int p3, int p4) {
        new a();
        new a().q = p0;
        new a().X = p1;
        new a().Y = p2;
        new a().Z = p3;
        new a().n0 = p4;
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
        m0.t(p0, 4, 4);
        p0.writeInt(this.Z);
        m0.t(p0, 5, 4);
        p0.writeInt(this.n0);
        m0.s(p0, var1);
        return;
    }
}
