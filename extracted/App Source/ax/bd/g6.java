// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.g6 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.app.job.JobScheduler;

public final class g6 extends d1 {

    public JobScheduler Y;

    public final boolean l() {
        return 1;
    }

    public final void m(long p0) {
        this.j();
        this.i();
        if (this.Y == null || this.Y == 0) {
            // jump to target [offset 40]
        }
        String var6 = this.q.q.getPackageName();
        String var7 = String.valueOf(var6);
        String var8 = "measurement-client".concat(var7);
        int var9 = var8.hashCode();
        JobInfo var10 = this.Y.getPendingJob(var9);
        if (var10 != null && var10 != 0) {
            // jump to target [offset 3]
        }
        d3.m(this.q.o0);
        this.q.o0.w0.a("[sgtm] There's an existing pending job, skip this schedule.");
        return;
        int var17 = this.n();
        if (var17 != 2) {
            // jump to target [offset 113]
        }
        d3.m(this.q.o0);
        Long var22 = Long.valueOf(this.q.o0.w0, "[sgtm] There's an existing pending job, skip this schedule.");
        this.q.o0.w0.b(var22, "[sgtm] Scheduling Scion upload, millis");
        new PersistableBundle();
        new PersistableBundle().putString("action", "com.google.android.gms.measurement.SCION_UPLOAD");
        String var26 = this.q.q.getPackageName();
        String var27 = String.valueOf(var26);
        String var28 = "measurement-client".concat(var27);
        int var29 = var28.hashCode();
        new ComponentName(this.q.q, "com.google.android.gms.measurement.AppMeasurementJobService");
        new JobInfo$Builder(var29, new ComponentName(this.q.q, "com.google.android.gms.measurement.AppMeasurementJobService"));
        JobInfo$Builder var32 = new JobInfo$Builder(var29, new ComponentName(this.q.q, "com.google.android.gms.measurement.AppMeasurementJobService")).setRequiredNetworkType(1);
        JobInfo$Builder var33 = var32.setMinimumLatency(this.q.o0.w0, "[sgtm] There's an existing pending job, skip this schedule.");
        JobInfo$Builder var34 = var33.setOverrideDeadline(this.q.o0.w0, "[sgtm] There's an existing pending job, skip this schedule.");
        JobInfo$Builder var35 = var34.setExtras(new PersistableBundle());
        JobInfo var36 = var35.build();
        k.g(this.Y);
        int var38 = this.Y.schedule(var36);
        d3.m(this.q.o0);
        if (var38 != 1) {
            // jump to target [offset 5]
        }
        this.q.o0.w0.b("FAILURE", "[sgtm] Scion upload job scheduled with result");
        return;
        d3.m("[sgtm] Scion upload job scheduled with result".o0);
        String var46 = c.u(new PersistableBundle());
        "[sgtm] Scion upload job scheduled with result".o0.w0.b(var46, "[sgtm] Not eligible for Scion upload");
        return;
    }

    public final int n() {
        this.j();
        this.i();
        if (this.Y == null || this.Y == 0) {
            // jump to target [offset 72]
        }
        Boolean var6 = this.q.Z.u("google_analytics_sgtm_upload_enabled");
        if (var6 != null && var6 != 0) {
            // jump to target [offset 4]
        }
        boolean var10 = 0.booleanValue();
        if (var10 == null || var10 == 0) {
            // jump to target [offset 51]
        }
        l1 var14 = this.q.q();
        if (r5 < 0) {
            // jump to target [offset 36]
        }
        boolean var18 = j9.C(this.q.q, "com.google.android.gms.measurement.AppMeasurementJobService");
        if (var18 != null && var18 != 0) {
            // jump to target [offset 4]
        }
        return 3;
        if (Build$VERSION.SDK_INT < 24) {
            // jump to target [offset 16]
        }
        k7 var26 = 3.o();
        boolean var27 = var26.p();
        if (var27 != null && var27 != 0) {
            // jump to target [offset 4]
        }
        return 5;
        return 2;
        return 4;
        return 6;
        return 8;
        return 7;
    }
}
