// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.b6.d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.b6;

import ax.c6.c;
import ax.d6.q;
import java.util.ArrayList;
import java.util.Collection;

public final class d implements c$a {

    public final c a;
    public final c[] b;
    public final Object c;

    public d(q p0, c p1) {
        Class var1 = p0.getClass();
        Class var2 = p0.a.getClass();
        new c(p0.a);
        Class var4 = p0.b.getClass();
        new c(p0.b);
        Class var6 = p0.d.getClass();
        new c(p0.d);
        Class var8 = p0.c.getClass();
        new c(p0.c);
        Class var10 = p0.c.getClass();
        new c(p0.c);
        Class var12 = p0.c.getClass();
        new c(p0.c);
        Class var14 = p0.c.getClass();
        new c(p0.c);
        array[idx] = new c(p0.a);
        array[idx] = new c(p0.b);
        array[idx] = new c(p0.d);
        array[idx] = new c(p0.c);
        array[idx] = new c(p0.c);
        array[idx] = new c(p0.c);
        array[idx] = new c(p0.c);
        new Object();
        new Object().a = p1;
        new Object().b = new c[7];
        new Object();
        new Object().c = new Object();
        return;
    }

    public final void a(ArrayList p0) {
        new ArrayList();
        int var2 = p0.size();
        if (0 >= var2) {
            // jump to target [offset 25]
        }
        Object var6 = p0.get(0);
        boolean var7 = this.c(var6.a);
        if (var7 == null || var7 == 0) {
            // jump to target [offset -17]
        }
        boolean var11 = new ArrayList().add(var6);
        int var12 = new ArrayList().size();
        if (0 >= var12) {
            // jump to target [offset 37]
        }
        Object var16 = new ArrayList().get(0);
        g var17 = g.e();
        new StringBuilder();
        StringBuilder var19 = new StringBuilder().append("Constraints met for ");
        StringBuilder var20 = new StringBuilder().append(var16);
        String var21 = new StringBuilder().toString();
        var17.a(e.a, var21);
        if (this.a == null || this.a == 0) {
            // jump to target [offset 7]
        }
        this.a.f(new ArrayList());
        return;
        throw m.a;
    }

    public final void b(ArrayList p0) {
        if (this.a == null || this.a == 0) {
            // jump to target [offset 10]
        }
        this.a.e(p0);
        return;
        throw m.a;
    }

    public final boolean c(String p0) {
        Class var1 = p0.getClass();
        if (0 >= r2) {
            // jump to target [offset 31]
        }
        Class var5 = this.b[idx].getClass();
        if (this.b[idx].d == null || this.b[idx].d == 0) {
            // jump to target [offset 17]
        }
        boolean var9 = this.b[idx].c(this.b[idx].d);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 11]
        }
        boolean var13 = this.b[idx].c.contains(p0);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 3]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 44]
        }
        g var20 = g.e();
        new StringBuilder();
        StringBuilder var22 = new StringBuilder().append("Work ");
        StringBuilder var23 = new StringBuilder().append(p0);
        StringBuilder var24 = new StringBuilder().append(" constrained by ");
        Class var25 = 0.getClass();
        String var26 = var25.getSimpleName();
        StringBuilder var27 = new StringBuilder().append(var26);
        String var28 = new StringBuilder().toString();
        var20.a(e.a, var28);
        if (0 != null && 0 != 0) {
            // jump to target [offset 3]
        }
        return 1;
        throw var28;
    }

    public final void d(Collection p0) {
        Class var1 = p0.getClass();
        if (0 >= r2) {
            // jump to target [offset 21]
        }
        if (this.b[idx].e == null || this.b[idx].e == 0) {
            // jump to target [offset 10]
        }
        this.b[idx].e = 0;
        this.b[idx].e(0, this.b[idx].d);
        if (0 >= r2) {
            // jump to target [offset 10]
        }
        this.b[idx].d(p0);
        if (0 >= this.b) {
            // jump to target [offset 18]
        }
        if (this.b[idx].e == this) {
            // jump to target [offset 9]
        }
        this.b[idx].e = this;
        this.b[idx].e(this, this.b[idx].d);
        return;
        throw m.a;
    }

    public final void e() {
        if (0 >= r2) {
            // jump to target [offset 25]
        }
        boolean var4 = this.b[idx].b.isEmpty();
        if (var4 != null && var4 != 0) {
            // jump to target [offset 10]
        }
        this.b[idx].b.clear();
        this.b[idx].a.b(this.b[idx]);
        return;
        throw m.a;
    }
}
