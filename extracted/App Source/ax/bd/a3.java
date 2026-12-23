// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.a3 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

public final class a3 implements Runnable {

    public final Object X;
    public final Object Y;
    public final byte q;

    public a3(Object p0, Object p1, byte p2) {
        this.q = p2;
        this.X = p1;
        this.Y = p0;
        new Object();
        return;
    }

    public final void run() {
        this.Y.Y.d(this.X);
        return;
        throw this.Y.Y;
        d3.l(this.Y.e.v0);
        this.Y.e.v0.i();
        this.Y.e.v0.j();
        if (this.X == this.Y.e.v0.Z) {
            // jump to target [offset 12]
        }
        if (this.Y.e.v0.Z != null && this.Y.e.v0.Z != 0) {
            // jump to target [offset 4]
        }
        k.i("EventInterceptor already set.", 0);
        this.Y.e.v0.Z = this.X;
        return;
        this.Y.i();
        this.Y.j();
        String var18 = this.X.getString("name");
        String var19 = this.X.getString("origin");
        k.d(var18);
        k.d(var19);
        Object var22 = this.X.get("value");
        k.g(var22);
        boolean var24 = this.Y.q.a();
        if (var24 != null && var24 != 0) {
            // jump to target [offset 16]
        }
        d3.m(this.Y.q.o0);
        this.Y.q.o0.w0.a("Conditional property not set since app measurement is disabled");
        long var30 = this.X.getLong("triggered_timestamp");
        Object var31 = this.X.get("value");
        new f9(var30, r8, var31, var18, var19);
        d3.k("Conditional property not set since app measurement is disabled".r0);
        String var34 = this.X.getString(this.Y.q.o0.w0);
        String var35 = this.X.getString("triggered_event_name");
        Bundle var36 = this.X.getBundle("triggered_event_params");
        h0 var37 = "Conditional property not set since app measurement is disabled".r0.M(var35, var36, var19, 0L, r16, 1);
        d3.k("Conditional property not set since app measurement is disabled".r0);
        String var39 = this.X.getString(this.Y.q.o0.w0);
        String var40 = this.X.getString("timed_out_event_name");
        Bundle var41 = this.X.getBundle("timed_out_event_params");
        h0 var42 = "Conditional property not set since app measurement is disabled".r0.M(var40, var41, var19, 0L, r16, 1);
        String var43 = this.X.getString(this.Y.q.o0.w0);
        String var44 = this.X.getString("expired_event_name");
        Bundle var45 = this.X.getBundle("expired_event_params");
        h0 var46 = "Conditional property not set since app measurement is disabled".r0.M(var44, var45, var19, 0L, r16, 1);
        String var47 = this.X.getString(this.Y.q.o0.w0);
        long var48 = this.X.getLong("creation_timestamp");
        String var49 = this.X.getString("trigger_event_name");
        long var50 = this.X.getLong("trigger_timeout");
        long var51 = this.X.getLong("time_to_live");
        new h(var47, var19, new f9(var30, r8, var31, var18, var19), var48, r16, 0, var49, var42, var50, r21, var37, var51, r24, var46);
        k7 var53 = "Conditional property not set since app measurement is disabled".o();
        var53.B(new h(var47, var19, new f9(var30, r8, var31, var18, var19), var48, r16, 0, var49, var42, var50, r21, var37, var51, r24, var46));
        return;
        d3.m(this.Y.p0);
        this.Y.p0.i();
        Class var58 = this.Y.Z.q.getClass();
        new f4(this.Y);
        new f4(this.Y).q.J0 = new f4(this.Y).q.J0;
        new f4(this.Y).l();
        this.Y.B0 = new f4(this.Y);
        if (this.X.d != null && this.X.d != 0) {
            // jump to target [offset 7]
        }
        new l1(this.Y, this.X.c, this.X.d, this.X.d.q, new f4(this.Y).q.J0);
        new l1(this.Y, this.X.c, this.X.d, this.X.d.q, new f4(this.Y).q.J0).k();
        this.Y.C0 = new l1(this.Y, this.X.c, this.X.d, this.X.d.q, new f4(this.Y).q.J0);
        new o1(this.Y);
        new o1(this.Y).k();
        this.Y.z0 = new o1(this.Y);
        new k7(this.Y);
        new k7(this.Y).k();
        this.Y.A0 = new k7(this.Y);
        if (this.Y.r0.X != null && this.Y.r0.X != 0) {
            // jump to target [offset 2069]
        }
        this.Y.r0.i();
        new SecureRandom();
        long var80 = new SecureRandom().nextLong();
        if (new f4(this.Y).q.J0 != null && new f4(this.Y).q.J0 != 0) {
            // jump to target [offset 26]
        }
        long var84 = new SecureRandom().nextLong();
        if (new SecureRandom() != null && new SecureRandom() != 0) {
            // jump to target [offset 18]
        }
        d3.m(this.Y.r0.q.o0);
        this.Y.r0.q.o0.r0.a("Utils falling back to Random for random id");
        this.Y.r0.Z.set(var84, this.X.d.q);
        int var91 = this.Y.r0.q.L0.incrementAndGet();
        this.Y.r0.X = 1;
        if (this.Y.n0.X != null && this.Y.n0.X != 0) {
            // jump to target [offset 2006]
        }
        SharedPreferences var96 = this.Y.n0.q.q.getSharedPreferences("com.google.android.gms.measurement.prefs", 0);
        this.Y.n0.Y = var96;
        boolean var98 = var96.getBoolean("has_been_opened", 0);
        this.Y.n0.A0 = var98;
        if (var98 != null && var98 != 0) {
            // jump to target [offset 15]
        }
        SharedPreferences$Editor var103 = this.Y.n0.Y.edit();
        SharedPreferences$Editor var104 = var103.putBoolean("has_been_opened", 1);
        var103.apply();
        Object var106 = a1.d.a(0);
        long var107 = var106.longValue();
        long var108 = Math.max(0L, i4.X, var107, "Utils falling back to Random for random id");
        new i2(this.Y.n0, var108, var107);
        this.Y.n0.n0 = new i2(this.Y.n0, var108, var107);
        int var111 = this.Y.n0.q.L0.incrementAndGet();
        this.Y.n0.X = 1;
        if (this.Y.C0.X != null && this.Y.C0.X != 0) {
            // jump to target [offset 1920]
        }
        d3.m(this.Y.C0.q.o0);
        Long var117 = Long.valueOf(this.Y.C0.s0, var46);
        Long var118 = Long.valueOf(this.Y.C0.r0, this.Y.p0);
        this.Y.C0.q.o0.w0.c("sdkVersion bundled with app, dynamiteVersion", var117, var118);
        String var120 = this.Y.C0.q.q.getPackageName();
        // ... (917 additional opcodes)
    }
}
