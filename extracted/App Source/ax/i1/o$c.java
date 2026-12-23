// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.i1.o$c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.i1;

import ax.np.d;
import ax.pp.i;
import ax.wp.p;

@e(c = "androidx.datastore.core.DataStoreImpl$data$1$3", f = "DataStoreImpl.kt", l = {}, m = "invokeSuspend")
public final class o$c extends i implements p {

    public Object n0;
    public final a1 o0;

    public o$c(a1 p0, d p1) {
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
        new o$c(this.o0, p1);
        new o$c(this.o0, p1).n0 = p0;
        return new o$c(this.o0, p1);
    }

    public final Object n(Object p0) {
        i.b(p0);
        if ((this.n0 instanceof c) == null || (this.n0 instanceof c) == 0) {
            // jump to target [offset 12]
        }
        if (this.n0.a > this.o0.a) {
            // jump to target [offset 4]
        }
        Boolean var8 = Boolean.valueOf(0);
        return var8;
    }
}
