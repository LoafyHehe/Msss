// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.w2 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

public final class w2 implements Thread$UncaughtExceptionHandler {

    public final String a;
    public final z2 b;

    public w2(z2 p0, String p1) {
        new Object();
        new Object().b = p0;
        new Object().a = p1;
        return;
    }

    public final void uncaughtException(Thread p0, Throwable p1) {
        d3.m(this.b.q.o0);
        this.b.q.o0.o0.b(p1, this.a);
        return;
        throw this.b.q.o0.o0;
    }
}
