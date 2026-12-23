// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d7.m (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d7;

import java.util.function.BiConsumer;

public final class m implements BiConsumer {

    public final r a;

    public m(r p0) {
        new Object();
        new Object().a = p0;
        return;
    }

    public final void accept(Object p0, Object p1) {
        r.t(this.a, p0, p1);
        return;
    }

    public BiConsumer andThen(BiConsumer p0) {
        BiConsumer var1 = BiConsumer$-CC.$default$andThen(this, p0);
        return var1;
    }
}
