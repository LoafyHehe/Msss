// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.i1.g (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.i1;

import ax.np.d;
import ax.pp.i;
import ax.wp.p;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@e(c = "androidx.datastore.core.DataMigrationInitializer$Companion$runMigrations$2", f = "DataMigrationInitializer.kt", l = {44, 46}, m = "invokeSuspend")
public final class g extends i implements p {

    public Iterator n0;
    public d o0;
    public Object p0;
    public byte q0;
    public Object r0;
    public final List s0;
    public final ArrayList t0;

    public g(List p0, ArrayList p1, d p2) {
        this.s0 = p0;
        this.t0 = p1;
        new i(2, p2);
        return;
    }

    public final Object i(Object p0, Object p1) {
        d var1 = this.j(p0, p1);
        Object var2 = var1.n(m.a);
        return var2;
    }

    public final d j(Object p0, d p1) {
        new g(this.s0, this.t0, p1);
        new g(this.s0, this.t0, p1).r0 = p0;
        return new g(this.s0, this.t0, p1);
    }

    public final Object n(Object p0) {
        if (this.q0 == null || this.q0 == 0) {
            // jump to target [offset 39]
        }
        if (this.q0 == 1) {
            // jump to target [offset 20]
        }
        if (this.q0 != 2) {
            // jump to target [offset 12]
        }
        i.b(p0);
        d.u("call to 'resume' before 'invoke' with coroutine");
        return 0;
        i.b("call to 'resume' before 'invoke' with coroutine");
        i.b("call to 'resume' before 'invoke' with coroutine");
        Iterator var15 = this.s0.iterator();
        boolean var16 = var15.hasNext();
        if (var16 == null || var16 == 0) {
            // jump to target [offset 67]
        }
        Object var20 = var15.next();
        this.r0 = this.t0;
        this.n0 = var15;
        this.o0 = var20;
        this.p0 = this.r0;
        this.q0 = 1;
        Object var26 = var20.j();
        if (var26 != a.q) {
            // jump to target [offset 3]
        }
        boolean var30 = var26.booleanValue();
        if (var30 == null || var30 == 0) {
            // jump to target [offset 29]
        }
        new g$a(var20, 0);
        boolean var35 = this.t0.add(new g$a(var20, 0));
        this.r0 = this.t0;
        this.n0 = var15;
        this.o0 = 0;
        this.p0 = 0;
        this.q0 = 2;
        Object var41 = var20.i();
        if (var41 != a.q) {
            // jump to target [offset 3]
        }
        return a.q;
        return var15;
    }
}
