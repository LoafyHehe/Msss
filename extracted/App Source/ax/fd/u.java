// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.fd.u (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.fd;

import java.util.concurrent.Executor;

public final class u implements y {

    public final Object X;
    public final e Y;
    public final Executor q;

    public u(Executor p0, e p1) {
        new Object();
        new Object();
        new Object().X = new Object();
        new Object().q = p0;
        new Object().Y = p1;
        return;
    }

    public final void a(i p0) {
        boolean var1 = p0.l();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 26]
        }
        boolean var5 = p0.j();
        if (var5 != null && var5 != 0) {
            // jump to target [offset 20]
        }
        new t(this, p0);
        this.q.execute(new t(this, p0));
        return;
        throw p0;
        return;
    }
}
