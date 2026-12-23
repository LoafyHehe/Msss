// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.i8 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.os.Parcel;

public final class i8 implements Parcelable$Creator {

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
            long var5 = b.k(p0, var3);
            continue;
            int var6 = b.j(p0, var5);
            continue;
            Bundle var7 = b.a(p0, var6);
            continue;
            String var8 = b.c(p0, var6);
            continue;
            int var9 = b.l(p0, var6);
            int var10 = p0.dataPosition();
            if (var9 == 0) {
                continue;
            }
            byte[] var11 = p0.createByteArray();
            p0.setDataPosition((var10 + var9));
            continue;
            long var12 = b.k(p0, var9);
            continue;
        }
        b.g(p0, var1);
        h8 var13 = new h8(0L, null, null, null, 0, 0L, null);
        return var13;
    }

    public final Object[] newArray(int p0) {
        return new h8[p0];
    }
}
