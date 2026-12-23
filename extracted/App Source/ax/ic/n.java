// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ic.n (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ic;

import android.os.Parcel;
import ax.jc.a;
import java.util.List;

public final class n extends a {

    public static final Parcelable$Creator CREATOR;
    public List X;
    public final int q;

    static {
        new Object();
        n.CREATOR = new Object();
        return;
    }

    public n(int p0, List p1) {
        new a();
        new a().q = p0;
        new a().X = p1;
        return;
    }

    public final void writeToParcel(Parcel p0, int p1) {
        int var1 = m0.q(p0, 20293);
        m0.t(p0, 1, 4);
        p0.writeInt(this.q);
        m0.p(p0, this.X, 2);
        m0.s(p0, var1);
        return;
    }
}
