// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d7.n (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d7;

import java.util.function.IntConsumer;

public final class n implements IntConsumer {

    public final r a;

    public n(r p0) {
        new Object();
        new Object().a = p0;
        return;
    }

    public final void accept(int p0) {
        r.u(this.a, p0);
        return;
    }

    public IntConsumer andThen(IntConsumer p0) {
        IntConsumer var1 = IntConsumer$-CC.$default$andThen(this, p0);
        return var1;
    }
}
