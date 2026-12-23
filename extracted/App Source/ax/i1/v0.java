// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.i1.v0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.i1;

import ax.np.d;
import ax.pp.i;
import ax.wp.p;

@e(c = "androidx.datastore.core.SimpleActor$offer$2", f = "SimpleActor.kt", l = {121, 121}, m = "invokeSuspend")
public final class v0 extends i implements p {

    public j0 n0;
    public byte o0;
    public final w0 p0;

    public v0(w0 p0, d p1) {
        this.p0 = p0;
        new i(2, p1);
        return;
    }

    public final Object i(Object p0, Object p1) {
        d var1 = this.j(p0, p1);
        Object var2 = var1.n(m.a);
        return var2;
    }

    public final d j(Object p0, d p1) {
        new v0(this.p0, p1);
        return new v0(this.p0, p1);
    }

    public final Object n(Object p0) {
        if (this.o0 == null || this.o0 == 0) {
            // jump to target [offset 22]
        }
        if (this.o0 == 1) {
            // jump to target [offset 14]
        }
        if (this.o0 != 2) {
            // jump to target [offset 6]
        }
        i.b(p0);
        d.u("call to 'resume' before 'invoke' with coroutine");
        return 0;
        i.b("call to 'resume' before 'invoke' with coroutine");
        i.b("call to 'resume' before 'invoke' with coroutine");
        int var15 = this.p0.d.q.get();
        if (var15 <= 0) {
            // jump to target [offset 74]
        }
        f var19 = this.p0.a.i();
        f$a var20 = var19.n0(d1$b.q);
        if (var20 == null || var20 == 0) {
            // jump to target [offset 14]
        }
        boolean var24 = var20.d();
        if (var24 == null || var24 == 0) {
            // jump to target [offset 3]
        }
        CancellationException var28 = var20.C();
        throw var28;
        this.n0 = this.p0.b;
        this.o0 = 1;
        Class var32 = this.p0.c.getClass();
        Object var33 = b.H(this.p0.c, this);
        if (var33 != a.q) {
            // jump to target [offset 3]
        }
        this.n0 = 0;
        this.o0 = 2;
        Object var39 = this.p0.b.i(var33, this);
        if (var39 != a.q) {
            // jump to target [offset 3]
        }
        return a.q;
        int var44 = this.p0.d.q.decrementAndGet();
        if (var44 != null && var44 != 0) {
            // jump to target [offset -67]
        }
        return m.a;
        d.u("Check failed.");
        return 0;
    }
}
