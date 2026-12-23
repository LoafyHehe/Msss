// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.hc.y (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.hc;

import ax.fc.c;
import ax.ic.h;
import java.util.Set;

public final class y implements b$c {

    public final a$f a;
    public final a b;
    public h c;
    public Set d;
    public boolean e;
    public final d f;

    public y(d p0, a$f p1, a p2) {
        new Object();
        new Object().f = p0;
        new Object().c = 0;
        new Object().d = 0;
        new Object().e = 0;
        new Object().a = p1;
        new Object().b = p2;
        return;
    }

    public final void a(c p0) {
        new x(this, p0);
        boolean var2 = this.f.v0.post(new x(this, p0));
        return;
    }

    public final void b(c p0) {
        Object var1 = this.f.s0.get(this.b);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 5]
        }
        var1.o(p0);
        return;
    }
}
