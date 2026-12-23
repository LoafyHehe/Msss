// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.fc.f0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.fc;

import android.os.Parcel;

public final class f0 implements Parcelable$Creator {

    public final Object createFromParcel(Parcel p0) {
        int var1 = b.n(p0);
        int var2 = p0.dataPosition();
        if (var2 >= var1) {
            // jump to target [offset 43]
        }
        int var6 = p0.readInt();
        if (r6 == 1) {
            // jump to target [offset 30]
        }
        if (r6 == 2) {
            // jump to target [offset 22]
        }
        if (r6 == 3) {
            // jump to target [offset 14]
        }
        if (r6 == 4) {
            // jump to target [offset 6]
        }
        b.m(p0, var6);
        boolean var20 = b.h(p0, var6);
        boolean var21 = b.h(p0, var6);
        IBinder var22 = b.i(p0, var6);
        String var23 = b.c(p0, var6);
        b.g(p0, var1);
        new e0(var23, var22, var21, var20);
        return new e0(var23, var22, var21, var20);
    }

    public final Object[] newArray(int p0) {
        return new e0[p0];
    }
}
