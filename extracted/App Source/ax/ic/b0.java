// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ic.b0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ic;

import android.os.Parcel;

public final class b0 implements Parcelable$Creator {

    public final Object createFromParcel(Parcel p0) {
        int var1 = b.n(p0);
        int var2 = p0.dataPosition();
        if (var2 >= var1) {
            // jump to target [offset 51]
        }
        int var6 = p0.readInt();
        if (r6 == 1) {
            // jump to target [offset 38]
        }
        if (r6 == 2) {
            // jump to target [offset 26]
        }
        if (r6 == 3) {
            // jump to target [offset 18]
        }
        if (r6 == 4) {
            // jump to target [offset 6]
        }
        b.m(p0, var6);
        Parcelable var20 = b.b(p0, var6, GoogleSignInAccount.CREATOR);
        int var21 = b.j(p0, var6);
        Parcelable var22 = b.b(p0, var6, Account.CREATOR);
        int var23 = b.j(p0, var6);
        b.g(p0, var1);
        new a0(var23, var22, var21, var20);
        return new a0(var23, var22, var21, var20);
    }

    public final Object[] newArray(int p0) {
        return new a0[p0];
    }
}
