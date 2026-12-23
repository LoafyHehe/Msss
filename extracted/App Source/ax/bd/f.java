// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.f (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.os.Parcel;
import ax.jc.a;

public final class f extends a {

    public static final Parcelable$Creator CREATOR;
    public final int X;
    public final long Y;
    public final long q;

    static {
        new Object();
        f.CREATOR = new Object();
        return;
    }

    public f(long p0, int p1, long p2) {
        new a();
        new a().q = p0;
        new a().X = p1;
        new a().Y = p2;
        return;
    }

    public final void writeToParcel(Parcel p0, int p1) {
        int var1 = m0.q(p0, 20293);
        m0.t(p0, 1, 8);
        p0.writeLong(this.q, r3);
        m0.t(p0, 2, 4);
        p0.writeInt(this.X);
        m0.t(p0, 3, 8);
        p0.writeLong(this.Y, 8);
        m0.s(p0, var1);
        return;
    }
}
