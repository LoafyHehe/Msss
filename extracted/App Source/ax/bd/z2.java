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
        Object var1 = new Object();
        this.r0 = var1;
        Semaphore var2 = new Semaphore(2);
        this.s0 = var2;
        PriorityBlockingQueue var3 = new PriorityBlockingQueue();
        this.n0 = var3;
        LinkedBlockingQueue var4 = new LinkedBlockingQueue();
        this.o0 = var4;
        w2 var5 = new w2(this, "Thread death: Uncaught exception on worker thread");
        this.p0 = var5;
        w2 var6 = new w2(this, "Thread death: Uncaught exception on network thread");
        this.q0 = var6;
        return;
    }

    public final void i() {
        Thread var1 = Thread.currentThread();
        if (var1 == this.Y) {
            return;
        }
        d.u("Call expected from worker thread");
        return;
    }

    public final boolean j() {
        return false;
    }

    public final void m() {
        Thread var1 = Thread.currentThread();
        if (var1 == this.Z) {
            return;
        }
        d.u("Call expected from network thread");
        return;
    }

    public final void n() {
        Thread var1 = Thread.currentThread();
        if (var1 != this.Y) {
            return;
        }
        d.u("Call not expected from worker thread");
        return;
    }

    public final boolean o() {
        Thread var1 = Thread.currentThread();
        if (var1 == this.Y) {
            return true;
        }
        return false;
    }

    public final x2 p(Callable p0) {
        this.k();
        x2 var1 = new x2(this, p0, false);
        Thread var2 = Thread.currentThread();
        if (var2 == this.Y) {
            boolean var3 = this.n0.isEmpty();
            if (!var3) {
                d3.m(this.q.o0);
                this.q.o0.r0.a("Callable skipped the worker queue.");
            }
            var1.run();
            return var1;
        }
        this.v(var1);
        return var1;
    }

    public final x2 q(Callable p0) {
        this.k();
        x2 var1 = new x2(this, p0, true);
        Thread var2 = Thread.currentThread();
        if (var2 == this.Y) {
            var1.run();
            return var1;
        }
        this.v(var1);
        return var1;
    }

    public final void r(Runnable p0) {
        this.k();
        k.g(p0);
        x2 var1 = new x2(this, p0, false, "Task exception on worker thread");
        this.v(var1);
        return;
    }

    public final Object s(AtomicReference p0, long p1, String p2, Runnable p3) {
        d3.m(this.q.p0);
        this.q.p0.r(p3);
        p0.wait(p1, r5);
        Object var1 = p0.get();
        if (var1 == null) {
            d3.m(this.q.o0);
            String var2 = "Timed out waiting for ".concat(p2);
            this.q.o0.r0.a(var2);
        }
        return var1;
        d3.m(this.q.o0);
        int var4 = p2.length();
        StringBuilder var5 = new StringBuilder((var4 + var4));
        var5.append("Interrupted waiting for ");
        var5.append(p2);
        String var6 = var5.toString();
        this.q.o0.r0.a(var6);
        return null;
        throw var3;
    }

    public final void t(Runnable p0) {
        this.k();
        x2 var1 = new x2(this, p0, true, "Task exception on worker thread");
        this.v(var1);
        return;
    }

    public final void u(Runnable p0) {
        this.k();
        x2 var1 = new x2(this, p0, false, "Task exception on network thread");
        boolean var2 = this.o0.add(var1);
        if (this.Z == null) {
            y2 var3 = new y2(this, "Measurement Network", this.o0);
            this.Z = var3;
            var3.setUncaughtExceptionHandler(this.q0);
            this.Z.start();
        } else {
            this.Z.a();
            return;
        }
        throw var4;
    }

    public final void v(x2 p0) {
        boolean var1 = this.n0.add(p0);
        if (this.Y == null) {
            y2 var2 = new y2(this, "Measurement Worker", this.n0);
            this.Y = var2;
            var2.setUncaughtExceptionHandler(this.p0);
            this.Y.start();
        } else {
            this.Y.a();
            return;
        }
        throw var3;
    }
}
