// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.o (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.os.Bundle;
import android.os.Parcel;
import ax.jc.a;

public final class o extends a {

    public static final Parcelable$Creator CREATOR;
    public final Bundle q;

    static {
        Object var1 = new Object();
        o.CREATOR = var1;
        return;
    }

    public o(Bundle p0) {
        super();
        this.q = p0;
        return;
    }

    public final void writeToParcel(Parcel p0, int p1) {
        int var1 = m0.q(p0, 20293);
        m0.j(p0, 1, this.q);
        m0.s(p0, var1);
        return;
    }
}
