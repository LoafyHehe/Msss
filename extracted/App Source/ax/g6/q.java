// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.g6.q (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.g6;

import ax.x5.s;
import ax.x5.y;

public final class q implements Runnable {

    public static final String Z;
    public final s X;
    public final boolean Y;
    public final y q;

    static {
        String var1 = g.g("StopWorkRunnable");
        q.Z = var1;
        return;
    }

    public q(y p0, s p1, boolean p2) {
        new Object();
        new Object().q = p0;
        new Object().X = p1;
        new Object().Y = p2;
        return;
    }

    public final void run() {
        if (this.Y == null || this.Y == 0) {
            // jump to target [offset 65]
        }
        Class var4 = this.q.f.getClass();
        g var5 = g.e();
        new StringBuilder("Processor stopping foreground work ");
        StringBuilder var7 = new StringBuilder("Processor stopping foreground work ").append(this.X.a.a);
        String var8 = new StringBuilder("Processor stopping foreground work ").toString();
        var5.a(o.v0, var8);
        Object var10 = this.q.f.o0.remove(this.X.a.a);
        if (var10 == null || var10 == 0) {
            // jump to target [offset 10]
        }
        Object var14 = this.q.f.q0.remove(this.X.a.a);
        boolean var15 = o.d(var10, this.X.a.a);
        throw var15;
        boolean var17 = this.X.a.a.f.m(this.X);
        g var18 = g.e();
        new StringBuilder("StopWorkRunnable for ");
        StringBuilder var20 = new StringBuilder("StopWorkRunnable for ").append(this.X.a.a);
        StringBuilder var21 = new StringBuilder("StopWorkRunnable for ").append("; Processor.stopWork = ");
        StringBuilder var22 = new StringBuilder("StopWorkRunnable for ").append(var17);
        String var23 = new StringBuilder("StopWorkRunnable for ").toString();
        var18.a(q.Z, var23);
        return;
    }
}
