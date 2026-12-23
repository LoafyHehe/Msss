// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ec.p (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ec;

import android.os.Parcel;
import ax.tc.c;

public abstract class p extends c implements q {

    public p() {
        new c("com.google.android.gms.auth.api.signin.internal.ISignInCallbacks");
        return;
    }

    public final boolean n(int p0, Parcel p1, Parcel p2) {
        return 0;
        Parcelable var2 = d.a(p1, Status.CREATOR);
        d.b(p1);
        this.D0(var2);
        Parcelable var5 = d.a(p1, Status.CREATOR);
        d.b(p1);
        this.O0(var5);
        p2.writeNoException();
        return 1;
        Parcelable var10 = d.a(p1, GoogleSignInAccount.CREATOR);
        Parcelable var11 = d.a(p1, Status.CREATOR);
        d.b(p1);
        d.k();
        return 0;
    }
}
