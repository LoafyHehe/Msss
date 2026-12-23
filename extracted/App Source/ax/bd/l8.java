// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.l8 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.os.Parcel;
import ax.jc.a;
import java.util.ArrayList;
import java.util.List;

public final class l8 extends a {

    public static final Parcelable$Creator CREATOR;
    public final List q;

    static {
        Object var1 = new Object();
        l8.CREATOR = var1;
        return;
    }

    public l8(ArrayList p0) {
        super();
        this.q = p0;
        return;
    }

    public final void writeToParcel(Parcel p0, int p1) {
        int var1 = m0.q(p0, 20293);
        m0.p(p0, this.q, 1);
        m0.s(p0, var1);
        return;
    }
}
