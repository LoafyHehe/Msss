// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.gc.m (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.gc;

import android.os.Parcel;

public final class m implements Parcelable$Creator {

    public final Object createFromParcel(Parcel p0) {
        int var1 = b.n(p0);
        int var2 = p0.dataPosition();
        if (var2 >= var1) {
            // jump to target [offset 51]
        }
        int var6 = p0.readInt();
        if (r6 == 1) {
            // jump to target [offset 38]
        }
        if (r6 == 2) {
            // jump to target [offset 30]
        }
        if (r6 == 3) {
            // jump to target [offset 18]
        }
        if (r6 == 4) {
            // jump to target [offset 6]
        }
        b.m(p0, var6);
        Parcelable var20 = b.b(p0, var6, c.CREATOR);
        Parcelable var21 = b.b(p0, var6, PendingIntent.CREATOR);
        String var22 = b.c(p0, var6);
        int var23 = b.j(p0, var6);
        b.g(p0, var1);
        new Status(var23, var22, var21, var20);
        return new Status(var23, var22, var21, var20);
    }

    public final Object[] newArray(int p0) {
        return new Status[p0];
    }
}
