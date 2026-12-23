// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d4.d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d4;

import ax.j2.y;
import ax.k3.b0;
import ax.k3.g0;
import ax.k3.m0;
import ax.k3.n;
import ax.k3.o;
import ax.k3.p;
import ax.k3.r;
import ax.k3.z;
import ax.m2.a0;
import java.util.List;

public final class d implements n {

    public static final r v;
    private static final g$a w;
    private final int a;
    private final long b;
    private final a0 c;
    private final d0$a d;
    private final z e;
    private final b0 f;
    private final m0 g;
    private p h;
    private m0 i;
    private m0 j;
    private int k;
    private y l;
    private long m;
    private long n;
    private long o;
    private long p;
    private int q;
    private e r;
    private boolean s;
    private boolean t;
    private long u;

    static {
        Object var1 = new Object();
        d.v = var1;
        u var2 = new u(2);
        d.w = var2;
        return;
    }

    public d() {
        this(0);
        return;
    }

    public d(int p0) {
        this(p0, -9223372036854775807L);
        return;
    }

    public d(int p0, long p1) {
        super();
        if ((p0 & 2) != 0) {
        }
        this.a = (p0 | 1);
        this.b = p1;
        a0 var1 = new a0(10);
        this.c = var1;
        d0$a var2 = new d0$a();
        this.d = var2;
        z var3 = new z();
        this.e = var3;
        this.m = -9223372036854775807L;
        b0 var4 = new b0();
        this.f = var4;
        l var5 = new l();
        this.g = var5;
        this.j = var5;
        this.p = -1L;
        return;
    }

    private boolean A(e p0) {
        boolean var1 = p0.h();
        if (!var1) {
            if ((this.a & 1) != 0) {
                return true;
            }
        }
        return false;
    }

    private boolean B(o p0, boolean p1) {
        if (!(p1)) {
        }
        p0.j();
        long var1 = p0.getPosition();
        if (Long.compare(var1, 0L) == 0) {
            if ((this.a & 8) != 0) {
            }
            y var2 = this.f.a(p0, d.w);
            this.l = var2;
            if (var2 != null) {
                boolean var3 = this.e.c(var2);
            }
            long var4 = p0.e();
            if (!p1) {
                p0.k(((int) var4));
            }
        } else {
            continue;
        }
        boolean var5 = this.x(p0);
        if (var5) {
            if (0 <= 0) {
                this.w();
                b.i();
                return false;
                this.c.b0(0);
                int var6 = this.c.v();
                if (false) {
                    boolean var7 = d.r(var6, ((long) 0));
                    if (!var7) { break; }
                }
                int var8 = d0.j(var6);
                if (var8 == -1) {
                    if (0 == 131072) {
                        if (p1) {
                            return false;
                        }
                        this.w();
                        b.i();
                        return false;
                    }
                    if (p1) {
                        p0.j();
                        p0.f((((int) var4) + (0 + 1)));
                    } else {
                        p0.k(1);
                    }
                    continue;
                }
                if ((0 + 1) == 1) {
                    boolean var9 = this.d.a(var6);
                } else {
                    if ((0 + 1) == 4) {
                        if (p1) {
                            p0.k((((int) var4) + 0));
                        } else {
                            p0.j();
                        }
                        this.k = 0;
                        return true;
                    }
                }
            }
        }
        p0.f((var8 + -4));
        continue;
    }

    public static n[] e() {
        n[] var1 = d.s();
        return var1;
    }

    public static boolean f(int p0, int p1, int p2, int p3, int p4) {
        boolean var1 = d.t(p0, p1, p2, p3, p4);
        return var1;
    }

    private void h() {
        Object var1 = a.i(this.i);
        Object var2 = l0.i(this.h);
        return;
    }

    private e i(o p0) {
        e var1 = this.v(p0);
        long var2 = p0.getPosition();
        c var3 = d.u(this.l, var2);
        if (this.s) {
            e$a var4 = new e$a();
            return var4;
        }
        if ((this.a & 4) != 0) {
            if (var3 != null) {
                long var5 = var3.n();
                long var6 = var3.e();
            } else {
                if (var1 != null) {
                    long var7 = var1.n();
                    long var8 = var1.e();
                    continue;
                }
                long var9 = d.p(this.l);
                continue;
            }
            long var10 = p0.getPosition();
            b var11 = new b(var5, var10, var6);
        } else {
            if (var3 == null) {
                if (var1 == null) {
                }
            }
        }
        if (false) {
            boolean var12 = this.A(null);
            if (var12) {
                long var13 = 0.n();
                if (Long.compare(var13, -9223372036854775807L) != 0) {
                    long var14 = 0.e();
                    if (Long.compare(var14, -1L) == 0) {
                        long var15 = p0.getLength();
                        if (Long.compare(var15, -1L) == 0) { break; }
                    }
                    long var16 = 0.f();
                    if (Long.compare(var16, -1L) != 0) {
                        long var17 = 0.f();
                    } else {
                        continue;
                    }
                    long var18 = 0.e();
                    if (Long.compare(var18, -1L) != 0) {
                        long var19 = 0.e();
                    } else {
                        long var20 = p0.getLength();
                        continue;
                    }
                    long var21 = 0.n();
                    long var22 = l0.t1((var19 - var17), 8000000L, var21, RoundingMode.HALF_UP);
                    int var23 = f.n(var22);
                    a var24 = new a(var19, var17, var23, -1, false);
                } else {
                    if (false) {
                        boolean var25 = this.A(null);
                        if (!var25) { break; }
                    }
                    if ((this.a & 2) == 0) {
                        continue;
                    }
                    e var26 = this.o(p0, true);
                }
            }
        }
        long var27 = var26.n();
        this.i.c(var27);
        return var26;
    }

    private long l(long p0) {
        return (((p0 * 1000000L) / ((long) this.d.d)) + this.m);
    }

    private e n(long p0, g p1, long p2) {
        long var1 = p1.a();
        if (Long.compare(var1, -9223372036854775807L) == 0) {
            return null;
        }
        if (Long.compare(p1.c, -1L) == 0) {
            if (Long.compare(p2, -1L) == 0) { break; }
        }
        long var2 = l0.t1(((p2 - p0) - ((long) p1.a.c)), 8000000L, var1, RoundingMode.HALF_UP);
        int var3 = f.e(var2);
        long var4 = d.b(((p2 - p0) - ((long) p1.a.c)), p1.b, RoundingMode.HALF_UP);
        int var5 = f.e(var4);
        a var6 = new a(p2, (p0 + ((long) p1.a.c)), var3, var5, false);
        return var6;
        return null;
    }

    private e o(o p0, boolean p1) {
        byte[] var1 = this.c.f();
        p0.n(var1, 0, 4);
        this.c.b0(0);
        int var2 = this.c.v();
        boolean var3 = this.d.a(var2);
        long var4 = p0.getLength();
        long var5 = p0.getPosition();
        a var6 = new a(var4, var5, this.d, p1);
        return var6;
    }

    private static long p(y p0) {
        if (p0 != null) {
            int var1 = p0.e();
            if (0 < var1) {
                y$a var2 = p0.d(0);
                if ((var2 instanceof m)) {
                    boolean var3 = var2.a.equals("TLEN");
                    if (var3) {
                        Object var4 = var2.d.get(0);
                        long var5 = Long.parseLong(var4);
                        long var6 = l0.c1(var5);
                        return var6;
                    }
                }
                continue;
            }
        }
        return -9223372036854775807L;
    }

    private static int q(a0 p0, int p1) {
        int var1 = p0.j();
        if (var1 >= (p1 + 4)) {
            p0.b0(p1);
            int var2 = p0.v();
            if (var2 != 1483304551) {
                if (var2 != 1231971951) { break; }
            }
            return var2;
        }
        int var3 = p0.j();
        if (var3 >= 40) {
            p0.b0(36);
            int var4 = p0.v();
            if (var4 == 1447187017) {
                return 1447187017;
            }
        }
        return 0;
    }

    private static boolean r(int p0, long p1) {
        if (Long.compare(((long) (p0 & -128000)), (p1 & -128000L)) == 0) {
            return true;
        }
        return false;
    }

    private static n[] s() {
        d var1 = new d();
        new n[1][0] = var1;
        return new n[1];
    }

    private static boolean t(int p0, int p1, int p2, int p3, int p4) {
        if (p1 == 67) {
            if (p2 == 79) {
                if (p3 == 77) {
                    if (p4 == 77) { break; }
                    if (p0 == 2) { break; }
                }
            }
        }
        if (p1 == 77) {
            if (p2 == 76) {
                if (p3 == 76) {
                    if (p4 != 84) {
                        if (p0 != 2) { break; }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    private static c u(y p0, long p1) {
        if (p0 != null) {
            int var1 = p0.e();
            if (0 < var1) {
                y$a var2 = p0.d(0);
                if ((var2 instanceof k)) {
                    long var3 = d.p(p0);
                    c var4 = c.a(p1, var2, var3);
                    return var4;
                }
                continue;
            }
        }
        return null;
    }

    private e v(o p0) {
        a0 var1 = new a0(this.d.c);
        byte[] var2 = var1.f();
        p0.n(var2, 0, this.d.c);
        if ((this.d.a & 1) != 0) {
            if (this.d.e == 1) { break; }
        } else {
            if (this.d.e == 1) {
            }
        }
        int var3 = d.q(var1, 13);
        if (var3 != 1231971951) {
            if (var3 != 1447187017) {
                if (var3 == 1483304551) { break; }
                p0.j();
                return null;
            }
            long var4 = p0.getLength();
            long var5 = p0.getPosition();
            f var6 = f.a(var4, var5, this.d, var1);
            p0.k(this.d.c);
            return var6;
        }
        g var7 = g.b(this.d, var1);
        boolean var8 = this.e.a();
        if (!var8) {
            if (var7.d != -1) {
                if (var7.e != -1) {
                    this.e.a = var7.d;
                    this.e.b = var7.e;
                }
            }
        }
        long var9 = p0.getPosition();
        long var10 = p0.getLength();
        if (Long.compare(var10, -1L) != 0) {
            if (Long.compare(var7.c, -1L) != 0) {
                long var11 = p0.getLength();
                if (Long.compare(var11, (var7.c + var9)) != 0) {
                    StringBuilder var12 = new StringBuilder("Data size mismatch between stream (");
                    long var13 = p0.getLength();
                    var12.append(var13);
                    var12.append(") and Xing frame (");
                    var12.append((var7.c + var9));
                    var12.append("), using Xing value.");
                    String var14 = var12.toString();
                    s.f("Mp3Extractor", var14);
                }
            }
        }
        p0.k(this.d.c);
        if (var3 == 1483304551) {
            h var15 = h.a(var7, var9);
            return var15;
        }
        long var16 = p0.getLength();
        e var17 = this.n(var9, var7, var16);
        return var17;
    }

    private void w() {
        if ((this.r instanceof a)) {
            boolean var1 = this.r.h();
            if (var1) {
                if (Long.compare(this.p, -1L) != 0) {
                    long var2 = this.r.e();
                    if (Long.compare(this.p, var2) != 0) {
                        a var3 = this.r.d(this.p);
                        this.r = var3;
                        Object var4 = a.e(this.h);
                        var4.h(this.r);
                        Object var5 = a.e(this.i);
                        long var6 = this.r.n();
                        var5.c(var6);
                    }
                }
            }
        }
        return;
    }

    private boolean x(o p0) {
        if (this.r != null) {
            long var1 = this.r.e();
            if (Long.compare(var1, -1L) != 0) {
                long var2 = p0.e();
                if (Long.compare(var2, (var1 - 4L)) > 0) {
                    return true;
                }
            }
        }
        byte[] var3 = this.c.f();
        boolean var4 = p0.d(var3, 0, 4, true);
        return (var4 ^ 1);
        return true;
    }

    private int y(o p0) {
        if (this.k == 0) {
            boolean var1 = this.B(p0, false);
            return -1;
        }
        if (this.r == null) {
            e var2 = this.i(p0);
            this.r = var2;
            this.h.h(var2);
            s$b var3 = new s$b();
            s$b var4 = var3.W("audio/mpeg");
            s$b var5 = var4.y0(this.d.b);
            s$b var6 = var5.o0(4096);
            s$b var7 = var6.T(this.d.e);
            s$b var8 = var7.z0(this.d.d);
            s$b var9 = var8.d0(this.e.a);
            s$b var10 = var9.e0(this.e.b);
            if ((this.a & 8) == 0) {
            }
            s$b var11 = var10.r0(this.l);
            int var12 = this.r.m();
            if (var12 != -2147483647) {
                int var13 = this.r.m();
                s$b var14 = var11.S(var13);
            }
            s var15 = var11.P();
            this.j.a(var15);
            long var16 = p0.getPosition();
            this.o = var16;
        } else {
            if (Long.compare(this.o, 0L) != 0) {
                long var17 = p0.getPosition();
                if (Long.compare(var17, this.o) < 0) {
                    p0.k(((int) (this.o - var17)));
                }
            }
        }
        int var18 = this.z(p0);
        return var18;
    }

    private int z(o p0) {
        if (this.q == 0) {
            p0.j();
            boolean var1 = this.x(p0);
            if (var1) {
                return -1;
            }
            this.c.b0(0);
            int var2 = this.c.v();
            boolean var3 = d.r(var2, ((long) this.k));
            if (var3) {
                int var4 = d0.j(var2);
                if (var4 != -1) {
                    boolean var5 = this.d.a(var2);
                    if (Long.compare(this.m, -9223372036854775807L) == 0) {
                        long var6 = p0.getPosition();
                        long var7 = this.r.i(var6);
                        this.m = var7;
                        if (Long.compare(this.b, -9223372036854775807L) != 0) {
                            long var8 = this.r.i(0L);
                            this.m = ((this.b - var8) + this.m);
                        }
                    }
                    this.q = this.d.c;
                    long var9 = p0.getPosition();
                    this.p = (var9 + ((long) this.d.c));
                    if (!(this.r instanceof b)) { break; }
                    long var10 = this.l((this.n + ((long) this.d.g)));
                    this.r.b(var10, this.p);
                    if (!this.t) { break; }
                    boolean var11 = this.r.a(this.u);
                    if (!var11) { break; }
                    this.t = false;
                    this.j = this.i;
                }
            }
            p0.k(1);
            this.k = 0;
            return 0;
        }
        int var12 = this.j.e(p0, this.q, true);
        if (var12 == -1) {
            return -1;
        }
        this.q = (this.q - var12);
        if ((this.q - var12) > 0) {
            return 0;
        }
        long var13 = this.l(this.n);
        this.j.d(var13, 1, this.d.c, 0, null);
        this.n = (this.n + ((long) this.d.g));
        this.q = 0;
        return 0;
    }

    public void a(long p0, long p1) {
        this.k = 0;
        this.m = -9223372036854775807L;
        this.n = 0L;
        this.q = 0;
        this.u = p1;
        if ((this.r instanceof b)) {
            boolean var1 = this.r.a(p1);
            if (!var1) {
                this.t = true;
                this.j = this.g;
            }
        }
        return;
    }

    public void b(p p0) {
        this.h = p0;
        m0 var1 = p0.t(0, 1);
        this.i = var1;
        this.j = var1;
        this.h.o();
        return;
    }

    public void c() {
        return;
    }

    public final n d() {
        return this;
    }

    public boolean g(o p0) {
        boolean var1 = this.B(p0, true);
        return var1;
    }

    public int j(o p0, g0 p1) {
        this.h();
        int var1 = this.y(p0);
        if (var1 == -1) {
            if ((this.r instanceof b)) {
                long var2 = this.l(this.n);
                long var3 = this.r.n();
                if (Long.compare(var3, var2) != 0) {
                    this.r.c(var2);
                    this.h.h(this.r);
                    long var4 = this.r.n();
                    this.i.c(var4);
                }
            }
        }
        return var1;
    }

    public final List k() {
        x var1 = x.z();
        return var1;
    }

    public void m() {
        this.s = true;
        return;
    }
}
