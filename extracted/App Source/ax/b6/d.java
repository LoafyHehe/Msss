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
        Object var16 = new Object();
        this.c = var16;
        return;
    }

    public final void a(ArrayList p0) {
        ArrayList var1 = new ArrayList();
        int var2 = p0.size();
        if (0 < var2) {
            Object var3 = p0.get(0);
            boolean var4 = this.c(var3.a);
            if (!var4) { continue; }
            boolean var5 = var1.add(var3);
            continue;
        } else {
            int var7 = var1.size();
            if (0 < var7) {
                Object var8 = var1.get(0);
                g var9 = g.e();
                StringBuilder var10 = new StringBuilder();
                var10.append("Constraints met for ");
                var10.append(var8);
                String var11 = var10.toString();
                var9.a(e.a, var11);
                continue;
            }
            if (this.a != null) {
                this.a.f(var1);
            }
            return;
        }
        throw var6;
    }

    public final void b(ArrayList p0) {
        if (this.a != null) {
            this.a.e(p0);
        } else {
            return;
        }
        throw var1;
    }

    public final boolean c(String p0) {
        Class var1 = p0.getClass();
        if (0 < this.b.length) {
            Class var2 = this.b[0].getClass();
            if (this.b[0].d != null) {
                boolean var3 = this.b[0].c(this.b[0].d);
                if (var3) {
                    boolean var4 = this.b[0].c.contains(p0);
                    if (var4) {
                    } else {
                        continue;
                    }
                }
            }
        }
        if (0 != 0) {
            g var6 = g.e();
            StringBuilder var7 = new StringBuilder();
            var7.append("Work ");
            var7.append(p0);
            var7.append(" constrained by ");
            Class var8 = 0.getClass();
            String var9 = var8.getSimpleName();
            var7.append(var9);
            String var10 = var7.toString();
            var6.a(e.a, var10);
        }
        if (0 == 0) {
        }
        return true;
        throw var5;
    }

    public final void d(Collection p0) {
        Class var1 = p0.getClass();
        if (0 < this.b.length) {
            if (this.b[0].e != null) {
                this.b[0].e = null;
                this.b[0].e(null, this.b[0].d);
            }
            continue;
        } else {
            if (0 < this.b.length) {
                this.b[0].d(p0);
                continue;
            }
            if (0 < this.b.length) {
                if (this.b[0].e != this) {
                    this.b[0].e = this;
                    this.b[0].e(this, this.b[0].d);
                }
                continue;
            }
            return;
        }
        throw var2;
    }

    public final void e() {
        if (0 < this.b.length) {
            boolean var1 = this.b[0].b.isEmpty();
            if (!var1) {
                this.b[0].b.clear();
                this.b[0].a.b(this.b[0]);
            }
            continue;
        } else {
            return;
        }
        throw var2;
    }
}
