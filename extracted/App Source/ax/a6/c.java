// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.a6.c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.a6;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.Context;
import ax.f6.p;
import ax.f6.z;
import ax.x5.q;
import ax.x5.y;
import java.util.ArrayList;

public final class c implements q {

    public static final String n0;
    public final JobScheduler X;
    public final y Y;
    public final b Z;
    public final Context q;

    static {
        String var1 = g.g("SystemJobScheduler");
        c.n0 = var1;
        return;
    }

    public c(Context p0, y p1) {
        Object var1 = p0.getSystemService("jobscheduler");
        b var2 = new b(p0);
        super();
        this.q = p0;
        this.Y = p1;
        this.X = var1;
        this.Z = var2;
        return;
    }

    public static void a(JobScheduler p0, int p1) {
        p0.cancel(p1);
        return;
        g var2 = g.e();
        Locale var3 = Locale.getDefault();
        Integer var4 = Integer.valueOf(p1);
        new Object[1][0] = var4;
        String var5 = String.format(var3, "Exception while trying to cancel job (%d)", new Object[1]);
        var2.d(c.n0, var5, var1);
        return;
    }

    public static ArrayList e(Context p0, JobScheduler p1, String p2) {
        ArrayList var1 = c.f(p0, p1);
        if (var1 == null) {
            return null;
        }
        ArrayList var2 = new ArrayList(2);
        int var3 = var1.size();
        if (0 < var3) {
            Object var4 = var1.get(0);
            p var5 = c.g(var4);
            if (var5 == null) { continue; }
            boolean var6 = p2.equals(var5.a);
            if (!var6) { continue; }
            int var7 = var4.getId();
            Integer var8 = Integer.valueOf(var7);
            boolean var9 = var2.add(var8);
            continue;
        }
        return var2;
    }

    public static ArrayList f(Context p0, JobScheduler p1) {
        List var1 = p1.getAllPendingJobs();
        g var3 = g.e();
        var3.d(c.n0, "getAllPendingJobs() is not reliable on this device.", var2);
        if (var1 == null) {
            return null;
        }
        int var4 = var1.size();
        ArrayList var5 = new ArrayList(var4);
        ComponentName var6 = new ComponentName(p0, SystemJobService.class);
        Iterator var7 = var1.iterator();
        boolean var8 = var7.hasNext();
        if (var8) {
            Object var9 = var7.next();
            ComponentName var10 = var9.getService();
            boolean var11 = var6.equals(var10);
            if (!var11) { continue; }
            boolean var12 = var5.add(var9);
            continue;
        }
        return var5;
    }

    public static p g(JobInfo p0) {
        PersistableBundle var1 = p0.getExtras();
        if (var1 != null) {
            boolean var2 = var1.containsKey("EXTRA_WORK_SPEC_ID");
            if (var2) {
                int var3 = var1.getInt("EXTRA_WORK_SPEC_GENERATION", 0);
                String var4 = var1.getString("EXTRA_WORK_SPEC_ID");
                p var5 = new p(var4, var3);
                return var5;
            }
        }
        return null;
    }

    public final boolean b() {
        return true;
    }

    public final void c(z[] p0) {
        h var1 = new h(this.Y.c);
        if (0 < p0.length) {
            this.Y.c.c();
            a0 var2 = this.Y.c.t();
            z var3 = var2.p(p0[0].a);
            if (var3 == null) {
                g var4 = g.e();
                StringBuilder var5 = new StringBuilder();
                var5.append("Skipping scheduling ");
                var5.append(p0[0].a);
                var5.append(" because it's no longer in the DB");
                String var6 = var5.toString();
                var4.h(c.n0, var6);
                this.Y.c.m();
                this.Y.c.j();
            } else {
                if (var3.b != l.q) {
                    g var8 = g.e();
                    StringBuilder var9 = new StringBuilder();
                    var9.append("Skipping scheduling ");
                    var9.append(p0[0].a);
                    var9.append(" because it is no longer enqueued");
                    String var10 = var9.toString();
                    var8.h(c.n0, var10);
                    this.Y.c.m();
                    continue;
                }
                p var11 = b.c(p0[0]);
                k var12 = this.Y.c.q();
                j var13 = var12.b(var11);
                if (var13 != null) {
                } else {
                    g var14 = new g(var1, this.Y.b.i, this.Y.b.j);
                    Object var15 = var1.a.l(var14);
                    Class var16 = var15.getClass();
                    int var17 = var15.intValue();
                }
                if (var13 == null) {
                    j var18 = new j(var11.a, var11.b, var17);
                    k var19 = this.Y.c.q();
                    var19.d(var18);
                }
                this.h(p0[0], var17);
                if (Build$VERSION.SDK_INT == 23) {
                    ArrayList var20 = c.e(this.q, this.X, p0[0].a);
                    if (var20 != null) {
                        Integer var21 = Integer.valueOf(var17);
                        int var22 = var20.indexOf(var21);
                        if (var22 >= 0) {
                            Object var23 = var20.remove(var22);
                        }
                        boolean var24 = var20.isEmpty();
                        if (!var24) {
                            Object var25 = var20.get(0);
                            int var26 = var25.intValue();
                        } else {
                            g var27 = new g(var1, this.Y.b.i, this.Y.b.j);
                            Object var28 = var1.a.l(var27);
                            Class var29 = var28.getClass();
                            int var30 = var28.intValue();
                        }
                        this.h(p0[0], var30);
                    }
                }
                this.Y.c.m();
                continue;
                continue;
            }
            this.Y.c.j();
            throw var7;
        }
        return;
    }

    public final void d(String p0) {
        ArrayList var1 = c.e(this.q, this.X, p0);
        if (var1 != null) {
            boolean var2 = var1.isEmpty();
            if (!var2) {
                int var3 = var1.size();
                if (0 < var3) {
                    Object var4 = var1.get(0);
                    int var5 = var4.intValue();
                    c.a(this.X, var5);
                    continue;
                }
                k var6 = this.Y.c.q();
                var6.e(p0);
            }
        }
        return;
    }

    public final void h(z p0, int p1) {
        JobInfo var1 = this.Z.a(p0, p1);
        g var2 = g.e();
        StringBuilder var3 = new StringBuilder("Scheduling work ID ");
        var3.append(p0.a);
        var3.append("Job ID ");
        var3.append(p1);
        String var4 = var3.toString();
        var2.a(c.n0, var4);
        int var5 = this.X.schedule(var1);
        if (var5 == 0) {
            g var6 = g.e();
            StringBuilder var7 = new StringBuilder("Unable to schedule work ID ");
            var7.append(p0.a);
            String var8 = var7.toString();
            var6.h(c.n0, var8);
            if (p0.q) {
                if (p0.r == k.q) {
                    p0.q = false;
                    StringBuilder var9 = new StringBuilder("Scheduling a non-expedited job (work ID ");
                    var9.append(p0.a);
                    var9.append(")");
                    String var10 = var9.toString();
                    g var11 = g.e();
                    var11.a(c.n0, var10);
                    this.h(p0, p1);
                    return;
                    g var14 = g.e();
                    StringBuilder var15 = new StringBuilder("Unable to schedule ");
                    var15.append(p0);
                    String var16 = var15.toString();
                    var14.d(c.n0, var16, var12);
                    ArrayList var17 = c.f(this.q, this.X);
                    if (var17 != null) {
                        int var18 = var17.size();
                    } else {
                    }
                    Locale var19 = Locale.getDefault();
                    Integer var20 = Integer.valueOf(0);
                    a0 var21 = this.Y.c.t();
                    ArrayList var22 = var21.i();
                    int var23 = var22.size();
                    Integer var24 = Integer.valueOf(var23);
                    if (Build$VERSION.SDK_INT == 23) {
                    }
                    Integer var25 = Integer.valueOf((this.Y.b.k / this.Y.b.k));
                    new Object[3][0] = var20;
                    new Object[3][1] = var24;
                    new Object[3][2] = var25;
                    String var26 = String.format(var19, "JobScheduler 100 job limit exceeded.  We count %d WorkManager jobs in JobScheduler; we have %d tracked jobs in our DB; our Configuration limit is %d.", new Object[3]);
                    g var27 = g.e();
                    var27.c(c.n0, var26);
                    IllegalStateException var28 = new IllegalStateException(var26, var13);
                    if (this.Y.b.g == null) { break; }
                    this.Y.b.g.accept(var28);
                }
            }
        }
        return;
        throw var28;
    }
}
