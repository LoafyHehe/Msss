// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.a6.b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.a6;

import android.app.job.JobInfo;
import android.content.ComponentName;
import android.content.Context;
import ax.f6.z;

public final class b {

    public static final String b;
    public final ComponentName a;

    static {
        String var1 = g.g("SystemJobInfoConverter");
        b.b = var1;
        return;
    }

    public b(Context p0) {
        new Object();
        Context var2 = p0.getApplicationContext();
        new ComponentName(var2, SystemJobService.class);
        new Object().a = new ComponentName(var2, SystemJobService.class);
        return;
    }

    public final JobInfo a(z p0, int p1) {
        new PersistableBundle();
        new PersistableBundle().putString("EXTRA_WORK_SPEC_ID", p0.a);
        new PersistableBundle().putInt("EXTRA_WORK_SPEC_GENERATION", p0.t);
        boolean var4 = p0.c();
        new PersistableBundle().putBoolean("EXTRA_IS_PERIODIC", var4);
        new JobInfo$Builder(p1, this.a);
        JobInfo$Builder var7 = new JobInfo$Builder(p1, this.a).setRequiresCharging(p0.j.b);
        JobInfo$Builder var8 = var7.setRequiresDeviceIdle(p0.j.c);
        JobInfo$Builder var9 = var8.setExtras(new PersistableBundle());
        if (Build$VERSION.SDK_INT < 30) {
            // jump to target [offset 25]
        }
        if (p0.j.a != h.o0) {
            // jump to target [offset 21]
        }
        new NetworkRequest$Builder();
        NetworkRequest$Builder var17 = new NetworkRequest$Builder().addCapability(25);
        NetworkRequest var18 = var17.build();
        JobInfo$Builder var19 = var9.setRequiredNetwork(var18);
        int var20 = var18.ordinal();
        if (var20 == null || var20 == 0) {
            // jump to target [offset 45]
        }
        if (var20 == 1) {
            // jump to target [offset 41]
        }
        if (var20 == 2) {
            // jump to target [offset 41]
        }
        if (var20 == 3) {
            // jump to target [offset 9]
        }
        if (var20 == 4) {
            // jump to target [offset 3]
        }
        if (Build$VERSION.SDK_INT < 26) {
            // jump to target [offset 6]
        }
        if (Build$VERSION.SDK_INT < 24) {
            // jump to target [offset 3]
        }
        g var42 = g.e();
        new StringBuilder("API version too low. Cannot convert network type value ");
        StringBuilder var44 = new StringBuilder("API version too low. Cannot convert network type value ").append(var18);
        String var45 = new StringBuilder("API version too low. Cannot convert network type value ").toString();
        var42.a(b.b, var45);
        JobInfo$Builder var47 = var9.setRequiredNetworkType(0);
        if (p0.j.c != null && p0.j.c != 0) {
            // jump to target [offset 16]
        }
        if (p0.l != a.X) {
            // jump to target [offset 4]
        }
        JobInfo$Builder var54 = var9.setBackoffCriteria(p0.m, "API version too low. Cannot convert network type value ", 1);
        long var55 = p0.a();
        long var56 = System.currentTimeMillis();
        long var57 = Math.max(var55, a.X, 0L, "API version too low. Cannot convert network type value ");
        if (Build$VERSION.SDK_INT > 28) {
            // jump to target [offset 6]
        }
        JobInfo$Builder var61 = var9.setMinimumLatency(var57, a.X);
        if (28 <= 0) {
            // jump to target [offset 6]
        }
        JobInfo$Builder var65 = var9.setMinimumLatency(var57, a.X);
        if (p0.q != null && p0.q != 0) {
            // jump to target [offset 5]
        }
        JobInfo$Builder var69 = var9.setImportantWhileForeground(1);
        if (Build$VERSION.SDK_INT < 24) {
            // jump to target [offset 49]
        }
        boolean var73 = p0.j.h.isEmpty();
        if (var73 != null && var73 != 0) {
            // jump to target [offset 43]
        }
        Iterator var77 = p0.j.h.iterator();
        boolean var78 = var77.hasNext();
        if (var78 == null || var78 == 0) {
            // jump to target [offset 23]
        }
        Object var82 = var77.next();
        new JobInfo$TriggerContentUri(var82.a, var82.b);
        JobInfo$Builder var84 = var9.addTriggerContentUri(new JobInfo$TriggerContentUri(var82.a, var82.b));
        JobInfo$Builder var85 = var9.setTriggerContentUpdateDelay(p0.j.f, var82.a);
        JobInfo$Builder var86 = var9.setTriggerContentMaxDelay(p0.j.g, var82.a);
        JobInfo$Builder var87 = var9.setPersisted(0);
        if (Build$VERSION.SDK_INT < 26) {
            // jump to target [offset 12]
        }
        JobInfo$Builder var91 = var9.setRequiresBatteryNotLow(p0.j.d);
        JobInfo$Builder var92 = var9.setRequiresStorageNotLow(p0.j.e);
        if (p0.k <= 0) {
            // jump to target [offset 4]
        }
        if (p0.j.d <= 0) {
            // jump to target [offset 3]
        }
        if (Build$VERSION.SDK_INT < 31) {
            // jump to target [offset 13]
        }
        if (p0.q == null || p0.q == 0) {
            // jump to target [offset 9]
        }
        if (0 != null && 0 != 0) {
            // jump to target [offset 7]
        }
        if (1 != null && 1 != 0) {
            // jump to target [offset 5]
        }
        JobInfo$Builder var111 = var9.setExpedited(1);
        JobInfo var112 = var9.build();
        return var112;
    }
}
