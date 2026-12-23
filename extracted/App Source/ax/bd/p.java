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
        if (var2 < var1) {
            int var3 = p0.readInt();
            if (((char) var3) != 1) {
                b.m(p0, var3);
                continue;
            }
            Bundle var4 = b.a(p0, var3);
            continue;
        }
        b.g(p0, var1);
        o var5 = new o(null);
        return var5;
    }

    public final Object[] newArray(int p0) {
        return new o[p0];
    }
}
