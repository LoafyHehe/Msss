// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c9.d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c9;

import android.graphics.drawable.Drawable;
import android.os.Handler;
import ax.d9.d;
import ax.e9.b;
import java.util.concurrent.TimeUnit;

public class d implements a, Runnable {

    private static final d$a t0;
    private final int X;
    private final int Y;
    private final boolean Z;
    private final d$a n0;
    private Object o0;
    private b p0;
    private final Handler q;
    private boolean q0;
    private boolean r0;
    private boolean s0;

    static {
        new d$a();
        d.t0 = new d$a();
        return;
    }

    public d(Handler p0, int p1, int p2) {
        new d(p0, p1, p2, 1, d.t0);
        return;
    }

    public d(Handler p0, int p1, int p2, boolean p3, d$a p4) {
        new Object();
        new Object().q = p0;
        new Object().X = p1;
        new Object().Y = p2;
        new Object().Z = p3;
        new Object().n0 = p4;
        return;
    }

    private void m() {
        boolean var1 = this.q.post(this);
        return;
    }

    private Object n(Long p0) {
        if (this.Z == null || this.Z == 0) {
            // jump to target [offset 15]
        }
        boolean var4 = this.isDone();
        if (var4 != null && var4 != 0) {
            // jump to target [offset 9]
        }
        i.a();
        if (this.q0 != null && this.q0 != 0) {
            // jump to target [offset 107]
        }
        if (this.s0 != null && this.s0 != 0) {
            // jump to target [offset 90]
        }
        if (this.r0 == null || this.r0 == 0) {
            // jump to target [offset 6]
        }
        return this.o0;
        if (this.o0 != null && this.o0 != 0) {
            // jump to target [offset 8]
        }
        this.n0.b(this, 0L, r1);
        long var23 = this.n0.longValue();
        if (r4 <= 0) {
            // jump to target [offset 11]
        }
        long var27 = this.n0.longValue();
        this.n0.b(this, var27, var23);
        boolean var29 = Thread.interrupted();
        if (var29 != null && var29 != 0) {
            // jump to target [offset 43]
        }
        if (this.s0 != null && this.s0 != 0) {
            // jump to target [offset 26]
        }
        if (this.q0 != null && this.q0 != 0) {
            // jump to target [offset 16]
        }
        if (this.r0 == null || this.r0 == 0) {
            // jump to target [offset 6]
        }
        return this.o0;
        new TimeoutException();
        throw new TimeoutException();
        new CancellationException();
        throw new CancellationException();
        new IllegalStateException("Load failed");
        new ExecutionException(new IllegalStateException("Load failed"));
        throw new ExecutionException(new IllegalStateException("Load failed"));
        new InterruptedException();
        throw new InterruptedException();
        new IllegalStateException("Load failed");
        new ExecutionException(new IllegalStateException("Load failed"));
        throw new ExecutionException(new IllegalStateException("Load failed"));
        new CancellationException();
        throw new CancellationException();
        throw new CancellationException();
    }

    public void a() {
        return;
    }

    public void b(d p0) {
        p0.c(this.X, this.Y);
        return;
    }

    public boolean cancel(boolean p0) {
        boolean var1 = this.isDone();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 5]
        }
        return 0;
        this.q0 = 1;
        this.n0.a(this);
        if (0 == null || 0 == 0) {
            // jump to target [offset 8]
        }
        this.m();
        return 1;
        throw 0;
    }

    public void d() {
        return;
    }

    public void e(Drawable p0) {
        this.s0 = 1;
        this.n0.a(this);
        return;
        throw this.n0;
    }

    public void f(d p0) {
        return;
    }

    public void g(Drawable p0) {
        return;
    }

    public Object get() {
        Object var1 = this.n(0);
        return var1;
        new AssertionError(var1);
        throw new AssertionError(var1);
    }

    public Object get(long p0, TimeUnit p1) {
        long var1 = p1.toMillis(p0, r2);
        Long var2 = Long.valueOf(var1, r2);
        Object var3 = this.n(var2);
        return var3;
    }

    public void h(b p0) {
        this.p0 = p0;
        return;
    }

    public b i() {
        return this.p0;
    }

    public boolean isCancelled() {
        return this.q0;
        throw this.q0;
    }

    public boolean isDone() {
        if (this.q0 != null && this.q0 != 0) {
            // jump to target [offset 11]
        }
        if (this.r0 == null || this.r0 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        throw 1;
    }

    public void j(Drawable p0) {
        return;
    }

    public void k() {
        return;
    }

    public void l(Object p0, b p1) {
        this.r0 = 1;
        this.o0 = p0;
        this.n0.a(this);
        return;
        throw this.n0;
    }

    public void run() {
        if (this.p0 == null || this.p0 == 0) {
            // jump to target [offset 8]
        }
        this.p0.clear();
        this.p0 = 0;
        return;
    }
}
