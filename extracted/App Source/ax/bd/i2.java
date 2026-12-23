// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.i2 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

public final class i2 {

    public final long a;
    public final k2 b;

    public i2(k2 p0, long p1) {
        new Object();
        new Object().b = p0;
        k.d("health_monitor");
        if ("health_monitor" <= 0) {
            // jump to target [offset 4]
        }
        k.a(0);
        new Object().a = p1;
        return;
    }

    public final void a() {
        this.b.i();
        Class var2 = this.b.q.t0.getClass();
        long var3 = System.currentTimeMillis();
        SharedPreferences var4 = this.b.m();
        SharedPreferences$Editor var5 = var4.edit();
        SharedPreferences$Editor var6 = var5.remove("health_monitor:count");
        SharedPreferences$Editor var7 = var5.remove("health_monitor:value");
        SharedPreferences$Editor var8 = var5.putLong("health_monitor:start", var3, r2);
        var5.apply();
        return;
    }
}
