// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.i1.y (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.i1;

import ax.np.d;
import ax.pp.i;
import ax.wp.l;

@e(c = "androidx.datastore.core.DataStoreImpl$readDataAndUpdateCache$3", f = "DataStoreImpl.kt", l = {298, 300}, m = "invokeSuspend")
public final class y extends i implements l {

    public Throwable n0;
    public byte o0;
    public final m p0;

    public y(m p0, d p1) {
        this.p0 = p0;
        new i(1, p1);
        return;
    }

    public final Object invoke(Object p0) {
        new y(this.p0, p0);
        Object var2 = new y(this.p0, p0).n(m.a);
        return var2;
    }

    public final Object n(Object p0) {
        if (this.o0 == null || this.o0 == 0) {
            // jump to target [offset 26]
        }
        if (this.o0 == 1) {
            // jump to target [offset 17]
        }
        if (this.o0 != 2) {
            // jump to target [offset 8]
        }
        i.b(p0);
        d.u("call to 'resume' before 'invoke' with coroutine");
        return 0;
        i.b(0);
        i.b(0);
        this.o0 = 1;
        Object var16 = this.p0.h(1, this);
        if (var16 != a.q) {
            // jump to target [offset 3]
        }
        o0 var20 = this.p0.c();
        this.n0 = 0;
        this.o0 = 2;
        Integer var23 = var20.B();
        if (var23 != a.q) {
            // jump to target [offset 3]
        }
        return a.q;
        int var28 = var23.intValue();
        new q0(0, var28);
        new g(new q0(0, var28), Boolean.TRUE);
        return new g(new q0(0, var28), Boolean.TRUE);
    }
}
