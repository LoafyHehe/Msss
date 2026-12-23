// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.fd.s (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.fd;

import java.util.concurrent.Executor;

public final class s implements y {

    public final Object X;
    public final d Y;
    public final Executor q;

    public s(Executor p0, d p1) {
        new Object();
        new Object();
        new Object().X = new Object();
        new Object().q = p0;
        new Object().Y = p1;
        return;
    }

    public final void a(i p0) {
        new a3(this, p0, 3);
        this.q.execute(new a3(this, p0, 3));
        return;
        throw p0;
    }
}
