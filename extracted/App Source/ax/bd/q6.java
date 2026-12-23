// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.q6 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.os.Bundle;
import ax.xc.t1;

public final class q6 extends d1 {

    public j6 Y;
    public j6 Z;
    public j6 n0;
    public final ConcurrentHashMap o0;
    public t1 p0;
    public boolean q0;
    public j6 r0;
    public j6 s0;
    public boolean t0;
    public final Object u0;

    public q6(d3 p0) {
        new d1(p0);
        new Object();
        new d1(p0).u0 = new Object();
        new ConcurrentHashMap();
        new d1(p0).o0 = new ConcurrentHashMap();
        return;
    }

    public final boolean l() {
        return 0;
    }

    public final void m(j6 p0, boolean p1, long p2) {
        d3.j(this.q.w0);
        Class var2 = this.q.t0.getClass();
        long var3 = SystemClock.elapsedRealtime();
        this.q.w0.l(var3, r3);
        if (p0 == null || p0 == 0) {
            // jump to target [offset 8]
        }
        if (p0.d == null || p0.d == 0) {
            // jump to target [offset 4]
        }
        d3.l(this.q.q0);
        boolean var12 = this.q.q0.o0.a(p2, r8, 0, p1);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 6]
        }
        if (p0 == null || p0 == 0) {
            // jump to target [offset 4]
        }
        p0.d = 0;
        return;
    }

    public final j6 n(t1 p0) {
        k.g(p0);
        Integer var2 = Integer.valueOf(p0.q);
        Object var3 = this.o0.get(var2);
        if (var3 != null && var3 != 0) {
            // jump to target [offset 31]
        }
        String var7 = this.p(p0.X);
        d3.k(this.q.r0);
        long var9 = this.q.r0.g0();
        new j6(var9, r5, 0, var7);
        Object var11 = this.o0.put(var2, new j6(var9, r5, 0, var7));
        if (this.r0 == null || this.r0 == 0) {
            // jump to target [offset 5]
        }
        return this.r0;
        return new j6(var9, r5, 0, var7);
    }

    public final j6 o(boolean p0) {
        this.j();
        this.i();
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        return this.n0;
        if (this.n0 == null || this.n0 == 0) {
            // jump to target [offset 3]
        }
        return this.n0;
        return this.s0;
    }

    public final String p(String p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 5]
        }
        return "Activity";
        String[] var5 = "Activity".split("\\.");
        if ("\\." <= 0) {
            // jump to target [offset 7]
        }
        int var9 = "".length();
        Class var10 = this.q.Z.getClass();
        if (var9 <= 500) {
            // jump to target [offset 12]
        }
        Class var14 = this.q.Z.getClass();
        String var15 = "".substring(0, 500);
        return var15;
    }

    public final void q(t1 p0, Bundle p1) {
        boolean var1 = this.q.Z.w();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        if (p1 == null || p1 == 0) {
            // jump to target [offset 44]
        }
        Bundle var8 = p1.getBundle("com.google.app_measurement.screen_service");
        if (var8 == null || var8 == 0) {
            // jump to target [offset 36]
        }
        String var12 = var8.getString("name");
        String var13 = var8.getString("referrer_name");
        long var14 = var8.getLong("id");
        new j6(var14, r4, var12, var13);
        Integer var16 = Integer.valueOf(p0.q);
        Object var17 = this.o0.put(var16, new j6(var14, r4, var12, var13));
        return;
    }

    public final void r(String p0, j6 p1, boolean p2) {
        if (this.Y != null && this.Y != 0) {
            // jump to target [offset 6]
        }
        if (p1.b != null && p1.b != 0) {
            // jump to target [offset 27]
        }
        if (p0 == null || p0 == 0) {
            // jump to target [offset 8]
        }
        String var10 = this.p(p0);
        new j6(p1.a, p1.c, r7, var10, p1.f, r10, p1.e);
        this.Z = this.Y;
        this.Y = p1;
        Class var14 = this.q.t0.getClass();
        long var15 = SystemClock.elapsedRealtime();
        d3.m(this.q.p0);
        new l6(this, p1, this.Z, var15, p1.a, p2);
        this.q.p0.r(new l6(this, p1, this.Z, var15, p1.a, p2));
        return;
    }

    public final void s(j6 p0, j6 p1, long p2, boolean p3, Bundle p4) {
        this.i();
        if (p1 == null || p1 == 0) {
            // jump to target [offset 30]
        }
        if (r14 != null && r14 != 0) {
            // jump to target [offset 22]
        }
        boolean var8 = Objects.equals(p1.b, p0.b);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 12]
        }
        boolean var12 = Objects.equals(p1.a, p0.a);
        if (var12 != null && var12 != 0) {
            // jump to target [offset 4]
        }
        if (p3 == null || p3 == 0) {
            // jump to target [offset 7]
        }
        if (this.n0 == null || this.n0 == 0) {
            // jump to target [offset 3]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 131]
        }
        if (p4 == null || p4 == 0) {
            // jump to target [offset 9]
        }
        new Bundle(p4);
        new Bundle();
        j9.b0(p0, new Bundle(p4), 1);
        if (p1 == null || p1 == 0) {
            // jump to target [offset 27]
        }
        if (p1.a == null || p1.a == 0) {
            // jump to target [offset 7]
        }
        new Bundle(p4).putString("_pn", p1.a);
        if (p1.b == null || p1.b == 0) {
            // jump to target [offset 7]
        }
        new Bundle(p4).putString("_pc", p1.b);
        new Bundle(p4).putLong("_pi", p1.c, this.n0);
        if (1 == null || 1 == 0) {
            // jump to target [offset 27]
        }
        d3.l(this.q.q0);
        this.q.q0.o0.b = p2;
        if (this.q.q0.o0 <= 0) {
            // jump to target [offset 10]
        }
        d3.k(this.q.r0);
        this.q.r0.R(new Bundle(p4), this.q.q0.o0.b, r13);
        boolean var53 = this.q.Z.w();
        if (var53 != null && var53 != 0) {
            // jump to target [offset 9]
        }
        new Bundle(p4).putLong("_mst", 1L, r13);
        if (1 == p0.e) {
            // jump to target [offset 6]
        }
        Class var61 = this.q.t0.getClass();
        long var62 = System.currentTimeMillis();
        if (p0.e == null || p0.e == 0) {
            // jump to target [offset 12]
        }
        if (this.q.t0 != null && this.q.t0 != 0) {
            // jump to target [offset 3]
        }
        d3.l(this.q.v0);
        this.q.v0.q(p0.f, r13, new Bundle(p4), "auto", "_vs");
        if (1 == null || 1 == 0) {
            // jump to target [offset 7]
        }
        this.m(this.n0, 1, p2, r4);
        this.n0 = p0;
        if (p0.e == null || p0.e == 0) {
            // jump to target [offset 4]
        }
        this.s0 = p0;
        k7 var80 = this.q.o();
        var80.i();
        var80.j();
        new r5(var80, p0);
        var80.w(new r5(var80, p0));
        return;
    }
}
