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
        if (var2 >= var1) {
            // jump to target [offset 21]
        }
        int var6 = p0.readInt();
        if (r3 == 1) {
            // jump to target [offset 6]
        }
        b.m(p0, var6);
        ArrayList var11 = b.f(p0, var6, h8.CREATOR);
        b.g(p0, var1);
        l8 var13 = new l8(var11);
        return var13;
    }

    public final Object[] newArray(int p0) {
        return new l8[p0];
    }
}
