// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.gc.a$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.gc;

import android.content.Context;
import android.os.Looper;
import ax.hc.v;
import ax.ic.c;

public abstract class a$a extends a$e {

    public a$a() {
        new Object();
        return;
    }

    @Deprecated
    public a$f a(Context p0, Looper p1, c p2, Object p3, d$a p4, d$b p5) {
        a$f var1 = this.b(p0, p1, p2, p3, p4, p5);
        return var1;
    }

    public a$f b(Context p0, Looper p1, c p2, Object p3, v p4, v p5) {
        new UnsupportedOperationException("buildClient must be implemented");
        throw new UnsupportedOperationException("buildClient must be implemented");
    }
}
