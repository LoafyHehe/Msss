// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.i1.l (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.i1;

import ax.np.d;
import ax.pp.i;
import ax.wp.l;
import java.io.Serializable;
import java.util.Iterator;

@e(c = "androidx.datastore.core.DataStoreImpl$InitDataStore$doRun$initData$1", f = "DataStoreImpl.kt", l = {437, 458, 546, 468}, m = "invokeSuspend")
public final class l extends i implements l {

    public Object n0;
    public Serializable o0;
    public Object p0;
    public Object q0;
    public Iterator r0;
    public int s0;
    public byte t0;
    public final m u0;
    public final m$a v0;

    public l(m p0, m$a p1, d p2) {
        this.u0 = p0;
        this.v0 = p1;
        new i(1, p2);
        return;
    }

    public final Object invoke(Object p0) {
        new l(this.u0, this.v0, p0);
        Object var2 = new l(this.u0, this.v0, p0).n(m.a);
        return var2;
    }

    public final Object n(Object p0) {
        if (this.t0 == null || this.t0 == 0) {
            // jump to target [offset 84]
        }
        if (this.t0 == 1) {
            // jump to target [offset 62]
        }
        if (this.t0 == 2) {
            // jump to target [offset 38]
        }
        if (this.t0 == 3) {
            // jump to target [offset 19]
        }
        if (this.t0 != 4) {
            // jump to target [offset 11]
        }
        i.b(p0);
        d.u("call to 'resume' before 'invoke' with coroutine");
        return 0;
        i.b("call to 'resume' before 'invoke' with coroutine");
        i.b("call to 'resume' before 'invoke' with coroutine");
        i.b("call to 'resume' before 'invoke' with coroutine");
        i.b("call to 'resume' before 'invoke' with coroutine");
        d var23 = f.a();
        new n();
        new q();
        this.n0 = var23;
        this.o0 = new n();
        this.p0 = new q();
        this.q0 = new q();
        this.t0 = 1;
        Object var31 = this.u0.h(1, this);
        if (var31 != a.q) {
            // jump to target [offset 4]
        }
        new q().q = var31.b;
        new l$a(var23, new n(), new q(), this.u0);
        if (this.o0.c == null || this.o0.c == 0) {
            // jump to target [offset 45]
        }
        Iterator var40 = this.o0.c.iterator();
        boolean var41 = var40.hasNext();
        if (var41 == null || var41 == 0) {
            // jump to target [offset 27]
        }
        Object var45 = var40.next();
        this.n0 = var23;
        this.o0 = new n();
        this.p0 = new q();
        this.q0 = new l$a(var23, new n(), new q(), this.u0);
        this.r0 = var40;
        this.t0 = 2;
        Object var52 = var45.i(new l$a(var23, new n(), new q(), this.u0), this);
        if (var52 != a.q) {
            // jump to target [offset -28]
        }
        this.o0.c = 0;
        this.n0 = new n();
        this.o0 = new q();
        this.p0 = new n();
        this.q0 = 0;
        this.r0 = 0;
        this.t0 = this.n0;
        Object var63 = new n().b(this);
        if (var63 != a.q) {
            // jump to target [offset 3]
        }
        new n().q = 1;
        new n().a(0);
        if (new q().q == null || new q().q == 0) {
            // jump to target [offset 8]
        }
        int var72 = new q().q.hashCode();
        o0 var73 = this.u0.c();
        this.n0 = new q().q;
        this.o0 = 0;
        this.p0 = 0;
        this.s0 = 0;
        this.t0 = 4;
        Integer var79 = var73.B();
        if (var79 != a.q) {
            // jump to target [offset 3]
        }
        return a.q;
        int var84 = var79.intValue();
        new c(0, var84, new q().q);
        return new c(0, var84, new q().q);
        0.a(0);
        throw var84;
    }
}
