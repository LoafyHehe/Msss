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
        o0 var1 = new o0(0);
        o0.X = var1;
        o0 var2 = new o0(1);
        o0.Y = var2;
        o0 var3 = new o0(2);
        o0.Z = var3;
        o0 var4 = new o0(3);
        o0.n0 = var4;
        o0 var5 = new o0(4);
        o0.o0 = var5;
        o0 var6 = new o0(5);
        o0.p0 = var6;
        o0 var7 = new o0(6);
        o0.q0 = var7;
        return;
    }

    public o0(byte p0) {
        this.q = p0;
        super();
        return;
    }

    public static void b(int p0, int p1, int p2, int[] p3, int[] p4) {
        Class var1 = p3.getClass();
        Class var2 = p4.getClass();
        System.arraycopy(p3, p1, p4, p0, (p2 - p1));
        return;
    }

    public static void c(byte[] p0, int p1, int p2, byte[] p3, int p4) {
        Class var1 = p0.getClass();
        Class var2 = p3.getClass();
        System.arraycopy(p0, p2, p3, p1, (p4 - p2));
        return;
    }

    public static void d(Object[] p0, int p1, Object[] p2, int p3, int p4) {
        Class var1 = p0.getClass();
        Class var2 = p2.getClass();
        System.arraycopy(p0, p3, p2, p1, (p4 - p3));
        return;
    }

    public static void e(int p0, int p1, int p2, int[] p3, int[] p4) {
        if ((r0 & p2) != 0) {
        }
        if ((p2 & p2) != 0) {
        }
        o0.b(0, 0, p3.length, p3, p4);
        return;
    }

    public static void f(Object[] p0, int p1, Object[] p2, int p3, int p4) {
        if ((p4 & p4) != 0) {
        }
        o0.d(p0, 0, p2, 0, p3);
        return;
    }

    public static Object[] g(Object[] p0, int p1, int p2) {
        Class var1 = p0.getClass();
        o0.h(p2, p0.length);
        Object[] var2 = Arrays.copyOfRange(p0, p1, p2);
        Class var3 = var2.getClass();
        return var2;
    }

    public static final void h(int p0, int p1) {
        if (p0 <= p1) {
            return;
        }
        StringBuilder var1 = new StringBuilder("toIndex (");
        var1.append(p0);
        var1.append(") is greater than size (");
        var1.append(p1);
        var1.append(").");
        String var2 = var1.toString();
        IndexOutOfBoundsException var3 = new IndexOutOfBoundsException(var2);
        throw var3;
    }

    public static void i(long[] p0) {
        Class var1 = p0.getClass();
        Arrays.fill(p0, 0, p0.length, -9187201950435737472L, r3);
        return;
    }

    public static void j(Object[] p0) {
        Class var1 = p0.getClass();
        Arrays.fill(p0, 0, p0.length, null);
        return;
    }

    public static void k(p p0, a p1, a p2) {
        d var1 = p0.j(p1, p2);
        d var2 = n0.d(var1);
        j.a(m.a, var2);
        return;
        h$a var4 = new h$a(var3);
        p2.f(var4);
        throw var3;
    }

    public Object a() {
        switch (this.q) { /* cases omitted */ }
        Object var1 = ac.X.q.get();
        boolean var2 = var1.b();
        Boolean var3 = Boolean.valueOf(var2);
        return var3;
        Object var4 = jc.X.q.get();
        boolean var5 = var4.e();
        Boolean var6 = Boolean.valueOf(var5);
        return var6;
        rb var7 = qb.X.a();
        long var8 = var7.m();
        Long var9 = Long.valueOf(var8, r1);
        return var9;
        dd var10 = cd.X.a();
        long var11 = var10.c();
        Long var12 = Long.valueOf(var11, r1);
        return var12;
        rb var13 = qb.X.a();
        long var14 = var13.s();
        Long var15 = Long.valueOf(var14, r1);
        return var15;
        rb var16 = qb.X.a();
        long var17 = var16.J();
        Long var18 = Long.valueOf(var17, r1);
        return var18;
        Object var19 = xd.X.q.get();
        boolean var20 = var19.a();
        Boolean var21 = Boolean.valueOf(var20);
        return var21;
    }
}
