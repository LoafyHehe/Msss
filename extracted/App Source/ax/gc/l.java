// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.gc.l (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.gc;

import android.os.Parcel;

public final class l implements Parcelable$Creator {

    public final Object createFromParcel(Parcel p0) {
        int var1 = b.n(p0);
        int var2 = p0.dataPosition();
        if (var2 >= var1) {
            // jump to target [offset 27]
        }
        int var6 = p0.readInt();
        if (r4 == 1) {
            // jump to target [offset 14]
        }
        if (r4 == 2) {
            // jump to target [offset 6]
        }
        b.m(p0, var6);
        String var14 = b.c(p0, var6);
        int var15 = b.j(p0, var6);
        b.g(p0, var1);
        new Scope(var15, var14);
        return new Scope(var15, var14);
    }

    public final Object[] newArray(int p0) {
        return new Scope[p0];
    }
}
