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
        super();
        Context var1 = p0.getApplicationContext();
        ComponentName var2 = new ComponentName(var1, SystemJobService.class);
        this.a = var2;
        return;
    }

    public final JobInfo a(z p0, int p1) {
        PersistableBundle var1 = new PersistableBundle();
        var1.putString("EXTRA_WORK_SPEC_ID", p0.a);
        var1.putInt("EXTRA_WORK_SPEC_GENERATION", p0.t);
        boolean var2 = p0.c();
        var1.putBoolean("EXTRA_IS_PERIODIC", var2);
        JobInfo$Builder var3 = new JobInfo$Builder(p1, this.a);
        JobInfo$Builder var4 = var3.setRequiresCharging(p0.j.b);
        JobInfo$Builder var5 = var4.setRequiresDeviceIdle(p0.j.c);
        JobInfo$Builder var6 = var5.setExtras(var1);
        if (Build$VERSION.SDK_INT >= 30) {
            if (p0.j.a == h.o0) {
                NetworkRequest$Builder var7 = new NetworkRequest$Builder();
                NetworkRequest$Builder var8 = var7.addCapability(25);
                NetworkRequest var9 = var8.build();
                JobInfo$Builder var10 = var6.setRequiredNetwork(var9);
            } else {
                int var11 = p0.j.a.ordinal();
                if (var11 != 0) {
                    if (var11 != 1) {
                        if (var11 == 2) { break; }
                        if (var11 != 3) {
                            if (var11 != 4) {
                            } else {
                                if (Build$VERSION.SDK_INT < 26) { break; }
                                if (Build$VERSION.SDK_INT < 24) { break; }
                            }
                        }
                        g var12 = g.e();
                        StringBuilder var13 = new StringBuilder("API version too low. Cannot convert network type value ");
                        var13.append(p0.j.a);
                        String var14 = var13.toString();
                        var12.a(b.b, var14);
                    }
                } else {
                }
                JobInfo$Builder var15 = var6.setRequiredNetworkType(0);
            }
        }
        if (!p0.j.c) {
            if (p0.l == a.X) {
            } else {
            }
            JobInfo$Builder var16 = var6.setBackoffCriteria(p0.m, r11, 1);
        }
        long var17 = p0.a();
        long var18 = System.currentTimeMillis();
        long var19 = Math.max((var17 - var18), a.X, 0L, r11);
        if (Build$VERSION.SDK_INT <= 28) {
            JobInfo$Builder var20 = var6.setMinimumLatency(var19, a.X);
        } else {
            if (28 > 0) {
                JobInfo$Builder var21 = var6.setMinimumLatency(var19, a.X);
            } else {
                if (!p0.q) {
                    JobInfo$Builder var22 = var6.setImportantWhileForeground(true);
                }
            }
        }
        if (Build$VERSION.SDK_INT >= 24) {
            boolean var23 = p0.j.h.isEmpty();
            if (!var23) {
                Iterator var24 = p0.j.h.iterator();
                boolean var25 = var24.hasNext();
                if (var25) {
                    Object var26 = var24.next();
                    JobInfo$TriggerContentUri var27 = new JobInfo$TriggerContentUri(var26.a, var26.b);
                    JobInfo$Builder var28 = var6.addTriggerContentUri(var27);
                    continue;
                }
                JobInfo$Builder var29 = var6.setTriggerContentUpdateDelay(p0.j.f, var25);
                JobInfo$Builder var30 = var6.setTriggerContentMaxDelay(p0.j.g, var25);
            }
        }
        JobInfo$Builder var31 = var6.setPersisted(false);
        if (Build$VERSION.SDK_INT >= 26) {
            JobInfo$Builder var32 = var6.setRequiresBatteryNotLow(p0.j.d);
            JobInfo$Builder var33 = var6.setRequiresStorageNotLow(p0.j.e);
        }
        if (p0.k > 0) {
        } else {
        }
        if (p0.j.d > 0) {
        }
        if (Build$VERSION.SDK_INT >= 31) {
            if (p0.q) {
                if (0 == 0) {
                    if (1 == 0) {
                        JobInfo$Builder var34 = var6.setExpedited(true);
                    }
                }
            }
        }
        JobInfo var35 = var6.build();
        return var35;
    }
}
