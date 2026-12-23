// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.j4.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.j4;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import ax.h4.d;
import ax.h4.j;
import ax.h4.q;
import ax.m2.j;
import ax.m2.z;
import java.util.List;

public final class a implements q {

    private static final byte[] h;
    private static final byte[] i;
    private static final byte[] j;
    private final Paint a;
    private final Paint b;
    private final Canvas c;
    private final a$b d;
    private final a$a e;
    private final a$h f;
    private Bitmap g;

    static {
        a.h = new byte[4];
        a.i = new byte[4];
        a.j = new byte[16];
        return;
    }

    public a(List p0) {
        new Object();
        Object var2 = p0.get(0);
        new a0(var2);
        int var4 = new a0(var2).U();
        int var5 = new a0(var2).U();
        new Paint();
        new Object().a = new Paint();
        new Paint().setStyle(Paint$Style.FILL_AND_STROKE);
        new PorterDuffXfermode(PorterDuff$Mode.SRC);
        Xfermode var10 = new Paint().setXfermode(new PorterDuffXfermode(PorterDuff$Mode.SRC));
        PathEffect var11 = new Paint().setPathEffect(0);
        new Paint();
        new Object().b = new Paint();
        new Paint().setStyle(Paint$Style.FILL);
        new PorterDuffXfermode(PorterDuff$Mode.DST_OVER);
        Xfermode var16 = new Paint().setXfermode(new PorterDuffXfermode(PorterDuff$Mode.DST_OVER));
        PathEffect var17 = new Paint().setPathEffect(0);
        new Canvas();
        new Object().c = new Canvas();
        new a$b(719, 575, 0, 719, 0, 575);
        new Object().d = new a$b(719, 575, 0, 719, 0, 575);
        int[] var22 = a.e();
        int[] var23 = a.f();
        int[] var24 = a.g();
        new a$a(0, var22, var23, var24);
        new Object().e = new a$a(0, var22, var23, var24);
        new a$h(var4, var5);
        new Object().f = new a$h(var4, var5);
        return;
    }

    private static byte[] d(int p0, int p1, z p2) {
        if (0 >= p0) {
            // jump to target [offset 12]
        }
        int var4 = p2.h(p1);
        array[idx] = var4;
        return new byte[p0];
    }

    private static int[] e() {
        return tmp;
    }

    private static int[] f() {
        array[idx] = 0;
        if (1 >= 16) {
            // jump to target [offset 72]
        }
        if (1 >= 8) {
            // jump to target [offset 33]
        }
        if (8 == null || 8 == 0) {
            // jump to target [offset 5]
        }
        if (r6 == null || r6 == 0) {
            // jump to target [offset 5]
        }
        if (r7 == null || r7 == 0) {
            // jump to target [offset 5]
        }
        int var17 = a.h(255, 0, 0, 0);
        array[idx] = var17;
        if (var17 == null || var17 == 0) {
            // jump to target [offset 5]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 5]
        }
        if (r8 == null || r8 == 0) {
            // jump to target [offset 3]
        }
        int var28 = a.h(255, 0, 0, 0);
        array[idx] = var28;
        return new int[16];
    }

    private static int[] g() {
        array[idx] = 0;
        if (0 >= 256) {
            // jump to target [offset 288]
        }
        if (0 >= 8) {
            // jump to target [offset 34]
        }
        if (8 == null || 8 == 0) {
            // jump to target [offset 5]
        }
        if (r6 == null || r6 == 0) {
            // jump to target [offset 5]
        }
        if (r7 == null || r7 == 0) {
            // jump to target [offset 3]
        }
        int var17 = a.h(63, 0, 0, 0);
        array[idx] = var17;
        if (0 == null || 0 == 0) {
            // jump to target [offset 185]
        }
        if (0 == var17) {
            // jump to target [offset 127]
        }
        if (0 == 128) {
            // jump to target [offset 63]
        }
        if (0 == 136) {
            // jump to target [offset 4]
        }
        if (136 == null || 136 == 0) {
            // jump to target [offset 5]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 5]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 5]
        }
        if (127 == null || 127 == 0) {
            // jump to target [offset 5]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 3]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 3]
        }
        int var49 = a.h(0, 0, 0, 0);
        array[idx] = var49;
        if (var49 == null || var49 == 0) {
            // jump to target [offset 5]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 5]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 5]
        }
        if (r10 == null || r10 == 0) {
            // jump to target [offset 5]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 3]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 3]
        }
        int var69 = a.h(0, 0, 0, 0);
        array[idx] = var69;
        if (var69 == null || var69 == 0) {
            // jump to target [offset 5]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 5]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 5]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 5]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 3]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 3]
        }
        int var89 = a.h(0, 0, 0, 0);
        array[idx] = var89;
        if (var89 == null || var89 == 0) {
            // jump to target [offset 5]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 5]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 5]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 5]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 3]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 3]
        }
        int var109 = a.h(0, 0, 0, 0);
        array[idx] = var109;
        return new int[256];
    }

    private static int h(int p0, int p1, int p2, int p3) {
        return p0;
    }

    private static int i(z p0, int[] p1, byte[] p2, int p3, int p4, Paint p5, Canvas p6) {
        int var1 = p0.h(2);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 5]
        }
        boolean var5 = p0.g();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 15]
        }
        int var9 = p0.h(3);
        int var10 = p0.h(2);
        boolean var11 = p0.g();
        if (var11 == null || var11 == 0) {
            // jump to target [offset 5]
        }
        int var15 = p0.h(var10);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 41]
        }
        if (var15 == 1) {
            // jump to target [offset 35]
        }
        if (var15 == var10) {
            // jump to target [offset 21]
        }
        if (var15 == 3) {
            // jump to target [offset 6]
        }
        int var28 = p0.h(8);
        int var29 = p0.h(var10);
        int var30 = p0.h(4);
        int var31 = p0.h(var29);
        if (2 == null || 2 == 0) {
            // jump to target [offset 26]
        }
        if (p5 == null || p5 == 0) {
            // jump to target [offset 24]
        }
        if (p2 == null || p2 == 0) {
            // jump to target [offset 4]
        }
        p5.setColor(p1[idx]);
        p6.drawRect(var31, p2[idx], p1[idx], 3, p5);
        if (1 == null || 1 == 0) {
            // jump to target [offset 3]
        }
        return p3;
    }

    private static int j(z p0, int[] p1, byte[] p2, int p3, int p4, Paint p5, Canvas p6) {
        int var1 = p0.h(4);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 6]
        }
        boolean var5 = p0.g();
        if (var5 != null && var5 != 0) {
            // jump to target [offset 18]
        }
        int var9 = p0.h(3);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 8]
        }
        boolean var13 = p0.g();
        if (var13 != null && var13 != 0) {
            // jump to target [offset 15]
        }
        int var17 = p0.h(2);
        int var18 = p0.h(var9);
        int var19 = p0.h(0);
        if (var19 == null || var19 == 0) {
            // jump to target [offset 39]
        }
        if (var19 == 1) {
            // jump to target [offset 33]
        }
        if (var19 == 0) {
            // jump to target [offset 20]
        }
        if (var19 == 3) {
            // jump to target [offset 5]
        }
        int var32 = p0.h(8);
        int var33 = p0.h(var18);
        int var34 = p0.h(var33);
        int var35 = p0.h(var33);
        if (2 == null || 2 == 0) {
            // jump to target [offset 26]
        }
        if (p5 == null || p5 == 0) {
            // jump to target [offset 24]
        }
        if (p2 == null || p2 == 0) {
            // jump to target [offset 4]
        }
        p5.setColor(p1[idx]);
        p6.drawRect(var35, p2[idx], p1[idx], 3, p5);
        if (0 == null || 0 == 0) {
            // jump to target [offset 3]
        }
        return p3;
    }

    private static int k(z p0, int[] p1, byte[] p2, int p3, int p4, Paint p5, Canvas p6) {
        int var1 = p0.h(8);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 5]
        }
        boolean var5 = p0.g();
        if (var5 != null && var5 != 0) {
            // jump to target [offset 16]
        }
        int var9 = p0.h(7);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 6]
        }
        int var13 = p0.h(7);
        int var14 = p0.h(var9);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 26]
        }
        if (p5 == null || p5 == 0) {
            // jump to target [offset 24]
        }
        if (p2 == null || p2 == 0) {
            // jump to target [offset 4]
        }
        p5.setColor(p1[idx]);
        p6.drawRect(var14, p2[idx], p1[idx], 7, p5);
        if (0 == null || 0 == 0) {
            // jump to target [offset 3]
        }
        return p3;
    }

    private static void l(byte[] p0, int[] p1, int p2, int p3, int p4, Paint p5, Canvas p6) {
        new z(p0);
        int var2 = new z(p0).b();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 121]
        }
        int var6 = new z(p0).h(8);
        if (var6 == 240) {
            // jump to target [offset 101]
        }
        byte[] var10 = a.d(16, p1, new z(p0));
        byte[] var11 = a.d(p5, p1, new z(p0));
        byte[] var12 = a.d(p5, p5, new z(p0));
        int var13 = a.k(new z(p0), p1, 0, p3, p4, p5, p6);
        if (p2 != p5) {
            // jump to target [offset 11]
        }
        if (var10 != null && var10 != 0) {
            // jump to target [offset 5]
        }
        int var20 = a.j(new z(p0), p1, 0, var13, p4, p5, p6);
        new z(p0).c();
        if (p2 != p5) {
            // jump to target [offset 11]
        }
        if (var11 != null && var11 != 0) {
            // jump to target [offset 5]
        }
        if (p2 != 2) {
            // jump to target [offset 9]
        }
        if (var12 != null && var12 != 0) {
            // jump to target [offset 5]
        }
        int var34 = a.i(new z(p0), p5, 0, var20, p4, var10, p6);
        new z(p0).c();
        return;
    }

    private static void m(a$c p0, a$a p1, int p2, int p3, int p4, Paint p5, Canvas p6) {
        if (p2 != 3) {
            // jump to target [offset 6]
        }
        if (p2 != 2) {
            // jump to target [offset 5]
        }
        a.l(p0.c, p1.d, p2, p3, p4, p5, p6);
        a.l(p0.d, p1.d, p2, p3, p4, p5, p6);
        return;
    }

    private d n(z p0) {
        int var1 = p0.b();
        if (var1 < 48) {
            // jump to target [offset 18]
        }
        int var5 = p0.h(8);
        if (var5 != 15) {
            // jump to target [offset 8]
        }
        a.t(p0, this.f);
        if (this.f.i != null && this.f.i != 0) {
            // jump to target [offset 22]
        }
        x var13 = x.z();
        new d(var13, -9223372036854775807L, r6, -9223372036854775807L, r8);
        return new d(var13, -9223372036854775807L, r6, -9223372036854775807L, r8);
        if (this.f.h == null || this.f.h == 0) {
            // jump to target [offset 3]
        }
        if (this.g == null || this.g == 0) {
            // jump to target [offset 24]
        }
        int var22 = this.g.getWidth();
        if (this.d.a != var22) {
            // jump to target [offset 14]
        }
        int var26 = this.g.getHeight();
        if (this.d.b == var26) {
            // jump to target [offset 23]
        }
        Bitmap var30 = Bitmap.createBitmap(this.d.a, this.d.b, Bitmap$Config.ARGB_8888);
        this.g = var30;
        this.c.setBitmap(var30);
        new ArrayList();
        int var34 = this.f.i.d.size();
        if (0 >= var34) {
            // jump to target [offset 328]
        }
        int var38 = this.c.save();
        Object var39 = this.f.i.d.valueAt(0);
        int var40 = this.f.i.d.keyAt(0);
        Object var41 = this.f.c.get(var40);
        int var42 = Math.min(var41.c, this.d.d);
        int var43 = Math.min(var41.d, this.d.f);
        boolean var44 = this.c.clipRect(var39.a, var39.b, var42, var43);
        Object var45 = this.f.d.get(var41.g);
        if (var45 != null && var45 != 0) {
            // jump to target [offset 18]
        }
        Object var49 = this.f.f.get(var41.g);
        if (var49 != null && var49 != 0) {
            // jump to target [offset 4]
        }
        int var53 = var41.k.size();
        if (0 >= var53) {
            // jump to target [offset 80]
        }
        int var57 = var41.k.keyAt(0);
        Object var58 = var41.k.valueAt(0);
        Object var59 = this.f.e.get(var57);
        if (var59 != null && var59 != 0) {
            // jump to target [offset 13]
        }
        Object var63 = this.f.g.get(var57);
        if (var63 == null || var63 == 0) {
            // jump to target [offset 37]
        }
        if (var63.b == null || var63.b == 0) {
            // jump to target [offset 5]
        }
        a.m(var63, this.e, var41.f, var58.c, var58.d, 0, this.c);
        if (var41.b == null || var41.b == 0) {
            // jump to target [offset 52]
        }
        if (var41.f != 3) {
            // jump to target [offset 9]
        }
        if (this.e.d[idx] != 2) {
            // jump to target [offset 9]
        }
        this.b.setColor(this.e.b[idx]);
        this.c.drawRect(var63, this.e, var41.f, var58.c, this.b);
        new a$b();
        Bitmap var83 = Bitmap.createBitmap(this.g, var39.a, var39.b, var41.c, var41.d);
        a$b var84 = new a$b().f(var83);
        a$b var85 = var84.k(var83);
        a$b var86 = var85.l(0);
        a$b var87 = var86.h(var39.b, 0);
        a$b var88 = var87.i(0);
        a$b var89 = var88.n(var41.c);
        a$b var90 = var89.g(var41.d);
        a var91 = var90.a();
        boolean var92 = new ArrayList().add(var91);
        this.c.drawColor(0, PorterDuff$Mode.CLEAR);
        this.c.restore();
        new d(new ArrayList(), -9223372036854775807L, this.d.b, -9223372036854775807L, var41.d);
        return new d(new ArrayList(), -9223372036854775807L, this.d.b, -9223372036854775807L, var41.d);
    }

    private static a$a o(z p0, int p1) {
        int var1 = p0.h(8);
        p0.r(8);
        int[] var3 = a.e();
        int[] var4 = a.f();
        int[] var5 = a.g();
        if (r4 <= 0) {
            // jump to target [offset 170]
        }
        int var9 = p0.h(8);
        int var10 = p0.h(8);
        if (r10 == null || r10 == 0) {
            // jump to target [offset 4]
        }
        if (var3 == null || var3 == 0) {
            // jump to target [offset 4]
        }
        if (var10 == null || var10 == 0) {
            // jump to target [offset 21]
        }
        int var20 = p0.h(8);
        int var21 = p0.h(8);
        int var22 = p0.h(8);
        int var23 = p0.h(8);
        int var24 = p0.h(6);
        int var25 = p0.h(4);
        int var26 = p0.h(4);
        int var27 = p0.h(2);
        if (var24 != null && var24 != 0) {
            // jump to target [offset 6]
        }
        int var31 = l0.p(var24, 0, 255);
        int var32 = l0.p(8, 0, 255);
        int var33 = l0.p(var1, 0, 255);
        int var34 = a.h(255, var31, var32, var33);
        array[idx] = var34;
        new a$a(var1, var3, var4, var5);
        return new a$a(var1, var3, var4, var5);
    }

    private static a$b p(z p0) {
        p0.r(4);
        boolean var2 = p0.g();
        p0.r(3);
        int var4 = p0.h(16);
        int var5 = p0.h(16);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 23]
        }
        int var9 = p0.h(16);
        int var10 = p0.h(16);
        int var11 = p0.h(16);
        int var12 = p0.h(16);
        new a$b(var4, var5, 0, var4, 0, var5);
        return new a$b(var4, var5, 0, var4, 0, var5);
    }

    private static a$c q(z p0) {
        int var1 = p0.h(16);
        p0.r(4);
        int var3 = p0.h(2);
        boolean var4 = p0.g();
        p0.r(1);
        if (var3 != 1) {
            // jump to target [offset 14]
        }
        int var9 = p0.h(8);
        p0.r(var9);
        if (var9 != null && var9 != 0) {
            // jump to target [offset 26]
        }
        int var14 = p0.h(16);
        int var15 = p0.h(16);
        if (var14 <= 0) {
            // jump to target [offset 7]
        }
        p0.k(new byte[var14], 0, var14);
        if (var15 <= 0) {
            // jump to target [offset 8]
        }
        p0.k(new byte[var15], 0, var15);
        new a$c(var1, var4, new byte[var14], new byte[var14]);
        return new a$c(var1, var4, new byte[var14], new byte[var14]);
    }

    private static a$d r(z p0, int p1) {
        int var1 = p0.h(8);
        int var2 = p0.h(4);
        int var3 = p0.h(2);
        p0.r(2);
        new SparseArray();
        if (p1 <= 0) {
            // jump to target [offset 30]
        }
        int var9 = p0.h(8);
        p0.r(8);
        int var11 = p0.h(16);
        int var12 = p0.h(16);
        new a$e(var11, var12);
        new SparseArray().put(var9, new a$e(var11, var12));
        new a$d(var1, var2, var3, new SparseArray());
        return new a$d(var1, var2, var3, new SparseArray());
    }

    private static a$f s(z p0, int p1) {
        int var1 = p0.h(8);
        p0.r(4);
        boolean var3 = p0.g();
        p0.r(3);
        int var5 = p0.h(16);
        int var6 = p0.h(16);
        int var7 = p0.h(3);
        int var8 = p0.h(3);
        p0.r(2);
        int var10 = p0.h(8);
        int var11 = p0.h(8);
        int var12 = p0.h(4);
        int var13 = p0.h(2);
        p0.r(2);
        new SparseArray();
        if (r15 <= 0) {
            // jump to target [offset 82]
        }
        int var19 = p0.h(16);
        int var20 = p0.h(2);
        int var21 = p0.h(2);
        int var22 = p0.h(12);
        p0.r(4);
        int var24 = p0.h(12);
        if (var20 == 1) {
            // jump to target [offset 17]
        }
        if (var20 != 2) {
            // jump to target [offset 5]
        }
        int var31 = p0.h(8);
        int var32 = p0.h(8);
        new a$g(var20, var21, var22, var24, var31, var32);
        new SparseArray().put(var19, new a$g(var20, var21, var22, var24, var31, var32));
        new a$f(var1, var3, var5, var6, var7, var8, var10, var11, var12, var13, new SparseArray());
        return new a$f(var1, var3, var5, var6, var7, var8, var10, var11, var12, var13, new SparseArray());
    }

    private static void t(z p0, a$h p1) {
        int var1 = p0.h(8);
        int var2 = p0.h(16);
        int var3 = p0.h(16);
        int var4 = p0.d();
        int var5 = p0.b();
        if (r4 <= var5) {
            // jump to target [offset 17]
        }
        s.h("DvbParser", "Data field length exceeds limit");
        int var10 = p0.b();
        p0.r(var10);
        return;
        if (var2 != var10.a) {
            // jump to target [offset 157]
        }
        a$b var16 = a.p(p0);
        var10.h = var16;
        if (var2 != var10.a) {
            // jump to target [offset 15]
        }
        a$c var21 = a.q(p0);
        var10.e.put(var21.a, var21);
        if (var2 != var10.e.b) {
            // jump to target [offset 128]
        }
        a$c var26 = a.q(p0);
        var10.e.g.put(var26.a, var26);
        if (var2 != var10.e.g.a) {
            // jump to target [offset 14]
        }
        a$a var31 = a.o(p0, var26.a);
        var10.e.g.d.put(var31.a, var31);
        if (var2 != var10.e.g.d.b) {
            // jump to target [offset 95]
        }
        a$a var36 = a.o(p0, var31.a);
        var10.e.g.d.f.put(var36.a, var36);
        if (var2 != var10.e.g.d.f.a) {
            // jump to target [offset 77]
        }
        if (var10.e.g.d.f.i == null || var10.e.g.d.f.i == 0) {
            // jump to target [offset 75]
        }
        a$f var44 = a.s(p0, var36.a);
        if (var10.e.g.d.f.i.c != null && var10.e.g.d.f.i.c != 0) {
            // jump to target [offset 17]
        }
        Object var48 = var10.e.g.d.f.c.get(var44.a);
        if (var48 == null || var48 == 0) {
            // jump to target [offset 5]
        }
        var44.a(var48);
        var10.e.g.d.f.c.put(var44.a, var44);
        if (var44.a != var10.e.g.d.f.c.a) {
            // jump to target [offset 40]
        }
        a$d var57 = a.r(p0, var44);
        if (var57.c == null || var57.c == 0) {
            // jump to target [offset 20]
        }
        var10.e.g.d.f.c.i = var57;
        var10.e.g.d.f.c.c.clear();
        var10.e.g.d.f.c.d.clear();
        var10.e.g.d.f.c.e.clear();
        if (var10.e.g.d.f.c.d == null || var10.e.g.d.f.c.d == 0) {
            // jump to target [offset 10]
        }
        if (var10.e.g.d.f.c.d.b == var57.b) {
            // jump to target [offset 4]
        }
        var10.e.g.d.f.c.e.i = var57;
        int var72 = p0.d();
        p0.s(var4);
        return;
    }

    public final j a(byte[] p0, int p1, int p2) {
        j var1 = p.a(this, p0, p1, p2);
        return var1;
    }

    public void b(byte[] p0, int p1, int p2, q$b p3, j p4) {
        new z(p0, p2);
        new z(p0, p2).p(p1);
        d var3 = this.n(new z(p0, p2));
        p4.accept(var3);
        return;
    }

    public int c() {
        return 2;
    }

    public void reset() {
        this.f.a();
        return;
    }
}
