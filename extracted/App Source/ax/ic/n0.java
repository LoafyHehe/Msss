// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ic.n0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ic;

import android.os.Parcel;

public final class n0 implements Parcelable$Creator {

    public final Object createFromParcel(Parcel p0) {
        int var1 = b.n(p0);
        int var2 = p0.dataPosition();
        if (var2 >= var1) {
            // jump to target [offset 51]
        }
        int var6 = p0.readInt();
        if (r2 == 1) {
            // jump to target [offset 38]
        }
        if (r2 == 2) {
            // jump to target [offset 30]
        }
        if (r2 == 3) {
            // jump to target [offset 22]
        }
        if (r2 == 4) {
            // jump to target [offset 14]
        }
        if (r2 == 5) {
            // jump to target [offset 6]
        }
        b.m(p0, var6);
        int var23 = b.j(p0, var6);
        int var24 = b.j(p0, var6);
        boolean var25 = b.h(p0, var6);
        boolean var26 = b.h(p0, var6);
        int var27 = b.j(p0, var6);
        b.g(p0, var1);
        new m(var27, var26, var25, var24, var23);
        return new m(var27, var26, var25, var24, var23);
    }

    public final Object[] newArray(int p0) {
        return new m[p0];
    }
}
