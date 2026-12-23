// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.p5 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.app.Activity;
import android.os.Bundle;
import ax.xc.t1;

public final class p5 implements Application$ActivityLifecycleCallbacks {

    public final z5 q;

    public p5(z5 p0) {
        new Object();
        new Object().q = p0;
        return;
    }

    public final void a(t1 p0, Bundle p1) {
        d3.m(this.q.q.o0);
        this.q.q.o0.w0.a("onActivityCreated");
        if (p0.Y == null || p0.Y == 0) {
            // jump to target [offset 127]
        }
        Uri var6 = p0.Y.getData();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 17]
        }
        boolean var10 = var6.isHierarchical();
        if (var10 != null && var10 != 0) {
            // jump to target [offset 3]
        }
        Bundle var14 = p0.Y.getExtras();
        if (var14 == null || var14 == 0) {
            // jump to target [offset 19]
        }
        String var18 = var14.getString("com.android.vending.referral_url");
        boolean var19 = TextUtils.isEmpty(var18);
        if (var19 != null && var19 != 0) {
            // jump to target [offset 7]
        }
        Uri var23 = Uri.parse(var18);
        if (0 == null || 0 == 0) {
            // jump to target [offset 79]
        }
        boolean var27 = 0.isHierarchical();
        if (var27 != null && var27 != 0) {
            // jump to target [offset 3]
        }
        d3.k(this.q.q.r0);
        String var32 = p0.Y.getStringExtra("android.intent.extra.REFERRER_NAME");
        boolean var33 = "android-app://com.google.android.googlequicksearchbox/https/www.google.com".equals(var32);
        if (var33 != null && var33 != 0) {
            // jump to target [offset 23]
        }
        boolean var37 = "https://www.google.com".equals(var32);
        if (var37 != null && var37 != 0) {
            // jump to target [offset 15]
        }
        boolean var41 = "android-app://com.google.appcrawler".equals(var32);
        if (var41 == null || var41 == 0) {
            // jump to target [offset 3]
        }
        String var45 = 0.getQueryParameter("referrer");
        if (p1 != null && p1 != 0) {
            // jump to target [offset 5]
        }
        d3.m(this.q.q.p0);
        new o5(this, 0, 0, "auto", var45);
        this.q.q.p0.r(new o5(this, 0, 0, "auto", var45));
        d3.l(this.q.q.u0);
        this.q.q.u0.q(p0, p1);
        return;
        d3.m(this.q.q.o0);
        this.q.q.o0.o0.b(this.q.q.u0, "Throwable caught in onActivityCreated");
        d3.l(this.q.q.u0);
        this.q.q.u0.q(p0, p1);
        throw this.q.q.u0;
    }

    public final void b(t1 p0) {
        d3.l(this.q.q.u0);
        boolean var2 = Objects.equals(this.q.q.u0.p0, p0);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 8]
        }
        this.q.q.u0.p0 = 0;
        boolean var7 = this.q.q.u0.q.Z.w();
        if (var7 != null && var7 != 0) {
            // jump to target [offset 3]
        }
        return;
        Integer var12 = Integer.valueOf(p0.q);
        Object var13 = this.q.q.u0.o0.remove(var12);
        return;
        throw var12;
    }

    public final void c(t1 p0) {
        d3.l(this.q.q.u0);
        this.q.q.u0.t0 = 0;
        this.q.q.u0.q0 = 1;
        Class var4 = this.q.q.u0.q.t0.getClass();
        long var5 = SystemClock.elapsedRealtime();
        boolean var6 = this.q.q.u0.q.Z.w();
        if (var6 != null && var6 != 0) {
            // jump to target [offset 18]
        }
        this.q.q.u0.Y = 0;
        d3.m(this.q.q.u0.q.p0);
        new n6(this.q.q.u0, var5, r4);
        this.q.q.u0.q.p0.r(new n6(this.q.q.u0, var5, r4));
        j6 var14 = this.q.q.u0.n(this.q.q.u0.q.p0);
        this.q.q.u0.Z = this.q.q.u0.Y;
        this.q.q.u0.Y = 0;
        d3.m(new n6(this.q.q.u0, var5, r4).p0);
        new o6(this.q.q.u0, var14, var5, r4);
        new n6(this.q.q.u0, var5, r4).p0.r(new o6(this.q.q.u0, var14, var5, r4));
        d3.l(this.q.q.q0);
        Class var21 = this.q.q.q0.q.t0.getClass();
        long var22 = SystemClock.elapsedRealtime();
        d3.m(this.q.q.q0.q.p0);
        new r7(this.q.q.q0, var22, new n6(this.q.q.u0, var5, r4).p0);
        this.q.q.q0.q.p0.r(new r7(this.q.q.q0, var22, new n6(this.q.q.u0, var5, r4).p0));
        return;
        throw this.q.q.q0;
    }

    public final void d(t1 p0) {
        d3.l(this.q.q.q0);
        Class var2 = this.q.q.q0.q.t0.getClass();
        long var3 = SystemClock.elapsedRealtime();
        d3.m(this.q.q.q0.q.p0);
        new z4(this.q.q.q0, var3, r4);
        this.q.q.q0.q.p0.r(new z4(this.q.q.q0, var3, r4));
        d3.l(this.q.q.u0);
        this.q.q.u0.t0 = 1;
        boolean var9 = Objects.equals(p0, this.q.q.u0.p0);
        if (var9 != null && var9 != 0) {
            // jump to target [offset 42]
        }
        this.q.q.u0.p0 = p0;
        this.q.q.u0.q0 = 0;
        boolean var15 = this.q.q.u0.q.Z.w();
        if (var15 == null || var15 == 0) {
            // jump to target [offset 24]
        }
        this.q.q.u0.r0 = 0;
        d3.m(this.q.q.u0.q.p0);
        new s4(this.q.q.u0);
        this.q.q.u0.q.p0.r(new s4(this.q.q.u0));
        throw p0;
        boolean var24 = this.q.q.u0.q.Z.w();
        if (var24 != null && var24 != 0) {
            // jump to target [offset 20]
        }
        this.q.q.u0.Y = this.q.q.u0.r0;
        d3.m(this.q.q.u0.q.p0);
        new m6(this.q.q.u0);
        this.q.q.u0.q.p0.r(new m6(this.q.q.u0));
        return;
        j6 var33 = this.q.q.u0.n(this.q.q.u0.q.p0);
        this.q.q.u0.r(this.q.q.u0.q.p0.X, var33, 0);
        d3.j(this.q.q.u0.q.w0);
        Class var36 = this.q.q.u0.q.w0.q.t0.getClass();
        long var37 = SystemClock.elapsedRealtime();
        d3.m(this.q.q.u0.q.w0.q.p0);
        new u0(this.q.q.u0.q.w0, var37, var24);
        this.q.q.u0.q.w0.q.p0.r(new u0(this.q.q.u0.q.w0, var37, var24));
        return;
        throw this.q.q.u0.q.w0;
    }

    public final void e(t1 p0, Bundle p1) {
        d3.l(this.q.q.u0);
        boolean var2 = this.q.q.u0.q.Z.w();
        if (var2 != null && var2 != 0) {
            // jump to target [offset 3]
        }
        if (p1 == null || p1 == 0) {
            // jump to target [offset 49]
        }
        Integer var9 = Integer.valueOf(p0.q);
        Object var10 = this.q.q.u0.o0.get(var9);
        if (var10 == null || var10 == 0) {
            // jump to target [offset 33]
        }
        new Bundle();
        new Bundle().putLong("id", var10.c, r3);
        new Bundle().putString("name", var10.a);
        new Bundle().putString("referrer_name", var10.b);
        p1.putBundle("com.google.app_measurement.screen_service", new Bundle());
        return;
    }

    public final void onActivityCreated(Activity p0, Bundle p1) {
        t1 var1 = t1.k(p0);
        this.a(var1, p1);
        return;
    }

    public final void onActivityDestroyed(Activity p0) {
        t1 var1 = t1.k(p0);
        this.b(var1);
        return;
    }

    public final void onActivityPaused(Activity p0) {
        t1 var1 = t1.k(p0);
        this.c(var1);
        return;
    }

    public final void onActivityResumed(Activity p0) {
        t1 var1 = t1.k(p0);
        this.d(var1);
        return;
    }

    public final void onActivitySaveInstanceState(Activity p0, Bundle p1) {
        t1 var1 = t1.k(p0);
        this.e(var1, p1);
        return;
    }

    public final void onActivityStarted(Activity p0) {
        return;
    }

    public final void onActivityStopped(Activity p0) {
        return;
    }
}
