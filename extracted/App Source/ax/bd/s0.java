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
        s0 var1 = new s0(0);
        s0.X = var1;
        s0 var3 = new s0(1);
        s0.Y = var3;
        s0 var5 = new s0(2);
        s0.Z = var5;
        s0 var7 = new s0(3);
        s0.n0 = var7;
        s0 var9 = new s0(4);
        s0.o0 = var9;
        s0 var11 = new s0(5);
        s0.p0 = var11;
        s0 var13 = new s0(6);
        s0.q0 = var13;
        return;
    }

    public s0(byte p0) {
        this.q = p0;
        super();
        return;
    }

    public static final LinkedHashSet b(byte[] p0) {
        Class var1 = p0.getClass();
        LinkedHashSet var2 = new LinkedHashSet();
        if (r1 != null && r1 != 0) {
            // jump to target [offset 3]
        }
        return var2;
        ByteArrayInputStream var7 = new ByteArrayInputStream(p0);
        ObjectInputStream var8 = new ObjectInputStream(var7);
        int var9 = var8.readInt();
        if (0 >= var9) {
            // jump to target [offset 30]
        }
        String var13 = var8.readUTF();
        Uri var14 = Uri.parse(var13);
        boolean var15 = var8.readBoolean();
        Class var16 = var14.getClass();
        c$a var17 = new c$a(var14, var15);
        boolean var18 = var2.add(var17);
        var8.close();
        throw m.a;
        c.f(var8, m.a);
        throw 0;
        var8.printStackTrace();
        var7.close();
        return var2;
        throw m.a;
        c.f(var7, m.a);
        throw var2;
    }

    public static final void c(View p0) {
        Class var1 = p0.getClass();
        r0 var2 = new r0(p0, 0);
        g var3 = new g();
        d var4 = var2.j(var3, var3);
        var3.Z = var4;
        boolean var6 = var3.hasNext();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 53]
        }
        Object var10 = var3.next();
        Object var11 = var10.getTag(2131362763);
        if (var11 != null && var11 != 0) {
            // jump to target [offset 10]
        }
        b var15 = new b();
        var10.setTag(2131362763, var15);
        Class var17 = var15.a.getClass();
        int var18 = var15.a.size();
        if (-1 >= var18) {
            // jump to target [offset -43]
        }
        Object var22 = var15.a.get(var18);
        var22.a();
        return;
    }

    public static final h d(d p0) {
        if ((p0 instanceof i) != null && (p0 instanceof i) != 0) {
            // jump to target [offset 9]
        }
        h var4 = new h(1, p0);
        return var4;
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
        h var18 = new h(2, p0);
        return var18;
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
        RuntimeException var11 = new RuntimeException("Exception while trying to handle coroutine exception", var6);
        q0.b(var11, p1);
        Thread var13 = Thread.currentThread();
        Thread$UncaughtExceptionHandler var14 = var13.getUncaughtExceptionHandler();
        var14.uncaughtException(var13, var11);
        h var16 = new h(p0);
        q0.b(p1, var16);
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
        RuntimeException var22 = new RuntimeException();
        throw var22;
        return 5;
        return 0;
    }

    public Object a() {
        Object var1 = sc.X.q.get();
        boolean var2 = var1.a();
        Boolean var3 = new Boolean(var2);
        return var3;
        Object var5 = od.X.q.get();
        boolean var6 = var5.b();
        Boolean var7 = Boolean.valueOf(var6);
        return var7;
        rb var9 = qb.X.a();
        long var10 = var9.z();
        Integer var11 = Integer.valueOf(var3);
        return var11;
        rb var13 = qb.X.a();
        long var14 = var13.d0();
        Long var15 = Long.valueOf(var14, var3);
        return var15;
        rb var17 = qb.X.a();
        long var18 = var17.p();
        Long var19 = Long.valueOf(var18, var3);
        return var19;
        rb var21 = qb.X.a();
        long var22 = var21.o0();
        Long var23 = Long.valueOf(var22, var3);
        return var23;
        rb var25 = qb.X.a();
        long var26 = var25.x();
        Integer var27 = Integer.valueOf(var3);
        return var27;
    }
}
