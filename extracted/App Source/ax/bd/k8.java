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
        if (var2 >= var1) {
            // jump to target [offset 57]
        }
        int var6 = p0.readInt();
        if (r4 == 1) {
            // jump to target [offset 6]
        }
        b.m(p0, var6);
        int var11 = b.l(p0, var6);
        int var12 = p0.dataPosition();
        if (var11 != null && var11 != 0) {
            // jump to target [offset 3]
        }
        new ArrayList();
        int var17 = p0.readInt();
        if (0 >= var17) {
            // jump to target [offset 16]
        }
        int var21 = p0.readInt();
        Integer var22 = Integer.valueOf(var21);
        boolean var23 = new ArrayList().add(var22);
        p0.setDataPosition(var12);
        b.g(p0, var1);
        new j8(new ArrayList());
        return new j8(new ArrayList());
    }

    public final Object[] newArray(int p0) {
        return new j8[p0];
    }
}
