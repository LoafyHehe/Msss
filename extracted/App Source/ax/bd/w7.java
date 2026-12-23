// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.w7 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

public final class w7 {

    public final x7 a;

    public w7(x7 p0) {
        super();
        this.a = p0;
        return;
    }

    public final void a() {
        this.a.i();
        d3.k(this.a.q.n0);
        Class var1 = this.a.q.t0.getClass();
        long var2 = System.currentTimeMillis();
        boolean var3 = this.a.q.n0.s(var2, r3);
        if (var3) {
            d3.k(this.a.q.n0);
            this.a.q.n0.u0.b(true);
            ActivityManager$RunningAppProcessInfo var4 = new ActivityManager$RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(var4);
            if (var4.importance == 100) {
                d3.m(this.a.q.o0);
                this.a.q.o0.w0.a("Detected application was in foreground");
                long var5 = System.currentTimeMillis();
                this.c(var5, "Detected application was in foreground");
            }
        }
        return;
    }

    public final void b(long p0) {
        this.a.i();
        this.a.m();
        d3.k(this.a.q.n0);
        boolean var1 = this.a.q.n0.s(p0, r6);
        if (var1) {
            d3.k(this.a.q.n0);
            this.a.q.n0.u0.b(true);
            l1 var2 = this.a.q.q();
            var2.n();
        }
        d3.k(this.a.q.n0);
        this.a.q.n0.y0.b(p0, r6);
        boolean var3 = this.a.q.n0.u0.a();
        if (var3) {
            this.c(p0, r6);
        }
        return;
    }

    public final void c(long p0) {
        this.a.i();
        boolean var1 = this.a.q.a();
        if (!var1) {
        } else {
            d3.k(this.a.q.n0);
            this.a.q.n0.y0.b(p0, r11);
            Class var2 = this.a.q.t0.getClass();
            long var3 = SystemClock.elapsedRealtime();
            d3.m(this.a.q.o0);
            Long var4 = Long.valueOf(var3, r4);
            this.a.q.o0.w0.b(var4, "Session started, time");
            Long var5 = Long.valueOf((p0 / 1000L), r8);
            d3.l(this.a.q.v0);
            this.a.q.v0.t(p0, r2, var5, "auto", "_sid");
            d3.k(this.a.q.n0);
            this.a.q.n0.z0.b((p0 / 1000L), r8);
            this.a.q.n0.u0.b(false);
            Bundle var6 = new Bundle();
            var6.putLong("_sid", (p0 / 1000L), r8);
            d3.l(this.a.q.v0);
            this.a.q.v0.q(p0, null, var6, "auto", "_s");
            String var7 = this.a.q.n0.E0.a();
            boolean var8 = TextUtils.isEmpty(var7);
            if (!var8) {
                Bundle var9 = new Bundle();
                var9.putString("_ffr", var7);
                d3.l(this.a.q.v0);
                this.a.q.v0.q(p0, "_ffr", var9, "auto", "_ssr");
            }
        }
        return;
    }
}
