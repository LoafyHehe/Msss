// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.e (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import ax.a0.a;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public final class e extends n8 {

    public String Z;
    public HashSet n0;
    public a o0;
    public Long p0;
    public Long q0;

    public final void l() {
        return;
    }

    public final ArrayList m(String p0, List p1, List p2, Long p3, Long p4, boolean p5) {
        k.d(p0);
        k.g(p1);
        k.g(p2);
        this.Z = p0;
        HashSet var1 = new HashSet();
        this.n0 = var1;
        a var2 = new a();
        this.o0 = var2;
        this.p0 = p3;
        this.q0 = p4;
        Iterator var3 = p1.iterator();
        boolean var4 = var3.hasNext();
        if (var4) {
            Object var5 = var3.next();
            String var6 = var5.t();
            boolean var7 = "_s".equals(var6);
            if (!var7) { continue; }
        } else {
        }
        jc.a();
        boolean var8 = this.q.Z.s(this.Z, a1.G0);
        jc.a();
        boolean var9 = this.q.Z.s(this.Z, a1.F0);
        if (0 != 0) {
            v var10 = this.X.g0();
            var10.j();
            var10.i();
            k.d(this.Z);
            ContentValues var11 = new ContentValues();
            Integer var12 = Integer.valueOf(0);
            var11.put("current_session_count", var12);
            SQLiteDatabase var13 = var10.Z();
            int var14 = var13.update("events", var11, "app_id = ?", var13);
            w1 var16 = var10.q.b();
            v1 var17 = w1.m(this.Z);
            var16.o0.c("Error resetting session-scoped event counts. appId", var17, var15);
        }
        if (var9) {
            if (var8) {
                v var18 = this.X.g0();
                k.d(this.Z);
                a var19 = new a();
                SQLiteDatabase var20 = var18.Z();
                Cursor var21 = var20.query("event_filters", var20, "app_id=?", var20, null, null, null);
                boolean var22 = var21.moveToFirst();
                if (var22) {
                    byte[] var23 = var21.getBlob(1);
                    b3 var24 = c3.C();
                    c9 var25 = e9.Q(var24, var23);
                    g9 var26 = var25.i();
                    boolean var27 = var26.w();
                    if (!var27) {
                    } else {
                        int var28 = var21.getInt(0);
                        Integer var29 = Integer.valueOf(var28);
                        Object var30 = var19.get(var29);
                        if (var30 == null) {
                            ArrayList var31 = new ArrayList();
                            Object var32 = var19.put(var29, var31);
                        } else {
                            boolean var35 = var30.add(var26);
                            w1 var39 = var18.q.b();
                            v1 var40 = w1.m(this.Z);
                            var39.o0.c("Failed to merge filter. appId", var40, var38);
                            boolean var41 = var21.moveToNext();
                            if (!var41) {
                                var21.close();
                            } else {
                                continue;
                                var21.close();
                                continue;
                                w1 var45 = var18.q.b();
                                v1 var46 = w1.m(this.Z);
                                var45.o0.c("Database error querying filters. appId", var46, var44);
                                if (0 == 0) { continue; }
                                0.close();
                                continue;
                                if (var21 == null) { break; }
                                var21.close();
                                throw var33;
                                continue;
                            }
                        }
                    }
                }
            }
        }
        v var48 = this.X.g0();
        var48.j();
        var48.i();
        k.d(this.Z);
        SQLiteDatabase var49 = var48.Z();
        Cursor var50 = var49.query("audience_filter_values", var49, "app_id=?", var49, null, null, null);
        boolean var51 = var50.moveToFirst();
        if (!var51) {
            var50.close();
        } else {
            a var54 = new a();
            int var55 = var50.getInt(0);
            byte[] var56 = var50.getBlob(1);
            y5 var57 = z5.y();
            c9 var58 = e9.Q(var57, var56);
            g9 var59 = var58.i();
            Integer var60 = Integer.valueOf(var55);
            Object var61 = var54.put(var60, var59);
            continue;
            w1 var64 = var48.q.b();
            v1 var65 = w1.m(this.Z);
            Integer var66 = Integer.valueOf(var55);
            var64.o0.d("Failed to merge filter results. appId, audienceId, error", var65, var66, var63);
            boolean var67 = var50.moveToNext();
            if (!var67) {
                var50.close();
            } else {
                continue;
                continue;
                continue;
                w1 var73 = var60.b();
                v1 var74 = w1.m(this.Z);
                var73.o0.c("Database error querying filter results. appId", var74, var72);
                if (0 != 0) {
                    0.close();
                }
            }
        }
        boolean var75 = Collections.EMPTY_MAP.isEmpty();
        if (var75) {
        } else {
            Set var76 = Collections.EMPTY_MAP.keySet();
            HashSet var77 = new HashSet(var76);
            if (0 != 0) {
                v var78 = this.X.g0();
                var78.j();
                var78.i();
                k.d(this.Z);
                a var79 = new a();
                SQLiteDatabase var80 = var78.Z();
                Cursor var81 = var80.rawQuery("select audience_id, filter_id from event_filters where app_id = ? and session_scoped = 1 UNION select audience_id, filter_id from property_filters where app_id = ? and session_scop", var80);
                boolean var82 = var81.moveToFirst();
                if (var82) {
                    int var83 = var81.getInt(0);
                    Integer var84 = Integer.valueOf(var83);
                    Object var85 = var79.get(var84);
                    if (var85 == null) {
                        ArrayList var86 = new ArrayList();
                        Object var87 = var79.put(var84, var86);
                    }
                    int var90 = var81.getInt(1);
                    Integer var91 = Integer.valueOf(var90);
                    boolean var92 = var86.add(var91);
                    boolean var93 = var81.moveToNext();
                    if (var93) { continue; }
                    var81.close();
                } else {
                    continue;
                    w1 var97 = var78.q.b();
                    v1 var98 = w1.m(this.Z);
                    var97.o0.c("Database error querying scoped filters. appId", var98, var95);
                    if (0 != 0) {
                        continue;
                    }
                }
                k.d(this.Z);
                a var99 = new a();
                boolean var100 = Collections.EMPTY_MAP.isEmpty();
                if (var100) {
                } else {
                    Set var101 = Collections.EMPTY_MAP.keySet();
                    Iterator var102 = var101.iterator();
                    boolean var103 = var102.hasNext();
                    if (!var103) { continue; }
                    Object var104 = var102.next();
                    Class var105 = var104.getClass();
                    Object var106 = Collections.EMPTY_MAP.get(var104);
                    Object var107 = var79.get(var104);
                    if (var107 != null) {
                        boolean var108 = var107.isEmpty();
                        if (!var108) { break; }
                    }
                    e9 var109 = this.X.j0();
                    List var110 = var106.s();
                    List var111 = var109.M(var110, var107);
                    boolean var112 = var111.isEmpty();
                    if (!var112) {
                        c9 var113 = var106.k();
                        var113.m();
                        var113.g();
                        var113.X.C(var111);
                        e9 var114 = this.X.j0();
                        List var115 = var106.q();
                        List var116 = var114.M(var115, var107);
                        var113.l();
                        var113.g();
                        var113.X.A(var116);
                        ArrayList var117 = new ArrayList();
                        m9 var118 = var106.u();
                        Iterator var119 = var118.iterator();
                        boolean var120 = var119.hasNext();
                        if (var120) {
                            Object var121 = var119.next();
                            int var122 = var121.r();
                            Integer var123 = Integer.valueOf(var122);
                            boolean var124 = var107.contains(var123);
                            if (!var124) {
                                boolean var125 = var117.add(var121);
                            }
                            continue;
                        }
                        var113.n();
                        var113.g();
                        var113.X.E(var117);
                        ArrayList var126 = new ArrayList();
                        List var127 = var106.w();
                        Iterator var128 = var127.iterator();
                        boolean var129 = var128.hasNext();
                        if (var129) {
                            Object var130 = var128.next();
                            int var131 = var130.r();
                            Integer var132 = Integer.valueOf(var131);
                            boolean var133 = var107.contains(var132);
                        }
                    }
                }
            }
        }
        // ... (876 additional opcodes)
    }

    public final p9 n(Integer p0) {
        boolean var1 = this.o0.containsKey(p0);
        if (var1) {
            Object var2 = this.o0.get(p0);
            return var2;
        }
        p9 var3 = new p9(this, this.Z);
        Object var4 = this.o0.put(p0, var3);
        return var3;
    }
}
