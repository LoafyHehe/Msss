// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bc.i (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bc;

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
            String var4 = b.c(p0, var3);
            continue;
            ArrayList var5 = b.d(p0, var3);
            continue;
            boolean var6 = b.h(p0, var3);
            continue;
            boolean var7 = b.h(p0, var3);
            continue;
            int var8 = b.l(p0, var3);
            if (var8 == 0) {
                continue;
            }
            b.o(p0, var8, 8);
            long var9 = p0.readLong();
            Long var10 = Long.valueOf(var9);
            continue;
            String var11 = b.c(p0, var10);
            continue;
            int var12 = b.j(p0, var10);
            continue;
        }
        b.g(p0, var1);
        TokenData var13 = new TokenData(0, null, null, false, false, null, null);
        return var13;
    }

    public final Object[] newArray(int p0) {
        return new TokenData[p0];
    }
}
