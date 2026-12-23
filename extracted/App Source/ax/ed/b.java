// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ed.b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ed;

import android.content.Intent;
import android.os.Parcel;
import ax.gc.h;
import ax.jc.a;
import com.google.android.gms.common.api.Status;

public final class b extends a implements h {

    public static final Parcelable$Creator CREATOR;
    public final int X;
    public final Intent Y;
    public final int q;

    static {
        new Object();
        b.CREATOR = new Object();
        return;
    }

    public b() {
        new b(2, 0, 0);
        return;
    }

    public b(int p0, int p1, Intent p2) {
        new a();
        new a().q = p0;
        new a().X = p1;
        new a().Y = p2;
        return;
    }

    public final Status e() {
        if (this.X != null && this.X != 0) {
            // jump to target [offset 5]
        }
        return Status.n0;
        return Status.r0;
    }

    public final void writeToParcel(Parcel p0, int p1) {
        int var1 = m0.q(p0, 20293);
        m0.t(p0, 1, 4);
        p0.writeInt(this.q);
        m0.t(p0, 2, 4);
        p0.writeInt(this.X);
        m0.l(p0, 3, this.Y, p1);
        m0.s(p0, var1);
        return;
    }
}
