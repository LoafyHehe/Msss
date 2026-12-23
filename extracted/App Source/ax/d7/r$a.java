// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d7.r$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d7;

import android.view.View;
import ax.c7.c;

class r$a extends c {

    final Runnable Y;
    final r Z;

    public r$a(r p0, Runnable p1) {
        this.Y = p1;
        this.Z = p0;
        new c();
        return;
    }

    public void a(View p0) {
        this.Z.dismiss();
        this.Y.run();
        return;
    }
}
