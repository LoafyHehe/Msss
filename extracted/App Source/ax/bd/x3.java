// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.x3 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import java.util.concurrent.atomic.AtomicReference;

public final class x3 implements Runnable {

    public final Object X;
    public final Object Y;
    public final byte q;

    public x3(z5 p0, AtomicReference p1) {
        this.q = 1;
        new Object();
        new Object().X = p1;
        Object var4 = Objects.requireNonNull(p0);
        new Object().Y = p0;
        return;
    }

    public x3(Object p0, Object p1, byte p2) {
        this.q = p2;
        this.X = p0;
        this.Y = p1;
        new Object();
        return;
    }

    public final void run() {
        l1 var1 = this.X.q.q();
        if (var1.z0 == null || var1.z0 == 0) {
            // jump to target [offset 9]
        }
        boolean var5 = var1.z0.equals(this.Y);
        if (var5 != null && var5 != 0) {
            // jump to target [offset 3]
        }
        var1.z0 = this.Y;
        if (1 == null || 1 == 0) {
            // jump to target [offset 9]
        }
        l1 var13 = this.X.q.q();
        var13.n();
        return;
        l1 var16 = this.Y.q.q();
        String var17 = var16.o();
        String var18 = this.Y.q.Z.o(var17, a1.c0);
        this.X.set(var18);
        this.X.notify();
        return;
        this.X.notify();
        throw this.X;
        throw this.X;
        this.X.e.A();
        this.X.e.n0(this.Y);
        return;
    }
}
