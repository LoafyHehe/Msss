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
        new HashSet();
        this.n0 = new HashSet();
        new a();
        this.o0 = new a();
        this.p0 = p3;
        this.q0 = p4;
        Iterator var11 = p1.iterator();
        boolean var12 = var11.hasNext();
        if (var12 == null || var12 == 0) {
            // jump to target [offset 22]
        }
        Object var16 = var11.next();
        String var17 = var16.t();
        boolean var18 = "_s".equals(var17);
        if (var18 == null || var18 == 0) {
            // jump to target [offset -23]
        }
        jc.a();
        boolean var23 = this.q.Z.s(this.Z, a1.G0);
        jc.a();
        boolean var25 = this.q.Z.s(this.Z, a1.F0);
        if (0 == null || 0 == 0) {
            // jump to target [offset 65]
        }
        v var29 = this.X.g0();
        var29.j();
        var29.i();
        k.d(this.Z);
        new ContentValues();
        Integer var34 = Integer.valueOf(0);
        new ContentValues().put("current_session_count", var34);
        SQLiteDatabase var36 = var29.Z();
        int var37 = var36.update("events", new ContentValues(), "app_id = ?", var36);
        w1 var38 = var29.q.b();
        v1 var39 = w1.m(this.Z);
        var38.o0.c("Error resetting session-scoped event counts. appId", var39, new ContentValues());
        if (var25 == null || var25 == 0) {
            // jump to target [offset 222]
        }
        if (var23 == null || var23 == 0) {
            // jump to target [offset 220]
        }
        v var47 = this.X.g0();
        k.d(this.Z);
        new a();
        SQLiteDatabase var50 = var47.Z();
        Cursor var51 = var50.query("event_filters", var50, "app_id=?", var50, 0, 0, 0);
        boolean var52 = var51.moveToFirst();
        if (var52 == null || var52 == 0) {
            // jump to target [offset 112]
        }
        byte[] var56 = var51.getBlob(1);
        b3 var57 = c3.C();
        c9 var58 = e9.Q(var57, var56);
        g9 var59 = var58.i();
        boolean var60 = var59.w();
        if (var60 != null && var60 != 0) {
            // jump to target [offset 5]
        }
        int var64 = var51.getInt(0);
        Integer var65 = Integer.valueOf(var64);
        Object var66 = new a().get(var65);
        if (var66 != null && var66 != 0) {
            // jump to target [offset 17]
        }
        new ArrayList();
        Object var71 = new a().put(var65, new ArrayList());
        boolean var72 = var66.add(var59);
        w1 var73 = var47.q.b();
        v1 var74 = w1.m(this.Z);
        var73.o0.c("Failed to merge filter. appId", var74, var59);
        boolean var76 = var66.moveToNext();
        if (var76 != null && var76 != 0) {
            // jump to target [offset 7]
        }
        var66.close();
        var66.close();
        w1 var82 = var76.b();
        v1 var83 = w1.m(this.Z);
        var82.o0.c("Database error querying filters. appId", var83, var76);
        if (0 == null || 0 == 0) {
            // jump to target [offset -36]
        }
        0.close();
        if (0 == null || 0 == 0) {
            // jump to target [offset 5]
        }
        0.close();
        throw Collections.EMPTY_MAP;
        v var94 = this.X.g0();
        var94.j();
        var94.i();
        k.d(this.Z);
        SQLiteDatabase var98 = var94.Z();
        Cursor var99 = var98.query("audience_filter_values", var98, "app_id=?", var98, 0, 0, 0);
        boolean var100 = var99.moveToFirst();
        if (var100 != null && var100 != 0) {
            // jump to target [offset 28]
        }
        var99.close();
        new a();
        int var106 = var99.getInt(0);
        byte[] var107 = var99.getBlob(1);
        y5 var108 = z5.y();
        c9 var109 = e9.Q(var108, var107);
        g9 var110 = var109.i();
        Integer var111 = Integer.valueOf(var106);
        Object var112 = new a().put(var111, var110);
        w1 var113 = var94.q.b();
        v1 var114 = w1.m(this.Z);
        Integer var115 = Integer.valueOf(var106);
        var113.o0.d("Failed to merge filter results. appId, audienceId, error", var114, var115, var110);
        boolean var117 = var99.moveToNext();
        if (var117 != null && var117 != 0) {
            // jump to target [offset 6]
        }
        // ... (1116 additional opcodes)
    }

    public final p9 n(Integer p0) {
        boolean var1 = this.o0.containsKey(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 11]
        }
        Object var5 = this.o0.get(p0);
        return var5;
        new p9(this, this.Z);
        Object var8 = this.o0.put(var5, new p9(this, this.Z));
        return new p9(this, this.Z);
    }
}
