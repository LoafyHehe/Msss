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
        super(p0);
        Object var1 = this.q.q.getSystemService("alarm");
        this.Z = var1;
        return;
    }

    public final void l() {
        if (this.Z != null) {
            PendingIntent var1 = this.p();
            this.Z.cancel(var1);
        }
        if (Build$VERSION.SDK_INT >= 24) {
            this.n();
        }
        return;
    }

    public final void m() {
        this.j();
        d3.m(this.q.o0);
        this.q.o0.w0.a("Unscheduling upload");
        if (this.Z != null) {
            PendingIntent var1 = this.p();
            this.Z.cancel(var1);
        }
        if (this.n0 == null) {
            e8 var2 = new e8(this, this.X.u0);
            this.n0 = var2;
        }
        var2.c();
        if (Build$VERSION.SDK_INT >= 24) {
            this.n();
        }
        return;
    }

    public final void n() {
        Object var1 = this.q.q.getSystemService("jobscheduler");
        if (var1 != null) {
            int var2 = this.o();
            var1.cancel(var2);
        }
        return;
    }

    public final int o() {
        if (this.o0 == null) {
            String var1 = this.q.q.getPackageName();
            String var2 = String.valueOf(var1);
            String var3 = "measurement".concat(var2);
            int var4 = var3.hashCode();
            Integer var5 = Integer.valueOf(var4);
            this.o0 = var5;
        }
        int var6 = var5.intValue();
        return var6;
    }

    public final PendingIntent p() {
        Intent var1 = new Intent();
        Intent var2 = var1.setClassName(this.q.q, "com.google.android.gms.measurement.AppMeasurementReceiver");
        Intent var3 = var2.setAction("com.google.android.gms.measurement.UPLOAD");
        PendingIntent var4 = PendingIntent.getBroadcast(this.q.q, 0, var3, z0.a);
        return var4;
    }
}
