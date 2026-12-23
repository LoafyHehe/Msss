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
        super();
        this.a = p0;
        this.f = p1;
        HashMap var1 = new HashMap();
        this.b = var1;
        HashMap var2 = new HashMap();
        this.c = var2;
        this.e = true;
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
        w0$b var1 = new w0$b(p0, this.a);
        return var1;
    }

    private u l(int p0) {
        Integer var1 = Integer.valueOf(p0);
        Object var2 = this.b.get(var1);
        if (var2 != null) {
            return var2;
        }
        Object var3 = a.e(this.d);
        if (p0 != 0) {
            if (p0 != 1) {
                if (p0 != 2) {
                    if (p0 != 3) {
                        if (p0 == 4) {
                            q var4 = new q(this, var3);
                        } else {
                            String var5 = d.c(p0, "Unrecognized contentType: ");
                            g.l(var5);
                            return null;
                            Class var6 = Class.forName("androidx.media3.exoplayer.rtsp.RtspMediaSource$Factory");
                            Class var7 = var6.asSubclass(d0$a.class);
                            p var8 = new p(var7);
                            Class var9 = HlsMediaSource$Factory.class.asSubclass(d0$a.class);
                            o var10 = new o(var9, var3);
                            Class var11 = Class.forName("androidx.media3.exoplayer.smoothstreaming.SsMediaSource$Factory");
                            Class var12 = var11.asSubclass(d0$a.class);
                            n var13 = new n(var12, var3);
                            continue;
                            Class var14 = Class.forName("androidx.media3.exoplayer.dash.DashMediaSource$Factory");
                            Class var15 = var14.asSubclass(d0$a.class);
                            m var16 = new m(var15, var3);
                            continue;
                        }
                    }
                }
            }
        }
        Integer var17 = Integer.valueOf(p0);
        Object var18 = this.b.put(var17, var4);
        return var4;
    }

    public d0$a f(int p0) {
        Integer var1 = Integer.valueOf(p0);
        Object var2 = this.c.get(var1);
        if (var2 != null) {
            return var2;
        }
        u var3 = this.l(p0);
        Object var4 = var3.get();
        if (this.h != null) {
            d0$a var5 = var4.e(this.h);
        }
        if (this.i != null) {
            d0$a var6 = var4.f(this.i);
        }
        if (this.j != null) {
            d0$a var7 = var4.g(this.j);
        }
        d0$a var8 = var4.a(this.f);
        d0$a var9 = var4.c(this.e);
        d0$a var10 = var4.b(this.g);
        Integer var11 = Integer.valueOf(p0);
        Object var12 = this.c.put(var11, var4);
        return var4;
    }

    public void m(e$a p0) {
        this.h = p0;
        Collection var1 = this.c.values();
        Iterator var2 = var1.iterator();
        boolean var3 = var2.hasNext();
        if (var3) {
            Object var4 = var2.next();
            d0$a var5 = var4.e(p0);
            continue;
        }
        return;
    }

    public void n(int p0) {
        this.g = p0;
        r var1 = this.a.b(p0);
        return;
    }

    public void o(f$a p0) {
        if (p0 != this.d) {
            this.d = p0;
            this.b.clear();
            this.c.clear();
        }
        return;
    }

    public void p(m p0) {
        this.i = p0;
        Collection var1 = this.c.values();
        Iterator var2 = var1.iterator();
        boolean var3 = var2.hasNext();
        if (var3) {
            Object var4 = var2.next();
            d0$a var5 = var4.f(p0);
            continue;
        }
        return;
    }

    public void q(int p0) {
        if ((this.a instanceof k)) {
            k var1 = this.a.m(p0);
        }
        return;
    }

    public void r(k p0) {
        this.j = p0;
        Collection var1 = this.c.values();
        Iterator var2 = var1.iterator();
        boolean var3 = var2.hasNext();
        if (var3) {
            Object var4 = var2.next();
            d0$a var5 = var4.g(p0);
            continue;
        }
        return;
    }

    public void s(boolean p0) {
        this.e = p0;
        r var1 = this.a.g(p0);
        Collection var2 = this.c.values();
        Iterator var3 = var2.iterator();
        boolean var4 = var3.hasNext();
        if (var4) {
            Object var5 = var3.next();
            d0$a var6 = var5.c(p0);
            continue;
        }
        return;
    }

    public void t(q$a p0) {
        this.f = p0;
        r var1 = this.a.a(p0);
        Collection var2 = this.c.values();
        Iterator var3 = var2.iterator();
        boolean var4 = var3.hasNext();
        if (var4) {
            Object var5 = var3.next();
            d0$a var6 = var5.a(p0);
            continue;
        }
        return;
    }
}
