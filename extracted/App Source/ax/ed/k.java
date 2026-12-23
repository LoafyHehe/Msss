// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ed.k (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ed;

import android.os.Parcel;
import ax.fc.c;
import ax.ic.c0;
import ax.jc.a;

public final class k extends a {

    public static final Parcelable$Creator CREATOR;
    public final c X;
    public final c0 Y;
    public final int q;

    static {
        new Object();
        k.CREATOR = new Object();
        return;
    }

    public k(int p0, c p1, c0 p2) {
        new a();
        new a().q = p0;
        new a().X = p1;
        new a().Y = p2;
        return;
    }

    public final void writeToParcel(Parcel p0, int p1) {
        int var1 = m0.q(p0, 20293);
        m0.t(p0, 1, 4);
        p0.writeInt(this.q);
        m0.l(p0, 2, this.X, p1);
        m0.l(p0, 3, this.Y, p1);
        m0.s(p0, var1);
        return;
    }
}
