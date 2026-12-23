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
        super();
        this.a = p0;
        ArrayList var2 = new ArrayList();
        this.b = var2;
        ArrayList var3 = new ArrayList();
        this.c = var3;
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
        return (var1 ^ var1);
    }

    public final void d(Iterable p0) {
        this.b.clear();
        this.c.clear();
        Iterator var1 = p0.iterator();
        boolean var2 = var1.hasNext();
        if (var2) {
            Object var3 = var1.next();
            boolean var4 = this.b(var3);
            if (!var4) { continue; }
            boolean var5 = this.b.add(var3);
            continue;
        }
        int var6 = this.b.size();
        if (0 < var6) {
            Object var7 = this.b.get(0);
            boolean var8 = this.c.add(var7.a);
            continue;
        }
        boolean var9 = this.b.isEmpty();
        if (var9) {
            this.a.b(this);
        } else {
            Class var10 = this.a.getClass();
            boolean var11 = this.a.d.add(this);
            if (var11) {
                int var12 = this.a.d.size();
                if (var12 == 1) {
                    Object var13 = this.a.a();
                    this.a.e = var13;
                    g var14 = g.e();
                    StringBuilder var15 = new StringBuilder();
                    Class var16 = this.a.getClass();
                    String var17 = var16.getSimpleName();
                    var15.append(var17);
                    var15.append(": initial state = ");
                    var15.append(this.a.e);
                    String var18 = var15.toString();
                    var14.a(j.a, var18);
                    this.a.d();
                } else {
                    this.a(this.a.e);
                    this.e(this.e, this.d);
                    return;
                }
            }
        }
        throw var19;
    }

    public final void e(c$a p0, Object p1) {
        boolean var1 = this.b.isEmpty();
        if (!var1) {
            if (p0 == null) {
            } else {
                if (p1 != null) {
                    boolean var2 = this.c(p1);
                    if (var2) {
                    } else {
                        p0.a(this.b);
                        return;
                    }
                }
                p0.b(this.b);
            }
        }
        return;
    }
}
