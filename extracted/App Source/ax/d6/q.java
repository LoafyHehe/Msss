// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d6.q (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d6;

import android.content.Context;
import ax.i6.b;

public final class q {

    public final i a;
    public final c b;
    public final i c;
    public final i d;

    public q(Context p0, b p1) {
        Class var1 = p0.getClass();
        Context var2 = p0.getApplicationContext();
        Class var3 = var2.getClass();
        new f(var2, p1);
        Context var5 = p0.getApplicationContext();
        Class var6 = var5.getClass();
        new f(var5, p1);
        Context var8 = p0.getApplicationContext();
        Class var9 = var8.getClass();
        if (Build$VERSION.SDK_INT < 24) {
            // jump to target [offset 8]
        }
        new l(var8, p1);
        new n(var8, p1);
        Context var15 = p0.getApplicationContext();
        Class var16 = var15.getClass();
        new f(var15, p1);
        new Object();
        new Object().a = new f(var2, p1);
        new Object().b = new f(var5, p1);
        new Object().c = new n(var8, p1);
        new Object().d = new f(var15, p1);
        return;
    }
}
