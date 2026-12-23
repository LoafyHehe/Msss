// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d2.b$c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d2;

import ax.a0.t;
import ax.b2.q;

public class b$c extends q {

    public static final b$c$a f;
    public final t d;
    public boolean e;

    static {
        Object var1 = new Object();
        b$c.f = var1;
        return;
    }

    public b$c() {
        super();
        t var1 = new t();
        this.d = var1;
        this.e = false;
        return;
    }

    public final void b() {
        int var1 = this.d.d();
        if (0 < var1) {
            Object var2 = this.d.e(0);
            c var3 = var2.k(true);
            continue;
        }
        if (0 < this.d.Z) {
            this.d.Y[0] = 0;
            continue;
        }
        this.d.Z = 0;
        this.d.q = false;
        return;
    }
}
