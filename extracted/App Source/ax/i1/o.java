// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.i1.o (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.i1;

import ax.np.d;
import ax.pp.i;
import ax.wp.p;

@e(c = "androidx.datastore.core.DataStoreImpl$data$1", f = "DataStoreImpl.kt", l = {72, 74, 100}, m = "invokeSuspend")
public final class o extends i implements p {

    public c n0;
    public byte o0;
    public Object p0;
    public final m q0;

    public o(m p0, d p1) {
        this.q0 = p0;
        new i(2, p1);
        return;
    }

    public final Object i(Object p0, Object p1) {
        d var1 = this.j(p0, p1);
        Object var2 = var1.n(m.a);
        return var2;
    }

    public final d j(Object p0, d p1) {
        new o(this.q0, p1);
        new o(this.q0, p1).p0 = p0;
        return new o(this.q0, p1);
    }

    public final Object n(Object p0) {
        if (this.o0 == null || this.o0 == 0) {
            // jump to target [offset 38]
        }
        if (this.o0 == 1) {
            // jump to target [offset 27]
        }
        if (this.o0 == 2) {
            // jump to target [offset 15]
        }
        if (this.o0 != 3) {
            // jump to target [offset 7]
        }
        i.b(p0);
        d.u("call to 'resume' before 'invoke' with coroutine");
        return 0;
        i.b("call to 'resume' before 'invoke' with coroutine");
        i.b("call to 'resume' before 'invoke' with coroutine");
        i.b("call to 'resume' before 'invoke' with coroutine");
        this.p0 = this.p0;
        this.o0 = this.p0;
        f var21 = this.q0.c.i();
        new d0(this.q0, 0);
        Object var23 = e.c(var21, new d0(this.q0, 0), this);
        if (var23 != a.q) {
            // jump to target [offset 4]
        }
        if ((var23 instanceof c) == null || (var23 instanceof c) == 0) {
            // jump to target [offset 20]
        }
        this.p0 = this.p0;
        this.n0 = var23;
        this.o0 = 2;
        Object var33 = this.p0.d(var23.b, this);
        if (var33 != a.q) {
            // jump to target [offset 18]
        }
        if ((var23 instanceof d1) != null && (var23 instanceof d1) != 0) {
            // jump to target [offset 99]
        }
        if ((var23 instanceof q0) != null && (var23 instanceof q0) != 0) {
            // jump to target [offset 90]
        }
        if ((var23 instanceof m0) == null || (var23 instanceof m0) == 0) {
            // jump to target [offset 5]
        }
        return m.a;
        new o$a(this.q0, 0);
        new b0(new o$a(this.q0, 0), this.q0.h.q);
        new i(2, 0);
        new r(new b0(new o$a(this.q0, 0), this.q0.h.q), new i(2, 0));
        new o$c(var23, 0);
        new v4(new r(new b0(new o$a(this.q0, 0), this.q0.h.q), new i(2, 0)), new o$c(var23, 0));
        new o$e(new v4(new r(new b0(new o$a(this.q0, 0), this.q0.h.q), new i(2, 0)), new o$c(var23, 0)));
        new o$d(this.q0, 0);
        new g(new o$e(new v4(new r(new b0(new o$a(this.q0, 0), this.q0.h.q), new i(2, 0)), new o$c(var23, 0))), new o$d(this.q0, 0));
        this.p0 = 0;
        this.n0 = 0;
        this.o0 = 3;
        if ((this.p0 instanceof c0) != null && (this.p0 instanceof c0) != 0) {
            // jump to target [offset 17]
        }
        Object var62 = new g(new o$e(new v4(new r(new b0(new o$a(this.q0, 0), this.q0.h.q), new i(2, 0)), new o$c(var23, 0))), new o$d(this.q0, 0)).e(this.p0, this);
        if (var62 != a.q) {
            // jump to target [offset 3]
        }
        if (m.a != a.q) {
            // jump to target [offset 3]
        }
        return a.q;
        return m.a;
        throw this.p0.q;
        throw new o$d(this.q0, 0).b;
        d.u("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
        return 0;
    }
}
