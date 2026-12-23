// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ic.p (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ic;

import android.os.Parcel;

public final class p implements Parcelable$Creator {

    public final Object createFromParcel(Parcel p0) {
        int var1 = b.n(p0);
        int var2 = p0.dataPosition();
        if (var2 >= var1) {
            // jump to target [offset 29]
        }
        int var6 = p0.readInt();
        if (r4 == 1) {
            // jump to target [offset 16]
        }
        if (r4 == 2) {
            // jump to target [offset 6]
        }
        b.m(p0, var6);
        ArrayList var14 = b.f(p0, var6, i.CREATOR);
        int var15 = b.j(p0, var6);
        b.g(p0, var1);
        new n(var15, var14);
        return new n(var15, var14);
    }

    public final Object[] newArray(int p0) {
        return new n[p0];
    }
}
