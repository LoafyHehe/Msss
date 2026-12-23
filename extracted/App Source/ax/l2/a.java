// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.l2.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.l2;

import android.graphics.Bitmap;
import android.os.Bundle;

public final class a {

    private static final String A;
    private static final String B;
    private static final String C;
    private static final String D;
    private static final String E;
    private static final String F;
    private static final String G;
    private static final String H;
    private static final String I;
    private static final String J;
    private static final String K;
    private static final String L;
    private static final String M;
    @Deprecated
    public static final a s;
    private static final String t;
    private static final String u;
    private static final String v;
    private static final String w;
    private static final String x;
    private static final String y;
    private static final String z;
    public final CharSequence a;
    public final Layout$Alignment b;
    public final Layout$Alignment c;
    public final Bitmap d;
    public final float e;
    public final int f;
    public final int g;
    public final float h;
    public final int i;
    public final float j;
    public final float k;
    public final boolean l;
    public final int m;
    public final int n;
    public final float o;
    public final int p;
    public final float q;
    public final int r;

    static {
        new a$b();
        a$b var2 = new a$b().o("");
        a var3 = var2.a();
        a.s = var3;
        String var5 = l0.G0(0);
        a.t = var5;
        String var7 = l0.G0(17);
        a.u = var7;
        String var9 = l0.G0(1);
        a.v = var9;
        String var11 = l0.G0(2);
        a.w = var11;
        String var13 = l0.G0(3);
        a.x = var13;
        String var15 = l0.G0(18);
        a.y = var15;
        String var17 = l0.G0(4);
        a.z = var17;
        String var19 = l0.G0(5);
        a.A = var19;
        String var21 = l0.G0(6);
        a.B = var21;
        String var23 = l0.G0(7);
        a.C = var23;
        String var25 = l0.G0(8);
        a.D = var25;
        String var27 = l0.G0(9);
        a.E = var27;
        String var29 = l0.G0(10);
        a.F = var29;
        String var31 = l0.G0(11);
        a.G = var31;
        String var33 = l0.G0(12);
        a.H = var33;
        String var35 = l0.G0(13);
        a.I = var35;
        String var37 = l0.G0(14);
        a.J = var37;
        String var39 = l0.G0(15);
        a.K = var39;
        String var41 = l0.G0(16);
        a.L = var41;
        String var43 = l0.G0(19);
        a.M = var43;
        return;
    }

    private a(CharSequence p0, Layout$Alignment p1, Layout$Alignment p2, Bitmap p3, float p4, int p5, int p6, float p7, int p8, int p9, float p10, float p11, float p12, boolean p13, int p14, int p15, float p16, int p17) {
        new Object();
        if (p0 != null && p0 != 0) {
            // jump to target [offset 6]
        }
        Object var5 = a.e(p3);
        if (p3 != null && p3 != 0) {
            // jump to target [offset 4]
        }
        a.a(0);
        if ((p0 instanceof Spanned) == null || (p0 instanceof Spanned) == 0) {
            // jump to target [offset 9]
        }
        SpannedString var13 = SpannedString.valueOf(p0);
        new Object().a = var13;
        if (var13 == null || var13 == 0) {
            // jump to target [offset 9]
        }
        String var18 = var13.toString();
        new Object().a = var18;
        new Object().a = 0;
        new Object().b = p1;
        new Object().c = p2;
        new Object().d = p3;
        new Object().e = p4;
        new Object().f = p5;
        new Object().g = p6;
        new Object().h = p7;
        new Object().i = p8;
        new Object().j = p11;
        new Object().k = p12;
        new Object().l = p13;
        new Object().m = p14;
        new Object().n = p9;
        new Object().o = p10;
        new Object().p = p15;
        new Object().q = p16;
        new Object().r = p17;
        return;
    }

    public a(CharSequence p0, Layout$Alignment p1, Layout$Alignment p2, Bitmap p3, float p4, int p5, int p6, float p7, int p8, int p9, float p10, float p11, float p12, boolean p13, int p14, int p15, float p16, int p17, a$a p18) {
        new a(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14, p15, p16, p17);
        return;
    }

    public static a b(Bundle p0) {
        new a$b();
        CharSequence var2 = p0.getCharSequence(a.t);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 39]
        }
        a$b var6 = new a$b().o(var2);
        ArrayList var7 = p0.getParcelableArrayList(a.u);
        if (var7 == null || var7 == 0) {
            // jump to target [offset 28]
        }
        SpannableString var11 = SpannableString.valueOf(var2);
        int var12 = var7.size();
        if (0 >= var12) {
            // jump to target [offset 14]
        }
        Object var16 = var7.get(0);
        c.c(var16, var11);
        a$b var18 = new a$b().o(var11);
        Serializable var19 = p0.getSerializable(a.v);
        if (var19 == null || var19 == 0) {
            // jump to target [offset 5]
        }
        a$b var23 = new a$b().p(var19);
        Serializable var24 = p0.getSerializable(a.w);
        if (var24 == null || var24 == 0) {
            // jump to target [offset 5]
        }
        a$b var28 = new a$b().j(var24);
        Parcelable var29 = p0.getParcelable(a.x);
        if (var29 == null || var29 == 0) {
            // jump to target [offset 6]
        }
        a$b var33 = new a$b().f(var29);
        byte[] var34 = p0.getByteArray(a.y);
        if (var34 == null || var34 == 0) {
            // jump to target [offset 10]
        }
        Bitmap var38 = BitmapFactory.decodeByteArray(var34, 0, var7);
        a$b var39 = new a$b().f(var38);
        boolean var40 = p0.containsKey(a.z);
        if (var40 == null || var40 == 0) {
            // jump to target [offset 21]
        }
        boolean var44 = p0.containsKey(a.A);
        if (var44 == null || var44 == 0) {
            // jump to target [offset 13]
        }
        float var48 = p0.getFloat(a.z);
        int var49 = p0.getInt(a.A);
        a$b var50 = new a$b().h(var48, var49);
        boolean var51 = p0.containsKey(a.B);
        if (var51 == null || var51 == 0) {
            // jump to target [offset 9]
        }
        int var55 = p0.getInt(a.B);
        a$b var56 = new a$b().i(var55);
        boolean var57 = p0.containsKey(a.C);
        if (var57 == null || var57 == 0) {
            // jump to target [offset 9]
        }
        float var61 = p0.getFloat(a.C);
        a$b var62 = new a$b().k(var61);
        boolean var63 = p0.containsKey(a.D);
        if (var63 == null || var63 == 0) {
            // jump to target [offset 9]
        }
        int var67 = p0.getInt(a.D);
        a$b var68 = new a$b().l(var67);
        boolean var69 = p0.containsKey(a.F);
        if (var69 == null || var69 == 0) {
            // jump to target [offset 21]
        }
        boolean var73 = p0.containsKey(a.E);
        if (var73 == null || var73 == 0) {
            // jump to target [offset 13]
        }
        float var77 = p0.getFloat(a.F);
        int var78 = p0.getInt(a.E);
        a$b var79 = new a$b().q(var77, var78);
        boolean var80 = p0.containsKey(a.G);
        if (var80 == null || var80 == 0) {
            // jump to target [offset 9]
        }
        float var84 = p0.getFloat(a.G);
        a$b var85 = new a$b().n(var84);
        boolean var86 = p0.containsKey(a.H);
        if (var86 == null || var86 == 0) {
            // jump to target [offset 9]
        }
        float var90 = p0.getFloat(a.H);
        a$b var91 = new a$b().g(var90);
        boolean var92 = p0.containsKey(a.I);
        if (var92 == null || var92 == 0) {
            // jump to target [offset 9]
        }
        int var96 = p0.getInt(a.I);
        a$b var97 = new a$b().s(var96);
        boolean var98 = p0.getBoolean(a.J, 0);
        if (var98 != null && var98 != 0) {
            // jump to target [offset 5]
        }
        a$b var102 = new a$b().b();
        boolean var103 = p0.containsKey(a.K);
        if (var103 == null || var103 == 0) {
            // jump to target [offset 9]
        }
        int var107 = p0.getInt(a.K);
        a$b var108 = new a$b().r(var107);
        boolean var109 = p0.containsKey(a.L);
        if (var109 == null || var109 == 0) {
            // jump to target [offset 9]
        }
        float var113 = p0.getFloat(a.L);
        a$b var114 = new a$b().m(var113);
        boolean var115 = p0.containsKey(a.M);
        if (var115 == null || var115 == 0) {
            // jump to target [offset 9]
        }
        int var119 = p0.getInt(a.M);
        a$b var120 = new a$b().t(var119);
        // ... (3 additional opcodes)
    }

    private Bundle c() {
        new Bundle();
        if (this.a == null || this.a == 0) {
            // jump to target [offset 30]
        }
        new Bundle().putCharSequence(a.t, this.a);
        if ((this.a instanceof Spanned) == null || (this.a instanceof Spanned) == 0) {
            // jump to target [offset 19]
        }
        ArrayList var9 = c.a(this.a);
        boolean var10 = var9.isEmpty();
        if (var10 != null && var10 != 0) {
            // jump to target [offset 7]
        }
        new Bundle().putParcelableArrayList(a.u, var9);
        new Bundle().putSerializable(a.v, this.b);
        new Bundle().putSerializable(a.w, this.c);
        new Bundle().putFloat(a.z, this.e);
        new Bundle().putInt(a.A, this.f);
        new Bundle().putInt(a.B, this.g);
        new Bundle().putFloat(a.C, this.h);
        new Bundle().putInt(a.D, this.i);
        new Bundle().putInt(a.E, this.n);
        new Bundle().putFloat(a.F, this.o);
        new Bundle().putFloat(a.G, this.j);
        new Bundle().putFloat(a.H, this.k);
        new Bundle().putBoolean(a.J, this.l);
        new Bundle().putInt(a.I, this.m);
        new Bundle().putInt(a.K, this.p);
        new Bundle().putFloat(a.L, this.q);
        new Bundle().putInt(a.M, this.r);
        return new Bundle();
    }

    public a$b a() {
        new a$b(this, 0);
        return new a$b(this, 0);
    }

    public Bundle d() {
        Bundle var1 = this.c();
        if (this.d == null || this.d == 0) {
            // jump to target [offset 28]
        }
        new ByteArrayOutputStream();
        boolean var6 = this.d.compress(Bitmap$CompressFormat.PNG, 0, new ByteArrayOutputStream());
        a.g(var6);
        byte[] var8 = new ByteArrayOutputStream().toByteArray();
        var1.putByteArray(a.y, var8);
        return var1;
    }

    public boolean equals(Object p0) {
        if (this != p0) {
            // jump to target [offset 3]
        }
        return 1;
        if (p0 == null || p0 == 0) {
            // jump to target [offset 150]
        }
        Class var8 = p0.getClass();
        if (a.class == var8) {
            // jump to target [offset 4]
        }
        boolean var12 = TextUtils.equals(this.a, p0.a);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 128]
        }
        if (this.b != p0.b) {
            // jump to target [offset 122]
        }
        if (this.c != p0.c) {
            // jump to target [offset 116]
        }
        if (this.d != null && this.d != 0) {
            // jump to target [offset 5]
        }
        if (p0.d != null && p0.d != 0) {
            // jump to target [offset 108]
        }
        if (p0.d == null || p0.d == 0) {
            // jump to target [offset 105]
        }
        boolean var31 = this.d.sameAs(p0.d);
        if (var31 == null || var31 == 0) {
            // jump to target [offset 99]
        }
        if (this.e != null && this.e != 0) {
            // jump to target [offset 91]
        }
        if (this.f != p0.f) {
            // jump to target [offset 85]
        }
        if (this.g != p0.g) {
            // jump to target [offset 79]
        }
        if (this.h != null && this.h != 0) {
            // jump to target [offset 71]
        }
        if (this.i != p0.i) {
            // jump to target [offset 65]
        }
        if (this.j != null && this.j != 0) {
            // jump to target [offset 57]
        }
        if (this.k != null && this.k != 0) {
            // jump to target [offset 49]
        }
        if (this.l != p0.l) {
            // jump to target [offset 43]
        }
        if (this.m != p0.m) {
            // jump to target [offset 37]
        }
        if (this.n != p0.n) {
            // jump to target [offset 31]
        }
        if (this.o != null && this.o != 0) {
            // jump to target [offset 23]
        }
        if (this.p != p0.p) {
            // jump to target [offset 17]
        }
        if (this.q != null && this.q != 0) {
            // jump to target [offset 9]
        }
        if (this.r != p0.r) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public int hashCode() {
        Float var1 = Float.valueOf(this.e);
        Integer var2 = Integer.valueOf(this.f);
        Integer var3 = Integer.valueOf(this.g);
        Float var4 = Float.valueOf(this.h);
        Integer var5 = Integer.valueOf(this.i);
        Float var6 = Float.valueOf(this.j);
        Float var7 = Float.valueOf(this.k);
        Boolean var8 = Boolean.valueOf(this.l);
        Integer var9 = Integer.valueOf(this.m);
        Integer var10 = Integer.valueOf(this.n);
        Float var11 = Float.valueOf(this.o);
        Integer var12 = Integer.valueOf(this.p);
        Float var13 = Float.valueOf(this.q);
        Integer var14 = Integer.valueOf(this.r);
        array[idx] = this.a;
        array[idx] = this.b;
        array[idx] = this.c;
        array[idx] = this.d;
        array[idx] = var1;
        array[idx] = var2;
        array[idx] = var3;
        array[idx] = var4;
        array[idx] = var5;
        array[idx] = var6;
        array[idx] = var7;
        array[idx] = var8;
        array[idx] = var9;
        array[idx] = var10;
        array[idx] = var11;
        array[idx] = var12;
        array[idx] = var13;
        array[idx] = var14;
        int var33 = Objects.hash(new Object[18]);
        return var33;
    }
}
