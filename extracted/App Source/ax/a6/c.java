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
        g var3 = g.e();
        Locale var4 = Locale.getDefault();
        Integer var5 = Integer.valueOf(p1);
        new Object[1][0] = var5;
        String var7 = String.format(var4, "Exception while trying to cancel job (%d)", new Object[1]);
        var3.d(c.n0, var7, p0);
        return;
    }

    public static ArrayList e(Context p0, JobScheduler p1, String p2) {
        ArrayList var1 = c.f(p0, p1);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        ArrayList var6 = new ArrayList(2);
        int var7 = 0.size();
        if (0 >= var7) {
            // jump to target [offset 36]
        }
        Object var11 = 0.get(0);
        p var12 = c.g(var11);
        if (var12 == null || var12 == 0) {
            // jump to target [offset -14]
        }
        boolean var16 = p2.equals(var12.a);
        if (var16 == null || var16 == 0) {
            // jump to target [offset -22]
        }
        int var20 = var11.getId();
        Integer var21 = Integer.valueOf(var20);
        boolean var22 = var6.add(var21);
        return var6;
    }

    public static ArrayList f(Context p0, JobScheduler p1) {
        List var1 = p1.getAllPendingJobs();
        g var2 = g.e();
        var2.d(c.n0, "getAllPendingJobs() is not reliable on this device.", var1);
        if (0 != null && 0 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        int var8 = 0.size();
        ArrayList var9 = new ArrayList(var8);
        ComponentName var10 = new ComponentName(p0, SystemJobService.class);
        Iterator var11 = 0.iterator();
        boolean var12 = var11.hasNext();
        if (var12 == null || var12 == 0) {
            // jump to target [offset 22]
        }
        Object var16 = var11.next();
        ComponentName var17 = var16.getService();
        boolean var18 = var10.equals(var17);
        if (var18 == null || var18 == 0) {
            // jump to target [offset -20]
        }
        boolean var22 = var9.add(var16);
        return var9;
    }

    public static p g(JobInfo p0) {
        PersistableBundle var1 = p0.getExtras();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 25]
        }
        boolean var5 = var1.containsKey("EXTRA_WORK_SPEC_ID");
        if (var5 == null || var5 == 0) {
            // jump to target [offset 19]
        }
        int var9 = var1.getInt("EXTRA_WORK_SPEC_GENERATION", 0);
        String var10 = var1.getString("EXTRA_WORK_SPEC_ID");
        p var11 = new p(var10, var9);
        return var11;
        return 0;
    }

    public final boolean b() {
        return 1;
    }

    public final void c(z[] p0) {
        h var1 = new h(this.Y.c);
        if (0 >= r4) {
            // jump to target [offset 248]
        }
        this.Y.c.c();
        a0 var6 = this.Y.c.t();
        z var7 = var6.p(p0[0].a);
        if (var7 != null && var7 != 0) {
            // jump to target [offset 40]
        }
        g var11 = g.e();
        StringBuilder var12 = new StringBuilder();
        StringBuilder var13 = var12.append("Skipping scheduling ");
        StringBuilder var14 = var12.append(p0[0].a);
        StringBuilder var15 = var12.append(" because it's no longer in the DB");
        String var16 = var12.toString();
        var11.h(c.n0, var16);
        this.Y.c.m();
        this.Y.c.j();
        if (var16.b == l.q) {
            // jump to target [offset 33]
        }
        g var23 = g.e();
        StringBuilder var24 = new StringBuilder();
        StringBuilder var25 = var24.append("Skipping scheduling ");
        StringBuilder var26 = var24.append(" because it's no longer in the DB");
        StringBuilder var27 = var24.append(" because it is no longer enqueued");
        String var28 = var24.toString();
        var23.h(c.n0, var28);
        this.Y.c.m();
        p var31 = b.c(var23);
        k var32 = this.Y.c.q();
        j var33 = var32.b(var31);
        if (var33 == null || var33 == 0) {
            // jump to target [offset 5]
        }
        g var37 = new g(var1, this.Y.b.i, this.Y.b.j);
        Object var38 = var1.a.l(var37);
        Class var39 = var38.getClass();
        int var40 = var38.intValue();
        if (var33 != null && var33 != 0) {
            // jump to target [offset 20]
        }
        j var44 = new j(var31.a, var31.b, var40);
        k var45 = this.Y.c.q();
        var45.d(var44);
        this.h(var23, var40);
        if (Build$VERSION.SDK_INT != 23) {
            // jump to target [offset 69]
        }
        ArrayList var51 = c.e(this.q, this.X, " because it is no longer enqueued");
        if (var51 == null || var51 == 0) {
            // jump to target [offset 59]
        }
        Integer var55 = Integer.valueOf(var40);
        int var56 = var51.indexOf(var55);
        if (var56 < 0) {
            // jump to target [offset 5]
        }
        Object var60 = var51.remove(var56);
        boolean var61 = var51.isEmpty();
        if (var61 != null && var61 != 0) {
            // jump to target [offset 13]
        }
        Object var65 = var51.get(0);
        int var66 = var65.intValue();
        g var67 = new g(var1, this.Y.b.i, this.Y.b.j);
        Object var68 = var1.a.l(var67);
        Class var69 = var68.getClass();
        int var70 = var68.intValue();
        this.h(var23, var70);
        this.Y.c.m();
        this.Y.c.j();
        throw p0;
        return;
    }

    public final void d(String p0) {
        ArrayList var1 = c.e(this.q, this.X, p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 42]
        }
        boolean var5 = var1.isEmpty();
        if (var5 != null && var5 != 0) {
            // jump to target [offset 36]
        }
        int var9 = var1.size();
        if (0 >= var9) {
            // jump to target [offset 18]
        }
        Object var13 = var1.get(0);
        int var14 = var13.intValue();
        c.a(this.X, var14);
        k var16 = this.Y.c.q();
        var16.e(p0);
        return;
    }

    public final void h(z p0, int p1) {
        JobInfo var1 = this.Z.a(p0, p1);
        g var2 = g.e();
        StringBuilder var3 = new StringBuilder("Scheduling work ID ");
        StringBuilder var4 = var3.append(p0.a);
        StringBuilder var5 = var3.append("Job ID ");
        StringBuilder var6 = var3.append(p1);
        String var7 = var3.toString();
        var2.a(c.n0, var7);
        int var9 = this.X.schedule(var1);
        if (var9 != null && var9 != 0) {
            // jump to target [offset 183]
        }
        g var13 = g.e();
        StringBuilder var14 = new StringBuilder("Unable to schedule work ID ");
        StringBuilder var15 = var14.append(p0.a);
        String var16 = var14.toString();
        var13.h(c.n0, var16);
        if (p0.q == null || p0.q == 0) {
            // jump to target [offset 160]
        }
        if (p0.r != k.q) {
            // jump to target [offset 154]
        }
        p0.q = 0;
        StringBuilder var25 = new StringBuilder("Scheduling a non-expedited job (work ID ");
        StringBuilder var26 = var25.append(p0.a);
        StringBuilder var27 = var25.append(")");
        String var28 = var25.toString();
        g var29 = g.e();
        var29.a(c.n0, var28);
        this.h(p0, p1);
        return;
        g var33 = g.e();
        StringBuilder var34 = new StringBuilder("Unable to schedule ");
        StringBuilder var35 = var34.append(p0);
        String var36 = var34.toString();
        var33.d(c.n0, var36, p1);
        ArrayList var38 = c.f(this.q, var33);
        if (var38 == null || var38 == 0) {
            // jump to target [offset 7]
        }
        int var42 = var38.size();
        Locale var43 = Locale.getDefault();
        Integer var44 = Integer.valueOf(0);
        a0 var45 = this.Y.c.t();
        ArrayList var46 = var45.i();
        int var47 = var46.size();
        Integer var48 = Integer.valueOf(var47);
        if (Build$VERSION.SDK_INT != 23) {
            // jump to target [offset 4]
        }
        Integer var52 = Integer.valueOf(this.Y.b.k);
        new Object[3][0] = var44;
        new Object[3][1] = var48;
        new Object[3][2] = var52;
        String var56 = String.format(var43, "JobScheduler 100 job limit exceeded.  We count %d WorkManager jobs in JobScheduler; we have %d tracked jobs in our DB; our Configuration limit is %d.", new Object[3]);
        g var57 = g.e();
        var57.c(c.n0, var56);
        IllegalStateException var59 = new IllegalStateException(var56, var36);
        if (this.Y.b.g == null || this.Y.b.g == 0) {
            // jump to target [offset 6]
        }
        this.Y.b.g.accept(var59);
        return;
        throw var59;
    }
}
