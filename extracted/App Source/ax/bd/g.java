// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.g (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.os.Parcel;

public final class g implements Parcelable$Creator {

    public final Object createFromParcel(Parcel p0) {
        int var1 = b.n(p0);
        int var2 = p0.dataPosition();
        if (var2 >= var1) {
            // jump to target [offset 38]
        }
        int var6 = p0.readInt();
        if (r2 == 1) {
            // jump to target [offset 24]
        }
        if (r2 == 2) {
            // jump to target [offset 15]
        }
        if (r2 == 3) {
            // jump to target [offset 6]
        }
        b.m(p0, var6);
        long var17 = b.k(p0, var6);
        int var18 = b.j(p0, var17);
        long var19 = b.k(p0, var18);
        b.g(p0, var1);
        new f(var19, r6, var18, var17, r9);
        return new f(var19, r6, var18, var17, r9);
    }

    public final Object[] newArray(int p0) {
        return new f[p0];
    }
}
