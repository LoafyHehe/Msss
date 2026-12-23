// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.i1.b0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.i1;

import ax.np.d;
import ax.pp.i;
import ax.wp.p;

@e(c = "androidx.datastore.core.DataStoreImpl$readDataOrHandleCorruption$2", f = "DataStoreImpl.kt", l = {370, 371}, m = "invokeSuspend")
public final class b0 extends i implements p {

    public Object n0;
    public byte o0;
    public boolean p0;
    public final m q0;
    public final int r0;

    public b0(m p0, int p1, d p2) {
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
        new b0(this.q0, this.r0, p1);
        boolean var2 = p0.booleanValue();
        new b0(this.q0, this.r0, p1).p0 = var2;
        return new b0(this.q0, this.r0, p1);
    }

    public final Object n(Object p0) {
        if (this.o0 == null || this.o0 == 0) {
            // jump to target [offset 24]
        }
        if (this.o0 == 1) {
            // jump to target [offset 16]
        }
        if (this.o0 != 2) {
            // jump to target [offset 8]
        }
        i.b(p0);
        d.u("call to 'resume' before 'invoke' with coroutine");
        return 0;
        i.b("call to 'resume' before 'invoke' with coroutine");
        i.b("call to 'resume' before 'invoke' with coroutine");
        this.p0 = this.p0;
        this.o0 = 1;
        Object var17 = this.q0.j.getValue();
        new i(3, 0);
        Object var19 = var17.a(new i(3, 0), this);
        if (var19 != a.q) {
            // jump to target [offset 3]
        }
        if (this.p0 == null || this.p0 == 0) {
            // jump to target [offset 27]
        }
        o0 var26 = this.q0.c();
        this.n0 = var19;
        this.o0 = 2;
        Integer var29 = var26.B();
        if (var29 != a.q) {
            // jump to target [offset 3]
        }
        return a.q;
        int var34 = var29.intValue();
        if (var34 == null || var34 == 0) {
            // jump to target [offset 7]
        }
        int var38 = var34.hashCode();
        new c(0, this.r0, var34);
        return new c(0, this.r0, var34);
    }
}
