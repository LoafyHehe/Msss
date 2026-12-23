// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.i1.o$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.i1;

import ax.np.d;
import ax.pp.i;
import ax.wp.p;

@e(c = "androidx.datastore.core.DataStoreImpl$data$1$1", f = "DataStoreImpl.kt", l = {102}, m = "invokeSuspend")
public final class o$a extends i implements p {

    public boolean n0;
    public final m o0;

    public o$a(m p0, d p1) {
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
        new o$a(this.o0, p1);
        return new o$a(this.o0, p1);
    }

    public final Object n(Object p0) {
        if (this.n0 == null || this.n0 == 0) {
            // jump to target [offset 15]
        }
        if (this.n0 != 1) {
            // jump to target [offset 6]
        }
        i.b(p0);
        d.u("call to 'resume' before 'invoke' with coroutine");
        return 0;
        i.b(0);
        this.n0 = 1;
        Object var12 = this.o0.e(this);
        if (var12 != a.q) {
            // jump to target [offset 3]
        }
        return a.q;
        return m.a;
    }
}
