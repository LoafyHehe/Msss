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
        super();
        this.q = p0;
        return;
    }

    public final void a(t1 p0, Bundle p1) {
        d3.m(this.q.q.o0);
        this.q.q.o0.w0.a("onActivityCreated");
        if (p0.Y != null) {
            Uri var1 = p0.Y.getData();
            if (var1 != null) {
                boolean var2 = var1.isHierarchical();
                if (!var2) {
                } else {
                }
            }
            Bundle var5 = p0.Y.getExtras();
            if (var5 != null) {
                String var6 = var5.getString("com.android.vending.referral_url");
                boolean var7 = TextUtils.isEmpty(var6);
                if (!var7) {
                    Uri var8 = Uri.parse(var6);
                    continue;
                }
            }
            if (0 != 0) {
                boolean var9 = 0.isHierarchical();
                if (!var9) {
                } else {
                    d3.k(this.q.q.r0);
                    String var10 = p0.Y.getStringExtra("android.intent.extra.REFERRER_NAME");
                    boolean var11 = "android-app://com.google.android.googlequicksearchbox/https/www.google.com".equals(var10);
                    if (!var11) {
                        boolean var12 = "https://www.google.com".equals(var10);
                        if (!var12) {
                            boolean var13 = "android-app://com.google.appcrawler".equals(var10);
                            if (var13) {
                            } else {
                            }
                        }
                    }
                    continue;
                    String var14 = 0.getQueryParameter("referrer");
                    if (p1 == null) {
                    } else {
                    }
                    d3.m(this.q.q.p0);
                    o5 var15 = new o5(this, false, null, "auto", var14);
                    this.q.q.p0.r(var15);
                }
            }
        }
        d3.l(this.q.q.u0);
        this.q.q.u0.q(p0, p1);
        return;
        d3.m(this.q.q.o0);
        this.q.q.o0.o0.b(var4, "Throwable caught in onActivityCreated");
        continue;
        d3.l(this.q.q.u0);
        this.q.q.u0.q(p0, p1);
        throw var3;
    }

    public final void b(t1 p0) {
        d3.l(this.q.q.u0);
        boolean var1 = Objects.equals(this.q.q.u0.p0, p0);
        if (var1) {
            this.q.q.u0.p0 = null;
        } else {
            boolean var3 = this.q.q.u0.q.Z.w();
            if (!var3) {
                return;
            }
            Integer var4 = Integer.valueOf(p0.q);
            Object var5 = this.q.q.u0.o0.remove(var4);
            return;
        }
        throw var2;
    }

    public final void c(t1 p0) {
        d3.l(this.q.q.u0);
        this.q.q.u0.t0 = false;
        this.q.q.u0.q0 = true;
        Class var1 = this.q.q.u0.q.t0.getClass();
        long var2 = SystemClock.elapsedRealtime();
        boolean var3 = this.q.q.u0.q.Z.w();
        if (!var3) {
            this.q.q.u0.Y = null;
            d3.m(this.q.q.u0.q.p0);
            n6 var4 = new n6(this.q.q.u0, var2, r4);
            this.q.q.u0.q.p0.r(var4);
        } else {
            j6 var5 = this.q.q.u0.n(p0);
            this.q.q.u0.Z = this.q.q.u0.Y;
            this.q.q.u0.Y = null;
            d3.m(this.q.q.u0.q.p0);
            o6 var6 = new o6(this.q.q.u0, var5, var2, r4);
            this.q.q.u0.q.p0.r(var6);
        }
        d3.l(this.q.q.q0);
        Class var7 = this.q.q.q0.q.t0.getClass();
        long var8 = SystemClock.elapsedRealtime();
        d3.m(this.q.q.q0.q.p0);
        r7 var9 = new r7(this.q.q.q0, var8, this.q.q.u0.q.p0);
        this.q.q.q0.q.p0.r(var9);
        return;
        throw var10;
    }

    public final void d(t1 p0) {
        d3.l(this.q.q.q0);
        Class var1 = this.q.q.q0.q.t0.getClass();
        long var2 = SystemClock.elapsedRealtime();
        d3.m(this.q.q.q0.q.p0);
        z4 var3 = new z4(this.q.q.q0, var2, r4);
        this.q.q.q0.q.p0.r(var3);
        d3.l(this.q.q.u0);
        this.q.q.u0.t0 = true;
        boolean var4 = Objects.equals(p0, this.q.q.u0.p0);
        if (!var4) {
            this.q.q.u0.p0 = p0;
            this.q.q.u0.q0 = false;
            boolean var5 = this.q.q.u0.q.Z.w();
            if (var5) {
                this.q.q.u0.r0 = null;
                d3.m(this.q.q.u0.q.p0);
                s4 var6 = new s4(this.q.q.u0);
                this.q.q.u0.q.p0.r(var6);
                throw var8;
            }
        }
        boolean var9 = this.q.q.u0.q.Z.w();
        if (!var9) {
            this.q.q.u0.Y = this.q.q.u0.r0;
            d3.m(this.q.q.u0.q.p0);
            m6 var10 = new m6(this.q.q.u0);
            this.q.q.u0.q.p0.r(var10);
            return;
        }
        j6 var11 = this.q.q.u0.n(p0);
        this.q.q.u0.r(p0.X, var11, false);
        d3.j(this.q.q.u0.q.w0);
        Class var12 = this.q.q.u0.q.w0.q.t0.getClass();
        long var13 = SystemClock.elapsedRealtime();
        d3.m(this.q.q.u0.q.w0.q.p0);
        u0 var14 = new u0(this.q.q.u0.q.w0, var13, var9);
        this.q.q.u0.q.w0.q.p0.r(var14);
        return;
        throw var7;
    }

    public final void e(t1 p0, Bundle p1) {
        d3.l(this.q.q.u0);
        boolean var1 = this.q.q.u0.q.Z.w();
        if (!var1) {
        } else {
            if (p1 != null) {
                Integer var2 = Integer.valueOf(p0.q);
                Object var3 = this.q.q.u0.o0.get(var2);
                if (var3 != null) {
                    Bundle var4 = new Bundle();
                    var4.putLong("id", var3.c, r3);
                    var4.putString("name", var3.a);
                    var4.putString("referrer_name", var3.b);
                    p1.putBundle("com.google.app_measurement.screen_service", var4);
                }
            }
        }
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
