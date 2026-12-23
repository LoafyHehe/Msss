// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.f6.m0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.f6;

import androidx.work.b;
import androidx.work.impl.WorkDatabase_Impl;
import ax.w5.l;
import java.util.ArrayList;

public final class m0 implements a0 {

    public final WorkDatabase_Impl a;
    public final f0 b;
    public final h0 c;
    public final i0 d;
    public final m e;
    public final n f;
    public final j0 g;
    public final k0 h;
    public final l0 i;
    public final b0 j;
    public final c0 k;

    public m0(WorkDatabase_Impl p0) {
        new Object();
        new Object().a = p0;
        new m(p0);
        new Object().b = new m(p0);
        new m(p0);
        new m(p0);
        new Object().c = new m(p0);
        new m(p0);
        new Object().d = new m(p0);
        new m(p0, 1);
        new Object().e = new m(p0, 1);
        new n(p0, 1);
        new Object().f = new n(p0, 1);
        new m(p0);
        new Object().g = new m(p0);
        new m(p0);
        new Object().h = new m(p0);
        new m(p0);
        new Object().i = new m(p0);
        new m(p0);
        new Object().j = new m(p0);
        new m(p0);
        new Object().k = new m(p0);
        new m(p0);
        new m(p0);
        return;
    }

    public final ArrayList a() {
        k var1 = k.c(1, "SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM workname WHERE name=?)");
        var1.j0(1);
        this.a.b();
        Cursor var4 = this.a.k(var1);
        int var5 = var4.getCount();
        new ArrayList(var5);
        boolean var7 = var4.moveToNext();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 21]
        }
        boolean var11 = var4.isNull(0);
        if (var11 == null || var11 == 0) {
            // jump to target [offset 4]
        }
        String var15 = var4.getString(0);
        boolean var16 = new ArrayList(var5).add(var15);
        var4.close();
        var1.d();
        return new ArrayList(var5);
        var4.close();
        var1.d();
        throw new ArrayList(var5);
    }

    public final ArrayList b() {
        k var1 = k.c(1, "SELECT * FROM workspec WHERE state=0 ORDER BY last_enqueue_time LIMIT ?");
        var1.L(1, 200L, r3);
        this.a.b();
        Cursor var4 = this.a.k(var1);
        int var5 = a.c(var4, "id");
        int var6 = a.c(var4, "state");
        int var7 = a.c(var4, "worker_class_name");
        int var8 = a.c(var4, "input_merger_class_name");
        int var9 = a.c(var4, "input");
        int var10 = a.c(var4, "output");
        int var11 = a.c(var4, "initial_delay");
        int var12 = a.c(var4, "interval_duration");
        int var13 = a.c(var4, "flex_duration");
        int var14 = a.c(var4, "run_attempt_count");
        int var15 = a.c(var4, "backoff_policy");
        int var16 = a.c(var4, "backoff_delay_duration");
        int var17 = a.c(var4, "last_enqueue_time");
        int var18 = a.c(var4, "minimum_retention_duration");
        int var19 = a.c(var4, "schedule_requested_at");
        int var20 = a.c(var4, "run_in_foreground");
        int var21 = a.c(var4, "out_of_quota_policy");
        int var22 = a.c(var4, "period_count");
        int var23 = a.c(var4, "generation");
        int var24 = a.c(var4, "required_network_type");
        int var25 = a.c(var4, "requires_charging");
        int var26 = a.c(var4, "requires_device_idle");
        int var27 = a.c(var4, "requires_battery_not_low");
        int var28 = a.c(var4, "requires_storage_not_low");
        int var29 = a.c(var4, "trigger_content_update_delay");
        int var30 = a.c(var4, "trigger_max_content_delay");
        int var31 = a.c(var4, "content_uri_triggers");
        int var32 = var4.getCount();
        new ArrayList(var32);
        boolean var34 = var4.moveToNext();
        if (var34 == null || var34 == 0) {
            // jump to target [offset 321]
        }
        boolean var38 = var4.isNull(var5);
        if (var38 == null || var38 == 0) {
            // jump to target [offset 5]
        }
        String var42 = var4.getString(var5);
        int var43 = var4.getInt(var6);
        l var44 = s0.i(var43);
        boolean var45 = var4.isNull(var7);
        if (var45 == null || var45 == 0) {
            // jump to target [offset 5]
        }
        String var49 = var4.getString(var7);
        boolean var50 = var4.isNull(var8);
        if (var50 == null || var50 == 0) {
            // jump to target [offset 5]
        }
        String var54 = var4.getString(var8);
        boolean var55 = var4.isNull(var9);
        if (var55 == null || var55 == 0) {
            // jump to target [offset 5]
        }
        byte[] var59 = var4.getBlob(var9);
        b var60 = b.a(var59);
        boolean var61 = var4.isNull(var10);
        if (var61 == null || var61 == 0) {
            // jump to target [offset 5]
        }
        byte[] var65 = var4.getBlob(var10);
        b var66 = b.a(var65);
        long var67 = var4.getLong(var11);
        long var68 = var4.getLong(var12);
        long var69 = var4.getLong(var13);
        int var70 = var4.getInt(var14);
        int var71 = var4.getInt(var15);
        a var72 = s0.f(var71);
        long var73 = var4.getLong(var16);
        long var74 = var4.getLong(var17);
        long var75 = var4.getLong(var18);
        long var76 = var4.getLong(var19);
        int var77 = var4.getInt(var20);
        if (var77 == null || var77 == 0) {
            // jump to target [offset 9]
        }
        int var81 = var4.getInt(var21);
        k var82 = s0.h(var81);
        int var83 = var4.getInt(var22);
        int var84 = var4.getInt(var23);
        int var85 = var4.getInt(var24);
        h var86 = s0.g(var85);
        int var87 = var4.getInt(var25);
        if (var87 == null || var87 == 0) {
            // jump to target [offset 9]
        }
        int var91 = var4.getInt(var26);
        if (var91 == null || var91 == 0) {
            // jump to target [offset 9]
        }
        int var95 = var4.getInt(var27);
        if (var95 == null || var95 == 0) {
            // jump to target [offset 9]
        }
        int var99 = var4.getInt(var28);
        if (var99 == null || var99 == 0) {
            // jump to target [offset 9]
        }
        long var103 = var4.getLong(var29);
        long var104 = var4.getLong(var30);
        boolean var105 = var4.isNull(var31);
        if (var105 == null || var105 == 0) {
            // jump to target [offset 3]
        }
        byte[] var109 = var4.getBlob(var31);
        LinkedHashSet var110 = s0.b(var109);
        new c(var86, 0, 0, 0, 0, var103, r67, var104, r69, var110);
        new z(var42, var44, var49, var54, var60, var66, var67, r40, var68, r42, var69, r44, new c(var86, 0, 0, 0, 0, var103, r67, var104, r69, var110), var70, var72, var73, r49, var74, r51, var75, r53, var76, r55, 0, var82, var83, var84);
        boolean var113 = new ArrayList(var32).add(new z(var42, var44, var49, var54, var60, var66, var67, r40, var68, r42, var69, r44, new c(var86, 0, 0, 0, 0, var103, r67, var104, r69, var110), var70, var72, var73, r49, var74, r51, var75, r53, var76, r55, 0, var82, var83, var84));
        var4.close();
        var1.d();
        return new ArrayList(var32);
        var4.close();
        var18.d();
        throw var17;
    }

    public final void c(String p0) {
        this.a.b();
        f var2 = this.e.a();
        if (p0 != null && p0 != 0) {
            // jump to target [offset 6]
        }
        var2.j0(1);
        var2.u(1, p0);
        this.a.c();
        int var9 = var2.z();
        this.a.m();
        this.a.j();
        this.e.c(var2);
        return;
        this.a.j();
        this.e.c(var2);
        throw p0;
    }

    public final int d(long p0, String p1) {
        this.a.b();
        f var2 = this.j.a();
        var2.L(1, p0, r6);
        if (p1 != null && p1 != 0) {
            // jump to target [offset 6]
        }
        var2.j0(2);
        var2.u(2, p1);
        this.a.c();
        int var10 = var2.z();
        this.a.m();
        this.a.j();
        this.j.c(var2);
        return var10;
        this.a.j();
        this.j.c(var2);
        throw var10;
    }

    public final void delete(String p0) {
        this.a.b();
        f var2 = this.c.a();
        if (p0 != null && p0 != 0) {
            // jump to target [offset 6]
        }
        var2.j0(1);
        var2.u(1, p0);
        this.a.c();
        int var9 = var2.z();
        this.a.m();
        this.a.j();
        this.c.c(var2);
        return;
        this.a.j();
        this.c.c(var2);
        throw p0;
    }

    public final ArrayList e(long p0) {
        k var1 = k.c(1, "SELECT * FROM workspec WHERE last_enqueue_time >= ? AND state IN (2, 3, 5) ORDER BY last_enqueue_time DESC");
        var1.L(1, p0, r3);
        this.a.b();
        Cursor var4 = this.a.k(var1);
        int var5 = a.c(var4, "id");
        int var6 = a.c(var4, "state");
        int var7 = a.c(var4, "worker_class_name");
        int var8 = a.c(var4, "input_merger_class_name");
        int var9 = a.c(var4, "input");
        int var10 = a.c(var4, "output");
        int var11 = a.c(var4, "initial_delay");
        int var12 = a.c(var4, "interval_duration");
        int var13 = a.c(var4, "flex_duration");
        int var14 = a.c(var4, "run_attempt_count");
        int var15 = a.c(var4, "backoff_policy");
        int var16 = a.c(var4, "backoff_delay_duration");
        int var17 = a.c(var4, "last_enqueue_time");
        int var18 = a.c(var4, "minimum_retention_duration");
        int var19 = a.c(var4, "schedule_requested_at");
        int var20 = a.c(var4, "run_in_foreground");
        int var21 = a.c(var4, "out_of_quota_policy");
        int var22 = a.c(var4, "period_count");
        int var23 = a.c(var4, "generation");
        int var24 = a.c(var4, "required_network_type");
        int var25 = a.c(var4, "requires_charging");
        int var26 = a.c(var4, "requires_device_idle");
        int var27 = a.c(var4, "requires_battery_not_low");
        int var28 = a.c(var4, "requires_storage_not_low");
        int var29 = a.c(var4, "trigger_content_update_delay");
        int var30 = a.c(var4, "trigger_max_content_delay");
        int var31 = a.c(var4, "content_uri_triggers");
        int var32 = var4.getCount();
        new ArrayList(var32);
        boolean var34 = var4.moveToNext();
        if (var34 == null || var34 == 0) {
            // jump to target [offset 321]
        }
        boolean var38 = var4.isNull(var5);
        if (var38 == null || var38 == 0) {
            // jump to target [offset 5]
        }
        String var42 = var4.getString(var5);
        int var43 = var4.getInt(var6);
        l var44 = s0.i(var43);
        boolean var45 = var4.isNull(var7);
        if (var45 == null || var45 == 0) {
            // jump to target [offset 5]
        }
        String var49 = var4.getString(var7);
        boolean var50 = var4.isNull(var8);
        if (var50 == null || var50 == 0) {
            // jump to target [offset 5]
        }
        String var54 = var4.getString(var8);
        boolean var55 = var4.isNull(var9);
        if (var55 == null || var55 == 0) {
            // jump to target [offset 5]
        }
        byte[] var59 = var4.getBlob(var9);
        b var60 = b.a(var59);
        boolean var61 = var4.isNull(var10);
        if (var61 == null || var61 == 0) {
            // jump to target [offset 5]
        }
        byte[] var65 = var4.getBlob(var10);
        b var66 = b.a(var65);
        long var67 = var4.getLong(var11);
        long var68 = var4.getLong(var12);
        long var69 = var4.getLong(var13);
        int var70 = var4.getInt(var14);
        int var71 = var4.getInt(var15);
        a var72 = s0.f(var71);
        long var73 = var4.getLong(var16);
        long var74 = var4.getLong(var17);
        long var75 = var4.getLong(var18);
        long var76 = var4.getLong(var19);
        int var77 = var4.getInt(var20);
        if (var77 == null || var77 == 0) {
            // jump to target [offset 9]
        }
        int var81 = var4.getInt(var21);
        k var82 = s0.h(var81);
        int var83 = var4.getInt(var22);
        int var84 = var4.getInt(var23);
        int var85 = var4.getInt(var24);
        h var86 = s0.g(var85);
        int var87 = var4.getInt(var25);
        if (var87 == null || var87 == 0) {
            // jump to target [offset 9]
        }
        int var91 = var4.getInt(var26);
        if (var91 == null || var91 == 0) {
            // jump to target [offset 9]
        }
        int var95 = var4.getInt(var27);
        if (var95 == null || var95 == 0) {
            // jump to target [offset 9]
        }
        int var99 = var4.getInt(var28);
        if (var99 == null || var99 == 0) {
            // jump to target [offset 9]
        }
        long var103 = var4.getLong(var29);
        long var104 = var4.getLong(var30);
        boolean var105 = var4.isNull(var31);
        if (var105 == null || var105 == 0) {
            // jump to target [offset 3]
        }
        byte[] var109 = var4.getBlob(var31);
        LinkedHashSet var110 = s0.b(var109);
        new c(var86, 0, 0, 0, 0, var103, r65, var104, r67, var110);
        new z(var42, var44, var49, var54, var60, var66, var67, r38, var68, r40, var69, r42, new c(var86, 0, 0, 0, 0, var103, r65, var104, r67, var110), var70, var72, var73, r47, var74, r49, var75, r51, var76, r53, 0, var82, var83, var84);
        boolean var113 = new ArrayList(var32).add(new z(var42, var44, var49, var54, var60, var66, var67, r38, var68, r40, var69, r42, new c(var86, 0, 0, 0, 0, var103, r65, var104, r67, var110), var70, var72, var73, r47, var74, r49, var75, r51, var76, r53, 0, var82, var83, var84));
        var4.close();
        var1.d();
        return new ArrayList(var32);
        var4.close();
        var18.d();
        throw var17;
    }

    public final ArrayList f(int p0) {
        k var1 = k.c(1, "SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 ORDER BY last_enqueue_time LIMIT (SELECT MAX(?-COUNT(*), 0) FROM workspec WHERE schedule_requested_at<>-1 AND stat");
        var1.L(1, p0, r3);
        this.a.b();
        Cursor var4 = this.a.k(var1);
        int var5 = a.c(var4, "id");
        int var6 = a.c(var4, "state");
        int var7 = a.c(var4, "worker_class_name");
        int var8 = a.c(var4, "input_merger_class_name");
        int var9 = a.c(var4, "input");
        int var10 = a.c(var4, "output");
        int var11 = a.c(var4, "initial_delay");
        int var12 = a.c(var4, "interval_duration");
        int var13 = a.c(var4, "flex_duration");
        int var14 = a.c(var4, "run_attempt_count");
        int var15 = a.c(var4, "backoff_policy");
        int var16 = a.c(var4, "backoff_delay_duration");
        int var17 = a.c(var4, "last_enqueue_time");
        int var18 = a.c(var4, "minimum_retention_duration");
        int var19 = a.c(var4, "schedule_requested_at");
        int var20 = a.c(var4, "run_in_foreground");
        int var21 = a.c(var4, "out_of_quota_policy");
        int var22 = a.c(var4, "period_count");
        int var23 = a.c(var4, "generation");
        int var24 = a.c(var4, "required_network_type");
        int var25 = a.c(var4, "requires_charging");
        int var26 = a.c(var4, "requires_device_idle");
        int var27 = a.c(var4, "requires_battery_not_low");
        int var28 = a.c(var4, "requires_storage_not_low");
        int var29 = a.c(var4, "trigger_content_update_delay");
        int var30 = a.c(var4, "trigger_max_content_delay");
        int var31 = a.c(var4, "content_uri_triggers");
        int var32 = var4.getCount();
        new ArrayList(var32);
        boolean var34 = var4.moveToNext();
        if (var34 == null || var34 == 0) {
            // jump to target [offset 321]
        }
        boolean var38 = var4.isNull(var5);
        if (var38 == null || var38 == 0) {
            // jump to target [offset 5]
        }
        String var42 = var4.getString(var5);
        int var43 = var4.getInt(var6);
        l var44 = s0.i(var43);
        boolean var45 = var4.isNull(var7);
        if (var45 == null || var45 == 0) {
            // jump to target [offset 5]
        }
        String var49 = var4.getString(var7);
        boolean var50 = var4.isNull(var8);
        if (var50 == null || var50 == 0) {
            // jump to target [offset 5]
        }
        String var54 = var4.getString(var8);
        boolean var55 = var4.isNull(var9);
        if (var55 == null || var55 == 0) {
            // jump to target [offset 5]
        }
        byte[] var59 = var4.getBlob(var9);
        b var60 = b.a(var59);
        boolean var61 = var4.isNull(var10);
        if (var61 == null || var61 == 0) {
            // jump to target [offset 5]
        }
        byte[] var65 = var4.getBlob(var10);
        b var66 = b.a(var65);
        long var67 = var4.getLong(var11);
        long var68 = var4.getLong(var12);
        long var69 = var4.getLong(var13);
        int var70 = var4.getInt(var14);
        int var71 = var4.getInt(var15);
        a var72 = s0.f(var71);
        long var73 = var4.getLong(var16);
        long var74 = var4.getLong(var17);
        long var75 = var4.getLong(var18);
        long var76 = var4.getLong(var19);
        int var77 = var4.getInt(var20);
        if (var77 == null || var77 == 0) {
            // jump to target [offset 9]
        }
        int var81 = var4.getInt(var21);
        k var82 = s0.h(var81);
        int var83 = var4.getInt(var22);
        int var84 = var4.getInt(var23);
        int var85 = var4.getInt(var24);
        h var86 = s0.g(var85);
        int var87 = var4.getInt(var25);
        if (var87 == null || var87 == 0) {
            // jump to target [offset 9]
        }
        int var91 = var4.getInt(var26);
        if (var91 == null || var91 == 0) {
            // jump to target [offset 9]
        }
        int var95 = var4.getInt(var27);
        if (var95 == null || var95 == 0) {
            // jump to target [offset 9]
        }
        int var99 = var4.getInt(var28);
        if (var99 == null || var99 == 0) {
            // jump to target [offset 9]
        }
        long var103 = var4.getLong(var29);
        long var104 = var4.getLong(var30);
        boolean var105 = var4.isNull(var31);
        if (var105 == null || var105 == 0) {
            // jump to target [offset 3]
        }
        byte[] var109 = var4.getBlob(var31);
        LinkedHashSet var110 = s0.b(var109);
        new c(var86, 0, 0, 0, 0, var103, r66, var104, r68, var110);
        new z(var42, var44, var49, var54, var60, var66, var67, r39, var68, r41, var69, r43, new c(var86, 0, 0, 0, 0, var103, r66, var104, r68, var110), var70, var72, var73, r48, var74, r50, var75, r52, var76, r54, 0, var82, var83, var84);
        boolean var113 = new ArrayList(var32).add(new z(var42, var44, var49, var54, var60, var66, var67, r39, var68, r41, var69, r43, new c(var86, 0, 0, 0, 0, var103, r66, var104, r68, var110), var70, var72, var73, r48, var74, r50, var75, r52, var76, r54, 0, var82, var83, var84));
        var4.close();
        var1.d();
        return new ArrayList(var32);
        var4.close();
        var18.d();
        throw var17;
    }

    public final ArrayList g() {
        k var1 = k.c(1, "SELECT id, state FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)");
        var1.j0(1);
        this.a.b();
        Cursor var4 = this.a.k(var1);
        int var5 = var4.getCount();
        new ArrayList(var5);
        boolean var7 = var4.moveToNext();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 41]
        }
        boolean var11 = var4.isNull(0);
        if (var11 == null || var11 == 0) {
            // jump to target [offset 4]
        }
        String var15 = var4.getString(0);
        int var16 = var4.getInt(1);
        l var17 = s0.i(var16);
        Class var18 = var15.getClass();
        new Object();
        new Object().a = var15;
        new Object().b = var17;
        boolean var22 = new ArrayList(var5).add(new Object());
        var4.close();
        var1.d();
        return new ArrayList(var5);
        var4.close();
        var1.d();
        throw 1;
    }

    public final void h(z p0) {
        this.a.b();
        this.a.c();
        this.b.e(p0);
        this.a.m();
        this.a.j();
        return;
        this.a.j();
        throw p0;
    }

    public final ArrayList i() {
        k var1 = k.c(0, "SELECT * FROM workspec WHERE state=0 AND schedule_requested_at<>-1");
        this.a.b();
        Cursor var3 = this.a.k(var1);
        int var4 = a.c(var3, "id");
        int var5 = a.c(var3, "state");
        int var6 = a.c(var3, "worker_class_name");
        int var7 = a.c(var3, "input_merger_class_name");
        int var8 = a.c(var3, "input");
        int var9 = a.c(var3, "output");
        int var10 = a.c(var3, "initial_delay");
        int var11 = a.c(var3, "interval_duration");
        int var12 = a.c(var3, "flex_duration");
        int var13 = a.c(var3, "run_attempt_count");
        int var14 = a.c(var3, "backoff_policy");
        int var15 = a.c(var3, "backoff_delay_duration");
        int var16 = a.c(var3, "last_enqueue_time");
        int var17 = a.c(var3, "minimum_retention_duration");
        int var18 = a.c(var3, "schedule_requested_at");
        int var19 = a.c(var3, "run_in_foreground");
        int var20 = a.c(var3, "out_of_quota_policy");
        int var21 = a.c(var3, "period_count");
        int var22 = a.c(var3, "generation");
        int var23 = a.c(var3, "required_network_type");
        int var24 = a.c(var3, "requires_charging");
        int var25 = a.c(var3, "requires_device_idle");
        int var26 = a.c(var3, "requires_battery_not_low");
        int var27 = a.c(var3, "requires_storage_not_low");
        int var28 = a.c(var3, "trigger_content_update_delay");
        int var29 = a.c(var3, "trigger_max_content_delay");
        int var30 = a.c(var3, "content_uri_triggers");
        int var31 = var3.getCount();
        new ArrayList(var31);
        boolean var33 = var3.moveToNext();
        if (var33 == null || var33 == 0) {
            // jump to target [offset 321]
        }
        boolean var37 = var3.isNull(var4);
        if (var37 == null || var37 == 0) {
            // jump to target [offset 5]
        }
        String var41 = var3.getString(var4);
        int var42 = var3.getInt(var5);
        l var43 = s0.i(var42);
        boolean var44 = var3.isNull(var6);
        if (var44 == null || var44 == 0) {
            // jump to target [offset 5]
        }
        String var48 = var3.getString(var6);
        boolean var49 = var3.isNull(var7);
        if (var49 == null || var49 == 0) {
            // jump to target [offset 5]
        }
        String var53 = var3.getString(var7);
        boolean var54 = var3.isNull(var8);
        if (var54 == null || var54 == 0) {
            // jump to target [offset 5]
        }
        byte[] var58 = var3.getBlob(var8);
        b var59 = b.a(var58);
        boolean var60 = var3.isNull(var9);
        if (var60 == null || var60 == 0) {
            // jump to target [offset 5]
        }
        byte[] var64 = var3.getBlob(var9);
        b var65 = b.a(var64);
        long var66 = var3.getLong(var10);
        long var67 = var3.getLong(var11);
        long var68 = var3.getLong(var12);
        int var69 = var3.getInt(var13);
        int var70 = var3.getInt(var14);
        a var71 = s0.f(var70);
        long var72 = var3.getLong(var15);
        long var73 = var3.getLong(var16);
        long var74 = var3.getLong(var17);
        long var75 = var3.getLong(var18);
        int var76 = var3.getInt(var19);
        if (var76 == null || var76 == 0) {
            // jump to target [offset 9]
        }
        int var80 = var3.getInt(var20);
        k var81 = s0.h(var80);
        int var82 = var3.getInt(var21);
        int var83 = var3.getInt(var22);
        int var84 = var3.getInt(var23);
        h var85 = s0.g(var84);
        int var86 = var3.getInt(var24);
        if (var86 == null || var86 == 0) {
            // jump to target [offset 9]
        }
        int var90 = var3.getInt(var25);
        if (var90 == null || var90 == 0) {
            // jump to target [offset 9]
        }
        int var94 = var3.getInt(var26);
        if (var94 == null || var94 == 0) {
            // jump to target [offset 9]
        }
        int var98 = var3.getInt(var27);
        if (var98 == null || var98 == 0) {
            // jump to target [offset 9]
        }
        long var102 = var3.getLong(var28);
        long var103 = var3.getLong(var29);
        boolean var104 = var3.isNull(var30);
        if (var104 == null || var104 == 0) {
            // jump to target [offset 3]
        }
        byte[] var108 = var3.getBlob(var30);
        LinkedHashSet var109 = s0.b(var108);
        new c(var85, 0, 0, 0, 0, var102, r67, var103, r69, var109);
        new z(var41, var43, var48, var53, var59, var65, var66, r40, var67, r42, var68, r44, new c(var85, 0, 0, 0, 0, var102, r67, var103, r69, var109), var69, var71, var72, r49, var73, r51, var74, r53, var75, r55, 0, var81, var82, var83);
        boolean var112 = new ArrayList(var31).add(new z(var41, var43, var48, var53, var59, var65, var66, r40, var67, r42, var68, r44, new c(var85, 0, 0, 0, 0, var102, r67, var103, r69, var109), var69, var71, var72, r49, var73, r51, var74, r53, var75, r55, 0, var81, var82, var83));
        var3.close();
        var1.d();
        return new ArrayList(var31);
        var3.close();
        var17.d();
        throw var16;
    }

    public final void j(String p0, b p1) {
        this.a.b();
        f var2 = this.f.a();
        byte[] var3 = b.b(p1);
        if (var3 != null && var3 != 0) {
            // jump to target [offset 6]
        }
        var2.j0(1);
        var2.P(1, var3);
        if (p0 != null && p0 != 0) {
            // jump to target [offset 6]
        }
        var2.j0(2);
        var2.u(2, p0);
        this.a.c();
        int var15 = var2.z();
        this.a.m();
        this.a.j();
        this.f.c(var2);
        return;
        this.a.j();
        this.f.c(var2);
        throw p0;
    }

    public final void k(long p0, String p1) {
        this.a.b();
        f var2 = this.g.a();
        var2.L(1, p0, r6);
        if (p1 != null && p1 != 0) {
            // jump to target [offset 6]
        }
        var2.j0(2);
        var2.u(2, p1);
        this.a.c();
        int var10 = var2.z();
        this.a.m();
        this.a.j();
        this.g.c(var2);
        return;
        this.a.j();
        this.g.c(var2);
        throw 2;
    }

    public final int l(l p0, String p1) {
        this.a.b();
        f var2 = this.d.a();
        int var3 = s0.k(p0);
        var2.L(1, r3, r4);
        if (p1 != null && p1 != 0) {
            // jump to target [offset 6]
        }
        var2.j0(2);
        var2.u(2, p1);
        this.a.c();
        int var11 = var2.z();
        this.a.m();
        this.a.j();
        this.d.c(var2);
        return var11;
        this.a.j();
        this.d.c(var2);
        throw var11;
    }

    public final ArrayList m() {
        k var1 = k.c(0, "SELECT * FROM workspec WHERE state=1");
        this.a.b();
        Cursor var3 = this.a.k(var1);
        int var4 = a.c(var3, "id");
        int var5 = a.c(var3, "state");
        int var6 = a.c(var3, "worker_class_name");
        int var7 = a.c(var3, "input_merger_class_name");
        int var8 = a.c(var3, "input");
        int var9 = a.c(var3, "output");
        int var10 = a.c(var3, "initial_delay");
        int var11 = a.c(var3, "interval_duration");
        int var12 = a.c(var3, "flex_duration");
        int var13 = a.c(var3, "run_attempt_count");
        int var14 = a.c(var3, "backoff_policy");
        int var15 = a.c(var3, "backoff_delay_duration");
        int var16 = a.c(var3, "last_enqueue_time");
        int var17 = a.c(var3, "minimum_retention_duration");
        int var18 = a.c(var3, "schedule_requested_at");
        int var19 = a.c(var3, "run_in_foreground");
        int var20 = a.c(var3, "out_of_quota_policy");
        int var21 = a.c(var3, "period_count");
        int var22 = a.c(var3, "generation");
        int var23 = a.c(var3, "required_network_type");
        int var24 = a.c(var3, "requires_charging");
        int var25 = a.c(var3, "requires_device_idle");
        int var26 = a.c(var3, "requires_battery_not_low");
        int var27 = a.c(var3, "requires_storage_not_low");
        int var28 = a.c(var3, "trigger_content_update_delay");
        int var29 = a.c(var3, "trigger_max_content_delay");
        int var30 = a.c(var3, "content_uri_triggers");
        int var31 = var3.getCount();
        new ArrayList(var31);
        boolean var33 = var3.moveToNext();
        if (var33 == null || var33 == 0) {
            // jump to target [offset 321]
        }
        boolean var37 = var3.isNull(var4);
        if (var37 == null || var37 == 0) {
            // jump to target [offset 5]
        }
        String var41 = var3.getString(var4);
        int var42 = var3.getInt(var5);
        l var43 = s0.i(var42);
        boolean var44 = var3.isNull(var6);
        if (var44 == null || var44 == 0) {
            // jump to target [offset 5]
        }
        String var48 = var3.getString(var6);
        boolean var49 = var3.isNull(var7);
        if (var49 == null || var49 == 0) {
            // jump to target [offset 5]
        }
        String var53 = var3.getString(var7);
        boolean var54 = var3.isNull(var8);
        if (var54 == null || var54 == 0) {
            // jump to target [offset 5]
        }
        byte[] var58 = var3.getBlob(var8);
        b var59 = b.a(var58);
        boolean var60 = var3.isNull(var9);
        if (var60 == null || var60 == 0) {
            // jump to target [offset 5]
        }
        byte[] var64 = var3.getBlob(var9);
        b var65 = b.a(var64);
        long var66 = var3.getLong(var10);
        long var67 = var3.getLong(var11);
        long var68 = var3.getLong(var12);
        int var69 = var3.getInt(var13);
        int var70 = var3.getInt(var14);
        a var71 = s0.f(var70);
        long var72 = var3.getLong(var15);
        long var73 = var3.getLong(var16);
        long var74 = var3.getLong(var17);
        long var75 = var3.getLong(var18);
        int var76 = var3.getInt(var19);
        if (var76 == null || var76 == 0) {
            // jump to target [offset 9]
        }
        int var80 = var3.getInt(var20);
        k var81 = s0.h(var80);
        int var82 = var3.getInt(var21);
        int var83 = var3.getInt(var22);
        int var84 = var3.getInt(var23);
        h var85 = s0.g(var84);
        int var86 = var3.getInt(var24);
        if (var86 == null || var86 == 0) {
            // jump to target [offset 9]
        }
        int var90 = var3.getInt(var25);
        if (var90 == null || var90 == 0) {
            // jump to target [offset 9]
        }
        int var94 = var3.getInt(var26);
        if (var94 == null || var94 == 0) {
            // jump to target [offset 9]
        }
        int var98 = var3.getInt(var27);
        if (var98 == null || var98 == 0) {
            // jump to target [offset 9]
        }
        long var102 = var3.getLong(var28);
        long var103 = var3.getLong(var29);
        boolean var104 = var3.isNull(var30);
        if (var104 == null || var104 == 0) {
            // jump to target [offset 3]
        }
        byte[] var108 = var3.getBlob(var30);
        LinkedHashSet var109 = s0.b(var108);
        new c(var85, 0, 0, 0, 0, var102, r67, var103, r69, var109);
        new z(var41, var43, var48, var53, var59, var65, var66, r40, var67, r42, var68, r44, new c(var85, 0, 0, 0, 0, var102, r67, var103, r69, var109), var69, var71, var72, r49, var73, r51, var74, r53, var75, r55, 0, var81, var82, var83);
        boolean var112 = new ArrayList(var31).add(new z(var41, var43, var48, var53, var59, var65, var66, r40, var67, r42, var68, r44, new c(var85, 0, 0, 0, 0, var102, r67, var103, r69, var109), var69, var71, var72, r49, var73, r51, var74, r53, var75, r55, 0, var81, var82, var83));
        var3.close();
        var1.d();
        return new ArrayList(var31);
        var3.close();
        var17.d();
        throw var16;
    }

    public final boolean n() {
        k var1 = k.c(0, "SELECT COUNT(*) > 0 FROM workspec WHERE state NOT IN (2, 3, 5) LIMIT 1");
        this.a.b();
        Cursor var3 = this.a.k(var1);
        boolean var4 = var3.moveToFirst();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 12]
        }
        int var8 = var3.getInt(0);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 6]
        }
        var3.close();
        var1.d();
        return 1;
        var3.close();
        var1.d();
        throw 1;
    }

    public final l o(String p0) {
        k var1 = k.c(1, "SELECT state FROM workspec WHERE id=?");
        if (p0 != null && p0 != 0) {
            // jump to target [offset 6]
        }
        var1.j0(1);
        var1.u(1, p0);
        this.a.b();
        Cursor var8 = this.a.k(var1);
        boolean var9 = var8.moveToFirst();
        if (var9 == null || var9 == 0) {
            // jump to target [offset 33]
        }
        boolean var13 = var8.isNull(0);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 4]
        }
        int var17 = var8.getInt(0);
        Integer var18 = Integer.valueOf(var17);
        if (var18 != null && var18 != 0) {
            // jump to target [offset 3]
        }
        int var22 = var18.intValue();
        l var23 = s0.i(var22);
        var8.close();
        var1.d();
        return var23;
        var8.close();
        var1.d();
        throw var22;
    }

    public final z p(String p0) {
        k var1 = k.c(1, "SELECT * FROM workspec WHERE id=?");
        if (p0 != null && p0 != 0) {
            // jump to target [offset 8]
        }
        var1.j0(1);
        var1.u(1, p0);
        this.a.b();
        Cursor var8 = this.a.k(var1);
        int var9 = a.c(var8, "id");
        int var10 = a.c(var8, "state");
        int var11 = a.c(var8, "worker_class_name");
        int var12 = a.c(var8, "input_merger_class_name");
        int var13 = a.c(var8, "input");
        int var14 = a.c(var8, "output");
        int var15 = a.c(var8, "initial_delay");
        int var16 = a.c(var8, "interval_duration");
        int var17 = a.c(var8, "flex_duration");
        int var18 = a.c(var8, "run_attempt_count");
        int var19 = a.c(var8, "backoff_policy");
        int var20 = a.c(var8, "backoff_delay_duration");
        int var21 = a.c(var8, "last_enqueue_time");
        int var22 = a.c(var8, "minimum_retention_duration");
        int var23 = a.c(var8, "schedule_requested_at");
        int var24 = a.c(var8, "run_in_foreground");
        int var25 = a.c(var8, "out_of_quota_policy");
        int var26 = a.c(var8, "period_count");
        int var27 = a.c(var8, "generation");
        int var28 = a.c(var8, "required_network_type");
        int var29 = a.c(var8, "requires_charging");
        int var30 = a.c(var8, "requires_device_idle");
        int var31 = a.c(var8, "requires_battery_not_low");
        int var32 = a.c(var8, "requires_storage_not_low");
        int var33 = a.c(var8, "trigger_content_update_delay");
        int var34 = a.c(var8, "trigger_max_content_delay");
        int var35 = a.c(var8, "content_uri_triggers");
        boolean var36 = var8.moveToFirst();
        if (var36 == null || var36 == 0) {
            // jump to target [offset 270]
        }
        boolean var40 = var8.isNull(var9);
        if (var40 == null || var40 == 0) {
            // jump to target [offset 5]
        }
        String var44 = var8.getString(var9);
        int var45 = var8.getInt(var10);
        l var46 = s0.i(var45);
        boolean var47 = var8.isNull(var11);
        if (var47 == null || var47 == 0) {
            // jump to target [offset 5]
        }
        String var51 = var8.getString(var11);
        boolean var52 = var8.isNull(var12);
        if (var52 == null || var52 == 0) {
            // jump to target [offset 5]
        }
        String var56 = var8.getString(var12);
        boolean var57 = var8.isNull(var13);
        if (var57 == null || var57 == 0) {
            // jump to target [offset 5]
        }
        byte[] var61 = var8.getBlob(var13);
        b var62 = b.a(var61);
        boolean var63 = var8.isNull(var14);
        if (var63 == null || var63 == 0) {
            // jump to target [offset 5]
        }
        byte[] var67 = var8.getBlob(var14);
        b var68 = b.a(var67);
        long var69 = var8.getLong(var15);
        long var70 = var8.getLong(var16);
        long var71 = var8.getLong(var17);
        int var72 = var8.getInt(var18);
        int var73 = var8.getInt(var19);
        a var74 = s0.f(var73);
        long var75 = var8.getLong(var20);
        long var76 = var8.getLong(var21);
        long var77 = var8.getLong(var22);
        long var78 = var8.getLong(var23);
        int var79 = var8.getInt(var24);
        if (var79 == null || var79 == 0) {
            // jump to target [offset 7]
        }
        int var83 = var8.getInt(var25);
        k var84 = s0.h(var83);
        int var85 = var8.getInt(var26);
        int var86 = var8.getInt(var27);
        int var87 = var8.getInt(var28);
        h var88 = s0.g(var87);
        int var89 = var8.getInt(var29);
        if (var89 == null || var89 == 0) {
            // jump to target [offset 6]
        }
        int var93 = var8.getInt(var30);
        if (var93 == null || var93 == 0) {
            // jump to target [offset 6]
        }
        int var97 = var8.getInt(var31);
        if (var97 == null || var97 == 0) {
            // jump to target [offset 6]
        }
        int var101 = var8.getInt(var32);
        if (var101 == null || var101 == 0) {
            // jump to target [offset 6]
        }
        long var105 = var8.getLong(var33);
        long var106 = var8.getLong(var34);
        boolean var107 = var8.isNull(var35);
        if (var107 == null || var107 == 0) {
            // jump to target [offset 3]
        }
        byte[] var111 = var8.getBlob(var35);
        LinkedHashSet var112 = s0.b(var111);
        new c(var88, 0, 0, 0, 0, var105, var17, var106, var19, var112);
        new z(var44, var46, var51, var56, var62, var68, var69, r38, var70, r40, var71, r42, new c(var88, 0, 0, 0, 0, var105, var17, var106, var19, var112), var72, var74, var75, r47, var76, r49, var77, r51, var78, r53, 0, var84, var85, var86);
        var8.close();
        var1.d();
        return new z(var44, var46, var51, var56, var62, var68, var69, r38, var70, r40, var71, r42, new c(var88, 0, 0, 0, 0, var105, var17, var106, var19, var112), var72, var74, var75, r47, var76, r49, var77, r51, var78, r53, 0, var84, var85, var86);
        var8.close();
        var22.d();
        throw var107;
    }

    public final int q(String p0) {
        this.a.b();
        f var2 = this.i.a();
        if (p0 != null && p0 != 0) {
            // jump to target [offset 6]
        }
        var2.j0(1);
        var2.u(1, p0);
        this.a.c();
        int var9 = var2.z();
        this.a.m();
        this.a.j();
        this.i.c(var2);
        return var9;
        this.a.j();
        this.i.c(var2);
        throw var9;
    }

    public final ArrayList r(String p0) {
        k var1 = k.c(1, "SELECT output FROM workspec WHERE id IN\n             (SELECT prerequisite_id FROM dependency WHERE work_spec_id=?)");
        if (p0 != null && p0 != 0) {
            // jump to target [offset 6]
        }
        var1.j0(1);
        var1.u(1, p0);
        this.a.b();
        Cursor var8 = this.a.k(var1);
        int var9 = var8.getCount();
        new ArrayList(var9);
        boolean var11 = var8.moveToNext();
        if (var11 == null || var11 == 0) {
            // jump to target [offset 25]
        }
        boolean var15 = var8.isNull(0);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 4]
        }
        byte[] var19 = var8.getBlob(0);
        b var20 = b.a(var19);
        boolean var21 = new ArrayList(var9).add(var20);
        var8.close();
        var1.d();
        return new ArrayList(var9);
        var8.close();
        var1.d();
        throw new ArrayList(var9);
    }

    public final int s(String p0) {
        this.a.b();
        f var2 = this.h.a();
        if (p0 != null && p0 != 0) {
            // jump to target [offset 6]
        }
        var2.j0(1);
        var2.u(1, p0);
        this.a.c();
        int var9 = var2.z();
        this.a.m();
        this.a.j();
        this.h.c(var2);
        return var9;
        this.a.j();
        this.h.c(var2);
        throw var9;
    }

    public final int t() {
        this.a.b();
        f var2 = this.k.a();
        this.a.c();
        int var4 = var2.z();
        this.a.m();
        this.a.j();
        this.k.c(var2);
        return var4;
        this.a.j();
        this.k.c(var2);
        throw var4;
    }
}
