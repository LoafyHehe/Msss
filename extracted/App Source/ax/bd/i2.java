// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.i2 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

public final class i2 {

    public final long a;
    public final k2 b;

    public i2(k2 p0, long p1) {
        super();
        this.b = p0;
        k.d("health_monitor");
        if ("health_monitor" > 0) {
        } else {
        }
        k.a(false);
        this.a = p1;
        return;
    }

    public final void a() {
        this.b.i();
        Class var1 = this.b.q.t0.getClass();
        long var2 = System.currentTimeMillis();
        SharedPreferences var3 = this.b.m();
        SharedPreferences$Editor var4 = var3.edit();
        SharedPreferences$Editor var5 = var4.remove("health_monitor:count");
        SharedPreferences$Editor var6 = var4.remove("health_monitor:value");
        SharedPreferences$Editor var7 = var4.putLong("health_monitor:start", var2, r2);
        var4.apply();
        return;
    }
}
