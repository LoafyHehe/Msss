// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.f6.h (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.f6;

import androidx.work.impl.WorkDatabase;
import ax.wc.q0;
import ax.xc.p;
import ax.xc.u3;
import ax.xc.w;

public final class h implements f, q0 {

    public final Object X;
    public final Object Y;
    public final byte q;

    public h() {
        this.q = 3;
        new Object();
        new HashMap();
        new Object().X = new HashMap();
        new w();
        new Object().Y = new w();
        new w();
        boolean var8 = new w().a.add(j0.o0);
        boolean var9 = new w().a.add(j0.p0);
        boolean var10 = new w().a.add(j0.q0);
        boolean var11 = new w().a.add(j0.r0);
        boolean var12 = new w().a.add(j0.s0);
        boolean var13 = new w().a.add(j0.t0);
        boolean var14 = new w().a.add(j0.u0);
        new Object().d(new w());
        new w();
        boolean var17 = new w().a.add(j0.F0);
        boolean var18 = new w().a.add(j0.S0);
        boolean var19 = new w().a.add(j0.T0);
        boolean var20 = new w().a.add(j0.U0);
        boolean var21 = new w().a.add(j0.V0);
        boolean var22 = new w().a.add(j0.X0);
        boolean var23 = new w().a.add(j0.Y0);
        boolean var24 = new w().a.add(j0.d1);
        new Object().d(new w());
        new w();
        boolean var27 = new w().a.add(j0.Z);
        boolean var28 = new w().a.add(j0.v0);
        boolean var29 = new w().a.add(j0.w0);
        boolean var30 = new w().a.add(j0.x0);
        boolean var31 = new w().a.add(j0.C0);
        boolean var32 = new w().a.add(j0.z0);
        boolean var33 = new w().a.add(j0.D0);
        boolean var34 = new w().a.add(j0.H0);
        boolean var35 = new w().a.add(j0.W0);
        boolean var36 = new w().a.add(j0.i1);
        boolean var37 = new w().a.add(j0.l1);
        boolean var38 = new w().a.add(j0.o1);
        boolean var39 = new w().a.add(j0.p1);
        new Object().d(new w());
        new w();
        boolean var42 = new w().a.add(j0.Y);
        boolean var43 = new w().a.add(j0.c1);
        boolean var44 = new w().a.add(j0.f1);
        new Object().d(new w());
        new w();
        boolean var47 = new w().a.add(j0.I0);
        boolean var48 = new w().a.add(j0.J0);
        boolean var49 = new w().a.add(j0.K0);
        boolean var50 = new w().a.add(j0.L0);
        boolean var51 = new w().a.add(j0.M0);
        boolean var52 = new w().a.add(j0.N0);
        boolean var53 = new w().a.add(j0.O0);
        boolean var54 = new w().a.add(j0.t1);
        new Object().d(new w());
        new w();
        boolean var57 = new w().a.add(j0.X);
        boolean var58 = new w().a.add(j0.E0);
        boolean var59 = new w().a.add(j0.Z0);
        boolean var60 = new w().a.add(j0.a1);
        boolean var61 = new w().a.add(j0.b1);
        boolean var62 = new w().a.add(j0.g1);
        boolean var63 = new w().a.add(j0.h1);
        boolean var64 = new w().a.add(j0.j1);
        boolean var65 = new w().a.add(j0.k1);
        boolean var66 = new w().a.add(j0.n1);
        new Object().d(new w());
        new w();
        boolean var69 = new w().a.add(j0.n0);
        boolean var70 = new w().a.add(j0.y0);
        boolean var71 = new w().a.add(j0.A0);
        boolean var72 = new w().a.add(j0.B0);
        boolean var73 = new w().a.add(j0.G0);
        boolean var74 = new w().a.add(j0.P0);
        boolean var75 = new w().a.add(j0.Q0);
        boolean var76 = new w().a.add(j0.R0);
        boolean var77 = new w().a.add(j0.e1);
        boolean var78 = new w().a.add(j0.m1);
        boolean var79 = new w().a.add(j0.q1);
        boolean var80 = new w().a.add(j0.r1);
        boolean var81 = new w().a.add(j0.s1);
        new Object().d(new w());
        return;
    }

    public h(WorkDatabase p0) {
        this.q = 0;
        new Object();
        new Object().X = p0;
        Class var4 = p0.getClass();
        new m(p0);
        new Object().Y = new m(p0);
        return;
    }

    public h(q0 p0, q0 p1, byte p2) {
        this.q = p2;
        this.X = p0;
        this.Y = p1;
        new Object();
        return;
    }

    public Object a() {
        Object var1 = this.Y.a();
        new v0(this.X.q, var1);
        return new v0(this.X.q, var1);
        Object var4 = new v0(this.X.q, var1).a();
        j0.e(a0.a);
        u var6 = var1.b();
        new r(var4, a0.a, var6);
        return new r(var4, a0.a, var6);
    }

    public void b(e p0) {
        this.X.b();
        this.X.c();
        this.Y.e(p0);
        this.X.m();
        this.X.j();
        return;
        this.X.j();
        throw p0;
    }

    public Long c(String p0) {
        k var1 = k.c(1, "SELECT long_value FROM Preference where `key`=?");
        var1.u(1, p0);
        this.X.b();
        Cursor var4 = this.X.k(var1);
        boolean var5 = var4.moveToFirst();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 21]
        }
        boolean var9 = var4.isNull(0);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 3]
        }
        long var13 = var4.getLong(0);
        Long var14 = Long.valueOf(var13, 0);
        var4.close();
        var1.d();
        return var14;
        var4.close();
        var1.d();
        throw var13;
    }

    public void d(w p0) {
        int var1 = p0.a.size();
        if (0 >= var1) {
            // jump to target [offset 28]
        }
        Object var5 = p0.a.get(0);
        Integer var6 = Integer.valueOf(var5.q);
        String var7 = var6.toString();
        Object var8 = this.X.put(var7, p0);
        return;
    }

    public p e(u3 p0, p p1) {
        t4.k(p0);
        if ((p1 instanceof q) == null || (p1 instanceof q) == 0) {
            // jump to target [offset 34]
        }
        boolean var5 = this.X.containsKey(p1.q);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 9]
        }
        Object var9 = this.X.get(p1.q);
        p var10 = this.Y.a(p1.q, p0, p1.X);
        return var10;
        return p1.q;
    }
}
