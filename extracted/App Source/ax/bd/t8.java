// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.t8 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

public final class t8 extends y {

    public final b9 e;

    public t8(b9 p0, h4 p1) {
        this.e = p0;
        super(p1);
        return;
    }

    public final void a() {
        z2 var1 = this.e.c();
        var1.i();
        Object var2 = this.e.z0.pollFirst();
        if (var2 != null) {
            c var3 = this.e.g();
            Class var4 = var3.getClass();
            long var5 = SystemClock.elapsedRealtime();
            this.e.R0 = var5;
            w1 var6 = this.e.b();
            var6.w0.b(var2, "Sending trigger URI notification to app");
            Intent var7 = new Intent();
            Intent var8 = var7.setAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
            Intent var9 = var7.setPackage(var2);
            b9.Q(this.e.u0.q, var7);
        }
        this.e.F();
        return;
    }
}
