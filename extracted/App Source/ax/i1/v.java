// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.i1.v (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.i1;

import ax.np.d;
import ax.pp.i;
import ax.wp.p;

@e(c = "androidx.datastore.core.DataStoreImpl$incrementCollector$2$1", f = "DataStoreImpl.kt", l = {134, 135}, m = "invokeSuspend")
public final class v extends i implements p {

    public byte n0;
    public final m o0;

    public v(m p0, d p1) {
        this.o0 = p0;
        new i(2, p1);
        return;
    }

    public final Object i(Object p0, Object p1) {
        d var1 = this.j(p0, p1);
        Object var2 = var1.n(m.a);
        return var2;
    }

    public final d j(Object p0, d p1) {
        new v(this.o0, p1);
        return new v(this.o0, p1);
    }

    public final Object n(Object p0) {
        if (this.n0 == null || this.n0 == 0) {
            // jump to target [offset 21]
        }
        if (this.n0 == 1) {
            // jump to target [offset 15]
        }
        if (this.n0 != 2) {
            // jump to target [offset 6]
        }
        i.b(p0);
        d.u("call to 'resume' before 'invoke' with coroutine");
        return 0;
        i.b(0);
        i.b(0);
        this.n0 = 1;
        Object var16 = this.o0.i.b.d0(this);
        if (var16 != a.q) {
            // jump to target [offset 3]
        }
        if (m.a != a.q) {
            // jump to target [offset 3]
        }
        o0 var23 = this.o0.c();
        p2 var24 = var23.F();
        if ((var24 instanceof k) == null || (var24 instanceof k) == 0) {
            // jump to target [offset 9]
        }
        b var28 = var24.c(g.q, 0, a.X);
        new h(var28, g.q, 0, a.X);
        new v$a(this.o0);
        this.n0 = 2;
        Object var32 = new h(var28, g.q, 0, a.X).e(new v$a(this.o0), this);
        if (var32 != a.q) {
            // jump to target [offset 3]
        }
        return a.q;
        return m.a;
    }
}
