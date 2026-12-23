// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.m8 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.os.Parcel;

public final class m8 implements Parcelable$Creator {

    public final Object createFromParcel(Parcel p0) {
        int var1 = b.n(p0);
        int var2 = p0.dataPosition();
        if (var2 < var1) {
            int var3 = p0.readInt();
            if (((char) var3) != 1) {
                b.m(p0, var3);
                continue;
            }
            ArrayList var4 = b.f(p0, var3, h8.CREATOR);
            continue;
        }
        b.g(p0, var1);
        l8 var5 = new l8(null);
        return var5;
    }

    public final Object[] newArray(int p0) {
        return new l8[p0];
    }
}
