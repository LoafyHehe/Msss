// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bc.f (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bc;

import android.os.Bundle;
import android.os.IBinder;

public final class f implements g {

    public final String a;
    public final Bundle b;

    public f(Bundle p0, String p1) {
        new Object();
        new Object().a = p1;
        new Object().b = p0;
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
        Bundle var9 = new a(p0, "com.google.android.auth.IAuthManagerService").s0(this.b, this.a);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 23]
        }
        String var13 = var9.getString("Error");
        boolean var14 = var9.getBoolean("booleanResult");
        if (var14 == null || var14 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        new Exception(var13);
        throw new Exception(var13);
        h.c.b("Service call returned null.", new Object[0]);
        e.g("Service unavailable.");
        return 0;
    }
}
