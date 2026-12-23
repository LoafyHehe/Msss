// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bc.i (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bc;

import android.os.Parcel;

public final class i implements Parcelable$Creator {

    public final Object createFromParcel(Parcel p0) {
        int var1 = b.n(p0);
        int var2 = p0.dataPosition();
        if (var2 >= var1) {
            // jump to target [offset 67]
        }
        int var6 = p0.readInt();
        b.m(p0, var6);
        String var8 = b.c(p0, var6);
        ArrayList var9 = b.d(p0, var6);
        boolean var10 = b.h(p0, var6);
        boolean var11 = b.h(p0, var6);
        int var12 = b.l(p0, var6);
        if (var12 != null && var12 != 0) {
            // jump to target [offset 4]
        }
        b.o(p0, var12, 8);
        long var17 = p0.readLong();
        Long var18 = Long.valueOf(var17, 8);
        String var19 = b.c(p0, var18);
        int var20 = b.j(p0, var18);
        b.g(p0, var1);
        new TokenData(var20, var19, var18, var11, var10, var9, var8);
        return new TokenData(var20, var19, var18, var11, var10, var9, var8);
    }

    public final Object[] newArray(int p0) {
        return new TokenData[p0];
    }
}
