// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.i1.f0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.i1;

import ax.np.d;
import ax.np.f;
import ax.pp.i;
import ax.wp.l;
import ax.wp.p;

@e(c = "androidx.datastore.core.DataStoreImpl$transformAndWrite$2", f = "DataStoreImpl.kt", l = {330, 331, 337}, m = "invokeSuspend")
public final class f0 extends i implements l {

    public Object n0;
    public byte o0;
    public final m p0;
    public final f q0;
    public final p r0;

    public f0(m p0, f p1, p p2, d p3) {
        this.p0 = p0;
        this.q0 = p1;
        this.r0 = p2;
        new i(1, p3);
        return;
    }

    public final Object invoke(Object p0) {
        new f0(this.p0, this.q0, this.r0, p0);
        Object var2 = new f0(this.p0, this.q0, this.r0, p0).n(m.a);
        return var2;
    }

    public final Object n(Object p0) {
        if (this.o0 == null || this.o0 == 0) {
            // jump to target [offset 32]
        }
        if (this.o0 == 1) {
            // jump to target [offset 26]
        }
        if (this.o0 == 2) {
            // jump to target [offset 16]
        }
        if (this.o0 != 3) {
            // jump to target [offset 8]
        }
        i.b(p0);
        return this.n0;
        d.u("call to 'resume' before 'invoke' with coroutine");
        return 0;
        i.b("call to 'resume' before 'invoke' with coroutine");
        i.b("call to 'resume' before 'invoke' with coroutine");
        i.b("call to 'resume' before 'invoke' with coroutine");
        this.o0 = 1;
        Object var21 = this.p0.h(1, this);
        if (var21 != a.q) {
            // jump to target [offset 3]
        }
        new f0$a(this.r0, var21, 0);
        this.n0 = var21;
        this.o0 = 2;
        Object var28 = e.c(this.q0, new f0$a(this.r0, var21, 0), this);
        if (var28 != a.q) {
            // jump to target [offset 3]
        }
        if (var21.b == null || var21.b == 0) {
            // jump to target [offset 7]
        }
        int var35 = var21.b.hashCode();
        if (0 != var21.c) {
            // jump to target [offset 22]
        }
        boolean var39 = j.a(var21.b, var28);
        if (var39 != null && var39 != 0) {
            // jump to target [offset 13]
        }
        this.n0 = var28;
        this.o0 = 3;
        Object var45 = this.p0.i(var28, 1, this);
        if (var45 != a.q) {
            // jump to target [offset 3]
        }
        return a.q;
        return var28;
        d.u("Data in DataStore was mutated but DataStore is only compatible with Immutable types.");
        return 0;
    }
}
