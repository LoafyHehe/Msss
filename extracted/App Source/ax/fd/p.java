// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.fd.p (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.fd;

import java.util.concurrent.Executor;

public final class p implements y {

    public final a X;
    public final c0 Y;
    public final Executor q;

    public p(Executor p0, a p1, c0 p2) {
        new Object();
        new Object().q = p0;
        new Object().X = p1;
        new Object().Y = p2;
        return;
    }

    public final void a(i p0) {
        new l5(this, p0, 2);
        this.q.execute(new l5(this, p0, 2));
        return;
    }
}
