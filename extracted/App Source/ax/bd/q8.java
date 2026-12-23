// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.q8 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

public final class q8 implements Runnable {

    public final b9 q;

    public q8(b9 p0, c9 p1) {
        new Object();
        new Object().q = p0;
        return;
    }

    public final void run() {
        z2 var1 = this.q.c();
        var1.i();
        new n2(this.q);
        this.q.t0 = new n2(this.q);
        new v(this.q);
        new v(this.q).k();
        this.q.Y = new v(this.q);
        l var8 = this.q.e0();
        k.g(this.q.q);
        var8.Z = this.q.q;
        new m7(this.q);
        new m7(this.q).k();
        this.q.r0 = new m7(this.q);
        new n8(this.q);
        new n8(this.q).k();
        this.q.o0 = new n8(this.q);
        new n8(this.q);
        new n8(this.q).k();
        this.q.q0 = new n8(this.q);
        new f8(this.q);
        new f8(this.q).k();
        this.q.n0 = new f8(this.q);
        new e2(this.q);
        this.q.Z = new e2(this.q);
        if (this.q.A0 == this.q.B0) {
            // jump to target [offset 25]
        }
        w1 var28 = this.q.b();
        Integer var29 = Integer.valueOf(this.q.A0);
        Integer var30 = Integer.valueOf(this.q.B0);
        var28.o0.c("Not all upload components initialized", var29, var30);
        this.q.v0.set(1);
        w1 var33 = this.q.b();
        var33.w0.a("UploadController is now fully initialized");
        z2 var35 = this.q.c();
        var35.i();
        b9.T(this.q.Y);
        this.q.Y.s();
        b9.T(this.q.Y);
        this.q.Y.i();
        this.q.Y.j();
        boolean var42 = this.q.Y.T();
        if (var42 == null || var42 == 0) {
            // jump to target [offset 79]
        }
        Object var46 = a1.w0.a(0);
        long var47 = var46.longValue();
        if (r8 != null && r8 != 0) {
            // jump to target [offset 3]
        }
        SQLiteDatabase var51 = this.q.Y.Z();
        Class var52 = this.q.Y.q.t0.getClass();
        long var53 = System.currentTimeMillis();
        String var54 = String.valueOf(var53, r8);
        Object var55 = a1.w0.a(0);
        String var56 = String.valueOf(var55);
        int var57 = var51.delete("trigger_uris", "abs(timestamp_millis - ?) > cast(? as integer)", var56);
        if (var57 <= 0) {
            // jump to target [offset 18]
        }
        d3.m(this.q.Y.q.o0);
        Integer var62 = Integer.valueOf(var57);
        this.q.Y.q.o0.w0.b(var62, "Deleted stale trigger uris. rowsDeleted");
        long var64 = this.q.r0.q0.a();
        if ("Deleted stale trigger uris. rowsDeleted" != null && "Deleted stale trigger uris. rowsDeleted" != 0) {
            // jump to target [offset 20]
        }
        c var68 = this.q.g();
        Class var69 = var68.getClass();
        long var70 = System.currentTimeMillis();
        this.q.r0.q0.b(var70, 0L);
        this.q.L();
        return;
    }
}
