// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k1.b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k1;

import ax.bd.q4;
import ax.i1.c1;
import ax.i1.r0;
import ax.pp.c;
import ax.pr.a0;
import ax.pr.l;

public class b implements r0 {

    public final l a;
    public final a0 b;
    public final c c;
    public final q4 d;

    public b(l p0, a0 p1, c p2) {
        Class var1 = p0.getClass();
        Class var2 = p1.getClass();
        new Object();
        new Object().a = p0;
        new Object().b = p1;
        new Object().c = p2;
        new q4(2);
        new Object().d = new q4(2);
        return;
    }

    public static Object f(b p0, c p1) {
        if ((p1 instanceof a) == null || (p1 instanceof a) == 0) {
            // jump to target [offset 17]
        }
        if (r3 == null || r3 == 0) {
            // jump to target [offset 6]
        }
        p1.q0 = p1.q0;
        new a(p0, p1);
        if (new a(p0, p1).q0 == null || new a(p0, p1).q0 == 0) {
            // jump to target [offset 36]
        }
        if (new a(p0, p1).q0 == 1) {
            // jump to target [offset 22]
        }
        if (new a(p0, p1).q0 != 2) {
            // jump to target [offset 14]
        }
        i.b(new a(p0, p1).o0);
        d.u("call to 'resume' before 'invoke' with coroutine");
        return 0;
        i.b(new a(p0, p1).o0);
        i.b(new a(p0, p1).o0);
        boolean var23 = new a(p0, p1).n0.d.q.get();
        if (var23 != null && var23 != 0) {
            // jump to target [offset 141]
        }
        j0 var27 = new a(p0, p1).n0.a.l(new a(p0, p1).n0.b);
        g var28 = v.d(var27);
        new a(p0, p1).Z = new a(p0, p1).n0;
        new a(p0, p1).n0 = var28;
        new a(p0, p1).q0 = 1;
        a var32 = new a(p0, p1).n0.c.c(var28);
        if (var32 != a.q) {
            // jump to target [offset 3]
        }
        if (var28 == null || var28 == 0) {
            // jump to target [offset 8]
        }
        var28.close();
        if (var32 == null || var32 == 0) {
            // jump to target [offset 14]
        }
        var32.close();
        q0.b(new a(p0, p1).n0, var32);
        if (new a(p0, p1).n0 != null && new a(p0, p1).n0 != 0) {
            // jump to target [offset 6]
        }
        Class var48 = 0.getClass();
        throw new a(p0, p1).n0;
        boolean var50 = new a(p0, p1).n0.a.g(new a(p0, p1).n0.b);
        if (var50 == null || var50 == 0) {
            // jump to target [offset 53]
        }
        j0 var54 = new a(p0, p1).n0.a.l(new a(p0, p1).n0.b);
        g var55 = v.d(var54);
        new a(p0, p1).Z = var55;
        new a(p0, p1).n0 = 0;
        new a(p0, p1).q0 = 2;
        a var59 = new a(p0, p1).n0.c.c(var55);
        if (var59 != a.q) {
            // jump to target [offset 3]
        }
        return a.q;
        if (var55 == null || var55 == 0) {
            // jump to target [offset 21]
        }
        var55.close();
        if (var55 == null || var55 == 0) {
            // jump to target [offset 10]
        }
        var55.close();
        q0.b(var59, var55);
        if (var59 != null && var59 != 0) {
            // jump to target [offset 6]
        }
        Class var76 = 0.getClass();
        throw var59;
        a var78 = new a(p0, p1).n0.c.a();
        return var78;
        d.u("This scope has already been closed.");
        return var59;
    }

    public final void close() {
        this.d.q.set(1);
        return;
    }

    public final Object e(c1 p0) {
        Object var1 = b.f(this, p0);
        return var1;
    }
}
