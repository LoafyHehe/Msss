// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.dc.c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.dc;

import android.os.Parcel;

public final class c implements Parcelable$Creator {

    public final Object createFromParcel(Parcel p0) {
        int var1 = b.n(p0);
        int var2 = p0.dataPosition();
        if (var2 >= var1) {
            // jump to target [offset 96]
        }
        int var6 = p0.readInt();
        b.m(p0, var6);
        String var8 = b.c(p0, var6);
        String var9 = b.c(p0, var8);
        ArrayList var10 = b.f(p0, var9, Scope.CREATOR);
        String var11 = b.c(p0, var10);
        long var12 = b.k(p0, var11);
        String var13 = b.c(p0, var12);
        Parcelable var14 = b.b(p0, var13, Uri.CREATOR);
        String var15 = b.c(p0, var14);
        String var16 = b.c(p0, var15);
        String var17 = b.c(p0, var16);
        String var18 = b.c(p0, var17);
        int var19 = b.j(p0, var18);
        b.g(p0, var1);
        new GoogleSignInAccount(var19, var18, var17, var16, var15, var14, var13, var12, r15, var11, var10, var9, var8);
        return new GoogleSignInAccount(var19, var18, var17, var16, var15, var14, var13, var12, r15, var11, var10, var9, var8);
    }

    public final Object[] newArray(int p0) {
        return new GoogleSignInAccount[p0];
    }
}
