// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.k8 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.os.Parcel;

public final class k8 implements Parcelable$Creator {

    public final Object createFromParcel(Parcel p0) {
        int var1 = b.n(p0);
        int var2 = p0.dataPosition();
        if (var2 < var1) {
            int var3 = p0.readInt();
            if (((char) var3) != 1) {
                b.m(p0, var3);
                continue;
            }
            int var4 = b.l(p0, var3);
            int var5 = p0.dataPosition();
            if (var4 == 0) {
                continue;
            }
            ArrayList var6 = new ArrayList();
            int var7 = p0.readInt();
            if (0 < var7) {
                int var8 = p0.readInt();
                Integer var9 = Integer.valueOf(var8);
                boolean var10 = var6.add(var9);
                continue;
            }
            p0.setDataPosition((var5 + var4));
            continue;
        }
        b.g(p0, var1);
        j8 var11 = new j8(null);
        return var11;
    }

    public final Object[] newArray(int p0) {
        return new j8[p0];
    }
}
