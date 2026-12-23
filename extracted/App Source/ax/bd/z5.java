// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.z5 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.os.Bundle;
import java.util.PriorityQueue;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

public final class z5 extends d1 {

    public final o9 A0;
    public boolean B0;
    public e5 C0;
    public v5 D0;
    public b5 E0;
    public final i5 F0;
    public p5 Y;
    public w8 Z;
    public final CopyOnWriteArraySet n0;
    public boolean o0;
    public final AtomicReference p0;
    public final Object q0;
    public boolean r0;
    public int s0;
    public w4 t0;
    public t4 u0;
    public PriorityQueue v0;
    public boolean w0;
    public l4 x0;
    public final AtomicLong y0;
    public long z0;

    public z5(d3 p0) {
        new d1(p0);
        new CopyOnWriteArraySet();
        new d1(p0).n0 = new CopyOnWriteArraySet();
        new Object();
        new d1(p0).q0 = new Object();
        new d1(p0).r0 = 0;
        new d1(p0).s0 = 1;
        new d1(p0).B0 = 1;
        new Object();
        new Object().q = new d1(p0);
        new d1(p0).F0 = new Object();
        new AtomicReference();
        new d1(p0).p0 = new AtomicReference();
        new d1(p0).x0 = l4.c;
        new d1(p0).z0 = -1L;
        new AtomicLong(0L, r2);
        new d1(p0).y0 = new AtomicLong(0L, r2);
        new o9(p0);
        new d1(p0).A0 = new o9(p0);
        return;
    }

    public final void A() {
        Context var1 = this.q.q.getApplicationContext();
        if ((var1 instanceof Application) == null || (var1 instanceof Application) == 0) {
            // jump to target [offset 19]
        }
        if (this.Y == null || this.Y == 0) {
            // jump to target [offset 15]
        }
        Context var8 = this.q.q.getApplicationContext();
        var8.unregisterActivityLifecycleCallbacks(this.Y);
        return;
    }

    public final void B(Bundle p0, int p1, long p2) {
        this.j();
        if (0 >= r5) {
            // jump to target [offset 47]
        }
        boolean var5 = p0.containsKey(j4.X.q[idx].q);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 34]
        }
        String var9 = p0.getString(j4.X.q[idx].q);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 28]
        }
        boolean var13 = var9.equals("granted");
        if (var13 == null || var13 == 0) {
            // jump to target [offset 5]
        }
        boolean var17 = var9.equals("denied");
        if (var17 == null || var17 == 0) {
            // jump to target [offset 5]
        }
        if (0 != null && 0 != 0) {
            // jump to target [offset 3]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 26]
        }
        d3.m(this.q.o0);
        this.q.o0.t0.b(0, "Ignoring invalid consent setting");
        d3.m(this.q.o0);
        this.q.o0.t0.a("Valid consent values are 'granted', 'denied'");
        d3.m(this.q.p0);
        boolean var32 = this.q.p0.o();
        l4 var33 = l4.b(p1, p0);
        Collection var34 = var33.a.values();
        Iterator var35 = var34.iterator();
        boolean var36 = var35.hasNext();
        if (var36 == null || var36 == 0) {
            // jump to target [offset 13]
        }
        Object var40 = var35.next();
        if (var40 == i4.X) {
            // jump to target [offset -14]
        }
        this.D(var33, var32);
        z var45 = z.c(p1, p0);
        Collection var46 = var45.e.values();
        Iterator var47 = var46.iterator();
        boolean var48 = var47.hasNext();
        if (var48 == null || var48 == 0) {
            // jump to target [offset 13]
        }
        Object var52 = var47.next();
        if (var52 == i4.X) {
            // jump to target [offset -12]
        }
        this.C(var45, var32);
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        String var60 = p0.getString("ad_personalization");
        i4 var61 = l4.d(var60);
        int var62 = var61.ordinal();
        if (var62 == 2) {
            // jump to target [offset 9]
        }
        if (var62 == 3) {
            // jump to target [offset 3]
        }
        if (Boolean.FALSE == null || Boolean.FALSE == 0) {
            // jump to target [offset 38]
        }
        if (p1 != -30) {
            // jump to target [offset 5]
        }
        if (var32 == null || var32 == 0) {
            // jump to target [offset 15]
        }
        String var78 = Boolean.FALSE.toString();
        this.t(p2, r2, var78, "app", "allow_personalized_ads");
        return;
        String var81 = Boolean.FALSE.toString();
        this.s(p2, "allow_personalized_ads", var81, 0, p2, var52);
        return;
    }

    public final void C(z p0, boolean p1) {
        new l5(this, p0, 0);
        if (p1 == null || p1 == 0) {
            // jump to target [offset 9]
        }
        this.i();
        new l5(this, p0, 0).run();
        return;
        d3.m(this.q.p0);
        this.q.p0.r(new l5(this, p0, 0));
        return;
    }

    public final void D(l4 p0, boolean p1) {
        this.j();
        if (p0.b == -10) {
            // jump to target [offset 53]
        }
        Object var5 = p0.a.get(k4.X);
        if (var5 != null && var5 != 0) {
            // jump to target [offset 4]
        }
        if (i4.X != i4.X) {
            // jump to target [offset 35]
        }
        Object var12 = p0.a.get(k4.Y);
        if (var12 != null && var12 != 0) {
            // jump to target [offset 3]
        }
        if (i4.X == i4.X) {
            // jump to target [offset 3]
        }
        d3.m(this.q.o0);
        this.q.o0.t0.a("Ignoring empty consent settings");
        return;
        boolean var22 = l4.l(p0.b, this.x0.b);
        if (var22 == null || var22 == 0) {
            // jump to target [offset 85]
        }
        Set var26 = this.q.o0.t0.a.keySet();
        Object[] var27 = var26.toArray(new k4[0]);
        if (0 >= new k4[0]) {
            // jump to target [offset 29]
        }
        Object var31 = this.q.o0.t0.a.get(var27[idx]);
        Object var32 = this.x0.a.get(var27[idx]);
        if (var31 != i4.Z) {
            // jump to target [offset 6]
        }
        if (var32 == i4.Z) {
            // jump to target [offset 4]
        }
        boolean var39 = this.q.o0.t0.i(k4.Y);
        if (var39 == null || var39 == 0) {
            // jump to target [offset 16]
        }
        boolean var43 = this.x0.i(k4.Y);
        if (var43 != null && var43 != 0) {
            // jump to target [offset 8]
        }
        l4 var47 = p0.b.k(this.x0);
        this.x0 = var47;
        if (1 != null && 1 != 0) {
            // jump to target [offset 19]
        }
        d3.m(this.q.o0);
        this.q.o0.u0.b(var47, "Ignoring lower-priority consent settings, proposed settings");
        return;
        long var55 = this.y0.getAndIncrement();
        if (0 == null || 0 == 0) {
            // jump to target [offset 36]
        }
        this.p0.set(0);
        new m5(this, var47, var55, new k4[0], 0);
        if ("Ignoring lower-priority consent settings, proposed settings" == null || "Ignoring lower-priority consent settings, proposed settings" == 0) {
            // jump to target [offset 9]
        }
        this.i();
        new m5(this, var47, var55, new k4[0], 0).run();
        return;
        d3.m(this.q.p0);
        this.q.p0.t(new m5(this, var47, var55, new k4[0], 0));
        return;
        new n5(this, var47, var55, new k4[0], 0);
        if ("Ignoring lower-priority consent settings, proposed settings" == null || "Ignoring lower-priority consent settings, proposed settings" == 0) {
            // jump to target [offset 9]
        }
        this.i();
        new n5(this, var47, var55, new k4[0], 0).run();
        return;
        if (0 == 30) {
            // jump to target [offset 18]
        }
        if (0 != -10) {
            // jump to target [offset 3]
        }
        d3.m(this.q.p0);
        this.q.p0.r(new n5(this, var47, var55, new k4[0], 0));
        return;
        d3.m(this.q.p0);
        this.q.p0.t(new n5(this, var47, var55, new k4[0], 0));
        return;
        throw this.q.p0;
    }

    public final void E() {
        fd.a();
        boolean var2 = this.q.Z.s(0, a1.R0);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 102]
        }
        d3.m(this.q.p0);
        boolean var7 = this.q.p0.o();
        if (var7 != null && var7 != 0) {
            // jump to target [offset 83]
        }
        boolean var11 = c.o();
        if (var11 != null && var11 != 0) {
            // jump to target [offset 66]
        }
        this.j();
        d3.m(this.q.o0);
        this.q.o0.w0.a("Getting trigger URIs (FE)");
        new AtomicReference();
        d3.m(this.q.p0);
        new r5(this, new AtomicReference());
        Object var21 = this.q.p0.s(new AtomicReference(), 10000L, r5, "get trigger URIs", new r5(this, new AtomicReference()));
        Object var22 = new AtomicReference().get();
        if (var22 != null && var22 != 0) {
            // jump to target [offset 13]
        }
        d3.m(this.q.o0);
        this.q.o0.q0.a("Timed out waiting for get trigger URIs");
        return;
        d3.m(this.q.p0);
        new s5(this, "Timed out waiting for get trigger URIs");
        this.q.p0.r(new s5(this, "Timed out waiting for get trigger URIs"));
        return;
        d3.m(new s5(this, "Timed out waiting for get trigger URIs"));
        new s5(this, "Timed out waiting for get trigger URIs").o0.a("Cannot get trigger URIs from main thread");
        return;
        d3.m(new s5(this, "Timed out waiting for get trigger URIs").o0);
        new s5(this, "Timed out waiting for get trigger URIs").o0.o0.a("Cannot get trigger URIs from analytics worker thread");
        return;
    }

    public final PriorityQueue F() {
        if (this.v0 != null && this.v0 != 0) {
            // jump to target [offset 20]
        }
        Comparator var4 = Comparator$-CC.comparing(t5.a, u5.q);
        new PriorityQueue(var4);
        this.v0 = new PriorityQueue(var4);
        return new PriorityQueue(var4);
        return var4;
    }

    public final void G() {
        this.i();
        this.w0 = 0;
        PriorityQueue var3 = this.F();
        boolean var4 = var3.isEmpty();
        if (var4 != null && var4 != 0) {
            // jump to target [offset 84]
        }
        if (this.r0 == null || this.r0 == 0) {
            // jump to target [offset 3]
        }
        PriorityQueue var11 = this.F();
        Object var12 = var11.poll();
        if (var12 == null || var12 == 0) {
            // jump to target [offset 67]
        }
        d3.k(this.q.r0);
        a var17 = this.q.r0.D();
        if (var17 == null || var17 == 0) {
            // jump to target [offset 52]
        }
        this.r0 = 1;
        d3.m(this.q.o0);
        this.q.o0.w0.b(var12.q, "Registering trigger URI");
        Uri var24 = Uri.parse(var12.q);
        e var25 = var17.b(var24);
        if (var25 != null && var25 != 0) {
            // jump to target [offset 12]
        }
        this.r0 = 0;
        PriorityQueue var30 = this.F();
        boolean var31 = var30.add(var12);
        return;
        new u4(this);
        new v4(this, var12);
        c.a(var25, new v4(this, var12), new u4(this));
        return;
    }

    public final boolean l() {
        return 0;
    }

    public final void m(l4 p0) {
        this.i();
        boolean var2 = p0.i(k4.Y);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 13]
        }
        boolean var6 = p0.i(k4.X);
        if (var6 != null && var6 != 0) {
            // jump to target [offset 3]
        }
        k7 var10 = this.q.o();
        boolean var11 = var10.r();
        if (var11 == null || var11 == 0) {
            // jump to target [offset 3]
        }
        d3.m(this.q.p0);
        this.q.p0.i();
        if (0 == this.q.I0) {
            // jump to target [offset 67]
        }
        d3.m(this.q.p0);
        this.q.p0.i();
        this.q.I0 = 0;
        d3.k(this.q.n0);
        this.q.n0.i();
        SharedPreferences var25 = this.q.n0.m();
        boolean var26 = var25.contains("measurement_enabled_from_api");
        if (var26 == null || var26 == 0) {
            // jump to target [offset 15]
        }
        SharedPreferences var30 = this.q.n0.m();
        boolean var31 = var30.getBoolean("measurement_enabled_from_api", 1);
        Boolean var32 = Boolean.valueOf(var31);
        if (0 == null || 0 == 0) {
            // jump to target [offset 10]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 8]
        }
        boolean var39 = 0.booleanValue();
        if (var39 == null || var39 == 0) {
            // jump to target [offset 9]
        }
        Boolean var43 = Boolean.valueOf(0);
        this.y(var43, 0);
        return;
    }

    public final void n(String p0, String p1, Bundle p2, boolean p3, boolean p4, long p5) {
        if (p2 != null && p2 != 0) {
            // jump to target [offset 8]
        }
        new Bundle();
        boolean var5 = Objects.equals(p1, "screen_view");
        if (var5 == null || var5 == 0) {
            // jump to target [offset 302]
        }
        d3.l(this.q.u0);
        if (this.q.u0.t0 != null && this.q.u0.t0 != 0) {
            // jump to target [offset 24]
        }
        d3.m(this.q.u0.q.o0);
        this.q.u0.q.o0.t0.a("Cannot log screen view event when the app is in the background.");
        return;
        String var16 = "Cannot log screen view event when the app is in the background.".getString("screen_name");
        if (var16 == null || var16 == 0) {
            // jump to target [offset 49]
        }
        int var20 = var16.length();
        if (var20 <= 0) {
            // jump to target [offset 17]
        }
        int var24 = var16.length();
        Class var25 = "Cannot log screen view event when the app is in the background.".q.Z.getClass();
        if (var24 <= 500) {
            // jump to target [offset 28]
        }
        d3.m("Cannot log screen view event when the app is in the background.".q.o0);
        int var30 = var16.length();
        Integer var31 = Integer.valueOf(var30);
        "Cannot log screen view event when the app is in the background.".q.o0.t0.b(var31, "Invalid screen name length for screen view. Length");
        return;
        String var34 = "Invalid screen name length for screen view. Length".getString("screen_class");
        if (var34 == null || var34 == 0) {
            // jump to target [offset 49]
        }
        int var38 = var34.length();
        if (var38 <= 0) {
            // jump to target [offset 17]
        }
        int var42 = var34.length();
        Class var43 = "Cannot log screen view event when the app is in the background.".q.o0.t0.q.Z.getClass();
        if (var42 <= 500) {
            // jump to target [offset 28]
        }
        d3.m("Cannot log screen view event when the app is in the background.".q.o0.t0.q.o0);
        int var48 = var34.length();
        Integer var49 = Integer.valueOf(var48);
        "Cannot log screen view event when the app is in the background.".q.o0.t0.q.o0.t0.b(var49, "Invalid screen class length for screen view. Length");
        return;
        if (var34 != null && var34 != 0) {
            // jump to target [offset 12]
        }
        if ("Cannot log screen view event when the app is in the background.".q.o0.t0.q.o0.t0.p0 == null || "Cannot log screen view event when the app is in the background.".q.o0.t0.q.o0.t0.p0 == 0) {
            // jump to target [offset 10]
        }
        String var58 = "Cannot log screen view event when the app is in the background.".q.o0.t0.q.o0.t0.p("Cannot log screen view event when the app is in the background.".q.o0.t0.q.o0.t0.p0.X);
        if ("Cannot log screen view event when the app is in the background.".q.o0.t0.q.o0.t0.q0 == null || "Cannot log screen view event when the app is in the background.".q.o0.t0.q.o0.t0.q0 == 0) {
            // jump to target [offset 40]
        }
        if ("Cannot log screen view event when the app is in the background.".q.o0.t0.q.o0.t0.Y == null || "Cannot log screen view event when the app is in the background.".q.o0.t0.q.o0.t0.Y == 0) {
            // jump to target [offset 38]
        }
        "Cannot log screen view event when the app is in the background.".q.o0.t0.q.o0.t0.q0 = var49;
        boolean var66 = Objects.equals("Cannot log screen view event when the app is in the background.".q.o0.t0.q.o0.t0.Y.b, var58);
        boolean var67 = Objects.equals("Cannot log screen view event when the app is in the background.".q.o0.t0.q.o0.t0.Y.a, var16);
        if (var66 == null || var66 == 0) {
            // jump to target [offset 22]
        }
        if (var67 == null || var67 == 0) {
            // jump to target [offset 20]
        }
        d3.m("Cannot log screen view event when the app is in the background.".q.o0.t0.q.o0.t0.q.o0);
        "Cannot log screen view event when the app is in the background.".q.o0.t0.q.o0.t0.q.o0.t0.a("Ignoring call to log screen view event with duplicate parameters.");
        return;
        d3.m("Cannot log screen view event when the app is in the background.".q.o0.t0.q.o0.t0.q.o0.t0.q.o0);
        if (var16 != null && var16 != 0) {
            // jump to target [offset 5]
        }
        "Cannot log screen view event when the app is in the background.".q.o0.t0.q.o0.t0.q.o0.t0.q.o0.w0.c("Logging screen view with name, class", var16, var58);
        if ("Cannot log screen view event when the app is in the background.".q.o0.t0.q.o0.t0.q.o0.t0.Y != null && "Cannot log screen view event when the app is in the background.".q.o0.t0.q.o0.t0.q.o0.t0.Y != 0) {
            // jump to target [offset 5]
        }
        d3.k("Cannot log screen view event when the app is in the background.".q.o0.t0.q.o0.t0.q.o0.t0.q.r0);
        long var86 = "Cannot log screen view event when the app is in the background.".q.o0.t0.q.o0.t0.q.o0.t0.q.r0.g0();
        new j6(var16, var86, "Cannot log screen view event when the app is in the background.".q.o0.t0.q.Z, var58, p5, r10, 1);
        "Cannot log screen view event when the app is in the background.".q.o0.t0.q.o0.t0.q.o0.t0.Y = new j6(var16, var86, "Cannot log screen view event when the app is in the background.".q.o0.t0.q.Z, var58, p5, r10, 1);
        "Cannot log screen view event when the app is in the background.".q.o0.t0.q.o0.t0.q.o0.t0.Z = "Cannot log screen view event when the app is in the background.".q.o0.t0.q.o0.t0.q.o0.t0.Y;
        "Cannot log screen view event when the app is in the background.".q.o0.t0.q.o0.t0.q.o0.t0.r0 = new j6(var16, var86, "Cannot log screen view event when the app is in the background.".q.o0.t0.q.Z, var58, p5, r10, 1);
        Class var91 = "Cannot log screen view event when the app is in the background.".q.o0.t0.q.o0.t0.q.o0.t0.q.t0.getClass();
        long var92 = SystemClock.elapsedRealtime();
        d3.m("Cannot log screen view event when the app is in the background.".q.o0.t0.q.o0.t0.q.o0.t0.q.p0);
        new k6("Cannot log screen view event when the app is in the background.".q.o0.t0.q.o0.t0.q.o0.t0, "Ignoring call to log screen view event with duplicate parameters.", new j6(var16, var86, "Cannot log screen view event when the app is in the background.".q.o0.t0.q.Z, var58, p5, r10, 1), "Cannot log screen view event when the app is in the background.".q.o0.t0.q.o0.t0.q.o0.t0.Y, var92, r19);
        "Cannot log screen view event when the app is in the background.".q.o0.t0.q.o0.t0.q.o0.t0.q.p0.r(new k6("Cannot log screen view event when the app is in the background.".q.o0.t0.q.o0.t0.q.o0.t0, "Ignoring call to log screen view event with duplicate parameters.", new j6(var16, var86, "Cannot log screen view event when the app is in the background.".q.o0.t0.q.Z, var58, p5, r10, 1), "Cannot log screen view event when the app is in the background.".q.o0.t0.q.o0.t0.q.o0.t0.Y, var92, r19));
        return;
        throw new k6("Cannot log screen view event when the app is in the background.".q.o0.t0.q.o0.t0.q.o0.t0, "Ignoring call to log screen view event with duplicate parameters.", new j6(var16, var86, "Cannot log screen view event when the app is in the background.".q.o0.t0.q.Z, var58, p5, r10, 1), "Cannot log screen view event when the app is in the background.".q.o0.t0.q.o0.t0.q.o0.t0.Y, var92, r19);
        if ("Cannot log screen view event when the app is in the background.".q.o0.t0.q.o0.t0.q.o0.t0.Y == null || "Cannot log screen view event when the app is in the background.".q.o0.t0.q.o0.t0.q.o0.t0.Y == 0) {
            // jump to target [offset 12]
        }
        if (this.Z == null || this.Z == 0) {
            // jump to target [offset 8]
        }
        boolean var104 = j9.I("Cannot log screen view event when the app is in the background.".q.o0.t0.q.o0.t0.q.o0.t0);
        if (var104 == null || var104 == 0) {
            // jump to target [offset 4]
        }
        if (new k6("Cannot log screen view event when the app is in the background.".q.o0.t0.q.o0.t0.q.o0.t0, "Ignoring call to log screen view event with duplicate parameters.", new j6(var16, var86, "Cannot log screen view event when the app is in the background.".q.o0.t0.q.Z, var58, p5, r10, 1), "Cannot log screen view event when the app is in the background.".q.o0.t0.q.o0.t0.q.o0.t0.Y, var92, r19) != null && new k6("Cannot log screen view event when the app is in the background.".q.o0.t0.q.o0.t0.q.o0.t0, "Ignoring call to log screen view event with duplicate parameters.", new j6(var16, var86, "Cannot log screen view event when the app is in the background.".q.o0.t0.q.Z, var58, p5, r10, 1), "Cannot log screen view event when the app is in the background.".q.o0.t0.q.o0.t0.q.o0.t0.Y, var92, r19) != 0) {
            // jump to target [offset 4]
        }
        new Bundle("Ignoring call to log screen view event with duplicate parameters.");
        Set var112 = new Bundle("Ignoring call to log screen view event with duplicate parameters.").keySet();
        Iterator var113 = var112.iterator();
        boolean var114 = var113.hasNext();
        if (var114 == null || var114 == 0) {
            // jump to target [offset 89]
        }
        Object var118 = var113.next();
        Object var119 = new Bundle("Ignoring call to log screen view event with duplicate parameters.").get(var118);
        if ((var119 instanceof Bundle) == null || (var119 instanceof Bundle) == 0) {
            // jump to target [offset 13]
        }
        // ... (50 additional opcodes)
    }

    public final void o() {
        this.i();
        d3.m(this.q.o0);
        this.q.o0.v0.a("Handle tcf update.");
        d3.k(this.q.n0);
        SharedPreferences var5 = this.q.n0.n();
        new HashMap();
        Object var7 = a1.a1.a(0);
        boolean var8 = var7.booleanValue();
        if (var8 == null || var8 == 0) {
            // jump to target [offset 813]
        }
        new AbstractMap$SimpleImmutableEntry(u7.X, z7.q);
        new AbstractMap$SimpleImmutableEntry(u7.Y, z7.X);
        new AbstractMap$SimpleImmutableEntry(u7.Z, z7.q);
        new AbstractMap$SimpleImmutableEntry(u7.n0, z7.q);
        new AbstractMap$SimpleImmutableEntry(u7.o0, z7.X);
        new AbstractMap$SimpleImmutableEntry(u7.p0, z7.X);
        new AbstractMap$SimpleImmutableEntry(u7.q0, z7.X);
        array[idx] = new AbstractMap$SimpleImmutableEntry(u7.X, z7.q);
        array[idx] = new AbstractMap$SimpleImmutableEntry(u7.Y, z7.X);
        array[idx] = new AbstractMap$SimpleImmutableEntry(u7.Z, z7.q);
        array[idx] = new AbstractMap$SimpleImmutableEntry(u7.n0, z7.q);
        array[idx] = new AbstractMap$SimpleImmutableEntry(u7.o0, z7.X);
        array[idx] = new AbstractMap$SimpleImmutableEntry(u7.p0, z7.X);
        array[idx] = new AbstractMap$SimpleImmutableEntry(u7.q0, z7.X);
        y var26 = y.n(new Map$Entry[7]);
        z var27 = z.z("CH");
        boolean var28 = var5.contains("IABTCF_TCString");
        int var29 = var5.getInt("IABTCF_CmpSdkID", -1);
        int var30 = var5.getInt("IABTCF_PolicyVersion", -1);
        int var31 = var5.getInt("IABTCF_gdprApplies", -1);
        int var32 = var5.getInt("IABTCF_PurposeOneTreatment", -1);
        int var33 = var5.getInt("IABTCF_EnableAdvertiserConsentMode", -1);
        String var34 = a8.a(var5, "IABTCF_PublisherCC");
        y$a var35 = y.a();
        z var36 = var26.j();
        y0 var37 = var36.l();
        boolean var38 = var37.hasNext();
        if (var38 == null || var38 == 0) {
            // jump to target [offset 124]
        }
        Object var42 = var37.next();
        int var43 = var42.a();
        String var44 = String.valueOf(var43);
        int var45 = var44.length();
        new StringBuilder(-1);
        StringBuilder var47 = new StringBuilder(-1).append("IABTCF_PublisherRestrictions");
        StringBuilder var48 = new StringBuilder(-1).append(var43);
        String var49 = new StringBuilder(-1).toString();
        String var50 = a8.a(var5, var49);
        boolean var51 = TextUtils.isEmpty(var50);
        if (var51 != null && var51 != 0) {
            // jump to target [offset 43]
        }
        int var55 = var50.length();
        if (var55 >= 755) {
            // jump to target [offset 3]
        }
        char var59 = var50.charAt(754);
        int var60 = Character.digit(var59, 10);
        if (var60 < 0) {
            // jump to target [offset 27]
        }
        v7[] var64 = v7.values();
        if (var60 <= var64) {
            // jump to target [offset 3]
        }
        if (var60 == null || var60 == 0) {
            // jump to target [offset 17]
        }
        if (var60 == 1) {
            // jump to target [offset 11]
        }
        if (var60 == 2) {
            // jump to target [offset 5]
        }
        y$a var77 = var35.f(var42, v7.n0);
        y var78 = var35.c();
        String var79 = a8.a(var5, "IABTCF_PurposeConsents");
        String var80 = a8.a(var5, "IABTCF_VendorConsents");
        boolean var81 = TextUtils.isEmpty(var80);
        if (var81 != null && var81 != 0) {
            // jump to target [offset 20]
        }
        int var85 = var80.length();
        if (var85 < 755) {
            // jump to target [offset 12]
        }
        char var89 = var80.charAt(754);
        if (var89 != 49) {
            // jump to target [offset 4]
        }
        String var93 = a8.a(var5, "IABTCF_PurposeLegitimateInterests");
        String var94 = a8.a(var5, "IABTCF_VendorLegitimateInterests");
        boolean var95 = TextUtils.isEmpty(var94);
        if (var95 != null && var95 != 0) {
            // jump to target [offset 20]
        }
        int var99 = var94.length();
        if (var99 < 755) {
            // jump to target [offset 12]
        }
        char var103 = var94.charAt(754);
        if (var103 != 49) {
            // jump to target [offset 4]
        }
        array[idx] = 50;
        Object var108 = a1.b1.a(0);
        boolean var109 = var108.booleanValue();
        if (var109 == null || var109 == 0) {
            // jump to target [offset 11]
        }
        if (var28 == null || var28 == 0) {
            // jump to target [offset 3]
        }
        y var116 = y.k();
        Object var117 = var116.get(u7.X);
        Object var118 = var116.get(u7.Z);
        Object var119 = var116.get(u7.n0);
        Object var120 = var116.get(u7.o0);
        // ... (437 additional opcodes)
    }

    public final void p(String p0, String p1, Bundle p2) {
        this.i();
        Class var2 = this.q.t0.getClass();
        long var3 = System.currentTimeMillis();
        this.q(var3, r3, p2, p0, p1);
        return;
    }

    public final void q(long p0, Bundle p1, String p2, String p3) {
        this.i();
        if (this.Z == null || this.Z == 0) {
            // jump to target [offset 8]
        }
        boolean var5 = j9.I(p3);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 4]
        }
        this.r(p2, p3, p0, r4, p1, 1, 0, 1);
        return;
    }

    public final void r(String p0, String p1, long p2, Bundle p3, boolean p4, boolean p5, boolean p6) {
        k.d(p0);
        k.g(p3);
        this.i();
        this.j();
        boolean var5 = this.q.a();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 1203]
        }
        l1 var9 = this.q.q();
        if (var9.t0 == null || var9.t0 == 0) {
            // jump to target [offset 20]
        }
        boolean var13 = var9.t0.contains(p1);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 3]
        }
        d3.m(this.q.o0);
        this.q.o0.v0.c("Dropping non-safelisted event. event name, origin", p1, p0);
        return;
        if (this.o0 != null && this.o0 != 0) {
            // jump to target [offset 75]
        }
        this.o0 = 1;
        if (this.q.X != null && this.q.X != 0) {
            // jump to target [offset 14]
        }
        ClassLoader var27 = "Dropping non-safelisted event. event name, origin".getClassLoader();
        Class var28 = Class.forName("com.google.android.gms.tagmanager.TagManagerService", 1, var27);
        Class var29 = Class.forName("com.google.android.gms.tagmanager.TagManagerService");
        array[idx] = Context.class;
        Method var31 = var29.getDeclaredMethod("initialize", new Class[1]);
        array[idx] = "Dropping non-safelisted event. event name, origin";
        Object var33 = var31.invoke(0, new Object[1]);
        d3.m(this.q.o0);
        this.q.o0.r0.b(var31, "Failed to invoke Tag Manager's initialize() method");
        d3.m(this.q.o0);
        this.q.o0.u0.a("Tag Manager is not found and thus will not be used");
        boolean var38 = this.q.Z.s(0, a1.h1);
        if (var38 != null && var38 != 0) {
            // jump to target [offset 54]
        }
        boolean var42 = "_cmp".equals(p1);
        if (var42 == null || var42 == 0) {
            // jump to target [offset 46]
        }
        boolean var46 = p3.containsKey("gclid");
        if (var46 == null || var46 == 0) {
            // jump to target [offset 38]
        }
        String var50 = p3.getString("gclid");
        Class var51 = this.q.t0.getClass();
        long var52 = System.currentTimeMillis();
        this.t(var52, 0, var50, "auto", "_lgclid");
        if (p4 == null || p4 == 0) {
            // jump to target [offset 30]
        }
        boolean var57 = j9.s0[idx].equals(p1);
        if (var57 != null && var57 != 0) {
            // jump to target [offset 20]
        }
        d3.k(this.q.r0);
        d3.k(var52);
        Bundle var63 = var52.H0.a();
        this.q.r0.t(p3, var63);
        if (p6 != null && p6 != 0) {
            // jump to target [offset 103]
        }
        boolean var68 = "_iap".equals(p1);
        if (var68 != null && var68 != 0) {
            // jump to target [offset 95]
        }
        d3.k(this.q.r0);
        boolean var73 = this.q.r0.k0("event", p1);
        if (var73 != null && var73 != 0) {
            // jump to target [offset 4]
        }
        boolean var77 = this.q.r0.m0(2, m4.X, m4.Y, p1);
        if (var77 != null && var77 != 0) {
            // jump to target [offset 5]
        }
        boolean var81 = this.q.r0.n0(13, 40, p1);
        if (var81 != null && var81 != 0) {
            // jump to target [offset 3]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 51]
        }
        d3.m(this.q.o0);
        String var89 = this.q.s0.a(p1);
        this.q.o0.q0.b(var89, "Invalid public event name. Event will not be logged (FE)");
        d3.k(this.q.r0);
        String var92 = j9.n(p1, 40, 1);
        if (p1 == null || p1 == 0) {
            // jump to target [offset 7]
        }
        int var96 = p1.length();
        j9.y(this.F0, 0, 0, "_ev", var92, 0);
        return;
        d3.l(this.q.u0);
        j6 var100 = this.q.u0.o(0);
        if (var100 == null || var100 == 0) {
            // jump to target [offset 11]
        }
        boolean var104 = p3.containsKey("_sc");
        if (var104 != null && var104 != 0) {
            // jump to target [offset 5]
        }
        var100.d = 1;
        if (0 == null || 0 == 0) {
            // jump to target [offset 6]
        }
        if (p6 != null && p6 != 0) {
            // jump to target [offset 4]
        }
        j9.b0(var100, p3, 0);
        boolean var116 = "am".equals(p0);
        boolean var117 = j9.I(p1);
        if (0 == null || 0 == 0) {
            // jump to target [offset 85]
        }
        // ... (416 additional opcodes)
    }

    public final void s(String p0, String p1, Object p2, boolean p3, long p4) {
        if (p3 == null || p3 == 0) {
            // jump to target [offset 12]
        }
        d3.k(this.q.r0);
        int var5 = this.q.r0.p0(p1);
        d3.k(this.q.r0);
        boolean var7 = this.q.r0.k0("user property", p1);
        if (var7 != null && var7 != 0) {
            // jump to target [offset 4]
        }
        boolean var11 = 6.m0("user property", o4.X, 0, p1);
        if (var11 != null && var11 != 0) {
            // jump to target [offset 5]
        }
        boolean var15 = 15.n0("user property", 24, p1);
        if (var15 != null && var15 != 0) {
            // jump to target [offset 3]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 37]
        }
        d3.k(this.q.r0);
        String var23 = j9.n(p1, 24, 1);
        if (p1 == null || p1 == 0) {
            // jump to target [offset 6]
        }
        int var27 = p1.length();
        d3.k(this.q.r0);
        j9.y(this.F0, 0, 0, "_ev", var23, var27);
        return;
        if (this.F0 != null && this.F0 != 0) {
            // jump to target [offset 5]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 84]
        }
        d3.k(0.r0);
        int var38 = 0.r0.v(0, 0);
        if (var38 == null || var38 == 0) {
            // jump to target [offset 43]
        }
        d3.k(0.r0);
        String var43 = j9.n(0, 24, 1);
        if ((0 instanceof String) != null && (0 instanceof String) != 0) {
            // jump to target [offset 6]
        }
        if ((0 instanceof CharSequence) == null || (0 instanceof CharSequence) == 0) {
            // jump to target [offset 10]
        }
        String var50 = 0.toString();
        int var51 = var50.length();
        d3.k(0.r0);
        j9.y(this.F0, 0, var38, "_ev", var43, var51);
        return;
        d3.k(0.r0);
        Object var56 = 0.r0.w(var38, 0);
        if (var56 == null || var56 == 0) {
            // jump to target [offset 20]
        }
        d3.m(var43.p0);
        new d5(this, this.F0, 0, var56, var43, this.F0);
        var43.p0.r(new d5(this, this.F0, 0, var56, var43, this.F0));
        return;
        d3.m(this.F0.p0);
        new d5(this, this.F0, 0, 0, var43, this.F0);
        this.F0.p0.r(new d5(this, this.F0, 0, 0, var43, this.F0));
        return;
    }

    public final void t(long p0, Object p1, String p2, String p3) {
        k.d(p2);
        k.d(p3);
        this.i();
        this.j();
        boolean var5 = "allow_personalized_ads".equals(p3);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 91]
        }
        if ((p1 instanceof String) == null || (p1 instanceof String) == 0) {
            // jump to target [offset 52]
        }
        boolean var12 = TextUtils.isEmpty(p1);
        if (var12 != null && var12 != 0) {
            // jump to target [offset 43]
        }
        String var16 = p1.toLowerCase(Locale.ENGLISH);
        boolean var17 = "false".equals(var16);
        if (1 == var17) {
            // jump to target [offset 5]
        }
        Long var21 = Long.valueOf(1L, r9);
        d3.k(this.q.n0);
        if (r10 != null && r10 != 0) {
            // jump to target [offset 4]
        }
        this.q.n0.v0.b("true");
        if (var21 != null && var21 != 0) {
            // jump to target [offset 15]
        }
        d3.k(this.q.n0);
        this.q.n0.v0.b("unset");
        d3.m(this.q.o0);
        this.q.o0.w0.c("Setting user property(FE)", "non_personalized_ads(_npa)", var21);
        boolean var34 = this.q.a();
        if (var34 != null && var34 != 0) {
            // jump to target [offset 15]
        }
        d3.m(this.q.o0);
        this.q.o0.w0.a("User property not set since app measurement is disabled");
        return;
        boolean var41 = this.q.h();
        if (var41 != null && var41 != 0) {
            // jump to target [offset 3]
        }
        return;
        new f9(this.q.o0.w0, r9, var21, "Setting user property(FE)", p2);
        k7 var47 = this.q.o();
        var47.i();
        var47.j();
        var47.u();
        o1 var51 = var47.q.n();
        Class var52 = var51.getClass();
        Parcel var53 = Parcel.obtain();
        g9.a(new f9(this.q.o0.w0, r9, var21, "Setting user property(FE)", p2), var53);
        byte[] var55 = var53.marshall();
        var53.recycle();
        if (var53 <= 131072) {
            // jump to target [offset 20]
        }
        d3.m(var51.q.o0);
        var51.q.o0.p0.a("User property too long for local database. Sending directly to service");
        boolean var62 = 0.p(1, var55);
        l9 var63 = var47.y(1);
        new u6(var47, var63, var62, new f9(this.q.o0.w0, r9, var21, "Setting user property(FE)", p2));
        var47.w(new u6(var47, var63, var62, new f9(this.q.o0.w0, r9, var21, "Setting user property(FE)", p2)));
        return;
    }

    public final void u() {
        this.i();
        this.j();
        boolean var3 = this.q.h();
        if (var3 != null && var3 != 0) {
            // jump to target [offset 4]
        }
        Class var7 = this.q.Z.q.getClass();
        Boolean var8 = this.q.Z.u("google_analytics_deferred_deep_link_enabled");
        if (var8 == null || var8 == 0) {
            // jump to target [offset 33]
        }
        boolean var12 = var8.booleanValue();
        if (var12 == null || var12 == 0) {
            // jump to target [offset 27]
        }
        d3.m(this.q.o0);
        this.q.o0.v0.a("Deferred Deep Link feature enabled.");
        d3.m(this.q.p0);
        new w5(this);
        this.q.p0.r(new w5(this));
        k7 var21 = this.q.o();
        var21.i();
        var21.j();
        l9 var24 = var21.y(1);
        var21.u();
        boolean var26 = var21.q.Z.s(0, a1.d1);
        o1 var27 = var21.q.n();
        boolean var28 = var27.p(3, new byte[0]);
        new n3(var21, var24, 1);
        var21.w(new n3(var21, var24, 1));
        this.B0 = 0;
        d3.k(this.q.n0);
        this.q.n0.i();
        SharedPreferences var34 = this.q.n0.m();
        String var35 = var34.getString("previous_os_version", 0);
        b0 var36 = this.q.n0.q.p();
        var36.k();
        boolean var38 = TextUtils.isEmpty(Build$VERSION.RELEASE);
        if (var38 != null && var38 != 0) {
            // jump to target [offset 22]
        }
        boolean var42 = Build$VERSION.RELEASE.equals(var35);
        if (var42 != null && var42 != 0) {
            // jump to target [offset 16]
        }
        SharedPreferences var46 = this.q.n0.m();
        SharedPreferences$Editor var47 = var46.edit();
        SharedPreferences$Editor var48 = var47.putString("previous_os_version", Build$VERSION.RELEASE);
        var47.apply();
        boolean var50 = TextUtils.isEmpty(var35);
        if (var50 != null && var50 != 0) {
            // jump to target [offset 32]
        }
        b0 var54 = this.q.p();
        var54.k();
        boolean var56 = var35.equals(Build$VERSION.RELEASE);
        if (var56 != null && var56 != 0) {
            // jump to target [offset 19]
        }
        new Bundle();
        new Bundle().putString("_po", var35);
        this.p("auto", "_ou", new Bundle());
        return;
    }

    public final void v(Bundle p0, long p1) {
        k.g(p0);
        new Bundle(p0);
        String var3 = new Bundle(p0).getString("app_id");
        boolean var4 = TextUtils.isEmpty(var3);
        if (var4 != null && var4 != 0) {
            // jump to target [offset 14]
        }
        d3.m(this.q.o0);
        this.q.o0.r0.a("Package name should be null when calling setConditionalUserProperty");
        new Bundle(p0).remove("app_id");
        Object var11 = k0.k(new Bundle(p0), "app_id", String.class, 0);
        Object var12 = k0.k(new Bundle(p0), "origin", String.class, 0);
        Object var13 = k0.k(new Bundle(p0), "name", String.class, 0);
        Object var14 = k0.k(new Bundle(p0), "value", Object.class, 0);
        Object var15 = k0.k(new Bundle(p0), "trigger_event_name", String.class, 0);
        Long var16 = Long.valueOf(0L, r8);
        Object var17 = k0.k(new Bundle(p0), "trigger_timeout", Long.class, var16);
        Object var18 = k0.k(new Bundle(p0), "timed_out_event_name", String.class, 0);
        Object var19 = k0.k(new Bundle(p0), "timed_out_event_params", Bundle.class, 0);
        Object var20 = k0.k(new Bundle(p0), "triggered_event_name", String.class, 0);
        Object var21 = k0.k(new Bundle(p0), "triggered_event_params", Bundle.class, 0);
        Object var22 = k0.k(new Bundle(p0), "time_to_live", Long.class, var16);
        Object var23 = k0.k(new Bundle(p0), "expired_event_name", String.class, 0);
        Object var24 = k0.k(new Bundle(p0), "expired_event_params", Bundle.class, 0);
        String var25 = new Bundle(p0).getString("name");
        k.d(var25);
        String var27 = new Bundle(p0).getString("origin");
        k.d(var27);
        Object var29 = new Bundle(p0).get("value");
        k.g(var29);
        new Bundle(p0).putLong("creation_timestamp", p1, r15);
        String var32 = new Bundle(p0).getString("name");
        Object var33 = new Bundle(p0).get("value");
        d3.k(this.q.r0);
        int var35 = this.q.r0.p0(var32);
        if (var35 != null && var35 != 0) {
            // jump to target [offset 145]
        }
        d3.k(this.q.r0);
        int var40 = this.q.r0.v(var33, var32);
        if (var40 != null && var40 != 0) {
            // jump to target [offset 121]
        }
        Object var44 = this.q.r0.w(var33, var32);
        if (var44 != null && var44 != 0) {
            // jump to target [offset 17]
        }
        d3.m(this.q.o0);
        String var49 = this.q.s0.c(var32);
        this.q.o0.o0.c("Unable to normalize conditional user property value", var49, var33);
        return;
        k0.j(new Bundle(p0), this.q.o0.o0);
        long var53 = new Bundle(p0).getLong("trigger_timeout");
        String var54 = new Bundle(p0).getString("trigger_event_name");
        boolean var55 = TextUtils.isEmpty(var54);
        if (var55 != null && var55 != 0) {
            // jump to target [offset 29]
        }
        if (var55 > 0) {
            // jump to target [offset 6]
        }
        if (var55 >= 0) {
            // jump to target [offset 21]
        }
        d3.m(this.q.o0);
        String var66 = this.q.s0.c(var49);
        Long var67 = Long.valueOf(var53, this.q.o0.o0);
        this.q.o0.o0.c("Invalid conditional user property timeout", var66, var67);
        return;
        long var70 = new Bundle(p0).getLong("time_to_live");
        if (var55 > 0) {
            // jump to target [offset 22]
        }
        if (var55 >= 0) {
            // jump to target [offset 3]
        }
        d3.m(this.q.o0.o0.p0);
        new a3(this, new Bundle(p0), 1);
        this.q.o0.o0.p0.r(new a3(this, new Bundle(p0), 1));
        return;
        d3.m(this.q.o0);
        String var82 = this.q.s0.c(this.q.o0.o0.p0);
        Long var83 = Long.valueOf(new a3(this, new Bundle(p0), 1), 1);
        this.q.o0.o0.c("Invalid conditional user property time to live", var82, var83);
        return;
        d3.m(this.q.o0);
        String var87 = this.q.s0.c(var82);
        this.q.o0.o0.c("Invalid conditional user property value", var87, var83);
        return;
        d3.m(this.q.o0);
        String var91 = this.q.s0.c(var87);
        this.q.o0.o0.b(var91, "Invalid conditional user property name");
        return;
    }

    public final void w(String p0, String p1, Bundle p2) {
        Class var1 = this.q.t0.getClass();
        long var2 = System.currentTimeMillis();
        k.d(p0);
        new Bundle();
        new Bundle().putString("name", p0);
        new Bundle().putLong("creation_timestamp", var2, r2);
        if (p1 == null || p1 == 0) {
            // jump to target [offset 12]
        }
        new Bundle().putString("expired_event_name", p1);
        new Bundle().putBundle("expired_event_params", p2);
        d3.m(this.q.p0);
        new b3(this, new Bundle(), 1);
        this.q.p0.r(new b3(this, new Bundle(), 1));
        return;
    }

    public final void x(l4 p0, long p1, boolean p2) {
        this.i();
        this.j();
        d3.k(this.q.n0);
        l4 var4 = this.q.n0.p();
        if (r6 > 0) {
            // jump to target [offset 22]
        }
        boolean var8 = l4.l(var4.b, p0.b);
        if (var8 != null && var8 != 0) {
            // jump to target [offset 3]
        }
        d3.m(this.q.o0);
        this.q.o0.u0.b(p0, "Dropped out-of-date consent setting, proposed settings");
        return;
        d3.k(this.q.n0);
        this.q.n0.i();
        SharedPreferences var17 = this.q.n0.m();
        int var18 = var17.getInt("consent_source", 100);
        boolean var19 = l4.l(p0.b, var18);
        if (var19 == null || var19 == 0) {
            // jump to target [offset 111]
        }
        SharedPreferences var23 = this.q.n0.m();
        SharedPreferences$Editor var24 = var23.edit();
        String var25 = p0.g();
        SharedPreferences$Editor var26 = var24.putString("consent_settings", var25);
        SharedPreferences$Editor var27 = var24.putInt("consent_source", p0.b);
        var24.apply();
        d3.m(this.q.o0);
        this.q.o0.w0.b(p0, "Setting storage consent(FE)");
        this.z0 = this.q.o0.u0;
        k7 var32 = this.q.o();
        boolean var33 = var32.s();
        if (var33 == null || var33 == 0) {
            // jump to target [offset 22]
        }
        k7 var37 = this.q.o();
        var37.i();
        var37.j();
        new c2(var37, 1);
        var37.w(new c2(var37, 1));
        k7 var42 = this.q.o();
        var42.i();
        var42.j();
        boolean var45 = var42.r();
        if (var45 == null || var45 == 0) {
            // jump to target [offset 15]
        }
        l9 var49 = var42.y(0);
        new f3(var42, var49);
        var42.w(new f3(var42, var49));
        if (p2 == null || p2 == 0) {
            // jump to target [offset 14]
        }
        k7 var55 = this.q.o();
        new AtomicReference();
        var55.m(new AtomicReference());
        return;
        d3.m(this.q.o0);
        Integer var60 = Integer.valueOf(this.q.o0.w0);
        this.q.o0.u0.b(var60, "Lower precedence consent source ignored, proposed source");
        return;
    }

    public final void y(Boolean p0, boolean p1) {
        this.i();
        this.j();
        d3.m(this.q.o0);
        this.q.o0.v0.b(p0, "Setting app measurement enabled (FE)");
        d3.k(this.q.n0);
        this.q.n0.i();
        SharedPreferences var7 = this.q.n0.m();
        SharedPreferences$Editor var8 = var7.edit();
        if (p0 == null || p0 == 0) {
            // jump to target [offset 10]
        }
        boolean var12 = p0.booleanValue();
        SharedPreferences$Editor var13 = var8.putBoolean("measurement_enabled", var12);
        SharedPreferences$Editor var14 = var8.remove("measurement_enabled");
        var8.apply();
        if (p1 == null || p1 == 0) {
            // jump to target [offset 31]
        }
        this.q.n0.i();
        SharedPreferences var20 = this.q.n0.m();
        SharedPreferences$Editor var21 = var20.edit();
        if (p0 == null || p0 == 0) {
            // jump to target [offset 10]
        }
        boolean var25 = p0.booleanValue();
        SharedPreferences$Editor var26 = var21.putBoolean("measurement_enabled_from_api", var25);
        SharedPreferences$Editor var27 = var21.remove("measurement_enabled_from_api");
        var21.apply();
        d3.m(this.q.p0);
        this.q.p0.i();
        if (this.q.I0 != null && this.q.I0 != 0) {
            // jump to target [offset 12]
        }
        if (p0 == null || p0 == 0) {
            // jump to target [offset 9]
        }
        boolean var37 = p0.booleanValue();
        if (var37 != null && var37 != 0) {
            // jump to target [offset 3]
        }
        return;
        this.z();
        return;
    }

    public final void z() {
        this.i();
        d3.k(this.q.n0);
        String var3 = this.q.n0.v0.a();
        if (var3 == null || var3 == 0) {
            // jump to target [offset 59]
        }
        boolean var7 = "unset".equals(var3);
        if (var7 == null || var7 == 0) {
            // jump to target [offset 19]
        }
        Class var11 = this.q.t0.getClass();
        long var12 = System.currentTimeMillis();
        this.t(var12, this.q.t0, 0, "app", "_npa");
        boolean var14 = "true".equals(var12);
        if (1 == var14) {
            // jump to target [offset 5]
        }
        Long var18 = Long.valueOf(1L, var12);
        Class var19 = this.q.t0.getClass();
        long var20 = System.currentTimeMillis();
        this.t(var20, this.q.t0, var18, "app", "_npa");
        boolean var22 = this.q.a();
        if (var22 == null || var22 == 0) {
            // jump to target [offset 44]
        }
        if (this.B0 == null || this.B0 == 0) {
            // jump to target [offset 40]
        }
        d3.m(this.q.o0);
        this.q.o0.v0.a("Recording app launch after enabling measurement for the first time (FE)");
        this.u();
        d3.l(this.q.q0);
        this.q.q0.n0.a();
        d3.m(this.q.p0);
        new y4(this, 0);
        this.q.p0.r(new y4(this, 0));
        return;
        d3.m(this.q.o0);
        this.q.o0.v0.a("Updating Scion state (FE)");
        k7 var40 = this.q.o();
        var40.i();
        var40.j();
        l9 var43 = var40.y(1);
        new a7(var40, var43);
        var40.w(new a7(var40, var43));
        return;
    }
}
