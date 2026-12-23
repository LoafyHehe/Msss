// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.i1.s (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.i1;

import ax.np.d;
import ax.pp.i;
import ax.wp.l;

@e(c = "androidx.datastore.core.DataStoreImpl$doWithWriteFileLock$3", f = "DataStoreImpl.kt", l = {416}, m = "invokeSuspend")
public final class s extends i implements l {

    public boolean n0;
    public final c0 o0;

    public s(c0 p0, d p1) {
        this.o0 = p0;
        new i(1, p1);
        return;
    }

    public final Object invoke(Object p0) {
        new s(this.o0, p0);
        Object var2 = new s(this.o0, p0).n(m.a);
        return var2;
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
        Object var13 = this.o0.invoke(this);
        if (var13 != a.q) {
            // jump to target [offset 3]
        }
        return a.q;
        return var13;
    }
}
