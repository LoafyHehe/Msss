// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c3.j1 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c3;

import ax.j2.i0;
import ax.j2.v;

public final class j1 extends w {

    private final v f;

    public j1(i0 p0, v p1) {
        new w(p0);
        new w(p0).f = p1;
        return;
    }

    public i0$c o(int p0, i0$c p1, long p2) {
        i0$c var1 = super.o(p0, p1, p2, r4);
        p1.c = this.f;
        if (this.f.b == null || this.f.b == 0) {
            // jump to target [offset 5]
        }
        p1.b = 0;
        return p1;
    }
}
