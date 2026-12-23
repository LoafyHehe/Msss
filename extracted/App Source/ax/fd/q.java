// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.fd.q (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.fd;

import java.util.concurrent.Executor;

public final class q implements f, e, c, y {

    public final a X;
    public final c0 Y;
    public final Executor q;

    public q(Executor p0, a p1, c0 p2) {
        new Object();
        new Object().q = p0;
        new Object().X = p1;
        new Object().Y = p2;
        return;
    }

    public final void a(i p0) {
        new n3(this, p0, 3);
        this.q.execute(new n3(this, p0, 3));
        return;
    }

    public final void b(Object p0) {
        this.Y.o(p0);
        return;
    }

    public final void c() {
        this.Y.p();
        return;
    }

    public final void e(Exception p0) {
        this.Y.n(p0);
        return;
    }
}
