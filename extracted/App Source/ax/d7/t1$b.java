// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d7.t1$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d7;

import android.view.View;
import ax.c7.c;

class t1$b extends c {

    final x Y;
    final t1 Z;

    public t1$b(t1 p0, x p1) {
        this.Y = p1;
        this.Z = p0;
        new c();
        return;
    }

    public void a(View p0) {
        BiConsumer var1 = t1.c(this.Z);
        var1.accept(p0, this.Y);
        return;
    }
}
