// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.h7.c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.h7;

import android.content.Context;
import android.os.Handler;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import ax.u6.k;
import ax.w6.j;

public class c {

    private Context a;
    private Handler b;
    private b c;

    public c(Context p0) {
        new Object();
        new Object().a = p0;
        new b();
        new Object().c = new b();
        Looper var5 = new Object().c.b();
        new Handler(var5);
        new Object().b = new Handler(var5);
        return;
    }

    public static ErrnoException a(j p0, String p1) {
        if (p1 != null && p1 != 0) {
            // jump to target [offset 6]
        }
        String var4 = p0.getMessage();
        if ((p0 instanceof t) == null || (p0 instanceof t) == 0) {
            // jump to target [offset 10]
        }
        new ErrnoException(var4, OsConstants.ENOENT);
        return new ErrnoException(var4, OsConstants.ENOENT);
        if ((new ErrnoException(var4, OsConstants.ENOENT) instanceof e) == null || (new ErrnoException(var4, OsConstants.ENOENT) instanceof e) == 0) {
            // jump to target [offset 10]
        }
        new ErrnoException(var4, OsConstants.EACCES);
        return new ErrnoException(var4, OsConstants.EACCES);
        new ErrnoException(var4, OsConstants.EIO);
        return new ErrnoException(var4, OsConstants.EIO);
    }

    public ParcelFileDescriptor b(k p0, int p1) {
        o0 var1 = p0.e();
        k var2 = z.e(var1);
        boolean var3 = var2.a();
        if (var3 != null && var3 != 0) {
            // jump to target [offset 27]
        }
        boolean var7 = v.H();
        if (var7 != null && var7 != 0) {
            // jump to target [offset 9]
        }
        boolean var11 = var2.i(10000L, r2);
        if (0 == null || 0 == 0) {
            // jump to target [offset 3]
        }
        new FileNotFoundException("Network location is not connected");
        throw new FileNotFoundException("Network location is not connected");
        Object var17 = this.a.getSystemService("storage");
        new c$a(this, var2, new FileNotFoundException("Network location is not connected"), "Network location is not connected");
        ParcelFileDescriptor var19 = var17.openProxyFileDescriptor("Network location is not connected", new c$a(this, var2, new FileNotFoundException("Network location is not connected"), "Network location is not connected"), this.b);
        return var19;
    }
}
