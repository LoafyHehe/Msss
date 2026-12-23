// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d7.f1 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d7;

import ax.n.e;
import com.alphainventor.filemanager.file.k;
import java.util.List;
import java.util.function.Consumer;

public final class f1 implements Consumer {

    public final e a;
    public final String b;
    public final k c;
    public final List d;
    public final boolean e;
    public final r f;

    public f1(e p0, String p1, k p2, List p3, boolean p4, r p5) {
        new Object();
        new Object().a = p0;
        new Object().b = p1;
        new Object().c = p2;
        new Object().d = p3;
        new Object().e = p4;
        new Object().f = p5;
        return;
    }

    public final void accept(Object p0) {
        q1.T(this.a, this.b, this.c, this.d, this.e, this.f, p0);
        return;
    }

    public Consumer andThen(Consumer p0) {
        Consumer var1 = Consumer$-CC.$default$andThen(this, p0);
        return var1;
    }
}
