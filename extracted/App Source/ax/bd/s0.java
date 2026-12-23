// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.s0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.content.Context;
import android.view.View;
import ax.gq.h;
import ax.np.d;
import ax.np.f;
import ax.w5.a;
import ax.w5.h;
import ax.w5.k;
import ax.w5.l;
import java.util.LinkedHashSet;

public final class s0 implements l0 {

    public static final s0 X;
    public static final s0 Y;
    public static final s0 Z;
    public static final s0 n0;
    public static final s0 o0;
    public static final s0 p0;
    public static final s0 q0;
    public static s0 r0;
    public static Boolean s0;
    public static Boolean t0;
    public static Boolean u0;
    public static Boolean v0;
    public final byte q;

    static {
        new s0(0);
        s0.X = new s0(0);
        new s0(1);
        s0.Y = new s0(1);
        new s0(2);
        s0.Z = new s0(2);
        new s0(3);
        s0.n0 = new s0(3);
        new s0(4);
        s0.o0 = new s0(4);
        new s0(5);
        s0.p0 = new s0(5);
        new s0(6);
        s0.q0 = new s0(6);
        return;
    }

    public s0(byte p0) {
        this.q = p0;
        new Object();
        return;
    }

    public static final LinkedHashSet b(byte[] p0) {
        Class var1 = p0.getClass();
        new LinkedHashSet();
        if (r1 != null && r1 != 0) {
            // jump to target [offset 3]
        }
        return new LinkedHashSet();
        new ByteArrayInputStream(p0);
        new ObjectInputStream(new ByteArrayInputStream(p0));
        int var9 = new ObjectInputStream(new ByteArrayInputStream(p0)).readInt();
        if (0 >= var9) {
            // jump to target [offset 30]
        }
        String var13 = new ObjectInputStream(new ByteArrayInputStream(p0)).readUTF();
        Uri var14 = Uri.parse(var13);
        boolean var15 = new ObjectInputStream(new ByteArrayInputStream(p0)).readBoolean();
        Class var16 = var14.getClass();
        new c$a(var14, var15);
        boolean var18 = new LinkedHashSet().add(new c$a(var14, var15));
        new ObjectInputStream(new ByteArrayInputStream(p0)).close();
        throw m.a;
        c.f(new ObjectInputStream(new ByteArrayInputStream(p0)), m.a);
        throw 0;
        new ObjectInputStream(new ByteArrayInputStream(p0)).printStackTrace();
        new ByteArrayInputStream(p0).close();
        return new LinkedHashSet();
        throw m.a;
        c.f(new ByteArrayInputStream(p0), m.a);
        throw new LinkedHashSet();
    }

    public static final void c(View p0) {
        Class var1 = p0.getClass();
        new r0(p0, 0);
        new g();
        d var4 = new r0(p0, 0).j(new g(), new g());
        new g().Z = var4;
        boolean var6 = new g().hasNext();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 53]
        }
        Object var10 = new g().next();
        Object var11 = var10.getTag(2131362763);
        if (var11 != null && var11 != 0) {
            // jump to target [offset 10]
        }
        new b();
        var10.setTag(2131362763, new b());
        Class var17 = new b().a.getClass();
        int var18 = new b().a.size();
        if (-1 >= var18) {
            // jump to target [offset -43]
        }
        Object var22 = new b().a.get(var18);
        var22.a();
        return;
    }

    public static final h d(d p0) {
        if ((p0 instanceof i) != null && (p0 instanceof i) != 0) {
            // jump to target [offset 9]
        }
        new h(1, p0);
        return new h(1, p0);
        h var6 = p0.o();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 14]
        }
        boolean var10 = var6.F();
        if (var10 == null || var10 == 0) {
            // jump to target [offset 3]
        }
        if (0 != null && 0 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        new h(2, p0);
        return new h(2, p0);
    }

    public static final void e(f p0, Throwable p1) {
        Iterator var1 = g.a.iterator();
        boolean var2 = var1.hasNext();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 39]
        }
        Object var6 = var1.next();
        var6.O(p1);
        if (p1 != var6) {
            // jump to target [offset 4]
        }
        new RuntimeException("Exception while trying to handle coroutine exception", var6);
        q0.b(new RuntimeException("Exception while trying to handle coroutine exception", var6), p1);
        Thread var13 = Thread.currentThread();
        Thread$UncaughtExceptionHandler var14 = var13.getUncaughtExceptionHandler();
        var14.uncaughtException(var13, new RuntimeException("Exception while trying to handle coroutine exception", var6));
        new h(p0);
        q0.b(p1, new h(p0));
        Thread var18 = Thread.currentThread();
        Thread$UncaughtExceptionHandler var19 = var18.getUncaughtExceptionHandler();
        var19.uncaughtException(var18, p1);
        return;
    }

    public static final a f(int p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 21]
        }
        if (p0 != 1) {
            // jump to target [offset 5]
        }
        return a.X;
        String var8 = u.j("Could not convert ", a.X, " to BackoffPolicy");
        g.l(var8);
        return 0;
        return a.q;
    }

    public static final h g(int p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 51]
        }
        if (p0 == 1) {
            // jump to target [offset 45]
        }
        if (p0 == 2) {
            // jump to target [offset 39]
        }
        if (p0 == 3) {
            // jump to target [offset 33]
        }
        if (p0 == 4) {
            // jump to target [offset 27]
        }
        if (Build$VERSION.SDK_INT < 30) {
            // jump to target [offset 8]
        }
        if (p0 != 5) {
            // jump to target [offset 5]
        }
        return h.o0;
        String var23 = u.j("Could not convert ", h.o0, " to NetworkType");
        g.l(var23);
        return 0;
        return h.n0;
        return h.Z;
        return h.Y;
        return h.X;
        return h.q;
    }

    public static final k h(int p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 21]
        }
        if (p0 != 1) {
            // jump to target [offset 5]
        }
        return k.X;
        String var8 = u.j("Could not convert ", k.X, " to OutOfQuotaPolicy");
        g.l(var8);
        return 0;
        return k.q;
    }

    public static final l i(int p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 45]
        }
        if (p0 == 1) {
            // jump to target [offset 39]
        }
        if (p0 == 2) {
            // jump to target [offset 33]
        }
        if (p0 == 3) {
            // jump to target [offset 27]
        }
        if (p0 == 4) {
            // jump to target [offset 21]
        }
        if (p0 != 5) {
            // jump to target [offset 5]
        }
        return l.o0;
        String var20 = u.j("Could not convert ", l.o0, " to State");
        g.l(var20);
        return 0;
        return l.n0;
        return l.Z;
        return l.Y;
        return l.X;
        return l.q;
    }

    public static boolean j(Context p0) {
        PackageManager var1 = p0.getPackageManager();
        if (s0.s0 != null && s0.s0 != 0) {
            // jump to target [offset 14]
        }
        boolean var5 = var1.hasSystemFeature("android.hardware.type.watch");
        Boolean var6 = Boolean.valueOf(var5);
        s0.s0 = var6;
        boolean var8 = var6.booleanValue();
        if (var8 == null || var8 == 0) {
            // jump to target [offset 8]
        }
        if (Build$VERSION.SDK_INT < 24) {
            // jump to target [offset 40]
        }
        if (s0.t0 != null && s0.t0 != 0) {
            // jump to target [offset 18]
        }
        PackageManager var18 = p0.getPackageManager();
        boolean var19 = var18.hasSystemFeature("cn.google");
        Boolean var20 = Boolean.valueOf(var19);
        s0.t0 = var20;
        boolean var22 = var20.booleanValue();
        if (var22 == null || var22 == 0) {
            // jump to target [offset 16]
        }
        boolean var26 = e.a();
        if (var26 == null || var26 == 0) {
            // jump to target [offset 8]
        }
        if (Build$VERSION.SDK_INT < 30) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public static final int k(l p0) {
        Class var1 = p0.getClass();
        int var2 = p0.ordinal();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 25]
        }
        if (var2 == 1) {
            // jump to target [offset 21]
        }
        if (var2 == 2) {
            // jump to target [offset 18]
        }
        if (var2 == 3) {
            // jump to target [offset 15]
        }
        if (var2 == 4) {
            // jump to target [offset 12]
        }
        if (var2 != 5) {
            // jump to target [offset 3]
        }
        return 5;
        new RuntimeException();
        throw new RuntimeException();
        return 5;
        return 0;
    }

    public Object a() {
        Object var1 = sc.X.q.get();
        boolean var2 = var1.a();
        new Boolean(var2);
        return new Boolean(var2);
        Object var5 = od.X.q.get();
        boolean var6 = var5.b();
        Boolean var7 = Boolean.valueOf(var6);
        return var7;
        rb var9 = qb.X.a();
        long var10 = var9.z();
        Integer var11 = Integer.valueOf(new Boolean(var2));
        return var11;
        rb var13 = qb.X.a();
        long var14 = var13.d0();
        Long var15 = Long.valueOf(var14, new Boolean(var2));
        return var15;
        rb var17 = qb.X.a();
        long var18 = var17.p();
        Long var19 = Long.valueOf(var18, new Boolean(var2));
        return var19;
        rb var21 = qb.X.a();
        long var22 = var21.o0();
        Long var23 = Long.valueOf(var22, new Boolean(var2));
        return var23;
        rb var25 = qb.X.a();
        long var26 = var25.x();
        Integer var27 = Integer.valueOf(new Boolean(var2));
        return var27;
    }
}
