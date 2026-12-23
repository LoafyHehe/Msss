// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.k7 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.content.ComponentName;
import android.os.Bundle;
import ax.jc.a;
import java.util.ArrayList;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicReference;

public final class k7 extends d1 {

    public final j7 Y;
    public e1 Z;
    public Boolean n0;
    public final e5 o0;
    public ScheduledExecutorService p0;
    public final b8 q0;
    public final ArrayList r0;
    public final z6 s0;

    public k7(d3 p0) {
        new d1(p0);
        new ArrayList();
        new d1(p0).r0 = new ArrayList();
        new b8(p0.t0);
        new d1(p0).q0 = new b8(p0.t0);
        new j7(new d1(p0));
        new d1(p0).Y = new j7(new d1(p0));
        new e5(new d1(p0), p0, 1);
        new d1(p0).o0 = new e5(new d1(p0), p0, 1);
        new z6(new d1(p0), p0);
        new d1(p0).s0 = new z6(new d1(p0), p0);
        return;
    }

    public final void A(e1 p0, a p1, l9 p2) {
        this.i();
        this.j();
        this.u();
        if (0 >= 1001) {
            // jump to target [offset 1678]
        }
        if (100 != 100) {
            // jump to target [offset 1676]
        }
        new ArrayList();
        o1 var11 = this.q.n();
        var11.i();
        if (var11.Z == null || var11.Z == 0) {
            // jump to target [offset 12]
        }
        new ArrayList();
        File var17 = var11.q.q.getDatabasePath("google_app_measurement_local.db");
        boolean var18 = var17.exists();
        if (var18 == null || var18 == 0) {
            // jump to target [offset 1050]
        }
        if (0 >= 5) {
            // jump to target [offset 1026]
        }
        SQLiteDatabase var25 = var11.o();
        if (var25 != null && var25 != 0) {
            // jump to target [offset 57]
        }
        var11.Z = 1;
        "type".beginTransaction();
        Cursor var31 = "type".query("messages", void, "type=?", void, 0, 0, "rowid desc", "1");
        boolean var32 = var31.moveToFirst();
        if (var32 == null || var32 == 0) {
            // jump to target [offset 38]
        }
        long var36 = var31.getLong(0);
        var31.close();
        var31.close();
        if (var32 == null || var32 == 0) {
            // jump to target [offset 20]
        }
        String var42 = String.valueOf(-1L, "entry");
        array[idx] = var42;
        boolean var44 = var11.q.Z.s(0, a1.d1);
        if (var44 == null || var44 == 0) {
            // jump to target [offset 32]
        }
        array[idx] = "rowid";
        array[idx] = "type";
        array[idx] = "entry";
        array[idx] = "app_version";
        array[idx] = "app_version_int";
        String var53 = Integer.toString(100);
        Cursor var54 = "type".query("messages", new String[5], 0, 0, 0, 0, "rowid asc", var53);
        boolean var55 = var54.moveToNext();
        if (var55 == null || var55 == 0) {
            // jump to target [offset 448]
        }
        long var59 = var54.getLong(0);
        int var60 = var54.getInt(1);
        byte[] var61 = var54.getBlob(2);
        boolean var62 = var11.q.Z.s(0, a1.d1);
        if (var62 == null || var62 == 0) {
            // jump to target [offset 49]
        }
        String var66 = var54.getString(3);
        long var67 = var54.getLong(4);
        if (var60 != null && var60 != 0) {
            // jump to target [offset 69]
        }
        Parcel var71 = Parcel.obtain();
        var71.unmarshall(var61, 0, var60);
        var71.setDataPosition(0);
        Object var74 = h0.CREATOR.createFromParcel(var71);
        var71.recycle();
        if (var74 == null || var74 == 0) {
            // jump to target [offset 10]
        }
        new n1(var74, 0, 0L, var54);
        boolean var80 = new ArrayList().add(new n1(var74, 0, 0L, var54));
        d3.m(var11.q.o0);
        var11.q.o0.o0.a("Failed to load event from local database");
        var71.recycle();
        var71.recycle();
        throw var11.q.o0.o0;
        if (var11.q.o0.o0 != 1) {
            // jump to target [offset 59]
        }
        Parcel var89 = Parcel.obtain();
        var89.unmarshall(var61, 0, var11.q.o0.o0);
        var89.setDataPosition(0);
        Object var92 = f9.CREATOR.createFromParcel(var89);
        var89.recycle();
        d3.m(var11.q.o0);
        var11.q.o0.o0.a("Failed to load user property from local database");
        var89.recycle();
        if (0 == null || 0 == 0) {
            // jump to target [offset -79]
        }
        new n1(0, 0, 0L, 3);
        boolean var101 = new ArrayList().add(new n1(0, 0, 0L, 3));
        new n1(0, 0, 0L, 3).recycle();
        throw 0;
        if (0 != 2) {
            // jump to target [offset 60]
        }
        Parcel var107 = Parcel.obtain();
        var107.unmarshall(var61, 0, 0);
        var107.setDataPosition(0);
        Object var110 = h.CREATOR.createFromParcel(var107);
        var107.recycle();
        d3.m(var11.q.o0);
        var11.q.o0.o0.a("Failed to load conditional user property from local database");
        var107.recycle();
        if (0 == null || 0 == 0) {
            // jump to target [offset -139]
        }
        new n1(0, 0, 0L, 3);
        boolean var119 = new ArrayList().add(new n1(0, 0, 0L, 3));
        var107.recycle();
        // ... (580 additional opcodes)
    }

    public final void B(h p0) {
        this.i();
        this.j();
        Class var3 = this.q.getClass();
        o1 var4 = this.q.n();
        d3.k(var4.q.r0);
        byte[] var6 = j9.O(p0);
        if (r3 <= 131072) {
            // jump to target [offset 16]
        }
        d3.m(var4.q.o0);
        var4.q.o0.p0.a("Conditional user property too long for local database. Sending directly to service");
        boolean var12 = 0.p(2, var6);
        new h(p0);
        l9 var14 = this.y(1);
        new c7(this, var14, var12, new h(p0));
        this.w(new c7(this, var14, var12, new h(p0)));
        return;
    }

    public final boolean l() {
        return 0;
    }

    public final void m(AtomicReference p0) {
        this.i();
        this.j();
        l9 var3 = this.y(0);
        new v6(this, p0, var3);
        this.w(new v6(this, p0, var3));
        return;
    }

    public final void n(Bundle p0) {
        this.i();
        this.j();
        new f0(p0);
        this.u();
        boolean var5 = this.q.Z.s(0, a1.d1);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 61]
        }
        o1 var9 = this.q.n();
        d3.k(var9.q.r0);
        byte[] var11 = j9.O(new f0(p0));
        if (var11 != null && var11 != 0) {
            // jump to target [offset 14]
        }
        d3.m(var9.q.o0);
        var9.q.o0.p0.a("Null default event parameters; not writing to database");
        if (r5 <= 131072) {
            // jump to target [offset 13]
        }
        d3.m("Null default event parameters; not writing to database");
        "Null default event parameters; not writing to database".p0.a("Default event parameters too long for local database. Sending directly to service");
        boolean var22 = "Null default event parameters; not writing to database".p0.p(4, var11);
        if (var22 == null || var22 == 0) {
            // jump to target [offset 5]
        }
        l9 var26 = this.y(0);
        new x6(this, var26, 0, new f0(p0), p0);
        this.w(new x6(this, var26, 0, new f0(p0), p0));
        return;
    }

    public final void o() {
        this.i();
        this.j();
        boolean var3 = this.z();
        if (var3 == null || var3 == 0) {
            // jump to target [offset 4]
        }
        boolean var7 = this.p();
        if (var7 != null && var7 != 0) {
            // jump to target [offset 158]
        }
        boolean var11 = this.q.Z.l();
        if (var11 != null && var11 != 0) {
            // jump to target [offset 145]
        }
        PackageManager var15 = this.q.q.getPackageManager();
        new Intent();
        Intent var17 = new Intent().setClassName(this.q.q, "com.google.android.gms.measurement.AppMeasurementService");
        List var18 = var15.queryIntentServices(var17, 65536);
        if (var18 == null || var18 == 0) {
            // jump to target [offset 106]
        }
        boolean var22 = var18.isEmpty();
        if (var22 != null && var22 != 0) {
            // jump to target [offset 100]
        }
        new Intent("com.google.android.gms.measurement.START");
        new ComponentName(this.q.q, "com.google.android.gms.measurement.AppMeasurementService");
        Intent var28 = new Intent("com.google.android.gms.measurement.START").setComponent(new ComponentName(this.q.q, "com.google.android.gms.measurement.AppMeasurementService"));
        this.Y.Y.i();
        a var30 = a.a();
        if (this.Y.q == null || this.Y.q == 0) {
            // jump to target [offset 18]
        }
        d3.m(this.Y.Y.q.o0);
        this.Y.Y.q.o0.w0.a("Connection attempt already in progress");
        return;
        d3.m(this.Y.Y.q.o0);
        this.Y.Y.q.o0.w0.a("Using local app measurement service");
        this.Y.q = 1;
        Class var40 = this.Y.Y.q.q.getClass();
        String var41 = var40.getName();
        boolean var42 = "Connection attempt already in progress".c(this.Y.Y.q.q, var41, new Intent("com.google.android.gms.measurement.START"), this.Y.Y.Y, 129, 0);
        return;
        throw var40;
        d3.m(var40.o0);
        var40.o0.o0.a("Unable to use remote or local measurement implementation. Please register the AppMeasurementService service in the app manifest");
        return;
        this.Y.a();
        return;
    }

    public final boolean p() {
        this.i();
        this.j();
        if (this.n0 != null && this.n0 != 0) {
            // jump to target [offset 292]
        }
        this.i();
        this.j();
        d3.k(this.q.n0);
        this.q.n0.i();
        SharedPreferences var10 = this.q.n0.m();
        boolean var11 = var10.contains("use_service");
        if (var11 != null && var11 != 0) {
            // jump to target [offset 4]
        }
        SharedPreferences var15 = 0.m();
        boolean var16 = var15.getBoolean("use_service", 0);
        Boolean var17 = Boolean.valueOf(var16);
        if (var17 == null || var17 == 0) {
            // jump to target [offset 10]
        }
        boolean var21 = var17.booleanValue();
        if (var21 == null || var21 == 0) {
            // jump to target [offset 4]
        }
        l1 var25 = this.q.q();
        var25.j();
        if (var25.v0 != 1) {
            // jump to target [offset 5]
        }
        d3.m(this.q.o0);
        this.q.o0.w0.a("Checking service availability");
        d3.k(this.q.r0);
        int var33 = g.b.b(this.q.r0.q.q, 12451000);
        if (var33 == null || var33 == 0) {
            // jump to target [offset 116]
        }
        if (var33 == 1) {
            // jump to target [offset 101]
        }
        if (var33 == 2) {
            // jump to target [offset 66]
        }
        if (var33 == 3) {
            // jump to target [offset 50]
        }
        if (var33 == 9) {
            // jump to target [offset 33]
        }
        if (var33 == 18) {
            // jump to target [offset 18]
        }
        d3.m(this.q.o0);
        Integer var53 = Integer.valueOf(var33);
        this.q.o0.r0.b(var53, "Unexpected service status");
        d3.m(this.q.o0.r0);
        this.q.o0.r0.r0.a("Service updating");
        d3.m(this.q.o0.r0.r0);
        this.q.o0.r0.r0.r0.a("Service invalid");
        d3.m(this.q.o0);
        this.q.o0.r0.a("Service disabled");
        d3.m(this.q.o0);
        this.q.o0.v0.a("Service container out of date");
        d3.k(this.q.r0);
        int var64 = this.q.r0.Q();
        if (var64 >= 17443) {
            // jump to target [offset 3]
        }
        if (this.q.o0.r0 != null && this.q.o0.r0 != 0) {
            // jump to target [offset 3]
        }
        d3.m(this.q.o0);
        this.q.o0.w0.a("Service missing");
        d3.m(this.q.o0);
        this.q.o0.w0.a("Service available");
        if ("Service available" != null && "Service available" != 0) {
            // jump to target [offset 23]
        }
        boolean var78 = this.q.Z.l();
        if (var78 == null || var78 == 0) {
            // jump to target [offset 15]
        }
        d3.m(this.q.o0);
        this.q.o0.o0.a("No way to upload. Consider using the full version of Analytics");
        if (0 == null || 0 == 0) {
            // jump to target [offset 24]
        }
        d3.k(this.q.o0.o0.n0);
        this.q.o0.o0.n0.i();
        SharedPreferences var89 = this.q.o0.o0.n0.m();
        SharedPreferences$Editor var90 = var89.edit();
        SharedPreferences$Editor var91 = var90.putBoolean("use_service", "Service available");
        var90.apply();
        Boolean var93 = Boolean.valueOf("Service available");
        this.n0 = var93;
        boolean var95 = this.n0.booleanValue();
        return var95;
    }

    public final void q() {
        this.i();
        this.j();
        if (this.Y.X == null || this.Y.X == 0) {
            // jump to target [offset 23]
        }
        boolean var6 = this.Y.X.a();
        if (var6 != null && var6 != 0) {
            // jump to target [offset 10]
        }
        boolean var10 = this.Y.X.f();
        if (var10 == null || var10 == 0) {
            // jump to target [offset 7]
        }
        this.Y.X.b();
        this.Y.X = 0;
        a var16 = a.a();
        var16.b(this.q.q, this.Y);
        this.Z = 0;
        return;
    }

    public final boolean r() {
        this.i();
        this.j();
        boolean var3 = this.p();
        if (var3 == null || var3 == 0) {
            // jump to target [offset 33]
        }
        d3.k(this.q.r0);
        int var8 = this.q.r0.Q();
        Object var9 = a1.K0.a(0);
        int var10 = var9.intValue();
        if (var8 < var10) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    public final boolean s() {
        this.i();
        this.j();
        boolean var3 = this.p();
        if (var3 == null || var3 == 0) {
            // jump to target [offset 23]
        }
        d3.k(this.q.r0);
        int var8 = this.q.r0.Q();
        if (var8 < 241200) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    public final void t(ComponentName p0) {
        this.i();
        if (this.Z == null || this.Z == 0) {
            // jump to target [offset 27]
        }
        this.Z = 0;
        d3.m(this.q.o0);
        this.q.o0.w0.b(p0, "Disconnected from device MeasurementService");
        this.i();
        this.o();
        return;
    }

    public final void u() {
        Class var1 = this.q.getClass();
        return;
    }

    public final void v() {
        this.i();
        Class var2 = this.q0.getClass();
        long var3 = SystemClock.elapsedRealtime();
        this.q0.a = var3;
        Object var5 = a1.Z.a(0);
        long var6 = var5.longValue();
        this.o0.b(var6, 0);
        return;
    }

    public final void w(Runnable p0) {
        this.i();
        boolean var2 = this.z();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 6]
        }
        p0.run();
        return;
        int var8 = this.r0.size();
        if (r6 < 0) {
            // jump to target [offset 15]
        }
        d3.m(this.q.o0);
        this.q.o0.o0.a("Discarding data. Max runnable queue size reached");
        return;
        boolean var15 = "Discarding data. Max runnable queue size reached".add(this.q.o0.o0);
        this.s0.b(60000L, var8);
        this.o();
        return;
    }

    public final void x() {
        this.i();
        d3.m(this.q.o0);
        int var3 = this.r0.size();
        Integer var4 = Integer.valueOf(var3);
        this.q.o0.w0.b(var4, "Processing queued up service tasks");
        int var6 = this.r0.size();
        if (0 >= var6) {
            // jump to target [offset 28]
        }
        Object var10 = this.r0.get(0);
        var10.run();
        d3.m(this.q.o0);
        this.q.o0.o0.b(var10, "Task exception while flushing queue");
        this.r0.clear();
        this.s0.c();
        return;
    }

    public final l9 y(boolean p0) {
        Class var1 = this.q.getClass();
        l1 var2 = this.q.q();
        if (p0 == null || p0 == 0) {
            // jump to target [offset 180]
        }
        d3.m(this.q.o0);
        d3.k(this.q.o0.q.n0);
        if (this.q.o0.q.n0.n0 != null && this.q.o0.q.n0.n0 != 0) {
            // jump to target [offset 4]
        }
        d3.k(this.q.o0.q.n0);
        this.q.o0.q.n0.n0.b.i();
        this.q.o0.q.n0.n0.b.i();
        SharedPreferences var14 = this.q.o0.q.n0.n0.b.m();
        long var15 = var14.getLong("health_monitor:start", 0L, r6);
        if (r7 != null && r7 != 0) {
            // jump to target [offset 7]
        }
        this.q.o0.q.n0.n0.a();
        Class var20 = this.q.o0.q.n0.n0.b.q.t0.getClass();
        long var21 = System.currentTimeMillis();
        long var22 = Math.abs(0L, "health_monitor:start");
        if (r9 >= 0) {
            // jump to target [offset 4]
        }
        if (r9 <= 0) {
            // jump to target [offset 6]
        }
        0.a();
        SharedPreferences var30 = this.q.o0.q.n0.n0.b.m();
        String var31 = var30.getString("health_monitor:value", 0);
        SharedPreferences var32 = this.q.o0.q.n0.n0.b.m();
        long var33 = var32.getLong("health_monitor:count", 0L, r6);
        0.a();
        if (var31 == null || var31 == 0) {
            // jump to target [offset 17]
        }
        if (0 > 0) {
            // jump to target [offset 3]
        }
        Long var41 = Long.valueOf(var33, r8);
        new Pair(var31, var41);
        if (k2.I0 == null || k2.I0 == 0) {
            // jump to target [offset 43]
        }
        if (k2.I0 != k2.I0) {
            // jump to target [offset 3]
        }
        String var49 = String.valueOf(k2.I0.second);
        int var50 = var49.length();
        String var51 = String.valueOf(k2.I0.first);
        int var52 = var51.length();
        new StringBuilder(var50);
        String var54 = a0.c(new StringBuilder(var50), var49, ":", k2.I0.first);
        l9 var55 = var2.m(var54);
        return var55;
    }

    public final boolean z() {
        this.i();
        this.j();
        if (this.Z == null || this.Z == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }
}
