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
        super(p0);
        b8 var1 = new b8(this.q.t0);
        this.n0 = var1;
        u var2 = new u(this, this.q.q);
        this.Z = var2;
        return;
    }

    public static final String N(List p0) {
        boolean var1 = p0.isEmpty();
        if (var1) {
            return "";
        }
        String var2 = TextUtils.join(", ", p0);
        String var3 = e.b(" AND (upload_type IN (", var2, "))");
        return var3;
    }

    public static final void V(ContentValues p0, Object p1) {
        k.d("value");
        if ((p1 instanceof String)) {
            p0.put("value", p1);
            return;
        }
        if ((p1 instanceof Long)) {
            p0.put("value", p1);
            return;
        }
        if ((p1 instanceof Double)) {
            p0.put("value", p1);
            return;
        }
        g.l("Invalid value type");
        return;
    }

    public final long A(String p0) {
        k.d(p0);
        long var1 = this.F("select count(1) from events where app_id=? and name not like '!_%' escape '!'", void, 0L, r2);
        return var1;
    }

    public final void B(String p0, Long p1, long p2, k5 p3) {
        this.i();
        this.j();
        k.g(p3);
        k.d(p0);
        byte[] var1 = p3.e();
        d3.m(this.q.o0);
        String var2 = this.q.s0.a(p0);
        Integer var3 = Integer.valueOf(var1.length);
        this.q.o0.w0.c("Saving complex main event, appId, data size", var2, var3);
        ContentValues var4 = new ContentValues();
        var4.put("app_id", p0);
        var4.put("event_id", p1);
        Long var5 = Long.valueOf(p2, r9);
        var4.put("children_to_process", var5);
        var4.put("main_event", var1);
        SQLiteDatabase var6 = this.Z();
        long var7 = var6.insertWithOnConflict("main_event_params", null, var4, 5);
        if (var4 == null) {
            d3.m(this.q.o0);
            v1 var8 = w1.m(p0);
            this.q.o0.o0.b(var8, "Failed to insert complex main event (got -1). appId");
            return;
        } else {
            return;
        }
        d3.m(this.q.o0);
        v1 var10 = w1.m(p0);
        this.q.o0.o0.c("Error storing complex main event. appId", var10, var9);
        return;
    }

    public final void C(String p0, Long p1, String p2, Bundle p3) {
        k.g(p3);
        this.i();
        this.j();
        if (p1 != null) {
            long var1 = p1.longValue();
            t var2 = new t(this, p0, var1, r3);
        } else {
            t var3 = new t(this, p0);
            continue;
        }
        List var4 = var2.a();
        boolean var5 = var4.isEmpty();
        if (!var5) {
            Iterator var6 = var4.iterator();
            boolean var7 = var6.hasNext();
            if (var7) {
                Object var8 = var6.next();
                boolean var9 = TextUtils.isEmpty(p2);
                if (!var9) {
                    SQLiteDatabase var10 = this.Z();
                    String var11 = Long.toString(var8.b, r4);
                    Cursor var12 = var10.query("raw_events_metadata", var10, "app_id = ? and metadata_fingerprint = ?", var11, null, null, "rowid", "2");
                    boolean var13 = var12.moveToFirst();
                    if (!var13) {
                        d3.m(this.q.o0);
                        v1 var14 = w1.m(p0);
                        this.q.o0.o0.b(var14, "Raw event metadata record is missing. appId");
                        var12.close();
                    } else {
                        byte[] var17 = var12.getBlob(0);
                        t5 var18 = u5.V();
                        c9 var19 = e9.Q(var18, var17);
                        g9 var20 = var19.i();
                        boolean var21 = var12.moveToNext();
                        if (var21) {
                            d3.m(this.q.o0);
                            v1 var22 = w1.m(p0);
                            this.q.o0.r0.b(var22, "Get multiple raw event metadata records, expected one. appId");
                        } else {
                            var12.close();
                            var12.close();
                        }
                        d3.m(this.q.o0);
                        v1 var25 = w1.m(p0);
                        this.q.o0.o0.c("Data loss. Failed to merge raw event metadata. appId", var25, var24);
                        continue;
                    }
                    continue;
                    d3.m(this.q.o0);
                    v1 var28 = w1.m(p0);
                    this.q.o0.o0.c("Data loss. Error selecting raw event. appId", var28, var23);
                    if (var12 == null) { continue; }
                    var12.close();
                    continue;
                    if (0 != 0) {
                        m9 var29 = 0.V1();
                        Iterator var30 = var29.iterator();
                        boolean var31 = var30.hasNext();
                        if (var31) {
                            Object var32 = var30.next();
                            String var33 = var32.s();
                            boolean var34 = var33.equals(p2);
                            if (!var34) { continue; }
                            continue;
                        }
                    }
                }
                if (var12 != null) {
                    var12.close();
                }
                throw var15;
                b9.T(this.X.p0);
                Bundle var35 = new Bundle();
                List var36 = var8.d.q();
                Iterator var37 = var36.iterator();
                boolean var38 = var37.hasNext();
                if (var38) {
                    Object var39 = var37.next();
                    boolean var40 = var39.y();
                    if (var40) {
                        String var41 = var39.r();
                        double var42 = var39.z();
                        var35.putDouble(var41, var42, r10);
                        continue;
                    }
                    boolean var43 = var39.w();
                    if (var43) {
                        String var44 = var39.r();
                        float var45 = var39.x();
                        var35.putFloat(var44, var45);
                        continue;
                    }
                    boolean var46 = var39.u();
                    if (var46) {
                        String var47 = var39.r();
                        long var48 = var39.v();
                        var35.putLong(var47, var48, r10);
                        continue;
                    }
                    boolean var49 = var39.s();
                    if (var49) {
                        String var50 = var39.r();
                        String var51 = var39.t();
                        var35.putString(var50, var51);
                        continue;
                    }
                    List var52 = var39.A();
                    boolean var53 = var52.isEmpty();
                    if (!var53) {
                        String var54 = var39.r();
                        List var55 = var39.A();
                        Bundle[] var56 = e9.S(var55);
                        var35.putParcelableArray(var54, var56);
                        continue;
                    }
                    d3.m(this.X.p0.q.o0);
                    this.X.p0.q.o0.o0.b(var39, "Unexpected parameter type for parameter");
                    continue;
                }
                String var57 = var35.getString("_o");
                var35.remove("_o");
                String var58 = var8.d.t();
                if (var57 == null) {
                }
                d3.k(this.q.r0);
                boolean var59 = var58.equals("_cmp");
                if (!var59) {
                } else {
                    Bundle var60 = new Bundle(p3);
                    Set var61 = p3.keySet();
                    Iterator var62 = var61.iterator();
                    boolean var63 = var62.hasNext();
                    if (!var63) { continue; }
                    Object var64 = var62.next();
                    boolean var65 = var64.startsWith("gad_");
                    if (var65) {
                        var60.remove(var64);
                    }
                    continue;
                }
                this.q.r0.t(var35, p3);
                String var66 = var8.d.t();
                long var67 = var8.d.v();
                long var68 = var8.d.x();
                c0 var69 = new c0(this.q, "", p0, var66, var67, this.q.r0, var68, p3, var35);
                this.i();
                this.j();
                k.d(var69.a);
                b9.T(this.X.p0);
                k5 var70 = this.X.p0.F(var69);
                byte[] var71 = var70.e();
                ContentValues var72 = new ContentValues();
                var72.put("app_id", var69.a);
                var72.put("name", var69.b);
                Long var73 = Long.valueOf(var69.d, var35);
                var72.put("timestamp", var73);
                Long var74 = Long.valueOf(var8.b, var66);
                var72.put("metadata_fingerprint", var74);
                var72.put("data", var71);
                Integer var75 = Integer.valueOf(var8.c);
                var72.put("realtime", var75);
                SQLiteDatabase var76 = this.Z();
                String var77 = String.valueOf(var8.a, "");
                int var78 = var76.update("raw_events", var72, "rowid = ?", var77);
                if ("" != null) {
                    d3.m(this.q.o0);
                    v1 var79 = w1.m(var69.a);
                    Long var80 = Long.valueOf(var78, "raw_events");
                    this.q.o0.o0.c("Failed to update raw event. appId, updatedRows", var79, var80);
                }
                continue;
                d3.m(this.q.o0);
                v1 var83 = w1.m(var69.a);
                this.q.o0.o0.c("Error updating raw event. appId", var83, var81);
                continue;
            }
            List var84 = var2.a();
            continue;
        }
        return;
    }

    public final l4 D(String p0) {
        k.g(p0);
        this.i();
        this.j();
        SQLiteDatabase var1 = this.Z();
        Cursor var2 = var1.rawQuery("select consent_state, consent_source from consent_settings where app_id=? limit 1;", void);
        boolean var3 = var2.moveToFirst();
        if (!var3) {
            d3.m(this.q.o0);
            this.q.o0.w0.a("No data found");
            var2.close();
        } else {
            String var6 = var2.getString(0);
            int var7 = var2.getInt(1);
            l4 var8 = l4.c(var7, var6);
            continue;
        }
        d3.m(var4.o0);
        var4.o0.o0.b(var5, "Error querying database.");
        if (var2 != null) {
            continue;
        }
        if (0 == 0) {
            return l4.c;
        }
        return null;
        if (var2 != null) {
            var2.close();
        }
        throw var4;
    }

    public final long E(String p0, String[] p1) {
        SQLiteDatabase var1 = this.Z();
        Cursor var2 = var1.rawQuery(p0, p1);
        boolean var3 = var2.moveToFirst();
        if (var3) {
            long var4 = var2.getLong(0);
            var2.close();
            return var4;
        }
        SQLiteException var5 = new SQLiteException("Database returned empty set");
        throw var5;
        d3.m(this.q.o0);
        this.q.o0.o0.c("Database error", var6, var7);
        throw var7;
        if (var2 != null) {
            var2.close();
        }
        throw var6;
    }

    public final long F(String p0, String[] p1, long p2) {
        SQLiteDatabase var1 = this.Z();
        Cursor var2 = var1.rawQuery(p0, p1);
        boolean var3 = var2.moveToFirst();
        if (var3) {
            long var4 = var2.getLong(0);
        }
        var2.close();
        return var4;
        d3.m(this.q.o0);
        this.q.o0.o0.c("Database error", var5, var6);
        throw var6;
        if (var2 != null) {
            var2.close();
        }
        throw var5;
    }

    public final String G(String p0, String[] p1) {
        SQLiteDatabase var1 = this.Z();
        Cursor var2 = var1.rawQuery(p0, p1);
        boolean var3 = var2.moveToFirst();
        if (var3) {
            String var4 = var2.getString(0);
            var2.close();
            return var4;
        }
        var2.close();
        return "";
        d3.m(this.q.o0);
        this.q.o0.o0.c("Database error", var5, var6);
        throw var6;
        if (var2 != null) {
            var2.close();
        }
        throw var5;
    }

    public final void H(ContentValues p0) {
        SQLiteDatabase var1 = this.Z();
        String var2 = p0.getAsString("app_id");
        if (var2 == null) {
            d3.m(this.q.o0);
            v1 var3 = w1.m("app_id");
            this.q.o0.q0.b(var3, "Value of the primary key is not set.");
            return;
        } else {
            StringBuilder var5 = new StringBuilder(10);
            var5.append("app_id = ?");
            String var6 = var5.toString();
            int var7 = var1.update("consent_settings", p0, var6, var6);
            if (var7 == 0) {
                long var8 = var1.insertWithOnConflict("consent_settings", null, p0, 5);
                if (p0 == null) {
                    d3.m(this.q.o0);
                    v1 var9 = w1.m("consent_settings");
                    v1 var10 = w1.m("app_id");
                    this.q.o0.o0.c("Failed to insert/update table (got -1). key", var9, var10);
                }
            }
            return;
        }
        d3.m(this.q.o0);
        v1 var11 = w1.m("consent_settings");
        v1 var12 = w1.m("app_id");
        this.q.o0.o0.d("Error storing into table. key", var11, var12, var4);
        return;
    }

    public final d0 I(String p0, String p1, String p2) {
        k.d(p1);
        k.d(p2);
        this.i();
        this.j();
        List var1 = Arrays.asList(void);
        ArrayList var2 = new ArrayList(var1);
        SQLiteDatabase var3 = this.Z();
        Object[] var4 = var2.toArray(new String[0]);
        Cursor var5 = var3.query(p0, var4, "app_id=? and name=?", var4, null, null, null);
        boolean var6 = var5.moveToFirst();
        if (!var6) {
        } else {
            long var7 = var5.getLong(0);
            long var8 = var5.getLong(1);
            long var9 = var5.getLong(2);
            boolean var10 = var5.isNull(3);
            if (var10) {
            } else {
                long var11 = var5.getLong(3);
            }
            boolean var12 = var5.isNull(4);
            if (var12) {
            } else {
                long var13 = var5.getLong(4);
                Long var14 = Long.valueOf(var13, var12);
            }
            boolean var15 = var5.isNull(5);
            if (var15) {
            } else {
                long var16 = var5.getLong(5);
                Long var17 = Long.valueOf(var16, var15);
            }
            boolean var18 = var5.isNull(6);
            if (var18) {
            } else {
                long var19 = var5.getLong(6);
                Long var20 = Long.valueOf(var19, var18);
            }
            boolean var21 = var5.isNull(7);
            if (!var21) {
                long var22 = var5.getLong(7);
                if (0 == 0) {
                }
                Boolean var23 = Boolean.valueOf(true);
            } else {
                boolean var25 = var5.isNull(8);
                if (var25) {
                } else {
                    long var26 = var5.getLong(8);
                    continue;
                }
                d0 var27 = new d0(p1, p2, var7, r17, var8, r19, 0L, r21, var9, r23, var11, r25, var14, var17, var20, 0);
                boolean var28 = var5.moveToNext();
                if (var28) {
                    d3.m(this.q.o0);
                    v1 var29 = w1.m(p1);
                    this.q.o0.o0.b(var29, "Got multiple records for event aggregates, expected one. appId");
                } else {
                    var5.close();
                    return var27;
                }
            }
            d3.m(this.q.o0);
            v1 var33 = w1.m(p1);
            String var34 = this.q.s0.a(p2);
            this.q.o0.o0.d("Error querying events. appId", var33, var34, var30);
        }
        if (var5 != null) {
            var5.close();
        }
        return null;
        if (var5 != null) {
            var5.close();
        }
        throw var24;
    }

    public final void J(String p0, d0 p1) {
        k.g(p1);
        this.i();
        this.j();
        ContentValues var1 = new ContentValues();
        var1.put("app_id", p1.a);
        var1.put("name", p1.b);
        Long var2 = Long.valueOf(p1.c, p1.b);
        var1.put("lifetime_count", var2);
        Long var3 = Long.valueOf(p1.d, "lifetime_count");
        var1.put("current_bundle_count", var3);
        Long var4 = Long.valueOf(p1.f, "current_bundle_count");
        var1.put("last_fire_timestamp", var4);
        Long var5 = Long.valueOf(p1.g, "last_fire_timestamp");
        var1.put("last_bundled_timestamp", var5);
        var1.put("last_bundled_day", p1.h);
        var1.put("last_sampled_complex_event_id", p1.i);
        var1.put("last_sampling_rate", p1.j);
        Long var6 = Long.valueOf(p1.e, p1.j);
        var1.put("current_session_count", var6);
        if (p1.k != null) {
            boolean var7 = p1.k.booleanValue();
            if (var7) {
                Long var8 = Long.valueOf(1L, r5);
            } else {
            }
        }
        var1.put("last_exempt_from_sampling", null);
        SQLiteDatabase var9 = this.Z();
        long var10 = var9.insertWithOnConflict(p0, null, var1, 5);
        if (var1 == null) {
            d3.m(this.q.o0);
            v1 var11 = w1.m(p1.a);
            this.q.o0.o0.b(var11, "Failed to insert/update event aggregates (got -1). appId");
            return;
        } else {
            return;
        }
        d3.m(this.q.o0);
        v1 var13 = w1.m(p1.a);
        this.q.o0.o0.c("Error storing event aggregates. appId", var13, var12);
        return;
    }

    public final void K(String p0, String p1) {
        k.d(p1);
        this.i();
        this.j();
        SQLiteDatabase var1 = this.Z();
        int var2 = var1.delete(p0, "app_id=?", var1);
        return;
        d3.m(this.q.o0);
        v1 var4 = w1.m(p1);
        this.q.o0.o0.c("Error deleting snapshot. appId", var4, var3);
        return;
    }

    public final d9 L(String p0, long p1, byte[] p2, String p3, String p4, int p5, int p6, long p7, long p8, long p9) {
        boolean var1 = TextUtils.isEmpty(p3);
        if (var1) {
            d3.m(this.q.o0);
            this.q.o0.v0.a("Upload uri is null or empty. Destination is unknown. Dropping batch. ");
            return null;
        }
        q5 var2 = s5.x();
        c9 var3 = e9.Q(var2, p2);
        i6[] var4 = i6.values();
        if (0 < var4.length) {
            if (var4[0].q == p5) {
            } else {
                continue;
            }
        }
        if (i6.p0 != i6.Y) {
            if (i6.p0 != i6.o0) {
                if (p6 > 0) {
                    ArrayList var5 = new ArrayList();
                    List var6 = var3.X.q();
                    List var7 = DesugarCollections.unmodifiableList(var6);
                    Iterator var8 = var7.iterator();
                    boolean var9 = var8.hasNext();
                    if (var9) {
                        Object var10 = var8.next();
                        c9 var11 = var10.k();
                        var11.g();
                        var11.X.U0(p6);
                        g9 var12 = var11.i();
                        boolean var13 = var5.add(var12);
                        continue;
                    } else {
                        var3.g();
                        var3.X.C();
                        var3.g();
                        var3.X.B(var5);
                        HashMap var15 = new HashMap();
                        if (p4 != null) {
                            String[] var16 = p4.split("\r\n");
                            if (0 < var16.length) {
                                boolean var17 = var16[0].isEmpty();
                                if (!var17) { break; }
                                String[] var18 = var16[0].split("=", 2);
                                if (var18.length == 2) { break; }
                                d3.m(this.q.o0);
                                this.q.o0.o0.b(var16[0], "Invalid upload header: ");
                                Object var19 = var15.put(var18[0], var18[1]);
                                continue;
                            }
                        }
                        g9 var20 = var3.i();
                        d9 var21 = new d9(p1, var5, var20, p3, var15, i6.p0, p7, r8, p8, r10, p9, r12, p6);
                        return var21;
                    }
                }
            }
        }
        d3.m(this.q.o0);
        this.q.o0.o0.c("Failed to queued MeasurementBatch from upload_queue. appId", p0, var14);
        return null;
    }

    public final String M() {
        Class var1 = this.q.t0.getClass();
        long var2 = System.currentTimeMillis();
        Object var3 = a1.T.a(null);
        Class var4 = var3.getClass();
        StringBuilder var5 = new StringBuilder("(upload_type = 1 AND ABS(creation_timestamp - ");
        var5.append(var2, r1);
        var5.append(") > ");
        var5.append(var3);
        var5.append(")");
        String var6 = var5.toString();
        Object var7 = a1.S.a(null);
        long var8 = var7.longValue();
        StringBuilder var9 = i.h(var2, r1, "(upload_type != 1 AND ABS(creation_timestamp - ", ") > ");
        String var10 = a0.b(var9, var8, r7, ")");
        int var11 = var6.length();
        int var12 = var10.length();
        StringBuilder var13 = new StringBuilder((((var11 + var11) + var12) + ((var11 + var11) + var12)));
        a0.m(var13, "(", var6, " OR ", var10);
        var13.append(")");
        String var14 = var13.toString();
        return var14;
    }

    public final void O(String p0, c8 p1) {
        this.i();
        this.j();
        k.d(p0);
        Class var1 = this.q.t0.getClass();
        long var2 = System.currentTimeMillis();
        Object var3 = a1.w0.a(null);
        long var4 = var3.longValue();
        if (r9 >= 0) {
            Object var5 = a1.w0.a(null);
            long var6 = var5.longValue();
            if (var5 <= 0) { break; }
        }
        d3.m(this.q.o0);
        v1 var7 = w1.m(p0);
        Long var8 = Long.valueOf(var2, r2);
        Long var9 = Long.valueOf(p1.X, r8);
        this.q.o0.r0.d("Storing trigger URI outside of the max retention time span. appId, now, timestamp", var7, var8, var9);
        d3.m(this.q.o0);
        this.q.o0.w0.a("Saving trigger URI");
        ContentValues var10 = new ContentValues();
        var10.put("app_id", p0);
        var10.put("trigger_uri", p1.q);
        Integer var11 = Integer.valueOf(p1.Y);
        var10.put("source", var11);
        Long var12 = Long.valueOf(p1.X, r8);
        var10.put("timestamp_millis", var12);
        SQLiteDatabase var13 = this.Z();
        long var14 = var13.insert("trigger_uris", null, var10);
        if (var13 == null) {
            d3.m(this.q.o0);
            v1 var15 = w1.m(p0);
            this.q.o0.o0.b(var15, "Failed to insert trigger URI (got -1). appId");
            return;
        } else {
            return;
        }
        d3.m(this.q.o0);
        v1 var17 = w1.m(p0);
        this.q.o0.o0.c("Error storing trigger URI. appId", var17, var16);
        return;
    }

    public final void P(String p0, l4 p1) {
        k.g(p0);
        k.g(p1);
        this.i();
        this.j();
        ContentValues var1 = new ContentValues();
        var1.put("app_id", p0);
        String var2 = p1.g();
        var1.put("consent_state", var2);
        Integer var3 = Integer.valueOf(p1.b);
        var1.put("consent_source", var3);
        this.H(var1);
        return;
    }

    public final void Q(String p0, l4 p1) {
        k.g(p0);
        this.i();
        this.j();
        l4 var1 = this.D(p0);
        this.P(p0, var1);
        ContentValues var2 = new ContentValues();
        var2.put("app_id", p0);
        String var3 = p1.g();
        var2.put("storage_consent_at_bundling", var3);
        this.H(var2);
        return;
    }

    public final l4 R(String p0) {
        k.g(p0);
        this.i();
        this.j();
        String var1 = this.G("select storage_consent_at_bundling from consent_settings where app_id=? limit 1;", void);
        l4 var2 = l4.c(100, var1);
        return var2;
    }

    public final d0 S(String p0, k5 p1, String p2) {
        String var1 = p1.t();
        d0 var2 = this.I("events", p0, var1);
        if (var2 == null) {
            d3.m(this.q.o0);
            v1 var3 = w1.m(p0);
            String var4 = this.q.s0.a(p2);
            this.q.o0.r0.c("Event aggregate wasn't created during raw event logging. appId, event", var3, var4);
            String var5 = p1.t();
            long var6 = p1.v();
            d0 var7 = new d0(p0, var5, 1L, r7, 1L, r9, 1L, r11, var6, r13, 0L, r15, 0, 0, 0, 0);
            return var7;
        }
        d0 var8 = new d0(var2.a, var2.b, (var2.c + 1L), r10, (var2.d + 1L), r12, (var2.e + 1L), r14, var2.f, r16, var2.g, r18, var2.h, var2.i, var2.j, var2.k);
        return var8;
    }

    public final boolean T() {
        File var1 = this.q.q.getDatabasePath("google_app_measurement.db");
        boolean var2 = var1.exists();
        return var2;
    }

    public final void U(String p0, long p1, long p2, y8 p3) {
        this.i();
        this.j();
        SQLiteDatabase var1 = this.Z();
        boolean var2 = TextUtils.isEmpty(p0);
        if (var2) {
            if (" order by rowid limit 1;" != null) {
                String var3 = String.valueOf(p2, r24);
                String var4 = String.valueOf(p1, r22);
            } else {
                String var6 = String.valueOf(p1, r22);
                if (" order by rowid limit 1;" != null) {
                }
                int var7 = "rowid <= ? and ".length();
                StringBuilder var8 = new StringBuilder((var7 + var7));
                var8.append("select app_id, metadata_fingerprint from raw_events where ");
                var8.append("rowid <= ? and ");
                var8.append("app_id in (select app_id from apps where config_fetched_time >= ?) order by rowid limit 1;");
                String var9 = var8.toString();
                Cursor var10 = var1.rawQuery(var9, var6);
                boolean var11 = var10.moveToFirst();
                if (!var11) {
                } else {
                    String var12 = var10.getString(0);
                    String var13 = var10.getString(1);
                    var10.close();
                    if ("app_id in (select app_id from apps where config_fetched_time >= ?) order by rowid limit 1;" != null) {
                        String var17 = String.valueOf(p2, r24);
                    } else {
                    }
                    if ("app_id in (select app_id from apps where config_fetched_time >= ?) order by rowid limit 1;" != null) {
                    }
                    int var18 = " and rowid <= ?".length();
                    StringBuilder var19 = new StringBuilder((var18 + var18));
                    var19.append("select metadata_fingerprint from raw_events where app_id = ?");
                    var19.append(" and rowid <= ?");
                    var19.append(" order by rowid limit 1;");
                    String var20 = var19.toString();
                    Cursor var21 = var1.rawQuery(var20, var17);
                    boolean var22 = var21.moveToFirst();
                    if (!var22) {
                    } else {
                        String var23 = var21.getString(0);
                        var21.close();
                        Cursor var24 = var1.query("raw_events_metadata", void, "app_id = ? and metadata_fingerprint = ?", void, null, null, "rowid", "2");
                        boolean var25 = var24.moveToFirst();
                        if (!var25) {
                            d3.m(this.q.o0);
                            v1 var26 = w1.m(p0);
                            this.q.o0.o0.b(var26, "Raw event metadata record is missing. appId");
                        } else {
                            byte[] var27 = var24.getBlob(0);
                            t5 var28 = u5.V();
                            c9 var29 = e9.Q(var28, var27);
                            g9 var30 = var29.i();
                            boolean var31 = var24.moveToNext();
                            if (var31) {
                                d3.m(this.q.o0);
                                v1 var32 = w1.m(p0);
                                this.q.o0.r0.b(var32, "Get multiple raw event metadata records, expected one. appId");
                            }
                            var24.close();
                            p3.a = var30;
                            if (var30 != null) {
                                String var33 = String.valueOf(p2, r24);
                            } else {
                                continue;
                            }
                            Cursor var34 = var1.query("raw_events", var33, "app_id = ? and metadata_fingerprint = ? and rowid <= ?", var33, null, null, "rowid", null);
                            boolean var35 = var34.moveToFirst();
                            if (var35) {
                                long var36 = var34.getLong(0);
                                byte[] var37 = var34.getBlob(3);
                                j5 var38 = k5.A();
                                c9 var39 = e9.Q(var38, var37);
                                String var40 = var34.getString(1);
                                var39.g();
                                var39.X.G(var40);
                                long var41 = var34.getLong(2);
                                var39.g();
                                var39.X.H(var41, var39.X);
                                g9 var42 = var39.i();
                                boolean var43 = p3.a(var36, "raw_events", var42);
                                if (var43) { break; }
                                d3.m(this.q.o0);
                                v1 var45 = w1.m(p0);
                                this.q.o0.o0.c("Data loss. Failed to merge raw event. appId", var45, var44);
                                boolean var46 = var34.moveToNext();
                                if (var46) { continue; }
                            } else {
                                d3.m(this.q.o0);
                                v1 var47 = w1.m(p0);
                                this.q.o0.r0.b(var47, "Raw event data disappeared while in transaction. appId");
                                d3.m(this.q.o0);
                                v1 var49 = w1.m(p0);
                                this.q.o0.o0.c("Data loss. Failed to merge raw event metadata. appId", var49, var48);
                                d3.m(this.q.o0);
                                v1 var51 = w1.m(p0);
                                this.q.o0.o0.c("Data loss. Error selecting raw event. appId", var51, var5);
                            }
                        }
                    }
                }
            }
        }
        if (0 != 0) {
            0.close();
        }
        return;
        if (var10 != null) {
            var10.close();
        }
        throw var14;
    }

    public final void W() {
        this.j();
        SQLiteDatabase var1 = this.Z();
        var1.beginTransaction();
        return;
    }

    public final void X() {
        this.j();
        SQLiteDatabase var1 = this.Z();
        var1.setTransactionSuccessful();
        return;
    }

    public final void Y() {
        this.j();
        SQLiteDatabase var1 = this.Z();
        var1.endTransaction();
        return;
    }

    public final SQLiteDatabase Z() {
        this.i();
        SQLiteDatabase var1 = this.Z.getWritableDatabase();
        return var1;
        d3.m(this.q.o0);
        this.q.o0.r0.b(var2, "Error opening database");
        throw var2;
    }

    public final void a0(String p0) {
        this.K("events_snapshot", p0);
        List var1 = Collections.singletonList("name");
        SQLiteDatabase var2 = this.Z();
        Object[] var3 = var1.toArray(new String[0]);
        Cursor var4 = var2.query("events", var3, "app_id=?", var3, null, null, null);
        boolean var5 = var4.moveToFirst();
        if (var5) {
            String var6 = var4.getString(0);
            if (var6 != null) {
                d0 var7 = this.I("events", p0, var6);
                if (var7 != null) {
                    this.J("events_snapshot", var7);
                } else {
                    boolean var10 = var4.moveToNext();
                    if (var10) { continue; }
                }
            }
            d3.m(this.q.o0);
            v1 var11 = w1.m(var8);
            this.q.o0.o0.c("Error creating snapshot. appId", var11, var9);
        }
        if (var4 != null) {
            var4.close();
        }
        return;
        if (var4 != null) {
            var4.close();
        }
        throw var8;
    }

    public final void b0(String p0) {
        List var1 = Arrays.asList(tmp);
        ArrayList var2 = new ArrayList(var1);
        d0 var3 = this.I("events", p0, "_f");
        d0 var4 = this.I("events", p0, "_v");
        this.K("events", p0);
        SQLiteDatabase var5 = this.Z();
        Object[] var6 = var2.toArray(new String[0]);
        Cursor var7 = var5.query("events_snapshot", var6, "app_id=?", var6, null, null, null);
        boolean var8 = var7.moveToFirst();
        if (!var8) {
            var7.close();
            if (var3 != null) {
                this.J("events", var3);
            } else {
                if (var4 != null) {
                    this.J("events", var4);
                    String var9 = var7.getString(0);
                    long var10 = var7.getLong(1);
                    if (0 >= 0) {
                        boolean var11 = "_f".equals(var9);
                        if (var11) {
                        } else {
                            boolean var12 = "_v".equals(var9);
                            if (var12) {
                            }
                        }
                    }
                    if (var9 != null) {
                        d0 var13 = this.I("events_snapshot", p0, var9);
                        if (var13 != null) {
                            this.J("events", var13);
                        } else {
                            boolean var16 = var7.moveToNext();
                            if (var16) { continue; }
                        }
                    }
                    d3.m(this.q.o0);
                    v1 var19 = w1.m(p0);
                    this.q.o0.o0.c("Error querying snapshot. appId", var19, var15);
                    if (var7 != null) {
                        var7.close();
                    }
                    if (0 == 0) {
                        if (var3 != null) {
                            continue;
                        }
                    }
                    if (1 == 0) {
                        if (var4 != null) {
                            continue;
                        }
                    }
                }
            }
        }
        this.K("events_snapshot", p0);
        return;
        if (var7 != null) {
            var7.close();
        }
        if (0 == 0) {
            if (var3 == null) {
            } else {
                this.J("events", var3);
            }
        }
        if (1 == 0) {
            if (var4 != null) {
                this.J("events", var4);
            }
        }
        this.K("events_snapshot", p0);
        throw var14;
    }

    public final void c0(String p0, String p1) {
        k.d(p0);
        k.d(p1);
        this.i();
        this.j();
        SQLiteDatabase var1 = this.Z();
        int var2 = var1.delete("user_attributes", "app_id=? and name=?", var1);
        return;
        d3.m(this.q.o0);
        v1 var4 = w1.m(p0);
        String var5 = this.q.s0.c(p1);
        this.q.o0.o0.d("Error deleting user property. appId", var4, var5, var3);
        return;
    }

    public final boolean d0(h9 p0) {
        this.i();
        this.j();
        h9 var1 = this.e0(p0.a, p0.c);
        if (var1 == null) {
            boolean var2 = j9.i0(p0.c);
            if (var2) {
                long var3 = this.E("select count(1) from user_attributes where app_id=? and name not like '!_%' escape '!'", var2);
                int var4 = this.q.Z.q(p0.a, a1.W);
                int var5 = Math.min(var4, 100);
                int var6 = Math.max(var5, 25);
                if (100 >= 0) { break; }
            } else {
                boolean var7 = "_npa".equals(p0.c);
                if (!var7) {
                    long var8 = this.E("select count(1) from user_attributes where app_id=? and origin=? AND name like '!_%' escape '!'", var7);
                    if (r8 >= 0) {
                        return false;
                    }
                }
            }
        }
        ContentValues var9 = new ContentValues();
        var9.put("app_id", p0.a);
        var9.put("origin", p0.b);
        var9.put("name", p0.c);
        Long var10 = Long.valueOf(p0.d, r6);
        var9.put("set_timestamp", var10);
        v.V(var9, p0.e);
        SQLiteDatabase var11 = this.Z();
        long var12 = var11.insertWithOnConflict("user_attributes", null, var9, 5);
        if (var11 == null) {
            d3.m(this.q.o0);
            v1 var13 = w1.m(p0.a);
            this.q.o0.o0.b(var13, "Failed to insert/update user property (got -1). appId");
            d3.m(this.q.o0);
            v1 var15 = w1.m(p0.a);
            this.q.o0.o0.c("Error storing user property. appId", var15, var14);
        }
        return true;
    }

    public final h9 e0(String p0, String p1) {
        k.d(p0);
        k.d(p1);
        this.i();
        this.j();
        SQLiteDatabase var1 = this.Z();
        Cursor var2 = var1.query("user_attributes", var1, "app_id=? and name=?", var1, null, null, null);
        boolean var3 = var2.moveToFirst();
        if (!var3) {
        } else {
            long var4 = var2.getLong(0);
            Object var5 = this.v(var2, 1);
            if (var5 == null) {
            } else {
                String var6 = var2.getString(2);
                h9 var7 = new h9(p0, var6, p1, var4, null, var5);
                boolean var8 = var2.moveToNext();
                if (var8) {
                    d3.m(this.q.o0);
                    v1 var9 = w1.m(p0);
                    this.q.o0.o0.b(var9, "Got multiple records for user property, expected one. appId");
                } else {
                    var2.close();
                    return var7;
                    continue;
                }
                d3.m(this.q.o0);
                v1 var15 = w1.m(p0);
                String var16 = this.q.s0.c(p1);
                this.q.o0.o0.d("Error querying user property. appId", var15, var16, var11);
            }
        }
        if (var2 != null) {
            var2.close();
        }
        return null;
        if (var2 != null) {
            var2.close();
        }
        throw var10;
    }

    public final List f0(String p0) {
        k.d(p0);
        this.i();
        this.j();
        ArrayList var1 = new ArrayList();
        SQLiteDatabase var2 = this.Z();
        Cursor var3 = var2.query("user_attributes", var2, "app_id=?", var2, null, null, "rowid", "1000");
        boolean var4 = var3.moveToFirst();
        if (var4) {
            String var5 = var3.getString(0);
            String var6 = var3.getString(1);
            if (var6 == null) {
            }
            long var8 = var3.getLong(2);
            Object var9 = this.v(var3, 3);
            if (var9 == null) {
                d3.m(this.q.o0);
                v1 var10 = w1.m(p0);
                this.q.o0.o0.b(var10, "Read invalid user property value, ignoring it. appId");
            } else {
                h9 var12 = new h9(p0, "", var5, var8, null, var9);
                boolean var13 = var1.add(var12);
                boolean var14 = var3.moveToNext();
                if (!var14) {
                } else {
                    continue;
                    d3.m(this.q.o0);
                    v1 var17 = w1.m(p0);
                    this.q.o0.o0.c("Error querying user properties. appId", var17, var7);
                }
                if (var3 != null) {
                    var3.close();
                }
                return Collections.EMPTY_LIST;
            }
        }
        if (var3 != null) {
            var3.close();
        }
        throw var11;
    }

    public final List g0(String p0, String p1, String p2) {
        k.d(p0);
        this.i();
        this.j();
        ArrayList var1 = new ArrayList();
        ArrayList var2 = new ArrayList(3);
        boolean var3 = var2.add(p0);
        StringBuilder var4 = new StringBuilder("app_id=?");
        boolean var5 = TextUtils.isEmpty(p1);
        if (!var5) {
            boolean var6 = var2.add(p1);
            var4.append(" and origin=?");
        } else {
            boolean var9 = TextUtils.isEmpty(p2);
            if (!var9) {
                String var10 = String.valueOf(p2);
                int var11 = var10.length();
                StringBuilder var12 = new StringBuilder((var11 + 1));
                var12.append(p2);
                var12.append("*");
                String var13 = var12.toString();
                boolean var14 = var2.add(var13);
                var4.append(" and name glob ?");
            }
            int var15 = var2.size();
            Object[] var16 = var2.toArray(new String[var15]);
            SQLiteDatabase var17 = this.Z();
            String var18 = var4.toString();
            Cursor var19 = var17.query("user_attributes", var17, var18, var16, null, null, "rowid", "1001");
            boolean var20 = var19.moveToFirst();
            if (!var20) {
            } else {
                int var21 = var1.size();
                if (var21 >= 1000) {
                    d3.m(this.q.o0);
                    Integer var22 = Integer.valueOf(1000);
                    this.q.o0.o0.b(var22, "Read more than the max allowed user properties, ignoring excess");
                } else {
                    String var25 = var19.getString(0);
                    long var26 = var19.getLong(1);
                    Object var27 = this.v(var19, 2);
                    String var28 = var19.getString(3);
                    if (var27 == null) {
                        d3.m(this.q.o0);
                        v1 var29 = w1.m(p0);
                        this.q.o0.o0.d("(2)Read invalid user property value, ignoring it", var29, var28, p2);
                    } else {
                        h9 var31 = new h9(p0, var28, var25, var26, r20, var27);
                        boolean var32 = var1.add(var31);
                        boolean var33 = var19.moveToNext();
                        if (!var33) {
                        } else {
                            continue;
                            continue;
                            d3.m(this.q.o0);
                            v1 var36 = w1.m(p0);
                            this.q.o0.o0.d("(2)Error querying user properties", var36, p1, var8);
                        }
                    }
                }
            }
        }
        if (0 != 0) {
            0.close();
        }
        return Collections.EMPTY_LIST;
        if (var19 != null) {
            var19.close();
        }
        throw var23;
    }

    public final boolean h0(h p0) {
        this.i();
        this.j();
        k.g(p0.q);
        h9 var1 = this.e0(p0.q, p0.Y.X);
        if (var1 == null) {
            long var2 = this.E("SELECT COUNT(1) FROM conditional_properties WHERE app_id=?", var1);
            if (r6 < 0) {
            } else {
                return false;
            }
        }
        ContentValues var3 = new ContentValues();
        var3.put("app_id", p0.q);
        var3.put("origin", p0.X);
        var3.put("name", p0.Y.X);
        Object var4 = p0.Y.k();
        k.g(var4);
        v.V(var3, var4);
        Boolean var5 = Boolean.valueOf(p0.n0);
        var3.put("active", var5);
        var3.put("trigger_event_name", p0.o0);
        Long var6 = Long.valueOf(p0.q0, "trigger_event_name");
        var3.put("trigger_timeout", var6);
        d3.k(this.q.r0);
        byte[] var7 = j9.O(p0.p0);
        var3.put("timed_out_event", var7);
        Long var8 = Long.valueOf(p0.Z, r6);
        var3.put("creation_timestamp", var8);
        d3.k(this.q.r0);
        byte[] var9 = j9.O(p0.r0);
        var3.put("triggered_event", var9);
        Long var10 = Long.valueOf(p0.Y.Y, "triggered_event");
        var3.put("triggered_timestamp", var10);
        Long var11 = Long.valueOf(p0.s0, "triggered_timestamp");
        var3.put("time_to_live", var11);
        byte[] var12 = j9.O(p0.t0);
        var3.put("expired_event", var12);
        SQLiteDatabase var13 = this.Z();
        long var14 = var13.insertWithOnConflict("conditional_properties", null, var3, 5);
        if (var13 == null) {
            d3.m(this.q.o0);
            v1 var15 = w1.m(p0.q);
            this.q.o0.o0.b(var15, "Failed to insert/update conditional user property (got -1)");
            d3.m(this.q.o0);
            v1 var17 = w1.m(p0.q);
            this.q.o0.o0.c("Error storing conditional user property", var17, var16);
        }
        return true;
    }

    public final h i0(String p0, String p1) {
        k.d(p0);
        k.d(p1);
        this.i();
        this.j();
        SQLiteDatabase var1 = this.Z();
        Cursor var2 = var1.query("conditional_properties", var1, "app_id=? and name=?", var1, null, null, null);
        boolean var3 = var2.moveToFirst();
        if (!var3) {
        } else {
            String var4 = var2.getString(0);
            if (var4 == null) {
            }
            Object var6 = this.v(var2, 1);
            int var7 = var2.getInt(2);
            if (var7 != 0) {
            } else {
            }
            String var8 = var2.getString(3);
            long var9 = var2.getLong(4);
            b9.T(this.X.p0);
            byte[] var10 = var2.getBlob(5);
            Parcelable var11 = this.X.p0.I(var10, h0.CREATOR);
            long var12 = var2.getLong(6);
            b9.T(this.X.p0);
            byte[] var13 = var2.getBlob(7);
            Parcelable var14 = this.X.p0.I(var13, h0.CREATOR);
            long var15 = var2.getLong(8);
            long var16 = var2.getLong(9);
            b9.T(this.X.p0);
            byte[] var17 = var2.getBlob(10);
            Parcelable var18 = this.X.p0.I(var17, h0.CREATOR);
            f9 var19 = new f9(var15, r4, var6, p1, "");
            h var20 = new h(p0, "", var19, var12, false, null, var8, var11, var9, "time_to_live", var14, var16, r24, var18);
            boolean var21 = var2.moveToNext();
            if (var21) {
                d3.m(this.q.o0);
                v1 var22 = w1.m(p0);
                String var23 = this.q.s0.c(p1);
                this.q.o0.o0.c("Got multiple records for conditional property, expected one", var22, var23);
            } else {
                var2.close();
                return var20;
            }
            d3.m(this.q.o0);
            v1 var28 = w1.m(p0);
            String var29 = this.q.s0.c(p1);
            this.q.o0.o0.d("Error querying conditional property", var28, var29, var24);
        }
        if (var2 != null) {
            var2.close();
        }
        return null;
        if (var2 != null) {
            var2.close();
        }
        throw var5;
    }

    public final void j0(String p0, String p1) {
        k.d(p0);
        k.d(p1);
        this.i();
        this.j();
        SQLiteDatabase var1 = this.Z();
        int var2 = var1.delete("conditional_properties", "app_id=? and name=?", var1);
        return;
        d3.m(this.q.o0);
        v1 var4 = w1.m(p0);
        String var5 = this.q.s0.c(p1);
        this.q.o0.o0.d("Error deleting conditional property", var4, var5, var3);
        return;
    }

    public final List k0(String p0, String p1, String p2) {
        k.d(p0);
        this.i();
        this.j();
        ArrayList var1 = new ArrayList(3);
        boolean var2 = var1.add(p0);
        StringBuilder var3 = new StringBuilder("app_id=?");
        boolean var4 = TextUtils.isEmpty(p1);
        if (!var4) {
            boolean var5 = var1.add(p1);
            var3.append(" and origin=?");
        }
        boolean var6 = TextUtils.isEmpty(p2);
        if (!var6) {
            String var7 = String.valueOf(p2);
            String var8 = var7.concat("*");
            boolean var9 = var1.add(var8);
            var3.append(" and name glob ?");
        }
        int var10 = var1.size();
        Object[] var11 = var1.toArray(new String[var10]);
        String var12 = var3.toString();
        List var13 = this.l0(var12, var11);
        return var13;
    }

    public final void l() {
        return;
    }

    public final List l0(String p0, String[] p1) {
        this.i();
        this.j();
        ArrayList var1 = new ArrayList();
        SQLiteDatabase var2 = this.Z();
        Cursor var3 = var2.query("conditional_properties", var2, p0, p1, null, null, "rowid", "1001");
        boolean var4 = var3.moveToFirst();
        if (var4) {
            int var5 = var1.size();
            if (var5 >= 1000) {
                d3.m(this.q.o0);
                Integer var6 = Integer.valueOf(1000);
                this.q.o0.o0.b(var6, "Read more than the max allowed conditional properties, ignoring extra");
            } else {
                String var9 = var3.getString(0);
                String var10 = var3.getString(1);
                String var11 = var3.getString(2);
                Object var12 = this.v(var3, 3);
                int var13 = var3.getInt(4);
                if (var13 != 0) {
                } else {
                }
                String var14 = var3.getString(5);
                long var15 = var3.getLong(6);
                b9.T(this.X.p0);
                byte[] var16 = var3.getBlob(7);
                Parcelable var17 = this.X.p0.I(var16, h0.CREATOR);
                long var18 = var3.getLong(8);
                b9.T(this.X.p0);
                byte[] var19 = var3.getBlob(9);
                Parcelable var20 = this.X.p0.I(var19, h0.CREATOR);
                long var21 = var3.getLong(10);
                long var22 = var3.getLong(11);
                b9.T(this.X.p0);
                byte[] var23 = var3.getBlob(12);
                Parcelable var24 = this.X.p0.I(var23, h0.CREATOR);
                f9 var25 = new f9(var21, p1, var12, var11, var10);
                h var26 = new h(var9, var10, var25, var18, "trigger_event_name", null, var14, var17, var15, "triggered_timestamp", var20, var22, r26, var24);
                boolean var27 = var1.add(var26);
                boolean var28 = var3.moveToNext();
                if (var28) { continue; }
            }
            d3.m(this.q.o0);
            this.q.o0.o0.b(var8, "Error querying conditional user property value");
        }
        if (var3 != null) {
            var3.close();
        }
        return Collections.EMPTY_LIST;
        if (var3 != null) {
            var3.close();
        }
        throw var7;
    }

    public final long m(String p0, s5 p1, String p2, Map p3, i6 p4, Long p5) {
        this.i();
        this.j();
        k.g(p1);
        k.d(p0);
        this.i();
        this.j();
        boolean var1 = this.T();
        if (!var1) {
        } else {
            long var2 = this.X.r0.o0.a();
            Class var3 = this.q.t0.getClass();
            long var4 = SystemClock.elapsedRealtime();
            long var5 = Math.abs((var4 - var2), r9);
            Object var6 = a1.N.a(null);
            long var7 = var6.longValue();
            if (var6 > 0) {
                this.X.r0.o0.b(var4, r13);
                this.i();
                this.j();
                boolean var8 = this.T();
                if (!var8) {
                } else {
                    SQLiteDatabase var9 = this.Z();
                    String var10 = this.M();
                    int var11 = var9.delete("upload_queue", var10, new String[0]);
                    if (var11 > 0) {
                        d3.m(this.q.o0);
                        Integer var12 = Integer.valueOf(var11);
                        this.q.o0.w0.b(var12, "Deleted stale MeasurementBatch rows from upload_queue. rowsDeleted");
                    }
                }
                k.d(p0);
                this.i();
                this.j();
                int var13 = this.q.Z.q(p0, a1.A);
                if (var13 > 0) {
                    SQLiteDatabase var14 = this.Z();
                    String var15 = String.valueOf(var13);
                    int var16 = var14.delete("upload_queue", "rowid in (SELECT rowid FROM upload_queue WHERE app_id=? ORDER BY rowid DESC LIMIT -1 OFFSET ?)", var15);
                    d3.m(this.q.o0);
                    v1 var18 = w1.m(p0);
                    this.q.o0.o0.c("Error deleting over the limit queued batches. appId", var18, var17);
                }
            }
        }
        ArrayList var19 = new ArrayList();
        Set var20 = p3.entrySet();
        Iterator var21 = var20.iterator();
        boolean var22 = var21.hasNext();
        if (var22) {
            Object var23 = var21.next();
            Object var24 = var23.getKey();
            Object var25 = var23.getValue();
            String var26 = String.valueOf(var24);
            int var27 = var26.length();
            String var28 = String.valueOf(var25);
            int var29 = var28.length();
            StringBuilder var30 = new StringBuilder(((var27 + var27) + var29));
            var30.append(var24);
            var30.append("=");
            var30.append(var25);
            String var31 = var30.toString();
            boolean var32 = var19.add(var31);
            continue;
        }
        byte[] var33 = p1.e();
        ContentValues var34 = new ContentValues();
        var34.put("app_id", p0);
        var34.put("measurement_batch", var33);
        var34.put("upload_uri", p2);
        StringBuilder var35 = new StringBuilder();
        Iterator var36 = var19.iterator();
        boolean var37 = var36.hasNext();
        if (var37) {
            Object var38 = var36.next();
            var35.append(var38);
            boolean var39 = var36.hasNext();
            if (var39) {
                var35.append("\r\n");
                continue;
            }
        }
        String var40 = var35.toString();
        var34.put("upload_headers", var40);
        Integer var41 = Integer.valueOf(p4.q);
        var34.put("upload_type", var41);
        Class var42 = this.q.t0.getClass();
        long var43 = System.currentTimeMillis();
        Long var44 = Long.valueOf(var43, r11);
        var34.put("creation_timestamp", var44);
        Integer var45 = Integer.valueOf(0);
        var34.put("retry_count", var45);
        if (p5 != null) {
            var34.put("associated_row_id", p5);
        }
        SQLiteDatabase var46 = this.Z();
        long var47 = var46.insert("upload_queue", null, var34);
        if (var46 == null) {
            d3.m(this.q.o0);
            this.q.o0.o0.b(p0, "Failed to insert MeasurementBatch (got -1) to upload_queue. appId");
        } else {
            return var47;
        }
        d3.m(this.q.o0);
        this.q.o0.o0.c("Error storing MeasurementBatch to upload_queue. appId", p0, var48);
        return -1L;
    }

    public final d2 m0(String p0) {
        k.d(p0);
        this.i();
        this.j();
        SQLiteDatabase var1 = this.Z();
        Cursor var2 = var1.query("apps", var1, "app_id=?", var1, null, null, null);
        boolean var3 = var2.moveToFirst();
        if (!var3) {
        } else {
            d2 var4 = new d2(this.X.u0, p0);
            l4 var5 = this.X.a(p0);
            boolean var6 = var5.i(k4.Y);
            if (var6) {
                String var7 = var2.getString(0);
                var4.F(var7);
            } else {
                String var9 = var2.getString(1);
                var4.H(var9);
                l4 var10 = this.X.a(p0);
                boolean var11 = var10.i(k4.X);
                if (var11) {
                    String var12 = var2.getString(2);
                    var4.I(var12);
                }
                long var13 = var2.getLong(3);
                var4.e(var13, k4.X);
                long var14 = var2.getLong(4);
                var4.L(var14, k4.X);
                long var15 = var2.getLong(5);
                var4.M(var15, k4.X);
                String var16 = var2.getString(6);
                var4.O(var16);
                String var17 = var2.getString(7);
                var4.R(var17);
                long var18 = var2.getLong(8);
                var4.S(var18, k4.X);
                long var19 = var2.getLong(9);
                var4.a(var19, k4.X);
                boolean var20 = var2.isNull(10);
                if (!var20) {
                    int var21 = var2.getInt(10);
                    if (var21 == 0) { break; }
                }
                var4.d(false);
                long var22 = var2.getLong(11);
                var4.i(var22, var20);
                long var23 = var2.getLong(12);
                var4.j(var23, var20);
                long var24 = var2.getLong(13);
                var4.k(var24, var20);
                long var25 = var2.getLong(14);
                var4.l(var25, var20);
                long var26 = var2.getLong(15);
                var4.f(var26, var20);
                long var27 = var2.getLong(16);
                var4.g(var27, var20);
                boolean var28 = var2.isNull(17);
                if (var28) {
                } else {
                    int var29 = var2.getInt(17);
                }
                var4.Q(var29, var28);
                String var30 = var2.getString(18);
                var4.K(var30);
                long var31 = var2.getLong(19);
                var4.n(var31, var28);
                long var32 = var2.getLong(20);
                var4.m(var32, var28);
                String var33 = var2.getString(21);
                var4.v(var33);
                boolean var34 = var2.isNull(23);
                if (!var34) {
                    int var35 = var2.getInt(23);
                    if (var35 == 0) { break; }
                }
                d3.m(var4.a.p0);
                var4.a.p0.i();
                if (var4.p != 0) {
                } else {
                }
                var4.Q = (var4.Q | 0);
                var4.p = false;
                boolean var36 = var2.isNull(25);
                if (var36) {
                } else {
                    long var37 = var2.getLong(25);
                }
                var4.c(var37, var36);
                boolean var38 = var2.isNull(26);
                if (!var38) {
                    String var39 = var2.getString(26);
                    String[] var40 = var39.split(",", -1);
                    List var41 = Arrays.asList(var40);
                    var4.x(var41);
                }
                l4 var42 = this.X.a(p0);
                boolean var43 = var42.i(k4.Y);
                if (var43) {
                    String var44 = var2.getString(28);
                    d3.m(var4.a.p0);
                    var4.a.p0.i();
                    boolean var45 = Objects.equals(var4.t, var44);
                    var4.Q = (var4.Q | (var45 ^ 1));
                    var4.t = var44;
                } else {
                    boolean var47 = var2.isNull(29);
                    if (!var47) {
                        int var48 = var2.getInt(29);
                        if (var48 != 0) {
                        } else {
                        }
                    }
                    d3.m(var4.a.p0);
                    var4.a.p0.i();
                    if (var4.u != 0) {
                    } else {
                    }
                    var4.Q = (var4.Q | 0);
                    var4.u = false;
                    long var49 = var2.getLong(39);
                    var4.r(var49, ",");
                    String var50 = var2.getString(36);
                    d3.m(var4.a.p0);
                    var4.a.p0.i();
                    if (var4.C != var50) {
                    } else {
                    }
                    var4.Q = (var4.Q | 0);
                    var4.C = var50;
                    long var51 = var2.getLong(30);
                    var4.z(var51, ",");
                    long var52 = var2.getLong(31);
                    var4.A(var52, ",");
                    fd.a();
                    boolean var53 = this.q.Z.s(p0, a1.Q0);
                    if (var53) {
                        int var54 = var2.getInt(32);
                        d3.m(var4.a.p0);
                        var4.a.p0.i();
                        if (var4.x != var54) {
                        } else {
                        }
                        var4.Q = (var4.Q | 0);
                        var4.x = var54;
                        long var55 = var2.getLong(35);
                        var4.B(var55, ",");
                    }
                    boolean var56 = var2.isNull(33);
                    if (!var56) {
                        int var57 = var2.getInt(33);
                        if (var57 != 0) {
                        } else {
                        }
                    }
                    d3.m(var4.a.p0);
                    var4.a.p0.i();
                    if (var4.y != 0) {
                    } else {
                    }
                    var4.Q = (var4.Q | 0);
                    var4.y = false;
                    boolean var58 = var2.isNull(34);
                    if (var58) {
                    } else {
                        int var59 = var2.getInt(34);
                        if (var59 != 0) {
                        } else {
                        }
                        Boolean var60 = Boolean.valueOf(false);
                    }
                    d3.m(var4.a.p0);
                    var4.a.p0.i();
                    boolean var61 = Objects.equals(var4.q, var60);
                    var4.Q = (var4.Q | (var61 ^ 1));
                    var4.q = var60;
                    int var62 = var2.getInt(37);
                    var4.p(var62);
                    int var63 = var2.getInt(38);
                    var4.q(var63);
                    boolean var64 = var2.isNull(40);
                    if (var64) {
                    } else {
                        String var65 = var2.getString(40);
                        k.g(var65);
                    }
                    d3.m(var4.a.p0);
                    var4.a.p0.i();
                    if (var4.G != var65) {
                    } else {
                    }
                    var4.Q = (var4.Q | 0);
                    var4.G = var65;
                    boolean var66 = var2.isNull(41);
                    if (!var66) {
                        long var67 = var2.getLong(41);
                        Long var68 = Long.valueOf(var67, ",");
                        d3.m(var4.a.p0);
                        var4.a.p0.i();
                        boolean var69 = Objects.equals(var4.z, var68);
                        var4.Q = (var4.Q | (var69 ^ 1));
                        var4.z = var68;
                    }
                    boolean var70 = var2.isNull(42);
                    if (!var70) {
                        long var71 = var2.getLong(42);
                        Long var72 = Long.valueOf(var71, ",");
                        d3.m(var4.a.p0);
                        var4.a.p0.i();
                        boolean var73 = Objects.equals(var4.A, var72);
                        var4.Q = (var4.Q | (var73 ^ 1));
                        var4.A = var72;
                    }
                    byte[] var74 = var2.getBlob(43);
                    d3.m(var4.a.p0);
                    var4.a.p0.i();
                    if (var4.H != var74) {
                    } else {
                    }
                    var4.Q = (var4.Q | 0);
                    var4.H = var74;
                    boolean var75 = var2.isNull(44);
                }
            }
        }
        // ... (50 additional opcodes)
    }

    public final List n(String p0, j8 p1, int p2) {
        k.d(p0);
        this.i();
        this.j();
        SQLiteDatabase var1 = this.Z();
        String var2 = v.N(p1.q);
        String var3 = this.M();
        int var4 = var2.length();
        int var5 = var3.length();
        StringBuilder var6 = new StringBuilder(((var4 + var4) + var5));
        var6.append("app_id=?");
        var6.append(var2);
        var6.append(" AND NOT ");
        var6.append(var3);
        String var7 = var6.toString();
        if (p2 > 0) {
            String var8 = String.valueOf(p2);
        } else {
        }
        Cursor var9 = var1.query("upload_queue", var1, var7, var7, null, null, "creation_timestamp ASC", null);
        ArrayList var10 = new ArrayList();
        boolean var11 = var9.moveToNext();
        if (var11) {
            long var12 = var9.getLong(0);
            byte[] var13 = var9.getBlob(2);
            String var14 = var9.getString(3);
            String var15 = var9.getString(4);
            int var16 = var9.getInt(5);
            int var17 = var9.getInt(6);
            long var18 = var9.getLong(7);
            long var19 = var9.getLong(8);
            long var20 = var9.getLong(9);
            d9 var21 = this.L(p0, var12, var7, var13, var14, var15, var16, var17, var18, "associated_row_id", var19, r15, var20, r17);
            if (var21 == null) { continue; }
            boolean var22 = var10.add(var21);
            continue;
        } else {
        }
        d3.m(this.q.o0);
        this.q.o0.o0.c("Error to querying MeasurementBatch from upload_queue. appId", p0, var24);
        if (var9 != null) {
            var9.close();
        }
        return Collections.EMPTY_LIST;
        if (var9 != null) {
            var9.close();
        }
        throw var23;
    }

    public final void n0(d2 p0, boolean p1) {
        this.i();
        this.j();
        String var1 = p0.D();
        k.g(var1);
        ContentValues var2 = new ContentValues();
        var2.put("app_id", var1);
        if (p1) {
            var2.put("app_instance_id", null);
        } else {
            l4 var3 = this.X.a(var1);
            boolean var4 = var3.i(k4.Y);
            if (var4) {
                String var5 = p0.E();
                var2.put("app_instance_id", var5);
            }
        }
        String var6 = p0.G();
        var2.put("gmp_app_id", var6);
        l4 var7 = this.X.a(var1);
        boolean var8 = var7.i(k4.X);
        if (var8) {
            d3.m(p0.a.p0);
            p0.a.p0.i();
            var2.put("resettable_device_id_hash", p0.e);
        }
        d3.m(p0.a.p0);
        p0.a.p0.i();
        Long var9 = Long.valueOf(p0.g, r10);
        var2.put("last_bundle_index", var9);
        d3.m(p0.a.p0);
        p0.a.p0.i();
        Long var10 = Long.valueOf(p0.h, r10);
        var2.put("last_bundle_start_timestamp", var10);
        d3.m(p0.a.p0);
        p0.a.p0.i();
        Long var11 = Long.valueOf(p0.i, r10);
        var2.put("last_bundle_end_timestamp", var11);
        String var12 = p0.N();
        var2.put("app_version", var12);
        d3.m(p0.a.p0);
        p0.a.p0.i();
        var2.put("app_store", p0.l);
        d3.m(p0.a.p0);
        p0.a.p0.i();
        Long var13 = Long.valueOf(p0.m, r10);
        var2.put("gmp_version", var13);
        d3.m(p0.a.p0);
        p0.a.p0.i();
        Long var14 = Long.valueOf(p0.n, r10);
        var2.put("dev_cert_hash", var14);
        d3.m(p0.a.p0);
        p0.a.p0.i();
        Boolean var15 = Boolean.valueOf(p0.o);
        var2.put("measurement_enabled", var15);
        d3.m(p0.a.p0);
        p0.a.p0.i();
        Long var16 = Long.valueOf(p0.J, r10);
        var2.put("day", var16);
        d3.m(p0.a.p0);
        p0.a.p0.i();
        Long var17 = Long.valueOf(p0.K, r10);
        var2.put("daily_public_events_count", var17);
        d3.m(p0.a.p0);
        p0.a.p0.i();
        Long var18 = Long.valueOf(p0.L, r10);
        var2.put("daily_events_count", var18);
        d3.m(p0.a.p0);
        p0.a.p0.i();
        Long var19 = Long.valueOf(p0.M, r10);
        var2.put("daily_conversions_count", var19);
        d3.m(p0.a.p0);
        p0.a.p0.i();
        Long var20 = Long.valueOf(p0.R, r10);
        var2.put("config_fetched_time", var20);
        d3.m(p0.a.p0);
        p0.a.p0.i();
        Long var21 = Long.valueOf(p0.S, r10);
        var2.put("failed_config_fetch_time", var21);
        long var22 = p0.P();
        Long var23 = Long.valueOf(var22, r10);
        var2.put("app_version_int", var23);
        String var24 = p0.J();
        var2.put("firebase_instance_id", var24);
        d3.m(p0.a.p0);
        p0.a.p0.i();
        Long var25 = Long.valueOf(p0.N, r10);
        var2.put("daily_error_events_count", var25);
        d3.m(p0.a.p0);
        p0.a.p0.i();
        Long var26 = Long.valueOf(p0.O, r10);
        var2.put("daily_realtime_events_count", var26);
        d3.m(p0.a.p0);
        p0.a.p0.i();
        var2.put("health_monitor_sample", p0.P);
        Long var27 = Long.valueOf(0L, r10);
        var2.put("android_id", var27);
        d3.m(p0.a.p0);
        p0.a.p0.i();
        Boolean var28 = Boolean.valueOf(p0.p);
        var2.put("adid_reporting_enabled", var28);
        long var29 = p0.b();
        Long var30 = Long.valueOf(var29, r12);
        var2.put("dynamite_version", var30);
        l4 var31 = this.X.a(var1);
        boolean var32 = var31.i(k4.Y);
        if (var32) {
            d3.m(p0.a.p0);
            p0.a.p0.i();
            var2.put("session_stitching_token", p0.t);
        }
        boolean var33 = p0.y();
        Boolean var34 = Boolean.valueOf(var33);
        var2.put("sgtm_upload_enabled", var34);
        d3.m(p0.a.p0);
        p0.a.p0.i();
        Long var35 = Long.valueOf(p0.v, this.X);
        var2.put("target_os_version", var35);
        d3.m(p0.a.p0);
        p0.a.p0.i();
        Long var36 = Long.valueOf(p0.w, this.X);
        var2.put("session_stitching_token_hash", var36);
        fd.a();
        boolean var37 = this.q.Z.s(var1, a1.Q0);
        if (var37) {
            d3.m(p0.a.p0);
            p0.a.p0.i();
            Integer var38 = Integer.valueOf(p0.x);
            var2.put("ad_services_version", var38);
            d3.m(p0.a.p0);
            p0.a.p0.i();
            Long var39 = Long.valueOf(p0.B, r12);
            var2.put("attribution_eligibility_status", var39);
        }
        d3.m(p0.a.p0);
        p0.a.p0.i();
        Boolean var40 = Boolean.valueOf(p0.y);
        var2.put("unmatched_first_open_without_ad_id", var40);
        Boolean var41 = p0.w();
        var2.put("npa_metadata_value", var41);
        d3.m(p0.a.p0);
        p0.a.p0.i();
        Long var42 = Long.valueOf(p0.F, r12);
        var2.put("bundle_delivery_index", var42);
        String var43 = p0.C();
        var2.put("sgtm_preview_key", var43);
        d3.m(p0.a.p0);
        p0.a.p0.i();
        Integer var44 = Integer.valueOf(p0.D);
        var2.put("dma_consent_state", var44);
        d3.m(p0.a.p0);
        p0.a.p0.i();
        Integer var45 = Integer.valueOf(p0.E);
        var2.put("daily_realtime_dcu_count", var45);
        String var46 = p0.s();
        var2.put("serialized_npa_metadata", var46);
        int var47 = p0.t();
        Integer var48 = Integer.valueOf(var47);
        var2.put("client_upload_eligibility", var48);
        d3.m(p0.a.p0);
        p0.a.p0.i();
        if (p0.s != null) {
            boolean var49 = p0.s.isEmpty();
            if (var49) {
                d3.m(this.q.o0);
                this.q.o0.r0.b(var1, "Safelisted events should not be an empty list. appId");
            } else {
                String var50 = TextUtils.join(",", p0.s);
                var2.put("safelisted_events", var50);
            }
        }
        Object var51 = gc.X.q.get();
        Class var52 = var51.getClass();
        boolean var53 = this.q.Z.s(null, a1.L0);
        if (var53) {
            boolean var54 = var2.containsKey("safelisted_events");
            if (!var54) {
                var2.put("safelisted_events", null);
            }
        }
        d3.m(p0.a.p0);
        p0.a.p0.i();
        var2.put("unmatched_pfo", p0.z);
        d3.m(p0.a.p0);
        p0.a.p0.i();
        var2.put("unmatched_uwa", p0.A);
        d3.m(p0.a.p0);
        p0.a.p0.i();
        var2.put("ad_campaign_info", p0.H);
        SQLiteDatabase var55 = this.Z();
        int var56 = var55.update("apps", var2, "app_id = ?", var55);
        if (var56 == 0) {
            long var57 = var55.insertWithOnConflict("apps", null, var2, 5);
            if (p0.a == null) {
                d3.m(this.q.o0);
                v1 var58 = w1.m(var1);
                this.q.o0.o0.b(var58, "Failed to insert/update app (got -1). appId");
                return;
            } else {
                return;
            }
        }
        d3.m(this.q.o0);
        v1 var60 = w1.m(var1);
        this.q.o0.o0.c("Error storing app. appId", var60, var59);
        return;
    }

    public final boolean o(String p0) {
        new i6[1][0] = i6.Y;
        ArrayList var1 = new ArrayList(1);
        Integer var2 = Integer.valueOf(new i6[1][0].q);
        boolean var3 = var1.add(var2);
        String var4 = v.N(var1);
        String var5 = this.M();
        int var6 = var4.length();
        int var7 = var5.length();
        StringBuilder var8 = new StringBuilder(((var6 + var6) + var7));
        var8.append("SELECT COUNT(1) > 0 FROM upload_queue WHERE app_id=?");
        var8.append(var4);
        var8.append(" AND NOT ");
        var8.append(var5);
        String var9 = var8.toString();
        long var10 = this.E(var9, var9);
        if (var9 != null) {
            return true;
        }
        return false;
    }

    public final r o0(long p0, String p1, boolean p2, boolean p3, boolean p4, boolean p5) {
        r var1 = this.p0(p0, r2, p1, 1L, r5, false, false, p2, false, p3, p4, p5);
        return var1;
    }

    public final void p(Long p0) {
        this.i();
        this.j();
        SQLiteDatabase var1 = this.Z();
        String var2 = p0.toString();
        int var3 = var1.delete("upload_queue", "rowid=?", var2);
        if (var3 != 1) {
            d3.m(this.q.o0);
            this.q.o0.r0.a("Deleted fewer rows from upload_queue than expected");
            return;
        } else {
            return;
        }
        d3.m(this.q.o0);
        this.q.o0.o0.b(var4, "Failed to delete a MeasurementBatch in a upload_queue table");
        throw var4;
    }

    public final r p0(long p0, String p1, long p2, boolean p3, boolean p4, boolean p5, boolean p6, boolean p7, boolean p8, boolean p9) {
        k.d(p1);
        this.i();
        this.j();
        Object var1 = new Object();
        SQLiteDatabase var2 = this.Z();
        Cursor var3 = var2.query("apps", var2, "app_id=?", var2, null, null, null);
        boolean var4 = var3.moveToFirst();
        if (!var4) {
            d3.m(this.q.o0);
            v1 var5 = w1.m(p1);
            this.q.o0.r0.b(var5, "Not updating daily counts, app is not known. appId");
        } else {
            long var8 = var3.getLong(0);
            if ("app_id=?" == null) {
                long var9 = var3.getLong(1);
                var1.b = var9;
                long var10 = var3.getLong(2);
                var1.a = var10;
                long var11 = var3.getLong(3);
                var1.c = var11;
                long var12 = var3.getLong(4);
                var1.d = var12;
                long var13 = var3.getLong(5);
                var1.e = var13;
                long var14 = var3.getLong(6);
                var1.f = var14;
                long var15 = var3.getLong(7);
                var1.g = var15;
            }
            if (p3) {
                var1.b = (var1.b + p2);
            }
            if (p4) {
                var1.a = (var1.a + p2);
            }
            if (p5) {
                var1.c = (var1.c + p2);
            }
            if (p6) {
                var1.d = (var1.d + p2);
            }
            if (p7) {
                var1.e = (var1.e + p2);
            }
            if (p8) {
                var1.f = (var1.f + p2);
            }
            if (p9) {
                var1.g = (var1.g + p2);
            }
            ContentValues var16 = new ContentValues();
            Long var17 = Long.valueOf(p0, r16);
            var16.put("day", var17);
            Long var18 = Long.valueOf(var1.a, var2);
            var16.put("daily_public_events_count", var18);
            Long var19 = Long.valueOf(var1.b, var2);
            var16.put("daily_events_count", var19);
            Long var20 = Long.valueOf(var1.c, var2);
            var16.put("daily_conversions_count", var20);
            Long var21 = Long.valueOf(var1.d, var2);
            var16.put("daily_error_events_count", var21);
            Long var22 = Long.valueOf(var1.e, var2);
            var16.put("daily_realtime_events_count", var22);
            Long var23 = Long.valueOf(var1.f, var2);
            var16.put("daily_realtime_dcu_count", var23);
            Long var24 = Long.valueOf(var1.g, var2);
            var16.put("daily_registered_triggers_count", var24);
            int var25 = var2.update("apps", var16, "app_id=?", void);
        }
        d3.m(this.q.o0);
        v1 var26 = w1.m(p1);
        this.q.o0.o0.c("Error updating daily counts. appId", var26, var7);
        if (var3 != null) {
            var3.close();
        }
        return var1;
        if (var3 != null) {
            var3.close();
        }
        throw var6;
    }

    public final String q() {
        SQLiteDatabase var1 = this.Z();
        Cursor var2 = var1.rawQuery("select app_id from queue order by has_realtime desc, rowid asc limit 1;", null);
        boolean var3 = var2.moveToFirst();
        if (var3) {
            String var4 = var2.getString(0);
            var2.close();
            return var4;
            d3.m(this.q.o0);
            this.q.o0.o0.b(var6, "Database error getting next bundle app id");
        }
        if (var2 != null) {
            var2.close();
        }
        return var5;
        if (var2 != null) {
            var2.close();
        }
        throw var5;
    }

    public final q q0(String p0) {
        k.d(p0);
        this.i();
        this.j();
        SQLiteDatabase var1 = this.Z();
        Cursor var2 = var1.query("apps", var1, "app_id=?", var1, null, null, null);
        boolean var3 = var2.moveToFirst();
        if (!var3) {
        } else {
            byte[] var4 = var2.getBlob(0);
            String var5 = var2.getString(1);
            String var6 = var2.getString(2);
            boolean var7 = var2.moveToNext();
            if (var7) {
                d3.m(this.q.o0);
                v1 var8 = w1.m(p0);
                this.q.o0.o0.b(var8, "Got multiple records for app config, expected one. appId");
            } else {
                if (var4 == null) {
                } else {
                    q var11 = new q(var4, var5, var6);
                    var2.close();
                    return var11;
                    d3.m(this.q.o0);
                    v1 var14 = w1.m(var9);
                    this.q.o0.o0.c("Error querying remote config. appId", var14, var10);
                }
            }
        }
        if (var2 != null) {
            var2.close();
        }
        return null;
        if (var2 != null) {
            var2.close();
        }
        throw var9;
    }

    public final void r(long p0) {
        this.i();
        this.j();
        SQLiteDatabase var1 = this.Z();
        String var2 = String.valueOf(p0, r4);
        int var3 = var1.delete("queue", "rowid=?", var2);
        if (var3 == 1) {
            return;
        }
        SQLiteException var4 = new SQLiteException("Deleted fewer rows from queue than expected");
        throw var4;
        d3.m(this.q.o0);
        this.q.o0.o0.b(var5, "Failed to delete a bundle in a queue table");
        throw var5;
    }

    public final void r0(u5 p0, boolean p1) {
        this.i();
        this.j();
        String var1 = p0.q();
        k.d(var1);
        boolean var2 = p0.c2();
        if (var2) {
            this.s();
            Class var3 = this.q.t0.getClass();
            long var4 = System.currentTimeMillis();
            long var5 = p0.d2();
            Object var6 = a1.S.a(null);
            long var7 = var6.longValue();
            if (r9 >= 0) {
                long var8 = p0.d2();
                Object var9 = a1.S.a(null);
                long var10 = var9.longValue();
                if (var9 <= 0) { break; }
            }
            d3.m(this.q.o0);
            String var11 = p0.q();
            v1 var12 = w1.m(var11);
            Long var13 = Long.valueOf(var4, r2);
            long var14 = p0.d2();
            Long var15 = Long.valueOf(var14, r8);
            this.q.o0.r0.d("Storing bundle outside of the max uploading time span. appId, now, timestamp", var12, var13, var15);
            byte[] var16 = p0.e();
            b9.T(this.X.p0);
            byte[] var17 = this.X.p0.P(var16);
            d3.m(this.q.o0);
            Integer var18 = Integer.valueOf(var17.length);
            this.q.o0.w0.b(var18, "Saving bundle, size");
            ContentValues var19 = new ContentValues();
            String var20 = p0.q();
            var19.put("app_id", var20);
            long var21 = p0.d2();
            Long var22 = Long.valueOf(var21, "app_id");
            var19.put("bundle_end_timestamp", var22);
            var19.put("data", var17);
            Integer var23 = Integer.valueOf(p1);
            var19.put("has_realtime", var23);
            boolean var24 = p0.q0();
            if (var24) {
                int var25 = p0.r0();
                Integer var26 = Integer.valueOf(var25);
                var19.put("retry_count", var26);
            }
            SQLiteDatabase var27 = this.Z();
            long var28 = var27.insert("queue", null, var19);
            if (var27 == null) {
                d3.m(this.q.o0);
                String var29 = p0.q();
                v1 var30 = w1.m(var29);
                this.q.o0.o0.b(var30, "Failed to insert bundle (got -1). appId");
                return;
            } else {
                return;
            }
            d3.m(this.q.o0);
            String var32 = p0.q();
            v1 var33 = w1.m(var32);
            this.q.o0.o0.c("Error storing bundle. appId", var33, var31);
            return;
            d3.m(this.q.o0.o0);
            String var35 = var33.q();
            v1 var36 = w1.m(var35);
            this.q.o0.o0.o0.c("Data loss. Failed to serialize bundle. appId", var36, var34);
            return;
        }
        u.k();
        return;
    }

    public final void s() {
        this.i();
        this.j();
        boolean var1 = this.T();
        if (!var1) {
        } else {
            long var2 = this.X.r0.n0.a();
            Class var3 = this.q.t0.getClass();
            long var4 = SystemClock.elapsedRealtime();
            long var5 = Math.abs((var4 - var2), r2);
            Object var6 = a1.N.a(null);
            long var7 = var6.longValue();
            if (var6 > 0) {
                this.X.r0.n0.b(var4, r5);
                this.i();
                this.j();
                boolean var8 = this.T();
                if (var8) {
                    SQLiteDatabase var9 = this.Z();
                    Class var10 = this.q.t0.getClass();
                    long var11 = System.currentTimeMillis();
                    String var12 = String.valueOf(var11, r2);
                    Object var13 = a1.S.a(null);
                    long var14 = var13.longValue();
                    String var15 = String.valueOf(var14, r5);
                    int var16 = var9.delete("queue", "abs(bundle_end_timestamp - ?) > cast(? as integer)", var15);
                    if (var16 > 0) {
                        d3.m(this.q.o0);
                        Integer var17 = Integer.valueOf(var16);
                        this.q.o0.w0.b(var17, "Deleted stale rows. rowsDeleted");
                    }
                }
            }
        }
        return;
    }

    public final void t(ArrayList p0) {
        this.i();
        this.j();
        k.g(p0);
        int var1 = p0.size();
        if (var1 != 0) {
            boolean var2 = this.T();
            if (!var2) {
                return;
            }
            String var3 = TextUtils.join(",", p0);
            String var4 = String.valueOf(var3);
            int var5 = var4.length();
            StringBuilder var6 = new StringBuilder((var5 + var5));
            String var7 = a0.c(var6, "(", var3, ")");
            int var8 = var7.length();
            StringBuilder var9 = new StringBuilder((var8 + var8));
            String var10 = a0.c(var9, "SELECT COUNT(1) FROM queue WHERE rowid IN ", var7, " AND retry_count =  2147483647 LIMIT 1");
            long var11 = this.E(var10, null);
            if (r7 > 0) {
                d3.m(this.q.o0);
                this.q.o0.r0.a("The number of upload retries exceeds the limit. Will remain unchanged.");
            }
            SQLiteDatabase var12 = this.Z();
            int var13 = var7.length();
            StringBuilder var14 = new StringBuilder((var13 + var13));
            var14.append("UPDATE queue SET retry_count = IFNULL(retry_count, 0) + 1 WHERE rowid IN ");
            var14.append(var7);
            var14.append(" AND (retry_count IS NULL OR retry_count < 2147483647)");
            String var15 = var14.toString();
            var12.execSQL(var15);
            return;
            d3.m(this.q.o0);
            this.q.o0.o0.b(var16, "Error incrementing retry count. error");
            return;
        }
        g.l("Given Integer is zero");
        return;
    }

    public final void u(Long p0) {
        this.i();
        this.j();
        boolean var1 = this.T();
        if (!var1) {
            return;
        }
        String var2 = p0.toString();
        int var3 = var2.length();
        StringBuilder var4 = new StringBuilder((var3 + var3));
        var4.append("SELECT COUNT(1) FROM upload_queue WHERE rowid = ");
        var4.append(p0);
        var4.append(" AND retry_count =  2147483647 LIMIT 1");
        String var5 = var4.toString();
        long var6 = this.E(var5, null);
        if (r9 > 0) {
            d3.m(this.q.o0);
            this.q.o0.r0.a("The number of upload retries exceeds the limit. Will remain unchanged.");
        }
        SQLiteDatabase var7 = this.Z();
        Class var8 = this.q.t0.getClass();
        long var9 = System.currentTimeMillis();
        String var10 = String.valueOf(var9, 0L);
        int var11 = var10.length();
        StringBuilder var12 = new StringBuilder((var11 + var11));
        var12.append(" SET retry_count = retry_count + 1, last_upload_timestamp = ");
        var12.append(var9, 0L);
        String var13 = var12.toString();
        int var14 = var13.length();
        String var15 = p0.toString();
        int var16 = var15.length();
        StringBuilder var17 = new StringBuilder((((var14 + var14) + var16) + ((var14 + var14) + var16)));
        var17.append("UPDATE upload_queue");
        var17.append(var13);
        var17.append(" WHERE rowid = ");
        var17.append(p0);
        var17.append(" AND retry_count < 2147483647");
        String var18 = var17.toString();
        var7.execSQL(var18);
        return;
        d3.m(this.q.o0);
        this.q.o0.o0.b(var19, "Error incrementing retry count. error");
        return;
    }

    public final Object v(Cursor p0, int p1) {
        int var1 = p0.getType(p1);
        if (var1 != 0) {
            if (var1 != 1) {
                if (var1 != 2) {
                    if (var1 != 3) {
                        if (var1 != 4) {
                            d3.m(this.q.o0);
                            Integer var2 = Integer.valueOf(var1);
                            this.q.o0.o0.b(var2, "Loaded invalid unknown value type, ignoring it");
                            return null;
                        }
                        d3.m(this.q.o0);
                        this.q.o0.o0.a("Loaded invalid blob type value, ignoring it");
                        return null;
                    }
                    String var3 = p0.getString(p1);
                    return var3;
                }
                double var4 = p0.getDouble(p1);
                Double var5 = Double.valueOf(var4, p1);
                return var5;
            }
            long var6 = p0.getLong(p1);
            Long var7 = Long.valueOf(var6, p1);
            return var7;
        }
        d3.m(this.q.o0);
        this.q.o0.o0.a("Loaded invalid null value from database");
        return null;
    }

    public final long w(String p0) {
        k.d(p0);
        k.d("first_open_count");
        this.i();
        this.j();
        SQLiteDatabase var1 = this.Z();
        var1.beginTransaction();
        StringBuilder var2 = new StringBuilder(48);
        var2.append("select first_open_count from app2 where app_id=?");
        String var3 = var2.toString();
        long var4 = this.F(var3, var3, -1L, r8);
        if (r11 == 0) {
            ContentValues var5 = new ContentValues();
            var5.put("app_id", p0);
            Integer var6 = Integer.valueOf(0);
            var5.put("first_open_count", var6);
            var5.put("previous_install_count", var6);
            long var7 = var1.insertWithOnConflict("app2", null, var5, 5);
            if (5 == 0) {
                d3.m(this.q.o0);
                v1 var8 = w1.m(p0);
                this.q.o0.o0.c("Failed to insert column (got -1). appId", var8, "first_open_count");
            } else {
                ContentValues var11 = new ContentValues();
                var11.put("app_id", p0);
                Long var12 = Long.valueOf((1L + 0L), r13);
                var11.put("first_open_count", var12);
                int var13 = var1.update("app2", var11, "app_id = ?", void);
                if (var13 == 0) {
                    d3.m(this.q.o0);
                    v1 var14 = w1.m(p0);
                    this.q.o0.o0.c("Failed to update column (got 0). appId", var14, "first_open_count");
                } else {
                    var1.setTransactionSuccessful();
                }
            }
        }
        d3.m(this.q.o0);
        v1 var16 = w1.m(p0);
        this.q.o0.o0.d("Error inserting column. appId", var16, "first_open_count", var15);
        var1.endTransaction();
        return 0L;
        var1.endTransaction();
        throw var9;
    }

    public final boolean x(String p0, String p1) {
        long var1 = this.E("select count(1) from raw_events where app_id = ? and name = ?", tmp);
        if (r2 > 0) {
            return true;
        }
        return false;
    }

    public final void y(List p0) {
        k.g(p0);
        this.i();
        this.j();
        StringBuilder var1 = new StringBuilder("rowid in (");
        int var2 = p0.size();
        if (0 < var2) {
            if (0 != 0) {
                var1.append(",");
            }
            Object var3 = p0.get(0);
            long var4 = var3.longValue();
            var1.append(var4, r3);
            continue;
        }
        var1.append(")");
        SQLiteDatabase var5 = this.Z();
        String var6 = var1.toString();
        int var7 = var5.delete("raw_events", var6, null);
        int var8 = p0.size();
        if (var7 != var8) {
            d3.m(this.q.o0);
            Integer var9 = Integer.valueOf(var7);
            int var10 = p0.size();
            Integer var11 = Integer.valueOf(var10);
            this.q.o0.o0.c("Deleted fewer rows from raw events table than expected", var9, var11);
        }
        return;
    }

    public final void z(String p0) {
        SQLiteDatabase var1 = this.Z();
        var1.execSQL("delete from raw_events_metadata where app_id=? and metadata_fingerprint not in (select distinct metadata_fingerprint from raw_events where app_id=?)", var1);
        return;
        d3.m(this.q.o0);
        v1 var3 = w1.m(p0);
        this.q.o0.o0.c("Failed to remove unused event metadata. appId", var3, var2);
        return;
    }
}
