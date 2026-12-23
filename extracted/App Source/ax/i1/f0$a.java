// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.i1.f0$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.i1;

import ax.np.d;
import ax.pp.i;
import ax.wp.p;

@e(c = "androidx.datastore.core.DataStoreImpl$transformAndWrite$2$newData$1", f = "DataStoreImpl.kt", l = {331}, m = "invokeSuspend")
public final class f0$a extends i implements p {

    public boolean n0;
    public final p o0;
    public final c p0;

    public f0$a(p p0, c p1, d p2) {
        this.o0 = p0;
        this.p0 = p1;
        new i(2, p2);
        return;
    }

    public final Object i(Object p0, Object p1) {
        d var1 = this.j(p0, p1);
        Object var2 = var1.n(m.a);
        return var2;
    }

    public final d j(Object p0, d p1) {
        new f0$a(this.o0, this.p0, p1);
        return new f0$a(this.o0, this.p0, p1);
    }

    public final Object n(Object p0) {
        if (this.n0 == null || this.n0 == 0) {
            // jump to target [offset 15]
        }
        if (this.n0 != 1) {
            // jump to target [offset 6]
        }
        i.b(p0);
        return p0;
        d.u("call to 'resume' before 'invoke' with coroutine");
        return 0;
        i.b(0);
        this.n0 = 1;
        Object var13 = this.o0.i(this.p0.b, this);
        if (var13 != a.q) {
            // jump to target [offset 3]
        }
        return a.q;
        return var13;
    }
}
