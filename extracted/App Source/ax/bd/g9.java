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
        if (p0.Z == null) {
        } else {
            m0.t(p1, 4, 8);
            long var2 = p0.Z.longValue();
            p1.writeLong(var2, p0.Y);
        }
        m0.m(p1, 6, p0.n0);
        m0.m(p1, 7, p0.o0);
        if (p0.p0 == null) {
        } else {
            m0.t(p1, 8, 8);
            double var3 = p0.p0.doubleValue();
            p1.writeDouble(var3, p0.o0);
        }
        m0.s(p1, var1);
        return;
    }

    public final Object createFromParcel(Parcel p0) {
        int var1 = b.n(p0);
        int var2 = p0.dataPosition();
        if (var2 < var1) {
            int var3 = p0.readInt();
            switch (r4) { /* cases omitted */ }
            b.m(p0, var3);
            continue;
            int var4 = b.l(p0, var3);
            if (var4 == 0) {
                continue;
            }
            b.o(p0, var4, 8);
            double var5 = p0.readDouble();
            Double var6 = Double.valueOf(var5, r4);
            continue;
            String var7 = b.c(p0, var6);
            continue;
            String var8 = b.c(p0, var6);
            continue;
            int var9 = b.l(p0, var6);
            if (var9 == 0) {
                continue;
            }
            b.o(p0, var9, 4);
            float var10 = p0.readFloat();
            Float var11 = Float.valueOf(var10);
            continue;
            int var12 = b.l(p0, var11);
            if (var12 == 0) {
                continue;
            }
            b.o(p0, var12, 8);
            long var13 = p0.readLong();
            Long var14 = Long.valueOf(var13, 4);
            continue;
            long var15 = b.k(p0, var14);
            continue;
            String var16 = b.c(p0, var15);
            continue;
            int var17 = b.j(p0, var15);
            continue;
        }
        b.g(p0, var1);
        f9 var18 = new f9(0, null, 0L, r10, null, null, null, null, 0);
        return var18;
    }

    public final Object[] newArray(int p0) {
        return new f9[p0];
    }
}
