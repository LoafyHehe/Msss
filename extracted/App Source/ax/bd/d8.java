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
        if (var2 < var1) {
            int var3 = p0.readInt();
            if (((char) var3) != 1) {
                if (((char) var3) != 2) {
                    if (((char) var3) != 3) {
                        b.m(p0, var3);
                        continue;
                    }
                    int var4 = b.j(p0, var3);
                    continue;
                }
                long var5 = b.k(p0, var3);
                continue;
            }
            String var6 = b.c(p0, var3);
            continue;
        }
        b.g(p0, var1);
        c8 var7 = new c8(0, null, 0L);
        return var7;
    }

    public final Object[] newArray(int p0) {
        return new c8[p0];
    }
}
