// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.hc.o0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.hc;

import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

public abstract class o0 {

    public final byte a;

    public o0(int p0) {
        new Object();
        new Object().a = p0;
        return;
    }

    public static Status e(RemoteException p0) {
        Class var1 = p0.getClass();
        String var2 = var1.getSimpleName();
        new StringBuilder(var2);
        StringBuilder var4 = new StringBuilder(var2).append(": ");
        String var5 = p0.getLocalizedMessage();
        StringBuilder var6 = new StringBuilder(var2).append(var5);
        String var7 = new StringBuilder(var2).toString();
        new Status(19, var7, 0, 0);
        return new Status(19, var7, 0, 0);
    }

    public abstract void a(Status p0);

    public abstract void b(Exception p0);

    public abstract void c(v p0);

    public abstract void d(m p0, boolean p1);
}
