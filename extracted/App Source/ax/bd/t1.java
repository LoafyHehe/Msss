// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.t1 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

public final class t1 implements Runnable {

    public final String X;
    public final Object Y;
    public final Object Z;
    public final Object n0;
    public final w1 o0;
    public final int q;

    public t1(w1 p0, int p1, String p2, Object p3, Object p4, Object p5) {
        new Object();
        new Object().q = p1;
        new Object().X = p2;
        new Object().Y = p3;
        new Object().Z = p4;
        new Object().n0 = p5;
        new Object().o0 = p0;
        return;
    }

    public final void run() {
        d3.k(this.o0.q.n0);
        if (this.o0.q.n0.X == null || this.o0.q.n0.X == 0) {
            // jump to target [offset 333]
        }
        if (this.o0.Y != null && this.o0.Y != 0) {
            // jump to target [offset 96]
        }
        if (this.o0.q.Z.n0 != null && this.o0.q.Z.n0 != 0) {
            // jump to target [offset 69]
        }
        if (this.o0.q.Z.n0 != null && this.o0.q.Z.n0 != 0) {
            // jump to target [offset 60]
        }
        ApplicationInfo var14 = this.o0.q.Z.q.q.getApplicationInfo();
        String var15 = f.a();
        if (var14 == null || var14 == 0) {
            // jump to target [offset 24]
        }
        if (var14.processName == null || var14.processName == 0) {
            // jump to target [offset 10]
        }
        boolean var22 = var14.processName.equals(var15);
        if (var22 == null || var22 == 0) {
            // jump to target [offset 4]
        }
        Boolean var26 = Boolean.valueOf(0);
        this.o0.q.Z.n0 = var26;
        if (this.o0.q.Z.n0 != null && this.o0.q.Z.n0 != 0) {
            // jump to target [offset 18]
        }
        this.o0.q.Z.n0 = Boolean.TRUE;
        d3.m(this.o0.q.Z.q.o0);
        this.o0.q.Z.q.o0.o0.a("My process not in the list of running processes");
        throw this.o0;
        boolean var35 = this.o0.q.Z.n0.booleanValue();
        if (var35 == null || var35 == 0) {
            // jump to target [offset 7]
        }
        this.o0.Y = 67;
        this.o0.Y = 99;
        if (99 >= 0) {
            // jump to target [offset 16]
        }
        this.o0.q.Z.n();
        this.o0.Z = 130000L;
        char var46 = "01VDIWEA?".charAt(this.q);
        String var47 = w1.p(1, this.X, this.Y, this.Z, this.n0);
        String var48 = String.valueOf(var46);
        int var49 = var48.length();
        String var50 = String.valueOf(this.o0.Y);
        int var51 = var50.length();
        String var52 = String.valueOf(130000L, "My process not in the list of running processes");
        int var53 = var52.length();
        int var54 = var47.length();
        new StringBuilder(var49);
        StringBuilder var56 = new StringBuilder(var49).append("2");
        StringBuilder var57 = new StringBuilder(var49).append(var46);
        StringBuilder var58 = new StringBuilder(var49).append(this.o0.Y);
        StringBuilder var59 = new StringBuilder(var49).append(130000L, "My process not in the list of running processes");
        StringBuilder var60 = new StringBuilder(var49).append(":");
        StringBuilder var61 = new StringBuilder(var49).append(var47);
        String var62 = new StringBuilder(var49).toString();
        int var63 = var62.length();
        if (var63 <= 1024) {
            // jump to target [offset 6]
        }
        String var67 = this.X.substring(0, 1024);
        if (this.o0.q.n0.n0 == null || this.o0.q.n0.n0 == 0) {
            // jump to target [offset 108]
        }
        this.o0.q.n0.n0.b.i();
        SharedPreferences var72 = this.o0.q.n0.n0.b.m();
        long var73 = var72.getLong("health_monitor:start", 0L, r8);
        if ("My process not in the list of running processes" != null && "My process not in the list of running processes" != 0) {
            // jump to target [offset 5]
        }
        this.o0.q.n0.n0.a();
        SharedPreferences var78 = this.o0.q.n0.n0.b.m();
        long var79 = var78.getLong("health_monitor:count", 0L, r8);
        if (var78 > 0) {
            // jump to target [offset 20]
        }
        SharedPreferences var83 = this.o0.q.n0.n0.b.m();
        SharedPreferences$Editor var84 = var83.edit();
        SharedPreferences$Editor var85 = var84.putString("health_monitor:value", var67);
        SharedPreferences$Editor var86 = var84.putLong("health_monitor:count", 1L, var47);
        var84.apply();
        return;
        d3.k(this.o0.q.n0.n0.b.q.r0);
        SecureRandom var90 = this.o0.q.n0.n0.b.q.r0.h0();
        long var91 = var90.nextLong();
        SharedPreferences var92 = this.o0.q.n0.n0.b.m();
        SharedPreferences$Editor var93 = var92.edit();
        if (this.o0.q.n0.n0.b >= 0) {
            // jump to target [offset 5]
        }
        SharedPreferences$Editor var97 = var93.putString("health_monitor:value", var67);
        SharedPreferences$Editor var98 = var93.putLong("health_monitor:count", var79, "My process not in the list of running processes");
        var93.apply();
        return;
        String var101 = var67.o();
        int var102 = Log.println(6, var101, "Persisted config not initialized. Not logging error/warn");
        return;
    }
}
