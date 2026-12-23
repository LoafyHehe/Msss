// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.e3.b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.e3;

import ax.h4.i;
import ax.h4.j;
import ax.h4.q;

final class b extends i {

    private final q p;

    public b(String p0, q p1) {
        new i(p0);
        new i(p0).p = p1;
        return;
    }

    public j C(byte[] p0, int p1, boolean p2) {
        if (p2 == null || p2 == 0) {
            // jump to target [offset 7]
        }
        this.p.reset();
        j var5 = this.p.a(p0, 0, p1);
        return var5;
    }
}
