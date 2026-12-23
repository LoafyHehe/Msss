// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d.b$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d;

import android.os.Binder;
import android.os.IBinder;

public abstract class b$a extends Binder implements b {

    public static b n(IBinder p0) {
        if (p0 == null) {
            return null;
        }
        IInterface var1 = p0.queryLocalInterface(b.b);
        if (var1 != null) {
            if ((var1 instanceof b)) {
                return var1;
            }
        }
        b$a$a var2 = new b$a$a(p0);
        return var2;
    }
}
