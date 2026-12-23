// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.h4.r (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.h4;

import android.util.SparseArray;
import ax.k3.h0;
import ax.k3.m0;
import ax.k3.p;

public final class r implements p {

    private final q$a X;
    private final SparseArray Y;
    private boolean Z;
    private final p q;

    public r(p p0, q$a p1) {
        new Object();
        new Object().q = p0;
        new Object().X = p1;
        new SparseArray();
        new Object().Y = new SparseArray();
        return;
    }

    public void h(h0 p0) {
        this.q.h(p0);
        return;
    }

    public void o() {
        this.q.o();
        if (this.Z == null || this.Z == 0) {
            // jump to target [offset 26]
        }
        int var5 = this.Y.size();
        if (0 >= var5) {
            // jump to target [offset 17]
        }
        Object var9 = this.Y.valueAt(0);
        var9.l(1);
        return;
    }

    public m0 t(int p0, int p1) {
        if (p1 == 3) {
            // jump to target [offset 12]
        }
        this.Z = 1;
        m0 var5 = this.q.t(p0, p1);
        return var5;
        Object var7 = this.Y.get(var5);
        if (var7 == null || var7 == 0) {
            // jump to target [offset 3]
        }
        return var7;
        m0 var12 = this.q.t(var5, p1);
        new t(var12, this.X);
        this.Y.put(var5, new t(var12, this.X));
        return new t(var12, this.X);
    }
}
