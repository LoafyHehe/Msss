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
        if (var2 < var1) {
            int var3 = p0.readInt();
            switch (((char) var3)) { /* cases omitted */ }
            b.m(p0, var3);
            continue;
            Parcelable var4 = b.b(p0, var3, h0.CREATOR);
            continue;
            long var5 = b.k(p0, var4);
            continue;
            Parcelable var6 = b.b(p0, var5, h0.CREATOR);
            continue;
            long var7 = b.k(p0, var6);
            continue;
            Parcelable var8 = b.b(p0, var7, h0.CREATOR);
            continue;
            String var9 = b.c(p0, var8);
            continue;
            boolean var10 = b.h(p0, var9);
            continue;
            long var11 = b.k(p0, var10);
            continue;
            Parcelable var12 = b.b(p0, var11, f9.CREATOR);
            continue;
            String var13 = b.c(p0, var12);
            continue;
            String var14 = b.c(p0, var13);
            continue;
        }
        b.g(p0, var1);
        h var15 = new h(null, null, null, 0L, false, null, null, 0L, null, 0L, null);
        return var15;
    }

    public final Object[] newArray(int p0) {
        return new h[p0];
    }
}
