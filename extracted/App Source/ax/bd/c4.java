// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.c4 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.os.Bundle;

public final class c4 implements Runnable {

    public final Bundle X;
    public final String Y;
    public final l9 Z;
    public final e4 q;

    public c4(e4 p0, Bundle p1, String p2, l9 p3) {
        new Object();
        new Object().q = p0;
        new Object().X = p1;
        new Object().Y = p2;
        new Object().Z = p3;
        return;
    }

    public final void run() {
        l var1 = this.q.e.e0();
        boolean var2 = var1.s(0, a1.W0);
        boolean var3 = this.X.isEmpty();
        if (var3 == null || var3 == 0) {
            // jump to target [offset 48]
        }
        if (var2 == null || var2 == 0) {
            // jump to target [offset 46]
        }
        b9.T(this.q.e.Y);
        this.q.e.Y.i();
        this.q.e.Y.j();
        SQLiteDatabase var13 = this.q.e.Y.Z();
        var13.execSQL("delete from default_event_params where app_id=?", var13);
        return;
        d3.m(this.q.e.Y.q.o0);
        this.q.e.Y.q.o0.o0.b(var13, "Error clearing default event params");
        b9.T(this.q.e.Y.q.o0.o0.Y);
        this.q.e.Y.q.o0.o0.Y.i();
        this.q.e.Y.q.o0.o0.Y.j();
        new c0(this.q.e.Y.q.o0.o0.Y.q, "", this.Y, "dep", 0L, r10, 0L, r12, this.X);
        b9.T(this.q.e.Y.q.o0.o0.Y.X.p0);
        k5 var23 = this.q.e.Y.q.o0.o0.Y.X.p0.F(new c0(this.q.e.Y.q.o0.o0.Y.q, "", this.Y, "dep", 0L, r10, 0L, r12, this.X));
        byte[] var24 = var23.e();
        d3.m(this.q.e.Y.q.o0.o0.Y.q.o0);
        Integer var26 = Integer.valueOf("");
        this.q.e.Y.q.o0.o0.Y.q.o0.w0.c("Saving default event parameters, appId, data size", this.Y, var26);
        new ContentValues();
        new ContentValues().put("app_id", this.Y);
        new ContentValues().put("parameters", var24);
        SQLiteDatabase var31 = this.q.e.Y.q.o0.o0.Y.Z();
        long var32 = var31.insertWithOnConflict("default_event_params", var13, new ContentValues(), 5);
        if (var31 != null && var31 != 0) {
            // jump to target [offset 32]
        }
        d3.m(this.q.e.Y.q.o0.o0.Y.q.o0);
        v1 var37 = w1.m(this.Y);
        this.q.e.Y.q.o0.o0.Y.q.o0.o0.b(var37, "Failed to insert default event parameters (got -1). appId");
        d3.m(this.q.e.Y.q.o0.o0.Y.q.o0);
        v1 var40 = w1.m(this.Y);
        this.q.e.Y.q.o0.o0.Y.q.o0.o0.c("Error storing default event parameters. appId", var40, this.q.e.Y.q.o0.o0.Y.q.o0.o0);
        b9.T(this.q.e.Y.q.o0.o0.Y);
        String var43 = String.valueOf(this.Z.M0, "Error storing default event parameters. appId");
        long var44 = this.q.e.Y.q.o0.o0.Y.F("select count(*) from raw_events where app_id=? and timestamp >= ? and name not like '!_%' escape '!' limit 1;", var43, 0L, 0L);
        if ("select count(*) from raw_events where app_id=? and timestamp >= ? and name not like '!_%' escape '!' limit 1;" <= 0) {
            // jump to target [offset 3]
        }
        String var48 = String.valueOf(this.Z.M0, "Error storing default event parameters. appId");
        long var49 = this.q.e.Y.q.o0.o0.Y.F("select count(*) from raw_events where app_id=? and timestamp >= ? and name like '!_%' escape '!' limit 1;", var48, 0L, 0L);
        if ("select count(*) from raw_events where app_id=? and timestamp >= ? and name like '!_%' escape '!' limit 1;" <= 0) {
            // jump to target [offset 32]
        }
        b9.T(this.q.e.Y.q.o0.o0.Y);
        Long var54 = Long.valueOf(this.Z.M0, "Error storing default event parameters. appId");
        this.q.e.Y.q.o0.o0.Y.C(this.Y, var54, var13, this.X);
        d3.m(this.q.e.Y.q.o0.o0.Y.q.o0);
        this.q.e.Y.q.o0.o0.Y.q.o0.o0.b(this.q.e.Y.q.o0.o0.Y, "Error checking backfill conditions");
        return;
    }
}
