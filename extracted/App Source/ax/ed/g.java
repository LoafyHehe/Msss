// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ed.g (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ed;

import android.os.Parcel;
import ax.gc.h;
import ax.jc.a;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
import java.util.List;

public final class g extends a implements h {

    public static final Parcelable$Creator CREATOR;
    public final String X;
    public final List q;

    static {
        new Object();
        g.CREATOR = new Object();
        return;
    }

    public g(String p0, ArrayList p1) {
        new a();
        new a().q = p1;
        new a().X = p0;
        return;
    }

    public final Status e() {
        if (this.X == null || this.X == 0) {
            // jump to target [offset 5]
        }
        return Status.n0;
        return Status.r0;
    }

    public final void writeToParcel(Parcel p0, int p1) {
        int var1 = m0.q(p0, 20293);
        m0.n(p0, this.q, 1);
        m0.m(p0, 2, this.X);
        m0.s(p0, var1);
        return;
    }
}
