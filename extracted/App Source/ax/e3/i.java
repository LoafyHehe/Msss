// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.e3.i (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.e3;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.media3.exoplayer.h;
import ax.h4.b;
import ax.h4.j;
import ax.h4.k;
import ax.h4.l;
import ax.h4.n;
import ax.h4.o;
import ax.j2.s;
import ax.l2.b;
import ax.p2.g;
import ax.s2.p;

public final class i extends h implements Handler$Callback {

    private final b B0;
    private final g C0;
    private a D0;
    private final g E0;
    private boolean F0;
    private int G0;
    private k H0;
    private n I0;
    private o J0;
    private o K0;
    private int L0;
    private final Handler M0;
    private final h N0;
    private final p O0;
    private boolean P0;
    private boolean Q0;
    private s R0;
    private long S0;
    private long T0;
    private boolean U0;

    public i(h p0, Looper p1) {
        new i(p0, p1, g.a);
        return;
    }

    public i(h p0, Looper p1, g p2) {
        new h(3);
        Object var2 = a.e(p0);
        new h(3).N0 = var2;
        if (p1 != null && p1 != 0) {
            // jump to target [offset 4]
        }
        Handler var7 = l0.z(p1, new h(3));
        new h(3).M0 = var7;
        new h(3).E0 = p2;
        new b();
        new h(3).B0 = new b();
        new g(1);
        new h(3).C0 = new g(1);
        new p();
        new h(3).O0 = new p();
        new h(3).T0 = -9223372036854775807L;
        new h(3).S0 = -9223372036854775807L;
        new h(3).U0 = 0;
        return;
    }

    private void h0() {
        if (this.U0 != null && this.U0 != 0) {
            // jump to target [offset 41]
        }
        boolean var4 = Objects.equals(this.R0.o, "application/cea-608");
        if (var4 != null && var4 != 0) {
            // jump to target [offset 29]
        }
        boolean var8 = Objects.equals(this.R0.o, "application/x-mp4-cea-608");
        if (var8 != null && var8 != 0) {
            // jump to target [offset 17]
        }
        boolean var12 = Objects.equals(this.R0.o, "application/cea-708");
        if (var12 == null || var12 == 0) {
            // jump to target [offset 3]
        }
        new StringBuilder("Legacy decoding is disabled, can't handle ");
        StringBuilder var17 = new StringBuilder("Legacy decoding is disabled, can't handle ").append(this.R0.o);
        StringBuilder var18 = new StringBuilder("Legacy decoding is disabled, can't handle ").append(" samples (expected application/x-media3-cues).");
        String var19 = new StringBuilder("Legacy decoding is disabled, can't handle ").toString();
        a.h(1, var19);
        return;
    }

    private void i0() {
        x var1 = x.z();
        long var2 = this.l0(this.S0, r3);
        new b(var1, var2, r3);
        this.y0(new b(var1, var2, r3));
        return;
    }

    private long j0(long p0) {
        int var1 = this.J0.c(p0, r3);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 34]
        }
        int var5 = this.J0.h();
        if (var5 != null && var5 != 0) {
            // jump to target [offset 3]
        }
        if (var1 != -1) {
            // jump to target [offset 13]
        }
        int var12 = this.J0.h();
        long var13 = this.J0.f(var12);
        return var13;
        long var15 = this.J0.f(var13);
        return var15;
        return this.J0.X;
    }

    private long k0() {
        if (this.L0 != -1) {
            // jump to target [offset 3]
        }
        return 9223372036854775807L;
        Object var5 = a.e(this.J0);
        int var6 = this.J0.h();
        if (this.L0 < var6) {
            // jump to target [offset 3]
        }
        return 9223372036854775807L;
        long var11 = this.J0.f(this.L0);
        return var11;
    }

    private long l0(long p0) {
        if (r2 == null || r2 == 0) {
            // jump to target [offset 4]
        }
        a.g(0);
        long var5 = this.Q();
        return p0;
    }

    private void m0(l p0) {
        new StringBuilder("Subtitle decoding failed. streamFormat=");
        StringBuilder var2 = new StringBuilder("Subtitle decoding failed. streamFormat=").append(this.R0);
        String var3 = new StringBuilder("Subtitle decoding failed. streamFormat=").toString();
        s.d("TextRenderer", var3, p0);
        this.i0();
        this.w0();
        return;
    }

    private static boolean n0(j p0, long p1) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 23]
        }
        int var4 = p0.h();
        if (var4 <= 0) {
            // jump to target [offset 17]
        }
        int var8 = p0.h();
        long var9 = p0.f(var8);
        if (p0 <= 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    private void o0() {
        this.F0 = 1;
        Object var2 = a.e(this.R0);
        k var3 = this.E0.b(var2);
        this.H0 = var3;
        long var5 = this.N();
        var3.b(var5, r2);
        return;
    }

    private void p0(b p0) {
        this.N0.u(p0.a);
        this.N0.B(p0);
        return;
    }

    private static boolean q0(s p0) {
        boolean var1 = Objects.equals(p0.o, "application/x-media3-cues");
        return var1;
    }

    private boolean r0(long p0) {
        if (this.P0 == null || this.P0 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        int var5 = this.e0(this.O0, this.C0, 0);
        if (var5 == -4) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var10 = this.C0.n();
        if (var10 == null || var10 == 0) {
            // jump to target [offset 6]
        }
        this.P0 = 1;
        return 0;
        this.C0.v();
        Object var17 = a.e(this.C0.Z);
        byte[] var18 = var17.array();
        int var19 = var17.arrayOffset();
        int var20 = var17.limit();
        d var21 = this.B0.a(this.C0.o0, r3, var18, var19, var20);
        this.C0.j();
        boolean var23 = this.D0.c(var21, 1, r9);
        return var23;
    }

    private void s0() {
        this.I0 = 0;
        this.L0 = -1;
        if (this.J0 == null || this.J0 == 0) {
            // jump to target [offset 7]
        }
        this.J0.t();
        this.J0 = 0;
        if (this.K0 == null || this.K0 == 0) {
            // jump to target [offset 7]
        }
        this.K0.t();
        this.K0 = 0;
        return;
    }

    private void t0() {
        this.s0();
        Object var2 = a.e(this.H0);
        var2.c();
        this.H0 = 0;
        this.G0 = 0;
        return;
    }

    private void u0(long p0) {
        boolean var1 = this.r0(p0, r9);
        long var2 = this.D0.a(this.S0, r3);
        if (r6 != null && r6 != 0) {
            // jump to target [offset 10]
        }
        if (this.P0 == null || this.P0 == 0) {
            // jump to target [offset 6]
        }
        if (var1 != null && var1 != 0) {
            // jump to target [offset 4]
        }
        this.Q0 = 1;
        if (r6 == null || r6 == 0) {
            // jump to target [offset 7]
        }
        if (this.P0 > 0) {
            // jump to target [offset 3]
        }
        if (1 == null || 1 == 0) {
            // jump to target [offset 31]
        }
        x var22 = this.D0.b(p0, r9);
        long var23 = this.D0.d(p0, r9);
        long var24 = this.l0(var23, this.S0);
        new b(var22, var24, 1);
        this.y0(new b(var22, var24, 1));
        this.D0.e(var23, this.S0);
        this.S0 = p0;
        return;
    }

    private void v0(long p0) {
        this.S0 = p0;
        if (this.K0 != null && this.K0 != 0) {
            // jump to target [offset 35]
        }
        Object var5 = a.e(this.H0);
        var5.e(p0, r12);
        Object var7 = a.e(this.H0);
        Object var8 = var7.a();
        this.K0 = var8;
        this.m0(p0);
        return;
        int var12 = this.getState();
        if (var12 == 2) {
            // jump to target [offset 4]
        }
        if (this.J0 == null || this.J0 == 0) {
            // jump to target [offset 22]
        }
        long var19 = this.k0();
        if (r6 > 0) {
            // jump to target [offset 14]
        }
        this.L0 = this.L0;
        long var24 = this.k0();
        if (this.K0 == null || this.K0 == 0) {
            // jump to target [offset 61]
        }
        boolean var28 = this.K0.n();
        if (var28 == null || var28 == 0) {
            // jump to target [offset 31]
        }
        if (0 != null && 0 != 0) {
            // jump to target [offset 53]
        }
        long var35 = this.k0();
        if (this.K0 != null && this.K0 != 0) {
            // jump to target [offset 40]
        }
        if (this.G0 != 2) {
            // jump to target [offset 6]
        }
        this.w0();
        this.s0();
        this.Q0 = 1;
        if (9223372036854775807L > 0) {
            // jump to target [offset 20]
        }
        if (this.J0 == null || this.J0 == 0) {
            // jump to target [offset 5]
        }
        this.J0.t();
        int var52 = this.G0.c(p0, r12);
        this.L0 = var52;
        this.J0 = this.G0;
        this.K0 = 0;
        if (1 == null || 1 == 0) {
            // jump to target [offset 29]
        }
        Object var59 = a.e(this.J0);
        long var60 = this.j0(p0, r12);
        long var61 = this.l0(var60, r7);
        List var62 = this.J0.g(p0, r12);
        new b(var62, var61, r7);
        this.y0(new b(var62, var61, r7));
        if (this.G0 != 2) {
            // jump to target [offset 4]
        }
        if (this.P0 != null && this.P0 != 0) {
            // jump to target [offset 116]
        }
        if (this.I0 != null && this.I0 != 0) {
            // jump to target [offset 24]
        }
        Object var74 = a.e(this.H0);
        Object var75 = var74.f();
        if (var75 != null && var75 != 0) {
            // jump to target [offset 3]
        }
        this.I0 = var75;
        if (this.G0 != 1) {
            // jump to target [offset 22]
        }
        var75.s(4);
        Object var84 = a.e(this.H0);
        var84.g(var75);
        this.I0 = 0;
        this.G0 = 2;
        return;
        int var89 = this.e0(this.O0, var75, 0);
        if (var89 != -4) {
            // jump to target [offset 54]
        }
        boolean var93 = var75.n();
        if (var93 == null || var93 == 0) {
            // jump to target [offset 8]
        }
        this.P0 = 1;
        this.F0 = 0;
        if (this.O0.b != null && this.O0.b != 0) {
            // jump to target [offset 3]
        }
        var75.s0 = this.O0.b.t;
        var75.v();
        boolean var104 = var75.p();
        this.F0 = this.F0;
        if (this.F0 != null && this.F0 != 0) {
            // jump to target [offset -99]
        }
        Object var109 = a.e(this.H0);
        var109.g(var75);
        this.I0 = 0;
        if (var109 != -3) {
            // jump to target [offset -116]
        }
        return;
        this.m0(-3);
        return;
    }

    private void w0() {
        this.t0();
        this.o0();
        return;
    }

    private void y0(b p0) {
        if (this.M0 == null || this.M0 == 0) {
            // jump to target [offset 11]
        }
        Message var4 = this.M0.obtainMessage(1, p0);
        var4.sendToTarget();
        return;
        this.p0(var4);
        return;
    }

    public void T() {
        this.R0 = 0;
        this.T0 = -9223372036854775807L;
        this.i0();
        this.S0 = -9223372036854775807L;
        if (this.H0 == null || this.H0 == 0) {
            // jump to target [offset 5]
        }
        this.t0();
        return;
    }

    public void W(long p0, boolean p1) {
        this.S0 = p0;
        if (this.D0 == null || this.D0 == 0) {
            // jump to target [offset 5]
        }
        this.D0.clear();
        this.i0();
        this.P0 = 0;
        this.Q0 = 0;
        this.T0 = -9223372036854775807L;
        if (this.R0 == null || this.R0 == 0) {
            // jump to target [offset 37]
        }
        boolean var13 = i.q0(this.R0);
        if (var13 != null && var13 != 0) {
            // jump to target [offset 31]
        }
        if (this.G0 == null || this.G0 == 0) {
            // jump to target [offset 6]
        }
        this.w0();
        return;
        this.s0();
        Object var23 = a.e(this.H0);
        var23.flush();
        long var25 = this.N();
        var23.b(var25, p1);
        return;
    }

    public int a(s p0) {
        boolean var1 = i.q0(p0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 30]
        }
        boolean var5 = this.E0.a(p0);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 3]
        }
        boolean var9 = z.r(p0.o);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 8]
        }
        int var13 = c.k(1, 0, 0, 0);
        return var13;
        int var15 = c.k(0, 0, 0, 0);
        return var15;
        if (var15.P != null && var15.P != 0) {
            // jump to target [offset 4]
        }
        int var20 = c.k(2, 0, 0, 0);
        return var20;
    }

    public boolean b() {
        return this.Q0;
    }

    public void c0(s[] p0, long p1, long p2, d0$b p3) {
        this.R0 = p0[idx];
        boolean var2 = i.q0(p0[idx]);
        if (var2 != null && var2 != 0) {
            // jump to target [offset 16]
        }
        this.h0();
        if (this.H0 == null || this.H0 == 0) {
            // jump to target [offset 5]
        }
        this.G0 = 1;
        return;
        this.o0();
        return;
        if (this.R0.M != 1) {
            // jump to target [offset 8]
        }
        new e();
        new f();
        this.D0 = new f();
        return;
    }

    public void f(long p0, long p1) {
        boolean var1 = this.F();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 23]
        }
        if (r2 == null || r2 == 0) {
            // jump to target [offset 12]
        }
        if (-9223372036854775807L < 0) {
            // jump to target [offset 8]
        }
        this.s0();
        this.Q0 = 1;
        if (this.Q0 == null || this.Q0 == 0) {
            // jump to target [offset 3]
        }
        return;
        Object var17 = a.e(this.R0);
        boolean var18 = i.q0(var17);
        if (var18 == null || var18 == 0) {
            // jump to target [offset 11]
        }
        Object var22 = a.e(this.D0);
        this.u0(p0, r5);
        return;
        this.h0();
        this.v0(p0, r5);
        return;
    }

    public String getName() {
        return "TextRenderer";
    }

    public boolean handleMessage(Message p0) {
        if (p0.what != 1) {
            // jump to target [offset 10]
        }
        this.p0(p0.obj);
        return 1;
        u.k();
        return 0;
    }

    public boolean isReady() {
        if (this.R0 != null && this.R0 != 0) {
            // jump to target [offset 3]
        }
        return 1;
        Object var5 = a.e(this.R0);
        boolean var6 = i.q0(var5);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 28]
        }
        Object var10 = a.e(this.D0);
        long var11 = var10.a(this.S0, r4);
        if (var10 == null || var10 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        this.B();
        return 1;
        return 0;
        if (this.Q0 != null && this.Q0 != 0) {
            // jump to target [offset 31]
        }
        if (this.P0 == null || this.P0 == 0) {
            // jump to target [offset 26]
        }
        boolean var25 = i.n0(this.J0, this.S0, r4);
        if (var25 != null && var25 != 0) {
            // jump to target [offset 16]
        }
        boolean var29 = i.n0(this.K0, this.S0, r4);
        if (var29 != null && var29 != 0) {
            // jump to target [offset 6]
        }
        if (this.I0 != null && this.I0 != 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public void x0(long p0) {
        boolean var1 = this.F();
        a.g(var1);
        this.T0 = p0;
        return;
    }
}
