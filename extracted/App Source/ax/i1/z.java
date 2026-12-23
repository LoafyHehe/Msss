// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.i1.z (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.i1;

import ax.np.d;
import ax.pp.i;
import ax.wp.p;

@e(c = "androidx.datastore.core.DataStoreImpl$readDataAndUpdateCache$4", f = "DataStoreImpl.kt", l = {306, 309}, m = "invokeSuspend")
public final class z extends i implements p {

    public Throwable n0;
    public byte o0;
    public boolean p0;
    public final m q0;
    public final int r0;

    public z(m p0, int p1, d p2) {
        this.q0 = p0;
        this.r0 = p1;
        new i(2, p2);
        return;
    }

    public final Object i(Object p0, Object p1) {
        boolean var1 = p0.booleanValue();
        d var2 = this.j(p0, p1);
        Object var3 = var2.n(m.a);
        return var3;
    }

    public final d j(Object p0, d p1) {
        new z(this.q0, this.r0, p1);
        boolean var2 = p0.booleanValue();
        new z(this.q0, this.r0, p1).p0 = var2;
        return new z(this.q0, this.r0, p1);
    }

    public final Object n(Object p0) {
        if (this.o0 == null || this.o0 == 0) {
            // jump to target [offset 29]
        }
        if (this.o0 == 1) {
            // jump to target [offset 19]
        }
        if (this.o0 != 2) {
            // jump to target [offset 10]
        }
        i.b(p0);
        d.u("call to 'resume' before 'invoke' with coroutine");
        return 0;
        i.b(0);
        i.b(0);
        this.p0 = this.p0;
        this.o0 = 1;
        Object var17 = this.n0.h(this.p0, this);
        if (var17 != a.q) {
            // jump to target [offset 3]
        }
        if (this.p0 == null || this.p0 == 0) {
            // jump to target [offset 29]
        }
        o0 var24 = this.n0.c();
        this.n0 = var17;
        this.p0 = this.p0;
        this.o0 = 2;
        Integer var28 = var24.B();
        if (var28 != a.q) {
            // jump to target [offset 3]
        }
        return a.q;
        int var33 = var28.intValue();
        new q0(var33, this.r0);
        Boolean var35 = Boolean.valueOf(this.p0);
        new g(new q0(var33, this.r0), var35);
        return new g(new q0(var33, this.r0), var35);
    }
}
