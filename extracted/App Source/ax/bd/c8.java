// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.c8 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.os.Parcel;
import ax.jc.a;

public final class c8 extends a {

    public static final Parcelable$Creator CREATOR;
    public final long X;
    public final int Y;
    public final String q;

    static {
        new Object();
        c8.CREATOR = new Object();
        return;
    }

    public c8(int p0, String p1, long p2) {
        new a();
        new a().q = p1;
        new a().X = p2;
        new a().Y = p0;
        return;
    }

    public final void writeToParcel(Parcel p0, int p1) {
        int var1 = m0.q(p0, 20293);
        m0.m(p0, 1, this.q);
        m0.t(p0, 2, 8);
        p0.writeLong(this.X, 2);
        m0.t(p0, 3, 4);
        p0.writeInt(this.Y);
        m0.s(p0, var1);
        return;
    }
}
