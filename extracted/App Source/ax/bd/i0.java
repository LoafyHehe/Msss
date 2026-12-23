// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.i0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.os.Parcel;

public final class i0 implements Parcelable$Creator {

    public static void a(h0 p0, Parcel p1, int p2) {
        int var1 = m0.q(p1, 20293);
        m0.m(p1, 2, p0.q);
        m0.l(p1, 3, p0.X, p2);
        m0.m(p1, 4, p0.Y);
        m0.t(p1, 5, 8);
        p1.writeLong(p0.Z, r3);
        m0.s(p1, var1);
        return;
    }

    public final Object createFromParcel(Parcel p0) {
        int var1 = b.n(p0);
        int var2 = p0.dataPosition();
        if (var2 >= var1) {
            // jump to target [offset 51]
        }
        int var6 = p0.readInt();
        if (r2 == 2) {
            // jump to target [offset 37]
        }
        if (r2 == 3) {
            // jump to target [offset 24]
        }
        if (r2 == 4) {
            // jump to target [offset 15]
        }
        if (r2 == 5) {
            // jump to target [offset 6]
        }
        b.m(p0, var6);
        long var20 = b.k(p0, var6);
        String var21 = b.c(p0, var20);
        Parcelable var22 = b.b(p0, var21, f0.CREATOR);
        String var23 = b.c(p0, var22);
        b.g(p0, var1);
        new h0(var23, var22, var21, var20, r9);
        return new h0(var23, var22, var21, var20, r9);
    }

    public final Object[] newArray(int p0) {
        return new h0[p0];
    }
}
