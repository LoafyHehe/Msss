// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.a4 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

public final class a4 implements Runnable {

    public final l9 X;
    public final f Y;
    public final e4 q;

    public a4(e4 p0, l9 p1, f p2) {
        new Object();
        new Object().q = p0;
        new Object().X = p1;
        new Object().Y = p2;
        return;
    }

    public final void run() {
        this.q.e.A();
        k.g(this.X.q);
        z2 var3 = this.q.e.c();
        var3.i();
        this.q.e.l0();
        b9.T(this.q.e.Y);
        this.q.e.Y.i();
        this.q.e.Y.j();
        SQLiteDatabase var9 = this.q.e.Y.Z();
        String var10 = String.valueOf(this.Y.q, r8);
        Cursor var11 = var9.query("upload_queue", var9, "rowId=?", var10, 0, 0, 0, "1");
        boolean var12 = var11.moveToFirst();
        if (var12 != null && var12 != 0) {
            // jump to target [offset 12]
        }
        String var16 = var11.getString(1);
        k.g(var16);
        byte[] var18 = var11.getBlob(2);
        String var19 = var11.getString(3);
        String var20 = var11.getString(4);
        int var21 = var11.getInt(5);
        int var22 = var11.getInt(6);
        long var23 = var11.getLong(7);
        long var24 = var11.getLong(8);
        long var25 = var11.getLong(9);
        d9 var26 = this.q.e.Y.L(var16, this.Y.q, r8, var18, var19, var20, var21, var22, var23, this.Y, var24, r17, var25, r19);
        var11.close();
        d3.m(this.q.e.Y.q.o0);
        Long var29 = Long.valueOf(this.Y.q, r8);
        this.q.e.Y.q.o0.o0.c("Error to querying MeasurementBatch from upload_queue. rowId", var29, var26);
        if (var23 == null || var23 == 0) {
            // jump to target [offset -83]
        }
        var23.close();
        if (var26 != null && var26 != 0) {
            // jump to target [offset 19]
        }
        w1 var38 = 1.b();
        Long var39 = Long.valueOf(this.Y.q, r8);
        var38.r0.c("[sgtm] Queued batch doesn't exist. appId, rowId", this.X.q, var39);
        if (var39.X != "[sgtm] Queued batch doesn't exist. appId, rowId") {
            // jump to target [offset 173]
        }
        boolean var44 = this.q.e.N0.containsKey(var38.r0.c);
        if (var44 == null || var44 == 0) {
            // jump to target [offset 5]
        }
        Object var48 = this.q.e.N0.remove(var38.r0.c);
        b9.T(1.Y);
        Long var50 = Long.valueOf(this.Y.q, r8);
        1.Y.p(var50);
        w1 var52 = 1.b();
        var52.w0.c("[sgtm] queued batch deleted after successful client upload. appId, rowId", this.X.q, var50);
        if ("[sgtm] queued batch deleted after successful client upload. appId, rowId" <= 0) {
            // jump to target [offset 223]
        }
        b9.T(1.Y);
        1.Y.i();
        1.Y.j();
        Long var60 = Long.valueOf(var18, var9);
        new ContentValues();
        Integer var62 = Integer.valueOf("[sgtm] Queued batch doesn't exist. appId, rowId");
        new ContentValues().put("upload_type", var62);
        Class var64 = 1.Y.q.t0.getClass();
        long var65 = System.currentTimeMillis();
        Long var66 = Long.valueOf(var65, r8);
        new ContentValues().put("creation_timestamp", var66);
        SQLiteDatabase var68 = 1.Y.Z();
        String var69 = String.valueOf(var18, var9);
        String var70 = String.valueOf(4);
        int var71 = var68.update("upload_queue", new ContentValues(), "rowid=? AND app_id=? AND upload_type=?", var70);
        if (var71 == null || var71 == 0) {
            // jump to target [offset 15]
        }
        d3.m(1.Y.q.o0);
        1.Y.q.o0.r0.c("Google Signal pending batch not updated. appId, rowId", this.X.q, var60);
        w1 var77 = 1.b();
        Long var78 = Long.valueOf(var18, var9);
        var77.w0.c("[sgtm] queued Google Signal batch updated. appId, signalRowId", this.X.q, var78);
        1.t(this.X.q);
        d3.m(var78);
        Long var82 = Long.valueOf(var18, var9);
        var78.o0.d("Failed to update google Signal pending batch. appid, rowId", this.X.q, var82, var77.w0);
        throw var77.w0;
        if (new ContentValues() != 3) {
            // jump to target [offset 62]
        }
        Object var88 = "Failed to update google Signal pending batch. appid, rowId".get(var77.w0);
        if (var88 != null && var88 != 0) {
            // jump to target [offset 11]
        }
        new a9(1);
        Object var93 = "Failed to update google Signal pending batch. appid, rowId".put(var77.w0, new a9(1));
        new a9(1).b = new a9(1).b;
        long var95 = new a9(1).a();
        new a9(1).c = var95;
        c var97 = 1.g();
        Class var98 = var97.getClass();
        long var99 = System.currentTimeMillis();
        w1 var100 = 1.b();
        Long var101 = Long.valueOf(new a9(1).c, new a9(1));
        var100.w0.d("[sgtm] Putting sGTM server in backoff mode. appId, destination, nextRetryInSeconds", this.X.q, var77.w0, var101);
        b9.T(1.Y);
        Long var104 = Long.valueOf(var78.o0.q, var100.w0);
        1.Y.u(var104);
        w1 var106 = 1.b();
        var106.w0.c("[sgtm] increased batch retry count after failed client upload. appId, rowId", this.X.q, var104);
        return;
        if (var23 == null || var23 == 0) {
            // jump to target [offset 5]
        }
        var23.close();
        throw var106.w0;
    }
}
