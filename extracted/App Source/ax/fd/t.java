// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.fd.t (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.fd;

public final class t implements Runnable {

    public final u X;
    public final i q;

    public t(u p0, i p1) {
        new Object();
        new Object().X = p0;
        new Object().q = p1;
        return;
    }

    public final void run() {
        Exception var1 = this.q.h();
        k.g(var1);
        this.X.Y.e(var1);
        return;
        throw this.X.Y;
    }
}
