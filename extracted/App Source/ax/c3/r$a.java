// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c3.r$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c3;

import ax.g3.k;
import ax.k3.r;
import ax.mf.u;
import ax.v2.m;
import java.util.Map;

final class r$a {

    private final r a;
    private final Map b;
    private final Map c;
    private f$a d;
    private boolean e;
    private q$a f;
    private int g;
    private e$a h;
    private m i;
    private k j;

    public r$a(r p0, q$a p1) {
        new Object();
        new Object().a = p0;
        new Object().f = p1;
        new HashMap();
        new Object().b = new HashMap();
        new HashMap();
        new Object().c = new HashMap();
        new Object().e = 1;
        return;
    }

    public static d0$a a(Class p0, f$a p1) {
        d0$a var1 = r$a.g(p0, p1);
        return var1;
    }

    public static d0$a b(Class p0) {
        d0$a var1 = r$a.j(p0);
        return var1;
    }

    public static d0$a c(r$a p0, f$a p1) {
        d0$a var1 = p0.k(p1);
        return var1;
    }

    public static d0$a d(Class p0, f$a p1) {
        d0$a var1 = r$a.i(p0, p1);
        return var1;
    }

    public static d0$a e(Class p0, f$a p1) {
        d0$a var1 = r$a.h(p0, p1);
        return var1;
    }

    private static d0$a g(Class p0, f$a p1) {
        d0$a var1 = r.j(p0, p1);
        return var1;
    }

    private static d0$a h(Class p0, f$a p1) {
        d0$a var1 = r.j(p0, p1);
        return var1;
    }

    private static d0$a i(Class p0, f$a p1) {
        d0$a var1 = r.j(p0, p1);
        return var1;
    }

    private static d0$a j(Class p0) {
        d0$a var1 = r.i(p0);
        return var1;
    }

    private d0$a k(f$a p0) {
        new w0$b(p0, this.a);
        return new w0$b(p0, this.a);
    }

    private u l(int p0) {
        Integer var1 = Integer.valueOf(p0);
        Object var2 = this.b.get(var1);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 3]
        }
        return var2;
        Object var7 = a.e(this.d);
        if (p0 == null || p0 == 0) {
            // jump to target [offset 76]
        }
        if (p0 == 1) {
            // jump to target [offset 57]
        }
        if (p0 == 2) {
            // jump to target [offset 41]
        }
        if (p0 == 3) {
            // jump to target [offset 22]
        }
        if (p0 != 4) {
            // jump to target [offset 8]
        }
        new q(this, var7);
        String var24 = d.c(p0, "Unrecognized contentType: ");
        g.l(var24);
        return 0;
        Class var27 = Class.forName("androidx.media3.exoplayer.rtsp.RtspMediaSource$Factory");
        Class var28 = var27.asSubclass(new q(this, var7));
        new p(var28);
        Class var30 = HlsMediaSource$Factory.class.asSubclass(new p(var28));
        new o(var30, var28);
        Class var32 = Class.forName("androidx.media3.exoplayer.smoothstreaming.SsMediaSource$Factory");
        Class var33 = var32.asSubclass(new o(var30, var28));
        new n(var33, var28);
        Class var35 = Class.forName("androidx.media3.exoplayer.dash.DashMediaSource$Factory");
        Class var36 = var35.asSubclass(var33);
        new m(var36, var28);
        Integer var38 = Integer.valueOf(0);
        Object var39 = this.b.put(var38, var36);
        return var36;
    }

    public d0$a f(int p0) {
        Integer var1 = Integer.valueOf(p0);
        Object var2 = this.c.get(var1);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 3]
        }
        return var2;
        u var7 = this.l(p0);
        Object var8 = var7.get();
        if (this.h == null || this.h == 0) {
            // jump to target [offset 5]
        }
        d0$a var12 = var8.e(this.h);
        if (this.i == null || this.i == 0) {
            // jump to target [offset 5]
        }
        d0$a var16 = var8.f(this.i);
        if (this.j == null || this.j == 0) {
            // jump to target [offset 5]
        }
        d0$a var20 = var8.g(this.j);
        d0$a var21 = var8.a(this.f);
        d0$a var22 = var8.c(this.e);
        d0$a var23 = var8.b(this.g);
        Integer var24 = Integer.valueOf(p0);
        Object var25 = this.c.put(var24, var8);
        return var8;
    }

    public void m(e$a p0) {
        this.h = p0;
        Collection var2 = this.c.values();
        Iterator var3 = var2.iterator();
        boolean var4 = var3.hasNext();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 12]
        }
        Object var8 = var3.next();
        d0$a var9 = var8.e(p0);
        return;
    }

    public void n(int p0) {
        this.g = p0;
        r var2 = this.a.b(p0);
        return;
    }

    public void o(f$a p0) {
        if (p0 == this.d) {
            // jump to target [offset 14]
        }
        this.d = p0;
        this.b.clear();
        this.c.clear();
        return;
    }

    public void p(m p0) {
        this.i = p0;
        Collection var2 = this.c.values();
        Iterator var3 = var2.iterator();
        boolean var4 = var3.hasNext();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 12]
        }
        Object var8 = var3.next();
        d0$a var9 = var8.f(p0);
        return;
    }

    public void q(int p0) {
        if ((this.a instanceof k) == null || (this.a instanceof k) == 0) {
            // jump to target [offset 7]
        }
        k var4 = this.a.m(p0);
        return;
    }

    public void r(k p0) {
        this.j = p0;
        Collection var2 = this.c.values();
        Iterator var3 = var2.iterator();
        boolean var4 = var3.hasNext();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 12]
        }
        Object var8 = var3.next();
        d0$a var9 = var8.g(p0);
        return;
    }

    public void s(boolean p0) {
        this.e = p0;
        r var2 = this.a.g(p0);
        Collection var3 = this.c.values();
        Iterator var4 = var3.iterator();
        boolean var5 = var4.hasNext();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 12]
        }
        Object var9 = var4.next();
        d0$a var10 = var9.c(p0);
        return;
    }

    public void t(q$a p0) {
        this.f = p0;
        r var2 = this.a.a(p0);
        Collection var3 = this.c.values();
        Iterator var4 = var3.iterator();
        boolean var5 = var4.hasNext();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 12]
        }
        Object var9 = var4.next();
        d0$a var10 = var9.a(p0);
        return;
    }
}
