// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.h.b$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.h;

import android.os.Bundle;

class b$b extends a$a {

    final b e;

    public b$b(b p0) {
        this.e = p0;
        new a$a();
        return;
    }

    public void z1(int p0, Bundle p1) {
        if (this.e.X == null || this.e.X == 0) {
            // jump to target [offset 11]
        }
        new b$c(this.e, p0, p1);
        boolean var5 = this.e.X.post(new b$c(this.e, p0, p1));
        return;
        this.e.a(p0, p1);
        return;
    }
}
