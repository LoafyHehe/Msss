// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ed.i (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ed;

import android.os.Parcel;
import ax.ic.a0;
import ax.jc.a;

public final class i extends a {

    public static final Parcelable$Creator CREATOR;
    public final a0 X;
    public final int q;

    static {
        new Object();
        i.CREATOR = new Object();
        return;
    }

    public i(int p0, a0 p1) {
        new a();
        new a().q = p0;
        new a().X = p1;
        return;
    }

    public final void writeToParcel(Parcel p0, int p1) {
        int var1 = m0.q(p0, 20293);
        m0.t(p0, 1, 4);
        p0.writeInt(this.q);
        m0.l(p0, 2, this.X, p1);
        m0.s(p0, var1);
        return;
    }
}
