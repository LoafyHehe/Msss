// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.h5.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.h5;

import androidx.lifecycle.g;
import androidx.savedstate.a;
import ax.b2.f;

public final class a implements g {

    public final a q;

    public a(a p0) {
        new Object();
        new Object().q = p0;
        return;
    }

    public final void b(f p0, e$a p1) {
        if (p1 != e$a.ON_START) {
            // jump to target [offset 6]
        }
        this.q.f = 1;
        return;
        if (p1 != e$a.ON_STOP) {
            // jump to target [offset 5]
        }
        this.q.f = 0;
        return;
    }
}
