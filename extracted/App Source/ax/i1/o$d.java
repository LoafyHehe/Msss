// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.i1.o$d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.i1;

import ax.pp.c;
import ax.pp.i;
import ax.wp.q;

@e(c = "androidx.datastore.core.DataStoreImpl$data$1$5", f = "DataStoreImpl.kt", l = {116}, m = "invokeSuspend")
public final class o$d extends i implements q {

    public boolean n0;
    public final m o0;

    public o$d(m p0, c p1) {
        this.o0 = p0;
        new i(3, p1);
        return;
    }

    public final Object b(Object p0, Object p1, c p2) {
        new o$d(this.o0, p2);
        Object var2 = new o$d(this.o0, p2).n(m.a);
        return var2;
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
        Object var12 = this.o0.b(this);
        if (var12 != a.q) {
            // jump to target [offset 3]
        }
        return a.q;
        return m.a;
    }
}
