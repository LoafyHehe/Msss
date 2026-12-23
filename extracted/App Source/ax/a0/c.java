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
        c var1 = new c(3);
        c.X = var1;
        c var2 = new c(4);
        c.Y = var2;
        c var3 = new c(5);
        c.Z = var3;
        c var4 = new c(6);
        c.n0 = var4;
        c var5 = new c(7);
        c.o0 = var5;
        c var6 = new c(8);
        c.p0 = var6;
        c var7 = new c(9);
        c.q0 = var7;
        return;
    }

    public c(byte p0) {
        this.q = p0;
        super();
        return;
    }

    public static void e(Object p0, String p1) {
        if (p0 != null) {
            return;
        }
        g.i(p1);
        return;
    }

    public static final void f(Closeable p0, Throwable p1) {
        if (p0 != null) {
            if (p1 == null) {
                p0.close();
                return;
            }
            p0.close();
            return;
            q0.b(p1, var1);
        }
        return;
    }

    public static n0 g(int p0) {
        if (p0 != 0) {
            if (p0 != 1) {
                i var1 = new i();
                return var1;
            }
            n0 var2 = new n0(7);
            return var2;
        }
        i var3 = new i();
        return var3;
    }

    public static final int i(b p0, Object p1, int p2) {
        if (p0.Y == 0) {
            return -1;
        }
        int var1 = a.a(p0.Y, p2, p0.q);
        if (var1 < 0) {
        } else {
            boolean var2 = j.a(p1, p0.X[var1]);
            if (!var2) { break; }
        }
        return var1;
        if ((var2 + var1) < p0.Y) {
            if (p0.q[(var2 + var1)] == p2) {
                boolean var3 = j.a(p1, p0.X[(var2 + var1)]);
                if (var3) {
                    return (var2 + var1);
                }
                continue;
            }
        }
        if ((var1 + var1) >= 0) {
            if (p0.q[(var1 + var1)] == p2) {
                boolean var4 = j.a(p1, p0.X[(var1 + var1)]);
                if (var4) {
                    return (var1 + var1);
                }
                continue;
            }
        }
        return (~(var2 + var1));
        ConcurrentModificationException var5 = new ConcurrentModificationException();
        throw var5;
    }

    public static List j(Object p0) {
        List var1 = Collections.singletonList(p0);
        Class var2 = var1.getClass();
        return var1;
    }

    public static void k(View p0, g p1) {
        if (p1.X.c != null) {
            if (p1.X.c.a) {
                ViewParent var1 = p0.getParent();
                if ((var1 instanceof View)) {
                    float var2 = var1.getElevation();
                    ViewParent var3 = var1.getParent();
                    continue;
                }
                if (p1.X.m != 0) {
                    p1.X.m = 0;
                    p1.t();
                }
            }
        }
        return;
    }

    public static void l(ViewGroup p0) {
        Drawable var1 = p0.getBackground();
        if ((var1 instanceof g)) {
            c.k(p0, var1);
        }
        return;
    }

    public static final Object m(u p0, u p1, p p2) {
        t.b(2, p2);
        Object var1 = p2.i(p1, p0);
        q var3 = new q(var2, false);
        if (var1 == a.q) {
        } else {
            Object var4 = p0.L(var1);
            if (var4 == k1.b) {
            } else {
                if ((var4 instanceof q)) { break; }
                Object var5 = k1.a(var4);
            }
        }
        return var5;
        throw var4.a;
    }

    public static final z n(z p0) {
        String var1 = ConstraintTrackingWorker.class.getName();
        boolean var2 = j.a(p0.c, var1);
        if (!var2) {
            if (!p0.j.d) {
                if (!p0.j.e) { break; }
            }
            b$a var3 = new b$a();
            var3.a(p0.e.a);
            Object var4 = var3.a.put("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME", p0.c);
            b var5 = new b(var3.a);
            byte[] var6 = b.b(var5);
            String var7 = ConstraintTrackingWorker.class.getName();
            Class var8 = p0.a.getClass();
            Class var9 = p0.b.getClass();
            Class var10 = p0.f.getClass();
            Class var11 = p0.l.getClass();
            Class var12 = p0.r.getClass();
            z var13 = new z(p0.a, p0.b, var7, p0.d, var5, p0.f, p0.g, r8, p0.h, r10, p0.i, r12, p0.j, p0.k, p0.l, p0.m, p0.b, p0.n, r19, p0.o, r21, p0.p, r23, p0.q, p0.r, p0.s, p0.t);
        }
        return var13;
    }

    public static final boolean o() {
        Looper var1 = Looper.myLooper();
        Looper var2 = Looper.getMainLooper();
        if (var1 == var2) {
            return true;
        }
        return false;
    }

    public Object a() {
        switch (this.q) { /* cases omitted */ }
        Object var1 = ac.X.q.get();
        boolean var2 = var1.a();
        Boolean var3 = Boolean.valueOf(var2);
        return var3;
        Object var4 = zc.X.q.get();
        boolean var5 = var4.a();
        Boolean var6 = Boolean.valueOf(var5);
        return var6;
        rb var7 = qb.X.a();
        String var8 = var7.I();
        return var8;
        dd var9 = cd.X.a();
        long var10 = var9.b();
        Long var11 = Long.valueOf(var10, r1);
        return var11;
        rb var12 = qb.X.a();
        long var13 = var12.O();
        Long var14 = Long.valueOf(var13, r1);
        return var14;
        rb var15 = qb.X.a();
        long var16 = var15.T();
        Long var17 = Long.valueOf(var16, r1);
        return var17;
        Object var18 = xd.X.q.get();
        boolean var19 = var18.b();
        Boolean var20 = Boolean.valueOf(var19);
        return var20;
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
