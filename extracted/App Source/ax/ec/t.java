// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ec.t (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ec;

import android.os.Parcel;

public final class t implements Parcelable$Creator {

    public final Object createFromParcel(Parcel p0) {
        int var1 = b.n(p0);
        int var2 = p0.dataPosition();
        if (var2 >= var1) {
            // jump to target [offset 31]
        }
        int var6 = p0.readInt();
        if (r4 == 2) {
            // jump to target [offset 18]
        }
        if (r4 == 5) {
            // jump to target [offset 6]
        }
        b.m(p0, var6);
        Parcelable var14 = b.b(p0, var6, GoogleSignInOptions.CREATOR);
        String var15 = b.c(p0, var6);
        b.g(p0, var1);
        new SignInConfiguration(var15, var14);
        return new SignInConfiguration(var15, var14);
    }

    public final Object[] newArray(int p0) {
        return new SignInConfiguration[p0];
    }
}
