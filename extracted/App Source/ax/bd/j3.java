// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.j3 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import java.util.concurrent.Callable;

public final class j3 implements Callable {

    public final String a;
    public final String b;
    public final String c;
    public final e4 d;

    public j3(e4 p0, String p1, String p2, String p3) {
        new Object();
        new Object().a = p1;
        new Object().b = p2;
        new Object().c = p3;
        new Object().d = p0;
        return;
    }

    public final Object call() {
        this.d.e.A();
        b9.T(this.d.e.Y);
        List var3 = this.d.e.Y.g0(this.a, this.b, this.c);
        return var3;
    }
}
