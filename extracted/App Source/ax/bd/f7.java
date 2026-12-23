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
        super();
        return;
    }

    public g a() {
        g var1 = new g();
        a var2 = new a("SELECT * FROM room_table_modification_log WHERE invalidated = 1;");
        Cursor var3 = this.X.a.k(var2);
        boolean var4 = var3.moveToNext();
        if (var4) {
            int var5 = var3.getInt(0);
            Integer var6 = Integer.valueOf(var5);
            boolean var7 = var1.add(var6);
            continue;
        } else {
            var3.close();
            g var9 = i.a(var1);
            boolean var10 = var9.q.isEmpty();
            if (!var10) {
                if (this.X.g != null) {
                    if (this.X.g != null) {
                        int var11 = this.X.g.z();
                        return var9;
                    }
                    g.l("Required value was null.");
                    return null;
                }
                d.u("Required value was null.");
                return null;
            }
            return var9;
        }
        throw var8;
        c.f(var3, var8);
        throw var12;
    }

    public final void run() {
        switch (this.q) { /* cases omitted */ }
        ReentrantReadWriteLock$ReadLock var1 = this.X.a.h.readLock();
        Class var2 = var1.getClass();
        var1.lock();
        boolean var3 = this.X.a();
        if (!var3) {
            var1.unlock();
        } else {
            boolean var4 = this.X.e.compareAndSet(true, false);
            if (!var4) {
                continue;
            }
            c var5 = this.X.a.g();
            b var6 = var5.S();
            boolean var7 = var6.s0();
            if (var7) {
                continue;
            }
            c var8 = this.X.a.g();
            b var9 = var8.S();
            var9.N();
            g var10 = this.a();
            var9.M();
            var9.Y();
            var1.unlock();
            var13.Y();
            throw var14;
            int var15 = Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", var12);
            continue;
            int var16 = Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", var13);
            continue;
            boolean var17 = var10.isEmpty();
            if (!var17) {
                Iterator var18 = this.X.i.iterator();
                boolean var19 = var18.hasNext();
                if (!var19) {
                } else {
                    Object var20 = var18.next();
                    Object var21 = var20.getValue();
                    Class var22 = var21.getClass();
                    Class var23 = var10.getClass();
                    throw 0;
                    throw var24;
                }
            }
        }
        return;
        var1.unlock();
        throw var11;
        d3.j(this.X.a.D0);
        Object var25 = a1.D.a(var11);
        long var26 = var25.longValue();
        this.X.a.D0.m(var26, a1.D);
        return;
        ComponentName var27 = new ComponentName(this.X.Y.q.q, "com.google.android.gms.measurement.AppMeasurementService");
        this.X.Y.t(var27);
        return;
    }
}
