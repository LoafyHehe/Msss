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
        new Object();
        new Object().a = p0;
        new Object().b = p1;
        new Object().c = p2;
        new Object().d = p3;
        return;
    }

    public final Object a(IBinder p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 4]
        }
        IInterface var4 = p0.queryLocalInterface("com.google.android.auth.IAuthManagerService");
        if ((var4 instanceof r1) == null || (var4 instanceof r1) == 0) {
            // jump to target [offset 5]
        }
        new a(p0, "com.google.android.auth.IAuthManagerService");
        Bundle var9 = new a(p0, "com.google.android.auth.IAuthManagerService").M(this.a, this.b, this.c);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 9]
        }
        TokenData var13 = h.c(this.d, var9);
        return var13;
        e.g("Service call returned null");
        return this.d;
    }
}
