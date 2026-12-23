// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d7.r$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d7;

import android.view.View;
import ax.c7.c;
import java.util.function.Consumer;

class r$b extends c {

    final Consumer Y;
    final r Z;

    public r$b(r p0, Consumer p1) {
        this.Y = p1;
        this.Z = p0;
        new c();
        return;
    }

    public void a(View p0) {
        boolean var1 = r.H(this.Z);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 3]
        }
        return;
        this.Z.x0(1);
        new AtomicBoolean();
        AtomicBoolean var8 = r.J(this.Z, new AtomicBoolean());
        AtomicBoolean var9 = r.I(this.Z);
        this.Y.accept(var9);
        return;
    }
}
