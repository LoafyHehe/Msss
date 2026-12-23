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
        if (var2 >= var1) {
            // jump to target [offset 235]
        }
        int var6 = p0.readInt();
        b.m(p0, var6);
        int var8 = b.j(p0, var6);
        long var9 = b.k(p0, var6);
        String var10 = b.c(p0, var9);
        String var11 = b.c(p0, var10);
        long var12 = b.k(p0, var10);
        int var13 = b.j(p0, var12);
        String var14 = b.c(p0, var12);
        int var15 = b.j(p0, var14);
        long var16 = b.k(p0, var15);
        boolean var17 = b.h(p0, var16);
        String var18 = b.c(p0, var16);
        String var19 = b.c(p0, var16);
        String var20 = b.c(p0, var19);
        ArrayList var21 = b.d(p0, var20);
        long var22 = b.k(p0, var20);
        int var23 = b.l(p0, var22);
        if (var23 != null && var23 != 0) {
            // jump to target [offset 5]
        }
        b.o(p0, var23, 4);
        int var28 = p0.readInt();
        if (var28 == null || var28 == 0) {
            // jump to target [offset 4]
        }
        Boolean var32 = Boolean.valueOf(0);
        boolean var33 = b.h(p0, var32);
        boolean var34 = b.h(p0, var32);
        int var35 = b.j(p0, var32);
        long var36 = b.k(p0, var32);
        String var37 = b.c(p0, var36);
        long var38 = b.k(p0, var36);
        boolean var39 = b.h(p0, var38);
        boolean var40 = b.h(p0, var38);
        String var41 = b.c(p0, var38);
        long var42 = b.k(p0, var38);
        long var43 = b.k(p0, var42);
        String var44 = b.c(p0, var43);
        String var45 = b.c(p0, var43);
        String var46 = b.c(p0, var43);
        String var47 = b.c(p0, var43);
        b.g(p0, var1);
        new l9(var47, var46, var45, var44, var43, r17, var42, r19, var41, var40, var39, var38, r24, var37, var36, r27, var35, var34, var33, var32, var22, r33, var21, var20, var19, var18, var17, var16, r40, var15, var14, var13, var12, r45, var11, var10, var9, r49, var8);
        return new l9(var47, var46, var45, var44, var43, r17, var42, r19, var41, var40, var39, var38, r24, var37, var36, r27, var35, var34, var33, var32, var22, r33, var21, var20, var19, var18, var17, var16, r40, var15, var14, var13, var12, r45, var11, var10, var9, r49, var8);
    }

    public final Object[] newArray(int p0) {
        return new l9[p0];
    }
}
