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
        super();
        this.q = p0;
        this.X = p1;
        this.Y = p2;
        this.Z = p3;
        return;
    }

    public final void run() {
        l var1 = this.q.e.e0();
        boolean var2 = var1.s(null, a1.W0);
        boolean var3 = this.X.isEmpty();
        if (var3) {
            if (var2) {
                b9.T(this.q.e.Y);
                this.q.e.Y.i();
                this.q.e.Y.j();
                SQLiteDatabase var4 = this.q.e.Y.Z();
                var4.execSQL("delete from default_event_params where app_id=?", var4);
                return;
                d3.m(this.q.e.Y.q.o0);
                this.q.e.Y.q.o0.o0.b(var5, "Error clearing default event params");
            } else {
                b9.T(this.q.e.Y);
                this.q.e.Y.i();
                this.q.e.Y.j();
                c0 var6 = new c0(this.q.e.Y.q, "", this.Y, "dep", 0L, r10, 0L, r12, this.X);
                b9.T(this.q.e.Y.X.p0);
                k5 var7 = this.q.e.Y.X.p0.F(var6);
                byte[] var8 = var7.e();
                d3.m(this.q.e.Y.q.o0);
                Integer var9 = Integer.valueOf(var8.length);
                this.q.e.Y.q.o0.w0.c("Saving default event parameters, appId, data size", this.Y, var9);
                ContentValues var10 = new ContentValues();
                var10.put("app_id", this.Y);
                var10.put("parameters", var8);
                SQLiteDatabase var11 = this.q.e.Y.Z();
                long var12 = var11.insertWithOnConflict("default_event_params", null, var10, 5);
                if (var11 == null) {
                    d3.m(this.q.e.Y.q.o0);
                    v1 var13 = w1.m(this.Y);
                    this.q.e.Y.q.o0.o0.b(var13, "Failed to insert default event parameters (got -1). appId");
                    d3.m(this.q.e.Y.q.o0);
                    v1 var15 = w1.m(this.Y);
                    this.q.e.Y.q.o0.o0.c("Error storing default event parameters. appId", var15, var14);
                }
                b9.T(this.q.e.Y);
                String var16 = String.valueOf(this.Z.M0, var10);
                long var17 = this.q.e.Y.F("select count(*) from raw_events where app_id=? and timestamp >= ? and name not like '!_%' escape '!' limit 1;", var16, 0L, 0L);
                if ("select count(*) from raw_events where app_id=? and timestamp >= ? and name not like '!_%' escape '!' limit 1;" > 0) {
                } else {
                    String var18 = String.valueOf(this.Z.M0, var10);
                    long var19 = this.q.e.Y.F("select count(*) from raw_events where app_id=? and timestamp >= ? and name like '!_%' escape '!' limit 1;", var18, 0L, 0L);
                    if ("select count(*) from raw_events where app_id=? and timestamp >= ? and name like '!_%' escape '!' limit 1;" > 0) {
                        b9.T(this.q.e.Y);
                        Long var20 = Long.valueOf(this.Z.M0, var10);
                        this.q.e.Y.C(this.Y, var20, null, this.X);
                        d3.m(this.q.e.Y.q.o0);
                        this.q.e.Y.q.o0.o0.b(var21, "Error checking backfill conditions");
                    }
                }
            }
        }
        return;
    }
}
