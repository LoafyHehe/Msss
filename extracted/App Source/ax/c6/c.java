// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c6.c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c6;

import ax.b6.a;
import ax.d6.i;
import ax.f6.z;
import java.util.ArrayList;

public abstract class c implements a {

    public final i a;
    public final ArrayList b;
    public final ArrayList c;
    public Object d;
    public c$a e;

    public c(i p0) {
        Class var1 = p0.getClass();
        new Object();
        new Object().a = p0;
        new ArrayList();
        new Object().b = new ArrayList();
        new ArrayList();
        new Object().c = new ArrayList();
        return;
    }

    public final void a(Object p0) {
        this.d = p0;
        this.e(this.e, p0);
        return;
    }

    public boolean b(z p0) {
        Class var1 = p0.getClass();
        return p0.j.b;
    }

    public boolean c(Object p0) {
        boolean var1 = p0.booleanValue();
        return var1;
    }

    public final void d(Iterable p0) {
        this.b.clear();
        this.c.clear();
        Iterator var3 = p0.iterator();
        boolean var4 = var3.hasNext();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 19]
        }
        Object var8 = var3.next();
        boolean var9 = this.b(var8);
        if (var9 == null || var9 == 0) {
            // jump to target [offset -17]
        }
        boolean var13 = this.b.add(var8);
        int var14 = this.b.size();
        if (0 >= var14) {
            // jump to target [offset 16]
        }
        Object var18 = this.b.get(0);
        boolean var19 = this.c.add(var18.a);
        boolean var20 = this.b.isEmpty();
        if (var20 == null || var20 == 0) {
            // jump to target [offset 6]
        }
        this.a.b(this);
        Class var25 = this.a.getClass();
        boolean var26 = this.a.d.add(this);
        if (var26 == null || var26 == 0) {
            // jump to target [offset 67]
        }
        int var30 = this.a.d.size();
        if (var30 != 1) {
            // jump to target [offset 53]
        }
        Object var34 = this.a.a();
        this.a.e = var34;
        g var36 = g.e();
        new StringBuilder();
        Class var38 = this.a.getClass();
        String var39 = var38.getSimpleName();
        StringBuilder var40 = new StringBuilder().append(var39);
        StringBuilder var41 = new StringBuilder().append(": initial state = ");
        StringBuilder var42 = new StringBuilder().append(this.a.e);
        String var43 = new StringBuilder().toString();
        var36.a(j.a, var43);
        this.a.d();
        this.a(this.a.e);
        this.e(this.e, this.d);
        return;
        throw this.d;
    }

    public final void e(c$a p0, Object p1) {
        boolean var1 = this.b.isEmpty();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 21]
        }
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        if (p1 == null || p1 == 0) {
            // jump to target [offset 13]
        }
        boolean var11 = this.c(p1);
        if (var11 == null || var11 == 0) {
            // jump to target [offset 3]
        }
        p0.a(this.b);
        return;
        p0.b(this.b);
        return;
    }
}
