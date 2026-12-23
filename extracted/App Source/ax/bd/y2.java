// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.y2 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import java.util.concurrent.BlockingQueue;

public final class y2 extends Thread {

    public final BlockingQueue X;
    public boolean Y;
    public final z2 Z;
    public final Object q;

    public y2(z2 p0, String p1, BlockingQueue p2) {
        this.Z = p0;
        new Thread();
        new Thread().Y = 0;
        k.g(p2);
        new Object();
        new Thread().q = new Object();
        new Thread().X = p2;
        new Thread().setName(p1);
        return;
    }

    public final void a() {
        this.q.notifyAll();
        return;
        throw r1;
    }

    public final void b() {
        if (this.Y != null && this.Y != 0) {
            // jump to target [offset 48]
        }
        this.Z.s0.release();
        this.Z.r0.notifyAll();
        if (this != this.Z.Y) {
            // jump to target [offset 7]
        }
        this.Z.Y = 0;
        if (this != this.Z.Z) {
            // jump to target [offset 5]
        }
        this.Z.Z = 0;
        d3.m(this.Z.q.o0);
        this.Z.q.o0.o0.a("Current scheduler thread is neither worker nor network");
        this.Y = 1;
        return;
        throw 1;
    }

    public final void run() {
        if (0 != null && 0 != 0) {
            // jump to target [offset 43]
        }
        this.Z.s0.acquire();
        d3.m(this.Z.q.o0);
        String var6 = this.getName();
        String var7 = String.valueOf(var6);
        String var8 = var7.concat(" was interrupted");
        this.Z.q.o0.r0.b(1, var8);
        int var10 = Process.myTid();
        int var11 = Process.getThreadPriority(var10);
        Object var12 = this.X.poll();
        if (var12 == null || var12 == 0) {
            // jump to target [offset 19]
        }
        if (1 == var12.X) {
            // jump to target [offset 5]
        }
        Process.setThreadPriority(var11);
        var12.run();
        Object var21 = var11.peek();
        if (var21 != null && var21 != 0) {
            // jump to target [offset 46]
        }
        Class var25 = this.Z.getClass();
        this.q.wait(30000L, r5);
        d3.m(this.Z.q.o0);
        String var28 = this.getName();
        String var29 = String.valueOf(var28);
        String var30 = var29.concat(" was interrupted");
        this.Z.q.o0.r0.b(this.Z, var30);
        Object var32 = this.X.peek();
        if (var32 != null && var32 != 0) {
            // jump to target [offset 12]
        }
        this.b();
        this.b();
        return;
        throw var11;
        throw var11;
        this.b();
        throw var11;
    }
}
