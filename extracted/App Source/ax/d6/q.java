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
        f var4 = new f(var2, p1);
        Context var5 = p0.getApplicationContext();
        Class var6 = var5.getClass();
        f var7 = new f(var5, p1);
        Context var8 = p0.getApplicationContext();
        Class var9 = var8.getClass();
        if (Build$VERSION.SDK_INT >= 24) {
            l var10 = new l(var8, p1);
        } else {
            n var11 = new n(var8, p1);
        }
        Context var12 = p0.getApplicationContext();
        Class var13 = var12.getClass();
        f var14 = new f(var12, p1);
        super();
        this.a = var4;
        this.b = var7;
        this.c = var11;
        this.d = var14;
        return;
    }
}
