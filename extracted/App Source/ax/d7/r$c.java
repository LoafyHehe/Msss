// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d7.r$c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d7;

import android.view.View;
import ax.c7.c;

class r$c extends c {

    final Runnable Y;
    final r Z;

    public r$c(r p0, Runnable p1) {
        this.Y = p1;
        this.Z = p0;
        new c();
        return;
    }

    public void a(View p0) {
        boolean var1 = r.K(this.Z);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 3]
        }
        return;
        this.Z.E0(1);
        this.Y.run();
        return;
    }
}
