// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.i (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.os.Parcel;

public final class i implements Parcelable$Creator {

    public final Object createFromParcel(Parcel p0) {
        int var1 = b.n(p0);
        int var2 = p0.dataPosition();
        if (var2 >= var1) {
            // jump to target [offset 99]
        }
        int var6 = p0.readInt();
        b.m(p0, var6);
        Parcelable var8 = b.b(p0, var6, h0.CREATOR);
        long var9 = b.k(p0, var8);
        Parcelable var10 = b.b(p0, var9, h0.CREATOR);
        long var11 = b.k(p0, var10);
        Parcelable var12 = b.b(p0, var11, h0.CREATOR);
        String var13 = b.c(p0, var12);
        boolean var14 = b.h(p0, var13);
        long var15 = b.k(p0, var14);
        Parcelable var16 = b.b(p0, var15, f9.CREATOR);
        String var17 = b.c(p0, var16);
        String var18 = b.c(p0, var17);
        b.g(p0, var1);
        new h(var18, var17, var16, var15, r11, var14, var13, var12, var11, r16, var10, var9, r19, var8);
        return new h(var18, var17, var16, var15, r11, var14, var13, var12, var11, r16, var10, var9, r19, var8);
    }

    public final Object[] newArray(int p0) {
        return new h[p0];
    }
}
