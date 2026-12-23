// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.f7 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import ax.lp.g;

public final class f7 implements Runnable {

    public final Object X;
    public final byte q;

    public f7(Object p0, byte p1) {
        this.q = p1;
        this.X = p0;
        new Object();
        return;
    }

    public g a() {
        new g();
        new a("SELECT * FROM room_table_modification_log WHERE invalidated = 1;");
        Cursor var3 = this.X.a.k(new a("SELECT * FROM room_table_modification_log WHERE invalidated = 1;"));
        boolean var4 = var3.moveToNext();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 17]
        }
        int var8 = var3.getInt(0);
        Integer var9 = Integer.valueOf(var8);
        boolean var10 = new g().add(var9);
        var3.close();
        g var12 = i.a(new g());
        boolean var13 = var12.q.isEmpty();
        if (var13 != null && var13 != 0) {
            // jump to target [offset 33]
        }
        if (this.X.g == null || this.X.g == 0) {
            // jump to target [offset 18]
        }
        if (this.X.g == null || this.X.g == 0) {
            // jump to target [offset 6]
        }
        int var23 = this.X.g.z();
        return var12;
        g.l("Required value was null.");
        return 0;
        d.u("Required value was null.");
        return 0;
        return var12;
        throw this.X.g;
        c.f(var12, this.X.g);
        throw 0;
    }

    public final void run() {
        ReentrantReadWriteLock$ReadLock var1 = this.X.a.h.readLock();
        Class var2 = var1.getClass();
        var1.lock();
        boolean var4 = this.X.a();
        if (var4 != null && var4 != 0) {
            // jump to target [offset 7]
        }
        var1.unlock();
        boolean var9 = this.X.e.compareAndSet(1, 0);
        if (var9 != null && var9 != 0) {
            // jump to target [offset 3]
        }
        c var13 = this.X.a.g();
        b var14 = var13.S();
        boolean var15 = var14.s0();
        if (var15 == null || var15 == 0) {
            // jump to target [offset 3]
        }
        c var19 = this.X.a.g();
        b var20 = var19.S();
        var20.N();
        g var22 = this.a();
        var20.M();
        var20.Y();
        var1.unlock();
        var20.Y();
        throw var22;
        int var28 = Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", var20);
        int var29 = Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", var20);
        boolean var30 = t.q.isEmpty();
        if (var30 != null && var30 != 0) {
            // jump to target [offset 49]
        }
        Iterator var34 = this.X.i.iterator();
        boolean var35 = var34.hasNext();
        if (var35 != null && var35 != 0) {
            // jump to target [offset 6]
        }
        Object var39 = m.a.next();
        Object var40 = var39.getValue();
        Class var41 = var40.getClass();
        Class var42 = t.q.getClass();
        throw 0;
        throw var40;
        return;
        var40.unlock();
        throw 0;
        d3.j(this.X.a.D0);
        Object var49 = a1.D.a(0);
        long var50 = var49.longValue();
        this.X.a.D0.m(var50, a1.D);
        return;
        new ComponentName(this.X.Y.q.q, "com.google.android.gms.measurement.AppMeasurementService");
        this.X.Y.t(new ComponentName(this.X.Y.q.q, "com.google.android.gms.measurement.AppMeasurementService"));
        return;
    }
}
