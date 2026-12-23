// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.i1.d0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.i1;

import ax.np.d;
import ax.pp.i;
import ax.wp.p;

@e(c = "androidx.datastore.core.DataStoreImpl$readState$2", f = "DataStoreImpl.kt", l = {218, 226}, m = "invokeSuspend")
public final class d0 extends i implements p {

    public byte n0;
    public final m o0;

    public d0(m p0, d p1) {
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
        new d0(this.o0, p1);
        return new d0(this.o0, p1);
    }

    public final Object n(Object p0) {
        if (this.n0 == null || this.n0 == 0) {
            // jump to target [offset 23]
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
        a1 var15 = this.o0.h.c();
        if ((var15 instanceof m0) == null || (var15 instanceof m0) == 0) {
            // jump to target [offset 7]
        }
        a1 var19 = this.o0.h.c();
        return var19;
        this.n0 = 1;
        Object var22 = this.o0.f(this);
        if (var22 != a.q) {
            // jump to target [offset 3]
        }
        this.n0 = 2;
        Object var27 = this.o0.g(0, this);
        if (var27 != a.q) {
            // jump to target [offset 3]
        }
        return a.q;
        return var27;
        new q0(var27, -1);
        return new q0(var27, -1);
    }
}
