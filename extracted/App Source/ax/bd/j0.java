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
        j0 var2 = new j0(1);
        j0.Y = var2;
        j0 var3 = new j0(2);
        j0.Z = var3;
        j0 var4 = new j0(3);
        j0.n0 = var4;
        j0 var5 = new j0(4);
        j0.o0 = var5;
        j0 var6 = new j0(5);
        j0.p0 = var6;
        return;
    }

    public j0(byte p0) {
        this.q = p0;
        super();
        return;
    }

    public static final Object b(Object p0) {
        if ((p0 instanceof q)) {
            h$a var1 = i.a(p0.a);
        }
        return var1;
    }

    public static void d(CardView$a p0, float p1) {
        boolean var1 = p0.b.getUseCompatPadding();
        boolean var2 = p0.b.getPreventCornerOverlap();
        if (Float.compare(p1, p0.a.e) == 0) {
            if (p0.a.f == var1) {
                if (p0.a.g != var2) {
                    p0.a.e = p1;
                    p0.a.f = var1;
                    p0.a.g = var2;
                    p0.a.b(null);
                    p0.a.invalidateSelf();
                }
            }
        }
        boolean var3 = p0.b.getUseCompatPadding();
        if (!var3) {
            p0.a(0, 0, 0, 0);
            return;
        }
        boolean var4 = p0.b.getPreventCornerOverlap();
        if (!(var4)) {
        }
        double var5 = Math.ceil(((double) p0.a.e));
        boolean var6 = p0.b.getPreventCornerOverlap();
        if (!(var6)) {
        }
        double var7 = Math.ceil(((double) (p0.a.e * 1069547520)));
        p0.a(((int) var5), ((int) var7), ((int) var5), ((int) var7));
        return;
    }

    public static void e(Object p0) {
        if (p0 != null) {
            return;
        }
        g.i("Cannot return null from a non-@Nullable @Provides method");
        return;
    }

    public Object a() {
        switch (this.q) { /* cases omitted */ }
        gd var1 = fd.X.b();
        boolean var2 = var1.f();
        Boolean var3 = Boolean.valueOf(var2);
        return var3;
        rb var4 = qb.X.a();
        long var5 = var4.c0();
        Integer var6 = Integer.valueOf(((int) var5));
        return var6;
        rb var7 = qb.X.a();
        long var8 = var7.h0();
        Integer var9 = Integer.valueOf(((int) var8));
        return var9;
        rb var10 = qb.X.a();
        long var11 = var10.K();
        Integer var12 = Integer.valueOf(((int) var11));
        return var12;
        rb var13 = qb.X.a();
        long var14 = var13.g();
        Long var15 = Long.valueOf(var14);
        return var15;
        Object var16 = xb.X.q.get();
        boolean var17 = var16.a();
        Boolean var18 = new Boolean(var17);
        return var18;
    }

    public c c(c$b p0) {
        c var1 = new c(p0.a, p0.b, p0.c, p0.d, p0.e);
        return var1;
    }
}
