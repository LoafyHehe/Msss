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
        d$a var1 = new d$a();
        d.t0 = var1;
        return;
    }

    public d(Handler p0, int p1, int p2) {
        this(p0, p1, p2, true, d.t0);
        return;
    }

    public d(Handler p0, int p1, int p2, boolean p3, d$a p4) {
        super();
        this.q = p0;
        this.X = p1;
        this.Y = p2;
        this.Z = p3;
        this.n0 = p4;
        return;
    }

    private void m() {
        boolean var1 = this.q.post(this);
        return;
    }

    private Object n(Long p0) {
        if (this.Z) {
            boolean var1 = this.isDone();
            if (!var1) {
                i.a();
            } else {
                if (!this.q0) {
                    if (!this.s0) {
                        if (this.r0) {
                            return this.o0;
                        }
                        if (p0 == null) {
                            this.n0.b(this, 0L, r1);
                        } else {
                            long var3 = p0.longValue();
                            if (r4 > 0) {
                                long var4 = p0.longValue();
                                this.n0.b(this, var4, var3);
                            }
                        }
                        boolean var5 = Thread.interrupted();
                        if (!var5) {
                            if (!this.s0) {
                                if (this.q0) { break; }
                                if (!this.r0) { break; }
                                return this.o0;
                                TimeoutException var6 = new TimeoutException();
                                throw var6;
                                CancellationException var7 = new CancellationException();
                                throw var7;
                            }
                            IllegalStateException var8 = new IllegalStateException("Load failed");
                            ExecutionException var9 = new ExecutionException(var8);
                            throw var9;
                        }
                        InterruptedException var10 = new InterruptedException();
                        throw var10;
                    }
                    IllegalStateException var11 = new IllegalStateException("Load failed");
                    ExecutionException var12 = new ExecutionException(var11);
                    throw var12;
                }
                CancellationException var13 = new CancellationException();
                throw var13;
            }
        }
        throw var2;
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
        if (var1) {
            return false;
        }
        this.q0 = true;
        this.n0.a(this);
        if (p0) {
            this.m();
        } else {
            return true;
        }
        throw var2;
    }

    public void d() {
        return;
    }

    public void e(Drawable p0) {
        this.s0 = true;
        this.n0.a(this);
        return;
        throw var1;
    }

    public void f(d p0) {
        return;
    }

    public void g(Drawable p0) {
        return;
    }

    public Object get() {
        Object var1 = this.n(null);
        return var1;
        AssertionError var3 = new AssertionError(var2);
        throw var3;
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
        throw var1;
    }

    public boolean isDone() {
        if (!this.q0) {
            if (this.r0) {
            } else {
            }
        }
        return true;
        throw var1;
    }

    public void j(Drawable p0) {
        return;
    }

    public void k() {
        return;
    }

    public void l(Object p0, b p1) {
        this.r0 = true;
        this.o0 = p0;
        this.n0.a(this);
        return;
        throw var1;
    }

    public void run() {
        if (this.p0 != null) {
            this.p0.clear();
            this.p0 = null;
        }
        return;
    }
}
