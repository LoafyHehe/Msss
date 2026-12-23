// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.t8 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

public final class t8 extends y {

    public final b9 e;

    public t8(b9 p0, h4 p1) {
        this.e = p0;
        new y(p1);
        return;
    }

    public final void a() {
        z2 var1 = this.e.c();
        var1.i();
        Object var3 = this.e.z0.pollFirst();
        if (var3 == null || var3 == 0) {
            // jump to target [offset 46]
        }
        c var7 = this.e.g();
        Class var8 = var7.getClass();
        long var9 = SystemClock.elapsedRealtime();
        this.e.R0 = var9;
        w1 var11 = this.e.b();
        var11.w0.b(var3, "Sending trigger URI notification to app");
        new Intent();
        Intent var14 = new Intent().setAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
        Intent var15 = new Intent().setPackage(var3);
        b9.Q(this.e.u0.q, new Intent());
        this.e.F();
        return;
    }
}
