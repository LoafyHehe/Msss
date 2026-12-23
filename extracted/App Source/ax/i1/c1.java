// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.i1.c1 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.i1;

import ax.pp.c;
import ax.pp.i;
import ax.wp.q;

@e(c = "androidx.datastore.core.StorageConnectionKt$readData$2", f = "StorageConnection.kt", l = {74}, m = "invokeSuspend")
public final class c1 extends i implements q {

    public boolean n0;
    public r0 o0;

    public final Object b(Object p0, Object p1, c p2) {
        Class var1 = p1.getClass();
        new i(3, p2);
        new i(3, p2).o0 = p0;
        Object var4 = new i(3, p2).n(m.a);
        return var4;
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
        Object var13 = this.o0.e(this);
        if (var13 != a.q) {
            // jump to target [offset 3]
        }
        return a.q;
        return var13;
    }
}
