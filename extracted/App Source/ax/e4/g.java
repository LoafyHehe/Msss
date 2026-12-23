// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.e4.g (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.e4;

import android.util.Pair;
import android.util.SparseArray;
import ax.j2.k;
import ax.j2.s;
import ax.k3.g0;
import ax.k3.h;
import ax.k3.m0;
import ax.k3.n;
import ax.k3.o;
import ax.k3.p;
import ax.k3.r;
import ax.m2.a0;
import ax.m2.g0;
import ax.n2.j;
import ax.nf.x;
import ax.v3.c;
import java.util.ArrayDeque;
import java.util.List;

public class g implements n {

    @Deprecated
    public static final r P;
    private static final byte[] Q;
    private static final s R;
    private long A;
    private long B;
    private long C;
    private g$b D;
    private int E;
    private int F;
    private int G;
    private boolean H;
    private boolean I;
    private p J;
    private m0[] K;
    private m0[] L;
    private boolean M;
    private boolean N;
    private long O;
    private final q$a a;
    private final int b;
    private final r c;
    private final List d;
    private final SparseArray e;
    private final a0 f;
    private final a0 g;
    private final a0 h;
    private final byte[] i;
    private final a0 j;
    private final g0 k;
    private final c l;
    private final a0 m;
    private final ArrayDeque n;
    private final ArrayDeque o;
    private final j p;
    private final m0 q;
    private final h r;
    private x s;
    private int t;
    private int u;
    private long v;
    private int w;
    private a0 x;
    private long y;
    private int z;

    static {
        new Object();
        g.P = new Object();
        g.Q = new byte[16];
        new s$b();
        s$b var5 = new s$b().y0("application/x-emsg");
        s var6 = var5.P();
        g.R = var6;
        return;
    }

    public g(q$a p0, int p1) {
        x var1 = x.z();
        new g(p0, p1, 0, 0, var1, 0);
        return;
    }

    public g(q$a p0, int p1, g0 p2, r p3, List p4, m0 p5) {
        new Object();
        new Object().a = p0;
        new Object().b = p1;
        new Object().k = p2;
        new Object().c = p3;
        List var6 = DesugarCollections.unmodifiableList(p4);
        new Object().d = var6;
        new Object().q = p5;
        new c();
        new Object().l = new c();
        new a0(16);
        new Object().m = new a0(16);
        new a0(g.a);
        new Object().f = new a0(g.a);
        new a0(6);
        new Object().g = new a0(6);
        new a0();
        new Object().h = new a0();
        new Object().i = new byte[16];
        new a0(new byte[16]);
        new Object().j = new a0(new byte[16]);
        new ArrayDeque();
        new Object().n = new ArrayDeque();
        new ArrayDeque();
        new Object().o = new ArrayDeque();
        new SparseArray();
        new Object().e = new SparseArray();
        x var28 = x.z();
        new Object().s = var28;
        new Object().B = -9223372036854775807L;
        new Object().A = -9223372036854775807L;
        new Object().C = -9223372036854775807L;
        new Object().J = p.Q;
        new Object().K = new m0[0];
        new Object().L = new m0[0];
        new f(new Object());
        new j(new f(new Object()));
        new Object().p = new j(new f(new Object()));
        new h();
        new Object().r = new h();
        new Object().O = -1L;
        return;
    }

    private void A(d$b p0) {
        if (this.c == null || this.c == 0) {
            // jump to target [offset 4]
        }
        g.E(p0, this.e, 0, this.b, this.i);
        k var5 = g.o(p0.c);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 25]
        }
        int var9 = this.e.size();
        if (0 >= var9) {
            // jump to target [offset 16]
        }
        Object var13 = this.e.valueAt(0);
        var13.n(var5);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 28]
        }
        int var18 = this.e.size();
        if (0 >= var18) {
            // jump to target [offset 18]
        }
        Object var22 = this.e.valueAt(0);
        var22.l(this.A, r6);
        this.A = -9223372036854775807L;
        return;
    }

    private void B(d$b p0) {
        if (this.c != null && this.c != 0) {
            // jump to target [offset 4]
        }
        a.h(0, "Unexpected moov box.");
        k var5 = g.o(p0.c);
        d$b var6 = p0.d(1836475768);
        Object var7 = a.e(var6);
        new SparseArray();
        int var9 = var7.c.size();
        if (0 >= var9) {
            // jump to target [offset 53]
        }
        Object var13 = var7.c.get(0);
        if (var13.a != 1953654136) {
            // jump to target [offset 24]
        }
        Pair var17 = g.O(var13.b);
        int var18 = var17.first.intValue();
        new SparseArray().put(var18, var17.second);
        if (var18 != 1835362404) {
            // jump to target [offset 8]
        }
        long var23 = g.D(var17.second.b);
        d$b var24 = p0.d(1835365473);
        if (var24 == null || var24 == 0) {
            // jump to target [offset 8]
        }
        y var28 = b.u(var24);
        new z();
        d$c var30 = p0.e(1969517665);
        if (var30 == null || var30 == 0) {
            // jump to target [offset 9]
        }
        y var34 = b.I(var30);
        boolean var35 = new z().c(var34);
        d$c var36 = p0.e(1836476516);
        Object var37 = a.e(var36);
        f var38 = b.w(var37.b);
        array[idx] = var38;
        new y(new y$a[1]);
        if (this.b == null || this.b == 0) {
            // jump to target [offset 5]
        }
        new e(this);
        List var45 = b.H(p0, new z(), 1, new y$a[1], var5, 0, 0, new e(this));
        int var46 = var45.size();
        int var47 = this.e.size();
        if (var47 != null && var47 != 0) {
            // jump to target [offset 112]
        }
        String var51 = j.b(var45);
        if (0 >= var46) {
            // jump to target [offset 99]
        }
        Object var55 = var45.get(0);
        m0 var56 = this.J.t(0, var55.a.b);
        var56.c(var55.a.e, 1);
        s$b var58 = var55.a.g.b();
        s$b var59 = var58.W(var51);
        i.l(var55.a.b, new z(), var58);
        array[idx] = var34;
        array[idx] = new y(new y$a[1]);
        i.m(var55.a.b, 0, var58, var55.a.g.l, new y[2]);
        c var64 = this.n(new SparseArray(), var55.a.a);
        s var65 = var58.P();
        new g$b(var56, var55, var64, var65);
        this.e.put(var55.a.a, new g$b(var56, var55, var64, var65));
        long var68 = Math.max(this.B, var65, var55.a.e, var55.a);
        this.B = var68;
        this.J.o();
        return;
        int var72 = this.e.size();
        if (var72 != var46) {
            // jump to target [offset 4]
        }
        a.g(0);
        if (0 >= var46) {
            // jump to target [offset 32]
        }
        Object var80 = this.J.get(0);
        Object var81 = this.e.get(var80.a.a);
        c var82 = this.n(new SparseArray(), var80.a.a);
        var81.j(var80, var82);
        return;
    }

    private void C(long p0) {
        boolean var1 = this.o.isEmpty();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 54]
        }
        Object var5 = this.o.removeFirst();
        this.z = this.z;
        if (var5.b == null || var5.b == 0) {
            // jump to target [offset 3]
        }
        if (this.k == null || this.k == 0) {
            // jump to target [offset 6]
        }
        long var13 = this.k.a(var5.a, var5.c);
        if (0 >= var5.c) {
            // jump to target [offset -44]
        }
        this.K[idx].d(var13, r5, 1, var5.c, this.z, 0);
        return;
    }

    private static long D(a0 p0) {
        p0.b0(8);
        int var2 = p0.v();
        int var3 = b.q(var2);
        if (var3 != null && var3 != 0) {
            // jump to target [offset 7]
        }
        long var7 = p0.O();
        return var7;
        long var9 = p0.T();
        return var9;
    }

    private static void E(d$b p0, SparseArray p1, boolean p2, int p3, byte[] p4) {
        int var1 = p0.d.size();
        if (0 >= var1) {
            // jump to target [offset 23]
        }
        Object var5 = p0.d.get(0);
        if (var5.a != 1953653094) {
            // jump to target [offset 5]
        }
        g.N(var5, p1, p2, p3, p4);
        return;
    }

    private static void F(a0 p0, t p1) {
        p0.b0(8);
        int var2 = p0.v();
        int var3 = b.p(var2);
        if (var3 != 1) {
            // jump to target [offset 5]
        }
        p0.c0(8);
        int var8 = p0.Q();
        if (var8 != 1) {
            // jump to target [offset 23]
        }
        int var12 = b.q(var2);
        if (var12 != null && var12 != 0) {
            // jump to target [offset 7]
        }
        long var16 = p0.O();
        long var17 = p0.T();
        p1.d = p1.d;
        return;
        new StringBuilder("Unexpected saio entry count: ");
        StringBuilder var21 = new StringBuilder("Unexpected saio entry count: ").append(var12);
        String var22 = new StringBuilder("Unexpected saio entry count: ").toString();
        a0 var23 = a0.a(var22, 0);
        throw var23;
    }

    private static void G(s p0, a0 p1, t p2) {
        p1.b0(8);
        int var2 = p1.v();
        int var3 = b.p(var2);
        if (var3 != 1) {
            // jump to target [offset 5]
        }
        p1.c0(8);
        int var8 = p1.M();
        int var9 = p1.Q();
        if (var9 > p2.f) {
            // jump to target [offset 50]
        }
        if (var8 != null && var8 != 0) {
            // jump to target [offset 23]
        }
        if (0 >= var9) {
            // jump to target [offset 28]
        }
        int var19 = p1.M();
        if (var19 <= p0.d) {
            // jump to target [offset 4]
        }
        array[idx] = 0;
        if (p2.m <= p0.d) {
            // jump to target [offset 3]
        }
        Arrays.fill(p2.m, 0, var9, 0);
        Arrays.fill(p2.m, var9, p2.f, 0);
        if (0 <= 0) {
            // jump to target [offset 5]
        }
        p2.d(0);
        return;
        StringBuilder var34 = d.i("Saiz sample count ", var9, " is greater than fragment sample count");
        StringBuilder var35 = var34.append(p2.f);
        String var36 = var34.toString();
        a0 var37 = a0.a(var36, 0);
        throw var37;
    }

    private static void H(d$b p0, String p1, t p2) {
        int var1 = p0.c.size();
        if (0 >= var1) {
            // jump to target [offset 53]
        }
        Object var5 = p0.c.get(0);
        if (var5.a != 1935828848) {
            // jump to target [offset 13]
        }
        var5.b.b0(12);
        int var10 = var5.b.v();
        if (var10 != 1936025959) {
            // jump to target [offset 19]
        }
        if (var10 != 1936158820) {
            // jump to target [offset 12]
        }
        var5.b.b0(12);
        int var18 = var5.b.v();
        if (var18 != 1936025959) {
            // jump to target [offset 3]
        }
        if (var5.b == null || var5.b == 0) {
            // jump to target [offset 160]
        }
        if (var5.b != null && var5.b != 0) {
            // jump to target [offset 4]
        }
        var5.b.b0(8);
        int var29 = var5.b.v();
        int var30 = b.q(var29);
        var5.b.c0(4);
        if (var30 != 1) {
            // jump to target [offset 5]
        }
        var5.b.c0(4);
        int var36 = var5.b.v();
        if (var36 != 1) {
            // jump to target [offset 120]
        }
        var5.b.b0(8);
        int var41 = var5.b.v();
        int var42 = b.q(var41);
        var5.b.c0(4);
        if (var42 != 1) {
            // jump to target [offset 20]
        }
        long var47 = var5.b.O();
        if (var42 == null || var42 == 0) {
            // jump to target [offset 3]
        }
        a0 var51 = a0.d("Variable length description in sgpd found (unsupported)");
        throw var51;
        if (var51 < 2) {
            // jump to target [offset 5]
        }
        var5.b.c0(4);
        long var57 = var5.b.O();
        if (var51 != null && var51 != 0) {
            // jump to target [offset 63]
        }
        var5.b.c0(1);
        int var62 = var5.b.M();
        int var63 = var5.b.M();
        if (var63 != 1) {
            // jump to target [offset 4]
        }
        if (0 != null && 0 != 0) {
            // jump to target [offset 3]
        }
        int var70 = var5.b.M();
        var5.b.q(new byte[16], 0, 16);
        if (var70 != null && var70 != 0) {
            // jump to target [offset 11]
        }
        int var75 = var5.b.M();
        var5.b.q(new byte[var75], 0, var75);
        p2.l = 1;
        new s(0, p1, var70, new byte[16], r14, r15, new byte[var75]);
        p2.n = new s(0, p1, var70, new byte[16], r14, r15, new byte[var75]);
        return;
        a0 var81 = a0.d("Entry count in sgpd != 1 (unsupported).");
        throw var81;
        a0 var83 = a0.d("Entry count in sbgp != 1 (unsupported).");
        throw var83;
        return;
    }

    private static void I(a0 p0, int p1, t p2) {
        p0.b0(p1);
        int var2 = p0.v();
        int var3 = b.p(var2);
        if (r0 != null && r0 != 0) {
            // jump to target [offset 67]
        }
        if (var3 == null || var3 == 0) {
            // jump to target [offset 4]
        }
        int var10 = p0.Q();
        if (var10 != null && var10 != 0) {
            // jump to target [offset 10]
        }
        Arrays.fill(p2.m, 0, p2.f, 0);
        return;
        if (var10 != p2.f) {
            // jump to target [offset 18]
        }
        Arrays.fill(p2.m, 0, var10, p2.f);
        int var20 = p2.m.a();
        p2.d(var20);
        p2.b(p2.m);
        return;
        StringBuilder var24 = d.i("Senc sample count ", var10, " is different from fragment sample count");
        StringBuilder var25 = var24.append(p2.f);
        String var26 = var24.toString();
        a0 var27 = a0.a(var26, 0);
        throw var27;
        a0 var29 = a0.d("Overriding TrackEncryptionBox parameters is unsupported.");
        throw var29;
    }

    private static void J(a0 p0, t p1) {
        g.I(p0, 0, p1);
        return;
    }

    private static Pair K(a0 p0, long p1) {
        p0.b0(8);
        int var2 = p0.v();
        int var3 = b.q(var2);
        p0.c0(4);
        long var5 = p0.O();
        if (var3 != null && var3 != 0) {
            // jump to target [offset 14]
        }
        long var9 = p0.O();
        long var10 = p0.O();
        long var11 = p0.T();
        long var12 = p0.T();
        long var13 = l0.r1(var11, r4, 1000000L, r6, var5, r8);
        p0.c0(2);
        int var15 = p0.U();
        if (0 >= var15) {
            // jump to target [offset 61]
        }
        int var19 = p0.v();
        if (-2147483648 != null && -2147483648 != 0) {
            // jump to target [offset 44]
        }
        long var23 = p0.O();
        array[idx] = var19;
        array[idx] = var10;
        array[idx] = var13;
        long var27 = l0.r1(var11, r4, 1000000L, var19, var5, r8);
        array[idx] = new long[var15][idx];
        p0.c0(4);
        a0 var30 = a0.a("Unhandled indirect reference", 0);
        throw var30;
        Long var32 = Long.valueOf(var13, r12);
        new g(new int[var15], new long[var15], new long[var15], new long[var15]);
        Pair var34 = Pair.create(var32, new g(new int[var15], new long[var15], new long[var15], new long[var15]));
        return var34;
    }

    private static long L(a0 p0) {
        p0.b0(8);
        int var2 = p0.v();
        int var3 = b.q(var2);
        if (var3 != 1) {
            // jump to target [offset 7]
        }
        long var7 = p0.T();
        return var7;
        long var9 = p0.O();
        return var9;
    }

    private static g$b M(a0 p0, SparseArray p1, boolean p2) {
        p0.b0(8);
        int var2 = p0.v();
        int var3 = b.p(var2);
        int var4 = p0.v();
        if (p2 == null || p2 == 0) {
            // jump to target [offset 10]
        }
        Object var8 = p1.valueAt(0);
        Object var9 = var8.get(var4);
        if (var9 != null && var9 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        if (0 == null || 0 == 0) {
            // jump to target [offset 12]
        }
        long var17 = 0.T();
        var9.b.c = var17;
        var9.b.d = var17;
        if (var17 == null || var17 == 0) {
            // jump to target [offset 9]
        }
        int var23 = 0.v();
        if (r2 == null || r2 == 0) {
            // jump to target [offset 7]
        }
        int var27 = 0.v();
        if (r3 == null || r3 == 0) {
            // jump to target [offset 7]
        }
        int var31 = 0.v();
        if (var3 == null || var3 == 0) {
            // jump to target [offset 7]
        }
        int var35 = 0.v();
        new c(var9.e.a, var9.e.b, var9.e.c, var9.e.d);
        var9.b.a = new c(var9.e.a, var9.e.b, var9.e.c, var9.e.d);
        return var9;
    }

    private static void N(d$b p0, SparseArray p1, boolean p2, int p3, byte[] p4) {
        d$c var1 = p0.e(1952868452);
        Object var2 = a.e(var1);
        g$b var3 = g.M(var2.b, p1, p2);
        if (var3 != null && var3 != 0) {
            // jump to target [offset 4]
        }
        var3.k();
        boolean var8 = g$b.b(var3, 1);
        d$c var9 = p0.e(1952867444);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 17]
        }
        if (r5 != null && r5 != 0) {
            // jump to target [offset 13]
        }
        long var16 = g.L(var9.b);
        var3.b.q = var16;
        var3.b.r = 1;
        var3.b.q = var16;
        var3.b.r = var3.b.r;
        g.Q(p0, var3, p3);
        Object var22 = a.e(var3.b.a);
        s var23 = var3.d.a.b(var22.a);
        d$c var24 = p0.e(1935763834);
        if (var24 == null || var24 == 0) {
            // jump to target [offset 13]
        }
        Object var28 = a.e(var23);
        g.G(var28, var24.b, var3.b);
        d$c var30 = p0.e(1935763823);
        if (var30 == null || var30 == 0) {
            // jump to target [offset 7]
        }
        g.F(var30.b, var3.b);
        d$c var35 = p0.e(1936027235);
        if (var35 == null || var35 == 0) {
            // jump to target [offset 7]
        }
        g.J(var35.b, var3.b);
        if (var23 == null || var23 == 0) {
            // jump to target [offset 5]
        }
        g.H(p0, 0, var3.b);
        int var44 = p0.c.size();
        if (0 >= var44) {
            // jump to target [offset 25]
        }
        Object var48 = p0.c.get(0);
        if (var48.a != 1970628964) {
            // jump to target [offset 7]
        }
        g.R(var48.b, var3.b, p4);
        return;
    }

    private static Pair O(a0 p0) {
        p0.b0(12);
        int var2 = p0.v();
        int var3 = p0.v();
        int var4 = p0.v();
        int var5 = p0.v();
        int var6 = p0.v();
        Integer var7 = Integer.valueOf(var2);
        new c(var3, var4, var5, var6);
        Pair var9 = Pair.create(var7, new c(var3, var4, var5, var6));
        return var9;
    }

    private static int P(g$b p0, int p1, int p2, a0 p3, int p4) {
        p3.b0(8);
        int var2 = p3.v();
        int var3 = b.p(var2);
        Object var4 = l0.i(p0.b.a);
        int var5 = p3.Q();
        array[idx] = var5;
        array[idx] = p0.b.c;
        if (r9 == null || r9 == 0) {
            // jump to target [offset 10]
        }
        int var11 = p3.v();
        array[idx] = p0.b.c;
        if (p0.b.g == null || p0.b.g == 0) {
            // jump to target [offset 4]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 6]
        }
        int var19 = p3.v();
        if (r10 == null || r10 == 0) {
            // jump to target [offset 4]
        }
        if (r11 == null || r11 == 0) {
            // jump to target [offset 4]
        }
        if (r12 == null || r12 == 0) {
            // jump to target [offset 4]
        }
        if (var3 == null || var3 == 0) {
            // jump to target [offset 4]
        }
        boolean var32 = g.s(p0.d.a);
        if (var32 == null || var32 == 0) {
            // jump to target [offset 13]
        }
        Object var36 = l0.i(p0.d.a.j);
        if (p0.d.a.b != 2) {
            // jump to target [offset 8]
        }
        if (p0.d.a.b == null || p0.d.a.b == 0) {
            // jump to target [offset 4]
        }
        if (p4 >= p0.b.h[idx]) {
            // jump to target [offset 134]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 9]
        }
        int var49 = p3.v();
        int var50 = g.i(var4.b);
        if (0 == null || 0 == 0) {
            // jump to target [offset 9]
        }
        int var54 = p3.v();
        int var55 = g.i(var4.c);
        if (0 == null || 0 == 0) {
            // jump to target [offset 11]
        }
        int var59 = p3.v();
        if (p4 != null && p4 != 0) {
            // jump to target [offset 8]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 6]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 13]
        }
        int var69 = p3.v();
        long var70 = l0.r1(var69, r19, 1000000L, r21, p0.d.a.c, r23);
        array[idx] = var70;
        if (p0.b.r != null && p0.b.r != 0) {
            // jump to target [offset 10]
        }
        array[idx] = p0.d.h;
        array[idx] = var19;
        if (p0.d.h != null && p0.d.h != 0) {
            // jump to target [offset 8]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 4]
        }
        if (p4 != null && p4 != 0) {
            // jump to target [offset 4]
        }
        array[idx] = 0;
        p0.b.q = p0.b.q;
        return p0.b.h[idx];
    }

    private static void Q(d$b p0, g$b p1, int p2) {
        int var1 = p0.c.size();
        if (0 >= var1) {
            // jump to target [offset 31]
        }
        Object var5 = p0.c.get(0);
        if (var5.a != 1953658222) {
            // jump to target [offset 18]
        }
        var5.b.b0(12);
        int var10 = var5.b.Q();
        if (var10 <= 0) {
            // jump to target [offset 5]
        }
        p1.h = 0;
        p1.g = 0;
        p1.f = 0;
        p1.b.e(0, 0);
        if (0 >= var1) {
            // jump to target [offset 25]
        }
        Object var21 = p0.c.get(0);
        if (var21.a != var10) {
            // jump to target [offset 12]
        }
        int var25 = g.P(p1, 0, p2, var21.b, 0);
        return;
    }

    private static void R(a0 p0, t p1, byte[] p2) {
        p0.b0(8);
        p0.q(p2, 0, 16);
        boolean var3 = Arrays.equals(p2, g.Q);
        if (var3 != null && var3 != 0) {
            // jump to target [offset 3]
        }
        return;
        g.I(p0, 16, p1);
        return;
    }

    private void S(long p0) {
        boolean var1 = this.n.isEmpty();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 28]
        }
        Object var5 = this.n.peek();
        if (r2 != null && r2 != 0) {
            // jump to target [offset 14]
        }
        Object var9 = this.n.pop();
        this.x(var9);
        this.m();
        return;
    }

    private boolean T(o p0) {
        if (this.w != null && this.w != 0) {
            // jump to target [offset 38]
        }
        byte[] var4 = this.m.f();
        boolean var5 = p0.a(var4, 0, 8, 1);
        if (var5 != null && var5 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        this.w = 8;
        this.m.b0(0);
        long var12 = this.m.O();
        this.v = var12;
        int var14 = this.m.v();
        this.u = var14;
        if (var14 != null && var14 != 0) {
            // jump to target [offset 25]
        }
        byte[] var19 = this.m.f();
        p0.readFully(var19, 8, 8);
        this.w = this.w;
        long var22 = this.m.T();
        this.v = var22;
        if (this.m != null && this.m != 0) {
            // jump to target [offset 43]
        }
        long var27 = p0.getLength();
        if (this.m != null && this.m != 0) {
            // jump to target [offset 20]
        }
        boolean var31 = this.n.isEmpty();
        if (var31 != null && var31 != 0) {
            // jump to target [offset 12]
        }
        Object var35 = this.n.peek();
        if (var35 == null || var35 == 0) {
            // jump to target [offset 13]
        }
        long var39 = p0.getPosition();
        this.v = var35.b;
        if (r10 < 0) {
            // jump to target [offset 316]
        }
        if (r10 == null || r10 == 0) {
            // jump to target [offset 83]
        }
        if (this.u != 1936286840) {
            // jump to target [offset 66]
        }
        this.j.X(r5);
        byte[] var51 = this.m.f();
        byte[] var52 = this.j.f();
        System.arraycopy(var51, 0, var52, 0, 8);
        byte[] var54 = this.j.f();
        p0.readFully(var54, 8, this.w);
        new d$c(1936286840, this.j);
        long var57 = p0.e();
        Pair var58 = g.K(new d$c(1936286840, this.j).b, var57, this.w);
        this.r.a(var58.second);
        boolean var60 = var58.second.c(this.r, 1);
        this.m();
        return 1;
        long var63 = var58.second.getPosition();
        if (this.u == 1836019558) {
            // jump to target [offset 4]
        }
        if (this.u != 1835295092) {
            // jump to target [offset 20]
        }
        if (this.M != null && this.M != 0) {
            // jump to target [offset 16]
        }
        new h0$b(this.B, r10, var63, r5);
        this.J.h(new h0$b(this.B, r10, var63, r5));
        this.M = 1;
        if (this.u != 1836019558) {
            // jump to target [offset 30]
        }
        int var79 = this.e.size();
        if (0 >= var79) {
            // jump to target [offset 21]
        }
        Object var83 = this.e.valueAt(0);
        var83.b.b = var63;
        var83.b.d = var63;
        var83.b.c = var63;
        if (this.u != 1835295092) {
            // jump to target [offset 13]
        }
        this.D = 0;
        this.y = var63;
        this.t = 2;
        return 1;
        boolean var94 = g.X(this.v);
        if (var94 == null || var94 == 0) {
            // jump to target [offset 58]
        }
        long var98 = 2.getPosition();
        if (this.w == null || this.w == 0) {
            // jump to target [offset 12]
        }
        if (this.u != 1835365473) {
            // jump to target [offset 5]
        }
        this.v(2);
        new d$b(this.u, var98, var57);
        this.n.push(new d$b(this.u, var98, var57));
        if (this.w != null && this.w != 0) {
            // jump to target [offset 6]
        }
        this.S(var98, var57);
        this.m();
        boolean var113 = g.Y(this.u);
        if (var113 == null || var113 == 0) {
            // jump to target [offset 52]
        }
        if (this.w != var57) {
            // jump to target [offset 41]
        }
        if (this.w > 0) {
            // jump to target [offset 28]
        }
        // ... (35 additional opcodes)
    }

    private void U(o p0) {
        if (this.x == null || this.x == 0) {
            // jump to target [offset 22]
        }
        byte[] var4 = this.x.f();
        p0.readFully(var4, 8, r1);
        new d$c(this.u, this.x);
        this.z(new d$c(this.u, this.x), p0);
        p0.k(new d$c(this.u, this.x));
        long var9 = p0.getPosition();
        this.S(var9, new d$c(this.u, this.x));
        return;
    }

    private void V(o p0) {
        int var1 = this.e.size();
        if (0 >= var1) {
            // jump to target [offset 35]
        }
        Object var5 = this.e.valueAt(0);
        if (var5.b.p == null || var5.b.p == 0) {
            // jump to target [offset 18]
        }
        if (r8 >= 0) {
            // jump to target [offset 12]
        }
        Object var12 = this.e.valueAt(0);
        if (var12 != null && var12 != 0) {
            // jump to target [offset 6]
        }
        this.t = 3;
        return;
        long var18 = 3.getPosition();
        if (var1 < 0) {
            // jump to target [offset 11]
        }
        3.k(var1);
        var12.b.a(3);
        return;
        a0 var25 = a0.a("Offset to encryption data was negative.", 0);
        throw var25;
    }

    private boolean W(o p0) {
        if (this.D != null && this.D != 0) {
            // jump to target [offset 59]
        }
        g$b var4 = g.p(this.e);
        if (var4 != null && var4 != 0) {
            // jump to target [offset 26]
        }
        long var8 = p0.getPosition();
        if (var4 < 0) {
            // jump to target [offset 9]
        }
        p0.k(var4);
        this.m();
        return 0;
        a0 var15 = a0.a("Offset to end of mdat was negative.", 0);
        throw var15;
        long var17 = var4.d();
        long var18 = var15.getPosition();
        if (r6 >= 0) {
            // jump to target [offset 10]
        }
        s.h("FragmentedMp4Extractor", "Ignoring negative offset to sample data.");
        var15.k(0);
        this.D = var4;
        if (this.t != 3) {
            // jump to target [offset 124]
        }
        int var28 = var4.f();
        this.E = var28;
        boolean var30 = this.h(var4.d.a.g);
        this.H = var30;
        if (var4.f >= var4.i) {
            // jump to target [offset 21]
        }
        var15.k(this.E);
        var4.m();
        boolean var37 = var4.h();
        if (var37 != null && var37 != 0) {
            // jump to target [offset 4]
        }
        this.D = 0;
        this.t = 3;
        return 1;
        if (var4.d.a.h != 1) {
            // jump to target [offset 12]
        }
        this.E = this.E;
        var37.k(8);
        boolean var49 = "audio/ac4".equals(var4.d.a.g.o);
        if (var49 == null || var49 == 0) {
            // jump to target [offset 29]
        }
        int var53 = var4.i(this.E, 7);
        this.F = var53;
        c.b(this.E, this.j);
        var4.a.g(this.j, 7);
        this.F = this.F;
        int var58 = var4.i(this.F, this.E);
        this.F = var58;
        this.E = this.E;
        this.t = 4;
        this.G = this.E;
        long var63 = var4.e();
        if (this.k == null || this.k == 0) {
            // jump to target [offset 6]
        }
        long var67 = this.k.a(var63, r11);
        if (var4.d.a.k == null || var4.d.a.k == 0) {
            // jump to target [offset 285]
        }
        byte[] var71 = this.g.f();
        array[idx] = this.E;
        array[idx] = this.E;
        array[idx] = this.E;
        if (this.F >= this.E) {
            // jump to target [offset 279]
        }
        if (this.G != null && this.G != 0) {
            // jump to target [offset 131]
        }
        if (this.L > 0) {
            // jump to target [offset 6]
        }
        if (this.H != null && this.H != 0) {
            // jump to target [offset 19]
        }
        int var87 = g.o(var4.d.a.g);
        if (var4.d.a.k > this.E) {
            // jump to target [offset 3]
        }
        var37.readFully(var71, var4.d.a.k, var4.d.a.k);
        this.g.b0(this.E);
        int var93 = this.g.v();
        if (var93 < 0) {
            // jump to target [offset 77]
        }
        this.G = var93;
        this.f.b0(this.E);
        var4.a.g(this.f, 4);
        this.F = this.F;
        this.E = this.E;
        if (this.L <= 0) {
            // jump to target [offset 16]
        }
        if (0 <= 0) {
            // jump to target [offset 14]
        }
        boolean var108 = g.n(var4.d.a.g, var71[idx]);
        if (var108 == null || var108 == 0) {
            // jump to target [offset 4]
        }
        this.I = 0;
        var4.a.g(this.g, 0);
        this.F = this.F;
        if (0 <= 0) {
            // jump to target [offset 16]
        }
        if (this.H != null && this.H != 0) {
            // jump to target [offset 12]
        }
        // ... (111 additional opcodes)
    }

    private static boolean X(int p0) {
        if (p0 == 1836019574) {
            // jump to target [offset 50]
        }
        if (p0 == 1953653099) {
            // jump to target [offset 45]
        }
        if (p0 == 1835297121) {
            // jump to target [offset 40]
        }
        if (p0 == 1835626086) {
            // jump to target [offset 35]
        }
        if (p0 == 1937007212) {
            // jump to target [offset 30]
        }
        if (p0 == 1836019558) {
            // jump to target [offset 25]
        }
        if (p0 == 1953653094) {
            // jump to target [offset 20]
        }
        if (p0 == 1836475768) {
            // jump to target [offset 15]
        }
        if (p0 == 1701082227) {
            // jump to target [offset 10]
        }
        if (p0 != 1835365473) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    private static boolean Y(int p0) {
        if (p0 == 1751411826) {
            // jump to target [offset 155]
        }
        if (p0 == 1835296868) {
            // jump to target [offset 150]
        }
        if (p0 == 1836476516) {
            // jump to target [offset 145]
        }
        if (p0 == 1936286840) {
            // jump to target [offset 140]
        }
        if (p0 == 1937011556) {
            // jump to target [offset 135]
        }
        if (p0 == 1937011827) {
            // jump to target [offset 130]
        }
        if (p0 == 1668576371) {
            // jump to target [offset 125]
        }
        if (p0 == 1937011555) {
            // jump to target [offset 120]
        }
        if (p0 == 1937011578) {
            // jump to target [offset 115]
        }
        if (p0 == 1937013298) {
            // jump to target [offset 110]
        }
        if (p0 == 1937007471) {
            // jump to target [offset 105]
        }
        if (p0 == 1668232756) {
            // jump to target [offset 100]
        }
        if (p0 == 1937011571) {
            // jump to target [offset 95]
        }
        if (p0 == 1952867444) {
            // jump to target [offset 90]
        }
        if (p0 == 1952868452) {
            // jump to target [offset 85]
        }
        if (p0 == 1953196132) {
            // jump to target [offset 80]
        }
        if (p0 == 1953654136) {
            // jump to target [offset 75]
        }
        if (p0 == 1953658222) {
            // jump to target [offset 70]
        }
        if (p0 == 1886614376) {
            // jump to target [offset 65]
        }
        if (p0 == 1935763834) {
            // jump to target [offset 60]
        }
        if (p0 == 1935763823) {
            // jump to target [offset 55]
        }
        if (p0 == 1936027235) {
            // jump to target [offset 50]
        }
        if (p0 == 1970628964) {
            // jump to target [offset 45]
        }
        if (p0 == 1935828848) {
            // jump to target [offset 40]
        }
        if (p0 == 1936158820) {
            // jump to target [offset 35]
        }
        if (p0 == 1701606260) {
            // jump to target [offset 30]
        }
        if (p0 == 1835362404) {
            // jump to target [offset 25]
        }
        if (p0 == 1701671783) {
            // jump to target [offset 20]
        }
        if (p0 == 1969517665) {
            // jump to target [offset 15]
        }
        if (p0 == 1801812339) {
            // jump to target [offset 10]
        }
        if (p0 != 1768715124) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    public static n[] e() {
        n[] var1 = g.u();
        return var1;
    }

    public static void f(g p0, long p1, a0 p2) {
        p0.t(p1, r2, p2);
        return;
    }

    private boolean h(s p0) {
        boolean var1 = Objects.equals(p0.o, "video/avc");
        if (var1 == null || var1 == 0) {
            // jump to target [offset 10]
        }
        if (this.b == null || this.b == 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
        boolean var10 = Objects.equals(this.b.o, "video/hevc");
        if (var10 == null || var10 == 0) {
            // jump to target [offset 9]
        }
        if (this.b == null || this.b == 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    private static int i(int p0) {
        if (p0 < 0) {
            // jump to target [offset 3]
        }
        return p0;
        new StringBuilder("Unexpected negative value: ");
        StringBuilder var6 = new StringBuilder("Unexpected negative value: ").append(p0);
        String var7 = new StringBuilder("Unexpected negative value: ").toString();
        a0 var8 = a0.a(var7, 0);
        throw var8;
    }

    public static int l(int p0) {
        if (r0 == null || r0 == 0) {
            // jump to target [offset 5]
        }
        if (p0 == null || p0 == 0) {
            // jump to target [offset 5]
        }
        return p0;
        return 0;
    }

    private void m() {
        this.t = 0;
        this.w = 0;
        return;
    }

    private c n(SparseArray p0, int p1) {
        int var1 = p0.size();
        if (var1 != 1) {
            // jump to target [offset 10]
        }
        Object var5 = p0.valueAt(0);
        return var5;
        Object var7 = var5.get(0);
        Object var8 = a.e(var7);
        return var8;
    }

    private static k o(List p0) {
        int var1 = p0.size();
        if (0 >= var1) {
            // jump to target [offset 55]
        }
        Object var5 = p0.get(0);
        if (var5.a != 1886614376) {
            // jump to target [offset 39]
        }
        if (0 != null && 0 != 0) {
            // jump to target [offset 7]
        }
        new ArrayList();
        byte[] var13 = var5.b.f();
        UUID var14 = n.f(var13);
        if (var14 != null && var14 != 0) {
            // jump to target [offset 10]
        }
        s.h("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
        new k$b("Skipped pssh atom (failed to extract uuid)", "video/mp4", "FragmentedMp4Extractor");
        boolean var20 = new ArrayList().add(new k$b("Skipped pssh atom (failed to extract uuid)", "video/mp4", "FragmentedMp4Extractor"));
        if (new ArrayList() != null && new ArrayList() != 0) {
            // jump to target [offset 3]
        }
        return 0;
        new k(new ArrayList());
        return new k(new ArrayList());
    }

    private static g$b p(SparseArray p0) {
        int var1 = p0.size();
        if (0 >= var1) {
            // jump to target [offset 50]
        }
        Object var5 = p0.valueAt(0);
        boolean var6 = g$b.a(var5);
        if (var6 != null && var6 != 0) {
            // jump to target [offset 10]
        }
        if (var5.f == var5.d.b) {
            // jump to target [offset 27]
        }
        boolean var13 = g$b.a(var5);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 11]
        }
        if (var5.h != var5.b.e) {
            // jump to target [offset 3]
        }
        long var20 = var5.d();
        if (r8 >= 0) {
            // jump to target [offset 4]
        }
        return var5;
    }

    private void r() {
        this.K = new m0[2];
        if (this.q == null || this.q == 0) {
            // jump to target [offset 6]
        }
        array[idx] = this.q;
        if (this.b == null || this.b == 0) {
            // jump to target [offset 16]
        }
        m0 var9 = this.J.t(100, 5);
        array[idx] = var9;
        Object[] var11 = l0.i1(this.K, this.b);
        this.K = var11;
        if (0 >= this.b) {
            // jump to target [offset 12]
        }
        var11[idx].a(g.R);
        int var17 = this.d.size();
        this.L = new m0[var17];
        if (0 >= this.L) {
            // jump to target [offset 30]
        }
        m0 var22 = this.J.t(101, 3);
        Object var23 = this.d.get(0);
        var22.a(var23);
        array[idx] = var22;
        return;
    }

    private static boolean s(r p0) {
        if (p0.i == null || p0.i == 0) {
            // jump to target [offset 50]
        }
        if (r2 != 1) {
            // jump to target [offset 46]
        }
        if (p0.j != null && p0.j != 0) {
            // jump to target [offset 3]
        }
        if (p0.i != null && p0.i != 0) {
            // jump to target [offset 3]
        }
        return 1;
        long var14 = l0.r1(p0.i[idx], r5, 1000000L, r7, p0.d, r9);
        long var15 = l0.r1(p0.j[idx], r7, 1000000L, r9, p0.c, r11);
        if (p0 < 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    private void t(long p0, a0 p1) {
        f.a(p0, r3, p1, this.L);
        return;
    }

    private static n[] u() {
        new g(q$a.a, 32);
        array[idx] = new g(q$a.a, 32);
        return new n[1];
    }

    private void v(o p0) {
        this.j.X(8);
        byte[] var2 = this.j.f();
        p0.n(var2, 0, 8);
        b.g(this.j);
        int var5 = this.j.g();
        p0.k(var5);
        p0.j();
        return;
    }

    private void x(d$b p0) {
        if (p0.a != 1836019574) {
            // jump to target [offset 6]
        }
        this.B(p0);
        return;
        if (p0.a != 1836019558) {
            // jump to target [offset 6]
        }
        this.A(p0);
        return;
        boolean var11 = this.n.isEmpty();
        if (var11 != null && var11 != 0) {
            // jump to target [offset 13]
        }
        Object var15 = this.n.peek();
        var15.b(p0);
        return;
    }

    private void y(a0 p0) {
        if (this.K != null && this.K != 0) {
            // jump to target [offset 4]
        }
        p0.b0(8);
        int var5 = p0.v();
        int var6 = b.q(var5);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 71]
        }
        if (var6 == 1) {
            // jump to target [offset 10]
        }
        a.k("Skipping unsupported emsg version: ", var6, "FragmentedMp4Extractor");
        return;
        long var15 = "FragmentedMp4Extractor".O();
        long var16 = "FragmentedMp4Extractor".T();
        long var17 = l0.r1(var16, r7, 1000000L, r9, var15, r11);
        long var18 = "FragmentedMp4Extractor".O();
        long var19 = l0.r1(var18, r7, 1000L, r9, var15, r11);
        long var20 = "FragmentedMp4Extractor".O();
        String var21 = "FragmentedMp4Extractor".G();
        Object var22 = a.e(var21);
        String var23 = "FragmentedMp4Extractor".G();
        Object var24 = a.e(var23);
        String var25 = "FragmentedMp4Extractor".G();
        Object var26 = a.e(var25);
        String var27 = "FragmentedMp4Extractor".G();
        Object var28 = a.e(var27);
        long var29 = "FragmentedMp4Extractor".O();
        long var30 = "FragmentedMp4Extractor".O();
        long var31 = l0.r1(var30, var17, 1000000L, r14, var29, var22);
        if (var30 == null || var30 == 0) {
            // jump to target [offset 4]
        }
        long var35 = "FragmentedMp4Extractor".O();
        long var36 = l0.r1(var35, var17, 1000L, r14, var29, var22);
        long var37 = "FragmentedMp4Extractor".O();
        int var38 = "FragmentedMp4Extractor".a();
        int var39 = "FragmentedMp4Extractor".a();
        "FragmentedMp4Extractor".q(new byte[var38], 0, var39);
        new a(var22, var24, var36, r19, var37, r21, new byte[var38]);
        byte[] var42 = this.l.a(new a(var22, var24, var36, r19, var37, r21, new byte[var38]));
        new a0(var42);
        int var44 = new a0(var42).a();
        if (0 >= var28) {
            // jump to target [offset 13]
        }
        new a0(var42).b0(0);
        this.K[idx].g(new a0(var42), var44);
        if (new a0(var42) != null && new a0(var42) != 0) {
            // jump to target [offset 16]
        }
        new g$a(var31, r7, "Skipping unsupported emsg version: ", var44);
        this.o.addLast(new g$a(var31, r7, "Skipping unsupported emsg version: ", var44));
        this.z = this.z;
        return;
        boolean var57 = this.o.isEmpty();
        if (var57 != null && var57 != 0) {
            // jump to target [offset 18]
        }
        new g$a(-9223372036854775807L, var37, 0, var44);
        this.o.addLast(new g$a(-9223372036854775807L, var37, 0, var44));
        this.z = this.z;
        return;
        if (this.k == null || this.k == 0) {
            // jump to target [offset 24]
        }
        boolean var68 = this.k.g();
        if (var68 != null && var68 != 0) {
            // jump to target [offset 18]
        }
        new g$a(-9223372036854775807L, var37, 0, var44);
        this.o.addLast(new g$a(-9223372036854775807L, var37, 0, var44));
        this.z = this.z;
        return;
        if (this.k == null || this.k == 0) {
            // jump to target [offset 6]
        }
        long var79 = this.k.a(-9223372036854775807L, var37);
        if (0 >= new g$a(-9223372036854775807L, var37, 0, var44)) {
            // jump to target [offset 18]
        }
        this.K[idx].d(var79, var22, 1, var44, 0, 0);
        return;
    }

    private void z(d$c p0, o p1) {
        boolean var1 = this.n.isEmpty();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 14]
        }
        Object var5 = this.n.peek();
        var5.c(p0);
        return;
        if (p0.a != 1936286840) {
            // jump to target [offset 73]
        }
        long var11 = var5.getPosition();
        Pair var12 = g.K(p0.b, var11, 1936286840);
        this.r.a(var12.second);
        if (this.M != null && this.M != 0) {
            // jump to target [offset 24]
        }
        long var17 = var12.first.longValue();
        this.C = var17;
        this.J.h(var12.second);
        this.M = 1;
        return;
        if (this.b == null || this.b == 0) {
            // jump to target [offset 31]
        }
        if (this.N != null && this.N != 0) {
            // jump to target [offset 27]
        }
        int var28 = this.r.c();
        if (var28 <= 1) {
            // jump to target [offset 19]
        }
        long var32 = this.J.getPosition();
        this.O = var32;
        return;
        if (this.M != 1701671783) {
            // jump to target [offset 7]
        }
        this.y(var32.b);
        return;
    }

    public void a(long p0, long p1) {
        int var1 = this.e.size();
        if (0 >= var1) {
            // jump to target [offset 16]
        }
        Object var5 = this.e.valueAt(0);
        var5.k();
        this.o.clear();
        this.z = 0;
        this.p.b();
        this.A = p1;
        this.n.clear();
        this.m();
        return;
    }

    public void b(p p0) {
        if (this.b != null && this.b != 0) {
            // jump to target [offset 10]
        }
        new r(p0, this.a);
        this.J = new r(p0, this.a);
        this.m();
        this.r();
        if (this.c == null || this.c == 0) {
            // jump to target [offset 72]
        }
        s$b var11 = this.c.g.b();
        String var12 = j.a(this.c.g);
        s$b var13 = var11.W(var12);
        m0 var14 = this.J.t(0, this.c.b);
        new u(this.c, new long[0], new int[0], 0, new long[0], new int[0], 0L, r12);
        new c(0, 0, 0, 0);
        s var17 = var11.P();
        new g$b(var14, new u(this.c, new long[0], new int[0], 0, new long[0], new int[0], 0L, r12), new c(0, 0, 0, 0), var17);
        this.e.put(0, new g$b(var14, new u(this.c, new long[0], new int[0], 0, new long[0], new int[0], 0L, r12), new c(0, 0, 0, 0), var17));
        this.J.o();
        return;
    }

    public void c() {
        return;
    }

    public final n d() {
        return this;
    }

    public boolean g(o p0) {
        l0 var1 = q.b(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 7]
        }
        x var5 = x.A(var1);
        x var6 = x.z();
        this.s = var6;
        if (var1 != null && var1 != 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public int j(o p0, g0 p1) {
        if (this.t == null || this.t == 0) {
            // jump to target [offset 23]
        }
        if (this.t == 1) {
            // jump to target [offset 17]
        }
        if (this.t == 2) {
            // jump to target [offset 10]
        }
        boolean var10 = this.W(p0);
        if (var10 == null || var10 == 0) {
            // jump to target [offset -14]
        }
        return 0;
        this.V(0);
        this.U(0);
        boolean var17 = this.T(0);
        if (var17 != null && var17 != 0) {
            // jump to target [offset -30]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 20]
        }
        p1.a = this.O;
        this.O = -1L;
        g var26 = this.r.b();
        this.J.h(var26);
        this.N = 2;
        return 2;
        this.p.d();
        return -1;
    }

    public List k() {
        x var1 = this.q();
        return var1;
    }

    public x q() {
        return this.s;
    }

    public r w(r p0) {
        return p0;
    }
}
