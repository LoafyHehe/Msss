// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.i1.g0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.i1;

import ax.np.d;
import ax.pp.i;
import ax.wp.p;

@e(c = "androidx.datastore.core.DataStoreImpl$updateData$2", f = "DataStoreImpl.kt", l = {169}, m = "invokeSuspend")
public final class g0 extends i implements p {

    public boolean n0;
    public Object o0;
    public final m p0;
    public final p q0;

    public g0(m p0, p p1, d p2) {
        this.p0 = p0;
        this.q0 = p1;
        new i(2, p2);
        return;
    }

    public final Object i(Object p0, Object p1) {
        d var1 = this.j(p0, p1);
        Object var2 = var1.n(m.a);
        return var2;
    }

    public final d j(Object p0, d p1) {
        new g0(this.p0, this.q0, p1);
        new g0(this.p0, this.q0, p1).o0 = p0;
        return new g0(this.p0, this.q0, p1);
    }

    public final Object n(Object p0) {
        if (this.n0 == null || this.n0 == 0) {
            // jump to target [offset 14]
        }
        if (this.n0 != 1) {
            // jump to target [offset 6]
        }
        i.b(p0);
        return p0;
        d.u("call to 'resume' before 'invoke' with coroutine");
        return 0;
        i.b("call to 'resume' before 'invoke' with coroutine");
        new i1(1);
        new i1(1).I(0);
        a1 var14 = this.p0.h.c();
        f var15 = this.o0.i();
        new p0$a(this.q0, new i1(1), var14, var15);
        Object var17 = this.p0.l.c.j(new p0$a(this.q0, new i1(1), var14, var15));
        if ((var17 instanceof i$a) == null || (var17 instanceof i$a) == 0) {
            // jump to target [offset 16]
        }
        if (var17.a != null && var17.a != 0) {
            // jump to target [offset 9]
        }
        new IllegalStateException("Channel was closed normally");
        throw new IllegalStateException("Channel was closed normally");
        if ((var17 instanceof i$b) != null && (var17 instanceof i$b) != 0) {
            // jump to target [offset 36]
        }
        int var29 = new IllegalStateException("Channel was closed normally").d.q.getAndIncrement();
        if (var29 != null && var29 != 0) {
            // jump to target [offset 12]
        }
        new v0(new IllegalStateException("Channel was closed normally"), 0);
        r1 var34 = e.b(new IllegalStateException("Channel was closed normally").a, new v0(new IllegalStateException("Channel was closed normally"), 0));
        this.n0 = 1;
        Object var36 = "Channel was closed normally".d0(this);
        if (var36 != a.q) {
            // jump to target [offset 3]
        }
        return a.q;
        return var36;
        d.u("Check failed.");
        return 0;
    }
}
