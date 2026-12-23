// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c3.o0$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c3;

import ax.f3.p;
import ax.f3.r;
import ax.j2.k0;
import ax.j2.s;

final class o0$a extends r {

    private final k0 b;

    public o0$a(p p0, k0 p1) {
        new r(p0);
        new r(p0).b = p1;
        return;
    }

    public k0 b() {
        return this.b;
    }

    public boolean equals(Object p0) {
        boolean var1 = super.equals(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 18]
        }
        if ((p0 instanceof o0$a) != null && (p0 instanceof o0$a) != 0) {
            // jump to target [offset 3]
        }
        boolean var8 = this.b.equals(p0.b);
        return var8;
        return 0;
    }

    public s f(int p0) {
        p var1 = this.u();
        int var2 = var1.h(p0);
        s var3 = this.b.b(var2);
        return var3;
    }

    public int hashCode() {
        int var1 = super.hashCode();
        int var2 = this.b.hashCode();
        return var2;
    }

    public s m() {
        p var1 = this.u();
        int var2 = var1.l();
        s var3 = this.b.b(var2);
        return var3;
    }
}
