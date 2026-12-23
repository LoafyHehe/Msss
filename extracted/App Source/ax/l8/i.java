// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.l8.i (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.l8;

import ax.c9.g;
import ax.f8.e;
import ax.f8.g;
import ax.i8.h;
import ax.i8.j;
import ax.n8.h;
import ax.o8.a;
import java.util.Map;

public class i implements k, h$a, n$a {

    private final Map a;
    private final m b;
    private final h c;
    private final i$b d;
    private final Map e;
    private final v f;
    private final i$c g;
    private final i$a h;
    private ReferenceQueue i;

    public i(h p0, a$a p1, a p2, a p3, a p4) {
        new i(p0, p1, p2, p3, p4, 0, 0, 0, 0, 0, 0);
        return;
    }

    public i(h p0, a$a p1, a p2, a p3, a p4, Map p5, m p6, Map p7, i$b p8, i$a p9, v p10) {
        new Object();
        new Object().c = p0;
        new i$c(p1);
        new Object().g = new i$c(p1);
        if (p7 != null && p7 != 0) {
            // jump to target [offset 7]
        }
        new HashMap();
        new Object().e = new HashMap();
        if (p6 != null && p6 != 0) {
            // jump to target [offset 7]
        }
        new m();
        new Object().b = new m();
        if (p5 != null && p5 != 0) {
            // jump to target [offset 7]
        }
        new HashMap();
        new Object().a = new HashMap();
        if (p8 != null && p8 != 0) {
            // jump to target [offset 7]
        }
        new i$b(p2, p3, p4, new Object());
        new Object().d = new i$b(p2, p3, p4, new Object());
        if (p9 != null && p9 != 0) {
            // jump to target [offset 7]
        }
        new i$a(new i$c(p1));
        new Object().h = new i$a(new i$c(p1));
        if (p10 != null && p10 != 0) {
            // jump to target [offset 7]
        }
        new v();
        new Object().f = new v();
        p0.e(new Object());
        return;
    }

    private n e(h p0) {
        s var1 = this.c.d(p0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        if ((0 instanceof n) == null || (0 instanceof n) == 0) {
            // jump to target [offset 5]
        }
        return 0;
        new n(0, 1);
        return new n(0, 1);
    }

    private ReferenceQueue f() {
        if (this.i != null && this.i != 0) {
            // jump to target [offset 25]
        }
        new ReferenceQueue();
        this.i = new ReferenceQueue();
        MessageQueue var6 = Looper.myQueue();
        new i$e(this.e, this.i);
        var6.addIdleHandler(new i$e(this.e, this.i));
        return this.i;
    }

    private n h(h p0, boolean p1) {
        if (p1 != null && p1 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        Object var5 = this.e.get(p0);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 20]
        }
        Object var9 = var5.get();
        if (var9 == null || var9 == 0) {
            // jump to target [offset 6]
        }
        var9.a();
        return var9;
        Object var15 = this.e.remove(p0);
        return var9;
        return this.e;
    }

    private n i(h p0, boolean p1) {
        if (p1 != null && p1 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        n var5 = this.e(0);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 19]
        }
        var5.a();
        ReferenceQueue var10 = this.f();
        new i$f(0, var5, var10);
        Object var12 = this.e.put(0, new i$f(0, var5, var10));
        return var5;
    }

    private static void j(String p0, long p1, h p2) {
        StringBuilder var1 = g.k(p0, " in ");
        double var2 = d.a(p1, r3);
        StringBuilder var3 = var1.append(var2, r3);
        StringBuilder var4 = var1.append("ms, key: ");
        StringBuilder var5 = var1.append(p2);
        String var6 = var1.toString();
        int var7 = Log.v("Engine", var6);
        return;
    }

    public void a(s p0) {
        i.b();
        this.f.a(p0);
        return;
    }

    public void b(j p0, h p1) {
        i.b();
        Object var2 = this.a.get(p1);
        boolean var3 = p0.equals(var2);
        if (var3 == null || var3 == 0) {
            // jump to target [offset 7]
        }
        Object var7 = this.a.remove(p1);
        return;
    }

    public void c(h p0, n p1) {
        i.b();
        Object var2 = this.e.remove(p0);
        boolean var3 = p1.c();
        if (var3 == null || var3 == 0) {
            // jump to target [offset 8]
        }
        s var7 = this.c.c(p0, p1);
        return;
        this.f.a(p1);
        return;
    }

    public void d(h p0, n p1) {
        i.b();
        if (p1 == null || p1 == 0) {
            // jump to target [offset 25]
        }
        p1.e(p0, this);
        boolean var6 = p1.c();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 16]
        }
        ReferenceQueue var10 = this.f();
        new i$f(p0, p1, var10);
        Object var12 = this.e.put(p0, new i$f(p0, p1, var10));
        Object var13 = this.a.remove(p0);
        return;
    }

    public i$d g(e p0, Object p1, h p2, int p3, int p4, Class p5, Class p6, g p7, h p8, Map p9, boolean p10, boolean p11, j p12, boolean p13, boolean p14, boolean p15, g p16) {
        i.b();
        long var2 = d.b();
        l var3 = this.b.a(p1, p2, p3, p4, p9, p5, p6, p12);
        n var4 = this.i(var3, p13);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 19]
        }
        p16.a(var4, a.n0);
        boolean var9 = Log.isLoggable("Engine", 2);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 7]
        }
        i.j("Loaded resource from cache", var2, r4, var3);
        return 0;
        n var15 = this.h(var3, "Loaded resource from cache");
        if (var15 == null || var15 == 0) {
            // jump to target [offset 19]
        }
        p16.a(var15, a.n0);
        boolean var20 = Log.isLoggable("Engine", 2);
        if (var20 == null || var20 == 0) {
            // jump to target [offset 7]
        }
        i.j("Loaded resource from active resources", var2, r4, var3);
        return 0;
        Object var26 = this.a.get(var3);
        if (var26 == null || var26 == 0) {
            // jump to target [offset 22]
        }
        var26.d(p16);
        boolean var31 = Log.isLoggable("Engine", 2);
        if (var31 == null || var31 == 0) {
            // jump to target [offset 7]
        }
        i.j("Added to existing load", var2, r4, var3);
        new i$d(p16, var26);
        return new i$d(p16, var26);
        j var38 = this.d.a(var3, new i$d(p16, var26), p14);
        f var39 = this.h.a(p0, p1, var3, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p15, p12, var38);
        Object var40 = this.a.put(var3, var38);
        var38.d(p16);
        var38.p(var39);
        boolean var43 = Log.isLoggable("Engine", 2);
        if (var43 == null || var43 == 0) {
            // jump to target [offset 7]
        }
        i.j("Started new load", var2, r4, var3);
        new i$d(p16, var38);
        return new i$d(p16, var38);
    }

    public void k(s p0) {
        i.b();
        if ((p0 instanceof n) == null || (p0 instanceof n) == 0) {
            // jump to target [offset 8]
        }
        p0.d();
        return;
        g.l("Cannot release anything but an EngineResource");
        return;
    }
}
