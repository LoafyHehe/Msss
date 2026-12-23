// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.i1.h$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.i1;

import ax.pp.c;
import java.util.List;

public final class h$a {

    public final Object a(List p0, n0 p1, c p2) {
        if ((p2 instanceof f) == null || (p2 instanceof f) == 0) {
            // jump to target [offset 17]
        }
        if (r3 == null || r3 == 0) {
            // jump to target [offset 6]
        }
        p2.q0 = p2.q0;
        new f(this, p2);
        if (new f(this, p2).q0 == null || new f(this, p2).q0 == 0) {
            // jump to target [offset 32]
        }
        if (new f(this, p2).q0 == 1) {
            // jump to target [offset 22]
        }
        if (new f(this, p2).q0 != 2) {
            // jump to target [offset 14]
        }
        i.b(new f(this, p2).o0);
        d.u("call to 'resume' before 'invoke' with coroutine");
        return 0;
        i.b(new f(this, p2).o0);
        i.b(new f(this, p2).o0);
        new ArrayList();
        new g(new f(this, p2).Z, new ArrayList(), 0);
        new f(this, p2).Z = new ArrayList();
        new f(this, p2).q0 = 1;
        Object var27 = new f(this, p2).Z.a(new g(new f(this, p2).Z, new ArrayList(), 0), new f(this, p2));
        if (var27 != a.q) {
            // jump to target [offset 3]
        }
        new q();
        Iterator var32 = new ArrayList().iterator();
        boolean var33 = var32.hasNext();
        if (var33 == null || var33 == 0) {
            // jump to target [offset 34]
        }
        Object var37 = var32.next();
        new f(this, p2).Z = new q();
        new f(this, p2).n0 = var32;
        new f(this, p2).q0 = 2;
        Object var41 = var37.invoke(new f(this, p2));
        if (var41 != a.q) {
            // jump to target [offset -22]
        }
        return a.q;
        if (new q().q != null && new q().q != 0) {
            // jump to target [offset 5]
        }
        new q().q = var41;
        q0.b(new q().q, var41);
        if (new q().q != null && new q().q != 0) {
            // jump to target [offset 5]
        }
        return m.a;
        throw m.a;
    }
}
