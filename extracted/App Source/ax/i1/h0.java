// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.i1.h0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.i1;

import ax.wp.l;
import ax.xp.k;

public final class h0 extends k implements l {

    public final m q;

    public h0(m p0) {
        this.q = p0;
        new k(1);
        return;
    }

    public final Object invoke(Object p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 12]
        }
        new m0(p0);
        this.q.h.d(new m0(p0));
        if (this.q.j.X == k.a) {
            // jump to target [offset 13]
        }
        Object var9 = this.q.j.getValue();
        var9.close();
        return m.a;
    }
}
