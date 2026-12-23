// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.i1.c0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.i1;

import ax.np.d;
import ax.pp.i;
import ax.wp.l;
import ax.xp.o;
import ax.xp.q;
import java.io.Serializable;

@e(c = "androidx.datastore.core.DataStoreImpl$readDataOrHandleCorruption$3", f = "DataStoreImpl.kt", l = {387, 388, 390}, m = "invokeSuspend")
public final class c0 extends i implements l {

    public Serializable n0;
    public byte o0;
    public final q p0;
    public final m q0;
    public final o r0;

    public c0(q p0, m p1, o p2, d p3) {
        this.p0 = p0;
        this.q0 = p1;
        this.r0 = p2;
        new i(1, p3);
        return;
    }

    public final Object invoke(Object p0) {
        new c0(this.p0, this.q0, this.r0, p0);
        Object var2 = new c0(this.p0, this.q0, this.r0, p0).n(m.a);
        return var2;
    }

    public final Object n(Object p0) {
        if (this.o0 == null || this.o0 == 0) {
            // jump to target [offset 41]
        }
        if (this.o0 == 1) {
            // jump to target [offset 31]
        }
        if (this.o0 == 2) {
            // jump to target [offset 19]
        }
        if (this.o0 != 3) {
            // jump to target [offset 11]
        }
        i.b(p0);
        d.u("call to 'resume' before 'invoke' with coroutine");
        return 0;
        i.b("call to 'resume' before 'invoke' with coroutine");
        i.b("call to 'resume' before 'invoke' with coroutine");
        i.b("call to 'resume' before 'invoke' with coroutine");
        this.n0 = this.p0;
        this.o0 = 1;
        Object var21 = this.q0.j.getValue();
        new i(3, 0);
        Object var23 = var21.a(new i(3, 0), this);
        if (var23 != a.q) {
            // jump to target [offset 3]
        }
        this.p0.q = var23;
        o0 var28 = this.q0.c();
        this.n0 = this.n0;
        this.o0 = 2;
        Integer var31 = var28.B();
        if (var31 != a.q) {
            // jump to target [offset 3]
        }
        int var35 = var31.intValue();
        this.n0.q = var35;
        this.n0 = this.n0;
        this.o0 = 3;
        Object var39 = this.q0.i(this.p0.q, 1, this);
        if (var39 != a.q) {
            // jump to target [offset 3]
        }
        return a.q;
        int var44 = var39.intValue();
        this.n0.q = var44;
        return m.a;
    }
}
