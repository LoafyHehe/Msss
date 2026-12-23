// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.g6.c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.g6;

import ax.x5.y;

public final class c extends d {

    public final y X;

    public c(y p0) {
        this.X = p0;
        new d();
        return;
    }

    public final void b() {
        this.X.c.c();
        a0 var2 = this.X.c.t();
        ArrayList var3 = var2.a();
        int var4 = var3.size();
        if (0 >= var4) {
            // jump to target [offset 16]
        }
        Object var8 = var3.get(0);
        d.a(this.X, var8);
        this.X.c.m();
        this.X.c.j();
        return;
        this.X.c.j();
        throw this.X;
    }
}
