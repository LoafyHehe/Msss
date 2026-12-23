// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ed.l (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ed;

import android.os.Parcel;

public final class l implements Parcelable$Creator {

    public final Object createFromParcel(Parcel p0) {
        int var1 = b.n(p0);
        int var2 = p0.dataPosition();
        if (var2 >= var1) {
            // jump to target [offset 43]
        }
        int var6 = p0.readInt();
        if (r5 == 1) {
            // jump to target [offset 30]
        }
        if (r5 == 2) {
            // jump to target [offset 18]
        }
        if (r5 == 3) {
            // jump to target [offset 6]
        }
        b.m(p0, var6);
        Parcelable var17 = b.b(p0, var6, c0.CREATOR);
        Parcelable var18 = b.b(p0, var6, c.CREATOR);
        int var19 = b.j(p0, var6);
        b.g(p0, var1);
        new k(var19, var18, var17);
        return new k(var19, var18, var17);
    }

    public final Object[] newArray(int p0) {
        return new k[p0];
    }
}
