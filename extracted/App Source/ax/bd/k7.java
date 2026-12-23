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
        super(p0);
        ArrayList var1 = new ArrayList();
        this.r0 = var1;
        b8 var2 = new b8(p0.t0);
        this.q0 = var2;
        j7 var3 = new j7(this);
        this.Y = var3;
        e5 var4 = new e5(this, p0, 1);
        this.o0 = var4;
        z6 var5 = new z6(this, p0);
        this.s0 = var5;
        return;
    }

    public final void A(e1 p0, a p1, l9 p2) {
        this.i();
        this.j();
        this.u();
        if (0 < 1001) {
            if (100 == 100) {
                ArrayList var1 = new ArrayList();
                o1 var2 = this.q.n();
                var2.i();
                if (var2.Z) {
                } else {
                    ArrayList var3 = new ArrayList();
                    File var4 = var2.q.q.getDatabasePath("google_app_measurement_local.db");
                    boolean var5 = var4.exists();
                    if (var5) {
                        if (0 < 5) {
                            SQLiteDatabase var6 = var2.o();
                            if (var6 == null) {
                                var2.Z = true;
                                continue;
                            } else {
                                var6.beginTransaction();
                                Cursor var10 = var6.query("messages", void, "type=?", void, null, null, "rowid desc", "1");
                                boolean var11 = var10.moveToFirst();
                                if (!var11) { break; }
                                long var12 = var10.getLong(0);
                                var10.close();
                                continue;
                                continue;
                                continue;
                                var10.close();
                                if (!var11) { break; }
                                String var16 = String.valueOf(-1L, void);
                                new String[1][0] = var16;
                                boolean var17 = var2.q.Z.s(null, a1.d1);
                                if (!var17) { break; }
                                new String[5][0] = "rowid";
                                new String[5][1] = "type";
                                new String[5][2] = "entry";
                                new String[5][3] = "app_version";
                                new String[5][4] = "app_version_int";
                                continue;
                                continue;
                                continue;
                                String var20 = Integer.toString(100);
                                Cursor var21 = var6.query("messages", new String[5], null, null, null, null, "rowid asc", var20);
                                boolean var22 = var21.moveToNext();
                                if (!var22) { break; }
                                long var23 = var21.getLong(0);
                                int var24 = var21.getInt(1);
                                byte[] var25 = var21.getBlob(2);
                                boolean var26 = var2.q.Z.s(null, a1.d1);
                                if (!var26) { break; }
                                String var27 = var21.getString(3);
                                long var28 = var21.getLong(4);
                                if (var24 != 0) { break; }
                                Parcel var32 = Parcel.obtain();
                                var32.unmarshall(var25, 0, var25.length);
                                var32.setDataPosition(0);
                                Object var33 = h0.CREATOR.createFromParcel(var32);
                                var32.recycle();
                                if (var33 == null) { break; }
                                n1 var34 = new n1(var33, null, 0L, var21);
                                boolean var35 = var3.add(var34);
                                continue;
                                continue;
                                continue;
                                d3.m(var2.q.o0);
                                var2.q.o0.o0.a("Failed to load event from local database");
                                var32.recycle();
                                continue;
                                var32.recycle();
                                throw var39;
                                if (var24 != 1) { break; }
                                Parcel var40 = Parcel.obtain();
                                var40.unmarshall(var25, 0, var25.length);
                                var40.setDataPosition(0);
                                Object var41 = f9.CREATOR.createFromParcel(var40);
                                var40.recycle();
                                d3.m(var2.q.o0);
                                var2.q.o0.o0.a("Failed to load user property from local database");
                                var40.recycle();
                                if (var41 == null) { continue; }
                                n1 var43 = new n1(var41, null, 0L, var21);
                                boolean var44 = var3.add(var43);
                                continue;
                                var40.recycle();
                                throw var42;
                                if (var24 != 2) { break; }
                                Parcel var45 = Parcel.obtain();
                                var45.unmarshall(var25, 0, var25.length);
                                var45.setDataPosition(0);
                                Object var46 = h.CREATOR.createFromParcel(var45);
                                var45.recycle();
                                d3.m(var2.q.o0);
                                var2.q.o0.o0.a("Failed to load conditional user property from local database");
                                var45.recycle();
                                if (var46 == null) { continue; }
                                n1 var48 = new n1(var46, null, 0L, var21);
                                boolean var49 = var3.add(var48);
                                continue;
                                var45.recycle();
                                throw var47;
                                if (var24 != 4) { break; }
                                Parcel var50 = Parcel.obtain();
                                var50.unmarshall(var25, 0, var25.length);
                                var50.setDataPosition(0);
                                Object var51 = f0.CREATOR.createFromParcel(var50);
                                var50.recycle();
                                d3.m(var2.q.o0);
                                var2.q.o0.o0.a("Failed to load default event parameters from local database");
                                var6.recycle();
                                if (var51 == null) { continue; }
                                n1 var56 = new n1(var51, null, 0L, var21);
                                boolean var57 = var3.add(var56);
                                continue;
                                var6.recycle();
                                throw var54;
                                continue;
                                continue;
                                continue;
                                if (var24 != 3) { break; }
                                d3.m(var2.q.o0);
                                var2.q.o0.w0.a("Skipping app launch break");
                                d3.m(var2.q.o0);
                                var2.q.o0.o0.a("Unknown record type in local database");
                                continue;
                                continue;
                                continue;
                                continue;
                                continue;
                                continue;
                                continue;
                                continue;
                                continue;
                                continue;
                                String var66 = Long.toString(-1L, r36);
                                int var67 = var6.delete("messages", "rowid <= ?", var66);
                                int var68 = var3.size();
                                if (var67 >= var68) { break; }
                                d3.m(var2.q.o0);
                                var2.q.o0.o0.a("Fewer entries removed from local database than expected");
                                var6.setTransactionSuccessful();
                                var6.endTransaction();
                                var21.close();
                                var6.close();
                                continue;
                                continue;
                                continue;
                                continue;
                                continue;
                                continue;
                                continue;
                                if (var10 == null) { break; }
                                var10.close();
                                throw var15;
                            }
                            continue;
                            continue;
                            if (var6 != null) {
                                boolean var84 = var6.inTransaction();
                                if (!var84) { break; }
                                var6.endTransaction();
                            }
                            d3.m(var2.q.o0);
                            var2.q.o0.o0.b(var30, "Error reading entries from local database");
                            var2.Z = true;
                            if (var21 != null) {
                                var21.close();
                            }
                            if (var6 != null) {
                                continue;
                                SystemClock.sleep(var28, var21);
                                if (var21 == null) { break; }
                                var21.close();
                                if (var6 == null) { break; }
                                var6.close();
                                continue;
                                continue;
                                d3.m(var2.q.o0);
                                var2.q.o0.o0.b(var31, "Error reading entries from local database");
                                var2.Z = true;
                                if (var21 == null) { break; }
                                var21.close();
                                if (var6 == null) { break; }
                                continue;
                            }
                            continue;
                            if (var21 != null) {
                                var21.close();
                            }
                            if (var6 != null) {
                                var6.close();
                            }
                            throw var29;
                        }
                        d3.m(var2.q.o0);
                        var2.q.o0.r0.a("Failed to read events from database in reasonable time");
                        continue;
                    }
                }
                if (var3 != null) {
                    boolean var87 = var1.addAll(var3);
                    int var88 = var3.size();
                } else {
                }
                if (p1 != null) {
                    if (0 < 100) {
                        n1 var89 = new n1(p1, p2.Y, p2.s0, this.q.o0);
                        boolean var90 = var1.add(var89);
                    }
                }
                boolean var91 = this.q.Z.s(null, a1.P0);
                int var92 = var1.size();
                if (0 < var92) {
                    Object var93 = var1.get(0);
                    boolean var94 = this.q.Z.s(null, a1.d1);
                    if (var94) {
                        boolean var95 = TextUtils.isEmpty(var93.b);
                        if (!var95) {
                            l9 var96 = new l9(p2.q, p2.X, var93.b, var93.c, r29, p2.Z, p2.n0, r32, p2.o0, r34, p2.p0, p2.q0, p2.r0, p2.t0, p2.u0, r40, p2.v0, p2.w0, p2.x0, p2.y0, p2.z0, r46, p2.A0, p2.B0, p2.C0, p2.D0, p2.E0, p2.F0, r53, p2.G0, p2.H0, p2.I0, p2.J0, r58, p2.K0, p2.L0, p2.M0, r62, p2.N0);
                        }
                    }
                }
            }
        }
        // ... (184 additional opcodes)
    }

    public final void B(h p0) {
        this.i();
        this.j();
        Class var1 = this.q.getClass();
        o1 var2 = this.q.n();
        d3.k(var2.q.r0);
        byte[] var3 = j9.O(p0);
        if (var3.length > 131072) {
            d3.m(var2.q.o0);
            var2.q.o0.p0.a("Conditional user property too long for local database. Sending directly to service");
        } else {
            boolean var4 = var2.p(2, var3);
        }
        h var5 = new h(p0);
        l9 var6 = this.y(true);
        c7 var7 = new c7(this, var6, var4, var5);
        this.w(var7);
        return;
    }

    public final boolean l() {
        return false;
    }

    public final void m(AtomicReference p0) {
        this.i();
        this.j();
        l9 var1 = this.y(false);
        v6 var2 = new v6(this, p0, var1);
        this.w(var2);
        return;
    }

    public final void n(Bundle p0) {
        this.i();
        this.j();
        f0 var1 = new f0(p0);
        this.u();
        boolean var2 = this.q.Z.s(null, a1.d1);
        if (var2) {
            o1 var3 = this.q.n();
            d3.k(var3.q.r0);
            byte[] var4 = j9.O(var1);
            if (var4 == null) {
                d3.m(var3.q.o0);
                var3.q.o0.p0.a("Null default event parameters; not writing to database");
            } else {
                if (var4.length > 131072) {
                    d3.m(var3.q.o0);
                    var3.q.o0.p0.a("Default event parameters too long for local database. Sending directly to service");
                    continue;
                }
                boolean var5 = var3.p(4, var4);
            }
            if (var5) {
            } else {
            }
        }
        l9 var6 = this.y(false);
        x6 var7 = new x6(this, var6, false, var1, p0);
        this.w(var7);
        return;
    }

    public final void o() {
        this.i();
        this.j();
        boolean var1 = this.z();
        if (var1) {
        } else {
            boolean var2 = this.p();
            if (var2) { break; }
            boolean var3 = this.q.Z.l();
            if (!var3) {
                PackageManager var4 = this.q.q.getPackageManager();
                Intent var5 = new Intent();
                Intent var6 = var5.setClassName(this.q.q, "com.google.android.gms.measurement.AppMeasurementService");
                List var7 = var4.queryIntentServices(var6, 65536);
                if (var7 != null) {
                    boolean var8 = var7.isEmpty();
                    if (!var8) {
                        Intent var9 = new Intent("com.google.android.gms.measurement.START");
                        ComponentName var10 = new ComponentName(this.q.q, "com.google.android.gms.measurement.AppMeasurementService");
                        Intent var11 = var9.setComponent(var10);
                        this.Y.Y.i();
                        a var12 = a.a();
                        if (this.Y.q) {
                            d3.m(this.Y.Y.q.o0);
                            this.Y.Y.q.o0.w0.a("Connection attempt already in progress");
                            return;
                        } else {
                            d3.m(this.Y.Y.q.o0);
                            this.Y.Y.q.o0.w0.a("Using local app measurement service");
                            this.Y.q = true;
                            Class var14 = this.Y.Y.q.q.getClass();
                            String var15 = var14.getName();
                            boolean var16 = var12.c(this.Y.Y.q.q, var15, var9, this.Y.Y.Y, 129, null);
                            return;
                        }
                        throw var13;
                    }
                }
                d3.m(this.q.o0);
                this.q.o0.o0.a("Unable to use remote or local measurement implementation. Please register the AppMeasurementService service in the app manifest");
            }
        }
        return;
        this.Y.a();
        return;
    }

    public final boolean p() {
        this.i();
        this.j();
        if (this.n0 == null) {
            this.i();
            this.j();
            d3.k(this.q.n0);
            this.q.n0.i();
            SharedPreferences var1 = this.q.n0.m();
            boolean var2 = var1.contains("use_service");
            if (!var2) {
            } else {
                SharedPreferences var3 = this.q.n0.m();
                boolean var4 = var3.getBoolean("use_service", false);
                Boolean var5 = Boolean.valueOf(var4);
            }
            if (var5 != null) {
                boolean var6 = var5.booleanValue();
                if (var6) {
                } else {
                    l1 var7 = this.q.q();
                    var7.j();
                    if (var7.v0 == 1) {
                    } else {
                        d3.m(this.q.o0);
                        this.q.o0.w0.a("Checking service availability");
                        d3.k(this.q.r0);
                        int var8 = g.b.b(this.q.r0.q.q, 12451000);
                        if (var8 != 0) {
                            if (var8 != 1) {
                                if (var8 == 2) { break; }
                                if (var8 == 3) { break; }
                                if (var8 == 9) { break; }
                                if (var8 == 18) { break; }
                                d3.m(this.q.o0);
                                Integer var9 = Integer.valueOf(var8);
                                this.q.o0.r0.b(var9, "Unexpected service status");
                                d3.m(this.q.o0);
                                this.q.o0.r0.a("Service updating");
                                continue;
                                d3.m(this.q.o0);
                                this.q.o0.r0.a("Service invalid");
                                continue;
                                d3.m(this.q.o0);
                                this.q.o0.r0.a("Service disabled");
                                continue;
                                d3.m(this.q.o0);
                                this.q.o0.v0.a("Service container out of date");
                                d3.k(this.q.r0);
                                int var10 = this.q.r0.Q();
                                if (var10 >= 17443) { break; }
                                if (var5 != null) { break; }
                                continue;
                            }
                            d3.m(this.q.o0);
                            this.q.o0.w0.a("Service missing");
                        } else {
                            d3.m(this.q.o0);
                            this.q.o0.w0.a("Service available");
                            continue;
                        }
                    }
                    if (1 == 0) {
                        boolean var11 = this.q.Z.l();
                        if (var11) {
                            d3.m(this.q.o0);
                            this.q.o0.o0.a("No way to upload. Consider using the full version of Analytics");
                        } else {
                            if (1 != 0) {
                                d3.k(this.q.n0);
                                this.q.n0.i();
                                SharedPreferences var12 = this.q.n0.m();
                                SharedPreferences$Editor var13 = var12.edit();
                                SharedPreferences$Editor var14 = var13.putBoolean("use_service", true);
                                var13.apply();
                            }
                        }
                    }
                }
            }
            Boolean var15 = Boolean.valueOf(true);
            this.n0 = var15;
        }
        boolean var16 = this.n0.booleanValue();
        return var16;
    }

    public final void q() {
        this.i();
        this.j();
        if (this.Y.X != null) {
            boolean var1 = this.Y.X.a();
            if (!var1) {
                boolean var2 = this.Y.X.f();
                if (!var2) { break; }
            }
            this.Y.X.b();
        }
        this.Y.X = null;
        a var3 = a.a();
        var3.b(this.q.q, this.Y);
        this.Z = null;
        return;
    }

    public final boolean r() {
        this.i();
        this.j();
        boolean var1 = this.p();
        if (var1) {
            d3.k(this.q.r0);
            int var2 = this.q.r0.Q();
            Object var3 = a1.K0.a(null);
            int var4 = var3.intValue();
            if (var2 >= var4) {
            } else {
                return false;
            }
        }
        return true;
    }

    public final boolean s() {
        this.i();
        this.j();
        boolean var1 = this.p();
        if (var1) {
            d3.k(this.q.r0);
            int var2 = this.q.r0.Q();
            if (var2 >= 241200) {
            } else {
                return false;
            }
        }
        return true;
    }

    public final void t(ComponentName p0) {
        this.i();
        if (this.Z != null) {
            this.Z = null;
            d3.m(this.q.o0);
            this.q.o0.w0.b(p0, "Disconnected from device MeasurementService");
            this.i();
            this.o();
        }
        return;
    }

    public final void u() {
        Class var1 = this.q.getClass();
        return;
    }

    public final void v() {
        this.i();
        Class var1 = this.q0.getClass();
        long var2 = SystemClock.elapsedRealtime();
        this.q0.a = var2;
        Object var3 = a1.Z.a(null);
        long var4 = var3.longValue();
        this.o0.b(var4, 0);
        return;
    }

    public final void w(Runnable p0) {
        this.i();
        boolean var1 = this.z();
        if (var1) {
            p0.run();
            return;
        }
        int var2 = this.r0.size();
        if (r6 >= 0) {
            d3.m(this.q.o0);
            this.q.o0.o0.a("Discarding data. Max runnable queue size reached");
            return;
        }
        boolean var3 = this.r0.add(p0);
        this.s0.b(60000L, var2);
        this.o();
        return;
    }

    public final void x() {
        this.i();
        d3.m(this.q.o0);
        int var1 = this.r0.size();
        Integer var2 = Integer.valueOf(var1);
        this.q.o0.w0.b(var2, "Processing queued up service tasks");
        int var3 = this.r0.size();
        if (0 < var3) {
            Object var4 = this.r0.get(0);
            var4.run();
            continue;
            d3.m(this.q.o0);
            this.q.o0.o0.b(var5, "Task exception while flushing queue");
            continue;
        }
        this.r0.clear();
        this.s0.c();
        return;
    }

    public final l9 y(boolean p0) {
        Class var1 = this.q.getClass();
        l1 var2 = this.q.q();
        if (p0) {
            d3.m(this.q.o0);
            d3.k(this.q.o0.q.n0);
            if (this.q.o0.q.n0.n0 == null) {
            } else {
                d3.k(this.q.o0.q.n0);
                this.q.o0.q.n0.n0.b.i();
                this.q.o0.q.n0.n0.b.i();
                SharedPreferences var3 = this.q.o0.q.n0.n0.b.m();
                long var4 = var3.getLong("health_monitor:start", 0L, r6);
                if (r7 == 0) {
                    this.q.o0.q.n0.n0.a();
                } else {
                    Class var5 = this.q.o0.q.n0.n0.b.q.t0.getClass();
                    long var6 = System.currentTimeMillis();
                    long var7 = Math.abs((var4 - var6), "health_monitor:start");
                }
                if (r9 < 0) {
                } else {
                    if (r9 > 0) {
                        this.q.o0.q.n0.n0.a();
                        continue;
                    }
                    SharedPreferences var8 = this.q.o0.q.n0.n0.b.m();
                    String var9 = var8.getString("health_monitor:value", null);
                    SharedPreferences var10 = this.q.o0.q.n0.n0.b.m();
                    long var11 = var10.getLong("health_monitor:count", 0L, r6);
                    this.q.o0.q.n0.n0.a();
                    if (var9 != null) {
                        if (this.q.o0.q.n0.n0 <= 0) {
                        } else {
                            Long var12 = Long.valueOf(var11, r8);
                            Pair var13 = new Pair(var9, var12);
                        }
                    }
                }
                if (k2.I0 != null) {
                    if (k2.I0 == k2.I0) {
                    } else {
                        String var14 = String.valueOf(k2.I0.second);
                        int var15 = var14.length();
                        String var16 = String.valueOf(k2.I0.first);
                        int var17 = var16.length();
                        StringBuilder var18 = new StringBuilder(((var15 + var15) + var17));
                        String var19 = a0.c(var18, var14, ":", k2.I0.first);
                    }
                }
            }
        }
        l9 var20 = var2.m(var19);
        return var20;
    }

    public final boolean z() {
        this.i();
        this.j();
        if (this.Z != null) {
            return true;
        }
        return false;
    }
}
