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
        super(20);
        return;
    }

    public final Object a(Object p0) {
        k.d(p0);
        this.j.j();
        k.d(p0);
        b9.T(this.j.X.Y);
        q var1 = this.j.X.Y.q0(p0);
        if (var1 == null) {
            return null;
        }
        d3.m(this.j.q.o0);
        this.j.q.o0.w0.b(p0, "Populate EES config from database on cache miss. appId");
        f4 var2 = this.j.r(p0, var1.a);
        this.j.q(p0, var2);
        Map var3 = this.j.s0.h();
        Object var4 = var3.get(p0);
        return var4;
    }
}
