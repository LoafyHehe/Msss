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
        new v$c();
        v$c var2 = new v$c().c("MergingMediaSource");
        v var3 = var2.a();
        p0.w = var3;
        return;
    }

    public p0(boolean p0, boolean p1, j p2, d0[] p3) {
        new h();
        new h().k = p0;
        new h().l = p1;
        new h().m = p3;
        new h().q = p2;
        List var6 = Arrays.asList(p3);
        new ArrayList(var6);
        new h().p = new ArrayList(var6);
        new h().t = -1;
        new ArrayList(var6);
        new h().n = new ArrayList(var6);
        if (0 >= p2) {
            // jump to target [offset 15]
        }
        new ArrayList();
        boolean var16 = new h().n.add(new ArrayList());
        new h().o = new i0[0];
        new h().u = new long[][0];
        new HashMap();
        new h().r = new HashMap();
        h0$e var21 = h0.a();
        h0$d var22 = var21.a();
        c0 var23 = var22.e();
        new h().s = var23;
        return;
    }

    public p0(boolean p0, boolean p1, d0[] p2) {
        new k();
        new p0(p0, p1, new k(), p2);
        return;
    }

    public p0(boolean p0, d0[] p1) {
        new p0(p0, 0, p1);
        return;
    }

    public p0(d0[] p0) {
        new p0(0, p0);
        return;
    }

    private void K() {
        new i0$b();
        if (0 >= this.t) {
            // jump to target [offset 46]
        }
        i0$b var5 = this.o[idx].f(0, new i0$b());
        long var6 = var5.o();
        if (1 >= r7) {
            // jump to target [offset 24]
        }
        i0$b var10 = this.o[idx].f(0, new i0$b());
        long var11 = var10.o();
        array[idx] = var11;
        return;
    }

    private void N() {
        new i0$b();
        if (0 >= this.t) {
            // jump to target [offset 96]
        }
        if (0 >= r9) {
            // jump to target [offset 41]
        }
        i0$b var8 = this.o[idx].f(0, new i0$b());
        long var9 = var8.k();
        if (r12 != null && r12 != 0) {
            // jump to target [offset 3]
        }
        if (this.u[idx] == null || this.u[idx] == 0) {
            // jump to target [offset 6]
        }
        if (this.u[idx] >= 0) {
            // jump to target [offset 3]
        }
        Object var19 = var9[idx].m(0);
        Long var20 = Long.valueOf(var9, r7);
        Object var21 = this.r.put(var19, var20);
        Collection var22 = this.s.get(var19);
        Iterator var23 = var22.iterator();
        boolean var24 = var23.hasNext();
        if (var24 == null || var24 == 0) {
            // jump to target [offset 14]
        }
        Object var28 = var23.next();
        var28.x(0L, r9, var9, r7);
        return;
    }

    public void A(y p0) {
        super.A(p0);
        if (0 >= this.m) {
            // jump to target [offset 16]
        }
        Integer var5 = Integer.valueOf(0);
        this.J(var5, this.m[idx]);
        return;
    }

    public void C() {
        super.C();
        Arrays.fill(this.o, 0);
        this.t = -1;
        this.v = 0;
        this.p.clear();
        boolean var6 = Collections.addAll(this.p, this.m);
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
        if (0 >= var3) {
            // jump to target [offset 40]
        }
        Object var7 = var2.get(0);
        d0$b var8 = p0$d.b(var7);
        boolean var9 = var8.equals(p1);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 21]
        }
        Object var13 = this.n.get(0);
        Object var14 = var13.get(0);
        d0$b var15 = p0$d.b(var14);
        return var15;
        return 0;
    }

    public void M(Integer p0, d0 p1, i0 p2) {
        if (this.v == null || this.v == 0) {
            // jump to target [offset 3]
        }
        if (this.t != -1) {
            // jump to target [offset 9]
        }
        int var7 = p2.i();
        this.t = var7;
        int var9 = p2.i();
        if (var9 == this.t) {
            // jump to target [offset 10]
        }
        new p0$c(0);
        this.v = new p0$c(0);
        return;
        if (this.u != null && this.u != 0) {
            // jump to target [offset 23]
        }
        array[idx] = this.o;
        array[idx] = this.t;
        Object var21 = Array.newInstance(Long.TYPE, new int[2]);
        this.u = var21;
        boolean var23 = this.p.remove(p1);
        int var24 = new p0$c(0).intValue();
        array[idx] = p2;
        boolean var26 = this.p.isEmpty();
        if (var26 == null || var26 == 0) {
            // jump to target [offset 31]
        }
        if (this.k == null || this.k == 0) {
            // jump to target [offset 5]
        }
        this.K();
        if (this.l == null || this.l == 0) {
            // jump to target [offset 13]
        }
        this.N();
        new p0$b(this.o[idx], this.r);
        this.B(new p0$b(this.o[idx], this.r));
        return;
    }

    public c0 b(d0$b p0, b p1, long p2) {
        int var1 = this.o[idx].b(p0.a);
        if (0 >= this.m) {
            // jump to target [offset 54]
        }
        Object var5 = this.o[idx].m(var1);
        d0$b var6 = p0.a(var5);
        c0 var7 = this.m[idx].b(var6, p1, this.u[idx][idx], r8);
        array[idx] = var7;
        Object var9 = this.n.get(0);
        new p0$d(var6, new c0[this.m][idx], 0);
        boolean var11 = var9.add(new p0$d(var6, new c0[this.m][idx], 0));
        new o0(this.q, this.u[idx], new c0[this.m]);
        if (this.l == null || this.l == 0) {
            // jump to target [offset 38]
        }
        Object var16 = this.r.get(p0.a);
        Object var17 = a.e(var16);
        long var18 = var17.longValue();
        new e(new o0(this.q, this.u[idx], new c0[this.m]), 0, 0L, 0, var18, r10);
        boolean var20 = this.s.put(p0.a, new e(new o0(this.q, this.u[idx], new c0[this.m]), 0, 0L, 0, var18, r10));
        return new e(new o0(this.q, this.u[idx], new c0[this.m]), 0, 0L, 0, var18, r10);
        return new o0(this.q, this.u[idx], new c0[this.m]);
    }

    public v f() {
        if (r1 <= 0) {
            // jump to target [offset 10]
        }
        v var4 = this.m[idx].f();
        return var4;
        return p0.w;
    }

    public void h() {
        if (this.v != null && this.v != 0) {
            // jump to target [offset 6]
        }
        super.h();
        return;
        throw this.v;
    }

    public void p(c0 p0) {
        if (this.l == null || this.l == 0) {
            // jump to target [offset 53]
        }
        Collection var4 = this.s.a();
        Iterator var5 = var4.iterator();
        boolean var6 = var5.hasNext();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 33]
        }
        Object var10 = var5.next();
        Object var11 = var10.getValue();
        boolean var12 = var11.equals(p0);
        if (var12 == null || var12 == 0) {
            // jump to target [offset -22]
        }
        Object var16 = var10.getKey();
        Object var17 = var10.getValue();
        boolean var18 = this.s.remove(var16, var17);
        if (0 >= this.m) {
            // jump to target [offset 58]
        }
        Object var22 = this.n.get(0);
        c0 var23 = p0.q.p(0);
        int var24 = var22.size();
        if (0 >= var24) {
            // jump to target [offset 25]
        }
        Object var28 = var22.get(0);
        c0 var29 = p0$d.a(var28);
        boolean var30 = var29.equals(var23);
        if (var30 == null || var30 == 0) {
            // jump to target [offset 6]
        }
        Object var34 = var22.remove(0);
        c0 var35 = p0.q.p(0);
        this.m[idx].p(var35);
        return;
    }

    public void q(v p0) {
        this.m[idx].q(p0);
        return;
    }
}
