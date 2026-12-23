// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bc.e (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bc;

import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;

public final class e implements g {

    public final Account a;
    public final String b;
    public final Bundle c;
    public final Context d;

    public e(Account p0, String p1, Bundle p2, Context p3) {
        super();
        this.a = p0;
        this.b = p1;
        this.c = p2;
        this.d = p3;
        return;
    }

    public final Object a(IBinder p0) {
        if (p0 == null) {
        } else {
            IInterface var1 = p0.queryLocalInterface("com.google.android.auth.IAuthManagerService");
            if ((var1 instanceof r1)) {
            } else {
                a var2 = new a(p0, "com.google.android.auth.IAuthManagerService");
            }
        }
        Bundle var3 = var2.M(this.a, this.b, this.c);
        if (var3 != null) {
            TokenData var4 = h.c(this.d, var3);
            return var4;
        }
        e.g("Service call returned null");
        return null;
    }
}
