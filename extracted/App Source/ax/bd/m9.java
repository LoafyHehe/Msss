// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.m9 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.os.Parcel;

public final class m9 implements Parcelable$Creator {

    public final Object createFromParcel(Parcel p0) {
        int var1 = b.n(p0);
        int var2 = p0.dataPosition();
        if (var2 < var1) {
            int var3 = p0.readInt();
            switch (r4) { /* cases omitted */ }
            b.m(p0, var3);
            continue;
            int var4 = b.j(p0, var3);
            continue;
            long var5 = b.k(p0, var3);
            continue;
            String var6 = b.c(p0, var5);
            continue;
            String var7 = b.c(p0, var6);
            continue;
            long var8 = b.k(p0, var6);
            continue;
            int var9 = b.j(p0, var8);
            continue;
            String var10 = b.c(p0, var8);
            continue;
            int var11 = b.j(p0, var10);
            continue;
            long var12 = b.k(p0, var11);
            continue;
            boolean var13 = b.h(p0, var12);
            continue;
            String var14 = b.c(p0, var12);
            continue;
            String var15 = b.c(p0, var12);
            continue;
            String var16 = b.c(p0, var15);
            continue;
            ArrayList var17 = b.d(p0, var16);
            continue;
            long var18 = b.k(p0, var16);
            continue;
            int var19 = b.l(p0, var18);
            if (var19 == 0) {
                continue;
            }
            b.o(p0, var19, 4);
            int var20 = p0.readInt();
            if (var20 != 0) {
            } else {
            }
            Boolean var21 = Boolean.valueOf(false);
            continue;
            boolean var22 = b.h(p0, var21);
            continue;
            boolean var23 = b.h(p0, var21);
            continue;
            int var24 = b.j(p0, var21);
            continue;
            long var25 = b.k(p0, var21);
            continue;
            String var26 = b.c(p0, var25);
            continue;
            long var27 = b.k(p0, var25);
            continue;
            boolean var28 = b.h(p0, var27);
            continue;
            boolean var29 = b.h(p0, var27);
            continue;
            String var30 = b.c(p0, var27);
            continue;
            long var31 = b.k(p0, var27);
            continue;
            long var32 = b.k(p0, var31);
            continue;
            String var33 = b.c(p0, var32);
            continue;
            String var34 = b.c(p0, var32);
            continue;
            String var35 = b.c(p0, var32);
            continue;
            String var36 = b.c(p0, var32);
            continue;
        }
        b.g(p0, var1);
        l9 var37 = new l9(null, null, null, null, 0L, r17, 0L, r19, false, 1, null, -2147483648L, r24, false, 0L, r27, 0, 1, null, null, 0L, r33, 0, "", "", 0, 0, 0L, r40, 100, "", 0, 0L, r45, 0, "", 0L, r49, 0);
        return var37;
    }

    public final Object[] newArray(int p0) {
        return new l9[p0];
    }
}
