// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.fd.x (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.fd;

import java.util.concurrent.Executor;

public final class x implements f, e, c, y {

    public final h X;
    public final c0 Y;
    public final Executor q;

    public x(Executor p0, h p1, c0 p2) {
        new Object();
        new Object().q = p0;
        new Object().X = p1;
        new Object().Y = p2;
        return;
    }

    public final void a(i p0) {
        new w(this, p0);
        this.q.execute(new w(this, p0));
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
