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
        if (var2 < var1) {
            int var3 = p0.readInt();
            if (((char) var3) != 1) {
                if (((char) var3) != 2) {
                    if (((char) var3) != 3) {
                        b.m(p0, var3);
                        continue;
                    }
                    long var4 = b.k(p0, var3);
                    continue;
                }
                int var5 = b.j(p0, var3);
                continue;
            }
            long var6 = b.k(p0, var3);
            continue;
        }
        b.g(p0, var1);
        f var7 = new f(0L, 0, 0L);
        return var7;
    }

    public final Object[] newArray(int p0) {
        return new f[p0];
    }
}
