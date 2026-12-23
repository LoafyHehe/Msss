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
        new k$a(p0);
        new r(new k$a(p0), p1);
        return;
    }

    public r(f$a p0, r p1) {
        new Object();
        new Object().b = p0;
        new g();
        new Object().c = new g();
        new r$a(p1, new g());
        new Object().a = new r$a(p1, new g());
        new r$a(p1, new g()).o(p0);
        new Object().g = -9223372036854775807L;
        new Object().h = -9223372036854775807L;
        new Object().i = -9223372036854775807L;
        new Object().j = -8388609;
        new Object().k = -8388609;
        new Object().l = 1;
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
        if (var1 == null || var1 == 0) {
            // jump to target [offset 15]
        }
        q var5 = this.c.c(p0);
        new m(var5, 0);
        new r$b(var5);
        array[idx] = new r$b(var5);
        return new n[1];
    }

    private static d0 n(v p0, d0 p1) {
        if (r5 != null && r5 != 0) {
            // jump to target [offset 15]
        }
        if (r5 != null && r5 != 0) {
            // jump to target [offset 7]
        }
        if (p0.f.f != null && p0.f.f != 0) {
            // jump to target [offset 3]
        }
        return p1;
        new f$b(p1);
        f$b var12 = new f$b(p1).n(p0.f.b, r2);
        f$b var13 = var12.l(p0.f.d, p0.f.b);
        f$b var14 = var13.k(p0.f.g);
        f$b var15 = var14.i(p0.f.e);
        f$b var16 = var15.m(p0.f.f);
        f$b var17 = var16.j(p0.f.h);
        f var18 = var17.h();
        return var18;
    }

    private d0 o(v p0, d0 p1) {
        Object var1 = a.e(p0.b);
        Class var2 = p0.b.getClass();
        return p1;
    }

    private static d0$a p(Class p0) {
        Constructor var1 = p0.getConstructor(0);
        Object var2 = var1.newInstance(0);
        return var2;
        a.l(var2);
        return 0;
    }

    private static d0$a q(Class p0, f$a p1) {
        array[idx] = f$a.class;
        Constructor var2 = p0.getConstructor(new Class[1]);
        array[idx] = p1;
        Object var4 = var2.newInstance(new Object[1]);
        return var4;
        a.l(var4);
        return 0;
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
        if (var2 == null || var2 == 0) {
            // jump to target [offset 23]
        }
        boolean var6 = var2.equals("ssai");
        if (var6 == null || var6 == 0) {
            // jump to target [offset 15]
        }
        Object var10 = a.e(this.d);
        d0 var11 = var10.d(p0);
        return var11;
        boolean var13 = Objects.equals(var11.b.b, "application/x-image-uri");
        if (var13 == null || var13 == 0) {
            // jump to target [offset 26]
        }
        long var17 = l0.c1(var11.b.i, r2);
        Object var18 = a.e(this.e);
        new v$b(var17, r2, var18);
        v var20 = new v$b(var17, r2, var18).h(var11);
        return var20;
        int var22 = l0.E0(var17.a, var17.b);
        if (r6 == null || r6 == 0) {
            // jump to target [offset 7]
        }
        this.a.q(1);
        d0$a var27 = this.a.f(var22);
        v$g$a var28 = var20.d.a();
        if (var20.d != null && var20.d != 0) {
            // jump to target [offset 7]
        }
        v$g$a var32 = var28.k(this.g, r7);
        if (var20.d.d != null && var20.d.d != 0) {
            // jump to target [offset 7]
        }
        v$g$a var36 = var28.j(this.j);
        if (var20.d.e != null && var20.d.e != 0) {
            // jump to target [offset 7]
        }
        v$g$a var40 = var28.h(this.k);
        if (var20.d != null && var20.d != 0) {
            // jump to target [offset 7]
        }
        v$g$a var44 = var28.i(this.h, r7);
        if (var20.d != null && var20.d != 0) {
            // jump to target [offset 7]
        }
        v$g$a var48 = var28.g(this.i, r7);
        v$g var49 = var28.f();
        boolean var50 = var49.equals(var20.d);
        if (var50 != null && var50 != 0) {
            // jump to target [offset 14]
        }
        v$c var54 = var20.a();
        v$c var55 = var54.b(var49);
        v var56 = var55.a();
        d0 var57 = var27.d(var56);
        Object var58 = l0.i(var56.b);
        boolean var59 = var58.f.isEmpty();
        if (var59 != null && var59 != 0) {
            // jump to target [offset 227]
        }
        int var63 = var58.f.size();
        array[idx] = var57;
        int var65 = var58.f.size();
        if (0 >= var65) {
            // jump to target [offset 205]
        }
        if (this.l == null || this.l == 0) {
            // jump to target [offset 169]
        }
        new s$b();
        Object var73 = var58.f.get(0);
        s$b var74 = new s$b().y0(var73.b);
        Object var75 = var58.f.get(0);
        s$b var76 = var74.n0(var75.c);
        Object var77 = var58.f.get(0);
        s$b var78 = var76.A0(var77.d);
        Object var79 = var58.f.get(0);
        s$b var80 = var78.w0(var79.e);
        Object var81 = var58.f.get(0);
        s$b var82 = var80.l0(var81.f);
        Object var83 = var58.f.get(0);
        s$b var84 = var82.j0(var83.g);
        s var85 = var84.P();
        new l(this, var85);
        new w0$b(this.b, new l(this, var85));
        boolean var88 = this.c.a(var85);
        if (var88 == null || var88 == 0) {
            // jump to target [offset 32]
        }
        s$b var92 = var85.b();
        s$b var93 = var92.y0("application/x-media3-cues");
        s$b var94 = var93.U(var85.o);
        int var95 = this.c.b(var85);
        s$b var96 = var94.Y(var95);
        s var97 = var96.P();
        w0$b var98 = new w0$b(this.b, new l(this, var85)).j(0, var97);
        if (this.f == null || this.f == 0) {
            // jump to target [offset 5]
        }
        w0$b var102 = var98.m(this.f);
        Object var103 = var58.f.get(0);
        String var104 = var103.a.toString();
        v var105 = v.c(var104);
        w0 var106 = var98.i(var105);
        array[idx] = var106;
        new g1$b(this.b);
        if (this.f == null || this.f == 0) {
            // jump to target [offset 5]
        }
        g1$b var112 = new g1$b(this.b).b(this.f);
        Object var113 = var58.f.get(0);
        g1 var114 = new g1$b(this.b).a(var113, -9223372036854775807L, r5);
        array[idx] = var114;
        new p0(new d0[var63]);
        d0 var117 = r.n(var56, new p0(new d0[var63]));
        d0 var118 = this.o(var56, var117);
        return var118;
        a.l(var118);
        // ... (2 additional opcodes)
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
