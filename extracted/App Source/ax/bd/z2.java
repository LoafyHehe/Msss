// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.z2 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

public final class z2 extends g4 {

    public static final AtomicLong t0;
    public y2 Y;
    public y2 Z;
    public final PriorityBlockingQueue n0;
    public final LinkedBlockingQueue o0;
    public final w2 p0;
    public final w2 q0;
    public final Object r0;
    public final Semaphore s0;

    static {
        AtomicLong var1 = new AtomicLong(-9223372036854775808L, r2);
        z2.t0 = var1;
        return;
    }

    public z2(d3 p0) {
        super(p0);
        Object var2 = new Object();
        this.r0 = var2;
        Semaphore var4 = new Semaphore(2);
        this.s0 = var4;
        PriorityBlockingQueue var6 = new PriorityBlockingQueue();
        this.n0 = var6;
        LinkedBlockingQueue var8 = new LinkedBlockingQueue();
        this.o0 = var8;
        w2 var10 = new w2(this, "Thread death: Uncaught exception on worker thread");
        this.p0 = var10;
        w2 var12 = new w2(this, "Thread death: Uncaught exception on network thread");
        this.q0 = var12;
        return;
    }

    public final void i() {
        Thread var1 = Thread.currentThread();
        if (var1 != this.Y) {
            // jump to target [offset 3]
        }
        return;
        d.u("Call expected from worker thread");
        return;
    }

    public final boolean j() {
        return 0;
    }

    public final void m() {
        Thread var1 = Thread.currentThread();
        if (var1 != this.Z) {
            // jump to target [offset 3]
        }
        return;
        d.u("Call expected from network thread");
        return;
    }

    public final void n() {
        Thread var1 = Thread.currentThread();
        if (var1 == this.Y) {
            // jump to target [offset 3]
        }
        return;
        d.u("Call not expected from worker thread");
        return;
    }

    public final boolean o() {
        Thread var1 = Thread.currentThread();
        if (var1 != this.Y) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public final x2 p(Callable p0) {
        this.k();
        x2 var2 = new x2(this, p0, 0);
        Thread var3 = Thread.currentThread();
        if (var3 != this.Y) {
            // jump to target [offset 30]
        }
        boolean var7 = this.n0.isEmpty();
        if (var7 != null && var7 != 0) {
            // jump to target [offset 18]
        }
        d3.m(this.q.o0);
        this.q.o0.r0.a("Callable skipped the worker queue.");
        var2.run();
        return var2;
        this.v(var2);
        return var2;
    }

    public final x2 q(Callable p0) {
        this.k();
        x2 var2 = new x2(this, p0, 1);
        Thread var3 = Thread.currentThread();
        if (var3 != this.Y) {
            // jump to target [offset 6]
        }
        var2.run();
        return var2;
        this.v(var2);
        return var2;
    }

    public final void r(Runnable p0) {
        this.k();
        k.g(p0);
        x2 var3 = new x2(this, p0, 0, "Task exception on worker thread");
        this.v(var3);
        return;
    }

    public final Object s(AtomicReference p0, long p1, String p2, Runnable p3) {
        d3.m(this.q.p0);
        this.q.p0.r(p3);
        p0.wait(p1, r5);
        Object var4 = p0.get();
        if (var4 != null && var4 != 0) {
            // jump to target [offset 22]
        }
        d3.m(this.q.o0);
        String var9 = "Timed out waiting for ".concat(p2);
        this.q.o0.r0.a(var9);
        return var4;
        d3.m(this.q.o0);
        int var13 = p2.length();
        StringBuilder var14 = new StringBuilder(var13);
        StringBuilder var15 = var14.append("Interrupted waiting for ");
        StringBuilder var16 = var14.append(p2);
        String var17 = var14.toString();
        this.q.o0.r0.a(var17);
        return 0;
        throw this.q.o0.r0;
    }

    public final void t(Runnable p0) {
        this.k();
        x2 var2 = new x2(this, p0, 1, "Task exception on worker thread");
        this.v(var2);
        return;
    }

    public final void u(Runnable p0) {
        this.k();
        x2 var2 = new x2(this, p0, 0, "Task exception on network thread");
        boolean var3 = this.o0.add(var2);
        if (this.Z != null && this.Z != 0) {
            // jump to target [offset 24]
        }
        y2 var7 = new y2(this, "Measurement Network", this.o0);
        this.Z = var7;
        var7.setUncaughtExceptionHandler(this.q0);
        this.Z.start();
        var7.a();
        return;
        throw this.Z;
    }

    public final void v(x2 p0) {
        boolean var1 = this.n0.add(p0);
        if (this.Y != null && this.Y != 0) {
            // jump to target [offset 24]
        }
        y2 var5 = new y2(this, "Measurement Worker", this.n0);
        this.Y = var5;
        var5.setUncaughtExceptionHandler(this.p0);
        this.Y.start();
        this.Y.a();
        return;
        throw this.Y;
    }
}
