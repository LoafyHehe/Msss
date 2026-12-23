// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k1.l (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k1;

import ax.i1.g1;
import ax.pp.c;

public final class l extends b implements g1 {

    public final Object c(c p0, Object p1) {
        if ((p0 instanceof k) == null || (p0 instanceof k) == 0) {
            // jump to target [offset 17]
        }
        if (r3 == null || r3 == 0) {
            // jump to target [offset 6]
        }
        p0.r0 = p0.r0;
        new k(this, p0);
        if (new k(this, p0).r0 == null || new k(this, p0).r0 == 0) {
            // jump to target [offset 22]
        }
        if (new k(this, p0).r0 != 1) {
            // jump to target [offset 14]
        }
        i.b(new k(this, p0).p0);
        d.u("call to 'resume' before 'invoke' with coroutine");
        return 0;
        i.b("call to 'resume' before 'invoke' with coroutine");
        boolean var19 = this.d.q.get();
        if (var19 != null && var19 != 0) {
            // jump to target [offset 119]
        }
        j var23 = this.a.j(this.b);
        h0 var24 = j.f0(var23, 0L, r5, 1, 0);
        f var25 = v.c(var24);
        new k(this, p0).Z.Z = var23;
        new k(this, p0).Z.n0 = var23;
        new k(this, p0).Z.o0 = var25;
        new k(this, p0).Z.r0 = 1;
        m var30 = this.c.b(new k(this, p0).o0, var25);
        if (var30 != a.q) {
            // jump to target [offset 3]
        }
        return a.q;
        var23.flush();
        if (var25 == null || var25 == 0) {
            // jump to target [offset 8]
        }
        var25.close();
        if (m.a == null || m.a == 0) {
            // jump to target [offset 14]
        }
        m.a.close();
        q0.b(0, m.a);
        if (0 != null && 0 != 0) {
            // jump to target [offset 17]
        }
        Class var48 = 0.getClass();
        if (var23 == null || var23 == 0) {
            // jump to target [offset 24]
        }
        var23.close();
        throw 0;
        if (var23 == null || var23 == 0) {
            // jump to target [offset 10]
        }
        var23.close();
        q0.b(m.a, 0);
        if (m.a != null && m.a != 0) {
            // jump to target [offset 8]
        }
        Class var62 = 0.getClass();
        return m.a;
        throw m.a;
        d.u("This scope has already been closed.");
        return m.a;
    }
}
