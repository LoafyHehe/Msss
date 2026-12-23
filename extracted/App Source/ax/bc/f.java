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
        super();
        this.a = p1;
        this.b = p0;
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
        Bundle var3 = var2.s0(this.b, this.a);
        if (var3 != null) {
            String var4 = var3.getString("Error");
            boolean var5 = var3.getBoolean("booleanResult");
            if (var5) {
                return null;
            }
            Exception var6 = new Exception(var4);
            throw var6;
        }
        h.c.b("Service call returned null.", new Object[0]);
        e.g("Service unavailable.");
        return null;
    }
}
