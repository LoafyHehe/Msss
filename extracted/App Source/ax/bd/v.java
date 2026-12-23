// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.v (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import ax.xc.k5;
import ax.xc.s5;
import ax.xc.u5;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public final class v extends n8 {

    public static final String[] o0;
    public static final String[] p0;
    public static final String[] q0;
    public static final String[] r0;
    public static final String[] s0;
    public static final String[] t0;
    public static final String[] u0;
    public static final String[] v0;
    public static final String[] w0;
    public static final String[] x0;
    public static final String[] y0;
    public final u Z;
    public final b8 n0;

    static {
        v.o0 = tmp;
        v.p0 = tmp;
        v.q0 = tmp;
        v.r0 = tmp;
        v.s0 = tmp;
        v.t0 = tmp;
        v.u0 = tmp;
        v.v0 = tmp;
        v.w0 = tmp;
        v.x0 = tmp;
        v.y0 = tmp;
        return;
    }

    public v(b9 p0) {
        new n8(p0);
        new b8(new n8(p0).q.t0);
        new n8(p0).n0 = new b8(new n8(p0).q.t0);
        new u(new n8(p0), new n8(p0).q.q);
        new n8(p0).Z = new u(new n8(p0), new n8(p0).q.q);
        return;
    }

    public static final String N(List p0) {
        boolean var1 = p0.isEmpty();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 5]
        }
        return "";
        String var6 = TextUtils.join(", ", "");
        String var7 = e.b(" AND (upload_type IN (", var6, "))");
        return var7;
    }

    public static final void V(ContentValues p0, Object p1) {
        k.d("value");
        if ((p1 instanceof String) == null || (p1 instanceof String) == 0) {
            // jump to target [offset 8]
        }
        p0.put("value", p1);
        return;
        if ((p1 instanceof Long) == null || (p1 instanceof Long) == 0) {
            // jump to target [offset 8]
        }
        p0.put("value", p1);
        return;
        if ((p1 instanceof Double) == null || (p1 instanceof Double) == 0) {
            // jump to target [offset 8]
        }
        p0.put("value", p1);
        return;
        g.l("Invalid value type");
        return;
    }

    public final long A(String p0) {
        k.d(p0);
        long var2 = this.F("select count(1) from events where app_id=? and name not like '!_%' escape '!'", void, 0L, r2);
        return var2;
    }

    public final void B(String p0, Long p1, long p2, k5 p3) {
        this.i();
        this.j();
        k.g(p3);
        k.d(p0);
        byte[] var5 = p3.e();
        d3.m(this.q.o0);
        String var7 = this.q.s0.a(p0);
        Integer var8 = Integer.valueOf(r3);
        this.q.o0.w0.c("Saving complex main event, appId, data size", var7, var8);
        new ContentValues();
        new ContentValues().put("app_id", p0);
        new ContentValues().put("event_id", p1);
        Long var13 = Long.valueOf(p2, r9);
        new ContentValues().put("children_to_process", var13);
        new ContentValues().put("main_event", var5);
        SQLiteDatabase var16 = this.Z();
        long var17 = var16.insertWithOnConflict("main_event_params", 0, new ContentValues(), 5);
        if (new ContentValues() != null && new ContentValues() != 0) {
            // jump to target [offset 19]
        }
        d3.m(this.q.o0);
        v1 var22 = w1.m(p0);
        this.q.o0.o0.b(var22, "Failed to insert complex main event (got -1). appId");
        return;
        return;
        d3.m(this.q.o0);
        v1 var27 = w1.m(p0);
        this.q.o0.o0.c("Error storing complex main event. appId", var27, this.q.o0.o0);
        return;
    }

    public final void C(String p0, Long p1, String p2, Bundle p3) {
        k.g(p3);
        this.i();
        this.j();
        if (p1 == null || p1 == 0) {
            // jump to target [offset 13]
        }
        long var7 = p1.longValue();
        new t(this, p0, var7, r3);
        new t(this, p0);
        List var10 = new t(this, p0, var7, r3).a();
        boolean var11 = var10.isEmpty();
        if (var11 != null && var11 != 0) {
            // jump to target [offset 673]
        }
        Iterator var15 = var10.iterator();
        boolean var16 = var15.hasNext();
        if (var16 == null || var16 == 0) {
            // jump to target [offset 653]
        }
        Object var20 = var15.next();
        boolean var21 = TextUtils.isEmpty(p2);
        if (var21 != null && var21 != 0) {
            // jump to target [offset 211]
        }
        SQLiteDatabase var25 = this.Z();
        String var26 = Long.toString(var20.b, r4);
        Cursor var27 = var25.query("raw_events_metadata", var25, "app_id = ? and metadata_fingerprint = ?", var26, 0, 0, "rowid", "2");
        boolean var28 = var27.moveToFirst();
        if (var28 != null && var28 != 0) {
            // jump to target [offset 27]
        }
        d3.m(this.q.o0);
        v1 var33 = w1.m(p0);
        this.q.o0.o0.b(var33, "Raw event metadata record is missing. appId");
        var27.close();
        byte[] var36 = var27.getBlob(0);
        t5 var37 = u5.V();
        c9 var38 = e9.Q(var37, var36);
        g9 var39 = var38.i();
        boolean var40 = var27.moveToNext();
        if (var40 == null || var40 == 0) {
            // jump to target [offset 21]
        }
        d3.m(this.q.o0);
        v1 var45 = w1.m(p0);
        this.q.o0.r0.b(var45, "Get multiple raw event metadata records, expected one. appId");
        var27.close();
        var27.close();
        d3.m(this.q.o0);
        v1 var50 = w1.m(p0);
        this.q.o0.o0.c("Data loss. Failed to merge raw event metadata. appId", var50, this.q.o0.r0);
        d3.m(this.q.o0);
        v1 var53 = w1.m(p0);
        this.q.o0.o0.c("Data loss. Error selecting raw event. appId", var53, this.q.o0.r0);
        if (var27 == null || var27 == 0) {
            // jump to target [offset -46]
        }
        var27.close();
        if (var27 == null || var27 == 0) {
            // jump to target [offset 36]
        }
        m9 var62 = var27.V1();
        Iterator var63 = var62.iterator();
        boolean var64 = var63.hasNext();
        if (var64 == null || var64 == 0) {
            // jump to target [offset 22]
        }
        Object var68 = var63.next();
        String var69 = var68.s();
        boolean var70 = var69.equals(p2);
        if (var70 == null || var70 == 0) {
            // jump to target [offset -22]
        }
        if (var27 == null || var27 == 0) {
            // jump to target [offset 5]
        }
        var27.close();
        throw var63;
        b9.T(this.X.p0);
        new Bundle();
        List var81 = var20.d.q();
        Iterator var82 = var81.iterator();
        boolean var83 = var82.hasNext();
        if (var83 == null || var83 == 0) {
            // jump to target [offset 126]
        }
        Object var87 = var82.next();
        boolean var88 = var87.y();
        if (var88 == null || var88 == 0) {
            // jump to target [offset 14]
        }
        String var92 = var87.r();
        double var93 = var87.z();
        new Bundle().putDouble(var92, var93, r10);
        boolean var95 = var87.w();
        if (var95 == null || var95 == 0) {
            // jump to target [offset 14]
        }
        String var99 = var87.r();
        float var100 = var87.x();
        new Bundle().putFloat(var99, var100);
        boolean var102 = var100.u();
        if (var102 == null || var102 == 0) {
            // jump to target [offset 14]
        }
        String var106 = var100.r();
        long var107 = var100.v();
        new Bundle().putLong(var106, var107, r10);
        boolean var109 = var100.s();
        if (var109 == null || var109 == 0) {
            // jump to target [offset 14]
        }
        String var113 = var100.r();
        String var114 = var100.t();
        new Bundle().putString(var113, var114);
        List var116 = var114.A();
        boolean var117 = var116.isEmpty();
        if (var117 != null && var117 != 0) {
            // jump to target [offset 20]
        }
        // ... (152 additional opcodes)
    }

    public final l4 D(String p0) {
        k.g(p0);
        this.i();
        this.j();
        SQLiteDatabase var4 = this.Z();
        Cursor var5 = var4.rawQuery("select consent_state, consent_source from consent_settings where app_id=? limit 1;", void);
        boolean var6 = var5.moveToFirst();
        if (var6 != null && var6 != 0) {
            // jump to target [offset 22]
        }
        d3.m(this.q.o0);
        this.q.o0.w0.a("No data found");
        var5.close();
        String var13 = var5.getString(0);
        int var14 = var5.getInt(1);
        l4 var15 = l4.c(var14, var13);
        d3.m(var5.o0);
        var5.o0.o0.b(var5, "Error querying database.");
        if (var5 == null || var5 == 0) {
            // jump to target [offset 3]
        }
        if (var5 != null && var5 != 0) {
            // jump to target [offset 5]
        }
        return l4.c;
        return var5;
        if (var5 == null || var5 == 0) {
            // jump to target [offset 5]
        }
        var5.close();
        throw var5.o0.o0;
    }

    public final long E(String p0, String[] p1) {
        SQLiteDatabase var1 = this.Z();
        Cursor var2 = var1.rawQuery(p0, p1);
        boolean var3 = var2.moveToFirst();
        if (var3 == null || var3 == 0) {
            // jump to target [offset 11]
        }
        long var7 = var2.getLong(0);
        var2.close();
        return var7;
        new SQLiteException("Database returned empty set");
        throw new SQLiteException("Database returned empty set");
        d3.m(this.q.o0);
        this.q.o0.o0.c("Database error", var7, new SQLiteException("Database returned empty set"));
        throw new SQLiteException("Database returned empty set");
        if (var2 == null || var2 == 0) {
            // jump to target [offset 5]
        }
        var2.close();
        throw var7;
    }

    public final long F(String p0, String[] p1, long p2) {
        SQLiteDatabase var1 = this.Z();
        Cursor var2 = var1.rawQuery(p0, p1);
        boolean var3 = var2.moveToFirst();
        if (var3 == null || var3 == 0) {
            // jump to target [offset 7]
        }
        long var7 = var2.getLong(0);
        var2.close();
        return var7;
        d3.m(this.q.o0);
        this.q.o0.o0.c("Database error", p0, 0);
        throw 0;
        if (var2 == null || var2 == 0) {
            // jump to target [offset 5]
        }
        var2.close();
        throw p0;
    }

    public final String G(String p0, String[] p1) {
        SQLiteDatabase var1 = this.Z();
        Cursor var2 = var1.rawQuery(p0, p1);
        boolean var3 = var2.moveToFirst();
        if (var3 == null || var3 == 0) {
            // jump to target [offset 11]
        }
        String var7 = var2.getString(0);
        var2.close();
        return var7;
        var2.close();
        return "";
        d3.m(this.q.o0);
        this.q.o0.o0.c("Database error", "", 0);
        throw 0;
        if (var2 == null || var2 == 0) {
            // jump to target [offset 5]
        }
        var2.close();
        throw "";
    }

    public final void H(ContentValues p0) {
        SQLiteDatabase var1 = this.Z();
        String var2 = p0.getAsString("app_id");
        if (var2 != null && var2 != 0) {
            // jump to target [offset 21]
        }
        d3.m(this.q.o0);
        v1 var7 = w1.m("app_id");
        this.q.o0.q0.b(var7, "Value of the primary key is not set.");
        return;
        new StringBuilder(10);
        StringBuilder var11 = new StringBuilder(10).append("Value of the primary key is not set.");
        String var12 = new StringBuilder(10).toString();
        int var13 = var7.update("consent_settings", this.q.o0.q0, var12, var12);
        if (var13 != null && var13 != 0) {
            // jump to target [offset 34]
        }
        long var17 = var7.insertWithOnConflict("consent_settings", 0, this.q.o0.q0, 5);
        if (this.q.o0.q0 != null && this.q.o0.q0 != 0) {
            // jump to target [offset 22]
        }
        d3.m(this.q.o0);
        v1 var22 = w1.m("consent_settings");
        v1 var23 = w1.m("app_id");
        this.q.o0.o0.c("Failed to insert/update table (got -1). key", var22, var23);
        return;
        d3.m(this.q.o0);
        v1 var27 = w1.m("consent_settings");
        v1 var28 = w1.m("app_id");
        this.q.o0.o0.d("Error storing into table. key", var27, var28, this.q.o0.o0);
        return;
    }

    public final d0 I(String p0, String p1, String p2) {
        k.d(p1);
        k.d(p2);
        this.i();
        this.j();
        List var5 = Arrays.asList(void);
        new ArrayList(var5);
        SQLiteDatabase var7 = this.Z();
        Object[] var8 = new ArrayList(var5).toArray(new String[0]);
        Cursor var9 = var7.query(p0, var8, "app_id=? and name=?", var8, 0, 0, 0);
        boolean var10 = var9.moveToFirst();
        if (var10 != null && var10 != 0) {
            // jump to target [offset 4]
        }
        long var14 = var9.getLong(0);
        long var15 = var9.getLong(1);
        long var16 = var9.getLong(2);
        boolean var17 = var9.isNull(3);
        if (var17 == null || var17 == 0) {
            // jump to target [offset 5]
        }
        long var21 = var9.getLong(3);
        boolean var22 = var9.isNull(4);
        if (var22 == null || var22 == 0) {
            // jump to target [offset 5]
        }
        long var26 = var9.getLong(4);
        Long var27 = Long.valueOf(var26, var22);
        boolean var28 = var9.isNull(5);
        if (var28 == null || var28 == 0) {
            // jump to target [offset 5]
        }
        long var32 = var9.getLong(5);
        Long var33 = Long.valueOf(var32, var28);
        boolean var34 = var9.isNull(6);
        if (var34 == null || var34 == 0) {
            // jump to target [offset 5]
        }
        long var38 = var9.getLong(6);
        Long var39 = Long.valueOf(var38, var34);
        boolean var40 = var9.isNull(7);
        if (var40 != null && var40 != 0) {
            // jump to target [offset 22]
        }
        long var44 = var9.getLong(7);
        if (0 != null && 0 != 0) {
            // jump to target [offset 3]
        }
        Boolean var48 = Boolean.valueOf(1);
        boolean var49 = var9.isNull(8);
        if (var49 == null || var49 == 0) {
            // jump to target [offset 5]
        }
        long var53 = var9.getLong(8);
        new d0(p1, p2, var14, r17, var15, r19, 0L, r21, var16, r23, var21, r25, var27, var33, var39, 0);
        boolean var55 = var9.moveToNext();
        if (var55 == null || var55 == 0) {
            // jump to target [offset 21]
        }
        d3.m(this.q.o0);
        v1 var60 = w1.m(p1);
        this.q.o0.o0.b(var60, "Got multiple records for event aggregates, expected one. appId");
        var9.close();
        return new d0(p1, p2, var14, r17, var15, r19, 0L, r21, var16, r23, var21, r25, var27, var33, var39, 0);
        d3.m(this.q.o0);
        v1 var65 = w1.m(p1);
        String var66 = this.q.s0.a(p2);
        this.q.o0.o0.d("Error querying events. appId", var65, var66, this.q.o0.o0);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 5]
        }
        var9.close();
        return var9;
        if (var9 == null || var9 == 0) {
            // jump to target [offset 5]
        }
        var9.close();
        throw this.q.o0.o0;
    }

    public final void J(String p0, d0 p1) {
        k.g(p1);
        this.i();
        this.j();
        new ContentValues();
        new ContentValues().put("app_id", p1.a);
        new ContentValues().put("name", p1.b);
        Long var7 = Long.valueOf(p1.c, p1.b);
        new ContentValues().put("lifetime_count", var7);
        Long var9 = Long.valueOf(p1.d, "lifetime_count");
        new ContentValues().put("current_bundle_count", var9);
        Long var11 = Long.valueOf(p1.f, "current_bundle_count");
        new ContentValues().put("last_fire_timestamp", var11);
        Long var13 = Long.valueOf(p1.g, "last_fire_timestamp");
        new ContentValues().put("last_bundled_timestamp", var13);
        new ContentValues().put("last_bundled_day", p1.h);
        new ContentValues().put("last_sampled_complex_event_id", p1.i);
        new ContentValues().put("last_sampling_rate", p1.j);
        Long var18 = Long.valueOf(p1.e, p1.j);
        new ContentValues().put("current_session_count", var18);
        if (p1.k == null || p1.k == 0) {
            // jump to target [offset 15]
        }
        boolean var23 = p1.k.booleanValue();
        if (var23 == null || var23 == 0) {
            // jump to target [offset 9]
        }
        Long var27 = Long.valueOf(1L, r5);
        new ContentValues().put("last_exempt_from_sampling", 0);
        SQLiteDatabase var29 = this.Z();
        long var30 = var29.insertWithOnConflict(p0, 0, new ContentValues(), 5);
        if (new ContentValues() != null && new ContentValues() != 0) {
            // jump to target [offset 21]
        }
        d3.m(this.q.o0);
        v1 var35 = w1.m(p1.a);
        this.q.o0.o0.b(var35, "Failed to insert/update event aggregates (got -1). appId");
        return;
        return;
        d3.m(this.q.o0);
        v1 var40 = w1.m(p1.a);
        this.q.o0.o0.c("Error storing event aggregates. appId", var40, this.q.o0.o0);
        return;
    }

    public final void K(String p0, String p1) {
        k.d(p1);
        this.i();
        this.j();
        SQLiteDatabase var4 = this.Z();
        int var5 = var4.delete(p0, "app_id=?", var4);
        return;
        d3.m(this.q.o0);
        v1 var8 = w1.m(p1);
        this.q.o0.o0.c("Error deleting snapshot. appId", var8, p0);
        return;
    }

    public final d9 L(String p0, long p1, byte[] p2, String p3, String p4, int p5, int p6, long p7, long p8, long p9) {
        boolean var1 = TextUtils.isEmpty(p3);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 15]
        }
        d3.m(this.q.o0);
        this.q.o0.v0.a("Upload uri is null or empty. Destination is unknown. Dropping batch. ");
        return 0;
        q5 var8 = s5.x();
        c9 var9 = e9.Q(var8, p2);
        i6[] var10 = i6.values();
        if (0 >= r3) {
            // jump to target [offset 14]
        }
        if (var10[idx].q != p5) {
            // jump to target [offset 3]
        }
        if (i6.p0 == i6.Y) {
            // jump to target [offset 89]
        }
        if (i6.p0 == i6.o0) {
            // jump to target [offset 85]
        }
        if (p6 <= 0) {
            // jump to target [offset 83]
        }
        new ArrayList();
        List var27 = var9.X.q();
        List var28 = DesugarCollections.unmodifiableList(var27);
        Iterator var29 = var28.iterator();
        boolean var30 = var29.hasNext();
        if (var30 == null || var30 == 0) {
            // jump to target [offset 36]
        }
        Object var34 = var29.next();
        c9 var35 = var34.k();
        var35.g();
        var35.X.U0(p6);
        g9 var38 = var35.i();
        boolean var39 = new ArrayList().add(var38);
        var9.g();
        var9.X.C();
        var9.g();
        var9.X.B(new ArrayList());
        new HashMap();
        if (this.q.o0.v0 == null || this.q.o0.v0 == 0) {
            // jump to target [offset 55]
        }
        String[] var48 = this.q.o0.v0.split("\r\n");
        if (0 >= "\r\n") {
            // jump to target [offset 45]
        }
        boolean var52 = var48[idx].isEmpty();
        if (var52 == null || var52 == 0) {
            // jump to target [offset 3]
        }
        String[] var56 = var48[idx].split("=", 2);
        if (r10 == 2) {
            // jump to target [offset 15]
        }
        d3.m(this.q.o0);
        this.q.o0.o0.b(var48[idx], "Invalid upload header: ");
        Object var62 = new HashMap().put(var56[idx], var56[idx]);
        g9 var63 = var9.i();
        new d9(p1, "Invalid upload header: ", var63, p3, new HashMap(), i6.p0, p7, var56[idx], p8, r10, p9, r12, p6);
        return new d9(p1, "Invalid upload header: ", var63, p3, new HashMap(), i6.p0, p7, var56[idx], p8, r10, p9, r12, p6);
        d3.m(this.q.o0);
        this.q.o0.o0.c("Failed to queued MeasurementBatch from upload_queue. appId", p0, new d9(p1, "Invalid upload header: ", var63, p3, new HashMap(), i6.p0, p7, var56[idx], p8, r10, p9, r12, p6));
        return 0;
    }

    public final String M() {
        Class var1 = this.q.t0.getClass();
        long var2 = System.currentTimeMillis();
        Object var3 = a1.T.a(0);
        Class var4 = var3.getClass();
        new StringBuilder("(upload_type = 1 AND ABS(creation_timestamp - ");
        StringBuilder var6 = new StringBuilder("(upload_type = 1 AND ABS(creation_timestamp - ").append(var2, r1);
        StringBuilder var7 = new StringBuilder("(upload_type = 1 AND ABS(creation_timestamp - ").append(") > ");
        StringBuilder var8 = new StringBuilder("(upload_type = 1 AND ABS(creation_timestamp - ").append(var3);
        StringBuilder var9 = new StringBuilder("(upload_type = 1 AND ABS(creation_timestamp - ").append(")");
        String var10 = new StringBuilder("(upload_type = 1 AND ABS(creation_timestamp - ").toString();
        Object var11 = a1.S.a(0);
        long var12 = var11.longValue();
        StringBuilder var13 = i.h(var2, r1, "(upload_type != 1 AND ABS(creation_timestamp - ", ") > ");
        String var14 = a0.b(var13, var12, r7, ")");
        int var15 = var10.length();
        int var16 = var14.length();
        new StringBuilder(var15);
        a0.m(new StringBuilder(var15), "(", var10, " OR ", var14);
        StringBuilder var19 = new StringBuilder(var15).append(")");
        String var20 = new StringBuilder(var15).toString();
        return var20;
    }

    public final void O(String p0, c8 p1) {
        this.i();
        this.j();
        k.d(p0);
        Class var4 = this.q.t0.getClass();
        long var5 = System.currentTimeMillis();
        Object var6 = a1.w0.a(0);
        long var7 = var6.longValue();
        if (r9 < 0) {
            // jump to target [offset 17]
        }
        Object var11 = a1.w0.a(0);
        long var12 = var11.longValue();
        if (var11 <= 0) {
            // jump to target [offset 24]
        }
        d3.m(this.q.o0);
        v1 var17 = w1.m(p0);
        Long var18 = Long.valueOf(var5, r2);
        Long var19 = Long.valueOf(p1.X, r8);
        this.q.o0.r0.d("Storing trigger URI outside of the max retention time span. appId, now, timestamp", var17, var18, var19);
        d3.m(this.q.o0);
        this.q.o0.w0.a("Saving trigger URI");
        new ContentValues();
        new ContentValues().put("app_id", p0);
        new ContentValues().put("trigger_uri", p1.q);
        Integer var26 = Integer.valueOf(p1.Y);
        new ContentValues().put("source", var26);
        Long var28 = Long.valueOf(p1.X, r8);
        new ContentValues().put("timestamp_millis", var28);
        SQLiteDatabase var30 = this.Z();
        long var31 = var30.insert("trigger_uris", 0, new ContentValues());
        if (var30 != null && var30 != 0) {
            // jump to target [offset 19]
        }
        d3.m(this.q.o0);
        v1 var36 = w1.m(p0);
        this.q.o0.o0.b(var36, "Failed to insert trigger URI (got -1). appId");
        return;
        return;
        d3.m(this.q.o0);
        v1 var41 = w1.m(p0);
        this.q.o0.o0.c("Error storing trigger URI. appId", var41, this.q.o0.o0);
        return;
    }

    public final void P(String p0, l4 p1) {
        k.g(p0);
        k.g(p1);
        this.i();
        this.j();
        new ContentValues();
        new ContentValues().put("app_id", p0);
        String var7 = p1.g();
        new ContentValues().put("consent_state", var7);
        Integer var9 = Integer.valueOf(p1.b);
        new ContentValues().put("consent_source", var9);
        this.H(new ContentValues());
        return;
    }

    public final void Q(String p0, l4 p1) {
        k.g(p0);
        this.i();
        this.j();
        l4 var4 = this.D(p0);
        this.P(p0, var4);
        new ContentValues();
        new ContentValues().put("app_id", p0);
        String var8 = p1.g();
        new ContentValues().put("storage_consent_at_bundling", var8);
        this.H(new ContentValues());
        return;
    }

    public final l4 R(String p0) {
        k.g(p0);
        this.i();
        this.j();
        String var4 = this.G("select storage_consent_at_bundling from consent_settings where app_id=? limit 1;", void);
        l4 var5 = l4.c(100, var4);
        return var5;
    }

    public final d0 S(String p0, k5 p1, String p2) {
        String var1 = p1.t();
        d0 var2 = this.I("events", p0, var1);
        if (var2 != null && var2 != 0) {
            // jump to target [offset 60]
        }
        d3.m(this.q.o0);
        v1 var7 = w1.m(p0);
        String var8 = this.q.s0.a(p2);
        this.q.o0.r0.c("Event aggregate wasn't created during raw event logging. appId, event", var7, var8);
        String var10 = p1.t();
        long var11 = p1.v();
        new d0(p0, var10, 1L, r7, 1L, r9, 1L, r11, var11, r13, 0L, r15, 0, 0, 0, 0);
        return new d0(p0, var10, 1L, r7, 1L, r9, 1L, r11, var11, r13, 0L, r15, 0, 0, 0, 0);
        new d0(var8.a, var8.b, r9, 1L, r11, var11, r13, 0L, var8.f, 0, var8.g, 0, var8.h, var8.i, var8.j, var8.k);
        return new d0(var8.a, var8.b, r9, 1L, r11, var11, r13, 0L, var8.f, 0, var8.g, 0, var8.h, var8.i, var8.j, var8.k);
    }

    public final boolean T() {
        File var1 = this.q.q.getDatabasePath("google_app_measurement.db");
        boolean var2 = var1.exists();
        return var2;
    }

    public final void U(String p0, long p1, long p2, y8 p3) {
        this.i();
        this.j();
        SQLiteDatabase var3 = this.Z();
        boolean var4 = TextUtils.isEmpty(p0);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 95]
        }
        if (" order by rowid limit 1;" == null || " order by rowid limit 1;" == 0) {
            // jump to target [offset 20]
        }
        String var11 = String.valueOf(p2, r24);
        String var12 = String.valueOf(p1, r22);
        String var13 = String.valueOf(p1, r22);
        if (" order by rowid limit 1;" == null || " order by rowid limit 1;" == 0) {
            // jump to target [offset 4]
        }
        int var17 = "rowid <= ? and ".length();
        new StringBuilder(var17);
        StringBuilder var19 = new StringBuilder(var17).append("select app_id, metadata_fingerprint from raw_events where ");
        StringBuilder var20 = new StringBuilder(var17).append("rowid <= ? and ");
        StringBuilder var21 = new StringBuilder(var17).append("app_id in (select app_id from apps where config_fetched_time >= ?) order by rowid limit 1;");
        String var22 = new StringBuilder(var17).toString();
        Cursor var23 = var3.rawQuery(var22, var13);
        boolean var24 = var23.moveToFirst();
        if (var24 != null && var24 != 0) {
            // jump to target [offset 4]
        }
        String var28 = var23.getString(0);
        String var29 = var23.getString(1);
        var23.close();
        if ("app_id in (select app_id from apps where config_fetched_time >= ?) order by rowid limit 1;" == null || "app_id in (select app_id from apps where config_fetched_time >= ?) order by rowid limit 1;" == 0) {
            // jump to target [offset 13]
        }
        String var34 = String.valueOf(p2, r24);
        if ("app_id in (select app_id from apps where config_fetched_time >= ?) order by rowid limit 1;" == null || "app_id in (select app_id from apps where config_fetched_time >= ?) order by rowid limit 1;" == 0) {
            // jump to target [offset 4]
        }
        int var38 = " and rowid <= ?".length();
        new StringBuilder(var38);
        StringBuilder var40 = new StringBuilder(var38).append(p0);
        StringBuilder var41 = new StringBuilder(var38).append(" and rowid <= ?");
        StringBuilder var42 = new StringBuilder(var38).append(var29);
        String var43 = new StringBuilder(var38).toString();
        Cursor var44 = var3.rawQuery(var43, var34);
        boolean var45 = var44.moveToFirst();
        if (var45 != null && var45 != 0) {
            // jump to target [offset 4]
        }
        String var49 = var44.getString(0);
        var44.close();
        Cursor var51 = var3.query("raw_events_metadata", void, "app_id = ? and metadata_fingerprint = ?", void, 0, 0, "rowid", "2");
        boolean var52 = var51.moveToFirst();
        if (var52 != null && var52 != 0) {
            // jump to target [offset 20]
        }
        d3.m(this.q.o0);
        v1 var57 = w1.m(p0);
        this.q.o0.o0.b(var57, "Raw event metadata record is missing. appId");
        byte[] var59 = var51.getBlob(0);
        t5 var60 = u5.V();
        c9 var61 = e9.Q(var60, var59);
        g9 var62 = var61.i();
        boolean var63 = var51.moveToNext();
        if (var63 == null || var63 == 0) {
            // jump to target [offset 18]
        }
        d3.m(this.q.o0);
        v1 var68 = w1.m(p0);
        this.q.o0.r0.b(var68, "Get multiple raw event metadata records, expected one. appId");
        var51.close();
        "Raw event metadata record is missing. appId".a = var62;
        if (var62 == null || var62 == 0) {
            // jump to target [offset 15]
        }
        String var75 = String.valueOf(p2, r24);
        Cursor var76 = var3.query("raw_events", var75, "app_id = ? and metadata_fingerprint = ? and rowid <= ?", var75, 0, 0, "rowid", 0);
        boolean var77 = var76.moveToFirst();
        if (var77 == null || var77 == 0) {
            // jump to target [offset 87]
        }
        long var81 = var76.getLong(0);
        byte[] var82 = var76.getBlob(3);
        j5 var83 = k5.A();
        c9 var84 = e9.Q(var83, var82);
        String var85 = var76.getString(var57);
        var84.g();
        var84.X.G(var85);
        long var88 = var76.getLong(2);
        var84.g();
        var84.X.H(var88, var84.X);
        g9 var91 = var84.i();
        boolean var92 = "Raw event metadata record is missing. appId".a(var81, "raw_events", var91);
        if (var92 != null && var92 != 0) {
            // jump to target [offset 20]
        }
        d3.m(this.q.o0);
        v1 var97 = w1.m(p0);
        this.q.o0.o0.c("Data loss. Failed to merge raw event. appId", var97, var92);
        boolean var99 = var76.moveToNext();
        if (var99 != null && var99 != 0) {
            // jump to target [offset -82]
        }
        d3.m(this.q.o0);
        v1 var104 = w1.m(p0);
        this.q.o0.r0.b(var104, "Raw event data disappeared while in transaction. appId");
        d3.m(this.q.o0);
        v1 var107 = w1.m(p0);
        this.q.o0.o0.c("Data loss. Failed to merge raw event metadata. appId", var107, this.q.o0.r0);
        d3.m(this.q.o0);
        v1 var110 = w1.m("Data loss. Failed to merge raw event. appId");
        this.q.o0.o0.c("Data loss. Error selecting raw event. appId", var110, this.q.o0.r0);
        if (var76 == null || var76 == 0) {
            // jump to target [offset 5]
        }
        var76.close();
        return;
        if (var76 == null || var76 == 0) {
            // jump to target [offset 5]
        }
        var76.close();
        // ... (1 additional opcodes)
    }

    public final void W() {
        this.j();
        SQLiteDatabase var2 = this.Z();
        var2.beginTransaction();
        return;
    }

    public final void X() {
        this.j();
        SQLiteDatabase var2 = this.Z();
        var2.setTransactionSuccessful();
        return;
    }

    public final void Y() {
        this.j();
        SQLiteDatabase var2 = this.Z();
        var2.endTransaction();
        return;
    }

    public final SQLiteDatabase Z() {
        this.i();
        SQLiteDatabase var2 = this.Z.getWritableDatabase();
        return var2;
        d3.m(this.q.o0);
        this.q.o0.r0.b(var2, "Error opening database");
        throw var2;
    }

    public final void a0(String p0) {
        this.K("events_snapshot", p0);
        List var2 = Collections.singletonList("name");
        SQLiteDatabase var3 = this.Z();
        Object[] var4 = var2.toArray(new String[0]);
        Cursor var5 = var3.query("events", var4, "app_id=?", var4, 0, 0, 0);
        boolean var6 = var5.moveToFirst();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 52]
        }
        String var10 = var5.getString(0);
        if (var10 == null || var10 == 0) {
            // jump to target [offset 19]
        }
        d0 var14 = this.I("events", p0, var10);
        if (var14 == null || var14 == 0) {
            // jump to target [offset 11]
        }
        this.J("events_snapshot", var14);
        boolean var19 = var5.moveToNext();
        if (var19 != null && var19 != 0) {
            // jump to target [offset -27]
        }
        d3.m(this.q.o0);
        v1 var24 = w1.m("events_snapshot");
        this.q.o0.o0.c("Error creating snapshot. appId", var24, "events_snapshot");
        if (var5 == null || var5 == 0) {
            // jump to target [offset 5]
        }
        var5.close();
        return;
        if (var5 == null || var5 == 0) {
            // jump to target [offset 5]
        }
        var5.close();
        throw var24;
    }

    public final void b0(String p0) {
        List var1 = Arrays.asList(tmp);
        new ArrayList(var1);
        d0 var3 = this.I("events", p0, "_f");
        d0 var4 = this.I("events", p0, "_v");
        this.K("events", p0);
        SQLiteDatabase var6 = this.Z();
        Object[] var7 = new ArrayList(var1).toArray(new String[0]);
        Cursor var8 = var6.query("events_snapshot", var7, "app_id=?", var7, 0, 0, 0);
        boolean var9 = var8.moveToFirst();
        if (var9 != null && var9 != 0) {
            // jump to target [offset 19]
        }
        var8.close();
        if (var3 == null || var3 == 0) {
            // jump to target [offset 7]
        }
        this.J("events", var3);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 107]
        }
        this.J("events", var4);
        String var22 = var8.getString(0);
        long var23 = var8.getLong(1);
        if (0 < 0) {
            // jump to target [offset 17]
        }
        boolean var27 = "_f".equals(var22);
        if (var27 == null || var27 == 0) {
            // jump to target [offset 4]
        }
        boolean var31 = "_v".equals(var22);
        if (var31 == null || var31 == 0) {
            // jump to target [offset 3]
        }
        if (var22 == null || var22 == 0) {
            // jump to target [offset 16]
        }
        d0 var38 = this.I("events_snapshot", p0, var22);
        if (var38 == null || var38 == 0) {
            // jump to target [offset 10]
        }
        this.J("events", var38);
        boolean var43 = var8.moveToNext();
        if (var43 != null && var43 != 0) {
            // jump to target [offset -50]
        }
        d3.m(this.q.o0);
        v1 var48 = w1.m(p0);
        this.q.o0.o0.c("Error querying snapshot. appId", var48, var43);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 5]
        }
        var8.close();
        if (1 != null && 1 != 0) {
            // jump to target [offset 5]
        }
        if (var3 == null || var3 == 0) {
            // jump to target [offset 3]
        }
        if (0 != null && 0 != 0) {
            // jump to target [offset 5]
        }
        if (var4 == null || var4 == 0) {
            // jump to target [offset 3]
        }
        this.K("events_snapshot", p0);
        return;
        if (var8 == null || var8 == 0) {
            // jump to target [offset 5]
        }
        var8.close();
        if (1 != null && 1 != 0) {
            // jump to target [offset 9]
        }
        if (var3 != null && var3 != 0) {
            // jump to target [offset 3]
        }
        this.J("events", var3);
        if (0 != null && 0 != 0) {
            // jump to target [offset 7]
        }
        if (var4 == null || var4 == 0) {
            // jump to target [offset 5]
        }
        this.J("events", var4);
        this.K("events_snapshot", p0);
        throw var43;
    }

    public final void c0(String p0, String p1) {
        k.d(p0);
        k.d(p1);
        this.i();
        this.j();
        SQLiteDatabase var5 = this.Z();
        int var6 = var5.delete("user_attributes", "app_id=? and name=?", var5);
        return;
        d3.m(this.q.o0);
        v1 var9 = w1.m(p0);
        String var10 = this.q.s0.c(p1);
        this.q.o0.o0.d("Error deleting user property. appId", var9, var10, var5);
        return;
    }

    public final boolean d0(h9 p0) {
        this.i();
        this.j();
        h9 var3 = this.e0(p0.a, p0.c);
        if (var3 != null && var3 != 0) {
            // jump to target [offset 72]
        }
        boolean var7 = j9.i0(p0.c);
        if (var7 == null || var7 == 0) {
            // jump to target [offset 38]
        }
        long var11 = this.E("select count(1) from user_attributes where app_id=? and name not like '!_%' escape '!'", var7);
        int var12 = this.q.Z.q(p0.a, a1.W);
        int var13 = Math.min(var12, 100);
        int var14 = Math.max(var13, 25);
        if (100 >= 0) {
            // jump to target [offset 29]
        }
        boolean var18 = "_npa".equals(p0.c);
        if (var18 != null && var18 != 0) {
            // jump to target [offset 22]
        }
        long var22 = this.E("select count(1) from user_attributes where app_id=? and origin=? AND name like '!_%' escape '!'", var18);
        if (100 < 0) {
            // jump to target [offset 4]
        }
        return 0;
        new ContentValues();
        new ContentValues().put("app_id", p0.a);
        new ContentValues().put("origin", p0.b);
        new ContentValues().put("name", p0.c);
        Long var31 = Long.valueOf(0.d, 25L);
        new ContentValues().put("set_timestamp", var31);
        v.V(new ContentValues(), 0.e);
        SQLiteDatabase var34 = this.Z();
        long var35 = var34.insertWithOnConflict("user_attributes", 0, new ContentValues(), 5);
        if (var34 != null && var34 != 0) {
            // jump to target [offset 36]
        }
        d3.m(this.q.o0);
        v1 var40 = w1.m(p0.a);
        this.q.o0.o0.b(var40, "Failed to insert/update user property (got -1). appId");
        d3.m(this.q.o0);
        v1 var43 = w1.m(p0.a);
        this.q.o0.o0.c("Error storing user property. appId", var43, this.q.o0.o0);
        return 1;
    }

    public final h9 e0(String p0, String p1) {
        k.d(p0);
        k.d(p1);
        this.i();
        this.j();
        SQLiteDatabase var5 = this.Z();
        Cursor var6 = var5.query("user_attributes", var5, "app_id=? and name=?", var5, 0, 0, 0);
        boolean var7 = var6.moveToFirst();
        if (var7 != null && var7 != 0) {
            // jump to target [offset 4]
        }
        long var11 = var6.getLong(0);
        Object var12 = this.v(var6, 1);
        if (var12 != null && var12 != 0) {
            // jump to target [offset 3]
        }
        String var16 = var6.getString(2);
        new h9(p0, var16, p1, var11, 0, var12);
        boolean var18 = var6.moveToNext();
        if (var18 == null || var18 == 0) {
            // jump to target [offset 25]
        }
        d3.m(this.q.o0);
        v1 var23 = w1.m(p0);
        this.q.o0.o0.b(var23, "Got multiple records for user property, expected one. appId");
        var6.close();
        return new h9(p0, var16, p1, var11, 0, var12);
        d3.m(this.q.o0);
        v1 var28 = w1.m(var23);
        String var29 = this.q.s0.c("Got multiple records for user property, expected one. appId");
        this.q.o0.o0.d("Error querying user property. appId", var28, var29, var23);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 5]
        }
        var6.close();
        return var6;
        if (var6 == null || var6 == 0) {
            // jump to target [offset 5]
        }
        var6.close();
        throw var23;
    }

    public final List f0(String p0) {
        k.d(p0);
        this.i();
        this.j();
        new ArrayList();
        SQLiteDatabase var5 = this.Z();
        Cursor var6 = var5.query("user_attributes", var5, "app_id=?", var5, 0, 0, "rowid", "1000");
        boolean var7 = var6.moveToFirst();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 95]
        }
        String var11 = var6.getString(0);
        String var12 = var6.getString(1);
        if (var12 != null && var12 != 0) {
            // jump to target [offset 4]
        }
        long var16 = var6.getLong(2);
        Object var17 = this.v(var6, 3);
        if (var17 != null && var17 != 0) {
            // jump to target [offset 23]
        }
        d3.m(this.q.o0);
        v1 var22 = w1.m(p0);
        this.q.o0.o0.b(var22, "Read invalid user property value, ignoring it. appId");
        new h9(new ArrayList(), "", var11, var16, 0, var17);
        boolean var25 = new ArrayList().add(new h9(new ArrayList(), "", var11, var16, 0, var17));
        boolean var26 = var6.moveToNext();
        if (var26 != null && var26 != 0) {
            // jump to target [offset 3]
        }
        d3.m(this.q.o0);
        v1 var31 = w1.m(new ArrayList());
        this.q.o0.o0.c("Error querying user properties. appId", var31, new ArrayList());
        if (var6 == null || var6 == 0) {
            // jump to target [offset 5]
        }
        var6.close();
        return Collections.EMPTY_LIST;
        if (var6 == null || var6 == 0) {
            // jump to target [offset 5]
        }
        var6.close();
        throw this.q.o0.o0;
    }

    public final List g0(String p0, String p1, String p2) {
        k.d(p0);
        this.i();
        this.j();
        new ArrayList();
        new ArrayList(3);
        boolean var6 = new ArrayList(3).add(p0);
        new StringBuilder("app_id=?");
        boolean var8 = TextUtils.isEmpty(p1);
        if (var8 != null && var8 != 0) {
            // jump to target [offset 19]
        }
        boolean var12 = new ArrayList(3).add(p1);
        StringBuilder var13 = new StringBuilder("app_id=?").append(" and origin=?");
        boolean var14 = TextUtils.isEmpty(p2);
        if (var14 != null && var14 != 0) {
            // jump to target [offset 34]
        }
        String var18 = String.valueOf(p2);
        int var19 = var18.length();
        new StringBuilder(var19);
        StringBuilder var21 = new StringBuilder(var19).append(p2);
        StringBuilder var22 = new StringBuilder(var19).append("*");
        String var23 = new StringBuilder(var19).toString();
        boolean var24 = new ArrayList(3).add(var23);
        StringBuilder var25 = new StringBuilder("app_id=?").append(" and name glob ?");
        int var26 = new ArrayList(3).size();
        Object[] var27 = new ArrayList(3).toArray(new String[var26]);
        SQLiteDatabase var28 = this.Z();
        String var29 = new StringBuilder("app_id=?").toString();
        Cursor var30 = var28.query("user_attributes", var28, var29, var27, 0, 0, "rowid", "1001");
        boolean var31 = var30.moveToFirst();
        if (var31 != null && var31 != 0) {
            // jump to target [offset 4]
        }
        int var35 = new ArrayList().size();
        if (var35 < 1000) {
            // jump to target [offset 22]
        }
        d3.m(this.q.o0);
        Integer var40 = Integer.valueOf(1000);
        this.q.o0.o0.b(var40, "Read more than the max allowed user properties, ignoring excess");
        String var42 = var30.getString(0);
        long var43 = var30.getLong(1);
        Object var44 = this.v(var30, 2);
        String var45 = var30.getString(3);
        if (var44 != null && var44 != 0) {
            // jump to target [offset 23]
        }
        d3.m(this.q.o0);
        v1 var50 = w1.m(p0);
        this.q.o0.o0.d("(2)Read invalid user property value, ignoring it", var50, var45, this.q.o0.o0);
        new h9(p0, var45, var42, var43, r20, var44);
        boolean var53 = new ArrayList().add(new h9(p0, var45, var42, var43, r20, var44));
        boolean var54 = var30.moveToNext();
        if (var54 != null && var54 != 0) {
            // jump to target [offset 3]
        }
        d3.m(this.q.o0);
        v1 var59 = w1.m(p0);
        this.q.o0.o0.d("(2)Error querying user properties", var59, p1, this.q.o0.o0);
        if (0 == null || 0 == 0) {
            // jump to target [offset 5]
        }
        0.close();
        return Collections.EMPTY_LIST;
        if (0 == null || 0 == 0) {
            // jump to target [offset 5]
        }
        0.close();
        throw this.q.o0.o0;
    }

    public final boolean h0(h p0) {
        this.i();
        this.j();
        k.g(p0.q);
        h9 var4 = this.e0(p0.q, p0.Y.X);
        if (var4 != null && var4 != 0) {
            // jump to target [offset 23]
        }
        long var8 = this.E("SELECT COUNT(1) FROM conditional_properties WHERE app_id=?", var4);
        if (r6 >= 0) {
            // jump to target [offset 3]
        }
        return 0;
        new ContentValues();
        new ContentValues().put("app_id", p0.q);
        new ContentValues().put("origin", 0.X);
        new ContentValues().put("name", 0.Y.X);
        Object var17 = 0.Y.k();
        k.g(var17);
        v.V(new ContentValues(), var17);
        Boolean var20 = Boolean.valueOf(0.n0);
        new ContentValues().put("active", var20);
        new ContentValues().put("trigger_event_name", 0.o0);
        Long var23 = Long.valueOf(0.q0, "trigger_event_name");
        new ContentValues().put("trigger_timeout", var23);
        d3.k(this.q.r0);
        byte[] var26 = j9.O(0.p0);
        new ContentValues().put("timed_out_event", var26);
        Long var28 = Long.valueOf(0.Z, r6);
        new ContentValues().put("creation_timestamp", var28);
        d3.k(this.q.r0);
        byte[] var31 = j9.O(0.r0);
        new ContentValues().put("triggered_event", var31);
        Long var33 = Long.valueOf(0.Y.Y, "triggered_event");
        new ContentValues().put("triggered_timestamp", var33);
        Long var35 = Long.valueOf(0.s0, "triggered_timestamp");
        new ContentValues().put("time_to_live", var35);
        byte[] var37 = j9.O(0.t0);
        new ContentValues().put("expired_event", var37);
        SQLiteDatabase var39 = this.Z();
        long var40 = var39.insertWithOnConflict("conditional_properties", 0, new ContentValues(), 5);
        if (var39 != null && var39 != 0) {
            // jump to target [offset 32]
        }
        d3.m(this.q.o0);
        v1 var45 = w1.m(p0.q);
        this.q.o0.o0.b(var45, "Failed to insert/update conditional user property (got -1)");
        d3.m(this.q.o0);
        v1 var48 = w1.m(p0.q);
        this.q.o0.o0.c("Error storing conditional user property", var48, this.q.o0.o0);
        return 1;
    }

    public final h i0(String p0, String p1) {
        k.d(p0);
        k.d(p1);
        this.i();
        this.j();
        SQLiteDatabase var5 = this.Z();
        Cursor var6 = var5.query("conditional_properties", var5, "app_id=? and name=?", var5, 0, 0, 0);
        boolean var7 = var6.moveToFirst();
        if (var7 != null && var7 != 0) {
            // jump to target [offset 4]
        }
        String var11 = var6.getString(0);
        if (var11 != null && var11 != 0) {
            // jump to target [offset 4]
        }
        Object var15 = this.v(var6, 1);
        int var16 = var6.getInt(2);
        if (var16 == null || var16 == 0) {
            // jump to target [offset 5]
        }
        String var20 = var6.getString(3);
        long var21 = var6.getLong(4);
        b9.T(this.X.p0);
        byte[] var23 = var6.getBlob(5);
        Parcelable var24 = this.X.p0.I(var23, h0.CREATOR);
        long var25 = var6.getLong(6);
        b9.T(this.X.p0);
        byte[] var27 = var6.getBlob(7);
        Parcelable var28 = this.X.p0.I(var27, h0.CREATOR);
        long var29 = var6.getLong(8);
        long var30 = var6.getLong(9);
        b9.T(this.X.p0);
        byte[] var32 = var6.getBlob(10);
        Parcelable var33 = this.X.p0.I(var32, h0.CREATOR);
        new f9(var29, r4, var15, p1, "");
        new h(p0, "", new f9(var29, r4, var15, p1, ""), var25, 0, 0, var20, var24, var21, "time_to_live", var28, var30, r24, var33);
        boolean var36 = var6.moveToNext();
        if (var36 == null || var36 == 0) {
            // jump to target [offset 27]
        }
        d3.m(this.q.o0);
        v1 var41 = w1.m(p0);
        String var42 = this.q.s0.c(p1);
        this.q.o0.o0.c("Got multiple records for conditional property, expected one", var41, var42);
        var6.close();
        return new h(p0, "", new f9(var29, r4, var15, p1, ""), var25, 0, 0, var20, var24, var21, "time_to_live", var28, var30, r24, var33);
        d3.m(this.q.o0);
        v1 var47 = w1.m(p0);
        String var48 = this.q.s0.c(p1);
        this.q.o0.o0.d("Error querying conditional property", var47, var48, this.q.o0.o0);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 5]
        }
        var6.close();
        return var6;
        if (var6 == null || var6 == 0) {
            // jump to target [offset 5]
        }
        var6.close();
        throw this.q.o0.o0;
    }

    public final void j0(String p0, String p1) {
        k.d(p0);
        k.d(p1);
        this.i();
        this.j();
        SQLiteDatabase var5 = this.Z();
        int var6 = var5.delete("conditional_properties", "app_id=? and name=?", var5);
        return;
        d3.m(this.q.o0);
        v1 var9 = w1.m(p0);
        String var10 = this.q.s0.c(p1);
        this.q.o0.o0.d("Error deleting conditional property", var9, var10, var5);
        return;
    }

    public final List k0(String p0, String p1, String p2) {
        k.d(p0);
        this.i();
        this.j();
        new ArrayList(3);
        boolean var5 = new ArrayList(3).add(p0);
        new StringBuilder("app_id=?");
        boolean var7 = TextUtils.isEmpty(p1);
        if (var7 != null && var7 != 0) {
            // jump to target [offset 10]
        }
        boolean var11 = new ArrayList(3).add(p1);
        StringBuilder var12 = new StringBuilder("app_id=?").append(" and origin=?");
        boolean var13 = TextUtils.isEmpty(p2);
        if (var13 != null && var13 != 0) {
            // jump to target [offset 20]
        }
        String var17 = String.valueOf(p2);
        String var18 = var17.concat("*");
        boolean var19 = new ArrayList(3).add(var18);
        StringBuilder var20 = new StringBuilder("app_id=?").append(" and name glob ?");
        int var21 = new ArrayList(3).size();
        Object[] var22 = new ArrayList(3).toArray(new String[var21]);
        String var23 = new StringBuilder("app_id=?").toString();
        List var24 = this.l0(var23, var22);
        return var24;
    }

    public final void l() {
        return;
    }

    public final List l0(String p0, String[] p1) {
        this.i();
        this.j();
        new ArrayList();
        SQLiteDatabase var4 = this.Z();
        Cursor var5 = var4.query("conditional_properties", var4, p0, p1, 0, 0, "rowid", "1001");
        boolean var6 = var5.moveToFirst();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 190]
        }
        int var10 = new ArrayList().size();
        if (var10 < 1000) {
            // jump to target [offset 26]
        }
        d3.m(this.q.o0);
        Integer var15 = Integer.valueOf(1000);
        this.q.o0.o0.b(var15, "Read more than the max allowed conditional properties, ignoring extra");
        String var17 = var5.getString(0);
        String var18 = var5.getString(1);
        String var19 = var5.getString(2);
        Object var20 = this.v(var5, 3);
        int var21 = var5.getInt(4);
        if (var21 == null || var21 == 0) {
            // jump to target [offset 5]
        }
        String var25 = var5.getString(5);
        long var26 = var5.getLong(6);
        b9.T(this.X.p0);
        byte[] var28 = var5.getBlob(7);
        Parcelable var29 = this.X.p0.I(var28, h0.CREATOR);
        long var30 = var5.getLong(8);
        b9.T(this.X.p0);
        byte[] var32 = var5.getBlob(9);
        Parcelable var33 = this.X.p0.I(var32, h0.CREATOR);
        long var34 = var5.getLong(10);
        long var35 = var5.getLong(11);
        b9.T(this.X.p0);
        byte[] var37 = var5.getBlob(12);
        Parcelable var38 = this.X.p0.I(var37, h0.CREATOR);
        new f9(var34, p1, var20, var19, var18);
        new h(var17, var18, new f9(var34, p1, var20, var19, var18), var30, "trigger_event_name", 0, var25, var29, var26, "triggered_timestamp", var33, var35, r26, var38);
        boolean var41 = new ArrayList().add(new h(var17, var18, new f9(var34, p1, var20, var19, var18), var30, "trigger_event_name", 0, var25, var29, var26, "triggered_timestamp", var33, var35, r26, var38));
        boolean var42 = var5.moveToNext();
        if (var42 != null && var42 != 0) {
            // jump to target [offset -171]
        }
        d3.m(this.q.o0);
        this.q.o0.o0.b(new ArrayList(), "Error querying conditional user property value");
        if (var5 == null || var5 == 0) {
            // jump to target [offset 5]
        }
        var5.close();
        return Collections.EMPTY_LIST;
        if (var5 == null || var5 == 0) {
            // jump to target [offset 5]
        }
        var5.close();
        throw Collections.EMPTY_LIST;
    }

    public final long m(String p0, s5 p1, String p2, Map p3, i6 p4, Long p5) {
        this.i();
        this.j();
        k.g(p1);
        k.d(p0);
        this.i();
        this.j();
        boolean var7 = this.T();
        if (var7 != null && var7 != 0) {
            // jump to target [offset 4]
        }
        long var11 = this.X.r0.o0.a();
        Class var12 = this.q.t0.getClass();
        long var13 = SystemClock.elapsedRealtime();
        long var14 = Math.abs(var11, r9);
        Object var15 = a1.N.a(0);
        long var16 = var15.longValue();
        if (var15 <= 0) {
            // jump to target [offset 104]
        }
        this.X.r0.o0.b(var13, r13);
        this.i();
        this.j();
        boolean var23 = this.T();
        if (var23 != null && var23 != 0) {
            // jump to target [offset 3]
        }
        SQLiteDatabase var27 = this.Z();
        String var28 = this.M();
        int var29 = var27.delete("upload_queue", var28, new String[0]);
        if (var29 <= 0) {
            // jump to target [offset 16]
        }
        d3.m(this.q.o0);
        Integer var34 = Integer.valueOf(var29);
        this.q.o0.w0.b(var34, "Deleted stale MeasurementBatch rows from upload_queue. rowsDeleted");
        k.d(p0);
        this.i();
        this.j();
        int var39 = this.q.Z.q(p0, a1.A);
        if (var39 <= 0) {
            // jump to target [offset 35]
        }
        SQLiteDatabase var43 = this.Z();
        String var44 = String.valueOf(var39);
        int var45 = var43.delete("upload_queue", "rowid in (SELECT rowid FROM upload_queue WHERE app_id=? ORDER BY rowid DESC LIMIT -1 OFFSET ?)", var44);
        d3.m(this.q.o0);
        v1 var47 = w1.m(p0);
        this.q.o0.o0.c("Error deleting over the limit queued batches. appId", var47, var44);
        new ArrayList();
        Set var50 = p3.entrySet();
        Iterator var51 = var50.iterator();
        boolean var52 = var51.hasNext();
        if (var52 == null || var52 == 0) {
            // jump to target [offset 63]
        }
        Object var56 = var51.next();
        Object var57 = var56.getKey();
        Object var58 = var56.getValue();
        String var59 = String.valueOf(var57);
        int var60 = var59.length();
        String var61 = String.valueOf(var58);
        int var62 = var61.length();
        new StringBuilder(var60);
        StringBuilder var64 = new StringBuilder(var60).append(var57);
        StringBuilder var65 = new StringBuilder(var60).append("=");
        StringBuilder var66 = new StringBuilder(var60).append(var58);
        String var67 = new StringBuilder(var60).toString();
        boolean var68 = new ArrayList().add(var67);
        byte[] var69 = p1.e();
        new ContentValues();
        new ContentValues().put("app_id", p0);
        new ContentValues().put("measurement_batch", var69);
        new ContentValues().put("upload_uri", p2);
        new StringBuilder();
        Iterator var75 = new ArrayList().iterator();
        boolean var76 = var75.hasNext();
        if (var76 == null || var76 == 0) {
            // jump to target [offset 23]
        }
        Object var80 = var75.next();
        StringBuilder var81 = new StringBuilder().append(var80);
        boolean var82 = var75.hasNext();
        if (var82 == null || var82 == 0) {
            // jump to target [offset 8]
        }
        StringBuilder var86 = new StringBuilder().append("\r\n");
        String var87 = new StringBuilder().toString();
        new ContentValues().put("upload_headers", var87);
        Integer var89 = Integer.valueOf(p4.q);
        new ContentValues().put("upload_type", var89);
        Class var91 = this.q.t0.getClass();
        long var92 = System.currentTimeMillis();
        Long var93 = Long.valueOf(var92, var60);
        new ContentValues().put("creation_timestamp", var93);
        Integer var95 = Integer.valueOf(0);
        new ContentValues().put("retry_count", var95);
        if (p5 == null || p5 == 0) {
            // jump to target [offset 7]
        }
        new ContentValues().put("associated_row_id", p5);
        SQLiteDatabase var101 = this.Z();
        long var102 = var101.insert("upload_queue", 0, new ContentValues());
        if (var101 != null && var101 != 0) {
            // jump to target [offset 15]
        }
        d3.m(this.q.o0);
        this.q.o0.o0.b(p0, "Failed to insert MeasurementBatch (got -1) to upload_queue. appId");
        return var102;
        d3.m(this.q.o0);
        this.q.o0.o0.c("Error storing MeasurementBatch to upload_queue. appId", p0, this.q.o0.o0);
        return var102;
    }

    public final d2 m0(String p0) {
        k.d(p0);
        this.i();
        this.j();
        SQLiteDatabase var4 = this.Z();
        Cursor var5 = var4.query("apps", var4, "app_id=?", var4, 0, 0, 0);
        boolean var6 = var5.moveToFirst();
        if (var6 != null && var6 != 0) {
            // jump to target [offset 4]
        }
        new d2(this.X.u0, p0);
        l4 var11 = this.X.a(p0);
        boolean var12 = var11.i(k4.Y);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 13]
        }
        String var16 = var5.getString(0);
        new d2(this.X.u0, p0).F(var16);
        String var18 = var5.getString(1);
        new d2(this.X.u0, p0).H(var18);
        l4 var20 = this.X.a(p0);
        boolean var21 = var20.i(k4.X);
        if (var21 == null || var21 == 0) {
            // jump to target [offset 10]
        }
        String var25 = var5.getString(2);
        new d2(this.X.u0, p0).I(var25);
        long var27 = var5.getLong(3);
        new d2(this.X.u0, p0).e(var27, k4.X);
        long var29 = var5.getLong(4);
        new d2(this.X.u0, p0).L(var29, k4.X);
        long var31 = var5.getLong(5);
        new d2(this.X.u0, p0).M(var31, k4.X);
        String var33 = var5.getString(6);
        new d2(this.X.u0, p0).O(var33);
        String var35 = var5.getString(7);
        new d2(this.X.u0, p0).R(var35);
        long var37 = var5.getLong(8);
        new d2(this.X.u0, p0).S(var37, k4.X);
        long var39 = var5.getLong(9);
        new d2(this.X.u0, p0).a(var39, k4.X);
        boolean var41 = var5.isNull(10);
        if (var41 != null && var41 != 0) {
            // jump to target [offset 8]
        }
        int var45 = var5.getInt(10);
        if (var45 == null || var45 == 0) {
            // jump to target [offset 4]
        }
        new d2(this.X.u0, p0).d(0);
        long var50 = var5.getLong(11);
        new d2(this.X.u0, p0).i(var50, var41);
        long var52 = var5.getLong(12);
        new d2(this.X.u0, p0).j(var52, var41);
        long var54 = var5.getLong(13);
        new d2(this.X.u0, p0).k(var54, var41);
        long var56 = var5.getLong(14);
        new d2(this.X.u0, p0).l(var56, var41);
        long var58 = var5.getLong(15);
        new d2(this.X.u0, p0).f(var58, var41);
        long var60 = var5.getLong(16);
        new d2(this.X.u0, p0).g(var60, var41);
        boolean var62 = var5.isNull(17);
        if (var62 == null || var62 == 0) {
            // jump to target [offset 6]
        }
        int var66 = var5.getInt(-2147483648L);
        new d2(this.X.u0, p0).Q(var66, var62);
        String var68 = var5.getString(18);
        new d2(this.X.u0, p0).K(var68);
        long var70 = var5.getLong(19);
        new d2(this.X.u0, p0).n(var70, var62);
        long var72 = var5.getLong(20);
        new d2(this.X.u0, p0).m(var72, var62);
        String var74 = var5.getString(21);
        new d2(this.X.u0, p0).v(var74);
        boolean var76 = var5.isNull(23);
        if (var76 != null && var76 != 0) {
            // jump to target [offset 8]
        }
        int var80 = var5.getInt(23);
        if (var80 == null || var80 == 0) {
            // jump to target [offset 4]
        }
        d3.m(new d2(this.X.u0, p0).a.p0);
        new d2(this.X.u0, p0).a.p0.i();
        if (new d2(this.X.u0, p0).p == 0) {
            // jump to target [offset 4]
        }
        new d2(this.X.u0, p0).Q = new d2(this.X.u0, p0).Q;
        new d2(this.X.u0, p0).p = 0;
        boolean var91 = var5.isNull(25);
        if (var91 == null || var91 == 0) {
            // jump to target [offset 5]
        }
        long var95 = var5.getLong(0L);
        new d2(this.X.u0, p0).c(var95, var91);
        boolean var97 = var5.isNull(26);
        if (var97 != null && var97 != 0) {
            // jump to target [offset 20]
        }
        String var101 = var5.getString(26);
        String[] var102 = var101.split(",", -1);
        List var103 = Arrays.asList(var102);
        new d2(this.X.u0, p0).x(var103);
        l4 var105 = this.X.a(p0);
        boolean var106 = var105.i(k4.Y);
        if (var106 == null || var106 == 0) {
            // jump to target [offset 34]
        }
        String var110 = var5.getString(28);
        d3.m(new d2(this.X.u0, p0).a.p0);
        new d2(this.X.u0, p0).a.p0.i();
        boolean var113 = Objects.equals(new d2(this.X.u0, p0).t, var110);
        new d2(this.X.u0, p0).Q = new d2(this.X.u0, p0).Q;
        new d2(this.X.u0, p0).t = var110;
        boolean var116 = var5.isNull(29);
        if (var116 != null && var116 != 0) {
            // jump to target [offset 10]
        }
        int var120 = var5.getInt(29);
        // ... (250 additional opcodes)
    }

    public final List n(String p0, j8 p1, int p2) {
        k.d(p0);
        this.i();
        this.j();
        SQLiteDatabase var4 = this.Z();
        String var5 = v.N(p1.q);
        String var6 = this.M();
        int var7 = var5.length();
        int var8 = var6.length();
        new StringBuilder(var7);
        StringBuilder var10 = new StringBuilder(var7).append("app_id=?");
        StringBuilder var11 = new StringBuilder(var7).append(var5);
        StringBuilder var12 = new StringBuilder(var7).append(" AND NOT ");
        StringBuilder var13 = new StringBuilder(var7).append(var6);
        String var14 = new StringBuilder(var7).toString();
        if (p2 <= 0) {
            // jump to target [offset 8]
        }
        String var18 = String.valueOf(p2);
        Cursor var19 = var4.query("upload_queue", var4, var14, var14, 0, 0, "creation_timestamp ASC", 0);
        new ArrayList();
        boolean var21 = var19.moveToNext();
        if (var21 == null || var21 == 0) {
            // jump to target [offset 67]
        }
        long var25 = var19.getLong(0);
        byte[] var26 = var19.getBlob(2);
        String var27 = var19.getString(3);
        String var28 = var19.getString(4);
        int var29 = var19.getInt(5);
        int var30 = var19.getInt(6);
        long var31 = var19.getLong(7);
        long var32 = var19.getLong(8);
        long var33 = var19.getLong(9);
        d9 var34 = this.L(p0, var25, var14, var26, var27, var28, var29, var30, var31, "associated_row_id", var32, r15, var33, r17);
        if (var34 == null || var34 == 0) {
            // jump to target [offset -61]
        }
        boolean var38 = new ArrayList().add(var34);
        d3.m(this.q.o0);
        this.q.o0.o0.c("Error to querying MeasurementBatch from upload_queue. appId", p0, new ArrayList());
        if (var19 == null || var19 == 0) {
            // jump to target [offset 5]
        }
        var19.close();
        return Collections.EMPTY_LIST;
        if (var19 == null || var19 == 0) {
            // jump to target [offset 5]
        }
        var19.close();
        throw Collections.EMPTY_LIST;
    }

    public final void n0(d2 p0, boolean p1) {
        this.i();
        this.j();
        String var3 = p0.D();
        k.g(var3);
        new ContentValues();
        new ContentValues().put("app_id", var3);
        if (p1 == null || p1 == 0) {
            // jump to target [offset 6]
        }
        new ContentValues().put("app_instance_id", 0);
        l4 var11 = this.X.a(var3);
        boolean var12 = var11.i(k4.Y);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 9]
        }
        String var16 = p0.E();
        new ContentValues().put("app_instance_id", var16);
        String var18 = p0.G();
        new ContentValues().put("gmp_app_id", var18);
        l4 var20 = this.X.a(var3);
        boolean var21 = var20.i(k4.X);
        if (var21 == null || var21 == 0) {
            // jump to target [offset 17]
        }
        d3.m(p0.a.p0);
        p0.a.p0.i();
        new ContentValues().put("resettable_device_id_hash", p0.e);
        d3.m(p0.a.p0);
        p0.a.p0.i();
        Long var30 = Long.valueOf(p0.g, r10);
        new ContentValues().put("last_bundle_index", var30);
        d3.m(p0.a.p0);
        p0.a.p0.i();
        Long var34 = Long.valueOf(p0.h, r10);
        new ContentValues().put("last_bundle_start_timestamp", var34);
        d3.m(p0.a.p0);
        p0.a.p0.i();
        Long var38 = Long.valueOf(p0.i, r10);
        new ContentValues().put("last_bundle_end_timestamp", var38);
        String var40 = p0.N();
        new ContentValues().put("app_version", var40);
        d3.m(p0.a.p0);
        p0.a.p0.i();
        new ContentValues().put("app_store", p0.l);
        d3.m(p0.a.p0);
        p0.a.p0.i();
        Long var47 = Long.valueOf(p0.m, r10);
        new ContentValues().put("gmp_version", var47);
        d3.m(p0.a.p0);
        p0.a.p0.i();
        Long var51 = Long.valueOf(p0.n, r10);
        new ContentValues().put("dev_cert_hash", var51);
        d3.m(p0.a.p0);
        p0.a.p0.i();
        Boolean var55 = Boolean.valueOf(p0.o);
        new ContentValues().put("measurement_enabled", var55);
        d3.m(p0.a.p0);
        p0.a.p0.i();
        Long var59 = Long.valueOf(p0.J, r10);
        new ContentValues().put("day", var59);
        d3.m(p0.a.p0);
        p0.a.p0.i();
        Long var63 = Long.valueOf(p0.K, r10);
        new ContentValues().put("daily_public_events_count", var63);
        d3.m(p0.a.p0);
        p0.a.p0.i();
        Long var67 = Long.valueOf(p0.L, r10);
        new ContentValues().put("daily_events_count", var67);
        d3.m(p0.a.p0);
        p0.a.p0.i();
        Long var71 = Long.valueOf(p0.M, r10);
        new ContentValues().put("daily_conversions_count", var71);
        d3.m(p0.a.p0);
        p0.a.p0.i();
        Long var75 = Long.valueOf(p0.R, r10);
        new ContentValues().put("config_fetched_time", var75);
        d3.m(p0.a.p0);
        p0.a.p0.i();
        Long var79 = Long.valueOf(p0.S, r10);
        new ContentValues().put("failed_config_fetch_time", var79);
        long var81 = p0.P();
        Long var82 = Long.valueOf(var81, r10);
        new ContentValues().put("app_version_int", var82);
        String var84 = p0.J();
        new ContentValues().put("firebase_instance_id", var84);
        d3.m(p0.a.p0);
        p0.a.p0.i();
        Long var88 = Long.valueOf(p0.N, r10);
        new ContentValues().put("daily_error_events_count", var88);
        d3.m(p0.a.p0);
        p0.a.p0.i();
        Long var92 = Long.valueOf(p0.O, r10);
        new ContentValues().put("daily_realtime_events_count", var92);
        d3.m(p0.a.p0);
        p0.a.p0.i();
        new ContentValues().put("health_monitor_sample", p0.P);
        Long var97 = Long.valueOf(0L, r10);
        new ContentValues().put("android_id", var97);
        d3.m(p0.a.p0);
        p0.a.p0.i();
        Boolean var101 = Boolean.valueOf(p0.p);
        new ContentValues().put("adid_reporting_enabled", var101);
        long var103 = p0.b();
        Long var104 = Long.valueOf(var103, r12);
        new ContentValues().put("dynamite_version", var104);
        l4 var106 = this.X.a(var3);
        boolean var107 = var106.i(k4.Y);
        if (var107 == null || var107 == 0) {
            // jump to target [offset 17]
        }
        d3.m(p0.a.p0);
        p0.a.p0.i();
        new ContentValues().put("session_stitching_token", p0.t);
        boolean var114 = p0.y();
        Boolean var115 = Boolean.valueOf(var114);
        new ContentValues().put("sgtm_upload_enabled", var115);
        d3.m(p0.a.p0);
        p0.a.p0.i();
        Long var119 = Long.valueOf(p0.v, this.X);
        new ContentValues().put("target_os_version", var119);
        // ... (163 additional opcodes)
    }

    public final boolean o(String p0) {
        array[idx] = i6.Y;
        new ArrayList(1);
        Integer var3 = Integer.valueOf(new i6[1][idx].q);
        boolean var4 = new ArrayList(1).add(var3);
        String var5 = v.N(new ArrayList(1));
        String var6 = this.M();
        int var7 = var5.length();
        int var8 = var6.length();
        new StringBuilder(var7);
        StringBuilder var10 = new StringBuilder(var7).append("SELECT COUNT(1) > 0 FROM upload_queue WHERE app_id=?");
        StringBuilder var11 = new StringBuilder(var7).append(var5);
        StringBuilder var12 = new StringBuilder(var7).append(" AND NOT ");
        StringBuilder var13 = new StringBuilder(var7).append(var6);
        String var14 = new StringBuilder(var7).toString();
        long var15 = this.E(var14, var14);
        if (var14 == null || var14 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public final r o0(long p0, String p1, boolean p2, boolean p3, boolean p4, boolean p5) {
        r var1 = this.p0(p0, r2, p1, 1L, r5, 0, 0, p2, 0, p3, p4, p5);
        return var1;
    }

    public final void p(Long p0) {
        this.i();
        this.j();
        SQLiteDatabase var3 = this.Z();
        String var4 = p0.toString();
        int var5 = var3.delete("upload_queue", "rowid=?", var4);
        if (var5 == 1) {
            // jump to target [offset 17]
        }
        d3.m(this.q.o0);
        this.q.o0.r0.a("Deleted fewer rows from upload_queue than expected");
        return;
        return;
        d3.m(this.q.o0);
        this.q.o0.o0.b(this.q.o0.r0, "Failed to delete a MeasurementBatch in a upload_queue table");
        throw this.q.o0.r0;
    }

    public final r p0(long p0, String p1, long p2, boolean p3, boolean p4, boolean p5, boolean p6, boolean p7, boolean p8, boolean p9) {
        k.d(p1);
        this.i();
        this.j();
        new Object();
        SQLiteDatabase var5 = this.Z();
        Cursor var6 = var5.query("apps", var5, "app_id=?", var5, 0, 0, 0);
        boolean var7 = var6.moveToFirst();
        if (var7 != null && var7 != 0) {
            // jump to target [offset 26]
        }
        d3.m(this.q.o0);
        v1 var12 = w1.m(p1);
        this.q.o0.r0.b(var12, "Not updating daily counts, app is not known. appId");
        long var14 = var6.getLong(0);
        if ("app_id=?" != null && "app_id=?" != 0) {
            // jump to target [offset 51]
        }
        long var18 = var6.getLong(1);
        new Object().b = var18;
        long var20 = var6.getLong(2);
        new Object().a = var20;
        long var22 = var6.getLong(3);
        new Object().c = var22;
        long var24 = var6.getLong(4);
        new Object().d = var24;
        long var26 = var6.getLong(5);
        new Object().e = var26;
        long var28 = var6.getLong(6);
        new Object().f = var28;
        long var30 = var6.getLong(7);
        new Object().g = var30;
        if (p3 == null || p3 == 0) {
            // jump to target [offset 8]
        }
        new Object().b = new Object().b;
        if (p4 == null || p4 == 0) {
            // jump to target [offset 8]
        }
        new Object().a = new Object().a;
        if (p5 == null || p5 == 0) {
            // jump to target [offset 8]
        }
        new Object().c = new Object().c;
        if (p6 == null || p6 == 0) {
            // jump to target [offset 8]
        }
        new Object().d = new Object().d;
        if (p7 == null || p7 == 0) {
            // jump to target [offset 8]
        }
        new Object().e = new Object().e;
        if (p8 == null || p8 == 0) {
            // jump to target [offset 8]
        }
        new Object().f = new Object().f;
        if (p9 == null || p9 == 0) {
            // jump to target [offset 8]
        }
        new Object().g = new Object().g;
        new ContentValues();
        Long var61 = Long.valueOf(p0, r16);
        new ContentValues().put("day", var61);
        Long var63 = Long.valueOf(new Object().a, var5);
        new ContentValues().put("daily_public_events_count", var63);
        Long var65 = Long.valueOf(new Object().b, var5);
        new ContentValues().put("daily_events_count", var65);
        Long var67 = Long.valueOf(new Object().c, var5);
        new ContentValues().put("daily_conversions_count", var67);
        Long var69 = Long.valueOf(new Object().d, var5);
        new ContentValues().put("daily_error_events_count", var69);
        Long var71 = Long.valueOf(new Object().e, var5);
        new ContentValues().put("daily_realtime_events_count", var71);
        Long var73 = Long.valueOf(new Object().f, var5);
        new ContentValues().put("daily_realtime_dcu_count", var73);
        Long var75 = Long.valueOf(new Object().g, var5);
        new ContentValues().put("daily_registered_triggers_count", var75);
        int var77 = "Not updating daily counts, app is not known. appId".update("apps", new ContentValues(), "app_id=?", this.q.o0.r0);
        d3.m(this.q.o0);
        v1 var79 = w1.m(p1);
        this.q.o0.o0.c("Error updating daily counts. appId", var79, this.q.o0.r0);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 5]
        }
        var6.close();
        return new Object();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 5]
        }
        var6.close();
        throw this.q.o0.r0;
    }

    public final String q() {
        SQLiteDatabase var1 = this.Z();
        Cursor var2 = var1.rawQuery("select app_id from queue order by has_realtime desc, rowid asc limit 1;", 0);
        boolean var3 = var2.moveToFirst();
        if (var3 == null || var3 == 0) {
            // jump to target [offset 40]
        }
        String var7 = var2.getString(0);
        var2.close();
        return var7;
        d3.m(this.q.o0);
        this.q.o0.o0.b(var7, "Database error getting next bundle app id");
        if (var2 == null || var2 == 0) {
            // jump to target [offset 5]
        }
        var2.close();
        return var2;
        if (var2 == null || var2 == 0) {
            // jump to target [offset 5]
        }
        var2.close();
        throw var2;
    }

    public final q q0(String p0) {
        k.d(p0);
        this.i();
        this.j();
        SQLiteDatabase var4 = this.Z();
        Cursor var5 = var4.query("apps", var4, "app_id=?", var4, 0, 0, 0);
        boolean var6 = var5.moveToFirst();
        if (var6 != null && var6 != 0) {
            // jump to target [offset 3]
        }
        byte[] var10 = var5.getBlob(0);
        String var11 = var5.getString(1);
        String var12 = var5.getString(2);
        boolean var13 = var5.moveToNext();
        if (var13 == null || var13 == 0) {
            // jump to target [offset 24]
        }
        d3.m(this.q.o0);
        v1 var18 = w1.m(p0);
        this.q.o0.o0.b(var18, "Got multiple records for app config, expected one. appId");
        if (var10 != null && var10 != 0) {
            // jump to target [offset 3]
        }
        new q(var10, var11, var12);
        var5.close();
        return new q(var10, var11, var12);
        d3.m(this.q.o0);
        v1 var27 = w1.m(var10);
        this.q.o0.o0.c("Error querying remote config. appId", var27, var10);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 5]
        }
        var5.close();
        return var5;
        if (var5 == null || var5 == 0) {
            // jump to target [offset 5]
        }
        var5.close();
        throw var27;
    }

    public final void r(long p0) {
        this.i();
        this.j();
        SQLiteDatabase var3 = this.Z();
        String var4 = String.valueOf(p0, r4);
        int var5 = var3.delete("queue", "rowid=?", var4);
        if (var5 != 1) {
            // jump to target [offset 3]
        }
        return;
        new SQLiteException("Deleted fewer rows from queue than expected");
        throw new SQLiteException("Deleted fewer rows from queue than expected");
        d3.m(this.q.o0);
        this.q.o0.o0.b(new SQLiteException("Deleted fewer rows from queue than expected"), "Failed to delete a bundle in a queue table");
        throw new SQLiteException("Deleted fewer rows from queue than expected");
    }

    public final void r0(u5 p0, boolean p1) {
        this.i();
        this.j();
        String var3 = p0.q();
        k.d(var3);
        boolean var5 = p0.c2();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 259]
        }
        this.s();
        Class var10 = this.q.t0.getClass();
        long var11 = System.currentTimeMillis();
        long var12 = p0.d2();
        Object var13 = a1.S.a(0);
        long var14 = var13.longValue();
        if (r9 < 0) {
            // jump to target [offset 21]
        }
        long var18 = p0.d2();
        Object var19 = a1.S.a(0);
        long var20 = var19.longValue();
        if (var19 <= 0) {
            // jump to target [offset 32]
        }
        d3.m(this.q.o0);
        String var25 = p0.q();
        v1 var26 = w1.m(var25);
        Long var27 = Long.valueOf(var11, r2);
        long var28 = p0.d2();
        Long var29 = Long.valueOf(var28, r8);
        this.q.o0.r0.d("Storing bundle outside of the max uploading time span. appId, now, timestamp", var26, var27, var29);
        byte[] var31 = p0.e();
        b9.T(this.X.p0);
        byte[] var33 = this.X.p0.P(var31);
        d3.m(this.q.o0);
        Integer var35 = Integer.valueOf(this.q.o0.r0);
        this.q.o0.w0.b(var35, "Saving bundle, size");
        new ContentValues();
        String var38 = p0.q();
        new ContentValues().put("app_id", var38);
        long var40 = p0.d2();
        Long var41 = Long.valueOf(var40, "app_id");
        new ContentValues().put("bundle_end_timestamp", var41);
        new ContentValues().put("data", var33);
        Integer var44 = Integer.valueOf(p1);
        new ContentValues().put("has_realtime", var44);
        boolean var46 = p0.q0();
        if (var46 == null || var46 == 0) {
            // jump to target [offset 15]
        }
        int var50 = p0.r0();
        Integer var51 = Integer.valueOf(var50);
        new ContentValues().put("retry_count", var51);
        SQLiteDatabase var53 = this.Z();
        long var54 = var53.insert("queue", 0, new ContentValues());
        if (var53 != null && var53 != 0) {
            // jump to target [offset 23]
        }
        d3.m(this.q.o0);
        String var59 = p0.q();
        v1 var60 = w1.m(var59);
        this.q.o0.o0.b(var60, "Failed to insert bundle (got -1). appId");
        return;
        return;
        d3.m(this.q.o0);
        String var65 = p0.q();
        v1 var66 = w1.m(var65);
        this.q.o0.o0.c("Error storing bundle. appId", var66, this.q.o0.o0);
        return;
        d3.m(this.q.o0.o0);
        String var70 = var66.q();
        v1 var71 = w1.m(var70);
        this.q.o0.o0.o0.c("Data loss. Failed to serialize bundle. appId", var71, this.q.o0.o0);
        return;
        u.k();
        return;
    }

    public final void s() {
        this.i();
        this.j();
        boolean var3 = this.T();
        if (var3 != null && var3 != 0) {
            // jump to target [offset 4]
        }
        long var7 = this.X.r0.n0.a();
        Class var8 = this.q.t0.getClass();
        long var9 = SystemClock.elapsedRealtime();
        long var10 = Math.abs(var7, r2);
        Object var11 = a1.N.a(0);
        long var12 = var11.longValue();
        if (var11 <= 0) {
            // jump to target [offset 84]
        }
        this.X.r0.n0.b(var9, r5);
        this.i();
        this.j();
        boolean var19 = this.T();
        if (var19 == null || var19 == 0) {
            // jump to target [offset 65]
        }
        SQLiteDatabase var23 = this.Z();
        Class var24 = this.q.t0.getClass();
        long var25 = System.currentTimeMillis();
        String var26 = String.valueOf(var25, r2);
        Object var27 = a1.S.a(0);
        long var28 = var27.longValue();
        String var29 = String.valueOf(var28, r5);
        int var30 = var23.delete("queue", "abs(bundle_end_timestamp - ?) > cast(? as integer)", var29);
        if (var30 <= 0) {
            // jump to target [offset 18]
        }
        d3.m(this.q.o0);
        Integer var35 = Integer.valueOf(var30);
        this.q.o0.w0.b(var35, "Deleted stale rows. rowsDeleted");
        return;
    }

    public final void t(ArrayList p0) {
        this.i();
        this.j();
        k.g(p0);
        int var4 = p0.size();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 130]
        }
        boolean var8 = this.T();
        if (var8 != null && var8 != 0) {
            // jump to target [offset 3]
        }
        return;
        String var13 = TextUtils.join(",", p0);
        String var14 = String.valueOf(var13);
        int var15 = var14.length();
        new StringBuilder(var15);
        String var17 = a0.c(new StringBuilder(var15), "(", var13, ")");
        int var18 = var17.length();
        new StringBuilder(var18);
        String var20 = a0.c(new StringBuilder(var18), "SELECT COUNT(1) FROM queue WHERE rowid IN ", var17, " AND retry_count =  2147483647 LIMIT 1");
        long var21 = this.E(var20, 0);
        if (r7 <= 0) {
            // jump to target [offset 14]
        }
        d3.m(this.q.o0);
        this.q.o0.r0.a("The number of upload retries exceeds the limit. Will remain unchanged.");
        SQLiteDatabase var27 = this.Z();
        int var28 = var17.length();
        new StringBuilder(var28);
        StringBuilder var30 = new StringBuilder(var28).append("UPDATE queue SET retry_count = IFNULL(retry_count, 0) + 1 WHERE rowid IN ");
        StringBuilder var31 = new StringBuilder(var28).append(var17);
        StringBuilder var32 = new StringBuilder(var28).append(" AND (retry_count IS NULL OR retry_count < 2147483647)");
        String var33 = new StringBuilder(var28).toString();
        var27.execSQL(var33);
        return;
        d3.m(this.q.o0);
        this.q.o0.o0.b(var33, "Error incrementing retry count. error");
        return;
        g.l("Given Integer is zero");
        return;
    }

    public final void u(Long p0) {
        this.i();
        this.j();
        boolean var3 = this.T();
        if (var3 != null && var3 != 0) {
            // jump to target [offset 3]
        }
        return;
        String var8 = p0.toString();
        int var9 = var8.length();
        new StringBuilder(var9);
        StringBuilder var11 = new StringBuilder(var9).append("SELECT COUNT(1) FROM upload_queue WHERE rowid = ");
        StringBuilder var12 = new StringBuilder(var9).append(p0);
        StringBuilder var13 = new StringBuilder(var9).append(" AND retry_count =  2147483647 LIMIT 1");
        String var14 = new StringBuilder(var9).toString();
        long var15 = this.E(var14, 0);
        if (r9 <= 0) {
            // jump to target [offset 14]
        }
        d3.m(this.q.o0);
        this.q.o0.r0.a("The number of upload retries exceeds the limit. Will remain unchanged.");
        SQLiteDatabase var21 = this.Z();
        Class var22 = this.q.t0.getClass();
        long var23 = System.currentTimeMillis();
        String var24 = String.valueOf(var23, 0L);
        int var25 = var24.length();
        new StringBuilder(var25);
        StringBuilder var27 = new StringBuilder(var25).append(" SET retry_count = retry_count + 1, last_upload_timestamp = ");
        StringBuilder var28 = new StringBuilder(var25).append(var23, 0L);
        String var29 = new StringBuilder(var25).toString();
        int var30 = var29.length();
        String var31 = p0.toString();
        int var32 = var31.length();
        new StringBuilder(var30);
        StringBuilder var34 = new StringBuilder(var30).append("UPDATE upload_queue");
        StringBuilder var35 = new StringBuilder(var30).append(var29);
        StringBuilder var36 = new StringBuilder(var30).append(" WHERE rowid = ");
        StringBuilder var37 = new StringBuilder(var30).append(p0);
        StringBuilder var38 = new StringBuilder(var30).append(" AND retry_count < 2147483647");
        String var39 = new StringBuilder(var30).toString();
        var21.execSQL(var39);
        return;
        d3.m(this.q.o0);
        this.q.o0.o0.b(var39, "Error incrementing retry count. error");
        return;
    }

    public final Object v(Cursor p0, int p1) {
        int var1 = p0.getType(p1);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 67]
        }
        if (var1 == 1) {
            // jump to target [offset 55]
        }
        if (var1 == 2) {
            // jump to target [offset 43]
        }
        if (var1 == 3) {
            // jump to target [offset 35]
        }
        if (var1 == 4) {
            // jump to target [offset 19]
        }
        d3.m(this.q.o0);
        Integer var18 = Integer.valueOf(var1);
        this.q.o0.o0.b(var18, "Loaded invalid unknown value type, ignoring it");
        return 0;
        d3.m("Loaded invalid unknown value type, ignoring it".o0);
        "Loaded invalid unknown value type, ignoring it".o0.o0.a("Loaded invalid blob type value, ignoring it");
        return 0;
        String var24 = "Loaded invalid unknown value type, ignoring it".o0.o0.getString("Loaded invalid blob type value, ignoring it");
        return var24;
        double var26 = var24.getDouble("Loaded invalid blob type value, ignoring it");
        Double var27 = Double.valueOf(var26, "Loaded invalid blob type value, ignoring it");
        return var27;
        long var29 = var27.getLong("Loaded invalid blob type value, ignoring it");
        Long var30 = Long.valueOf(var29, "Loaded invalid blob type value, ignoring it");
        return var30;
        d3.m("Loaded invalid unknown value type, ignoring it".o0);
        "Loaded invalid unknown value type, ignoring it".o0.o0.a("Loaded invalid null value from database");
        return 0;
    }

    public final long w(String p0) {
        k.d(p0);
        k.d("first_open_count");
        this.i();
        this.j();
        SQLiteDatabase var5 = this.Z();
        var5.beginTransaction();
        new StringBuilder(48);
        StringBuilder var8 = new StringBuilder(48).append("select first_open_count from app2 where app_id=?");
        String var9 = new StringBuilder(48).toString();
        long var10 = this.F(var9, var9, -1L, r8);
        if (r11 != null && r11 != 0) {
            // jump to target [offset 55]
        }
        new ContentValues();
        new ContentValues().put("app_id", p0);
        Integer var16 = Integer.valueOf(0);
        new ContentValues().put("first_open_count", var16);
        new ContentValues().put("previous_install_count", var16);
        long var19 = var5.insertWithOnConflict("app2", 0, new ContentValues(), 5);
        if (5 != null && 5 != 0) {
            // jump to target [offset 23]
        }
        d3.m(this.q.o0);
        v1 var24 = w1.m(p0);
        this.q.o0.o0.c("Failed to insert column (got -1). appId", var24, "first_open_count");
        new ContentValues();
        new ContentValues().put("Failed to insert column (got -1). appId", p0);
        Long var28 = Long.valueOf(1L, r13);
        new ContentValues().put("first_open_count", var28);
        int var30 = var5.update(this.q.o0.o0, new ContentValues(), "app_id = ?", void);
        if (var30 != null && var30 != 0) {
            // jump to target [offset 21]
        }
        d3.m(this.q.o0);
        v1 var35 = w1.m(p0);
        this.q.o0.o0.c("Failed to update column (got 0). appId", var35, "first_open_count");
        var5.setTransactionSuccessful();
        d3.m(this.q.o0);
        v1 var39 = w1.m(p0);
        this.q.o0.o0.d("Error inserting column. appId", var39, "first_open_count", this.q.o0.o0);
        var5.endTransaction();
        return 0L;
        var5.endTransaction();
        throw var39;
    }

    public final boolean x(String p0, String p1) {
        long var1 = this.E("select count(1) from raw_events where app_id = ? and name = ?", tmp);
        if (r2 <= 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public final void y(List p0) {
        k.g(p0);
        this.i();
        this.j();
        new StringBuilder("rowid in (");
        int var5 = p0.size();
        if (0 >= var5) {
            // jump to target [offset 25]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 7]
        }
        StringBuilder var12 = new StringBuilder("rowid in (").append(",");
        Object var13 = p0.get(0);
        long var14 = var13.longValue();
        StringBuilder var15 = new StringBuilder("rowid in (").append(var14, r3);
        StringBuilder var16 = new StringBuilder("rowid in (").append(")");
        SQLiteDatabase var17 = this.Z();
        String var18 = new StringBuilder("rowid in (").toString();
        int var19 = var17.delete("raw_events", var18, 0);
        int var20 = p0.size();
        if (var19 == var20) {
            // jump to target [offset 30]
        }
        d3.m(this.q.o0);
        Integer var25 = Integer.valueOf(var19);
        int var26 = p0.size();
        Integer var27 = Integer.valueOf(var26);
        this.q.o0.o0.c("Deleted fewer rows from raw events table than expected", var25, var27);
        return;
    }

    public final void z(String p0) {
        SQLiteDatabase var1 = this.Z();
        var1.execSQL("delete from raw_events_metadata where app_id=? and metadata_fingerprint not in (select distinct metadata_fingerprint from raw_events where app_id=?)", var1);
        return;
        d3.m(this.q.o0);
        v1 var5 = w1.m(p0);
        this.q.o0.o0.c("Failed to remove unused event metadata. appId", var5, var1);
        return;
    }
}
