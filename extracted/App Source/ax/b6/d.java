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
        c var3 = new c(p0.a);
        Class var4 = p0.b.getClass();
        c var5 = new c(p0.b);
        Class var6 = p0.d.getClass();
        c var7 = new c(p0.d);
        Class var8 = p0.c.getClass();
        c var9 = new c(p0.c);
        Class var10 = p0.c.getClass();
        c var11 = new c(p0.c);
        Class var12 = p0.c.getClass();
        c var13 = new c(p0.c);
        Class var14 = p0.c.getClass();
        c var15 = new c(p0.c);
        new c[7][0] = var3;
        new c[7][1] = var5;
        new c[7][2] = var7;
        new c[7][3] = var9;
        new c[7][4] = var11;
        new c[7][5] = var13;
        new c[7][6] = var15;
        super();
        this.a = p1;
        this.b = new c[7];
        Object var26 = new Object();
        this.c = var26;
        return;
    }

    public final void a(ArrayList p0) {
        ArrayList var1 = new ArrayList();
        int var2 = p0.size();
        if (0 >= var2) {
            // jump to target [offset 25]
        }
        Object var6 = p0.get(0);
        boolean var7 = this.c(var6.a);
        if (var7 == null || var7 == 0) {
            // jump to target [offset -17]
        }
        boolean var11 = var1.add(var6);
        int var12 = var1.size();
        if (0 >= var12) {
            // jump to target [offset 37]
        }
        Object var16 = var1.get(0);
        g var17 = g.e();
        StringBuilder var18 = new StringBuilder();
        StringBuilder var19 = var18.append("Constraints met for ");
        StringBuilder var20 = var18.append(var16);
        String var21 = var18.toString();
        var17.a(e.a, var21);
        if (this.a == null || this.a == 0) {
            // jump to target [offset 7]
        }
        this.a.f(var1);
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
        Class var5 = this.b[0].getClass();
        if (this.b[0].d == null || this.b[0].d == 0) {
            // jump to target [offset 17]
        }
        boolean var9 = this.b[0].c(this.b[0].d);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 11]
        }
        boolean var13 = this.b[0].c.contains(p0);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 3]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 44]
        }
        g var20 = g.e();
        StringBuilder var21 = new StringBuilder();
        StringBuilder var22 = var21.append("Work ");
        StringBuilder var23 = var21.append(p0);
        StringBuilder var24 = var21.append(" constrained by ");
        Class var25 = 0.getClass();
        String var26 = var25.getSimpleName();
        StringBuilder var27 = var21.append(var26);
        String var28 = var21.toString();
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
        if (this.b[0].e == null || this.b[0].e == 0) {
            // jump to target [offset 10]
        }
        this.b[0].e = 0;
        this.b[0].e(0, this.b[0].d);
        if (0 >= r2) {
            // jump to target [offset 10]
        }
        this.b[0].d(p0);
        if (0 >= this.b) {
            // jump to target [offset 18]
        }
        if (this.b[0].e == this) {
            // jump to target [offset 9]
        }
        this.b[0].e = this;
        this.b[0].e(this, this.b[0].d);
        return;
        throw m.a;
    }

    public final void e() {
        if (0 >= r2) {
            // jump to target [offset 25]
        }
        boolean var4 = this.b[0].b.isEmpty();
        if (var4 != null && var4 != 0) {
            // jump to target [offset 10]
        }
        this.b[0].b.clear();
        this.b[0].a.b(this.b[0]);
        return;
        throw m.a;
    }
}
