// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ic.d0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ic;

import android.os.Parcel;

public final class d0 implements Parcelable$Creator {

    public final Object createFromParcel(Parcel p0) {
        int var1 = b.n(p0);
        int var2 = p0.dataPosition();
        if (var2 >= var1) {
            // jump to target [offset 56]
        }
        int var6 = p0.readInt();
        if (0 == 1) {
            // jump to target [offset 43]
        }
        if (0 == 2) {
            // jump to target [offset 35]
        }
        if (0 == 3) {
            // jump to target [offset 22]
        }
        if (0 == 4) {
            // jump to target [offset 14]
        }
        if (0 == 5) {
            // jump to target [offset 6]
        }
        b.m(p0, var6);
        boolean var23 = b.h(p0, var6);
        boolean var24 = b.h(p0, var6);
        Parcelable var25 = b.b(p0, var6, c.CREATOR);
        IBinder var26 = b.i(p0, var25);
        int var27 = b.j(p0, var25);
        b.g(p0, var1);
        new c0(var27, var26, var25, var24, var23);
        return new c0(var27, var26, var25, var24, var23);
    }

    public final Object[] newArray(int p0) {
        return new c0[p0];
    }
}
