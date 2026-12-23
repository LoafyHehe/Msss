// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ec.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ec;

import android.os.Bundle;
import android.os.Parcel;
import ax.jc.a;

public final class a extends a {

    public static final Parcelable$Creator CREATOR;
    public final int X;
    public final Bundle Y;
    public final int q;

    static {
        new Object();
        a.CREATOR = new Object();
        return;
    }

    public a(int p0, int p1, Bundle p2) {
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
        m0.t(p0, 2, 4);
        p0.writeInt(this.X);
        m0.j(p0, 3, this.Y);
        m0.s(p0, var1);
        return;
    }
}
