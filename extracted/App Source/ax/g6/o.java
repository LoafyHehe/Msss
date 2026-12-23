// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.g6.o (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.g6;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;

public final class o implements Executor {

    public final Executor X;
    public Runnable Y;
    public final Object Z;
    public final ArrayDeque q;

    public o(Executor p0) {
        new Object();
        new Object().X = p0;
        new ArrayDeque();
        new Object().q = new ArrayDeque();
        new Object();
        new Object().Z = new Object();
        return;
    }

    public final boolean a() {
        boolean var1 = this.q.isEmpty();
        return var1;
        throw var1;
    }

    public final void b() {
        Object var1 = this.q.poll();
        this.Y = var1;
        if (var1 == null || var1 == 0) {
            // jump to target [offset 7]
        }
        this.X.execute(var1);
        return;
    }

    public final void execute(Runnable p0) {
        new o$a(this, p0);
        boolean var2 = this.q.add(new o$a(this, p0));
        if (this.Y != null && this.Y != 0) {
            // jump to target [offset 8]
        }
        this.b();
        return;
        throw this.Y;
    }
}
