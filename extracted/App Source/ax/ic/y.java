// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ic.y (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ic;

import android.os.Parcel;

public final class y implements Parcelable$Creator {

    public final Object createFromParcel(Parcel p0) {
        int var1 = b.n(p0);
        int var2 = p0.dataPosition();
        if (var2 >= var1) {
            // jump to target [offset 71]
        }
        int var6 = p0.readInt();
        b.m(p0, var6);
        int var8 = b.j(p0, var6);
        int var9 = b.j(p0, var8);
        String var10 = b.c(p0, var9);
        String var11 = b.c(p0, var10);
        long var12 = b.k(p0, var11);
        long var13 = b.k(p0, var12);
        int var14 = b.j(p0, var13);
        int var15 = b.j(p0, var14);
        int var16 = b.j(p0, var15);
        b.g(p0, var1);
        new i(var16, var15, var14, var13, r12, var12, r14, var11, var10, var9, var8);
        return new i(var16, var15, var14, var13, r12, var12, r14, var11, var10, var9, var8);
    }

    public final Object[] newArray(int p0) {
        return new i[p0];
    }
}
