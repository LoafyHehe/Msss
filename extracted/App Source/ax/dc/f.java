// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.dc.f (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.dc;

import android.os.Parcel;

public final class f implements Parcelable$Creator {

    public final Object createFromParcel(Parcel p0) {
        int var1 = b.n(p0);
        int var2 = p0.dataPosition();
        if (var2 >= var1) {
            // jump to target [offset 40]
        }
        int var6 = p0.readInt();
        if (r5 == 4) {
            // jump to target [offset 27]
        }
        if (r5 == 7) {
            // jump to target [offset 15]
        }
        if (r5 == 8) {
            // jump to target [offset 6]
        }
        b.m(p0, var6);
        String var17 = b.c(p0, var6);
        Parcelable var18 = b.b(p0, var6, GoogleSignInAccount.CREATOR);
        String var19 = b.c(p0, var6);
        b.g(p0, var1);
        new SignInAccount(var19, var18, var17);
        return new SignInAccount(var19, var18, var17);
    }

    public final Object[] newArray(int p0) {
        return new SignInAccount[p0];
    }
}
