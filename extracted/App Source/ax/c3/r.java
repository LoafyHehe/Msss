// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c3.r (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c3;

import android.content.Context;
import ax.g3.k;
import ax.j2.s;
import ax.j2.v;
import ax.k3.n;
import ax.k3.r;
import ax.v2.m;

public final class r implements m0 {

    private final r$a a;
    private f$a b;
    private q$a c;
    private d0$a d;
    private t e;
    private k f;
    private long g;
    private long h;
    private long i;
    private float j;
    private float k;
    private boolean l;

    public r(Context p0, r p1) {
        k$a var1 = new k$a(p0);
        this(var1, p1);
        return;
    }

    public r(f$a p0, r p1) {
        super();
        this.b = p0;
        g var1 = new g();
        this.c = var1;
        r$a var2 = new r$a(p1, var1);
        this.a = var2;
        var2.o(p0);
        this.g = -9223372036854775807L;
        this.h = -9223372036854775807L;
        this.i = -9223372036854775807L;
        this.j = -8388609;
        this.k = -8388609;
        this.l = true;
        return;
    }

    public static n[] h(r p0, s p1) {
        n[] var1 = p0.m(p1);
        return var1;
    }

    public static d0$a i(Class p0) {
        d0$a var1 = r.p(p0);
        return var1;
    }

    public static d0$a j(Class p0, f$a p1) {
        d0$a var1 = r.q(p0, p1);
        return var1;
    }

    private n[] m(s p0) {
        boolean var1 = this.c.a(p0);
        if (var1) {
            q var2 = this.c.c(p0);
            m var3 = new m(var2, null);
        } else {
            r$b var4 = new r$b(p0);
        }
        new n[1][0] = var4;
        return new n[1];
    }

    private static d0 n(v p0, d0 p1) {
        if (Long.compare(p0.f.b, 0L) == 0) {
            if (Long.compare(p0.f.d, -9223372036854775808L) == 0) {
                if (!p0.f.f) {
                    return p1;
                }
            }
        }
        f$b var1 = new f$b(p1);
        f$b var2 = var1.n(p0.f.b);
        f$b var3 = var2.l(p0.f.d);
        f$b var4 = var3.k((!p0.f.g));
        f$b var5 = var4.i(p0.f.e);
        f$b var6 = var5.m(p0.f.f);
        f$b var7 = var6.j(p0.f.h);
        f var8 = var7.h();
        return var8;
    }

    private d0 o(v p0, d0 p1) {
        Object var1 = a.e(p0.b);
        Class var2 = p0.b.getClass();
        return p1;
    }

    private static d0$a p(Class p0) {
        Constructor var1 = p0.getConstructor(null);
        Object var2 = var1.newInstance(null);
        return var2;
        a.l(var3);
        return null;
    }

    private static d0$a q(Class p0, f$a p1) {
        new Class[1][0] = f$a.class;
        Constructor var1 = p0.getConstructor(new Class[1]);
        new Object[1][0] = p1;
        Object var2 = var1.newInstance(new Object[1]);
        return var2;
        a.l(var3);
        return null;
    }

    public d0$a a(q$a p0) {
        r var1 = this.u(p0);
        return var1;
    }

    public d0$a b(int p0) {
        r var1 = this.l(p0);
        return var1;
    }

    @Deprecated
    public d0$a c(boolean p0) {
        r var1 = this.k(p0);
        return var1;
    }

    public d0 d(v p0) {
        Object var1 = a.e(p0.b);
        String var2 = p0.b.a.getScheme();
        if (var2 != null) {
            boolean var3 = var2.equals("ssai");
            if (var3) {
                Object var4 = a.e(this.d);
                d0 var5 = var4.d(p0);
                return var5;
            }
        }
        boolean var6 = Objects.equals(p0.b.b, "application/x-image-uri");
        if (var6) {
            long var7 = l0.c1(p0.b.i);
            Object var8 = a.e(this.e);
            v$b var9 = new v$b(var7, var8);
            v var10 = var9.h(p0);
            return var10;
        }
        int var11 = l0.E0(p0.b.a, p0.b.b);
        if (Long.compare(p0.b.i, -9223372036854775807L) != 0) {
            this.a.q(1);
        }
        d0$a var12 = this.a.f(var11);
        v$g$a var13 = p0.d.a();
        if (Long.compare(p0.d.a, -9223372036854775807L) == 0) {
            v$g$a var14 = var13.k(this.g);
        }
        if (Float.compare(p0.d.d, -8388609) == 0) {
            v$g$a var15 = var13.j(this.j);
        }
        if (Float.compare(p0.d.e, -8388609) == 0) {
            v$g$a var16 = var13.h(this.k);
        }
        if (Long.compare(p0.d.b, -9223372036854775807L) == 0) {
            v$g$a var17 = var13.i(this.h);
        }
        if (Long.compare(p0.d.c, -9223372036854775807L) == 0) {
            v$g$a var18 = var13.g(this.i);
        }
        v$g var19 = var13.f();
        boolean var20 = var19.equals(p0.d);
        if (!var20) {
            v$c var21 = p0.a();
            v$c var22 = var21.b(var19);
            v var23 = var22.a();
        }
        d0 var24 = var12.d(var23);
        Object var25 = l0.i(var23.b);
        boolean var26 = var25.f.isEmpty();
        if (!var26) {
            int var27 = var25.f.size();
            new d0[(var27 + 1)][0] = var24;
            int var28 = var25.f.size();
            if (0 < var28) {
                if (this.l) {
                    s$b var29 = new s$b();
                    Object var30 = var25.f.get(0);
                    s$b var31 = var29.y0(var30.b);
                    Object var32 = var25.f.get(0);
                    s$b var33 = var31.n0(var32.c);
                    Object var34 = var25.f.get(0);
                    s$b var35 = var33.A0(var34.d);
                    Object var36 = var25.f.get(0);
                    s$b var37 = var35.w0(var36.e);
                    Object var38 = var25.f.get(0);
                    s$b var39 = var37.l0(var38.f);
                    Object var40 = var25.f.get(0);
                    s$b var41 = var39.j0(var40.g);
                    s var42 = var41.P();
                    l var43 = new l(this, var42);
                    w0$b var44 = new w0$b(this.b, var43);
                    boolean var45 = this.c.a(var42);
                    if (var45) {
                        s$b var46 = var42.b();
                        s$b var47 = var46.y0("application/x-media3-cues");
                        s$b var48 = var47.U(var42.o);
                        int var49 = this.c.b(var42);
                        s$b var50 = var48.Y(var49);
                        s var51 = var50.P();
                    }
                    w0$b var52 = var44.j(0, var51);
                    if (this.f != null) {
                        w0$b var53 = var52.m(this.f);
                    }
                    Object var54 = var25.f.get(0);
                    String var55 = var54.a.toString();
                    v var56 = v.c(var55);
                    w0 var57 = var52.i(var56);
                    new d0[(var27 + 1)][(0 + 1)] = var57;
                } else {
                    g1$b var58 = new g1$b(this.b);
                    if (this.f != null) {
                        g1$b var59 = var58.b(this.f);
                    }
                    Object var60 = var25.f.get(0);
                    g1 var61 = var58.a(var60, -9223372036854775807L);
                    new d0[(var27 + 1)][(0 + 1)] = var61;
                }
                continue;
            }
            p0 var62 = new p0(new d0[(var27 + 1)]);
        }
        d0 var63 = r.n(var23, var62);
        d0 var64 = this.o(var23, var63);
        return var64;
        a.l(var65);
        return null;
    }

    public d0$a e(e$a p0) {
        r var1 = this.r(p0);
        return var1;
    }

    public d0$a f(m p0) {
        r var1 = this.s(p0);
        return var1;
    }

    public d0$a g(k p0) {
        r var1 = this.t(p0);
        return var1;
    }

    @Deprecated
    public r k(boolean p0) {
        this.l = p0;
        this.a.s(p0);
        return this;
    }

    public r l(int p0) {
        this.a.n(p0);
        return this;
    }

    public r r(e$a p0) {
        Object var1 = a.e(p0);
        this.a.m(var1);
        return this;
    }

    public r s(m p0) {
        Object var1 = a.f(p0, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order ");
        this.a.p(var1);
        return this;
    }

    public r t(k p0) {
        Object var1 = a.f(p0, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to r");
        this.f = var1;
        this.a.r(p0);
        return this;
    }

    public r u(q$a p0) {
        Object var1 = a.e(p0);
        this.c = var1;
        this.a.t(p0);
        return this;
    }
}
