// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.o2 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import ax.a0.k;

public final class o2 extends k {

    public final u2 j;

    public o2(u2 p0) {
        this.j = p0;
        new k(20);
        return;
    }

    public final Object a(Object p0) {
        k.d(p0);
        this.j.j();
        k.d(p0);
        b9.T(this.j.X.Y);
        q var5 = this.j.X.Y.q0(p0);
        if (var5 != null && var5 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        d3.m(this.j.q.o0);
        this.j.q.o0.w0.b(0, "Populate EES config from database on cache miss. appId");
        f4 var12 = this.j.r(0, var5.a);
        this.j.q(0, var12);
        Map var14 = this.j.s0.h();
        Object var15 = var14.get(0);
        return var15;
    }
}
