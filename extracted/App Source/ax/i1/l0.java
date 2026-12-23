// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.i1.l0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.i1;

import ax.np.d;
import ax.pp.i;
import ax.wp.p;
import ax.xp.o;

@e(c = "androidx.datastore.core.DataStoreImpl$writeData$2", f = "DataStoreImpl.kt", l = {352, 353}, m = "invokeSuspend")
public final class l0 extends i implements p {

    public o n0;
    public byte o0;
    public Object p0;
    public final o q0;
    public final m r0;
    public final Object s0;
    public final boolean t0;

    public l0(o p0, m p1, Object p2, boolean p3, d p4) {
        this.q0 = p0;
        this.r0 = p1;
        this.s0 = p2;
        this.t0 = p3;
        new i(2, p4);
        return;
    }

    public final Object i(Object p0, Object p1) {
        d var1 = this.j(p0, p1);
        Object var2 = var1.n(m.a);
        return var2;
    }

    public final d j(Object p0, d p1) {
        new l0(this.q0, this.r0, this.s0, this.t0, p1);
        new l0(this.q0, this.r0, this.s0, this.t0, p1).p0 = p0;
        return new l0(this.q0, this.r0, this.s0, this.t0, p1);
    }

    public final Object n(Object p0) {
        if (this.o0 == null || this.o0 == 0) {
            // jump to target [offset 26]
        }
        if (this.o0 == 1) {
            // jump to target [offset 14]
        }
        if (this.o0 != 2) {
            // jump to target [offset 6]
        }
        i.b(p0);
        d.u("call to 'resume' before 'invoke' with coroutine");
        return 0;
        i.b("call to 'resume' before 'invoke' with coroutine");
        i.b("call to 'resume' before 'invoke' with coroutine");
        o0 var15 = this.r0.c();
        this.p0 = this.p0;
        this.n0 = this.q0;
        this.o0 = this.p0;
        Integer var19 = var15.E();
        if (var19 != a.q) {
            // jump to target [offset 3]
        }
        int var23 = var19.intValue();
        this.q0.q = var23;
        this.p0 = 0;
        this.n0 = 0;
        this.o0 = 2;
        Object var28 = this.p0.c(this, this.s0);
        if (var28 != a.q) {
            // jump to target [offset 3]
        }
        return a.q;
        if (this.t0 == null || this.t0 == 0) {
            // jump to target [offset 22]
        }
        if (this.s0 == null || this.s0 == 0) {
            // jump to target [offset 7]
        }
        int var39 = this.s0.hashCode();
        new c(0, this.q0.q, this.s0);
        this.r0.h.d(new c(0, this.q0.q, this.s0));
        return m.a;
    }
}
