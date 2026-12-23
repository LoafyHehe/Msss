// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.y (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.os.Handler;
import ax.xc.b1;

public abstract class y {

    public static b1 d;
    public final h4 a;
    public final x b;
    public long c;

    public y(h4 p0) {
        new Object();
        k.g(p0);
        new Object().a = p0;
        new x(new Object(), p0, 0);
        new Object().b = new x(new Object(), p0, 0);
        return;
    }

    public abstract void a();

    public final void b(long p0) {
        this.c();
        if (r2 < 0) {
            // jump to target [offset 44]
        }
        c var5 = this.a.g();
        Class var6 = var5.getClass();
        long var7 = System.currentTimeMillis();
        this.c = var7;
        Handler var9 = this.d();
        boolean var10 = var9.postDelayed(this.b, p0, r5);
        if (var10 != null && var10 != 0) {
            // jump to target [offset 17]
        }
        w1 var14 = this.a.b();
        Long var15 = Long.valueOf(p0, r5);
        var14.o0.b(var15, "Failed to schedule delayed post. time");
        return;
    }

    public final void c() {
        this.c = 0L;
        Handler var2 = this.d();
        var2.removeCallbacks(this.b);
        return;
    }

    public final Handler d() {
        if (y.d == null || y.d == 0) {
            // jump to target [offset 5]
        }
        return y.d;
        if (y.d != null && y.d != 0) {
            // jump to target [offset 22]
        }
        Context var8 = this.a.f();
        Looper var9 = var8.getMainLooper();
        new b1(var9);
        y.d = new b1(var9);
        return y.d;
        throw y.d;
    }
}
