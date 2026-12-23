// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.j0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import ax.i5.c;

public final class j0 implements l0, c$c {

    public static final j0 X;
    public static final j0 Y;
    public static final j0 Z;
    public static final j0 n0;
    public static final j0 o0;
    public static final j0 p0;
    public final byte q;

    static {
        j0 var1 = new j0(0);
        j0.X = var1;
        j0 var3 = new j0(1);
        j0.Y = var3;
        j0 var5 = new j0(2);
        j0.Z = var5;
        j0 var7 = new j0(3);
        j0.n0 = var7;
        j0 var9 = new j0(4);
        j0.o0 = var9;
        j0 var11 = new j0(5);
        j0.p0 = var11;
        return;
    }

    public j0(byte p0) {
        this.q = p0;
        super();
        return;
    }

    public static final Object b(Object p0) {
        if ((p0 instanceof q) == null || (p0 instanceof q) == 0) {
            // jump to target [offset 10]
        }
        h$a var4 = i.a(p0.a);
        return var4;
    }

    public static void d(CardView$a p0, float p1) {
        boolean var1 = p0.b.getUseCompatPadding();
        boolean var2 = p0.b.getPreventCornerOverlap();
        if (p0.a.e != null && p0.a.e != 0) {
            // jump to target [offset 11]
        }
        if (p0.a.f != var1) {
            // jump to target [offset 7]
        }
        if (p0.a.g != var2) {
            // jump to target [offset 3]
        }
        p0.a.e = p1;
        p0.a.f = var1;
        p0.a.g = var2;
        p0.a.b(0);
        p0.a.invalidateSelf();
        boolean var17 = p0.b.getUseCompatPadding();
        if (var17 != null && var17 != 0) {
            // jump to target [offset 7]
        }
        p0.a(0, 0, 0, 0);
        return;
        boolean var23 = p0.b.getPreventCornerOverlap();
        if (var23 == null || var23 == 0) {
            // jump to target [offset 13]
        }
        double var27 = Math.ceil(r5, r6);
        boolean var28 = p0.b.getPreventCornerOverlap();
        if (var28 == null || var28 == 0) {
            // jump to target [offset 14]
        }
        double var32 = Math.ceil(var28, 4607182418800017408L);
        p0.a(p0.a.e, p0.a.a, p0.a.e, p0.a.a);
        return;
    }

    public static void e(Object p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 3]
        }
        return;
        g.i("Cannot return null from a non-@Nullable @Provides method");
        return;
    }

    public Object a() {
        gd var1 = fd.X.b();
        boolean var2 = var1.f();
        Boolean var3 = Boolean.valueOf(var2);
        return var3;
        rb var5 = qb.X.a();
        long var6 = var5.c0();
        Integer var7 = Integer.valueOf(r1);
        return var7;
        rb var9 = qb.X.a();
        long var10 = var9.h0();
        Integer var11 = Integer.valueOf(r1);
        return var11;
        rb var13 = qb.X.a();
        long var14 = var13.K();
        Integer var15 = Integer.valueOf(r1);
        return var15;
        rb var17 = qb.X.a();
        long var18 = var17.g();
        Long var19 = Long.valueOf(var18, r1);
        return var19;
        Object var21 = xb.X.q.get();
        boolean var22 = var21.a();
        Boolean var23 = new Boolean(var22);
        return var23;
    }

    public c c(c$b p0) {
        c var1 = new c(p0.a, p0.b, p0.c, p0.d, p0.e);
        return var1;
    }
}
