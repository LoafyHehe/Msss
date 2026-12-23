// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.e2.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.e2;

import android.content.Context;
import android.os.Handler;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.concurrent.Executor;

public abstract class a extends c {

    private Executor i;
    private a$a j;
    private a$a k;
    private long l;
    private long m;
    private Handler n;

    public a(Context p0) {
        new c(p0);
        new c(p0).m = -10000L;
        return;
    }

    public void C() {
        return;
    }

    public void D(a$a p0, Object p1) {
        this.J(p1);
        if (this.k != p0) {
            // jump to target [offset 20]
        }
        this.x();
        long var6 = SystemClock.uptimeMillis();
        this.m = var6;
        this.k = 0;
        this.g();
        this.F();
        return;
    }

    public void E(a$a p0, Object p1) {
        if (this.j == p0) {
            // jump to target [offset 6]
        }
        this.D(p0, p1);
        return;
        boolean var6 = this.l();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 6]
        }
        this.J(p1);
        return;
        this.e();
        long var13 = SystemClock.uptimeMillis();
        this.m = var13;
        this.j = 0;
        this.h(p1);
        return;
    }

    public void F() {
        if (this.k != null && this.k != 0) {
            // jump to target [offset 121]
        }
        if (this.j == null || this.j == 0) {
            // jump to target [offset 117]
        }
        if (this.j.o0 == null || this.j.o0 == 0) {
            // jump to target [offset 14]
        }
        this.j.o0 = 0;
        this.n.removeCallbacks(this.j);
        if (r5 <= 0) {
            // jump to target [offset 32]
        }
        long var15 = SystemClock.uptimeMillis();
        if (this.l >= 0) {
            // jump to target [offset 19]
        }
        this.j.o0 = 1;
        boolean var20 = this.n.postAtTime(this.j, this.m, r3);
        return;
        if (this.i != null && this.i != 0) {
            // jump to target [offset 8]
        }
        Executor var25 = this.G();
        this.i = var25;
        if (this.j.X == d$d.q) {
            // jump to target [offset 31]
        }
        int var30 = this.j.X.ordinal();
        if (var30 == this.l) {
            // jump to target [offset 17]
        }
        if (var30 == 2) {
            // jump to target [offset 8]
        }
        d.u("We should never reach this state");
        return;
        d.u("Cannot execute task: the task has already been executed (a task can be executed only once)");
        return;
        d.u("Cannot execute task: the task is already running.");
        return;
        "Cannot execute task: the task is already running.".X = d$d.X;
        2.execute("Cannot execute task: the task is already running.".q);
        return;
    }

    public Executor G() {
        return AsyncTask.THREAD_POOL_EXECUTOR;
    }

    public boolean H() {
        if (this.k == null || this.k == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public abstract Object I();

    public void J(Object p0) {
        return;
    }

    public Object K() {
        Object var1 = this.I();
        return var1;
    }

    @Deprecated
    public void i(String p0, FileDescriptor p1, PrintWriter p2, String[] p3) {
        super.i(p0, p1, p2, p3);
        if (this.j == null || this.j == 0) {
            // jump to target [offset 25]
        }
        p2.print(p0);
        p2.print("mTask=");
        p2.print(this.j);
        p2.print(" waiting=");
        p2.println(this.j.o0);
        if (this.k == null || this.k == 0) {
            // jump to target [offset 25]
        }
        p2.print(p0);
        p2.print("mCancellingTask=");
        p2.print(this.k);
        p2.print(" waiting=");
        p2.println(this.k.o0);
        if (this.k.o0 == null || this.k.o0 == 0) {
            // jump to target [offset 70]
        }
        p2.print(p0);
        p2.print("mUpdateThrottle=");
        String var23 = DateUtils.formatElapsedTime(this.l, this.k.o0);
        p2.print(var23);
        p2.print(" mLastLoadCompleteTime=");
        if (" waiting=" != null && " waiting=" != 0) {
            // jump to target [offset 5]
        }
        new StringBuilder("-");
        long var30 = SystemClock.uptimeMillis();
        String var31 = DateUtils.formatElapsedTime(var30, r3);
        StringBuilder var32 = new StringBuilder("-").append(var31);
        String var33 = new StringBuilder("-").toString();
        p2.print(var33);
        p2.println();
        return;
    }

    public boolean p() {
        if (this.j == null || this.j == 0) {
            // jump to target [offset 78]
        }
        boolean var4 = this.n();
        if (var4 != null && var4 != 0) {
            // jump to target [offset 5]
        }
        this.q();
        if (this.k == null || this.k == 0) {
            // jump to target [offset 20]
        }
        if (this.j.o0 == null || this.j.o0 == 0) {
            // jump to target [offset 13]
        }
        this.j.o0 = 0;
        this.n.removeCallbacks(this.j);
        this.j = 0;
        return 0;
        if (this.j.o0 == null || this.j.o0 == 0) {
            // jump to target [offset 14]
        }
        this.j.o0 = 0;
        this.n.removeCallbacks(this.j);
        this.j = 0;
        return 0;
        this.j.Y.set(1);
        boolean var27 = this.j.q.cancel(0);
        if (var27 == null || var27 == 0) {
            // jump to target [offset 9]
        }
        this.k = this.j;
        this.C();
        this.j = 0;
        return var27;
        return this.j;
    }

    public void r() {
        super.r();
        boolean var2 = this.d();
        new a$a(this);
        this.j = new a$a(this);
        this.F();
        return;
    }
}
