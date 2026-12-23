// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k.a$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k;

import android.os.Parcel;

public final class a$a implements Parcelable$Creator {

    public final Object createFromParcel(Parcel p0) {
        Class var1 = p0.getClass();
        int var2 = p0.readInt();
        int var3 = p0.readInt();
        if (var3 != null && var3 != 0) {
            // jump to target [offset 4]
        }
        Object var7 = Intent.CREATOR.createFromParcel(0);
        new a(var2, var7);
        return new a(var2, var7);
    }

    public final Object[] newArray(int p0) {
        return new a[p0];
    }
}
