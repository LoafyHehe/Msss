// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.f8 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.app.AlarmManager;
import android.app.PendingIntent;

public final class f8 extends n8 {

    public final AlarmManager Z;
    public e8 n0;
    public Integer o0;

    public f8(b9 p0) {
        new n8(p0);
        Object var2 = new n8(p0).q.q.getSystemService("alarm");
        new n8(p0).Z = var2;
        return;
    }

    public final void l() {
        if (this.Z == null || this.Z == 0) {
            // jump to target [offset 9]
        }
        PendingIntent var4 = this.p();
        this.Z.cancel(var4);
        if (Build$VERSION.SDK_INT < 24) {
            // jump to target [offset 5]
        }
        this.n();
        return;
    }

    public final void m() {
        this.j();
        d3.m(this.q.o0);
        this.q.o0.w0.a("Unscheduling upload");
        if (this.Z == null || this.Z == 0) {
            // jump to target [offset 9]
        }
        PendingIntent var7 = this.p();
        this.Z.cancel(var7);
        if (this.n0 != null && this.n0 != 0) {
            // jump to target [offset 13]
        }
        new e8(this, this.X.u0);
        this.n0 = new e8(this, this.X.u0);
        new e8(this, this.X.u0).c();
        if (Build$VERSION.SDK_INT < 24) {
            // jump to target [offset 5]
        }
        this.n();
        return;
    }

    public final void n() {
        Object var1 = this.q.q.getSystemService("jobscheduler");
        if (var1 == null || var1 == 0) {
            // jump to target [offset 9]
        }
        int var5 = this.o();
        var1.cancel(var5);
        return;
    }

    public final int o() {
        if (this.o0 != null && this.o0 != 0) {
            // jump to target [offset 32]
        }
        String var4 = this.q.q.getPackageName();
        String var5 = String.valueOf(var4);
        String var6 = "measurement".concat(var5);
        int var7 = var6.hashCode();
        Integer var8 = Integer.valueOf(var7);
        this.o0 = var8;
        int var10 = var8.intValue();
        return var10;
    }

    public final PendingIntent p() {
        new Intent();
        Intent var2 = new Intent().setClassName(this.q.q, "com.google.android.gms.measurement.AppMeasurementReceiver");
        Intent var3 = var2.setAction("com.google.android.gms.measurement.UPLOAD");
        PendingIntent var4 = PendingIntent.getBroadcast(this.q.q, 0, var3, z0.a);
        return var4;
    }
}
