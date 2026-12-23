// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.t0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.view.MotionEvent;
import ax.jp.j;
import ax.wp.a;

public class t0 implements l0 {

    public static final t0 X;
    public static final t0 Y;
    public static final t0 Z;
    public static final t0 n0;
    public static final t0 o0;
    public static final t0 p0;
    public static final t0 q0;
    public static t0 r0;
    public final byte q;

    static {
        new t0(0);
        t0.X = new t0(0);
        new t0(1);
        t0.Y = new t0(1);
        new t0(2);
        t0.Z = new t0(2);
        new t0(3);
        t0.n0 = new t0(3);
        new t0(4);
        t0.o0 = new t0(4);
        new t0(5);
        t0.p0 = new t0(5);
        new t0(6);
        t0.q0 = new t0(6);
        return;
    }

    public t0(byte p0) {
        this.q = p0;
        new Object();
        return;
    }

    public static void b(boolean p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 3]
        }
        return;
        l.n();
        return;
    }

    public static void c(boolean p0, String p1) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 3]
        }
        return;
        g.l(p1);
        return;
    }

    public static void d(int p0) {
        if (p0 < 0) {
            // jump to target [offset 3]
        }
        return;
        l.n();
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

    public static void f(String p0, boolean p1) {
        if (p1 == null || p1 == 0) {
            // jump to target [offset 3]
        }
        return;
        d.u(p0);
        return;
    }

    public static boolean h(MotionEvent p0, int p1) {
        int var1 = p0.getSource();
        if (var1 != p1) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public static j i(a p0) {
        Class var1 = p0.getClass();
        new j(p0);
        return new j(p0);
    }

    public Object a() {
        Object var1 = wc.X.q.get();
        boolean var2 = var1.a();
        new Boolean(var2);
        return new Boolean(var2);
        Object var5 = ud.X.q.get();
        boolean var6 = var5.a();
        Boolean var7 = Boolean.valueOf(var6);
        return var7;
        rb var9 = qb.X.a();
        long var10 = var9.F();
        Integer var11 = Integer.valueOf(new Boolean(var2));
        return var11;
        rb var13 = qb.X.a();
        long var14 = var13.G();
        Long var15 = Long.valueOf(var14, new Boolean(var2));
        return var15;
        rb var17 = qb.X.a();
        long var18 = var17.a0();
        Long var19 = Long.valueOf(var18, new Boolean(var2));
        return var19;
        rb var21 = qb.X.a();
        long var22 = var21.r0();
        Long var23 = Long.valueOf(var22, new Boolean(var2));
        return var23;
        rb var25 = qb.X.a();
        long var26 = var25.A();
        Integer var27 = Integer.valueOf(new Boolean(var2));
        return var27;
    }

    public boolean g() {
        return 0;
    }

    public void j(boolean p0) {
        return;
    }

    public void k(boolean p0) {
        return;
    }
}
