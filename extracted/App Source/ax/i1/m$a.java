// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.i1.m$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.i1;

import ax.pp.c;
import java.util.List;

public final class m$a extends t0 {

    public List c;
    public final m d;

    public m$a(m p0, List p1) {
        this.d = p0;
        new t0();
        List var3 = p.H(p1);
        new t0().c = var3;
        return;
    }

    public final Object a(c p0) {
        if ((p0 instanceof j) == null || (p0 instanceof j) == 0) {
            // jump to target [offset 17]
        }
        if (r3 == null || r3 == 0) {
            // jump to target [offset 6]
        }
        p0.p0 = p0.p0;
        new j(this, p0);
        if (new j(this, p0).p0 == null || new j(this, p0).p0 == 0) {
            // jump to target [offset 24]
        }
        if (new j(this, p0).p0 == 1) {
            // jump to target [offset 16]
        }
        if (new j(this, p0).p0 != 2) {
            // jump to target [offset 8]
        }
        i.b(new j(this, p0).n0);
        d.u("call to 'resume' before 'invoke' with coroutine");
        return 0;
        i.b("call to 'resume' before 'invoke' with coroutine");
        i.b("call to 'resume' before 'invoke' with coroutine");
        if (this.c == null || this.c == 0) {
            // jump to target [offset 33]
        }
        boolean var26 = this.c.isEmpty();
        if (var26 == null || var26 == 0) {
            // jump to target [offset 3]
        }
        o0 var30 = this.d.c();
        new l(this.d, this, 0);
        new j(this, p0).Z.Z.Z = this;
        new j(this, p0).Z.Z.p0 = 2;
        Object var34 = var30.D(new l(this.d, this, 0), new j(this, p0).Z.Z);
        if (var34 != a.q) {
            // jump to target [offset 3]
        }
        this.Z = this;
        this.p0 = new l(this.d, this, 0);
        Object var40 = this.d.h(0, this);
        if (var40 != a.q) {
            // jump to target [offset 3]
        }
        return a.q;
        this.d.h.d(var40);
        return m.a;
    }
}
