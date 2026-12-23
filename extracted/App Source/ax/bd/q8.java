// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.q8 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

public final class q8 implements Runnable {

    public final b9 q;

    public q8(b9 p0, c9 p1) {
        super();
        this.q = p0;
        return;
    }

    public final void run() {
        z2 var1 = this.q.c();
        var1.i();
        n2 var2 = new n2(this.q);
        this.q.t0 = var2;
        v var3 = new v(this.q);
        var3.k();
        this.q.Y = var3;
        l var4 = this.q.e0();
        k.g(this.q.q);
        var4.Z = this.q.q;
        m7 var5 = new m7(this.q);
        var5.k();
        this.q.r0 = var5;
        n8 var6 = new n8(this.q);
        var6.k();
        this.q.o0 = var6;
        n8 var7 = new n8(this.q);
        var7.k();
        this.q.q0 = var7;
        f8 var8 = new f8(this.q);
        var8.k();
        this.q.n0 = var8;
        e2 var9 = new e2(this.q);
        this.q.Z = var9;
        if (this.q.A0 != this.q.B0) {
            w1 var10 = this.q.b();
            Integer var11 = Integer.valueOf(this.q.A0);
            Integer var12 = Integer.valueOf(this.q.B0);
            var10.o0.c("Not all upload components initialized", var11, var12);
        }
        this.q.v0.set(true);
        w1 var13 = this.q.b();
        var13.w0.a("UploadController is now fully initialized");
        z2 var14 = this.q.c();
        var14.i();
        b9.T(this.q.Y);
        this.q.Y.s();
        b9.T(this.q.Y);
        this.q.Y.i();
        this.q.Y.j();
        boolean var15 = this.q.Y.T();
        if (var15) {
            Object var16 = a1.w0.a(null);
            long var17 = var16.longValue();
            if (r8 == 0) {
            } else {
                SQLiteDatabase var18 = this.q.Y.Z();
                Class var19 = this.q.Y.q.t0.getClass();
                long var20 = System.currentTimeMillis();
                String var21 = String.valueOf(var20, r8);
                Object var22 = a1.w0.a(null);
                String var23 = String.valueOf(var22);
                int var24 = var18.delete("trigger_uris", "abs(timestamp_millis - ?) > cast(? as integer)", var23);
                if (var24 > 0) {
                    d3.m(this.q.Y.q.o0);
                    Integer var25 = Integer.valueOf(var24);
                    this.q.Y.q.o0.w0.b(var25, "Deleted stale trigger uris. rowsDeleted");
                }
            }
        }
        long var26 = this.q.r0.q0.a();
        if ("Deleted stale trigger uris. rowsDeleted" == null) {
            c var27 = this.q.g();
            Class var28 = var27.getClass();
            long var29 = System.currentTimeMillis();
            this.q.r0.q0.b(var29, 0L);
        }
        this.q.L();
        return;
    }
}
