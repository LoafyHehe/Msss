// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ic.w0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ic;

import android.os.Parcel;

public final class w0 implements Parcelable$Creator {

    public final Object createFromParcel(Parcel p0) {
        int var1 = b.n(p0);
        int var2 = p0.dataPosition();
        if (var2 >= var1) {
            // jump to target [offset 81]
        }
        int var6 = p0.readInt();
        b.m(p0, var6);
        int var8 = b.l(p0, var6);
        int var9 = p0.dataPosition();
        if (var8 != null && var8 != 0) {
            // jump to target [offset 4]
        }
        int[] var13 = p0.createIntArray();
        p0.setDataPosition(var9);
        int var15 = b.j(p0, var8);
        int var16 = b.l(p0, var8);
        int var17 = p0.dataPosition();
        if (var16 != null && var16 != 0) {
            // jump to target [offset 4]
        }
        int[] var21 = p0.createIntArray();
        p0.setDataPosition(var17);
        boolean var23 = b.h(p0, var16);
        boolean var24 = b.h(p0, var16);
        Parcelable var25 = b.b(p0, var16, m.CREATOR);
        b.g(p0, var1);
        new d(var25, var24, var23, var21, var15, var13);
        return new d(var25, var24, var23, var21, var15, var13);
    }

    public final Object[] newArray(int p0) {
        return new d[p0];
    }
}
