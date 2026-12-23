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
        t0 var1 = new t0(0);
        t0.X = var1;
        t0 var2 = new t0(1);
        t0.Y = var2;
        t0 var3 = new t0(2);
        t0.Z = var3;
        t0 var4 = new t0(3);
        t0.n0 = var4;
        t0 var5 = new t0(4);
        t0.o0 = var5;
        t0 var6 = new t0(5);
        t0.p0 = var6;
        t0 var7 = new t0(6);
        t0.q0 = var7;
        return;
    }

    public t0(byte p0) {
        this.q = p0;
        super();
        return;
    }

    public static void b(boolean p0) {
        if (p0) {
            return;
        }
        l.n();
        return;
    }

    public static void c(boolean p0, String p1) {
        if (p0) {
            return;
        }
        g.l(p1);
        return;
    }

    public static void d(int p0) {
        if (p0 >= 0) {
            return;
        }
        l.n();
        return;
    }

    public static void e(Object p0, String p1) {
        if (p0 != null) {
            return;
        }
        g.i(p1);
        return;
    }

    public static void f(String p0, boolean p1) {
        if (p1) {
            return;
        }
        d.u(p0);
        return;
    }

    public static boolean h(MotionEvent p0, int p1) {
        int var1 = p0.getSource();
        if ((var1 & p1) == p1) {
            return true;
        }
        return false;
    }

    public static j i(a p0) {
        Class var1 = p0.getClass();
        j var2 = new j(p0);
        return var2;
    }

    public Object a() {
        switch (this.q) { /* cases omitted */ }
        Object var1 = wc.X.q.get();
        boolean var2 = var1.a();
        Boolean var3 = new Boolean(var2);
        return var3;
        Object var4 = ud.X.q.get();
        boolean var5 = var4.a();
        Boolean var6 = Boolean.valueOf(var5);
        return var6;
        rb var7 = qb.X.a();
        long var8 = var7.F();
        Integer var9 = Integer.valueOf(var3);
        return var9;
        rb var10 = qb.X.a();
        long var11 = var10.G();
        Long var12 = Long.valueOf(var11, var3);
        return var12;
        rb var13 = qb.X.a();
        long var14 = var13.a0();
        Long var15 = Long.valueOf(var14, var3);
        return var15;
        rb var16 = qb.X.a();
        long var17 = var16.r0();
        Long var18 = Long.valueOf(var17, var3);
        return var18;
        rb var19 = qb.X.a();
        long var20 = var19.A();
        Integer var21 = Integer.valueOf(var3);
        return var21;
    }

    public boolean g() {
        return false;
    }

    public void j(boolean p0) {
        return;
    }

    public void k(boolean p0) {
        return;
    }
}
