// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.i1.z0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.i1;

import ax.bd.f4;
import ax.bd.p2;
import ax.pp.c;
import ax.pq.d;
import ax.wp.l;
import ax.wp.p;

public final class z0 implements o0 {

    public final d a;
    public final f4 b;
    public final p2 c;

    public z0(String p0) {
        new Object();
        d var2 = f.a();
        new Object().a = var2;
        new f4();
        new Object().b = new f4();
        new i(2, 0);
        new p2(new i(2, 0));
        new Object().c = new p2(new i(2, 0));
        return;
    }

    public final Integer B() {
        int var1 = this.b.q.get();
        new Integer(var1);
        return new Integer(var1);
    }

    public final Object C(p p0, c p1) {
        if ((p1 instanceof y0) == null || (p1 instanceof y0) == 0) {
            // jump to target [offset 17]
        }
        if (r3 == null || r3 == 0) {
            // jump to target [offset 6]
        }
        p1.q0 = p1.q0;
        new y0(this, p1);
        if (new y0(this, p1).q0 == null || new y0(this, p1).q0 == 0) {
            // jump to target [offset 20]
        }
        if (new y0(this, p1).q0 != 1) {
            // jump to target [offset 12]
        }
        i.b(new y0(this, p1).o0);
        d.u("call to 'resume' before 'invoke' with coroutine");
        return 0;
        i.b(new y0(this, p1).o0);
        boolean var19 = this.a.i();
        Boolean var20 = Boolean.valueOf(var19);
        new y0(this, p1).Z.Z = this.a;
        new y0(this, p1).Z.n0 = var19;
        new y0(this, p1).Z.q0 = 1;
        Object var24 = "call to 'resume' before 'invoke' with coroutine".i(var20, new y0(this, p1).Z);
        if (var24 != a.q) {
            // jump to target [offset 3]
        }
        return a.q;
        if (var19 == null || var19 == 0) {
            // jump to target [offset 5]
        }
        this.a.a(0);
        return var24;
        if (var19 == null || var19 == 0) {
            // jump to target [offset 5]
        }
        var24.a(0);
        throw var19;
    }

    public final Object D(l p0, c p1) {
        if ((p1 instanceof x0) == null || (p1 instanceof x0) == 0) {
            // jump to target [offset 17]
        }
        if (r3 == null || r3 == 0) {
            // jump to target [offset 6]
        }
        p1.q0 = p1.q0;
        new x0(this, p1);
        if (new x0(this, p1).q0 == null || new x0(this, p1).q0 == 0) {
            // jump to target [offset 34]
        }
        if (new x0(this, p1).q0 == 1) {
            // jump to target [offset 20]
        }
        if (new x0(this, p1).q0 != 2) {
            // jump to target [offset 12]
        }
        i.b(new x0(this, p1).o0);
        d.u("call to 'resume' before 'invoke' with coroutine");
        return 0;
        i.b(new x0(this, p1).o0);
        i.b(new x0(this, p1).n0);
        new x0(this, p1).Z = new x0(this, p1).Z;
        new x0(this, p1).n0 = this.a;
        new x0(this, p1).q0 = 1;
        Object var26 = this.a.b(new x0(this, p1));
        if (var26 != a.q) {
            // jump to target [offset 3]
        }
        new x0(this, p1).Z = this.a;
        new x0(this, p1).n0 = 0;
        new x0(this, p1).q0 = 2;
        Object var33 = new x0(this, p1).Z.invoke(new x0(this, p1));
        if (var33 != a.q) {
            // jump to target [offset 3]
        }
        return a.q;
        this.a.a(0);
        return var33;
        var33.a(0);
        throw this.a;
    }

    public final Integer E() {
        int var1 = this.b.q.incrementAndGet();
        new Integer(var1);
        return new Integer(var1);
    }

    public final p2 F() {
        return this.c;
    }
}
