// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ec.i (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ec;

import ax.gc.h;
import com.google.android.gms.common.api.Status;

public final class i extends l {

    public final h b(Status p0) {
        return p0;
    }

    public final void h(a$b p0) {
        IInterface var1 = p0.w();
        new h(this);
        Parcel var3 = Parcel.obtain();
        var3.writeInterfaceToken(var1.f);
        var3.writeStrongBinder(new h(this));
        if (p0.B != null && p0.B != 0) {
            // jump to target [offset 6]
        }
        var3.writeInt(0);
        var3.writeInt(1);
        p0.B.writeToParcel(var3, 0);
        var1.n(var3, 102);
        return;
    }
}
