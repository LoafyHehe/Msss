// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.l8.e (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.l8;

import ax.f8.e;
import ax.f8.g;
import ax.i8.d;
import ax.i8.h;
import ax.i8.j;
import ax.i8.l;
import ax.i8.m;
import ax.n8.a;
import java.io.File;
import java.util.List;
import java.util.Map;

final class e {

    private final List a;
    private final List b;
    private e c;
    private Object d;
    private int e;
    private int f;
    private Class g;
    private f$e h;
    private j i;
    private Map j;
    private Class k;
    private boolean l;
    private boolean m;
    private h n;
    private g o;
    private h p;
    private boolean q;
    private boolean r;

    public e() {
        new Object();
        new ArrayList();
        new Object().a = new ArrayList();
        new ArrayList();
        new Object().b = new ArrayList();
        return;
    }

    public void a() {
        this.c = 0;
        this.d = 0;
        this.n = 0;
        this.g = 0;
        this.k = 0;
        this.i = 0;
        this.o = 0;
        this.j = 0;
        this.p = 0;
        this.a.clear();
        this.l = 0;
        this.b.clear();
        this.m = 0;
        return;
    }

    public List b() {
        if (this.m != null && this.m != 0) {
            // jump to target [offset 85]
        }
        this.m = 1;
        this.b.clear();
        List var6 = this.f();
        int var7 = var6.size();
        if (0 >= var7) {
            // jump to target [offset 65]
        }
        Object var11 = var6.get(0);
        boolean var12 = this.b.contains(var11.a);
        if (var12 != null && var12 != 0) {
            // jump to target [offset 9]
        }
        boolean var16 = this.b.add(var11.a);
        int var17 = var11.b.size();
        if (0 >= var17) {
            // jump to target [offset 30]
        }
        Object var21 = var11.b.get(0);
        boolean var22 = this.b.contains(var21);
        if (var22 != null && var22 != 0) {
            // jump to target [offset 13]
        }
        Object var26 = var11.b.get(0);
        boolean var27 = this.b.add(var26);
        return this.b;
    }

    public a c() {
        a var1 = this.h.a();
        return var1;
    }

    public h d() {
        return this.p;
    }

    public int e() {
        return this.f;
    }

    public List f() {
        if (this.l != null && this.l != 0) {
            // jump to target [offset 57]
        }
        this.l = 1;
        this.a.clear();
        h var6 = this.c.f();
        List var7 = var6.f(this.d);
        int var8 = var7.size();
        if (0 >= var8) {
            // jump to target [offset 30]
        }
        Object var12 = var7.get(0);
        m$a var13 = var12.b(this.d, this.e, this.f, this.i);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 7]
        }
        boolean var17 = this.a.add(var13);
        return this.a;
    }

    public q g(Class p0) {
        h var1 = this.c.f();
        q var2 = var1.e(p0, this.g, this.k);
        return var2;
    }

    public List h(File p0) {
        h var1 = this.c.f();
        List var2 = var1.f(p0);
        return var2;
    }

    public j i() {
        return this.i;
    }

    public g j() {
        return this.o;
    }

    public List k() {
        h var1 = this.c.f();
        Class var2 = this.d.getClass();
        List var3 = var1.g(var2, this.g, this.k);
        return var3;
    }

    public l l(s p0) {
        h var1 = this.c.f();
        l var2 = var1.h(p0);
        return var2;
    }

    public h m() {
        return this.n;
    }

    public d n(Object p0) {
        h var1 = this.c.f();
        d var2 = var1.j(p0);
        return var2;
    }

    public m o(Class p0) {
        Object var1 = this.j.get(p0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 29]
        }
        boolean var5 = this.j.isEmpty();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 16]
        }
        if (this.q != null && this.q != 0) {
            // jump to target [offset 3]
        }
        e.h("Missing transformation for ", p0, ". If you wish to ignore unknown resource types, use the optional transformation methods.");
        return 0;
        b var14 = b.c();
        return var14;
        return "Missing transformation for ";
    }

    public int p() {
        return this.e;
    }

    public boolean q(Class p0) {
        q var1 = this.g(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public e r(e p0, Object p1, h p2, int p3, int p4, h p5, Class p6, Class p7, g p8, j p9, Map p10, boolean p11, boolean p12, f$e p13) {
        this.c = p0;
        this.d = p1;
        this.n = p2;
        this.e = p3;
        this.f = p4;
        this.p = p5;
        this.g = p6;
        this.h = p13;
        this.k = p7;
        this.o = p8;
        this.i = p9;
        this.j = p10;
        this.q = p11;
        this.r = p12;
        return this;
    }

    public boolean s(s p0) {
        h var1 = this.c.f();
        boolean var2 = var1.k(p0);
        return var2;
    }

    public boolean t() {
        return this.r;
    }

    public boolean u(h p0) {
        List var1 = this.f();
        int var2 = var1.size();
        if (0 >= var2) {
            // jump to target [offset 21]
        }
        Object var6 = var1.get(0);
        boolean var7 = var6.a.equals(p0);
        if (var7 == null || var7 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }
}
