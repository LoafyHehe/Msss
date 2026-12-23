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
        p1.writeLong(p0.Z);
        m0.s(p1, var1);
        return;
    }

    public final Object createFromParcel(Parcel p0) {
        int var1 = b.n(p0);
        int var2 = p0.dataPosition();
        if (var2 < var1) {
            int var3 = p0.readInt();
            if (((char) var3) != 2) {
                if (((char) var3) != 3) {
                    if (((char) var3) != 4) {
                        if (((char) var3) != 5) {
                            b.m(p0, var3);
                            continue;
                        }
                        long var4 = b.k(p0, var3);
                        continue;
                    }
                    String var5 = b.c(p0, var3);
                    continue;
                }
                Parcelable var6 = b.b(p0, var3, f0.CREATOR);
                continue;
            }
            String var7 = b.c(p0, var3);
            continue;
        }
        b.g(p0, var1);
        h0 var8 = new h0(null, null, null, 0L);
        return var8;
    }

    public final Object[] newArray(int p0) {
        return new h0[p0];
    }
}
