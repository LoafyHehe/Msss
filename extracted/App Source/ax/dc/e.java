// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.dc.e (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.dc;

import android.os.Parcel;

public final class e implements Parcelable$Creator {

    public final Object createFromParcel(Parcel p0) {
        int var1 = b.n(p0);
        int var2 = p0.dataPosition();
        if (var2 >= var1) {
            // jump to target [offset 73]
        }
        int var6 = p0.readInt();
        b.m(p0, var6);
        String var8 = b.c(p0, var6);
        ArrayList var9 = b.f(p0, var6, a.CREATOR);
        String var10 = b.c(p0, var6);
        String var11 = b.c(p0, var6);
        boolean var12 = b.h(p0, var6);
        boolean var13 = b.h(p0, var6);
        boolean var14 = b.h(p0, var6);
        Parcelable var15 = b.b(p0, var6, Account.CREATOR);
        ArrayList var16 = b.f(p0, var15, Scope.CREATOR);
        int var17 = b.j(p0, var15);
        b.g(p0, var1);
        HashMap var19 = GoogleSignInOptions.l(var9);
        new GoogleSignInOptions(var17, var16, var15, var14, var13, var12, var11, var10, var19, var8);
        return new GoogleSignInOptions(var17, var16, var15, var14, var13, var12, var11, var10, var19, var8);
    }

    public final Object[] newArray(int p0) {
        return new GoogleSignInOptions[p0];
    }
}
