// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ic.a0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ic;

import android.accounts.Account;
import android.os.Parcel;
import ax.jc.a;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;

public final class a0 extends a {

    public static final Parcelable$Creator CREATOR;
    public final Account X;
    public final int Y;
    public final GoogleSignInAccount Z;
    public final int q;

    static {
        new Object();
        a0.CREATOR = new Object();
        return;
    }

    public a0(int p0, Account p1, int p2, GoogleSignInAccount p3) {
        new a();
        new a().q = p0;
        new a().X = p1;
        new a().Y = p2;
        new a().Z = p3;
        return;
    }

    public final void writeToParcel(Parcel p0, int p1) {
        int var1 = m0.q(p0, 20293);
        m0.t(p0, 1, 4);
        p0.writeInt(this.q);
        m0.l(p0, 2, this.X, p1);
        m0.t(p0, 3, 4);
        p0.writeInt(this.Y);
        m0.l(p0, 4, this.Z, p1);
        m0.s(p0, var1);
        return;
    }
}
