// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d7.q (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d7;

import java.util.function.Consumer;

public final class q implements Consumer {

    public final r a;

    public q(r p0) {
        new Object();
        new Object().a = p0;
        return;
    }

    public final void accept(Object p0) {
        r.s(this.a, p0);
        return;
    }

    public Consumer andThen(Consumer p0) {
        Consumer var1 = Consumer$-CC.$default$andThen(this, p0);
        return var1;
    }
}
