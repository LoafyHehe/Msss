// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.w7 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

public final class w7 {

    public final x7 a;

    public w7(x7 p0) {
        new Object();
        new Object().a = p0;
        return;
    }

    public final void a() {
        this.a.i();
        d3.k(this.a.q.n0);
        Class var3 = this.a.q.t0.getClass();
        long var4 = System.currentTimeMillis();
        boolean var5 = this.a.q.n0.s(var4, r3);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 46]
        }
        d3.k(this.a.q.n0);
        this.a.q.n0.u0.b(1);
        new ActivityManager$RunningAppProcessInfo();
        ActivityManager.getMyMemoryState(new ActivityManager$RunningAppProcessInfo());
        if (new ActivityManager$RunningAppProcessInfo().importance != 100) {
            // jump to target [offset 21]
        }
        d3.m(this.a.q.o0);
        this.a.q.o0.w0.a("Detected application was in foreground");
        long var18 = System.currentTimeMillis();
        this.c(var18, "Detected application was in foreground");
        return;
    }

    public final void b(long p0) {
        this.a.i();
        this.a.m();
        d3.k(this.a.q.n0);
        boolean var4 = this.a.q.n0.s(p0, r6);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 18]
        }
        d3.k(this.a.q.n0);
        this.a.q.n0.u0.b(1);
        l1 var10 = this.a.q.q();
        var10.n();
        d3.k(this.a.q.n0);
        this.a.q.n0.y0.b(p0, r6);
        boolean var14 = this.a.q.n0.u0.a();
        if (var14 == null || var14 == 0) {
            // jump to target [offset 5]
        }
        this.c(p0, r6);
        return;
    }

    public final void c(long p0) {
        this.a.i();
        boolean var2 = this.a.q.a();
        if (var2 != null && var2 != 0) {
            // jump to target [offset 4]
        }
        d3.k(this.a.q.n0);
        this.a.q.n0.y0.b(p0, r11);
        Class var8 = this.a.q.t0.getClass();
        long var9 = SystemClock.elapsedRealtime();
        d3.m(this.a.q.o0);
        Long var11 = Long.valueOf(var9, r4);
        this.a.q.o0.w0.b(var11, "Session started, time");
        Long var13 = Long.valueOf(r7, r8);
        d3.l(this.a.q.v0);
        this.a.q.v0.t(p0, r2, var13, "auto", "_sid");
        d3.k(this.a.q.n0);
        this.a.q.n0.z0.b(r7, r8);
        this.a.q.n0.u0.b(0);
        new Bundle();
        new Bundle().putLong("_sid", r7, r8);
        d3.l(this.a.q.v0);
        this.a.q.v0.q(p0, 0, new Bundle(), "auto", "_s");
        String var23 = this.a.q.n0.E0.a();
        boolean var24 = TextUtils.isEmpty(var23);
        if (var24 != null && var24 != 0) {
            // jump to target [offset 23]
        }
        new Bundle();
        new Bundle().putString("_ffr", var23);
        d3.l(this.a.q.v0);
        this.a.q.v0.q(p0, "_ffr", new Bundle(), "auto", "_ssr");
        return;
    }
}
