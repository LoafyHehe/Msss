// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.a0.c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.a0;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import ax.bd.l0;
import ax.bd.n0;
import ax.f6.z;
import ax.je.g;
import ax.lq.u;
import ax.wp.p;
import ax.y0.w0;
import java.io.Closeable;
import java.util.List;

public class c implements l0, w0 {

    public static final c X;
    public static final c Y;
    public static final c Z;
    public static final c n0;
    public static final c o0;
    public static final c p0;
    public static final c q0;
    public final byte q;

    static {
        new c(3);
        c.X = new c(3);
        new c(4);
        c.Y = new c(4);
        new c(5);
        c.Z = new c(5);
        new c(6);
        c.n0 = new c(6);
        new c(7);
        c.o0 = new c(7);
        new c(8);
        c.p0 = new c(8);
        new c(9);
        c.q0 = new c(9);
        return;
    }

    public c(byte p0) {
        this.q = p0;
        new Object();
        return;
    }

    public static void e(Object p0, String p1) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 3]
        }
        return;
        g.i(p1);
        return;
    }

    public static final void f(Closeable p0, Throwable p1) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 16]
        }
        if (p1 != null && p1 != 0) {
            // jump to target [offset 6]
        }
        p0.close();
        return;
        p0.close();
        return;
        q0.b(p1, p0);
        return;
    }

    public static n0 g(int p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 18]
        }
        if (p0 == 1) {
            // jump to target [offset 8]
        }
        new i();
        return new i();
        new n0(7);
        return new n0(7);
        new i();
        return new i();
    }

    public static final int i(b p0, Object p1, int p2) {
        if (p0.Y != null && p0.Y != 0) {
            // jump to target [offset 4]
        }
        return -1;
        int var5 = a.a(p0.Y, p2, -1.q);
        if (var5 >= 0) {
            // jump to target [offset 3]
        }
        boolean var9 = j.a(p1, -1.X[idx]);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 3]
        }
        return var5;
        if (var9 >= p0.Y) {
            // jump to target [offset 22]
        }
        if (-1.q[idx] != p2) {
            // jump to target [offset 16]
        }
        boolean var20 = j.a(p1, -1.X[idx]);
        if (var20 == null || var20 == 0) {
            // jump to target [offset 3]
        }
        return var9;
        if (var5 < 0) {
            // jump to target [offset 22]
        }
        if (-1.q[idx] != p2) {
            // jump to target [offset 16]
        }
        boolean var31 = j.a(p1, -1.X[idx]);
        if (var31 == null || var31 == 0) {
            // jump to target [offset 3]
        }
        return var5;
        return -1;
        new ConcurrentModificationException();
        throw new ConcurrentModificationException();
    }

    public static List j(Object p0) {
        List var1 = Collections.singletonList(p0);
        Class var2 = var1.getClass();
        return var1;
    }

    public static void k(View p0, g p1) {
        if (p1.X.c == null || p1.X.c == 0) {
            // jump to target [offset 41]
        }
        if (p1.X.c.a == null || p1.X.c.a == 0) {
            // jump to target [offset 37]
        }
        ViewParent var7 = p0.getParent();
        if ((var7 instanceof View) == null || (var7 instanceof View) == 0) {
            // jump to target [offset 15]
        }
        float var11 = var7.getElevation();
        ViewParent var12 = var7.getParent();
        if (p1.X.m == null || p1.X.m == 0) {
            // jump to target [offset 7]
        }
        p1.X.m = 0;
        p1.t();
        return;
    }

    public static void l(ViewGroup p0) {
        Drawable var1 = p0.getBackground();
        if ((var1 instanceof g) == null || (var1 instanceof g) == 0) {
            // jump to target [offset 7]
        }
        c.k(p0, var1);
        return;
    }

    public static final Object m(u p0, u p1, p p2) {
        t.b(2, p2);
        Object var2 = p2.i(p1, p0);
        new q(var2, 0);
        if (new q(var2, 0) != a.q) {
            // jump to target [offset 3]
        }
        Object var7 = p0.L(new q(var2, 0));
        if (var7 != k1.b) {
            // jump to target [offset 3]
        }
        if ((var7 instanceof q) != null && (var7 instanceof q) != 0) {
            // jump to target [offset 7]
        }
        Object var14 = k1.a(var7);
        return var14;
        throw var7.a;
    }

    public static final z n(z p0) {
        String var1 = ConstraintTrackingWorker.class.getName();
        boolean var2 = j.a(p0.c, var1);
        if (var2 != null && var2 != 0) {
            // jump to target [offset 133]
        }
        if (p0.j.d != null && p0.j.d != 0) {
            // jump to target [offset 6]
        }
        if (p0.j.e == null || p0.j.e == 0) {
            // jump to target [offset 125]
        }
        new b$a();
        new b$a().a(p0.e.a);
        Object var14 = new b$a().a.put("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME", p0.c);
        new b(new b$a().a);
        byte[] var16 = b.b(new b(new b$a().a));
        String var17 = ConstraintTrackingWorker.class.getName();
        Class var18 = p0.a.getClass();
        Class var19 = p0.b.getClass();
        Class var20 = p0.f.getClass();
        Class var21 = p0.l.getClass();
        Class var22 = p0.r.getClass();
        new z(p0.a, p0.b, var17, p0.d, new b(new b$a().a), p0.f, p0.g, r8, p0.h, r10, p0.i, r12, p0.j, p0.k, p0.l, p0.m, p0.b, p0.n, r19, p0.o, r21, p0.p, r23, p0.q, p0.r, p0.s, p0.t);
        return new z(p0.a, p0.b, var17, p0.d, new b(new b$a().a), p0.f, p0.g, r8, p0.h, r10, p0.i, r12, p0.j, p0.k, p0.l, p0.m, p0.b, p0.n, r19, p0.o, r21, p0.p, r23, p0.q, p0.r, p0.s, p0.t);
    }

    public static final boolean o() {
        Looper var1 = Looper.myLooper();
        Looper var2 = Looper.getMainLooper();
        if (var1 != var2) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public Object a() {
        Object var1 = ac.X.q.get();
        boolean var2 = var1.a();
        Boolean var3 = Boolean.valueOf(var2);
        return var3;
        Object var5 = zc.X.q.get();
        boolean var6 = var5.a();
        Boolean var7 = Boolean.valueOf(var6);
        return var7;
        rb var9 = qb.X.a();
        String var10 = var9.I();
        return var10;
        dd var12 = cd.X.a();
        long var13 = var12.b();
        Long var14 = Long.valueOf(var13, r1);
        return var14;
        rb var16 = qb.X.a();
        long var17 = var16.O();
        Long var18 = Long.valueOf(var17, r1);
        return var18;
        rb var20 = qb.X.a();
        long var21 = var20.T();
        Long var22 = Long.valueOf(var21, r1);
        return var22;
        Object var24 = xd.X.q.get();
        boolean var25 = var24.b();
        Boolean var26 = Boolean.valueOf(var25);
        return var26;
    }

    public void c() {
        return;
    }

    public void d() {
        return;
    }

    public Activity h() {
        throw 0;
    }
}
