// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.d8 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.os.Parcel;

public final class d8 implements Parcelable$Creator {

    public final Object createFromParcel(Parcel p0) {
        int var1 = b.n(p0);
        int var2 = p0.dataPosition();
        if (var2 >= var1) {
            // jump to target [offset 35]
        }
        int var6 = p0.readInt();
        if (r6 == 1) {
            // jump to target [offset 22]
        }
        if (r6 == 2) {
            // jump to target [offset 14]
        }
        if (r6 == 3) {
            // jump to target [offset 6]
        }
        b.m(p0, var6);
        int var17 = b.j(p0, var6);
        long var18 = b.k(p0, var6);
        String var19 = b.c(p0, var6);
        b.g(p0, var1);
        new c8(var17, var19, var18, r3);
        return new c8(var17, var19, var18, r3);
    }

    public final Object[] newArray(int p0) {
        return new c8[p0];
    }
}
