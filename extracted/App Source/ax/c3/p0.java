// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c3.p0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c3;

import ax.g3.b;
import ax.j2.i0;
import ax.j2.v;
import ax.nf.g0;
import ax.o2.y;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public final class p0 extends h {

    private static final v w;
    private final boolean k;
    private final boolean l;
    private final d0[] m;
    private final List n;
    private final i0[] o;
    private final ArrayList p;
    private final j q;
    private final Map r;
    private final g0 s;
    private int t;
    private long[][] u;
    private p0$c v;

    static {
        v$c var1 = new v$c();
        v$c var2 = var1.c("MergingMediaSource");
        v var3 = var2.a();
        p0.w = var3;
        return;
    }

    public p0(boolean p0, boolean p1, j p2, d0[] p3) {
        super();
        this.k = p0;
        this.l = p1;
        this.m = p3;
        this.q = p2;
        List var1 = Arrays.asList(p3);
        ArrayList var2 = new ArrayList(var1);
        this.p = var2;
        this.t = -1;
        ArrayList var3 = new ArrayList(p3.length);
        this.n = var3;
        if (0 < p3.length) {
            ArrayList var4 = new ArrayList();
            boolean var5 = this.n.add(var4);
            continue;
        }
        this.o = new i0[p3.length];
        this.u = new long[][0];
        HashMap var6 = new HashMap();
        this.r = var6;
        h0$e var7 = h0.a();
        h0$d var8 = var7.a();
        c0 var9 = var8.e();
        this.s = var9;
        return;
    }

    public p0(boolean p0, boolean p1, d0[] p2) {
        k var1 = new k();
        this(p0, p1, var1, p2);
        return;
    }

    public p0(boolean p0, d0[] p1) {
        this(p0, false, p1);
        return;
    }

    public p0(d0[] p0) {
        this(false, p0);
        return;
    }

    private void K() {
        i0$b var1 = new i0$b();
        if (0 < this.t) {
            i0$b var2 = this.o[0].f(0, var1);
            long var3 = var2.o();
            if (1 < this.o.length) {
                i0$b var4 = this.o[1].f(0, var1);
                long var5 = var4.o();
                this.u[0][1] = ((-var3) - (-var5));
                continue;
            }
            continue;
        }
        return;
    }

    private void N() {
        i0$b var1 = new i0$b();
        if (0 < this.t) {
            if (0 < this.o.length) {
                i0$b var2 = this.o[0].f(0, var1);
                long var3 = var2.k();
                if (Long.compare(var3, -9223372036854775807L) != 0) {
                    if (Long.compare(-9223372036854775808L, -9223372036854775808L) != 0) {
                        if (Long.compare((var3 + this.u[0][0]), -9223372036854775808L) >= 0) { break; }
                    }
                }
                continue;
            }
            Object var4 = this.o[0].m(0);
            Long var5 = Long.valueOf(-9223372036854775808L);
            Object var6 = this.r.put(var4, var5);
            Collection var7 = this.s.get(var4);
            Iterator var8 = var7.iterator();
            boolean var9 = var8.hasNext();
            if (var9) {
                Object var10 = var8.next();
                var10.x(0L, -9223372036854775808L);
                continue;
            }
            continue;
        }
        return;
    }

    public void A(y p0) {
        super.A(p0);
        if (0 < this.m.length) {
            Integer var1 = Integer.valueOf(0);
            this.J(var1, this.m[0]);
            continue;
        }
        return;
    }

    public void C() {
        super.C();
        Arrays.fill(this.o, null);
        this.t = -1;
        this.v = null;
        this.p.clear();
        boolean var1 = Collections.addAll(this.p, this.m);
        return;
    }

    public d0$b E(Object p0, d0$b p1) {
        d0$b var1 = this.L(p0, p1);
        return var1;
    }

    public void I(Object p0, d0 p1, i0 p2) {
        this.M(p0, p1, p2);
        return;
    }

    public d0$b L(Integer p0, d0$b p1) {
        int var1 = p0.intValue();
        Object var2 = this.n.get(var1);
        int var3 = var2.size();
        if (0 < var3) {
            Object var4 = var2.get(0);
            d0$b var5 = p0$d.b(var4);
            boolean var6 = var5.equals(p1);
            if (var6) {
                Object var7 = this.n.get(0);
                Object var8 = var7.get(0);
                d0$b var9 = p0$d.b(var8);
                return var9;
            }
            continue;
        }
        return null;
    }

    public void M(Integer p0, d0 p1, i0 p2) {
        if (this.v == null) {
            if (this.t == -1) {
                int var1 = p2.i();
                this.t = var1;
            } else {
                int var2 = p2.i();
                if (var2 != this.t) {
                    p0$c var3 = new p0$c(0);
                    this.v = var3;
                    return;
                }
            }
            if (this.u.length == 0) {
                new int[2][1] = this.o.length;
                new int[2][0] = this.t;
                Object var4 = Array.newInstance(Long.TYPE, new int[2]);
                this.u = var4;
            }
            boolean var5 = this.p.remove(p1);
            int var6 = p0.intValue();
            this.o[var6] = p2;
            boolean var7 = this.p.isEmpty();
            if (var7) {
                if (this.k) {
                    this.K();
                }
                if (this.l) {
                    this.N();
                    p0$b var8 = new p0$b(this.o[0], this.r);
                }
                this.B(var8);
            }
        }
        return;
    }

    public c0 b(d0$b p0, b p1, long p2) {
        int var1 = this.o[0].b(p0.a);
        if (0 < this.m.length) {
            Object var2 = this.o[0].m(var1);
            d0$b var3 = p0.a(var2);
            c0 var4 = this.m[0].b(var3, p1, (p2 - this.u[var1][0]));
            new c0[this.m.length][0] = var4;
            Object var5 = this.n.get(0);
            p0$d var6 = new p0$d(var3, new c0[this.m.length][0], null);
            boolean var7 = var5.add(var6);
            continue;
        }
        o0 var8 = new o0(this.q, this.u[var1], new c0[this.m.length]);
        if (this.l) {
            Object var9 = this.r.get(p0.a);
            Object var10 = a.e(var9);
            long var11 = var10.longValue();
            e var12 = new e(var8, false, 0L, var11);
            boolean var13 = this.s.put(p0.a, var12);
            return var12;
        }
        return var8;
    }

    public v f() {
        if (this.m.length > 0) {
            v var1 = this.m[0].f();
            return var1;
        }
        return p0.w;
    }

    public void h() {
        if (this.v == null) {
            super.h();
            return;
        }
        throw this.v;
    }

    public void p(c0 p0) {
        if (this.l) {
            Collection var1 = this.s.a();
            Iterator var2 = var1.iterator();
            boolean var3 = var2.hasNext();
            if (var3) {
                Object var4 = var2.next();
                Object var5 = var4.getValue();
                boolean var6 = var5.equals(p0);
                if (!var6) { continue; }
                Object var7 = var4.getKey();
                Object var8 = var4.getValue();
                boolean var9 = this.s.remove(var7, var8);
            }
        }
        if (0 < this.m.length) {
            Object var10 = this.n.get(0);
            c0 var11 = p0.q.p(0);
            int var12 = var10.size();
            if (0 < var12) {
                Object var13 = var10.get(0);
                c0 var14 = p0$d.a(var13);
                boolean var15 = var14.equals(var11);
                if (var15) {
                    Object var16 = var10.remove(0);
                } else {
                    continue;
                }
            }
            c0 var17 = p0.q.p(0);
            this.m[0].p(var17);
            continue;
        }
        return;
    }

    public void q(v p0) {
        this.m[0].q(p0);
        return;
    }
}
