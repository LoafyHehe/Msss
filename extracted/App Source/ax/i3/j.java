// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.i3.j (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.i3;

import android.view.Surface;
import ax.z2.o;
import ax.z2.p;

public class j extends o {

    public final int Z;
    public final boolean n0;

    public j(Throwable p0, p p1, Surface p2) {
        new o(p0, p1);
        int var2 = System.identityHashCode(p2);
        new o(p0, p1).Z = var2;
        if (p2 == null || p2 == 0) {
            // jump to target [offset 11]
        }
        boolean var7 = p2.isValid();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 3]
        }
        new o(p0, p1).n0 = 1;
        return;
    }
}
