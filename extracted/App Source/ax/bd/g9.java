// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.g9 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.os.Parcel;

public final class g9 implements Parcelable$Creator {

    public static void a(f9 p0, Parcel p1) {
        int var1 = m0.q(p1, 20293);
        m0.t(p1, 1, 4);
        p1.writeInt(p0.q);
        m0.m(p1, 2, p0.X);
        m0.t(p1, 3, 8);
        p1.writeLong(p0.Y, r5);
        if (p0.Z != null && p0.Z != 0) {
            // jump to target [offset 3]
        }
        m0.t(p1, 4, 8);
        long var11 = p0.Z.longValue();
        p1.writeLong(var11, p0.Y);
        m0.m(p1, 6, p0.n0);
        m0.m(p1, 7, p0.o0);
        if (p0.p0 != null && p0.p0 != 0) {
            // jump to target [offset 3]
        }
        m0.t(p1, 8, 8);
        double var19 = p0.p0.doubleValue();
        p1.writeDouble(var19, p0.o0);
        m0.s(p1, var1);
        return;
    }

    public final Object createFromParcel(Parcel p0) {
        int var1 = b.n(p0);
        int var2 = p0.dataPosition();
        if (var2 >= var1) {
            // jump to target [offset 107]
        }
        int var6 = p0.readInt();
        b.m(p0, var6);
        int var8 = b.l(p0, var6);
        if (var8 != null && var8 != 0) {
            // jump to target [offset 4]
        }
        b.o(p0, var8, 8);
        double var13 = p0.readDouble();
        Double var14 = Double.valueOf(var13, r4);
        String var15 = b.c(p0, var14);
        String var16 = b.c(p0, var14);
        int var17 = b.l(p0, var14);
        if (var17 != null && var17 != 0) {
            // jump to target [offset 4]
        }
        b.o(p0, var17, 4);
        float var22 = p0.readFloat();
        Float var23 = Float.valueOf(var22);
        int var24 = b.l(p0, var23);
        if (var24 != null && var24 != 0) {
            // jump to target [offset 4]
        }
        b.o(p0, var24, 8);
        long var29 = p0.readLong();
        Long var30 = Long.valueOf(var29, 4);
        long var31 = b.k(p0, var30);
        String var32 = b.c(p0, var31);
        int var33 = b.j(p0, var31);
        b.g(p0, var1);
        new f9(var33, var32, var31, r10, var30, var23, var16, var15, var14);
        return new f9(var33, var32, var31, r10, var30, var23, var16, var15, var14);
    }

    public final Object[] newArray(int p0) {
        return new f9[p0];
    }
}
