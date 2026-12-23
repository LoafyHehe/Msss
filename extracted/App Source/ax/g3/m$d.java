// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.g3.m$d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.g3;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.io.IOException;

final class m$d extends Handler implements Runnable {

    private final m$e X;
    private final long Y;
    private m$b Z;
    private IOException n0;
    private int o0;
    private Thread p0;
    public final int q;
    private boolean q0;
    private boolean r0;
    final m s0;

    public m$d(m p0, Looper p1, m$e p2, m$b p3, int p4, long p5) {
        this.s0 = p0;
        new Handler(p1);
        new Handler(p1).X = p2;
        new Handler(p1).Z = p3;
        new Handler(p1).q = p4;
        new Handler(p1).Y = p5;
        return;
    }

    private void b() {
        long var1 = SystemClock.elapsedRealtime();
        Object var2 = a.e(this.Z);
        var2.u(this.X, var1, r3, r4, r5, this.o0);
        this.n0 = 0;
        d var5 = m.d(this.s0);
        m$d var6 = m.a(this.s0);
        Object var7 = a.e(var6);
        var5.execute(var7);
        return;
    }

    private void c() {
        m$d var1 = m.b(this.s0, 0);
        return;
    }

    private long d() {
        int var1 = Math.min(this.o0, 5000);
        return var1;
    }

    public void a(boolean p0) {
        this.r0 = p0;
        this.n0 = 0;
        boolean var3 = this.hasMessages(1);
        if (var3 == null || var3 == 0) {
            // jump to target [offset 14]
        }
        this.q0 = 1;
        this.removeMessages(1);
        if (p0 != null && p0 != 0) {
            // jump to target [offset 27]
        }
        boolean var12 = this.sendEmptyMessage(2);
        this.q0 = 2;
        this.X.c();
        if (this.p0 == null || this.p0 == 0) {
            // jump to target [offset 9]
        }
        this.p0.interrupt();
        if (0 == null || 0 == 0) {
            // jump to target [offset 30]
        }
        this.c();
        long var23 = SystemClock.elapsedRealtime();
        Object var24 = a.e(this.Z);
        var24.f(this.X, var23, r4, this.Y, r6, 1);
        this.Z = 0;
        return;
        throw var24;
    }

    public void e(int p0) {
        if (this.n0 == null || this.n0 == 0) {
            // jump to target [offset 8]
        }
        if (this.o0 > p0) {
            // jump to target [offset 3]
        }
        throw this.n0;
        return;
    }

    public void f(long p0) {
        m$d var1 = m.a(this.s0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 4]
        }
        a.g(0);
        m$d var6 = m.b(this.s0, this);
        if (this.s0 <= 0) {
            // jump to target [offset 6]
        }
        boolean var10 = this.sendEmptyMessageDelayed(1, p0, r6);
        return;
        this.b();
        return;
    }

    public void handleMessage(Message p0) {
        if (this.r0 == null || this.r0 == 0) {
            // jump to target [offset 4]
        }
        if (p0.what != 1) {
            // jump to target [offset 6]
        }
        this.b();
        return;
        if (p0.what == 4) {
            // jump to target [offset 141]
        }
        this.c();
        long var13 = SystemClock.elapsedRealtime();
        Object var14 = a.e(this.Z);
        if (this.q0 == null || this.q0 == 0) {
            // jump to target [offset 9]
        }
        var14.f(this.X, var13, r6, r7, r8, 0);
        return;
        if (p0.what == 2) {
            // jump to target [offset 79]
        }
        if (p0.what == 3) {
            // jump to target [offset 3]
        }
        this.n0 = p0.obj;
        this.o0 = r10;
        m$c var28 = var14.j(this.X, var13, r6, r7, r8, p0.obj, r10);
        int var29 = m$c.a(var28);
        if (var29 != 3) {
            // jump to target [offset 10]
        }
        IOException var33 = m.c(this.s0, this.n0);
        return;
        int var35 = m$c.a(this.s0);
        if (var35 == 2) {
            // jump to target [offset 35]
        }
        int var39 = m$c.a(this.s0);
        if (var39 != 1) {
            // jump to target [offset 4]
        }
        this.o0 = 1;
        long var44 = m$c.b(this.s0);
        if (this.X == null || this.X == 0) {
            // jump to target [offset 7]
        }
        long var48 = m$c.b(this.s0);
        long var49 = this.d();
        this.f(var49, 1);
        return;
        var14.s(this.X, var13, r6, r7, r8);
        return;
        s.d("LoadTask", "Unexpected exception handling load completed", var49);
        new m$h(var49);
        IOException var56 = m.c(this.s0, new m$h(var49));
        return;
        throw var49.obj;
    }

    public void run() {
        Thread var1 = Thread.currentThread();
        this.p0 = var1;
        if (this.q0 != null && this.q0 != 0) {
            // jump to target [offset 41]
        }
        Class var6 = this.X.getClass();
        String var7 = var6.getSimpleName();
        String var8 = "load:".concat(var7);
        h0.a(var8);
        this.X.b();
        h0.b();
        h0.b();
        throw this.X;
        this.p0 = 0;
        boolean var15 = Thread.interrupted();
        if (this.r0 != null && this.r0 != 0) {
            // jump to target [offset 92]
        }
        boolean var19 = this.sendEmptyMessage(2);
        return;
        throw 2;
        throw 2;
        if (this.r0 != null && this.r0 != 0) {
            // jump to target [offset 17]
        }
        s.d("LoadTask", "Unexpected error loading stream", 2);
        Message var27 = this.obtainMessage(4, 2);
        var27.sendToTarget();
        throw 2;
        if (this.r0 != null && this.r0 != 0) {
            // jump to target [offset 57]
        }
        s.d("LoadTask", "OutOfMemory error loading stream", 2);
        new m$h(2);
        Message var35 = this.obtainMessage(var27, new m$h(2));
        var35.sendToTarget();
        if (this.r0 != null && this.r0 != 0) {
            // jump to target [offset 33]
        }
        s.d("LoadTask", "Unexpected exception loading stream", var35);
        new m$h(var35);
        Message var42 = this.obtainMessage(var27, new m$h(var35));
        var42.sendToTarget();
        if (this.r0 != null && this.r0 != 0) {
            // jump to target [offset 9]
        }
        Message var47 = this.obtainMessage(var27, var42);
        var47.sendToTarget();
        return;
    }
}
