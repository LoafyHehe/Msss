// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k9.g$j (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k9;

import android.graphics.Matrix;
import java.util.List;

abstract class g$j extends g$l0 implements g$j0 {

    List h;
    Boolean i;
    Matrix j;
    g$k k;
    String l;

    public g$j() {
        new g$l0();
        new ArrayList();
        new g$l0().h = new ArrayList();
        return;
    }

    public List b() {
        return this.h;
    }

    public void h(g$n0 p0) {
        if ((p0 instanceof g$d0) == null || (p0 instanceof g$d0) == 0) {
            // jump to target [offset 8]
        }
        boolean var4 = this.h.add(p0);
        return;
        new StringBuilder("Gradient elements cannot contain ");
        StringBuilder var7 = new StringBuilder("Gradient elements cannot contain ").append(p0);
        StringBuilder var8 = new StringBuilder("Gradient elements cannot contain ").append(" elements.");
        String var9 = new StringBuilder("Gradient elements cannot contain ").toString();
        new j(var9);
        throw new j(var9);
    }
}
