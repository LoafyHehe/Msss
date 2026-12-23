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
        super();
        this.Y = false;
        k.g(p2);
        Object var1 = new Object();
        this.q = var1;
        this.X = p2;
        this.setName(p1);
        return;
    }

    public final void a() {
        this.q.notifyAll();
        return;
        throw var1;
    }

    public final void b() {
        if (!this.Y) {
            this.Z.s0.release();
            this.Z.r0.notifyAll();
            if (this == this.Z.Y) {
                this.Z.Y = null;
            } else {
                if (this == this.Z.Z) {
                    this.Z.Z = null;
                } else {
                    d3.m(this.Z.q.o0);
                    this.Z.q.o0.o0.a("Current scheduler thread is neither worker nor network");
                }
                this.Y = true;
                return;
            }
        }
        throw var1;
    }

    public final void run() {
        if (0 == 0) {
            this.Z.s0.acquire();
            continue;
            d3.m(this.Z.q.o0);
            String var2 = this.getName();
            String var3 = String.valueOf(var2);
            String var4 = var3.concat(" was interrupted");
            this.Z.q.o0.r0.b(var1, var4);
            continue;
        }
        int var5 = Process.myTid();
        int var6 = Process.getThreadPriority(var5);
        Object var7 = this.X.poll();
        if (var7 != null) {
            if (1 != var7.X) {
            } else {
            }
            Process.setThreadPriority(var6);
            var7.run();
            continue;
        } else {
            Object var9 = this.X.peek();
            if (var9 == null) {
                Class var10 = this.Z.getClass();
                this.q.wait(30000L, r5);
                d3.m(this.Z.q.o0);
                String var13 = this.getName();
                String var14 = String.valueOf(var13);
                String var15 = var14.concat(" was interrupted");
                this.Z.q.o0.r0.b(var12, var15);
            }
            Object var16 = this.X.peek();
            if (var16 == null) {
                this.b();
                this.b();
                return;
            } else {
                continue;
            }
            throw var17;
            throw var11;
        }
        this.b();
        throw var8;
    }
}
