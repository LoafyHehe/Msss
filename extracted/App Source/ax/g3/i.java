// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.g3.i (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.g3;

import android.content.Context;
import android.os.Handler;
import ax.m2.f;
import ax.nf.x;
import ax.nf.y;
import ax.o2.f;
import ax.o2.j;
import ax.o2.y;
import java.util.Map;

public final class i implements d, y {

    public static final x r;
    public static final x s;
    public static final x t;
    public static final x u;
    public static final x v;
    public static final x w;
    private static i x;
    private final Context a;
    private final y b;
    private final d$a$a c;
    private final f d;
    private final boolean e;
    private final q f;
    private int g;
    private long h;
    private long i;
    private long j;
    private long k;
    private long l;
    private long m;
    private int n;
    private boolean o;
    private int p;
    private String q;

    static {
        Long var1 = Long.valueOf(4300000L, r1);
        Long var2 = Long.valueOf(3200000L, r2);
        Long var3 = Long.valueOf(2400000L, r3);
        Long var4 = Long.valueOf(1700000L, r4);
        Long var5 = Long.valueOf(860000L, r5);
        x var6 = x.E(var1, var2, var3, var4, var5);
        i.r = var6;
        Long var8 = Long.valueOf(1500000L, var2);
        Long var9 = Long.valueOf(980000L, var3);
        Long var10 = Long.valueOf(750000L, r6);
        Long var11 = Long.valueOf(520000L, r6);
        Long var12 = Long.valueOf(290000L, r7);
        x var13 = x.E(var8, var9, var10, var11, var12);
        i.s = var13;
        Long var15 = Long.valueOf(2000000L, var12);
        Long var16 = Long.valueOf(1300000L, var12);
        Long var17 = Long.valueOf(1000000L, var12);
        Long var18 = Long.valueOf(610000L, r7);
        x var19 = x.E(var15, var16, var17, var5, var18);
        i.t = var19;
        Long var21 = Long.valueOf(2500000L, r7);
        Long var22 = Long.valueOf(1200000L, r7);
        Long var23 = Long.valueOf(970000L, r8);
        Long var24 = Long.valueOf(680000L, r9);
        x var25 = x.E(var21, var4, var22, var23, var24);
        i.u = var25;
        Long var27 = Long.valueOf(4700000L, var23);
        Long var28 = Long.valueOf(2800000L, var23);
        Long var29 = Long.valueOf(2100000L, var24);
        x var30 = x.E(var27, var28, var29, var4, var9);
        i.v = var30;
        Long var32 = Long.valueOf(2700000L, var27);
        Long var33 = Long.valueOf(1600000L, var27);
        x var34 = x.E(var32, var15, var33, var16, var17);
        i.w = var34;
        return;
    }

    private i(Context p0, Map p1, int p2, f p3, boolean p4) {
        new Object();
        if (p0 != null && p0 != 0) {
            // jump to target [offset 4]
        }
        Context var5 = p0.getApplicationContext();
        new Object().a = var5;
        y var7 = y.c(p1);
        new Object().b = var7;
        new d$a$a();
        new Object().c = new d$a$a();
        new q(p2);
        new Object().f = new q(p2);
        new Object().d = p3;
        new Object().e = p4;
        if (p0 == null || p0 == 0) {
            // jump to target [offset 31]
        }
        w var18 = w.e(p0);
        int var19 = var18.g();
        new Object().n = var19;
        long var21 = new Object().l(var19);
        new Object().l = var21;
        new h(new Object());
        Executor var24 = b.a();
        var18.l(new h(new Object()), var24);
        return;
        new Object().n = 0;
        new Object().l = 1000000L;
        return;
    }

    public i(Context p0, Map p1, int p2, f p3, boolean p4, i$a p5) {
        new i(p0, p1, p2, p3, p4);
        return;
    }

    public static void j(i p0, int p1) {
        p0.q(p1);
        return;
    }

    private static int[] k(String p0) {
        Class var1 = p0.getClass();
        int var2 = p0.hashCode();
        boolean var3 = p0.equals("ZW");
        if (var3 != null && var3 != 0) {
            // jump to target [offset 4]
        }
        boolean var7 = var3.equals("ZM");
        if (var7 != null && var7 != 0) {
            // jump to target [offset 4]
        }
        boolean var11 = var7.equals("ZA");
        if (var11 != null && var11 != 0) {
            // jump to target [offset 4]
        }
        boolean var15 = var11.equals("YT");
        if (var15 != null && var15 != 0) {
            // jump to target [offset 4]
        }
        boolean var19 = var15.equals("YE");
        if (var19 != null && var19 != 0) {
            // jump to target [offset 4]
        }
        boolean var23 = var19.equals("XK");
        if (var23 != null && var23 != 0) {
            // jump to target [offset 4]
        }
        boolean var27 = var23.equals("WS");
        if (var27 != null && var27 != 0) {
            // jump to target [offset 4]
        }
        boolean var31 = var27.equals("WF");
        if (var31 != null && var31 != 0) {
            // jump to target [offset 4]
        }
        boolean var35 = var31.equals("VU");
        if (var35 != null && var35 != 0) {
            // jump to target [offset 4]
        }
        boolean var39 = var35.equals("VN");
        if (var39 != null && var39 != 0) {
            // jump to target [offset 4]
        }
        boolean var43 = var39.equals("VI");
        if (var43 != null && var43 != 0) {
            // jump to target [offset 4]
        }
        boolean var47 = var43.equals("VG");
        if (var47 != null && var47 != 0) {
            // jump to target [offset 4]
        }
        boolean var51 = var47.equals("VE");
        if (var51 != null && var51 != 0) {
            // jump to target [offset 4]
        }
        boolean var55 = var51.equals("VC");
        if (var55 != null && var55 != 0) {
            // jump to target [offset 4]
        }
        boolean var59 = var55.equals("VA");
        if (var59 != null && var59 != 0) {
            // jump to target [offset 4]
        }
        boolean var63 = var59.equals("UZ");
        if (var63 != null && var63 != 0) {
            // jump to target [offset 4]
        }
        boolean var67 = var63.equals("UY");
        if (var67 != null && var67 != 0) {
            // jump to target [offset 4]
        }
        boolean var71 = var67.equals("US");
        if (var71 != null && var71 != 0) {
            // jump to target [offset 4]
        }
        boolean var75 = var71.equals("UG");
        if (var75 != null && var75 != 0) {
            // jump to target [offset 4]
        }
        boolean var79 = var75.equals("UA");
        if (var79 != null && var79 != 0) {
            // jump to target [offset 4]
        }
        boolean var83 = var79.equals("TZ");
        if (var83 != null && var83 != 0) {
            // jump to target [offset 4]
        }
        boolean var87 = var83.equals("TW");
        if (var87 != null && var87 != 0) {
            // jump to target [offset 4]
        }
        boolean var91 = var87.equals("TV");
        if (var91 != null && var91 != 0) {
            // jump to target [offset 4]
        }
        boolean var95 = var91.equals("TT");
        if (var95 != null && var95 != 0) {
            // jump to target [offset 4]
        }
        boolean var99 = var95.equals("TR");
        if (var99 != null && var99 != 0) {
            // jump to target [offset 4]
        }
        boolean var103 = var99.equals("TO");
        if (var103 != null && var103 != 0) {
            // jump to target [offset 4]
        }
        boolean var107 = var103.equals("TN");
        if (var107 != null && var107 != 0) {
            // jump to target [offset 4]
        }
        boolean var111 = var107.equals("TM");
        if (var111 != null && var111 != 0) {
            // jump to target [offset 4]
        }
        boolean var115 = var111.equals("TL");
        if (var115 != null && var115 != 0) {
            // jump to target [offset 4]
        }
        boolean var119 = var115.equals("TJ");
        if (var119 != null && var119 != 0) {
            // jump to target [offset 4]
        }
        // ... (2132 additional opcodes)
    }

    private long l(int p0) {
        Integer var1 = Integer.valueOf(p0);
        Object var2 = this.b.get(var1);
        if (var2 != null && var2 != 0) {
            // jump to target [offset 17]
        }
        Integer var6 = Integer.valueOf(0);
        Object var7 = this.b.get(var6);
        long var8 = var7.longValue();
        if (r5 != null && r5 != 0) {
            // jump to target [offset 12]
        }
        long var12 = i.m(this.q, var7);
        Long var13 = Long.valueOf(var12, var8);
        if (var13 != null && var13 != 0) {
            // jump to target [offset 9]
        }
        Long var17 = Long.valueOf(1000000L, var8);
        long var18 = var17.longValue();
        return var18;
    }

    private static long m(String p0, int p1) {
        String var1 = t.d(p0);
        int[] var2 = i.k(var1);
        if (p1 == 2) {
            // jump to target [offset 102]
        }
        if (p1 == 3) {
            // jump to target [offset 83]
        }
        if (p1 == 4) {
            // jump to target [offset 65]
        }
        if (p1 == 5) {
            // jump to target [offset 47]
        }
        if (p1 == 7) {
            // jump to target [offset 90]
        }
        if (p1 == 9) {
            // jump to target [offset 25]
        }
        if (p1 == 10) {
            // jump to target [offset 6]
        }
        return 1000000L;
        Object var25 = i.v.get(1000000L[idx]);
        long var26 = var25.longValue();
        return var26;
        Object var28 = i.w.get(var26[idx]);
        long var29 = var28.longValue();
        return var29;
        Object var31 = i.u.get(var29[idx]);
        long var32 = var31.longValue();
        return var32;
        Object var34 = i.t.get(var32[idx]);
        long var35 = var34.longValue();
        return var35;
        Object var37 = i.s.get(var35[idx]);
        long var38 = var37.longValue();
        return var38;
        Object var40 = i.r.get(var38[idx]);
        long var41 = var40.longValue();
        return var41;
    }

    public static i n(Context p0) {
        if (i.x != null && i.x != 0) {
            // jump to target [offset 16]
        }
        new i$b(p0);
        i var5 = new i$b(p0).a();
        i.x = var5;
        return var5;
        throw p0;
    }

    private static boolean o(j p0, boolean p1) {
        if (p1 == null || p1 == 0) {
            // jump to target [offset 12]
        }
        boolean var4 = p0.d(8);
        if (var4 != null && var4 != 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    private void p(int p0, long p1, long p2) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 15]
        }
        if (r2 != null && r2 != 0) {
            // jump to target [offset 9]
        }
        if (r2 != null && r2 != 0) {
            // jump to target [offset 3]
        }
        return;
        this.m = p2;
        this.c.c(p0, p1, r6, p2, r8);
        return;
    }

    private void q(int p0) {
        if (this.n == null || this.n == 0) {
            // jump to target [offset 11]
        }
        if (this.e != null && this.e != 0) {
            // jump to target [offset 7]
        }
        return;
        if (this.o == null || this.o == 0) {
            // jump to target [offset 4]
        }
        if (this.n != this.p) {
            // jump to target [offset 8]
        }
        if (this.q == null || this.q == 0) {
            // jump to target [offset 4]
        }
        return;
        this.n = this.p;
        if (this.p == 1) {
            // jump to target [offset 71]
        }
        if (this.p == null || this.p == 0) {
            // jump to target [offset 69]
        }
        if (this.p != 8) {
            // jump to target [offset 3]
        }
        if (this.q != null && this.q != 0) {
            // jump to target [offset 10]
        }
        String var31 = l0.U(this.a);
        this.q = var31;
        long var33 = this.l(this.p);
        this.l = var33;
        long var35 = this.d.e();
        if (this.g <= 0) {
            // jump to target [offset 9]
        }
        this.p(0, this.i, r5, this.l, r7);
        this.h = var35;
        this.i = 0L;
        this.k = 0L;
        this.j = 0L;
        this.f.i();
        return;
        return;
        throw this.f;
    }

    public final long a() {
        return -9223372036854775807L;
    }

    public void b(f p0, j p1, boolean p2) {
        return;
    }

    public y c() {
        return this;
    }

    public void d(f p0, j p1, boolean p2, int p3) {
        boolean var1 = i.o(p1, p2);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 4]
        }
        return;
        this.i = this.i;
        return;
        throw this.i;
    }

    public void e(d$a p0) {
        this.c.e(p0);
        return;
    }

    public void f(Handler p0, d$a p1) {
        Object var1 = a.e(p0);
        Object var2 = a.e(p1);
        this.c.b(p0, p1);
        return;
    }

    public long g() {
        return this.l;
        throw this.l;
    }

    public void h(f p0, j p1, boolean p2) {
        boolean var1 = i.o(p1, p2);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 4]
        }
        return;
        if (this.g <= 0) {
            // jump to target [offset 4]
        }
        a.g(0);
        long var10 = this.d.e();
        this.j = this.j;
        this.k = this.k;
        if (r5 <= 0) {
            // jump to target [offset 66]
        }
        double var16 = Math.sqrt(this.k, r3);
        this.f.c(var16, this.d);
        if (this.d >= 0) {
            // jump to target [offset 15]
        }
        if (this.d < 0) {
            // jump to target [offset 17]
        }
        float var24 = this.f.f(1056964608);
        this.l = this.k;
        this.p(r5, this.i, r7, this.l, r9);
        this.h = var10;
        this.i = 0L;
        this.g = this.g;
        return;
        throw this.g;
    }

    public void i(f p0, j p1, boolean p2) {
        boolean var1 = i.o(p1, p2);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 4]
        }
        return;
        if (this.g != null && this.g != 0) {
            // jump to target [offset 13]
        }
        long var9 = this.d.e();
        this.h = var9;
        this.g = this.g;
        return;
        throw this.g;
    }
}
