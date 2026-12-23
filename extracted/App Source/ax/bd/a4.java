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
        super();
        this.q = p0;
        this.X = p1;
        this.Y = p2;
        return;
    }

    public final void run() {
        this.q.e.A();
        k.g(this.X.q);
        z2 var1 = this.q.e.c();
        var1.i();
        this.q.e.l0();
        b9.T(this.q.e.Y);
        this.q.e.Y.i();
        this.q.e.Y.j();
        SQLiteDatabase var2 = this.q.e.Y.Z();
        String var3 = String.valueOf(this.Y.q, r8);
        Cursor var4 = var2.query("upload_queue", var2, "rowId=?", var3, null, null, null, "1");
        boolean var5 = var4.moveToFirst();
        if (!var5) {
        } else {
            String var6 = var4.getString(1);
            k.g(var6);
            byte[] var7 = var4.getBlob(2);
            String var8 = var4.getString(3);
            String var9 = var4.getString(4);
            int var10 = var4.getInt(5);
            int var11 = var4.getInt(6);
            long var12 = var4.getLong(7);
            long var13 = var4.getLong(8);
            long var14 = var4.getLong(9);
            d9 var15 = this.q.e.Y.L(var6, this.Y.q, r8, var7, var8, var9, var10, var11, var12, this.Y, var13, r17, var14, r19);
            var4.close();
            continue;
            continue;
            d3.m(this.q.e.Y.q.o0);
            Long var24 = Long.valueOf(this.Y.q, r8);
            this.q.e.Y.q.o0.o0.c("Error to querying MeasurementBatch from upload_queue. rowId", var24, var17);
        }
        if (var4 == null) { continue; }
        var4.close();
        continue;
        if (var15 == null) {
            w1 var25 = this.q.e.b();
            Long var26 = Long.valueOf(this.Y.q, r8);
            var25.r0.c("[sgtm] Queued batch doesn't exist. appId, rowId", this.X.q, var26);
        } else {
            if (this.Y.X == 1) {
                boolean var27 = this.q.e.N0.containsKey(var15.c);
                if (var27) {
                    Object var28 = this.q.e.N0.remove(var15.c);
                }
                b9.T(this.q.e.Y);
                Long var29 = Long.valueOf(this.Y.q, r8);
                this.q.e.Y.p(var29);
                w1 var30 = this.q.e.b();
                var30.w0.c("[sgtm] queued batch deleted after successful client upload. appId, rowId", this.X.q, var29);
                if ("[sgtm] queued batch deleted after successful client upload. appId, rowId" <= 0) { break; }
                b9.T(this.q.e.Y);
                this.q.e.Y.i();
                this.q.e.Y.j();
                Long var31 = Long.valueOf(this.Y.Y, var2);
                ContentValues var32 = new ContentValues();
                Integer var33 = Integer.valueOf(1);
                var32.put("upload_type", var33);
                Class var34 = this.q.e.Y.q.t0.getClass();
                long var35 = System.currentTimeMillis();
                Long var36 = Long.valueOf(var35, r8);
                var32.put("creation_timestamp", var36);
                SQLiteDatabase var37 = this.q.e.Y.Z();
                String var38 = String.valueOf(this.Y.Y, var2);
                String var39 = String.valueOf(4);
                int var40 = var37.update("upload_queue", var32, "rowid=? AND app_id=? AND upload_type=?", var39);
                if (var40 != 0) {
                    d3.m(this.q.e.Y.q.o0);
                    this.q.e.Y.q.o0.r0.c("Google Signal pending batch not updated. appId, rowId", this.X.q, var31);
                } else {
                    w1 var42 = this.q.e.b();
                    Long var43 = Long.valueOf(this.Y.Y, var2);
                    var42.w0.c("[sgtm] queued Google Signal batch updated. appId, signalRowId", this.X.q, var43);
                    this.q.e.t(this.X.q);
                }
                d3.m(this.q.e.Y.q.o0);
                Long var44 = Long.valueOf(this.Y.Y, var2);
                this.q.e.Y.q.o0.o0.d("Failed to update google Signal pending batch. appid, rowId", this.X.q, var44, var41);
                throw var41;
            }
            if (this.Y.X == 3) {
                Object var45 = this.q.e.N0.get(var15.c);
                if (var45 == null) {
                    a9 var46 = new a9(this.q.e);
                    Object var47 = this.q.e.N0.put(var15.c, var46);
                } else {
                    var45.b = (var45.b + 1);
                    long var48 = var45.a();
                    var45.c = var48;
                }
                c var49 = this.q.e.g();
                Class var50 = var49.getClass();
                long var51 = System.currentTimeMillis();
                w1 var52 = this.q.e.b();
                Long var53 = Long.valueOf(((var45.c - var51) / 1000L), var45);
                var52.w0.d("[sgtm] Putting sGTM server in backoff mode. appId, destination, nextRetryInSeconds", this.X.q, var15.c, var53);
            }
            b9.T(this.q.e.Y);
            Long var54 = Long.valueOf(this.Y.q, var52.w0);
            this.q.e.Y.u(var54);
            w1 var55 = this.q.e.b();
            var55.w0.c("[sgtm] increased batch retry count after failed client upload. appId, rowId", this.X.q, var54);
        }
        return;
        if (var4 != null) {
            var4.close();
        }
        throw var16;
    }
}
