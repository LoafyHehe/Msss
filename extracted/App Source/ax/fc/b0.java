// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.fc.b0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.fc;

import android.os.Parcel;

public final class b0 implements Parcelable$Creator {

    public final Object createFromParcel(Parcel p0) {
        int var1 = b.n(p0);
        int var2 = p0.dataPosition();
        if (var2 >= var1) {
            // jump to target [offset 44]
        }
        int var6 = p0.readInt();
        b.m(p0, var6);
        boolean var8 = b.h(p0, var6);
        boolean var9 = b.h(p0, var6);
        IBinder var10 = b.i(p0, var6);
        boolean var11 = b.h(p0, var6);
        boolean var12 = b.h(p0, var6);
        String var13 = b.c(p0, var6);
        b.g(p0, var1);
        new a0(var13, var12, var11, var10, var9, var8);
        return new a0(var13, var12, var11, var10, var9, var8);
    }

    public final Object[] newArray(int p0) {
        return new a0[p0];
    }
}
