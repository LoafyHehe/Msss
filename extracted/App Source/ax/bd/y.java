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
        super();
        k.g(p0);
        this.a = p0;
        x var1 = new x(this, p0, 0);
        this.b = var1;
        return;
    }

    public abstract void a();

    public final void b(long p0) {
        this.c();
        if (Long.compare(p0, 0L) >= 0) {
            c var1 = this.a.g();
            Class var2 = var1.getClass();
            long var3 = System.currentTimeMillis();
            this.c = var3;
            Handler var4 = this.d();
            boolean var5 = var4.postDelayed(this.b, p0);
            if (!var5) {
                w1 var6 = this.a.b();
                Long var7 = Long.valueOf(p0);
                var6.o0.b(var7, "Failed to schedule delayed post. time");
            }
        }
        return;
    }

    public final void c() {
        this.c = 0L;
        Handler var1 = this.d();
        var1.removeCallbacks(this.b);
        return;
    }

    public final Handler d() {
        if (y.d != null) {
            return y.d;
        }
        if (y.d == null) {
            Context var1 = this.a.f();
            Looper var2 = var1.getMainLooper();
            b1 var3 = new b1(var2);
            y.d = var3;
        } else {
            return y.d;
        }
        throw var4;
    }
}
