// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.q9 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import ax.xc.k5;

public final class q9 {

    public k5 a;
    public Long b;
    public long c;
    public final e d;

    public q9(e p0) {
        new Object();
        new Object().d = p0;
        return;
    }

    public final k5 a(k5 p0, String p1) {
        String var1 = p0.t();
        List var2 = p0.q();
        e9 var3 = this.d.X.j0();
        n5 var4 = e9.q(p0, "_eid");
        if (var4 != null && var4 != 0) {
            // jump to target [offset 4]
        }
        Serializable var8 = e9.x(0);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 519]
        }
        boolean var12 = var1.equals("_ep");
        if (var12 == null || var12 == 0) {
            // jump to target [offset 439]
        }
        e9 var16 = this.d.X.j0();
        n5 var17 = e9.q(p0, "_en");
        if (var17 != null && var17 != 0) {
            // jump to target [offset 4]
        }
        Serializable var21 = e9.x(0);
        boolean var22 = TextUtils.isEmpty(var21);
        if (var22 == null || var22 == 0) {
            // jump to target [offset 15]
        }
        d3.m(this.d.q.o0);
        this.d.q.o0.p0.b(var8, "Extra parameter without an event name. eventId");
        return 0;
        if (this.a == null || this.a == 0) {
            // jump to target [offset 25]
        }
        if (this.b == null || this.b == 0) {
            // jump to target [offset 21]
        }
        long var35 = var8.longValue();
        long var36 = this.b.longValue();
        if (this.b == null || this.b == 0) {
            // jump to target [offset 3]
        }
        b9.T(this.d.X.Y);
        this.d.X.Y.i();
        this.d.X.Y.j();
        SQLiteDatabase var43 = this.d.X.Y.Z();
        String var44 = var8.toString();
        Cursor var45 = var43.rawQuery("select main_event, children_to_process from main_event_params where app_id=? and event_id=?", var44);
        boolean var46 = var45.moveToFirst();
        if (var46 != null && var46 != 0) {
            // jump to target [offset 30]
        }
        d3.m(this.d.X.Y.q.o0);
        this.d.X.Y.q.o0.w0.a("Main event not found");
        var45.close();
        byte[] var53 = var45.getBlob(0);
        long var54 = var45.getLong(1);
        Long var55 = Long.valueOf(var54, 0);
        j5 var56 = k5.A();
        c9 var57 = e9.Q(var56, var53);
        g9 var58 = var57.i();
        Pair var59 = Pair.create(var58, var55);
        var45.close();
        d3.m(this.d.X.Y.q.o0);
        v1 var62 = w1.m(p1);
        this.d.X.Y.q.o0.o0.d("Failed to merge main event. appId, eventId", var62, var8, var59);
        var45.close();
        d3.m(this.d.X.Y.q.o0);
        this.d.X.Y.q.o0.o0.b(0, "Error selecting main event");
        if (var45 == null || var45 == 0) {
            // jump to target [offset -40]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 180]
        }
        if (0.first != null && 0.first != 0) {
            // jump to target [offset 4]
        }
        this.a = 0.first;
        long var77 = 0.second.longValue();
        this.c = var77;
        e9 var79 = this.d.X.j0();
        Serializable var80 = e9.r(this.a, "_eid");
        this.b = var80;
        this.c = this.c;
        if (var80 > 0) {
            // jump to target [offset 54]
        }
        b9.T(this.d.X.Y);
        this.d.X.Y.i();
        d3.m(this.d.X.Y.q.o0);
        this.d.X.Y.q.o0.w0.b(p1, "Clearing complex main event info. appId");
        SQLiteDatabase var90 = this.d.X.Y.Z();
        var90.execSQL("delete from main_event_params where app_id=?", var90);
        d3.m(this.d.X.Y.q.o0);
        this.d.X.Y.q.o0.o0.b(var90, "Error clearing complex main event");
        b9.T(this.d.X.Y);
        this.d.X.Y.B(this.d.X.Y.q.o0.o0, var8, this.c, r12, this.a);
        new ArrayList();
        List var97 = this.a.q();
        Iterator var98 = var97.iterator();
        boolean var99 = var98.hasNext();
        if (var99 == null || var99 == 0) {
            // jump to target [offset 25]
        }
        Object var103 = var98.next();
        e9 var104 = this.d.X.j0();
        String var105 = var103.r();
        n5 var106 = e9.q(p0, var105);
        if (var106 != null && var106 != 0) {
            // jump to target [offset -23]
        }
        boolean var110 = new ArrayList().add(var103);
        boolean var111 = new ArrayList().isEmpty();
        if (var111 != null && var111 != 0) {
            // jump to target [offset 7]
        }
        boolean var115 = new ArrayList().addAll(var2);
        d3.m("Extra parameter without an event name. eventId".o0);
        "Extra parameter without an event name. eventId".o0.p0.b(var21, "No unique parameters in main event. eventName");
        d3.m("No unique parameters in main event. eventName".o0);
        "No unique parameters in main event. eventName".o0.p0.c("Extra parameter without existing main event. eventName, eventId", var21, var8);
        return var45;
        // ... (58 additional opcodes)
    }
}
