// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d7.c1 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d7;

import ax.n.e;
import java.util.function.Consumer;

public final class c1 implements Consumer {

    public final e a;
    public final String b;
    public final Runnable c;

    public c1(e p0, String p1, Runnable p2) {
        new Object();
        new Object().a = p0;
        new Object().b = p1;
        new Object().c = p2;
        return;
    }

    public final void accept(Object p0) {
        q1.C(this.a, this.b, this.c, p0);
        return;
    }

    public Consumer andThen(Consumer p0) {
        Consumer var1 = Consumer$-CC.$default$andThen(this, p0);
        return var1;
    }
}
