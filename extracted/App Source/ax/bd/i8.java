// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.i8 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.os.Parcel;

public final class i8 implements Parcelable$Creator {

    public final Object createFromParcel(Parcel p0) {
        int var1 = b.n(p0);
        int var2 = p0.dataPosition();
        if (var2 >= var1) {
            // jump to target [offset 69]
        }
        int var6 = p0.readInt();
        b.m(p0, var6);
        String var8 = b.c(p0, var6);
        long var9 = b.k(p0, var6);
        int var10 = b.j(p0, var9);
        Bundle var11 = b.a(p0, var10);
        String var12 = b.c(p0, var10);
        int var13 = b.l(p0, var10);
        int var14 = p0.dataPosition();
        if (var13 != null && var13 != 0) {
            // jump to target [offset 4]
        }
        byte[] var18 = p0.createByteArray();
        p0.setDataPosition(var14);
        long var20 = b.k(p0, var13);
        b.g(p0, var1);
        new h8(var20, r8, var18, var12, var11, var10, var9, r14, var8);
        return new h8(var20, r8, var18, var12, var11, var10, var9, r14, var8);
    }

    public final Object[] newArray(int p0) {
        return new h8[p0];
    }
}
