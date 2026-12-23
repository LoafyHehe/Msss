// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.g6 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.app.job.JobScheduler;

public final class g6 extends d1 {

    public JobScheduler Y;

    public final boolean l() {
        return true;
    }

    public final void m(long p0) {
        this.j();
        this.i();
        if (this.Y != null) {
            String var1 = this.q.q.getPackageName();
            String var2 = String.valueOf(var1);
            String var3 = "measurement-client".concat(var2);
            int var4 = var3.hashCode();
            JobInfo var5 = this.Y.getPendingJob(var4);
            if (var5 == null) {
            } else {
                d3.m(this.q.o0);
                this.q.o0.w0.a("[sgtm] There's an existing pending job, skip this schedule.");
                return;
            }
        }
        int var6 = this.n();
        if (var6 == 2) {
            d3.m(this.q.o0);
            Long var7 = Long.valueOf(p0, r9);
            this.q.o0.w0.b(var7, "[sgtm] Scheduling Scion upload, millis");
            PersistableBundle var8 = new PersistableBundle();
            var8.putString("action", "com.google.android.gms.measurement.SCION_UPLOAD");
            String var9 = this.q.q.getPackageName();
            String var10 = String.valueOf(var9);
            String var11 = "measurement-client".concat(var10);
            int var12 = var11.hashCode();
            ComponentName var13 = new ComponentName(this.q.q, "com.google.android.gms.measurement.AppMeasurementJobService");
            JobInfo$Builder var14 = new JobInfo$Builder(var12, var13);
            JobInfo$Builder var15 = var14.setRequiredNetworkType(1);
            JobInfo$Builder var16 = var15.setMinimumLatency(p0, r9);
            JobInfo$Builder var17 = var16.setOverrideDeadline((p0 + p0), r9);
            JobInfo$Builder var18 = var17.setExtras(var8);
            JobInfo var19 = var18.build();
            k.g(this.Y);
            int var20 = this.Y.schedule(var19);
            d3.m(this.q.o0);
            if (var20 == 1) {
            } else {
            }
            this.q.o0.w0.b("FAILURE", "[sgtm] Scion upload job scheduled with result");
            return;
        }
        d3.m(this.q.o0);
        String var21 = c.u(var6);
        this.q.o0.w0.b(var21, "[sgtm] Not eligible for Scion upload");
        return;
    }

    public final int n() {
        this.j();
        this.i();
        if (this.Y != null) {
            Boolean var1 = this.q.Z.u("google_analytics_sgtm_upload_enabled");
            if (var1 == null) {
            } else {
                boolean var2 = var1.booleanValue();
            }
            if (var2) {
                l1 var3 = this.q.q();
                if (r5 >= 0) {
                    boolean var4 = j9.C(this.q.q, "com.google.android.gms.measurement.AppMeasurementJobService");
                    if (!var4) {
                        return 3;
                    }
                    if (Build$VERSION.SDK_INT >= 24) {
                        k7 var5 = this.q.o();
                        boolean var6 = var5.p();
                        if (!var6) {
                            return 5;
                        }
                        return 2;
                    }
                    return 4;
                }
                return 6;
            }
            return 8;
        }
        return 7;
    }
}
