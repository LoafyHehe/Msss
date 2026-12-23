// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ic.f1 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ic;

import android.accounts.Account;
import ax.vc.a;

public final class f1 extends a implements h {

    public final Account b() {
        Parcel var1 = this.r();
        Parcel var2 = this.n(var1, 2);
        Parcelable var3 = e.a(var2, Account.CREATOR);
        var2.recycle();
        return var3;
    }
}
