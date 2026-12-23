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
        super(p0);
        Object var1 = new Object();
        this.u0 = var1;
        ConcurrentHashMap var2 = new ConcurrentHashMap();
        this.o0 = var2;
        return;
    }

    public final boolean l() {
        return false;
    }

    public final void m(j6 p0, boolean p1, long p2) {
        d3.j(this.q.w0);
        Class var1 = this.q.t0.getClass();
        long var2 = SystemClock.elapsedRealtime();
        this.q.w0.l(var2, r3);
        if (p0 != null) {
            if (p0.d) {
            } else {
            }
        }
        d3.l(this.q.q0);
        boolean var3 = this.q.q0.o0.a(p2, r8, false, p1);
        if (var3) {
            if (p0 != null) {
                p0.d = false;
            }
        }
        return;
    }

    public final j6 n(t1 p0) {
        k.g(p0);
        Integer var1 = Integer.valueOf(p0.q);
        Object var2 = this.o0.get(var1);
        if (var2 == null) {
            String var3 = this.p(p0.X);
            d3.k(this.q.r0);
            long var4 = this.q.r0.g0();
            j6 var5 = new j6(var4, r5, null, var3);
            Object var6 = this.o0.put(var1, var5);
        }
        if (this.r0 != null) {
            return this.r0;
        }
        return var5;
    }

    public final j6 o(boolean p0) {
        this.j();
        this.i();
        if (!p0) {
            return this.n0;
        }
        if (this.n0 != null) {
            return this.n0;
        }
        return this.s0;
    }

    public final String p(String p0) {
        if (p0 == null) {
            return "Activity";
        }
        String[] var1 = p0.split("\\.");
        if (var1.length > 0) {
        } else {
        }
        int var2 = "".length();
        Class var3 = this.q.Z.getClass();
        if (var2 > 500) {
            Class var4 = this.q.Z.getClass();
            String var5 = "".substring(0, 500);
        }
        return var5;
    }

    public final void q(t1 p0, Bundle p1) {
        boolean var1 = this.q.Z.w();
        if (!var1) {
        } else {
            if (p1 != null) {
                Bundle var2 = p1.getBundle("com.google.app_measurement.screen_service");
                if (var2 != null) {
                    String var3 = var2.getString("name");
                    String var4 = var2.getString("referrer_name");
                    long var5 = var2.getLong("id");
                    j6 var6 = new j6(var5, r4, var3, var4);
                    Integer var7 = Integer.valueOf(p0.q);
                    Object var8 = this.o0.put(var7, var6);
                }
            }
        }
        return;
    }

    public final void r(String p0, j6 p1, boolean p2) {
        if (this.Y == null) {
        } else {
            continue;
        }
        if (p1.b == null) {
            if (p0 != null) {
                String var1 = this.p(p0);
            } else {
                continue;
            }
            j6 var2 = new j6(p1.a, p1.c, r7, var1, p1.f, r10, p1.e);
        } else {
        }
        this.Z = this.Y;
        this.Y = p1;
        Class var3 = this.q.t0.getClass();
        long var4 = SystemClock.elapsedRealtime();
        d3.m(this.q.p0);
        l6 var5 = new l6(this, p1, this.Z, var4, r5, p2);
        this.q.p0.r(var5);
        return;
    }

    public final void s(j6 p0, j6 p1, long p2, boolean p3, Bundle p4) {
        this.i();
        if (p1 != null) {
            if (r14 == 0) {
                boolean var1 = Objects.equals(p1.b, p0.b);
                if (var1) {
                    boolean var2 = Objects.equals(p1.a, p0.a);
                    if (var2) { break; }
                }
            }
        }
        if (p3) {
            if (this.n0 != null) {
            }
        }
        if (0 != 0) {
            if (p4 != null) {
                Bundle var3 = new Bundle(p4);
            } else {
                Bundle var4 = new Bundle();
                continue;
            }
            j9.b0(p0, var3, true);
            if (p1 != null) {
                if (p1.a != null) {
                    var3.putString("_pn", p1.a);
                }
                if (p1.b != null) {
                    var3.putString("_pc", p1.b);
                }
                var3.putLong("_pi", p1.c, this.n0);
            }
            if (1 != 0) {
                d3.l(this.q.q0);
                this.q.q0.o0.b = p2;
                if (this.q.q0.o0 > 0) {
                    d3.k(this.q.r0);
                    this.q.r0.R(var3, (p2 - this.q.q0.o0.b), r13);
                }
            }
            boolean var5 = this.q.Z.w();
            if (!var5) {
                var3.putLong("_mst", 1L, r13);
            }
            if (1 != p0.e) {
            } else {
                continue;
            }
            Class var6 = this.q.t0.getClass();
            long var7 = System.currentTimeMillis();
            if (p0.e) {
                if (this.q.t0 == null) {
                } else {
                }
            }
            d3.l(this.q.v0);
            this.q.v0.q(p0.f, r13, var3, "auto", "_vs");
        }
        if (1 != 0) {
            this.m(this.n0, true, p2, r4);
        }
        this.n0 = p0;
        if (p0.e) {
            this.s0 = p0;
        }
        k7 var8 = this.q.o();
        var8.i();
        var8.j();
        r5 var9 = new r5(var8, p0);
        var8.w(var9);
        return;
    }
}
