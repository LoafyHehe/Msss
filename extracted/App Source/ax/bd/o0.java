// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.o0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import ax.gq.a;
import ax.wp.p;

public class o0 implements l0 {

    public static final o0 X;
    public static final o0 Y;
    public static final o0 Z;
    public static final o0 n0;
    public static final o0 o0;
    public static final o0 p0;
    public static final o0 q0;
    public final byte q;

    static {
        new o0(0);
        o0.X = new o0(0);
        new o0(1);
        o0.Y = new o0(1);
        new o0(2);
        o0.Z = new o0(2);
        new o0(3);
        o0.n0 = new o0(3);
        new o0(4);
        o0.o0 = new o0(4);
        new o0(5);
        o0.p0 = new o0(5);
        new o0(6);
        o0.q0 = new o0(6);
        return;
    }

    public o0(byte p0) {
        this.q = p0;
        new Object();
        return;
    }

    public static void b(int p0, int p1, int p2, int[] p3, int[] p4) {
        Class var1 = p3.getClass();
        Class var2 = p4.getClass();
        System.arraycopy(p3, p1, p4, p0, p2);
        return;
    }

    public static void c(byte[] p0, int p1, int p2, byte[] p3, int p4) {
        Class var1 = p0.getClass();
        Class var2 = p3.getClass();
        System.arraycopy(p0, p2, p3, p1, p4);
        return;
    }

    public static void d(Object[] p0, int p1, Object[] p2, int p3, int p4) {
        Class var1 = p0.getClass();
        Class var2 = p2.getClass();
        System.arraycopy(p0, p3, p2, p1, p4);
        return;
    }

    public static void e(int p0, int p1, int p2, int[] p3, int[] p4) {
        if (r0 == null || r0 == 0) {
            // jump to target [offset 3]
        }
        if (p2 == null || p2 == 0) {
            // jump to target [offset 3]
        }
        o0.b(0, 0, p1, p3, p4);
        return;
    }

    public static void f(Object[] p0, int p1, Object[] p2, int p3, int p4) {
        if (p4 == null || p4 == 0) {
            // jump to target [offset 3]
        }
        o0.d(p0, 0, p2, 0, p3);
        return;
    }

    public static Object[] g(Object[] p0, int p1, int p2) {
        Class var1 = p0.getClass();
        o0.h(p2, r0);
        Object[] var3 = Arrays.copyOfRange(p0, p1, p2);
        Class var4 = var3.getClass();
        return var3;
    }

    public static final void h(int p0, int p1) {
        if (p0 > p1) {
            // jump to target [offset 3]
        }
        return;
        new StringBuilder("toIndex (");
        StringBuilder var6 = new StringBuilder("toIndex (").append(p0);
        StringBuilder var7 = new StringBuilder("toIndex (").append(") is greater than size (");
        StringBuilder var8 = new StringBuilder("toIndex (").append(p1);
        StringBuilder var9 = new StringBuilder("toIndex (").append(").");
        String var10 = new StringBuilder("toIndex (").toString();
        new IndexOutOfBoundsException(var10);
        throw new IndexOutOfBoundsException(var10);
    }

    public static void i(long[] p0) {
        Class var1 = p0.getClass();
        Arrays.fill(p0, 0, r0, -9187201950435737472L, r3);
        return;
    }

    public static void j(Object[] p0) {
        Class var1 = p0.getClass();
        Arrays.fill(p0, 0, r0, 0);
        return;
    }

    public static void k(p p0, a p1, a p2) {
        d var1 = p0.j(p1, p2);
        d var2 = n0.d(var1);
        j.a(m.a, var2);
        return;
        new h$a(var2);
        p2.f(new h$a(var2));
        throw var2;
    }

    public Object a() {
        Object var1 = ac.X.q.get();
        boolean var2 = var1.b();
        Boolean var3 = Boolean.valueOf(var2);
        return var3;
        Object var5 = jc.X.q.get();
        boolean var6 = var5.e();
        Boolean var7 = Boolean.valueOf(var6);
        return var7;
        rb var9 = qb.X.a();
        long var10 = var9.m();
        Long var11 = Long.valueOf(var10, r1);
        return var11;
        dd var13 = cd.X.a();
        long var14 = var13.c();
        Long var15 = Long.valueOf(var14, r1);
        return var15;
        rb var17 = qb.X.a();
        long var18 = var17.s();
        Long var19 = Long.valueOf(var18, r1);
        return var19;
        rb var21 = qb.X.a();
        long var22 = var21.J();
        Long var23 = Long.valueOf(var22, r1);
        return var23;
        Object var25 = xd.X.q.get();
        boolean var26 = var25.a();
        Boolean var27 = Boolean.valueOf(var26);
        return var27;
    }
}
