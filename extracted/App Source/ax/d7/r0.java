// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d7.r0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d7;

import ax.n.e;
import com.alphainventor.filemanager.file.k;
import java.util.List;
import java.util.function.Consumer;

public final class r0 implements Consumer {

    public final List a;
    public final e b;
    public final k c;

    public r0(e p0, k p1, List p2) {
        new Object();
        new Object().a = p2;
        new Object().b = p0;
        new Object().c = p1;
        return;
    }

    public final void accept(Object p0) {
        q1.D(this.a, this.b, this.c, p0);
        return;
    }

    public Consumer andThen(Consumer p0) {
        Consumer var1 = Consumer$-CC.$default$andThen(this, p0);
        return var1;
    }
}
