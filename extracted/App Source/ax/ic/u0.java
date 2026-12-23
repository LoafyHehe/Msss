// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ic.u0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ic;

import android.os.Bundle;
import android.os.Parcel;
import ax.fc.e;
import ax.jc.a;

public final class u0 extends a {

    public static final Parcelable$Creator CREATOR;
    public e[] X;
    public int Y;
    public d Z;
    public Bundle q;

    static {
        new Object();
        u0.CREATOR = new Object();
        return;
    }

    public u0() {
        new a();
        return;
    }

    public final void writeToParcel(Parcel p0, int p1) {
        int var1 = m0.q(p0, 20293);
        m0.j(p0, 1, this.q);
        m0.o(p0, 2, this.X, p1);
        m0.t(p0, 3, 4);
        p0.writeInt(this.Y);
        m0.l(p0, 4, this.Z, p1);
        m0.s(p0, var1);
        return;
    }
}
