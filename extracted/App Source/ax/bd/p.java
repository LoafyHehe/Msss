// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.p (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.os.Parcel;

public final class p implements Parcelable$Creator {

    public final Object createFromParcel(Parcel p0) {
        int var1 = b.n(p0);
        int var2 = p0.dataPosition();
        if (var2 >= var1) {
            // jump to target [offset 19]
        }
        int var6 = p0.readInt();
        if (r3 == 1) {
            // jump to target [offset 6]
        }
        b.m(p0, var6);
        Bundle var11 = b.a(p0, var6);
        b.g(p0, var1);
        o var13 = new o(var11);
        return var13;
    }

    public final Object[] newArray(int p0) {
        return new o[p0];
    }
}
