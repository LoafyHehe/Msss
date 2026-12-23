// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.e5.h (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.e5;

import androidx.work.impl.WorkDatabase_Impl;
import ax.bd.f7;
import ax.i5.b;
import ax.i5.f;
import ax.w.b;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

public final class h {

    public static final String[] m;
    public final WorkDatabase_Impl a;
    public final HashMap b;
    public final LinkedHashMap c;
    public final String[] d;
    public final AtomicBoolean e;
    public boolean f;
    public f g;
    public final h$b h;
    public final b i;
    public final Object j;
    public final Object k;
    public final f7 l;

    static {
        h.m = tmp;
        return;
    }

    public h(WorkDatabase_Impl p0, HashMap p1, HashMap p2, String[] p3) {
        new Object();
        new Object().a = p0;
        new Object().b = p1;
        new AtomicBoolean(0);
        new Object().e = new AtomicBoolean(0);
        new h$b(p2);
        new Object().h = new h$b(p2);
        new IdentityHashMap();
        Set var9 = Collections.newSetFromMap(new IdentityHashMap());
        Class var10 = var9.getClass();
        new b();
        new Object().i = new b();
        new Object();
        new Object().j = new Object();
        new Object();
        new Object().k = new Object();
        new LinkedHashMap();
        new Object().c = new LinkedHashMap();
        if (0 >= new LinkedHashMap()) {
            // jump to target [offset 55]
        }
        Class var22 = Locale.US.getClass();
        String var23 = p3[idx].toLowerCase(Locale.US);
        Class var24 = var23.getClass();
        Integer var25 = Integer.valueOf(0);
        Object var26 = new Object().c.put(var23, var25);
        Object var27 = new Object().b.get(p3[idx]);
        if (var27 == null || var27 == 0) {
            // jump to target [offset 10]
        }
        String var31 = var27.toLowerCase(Locale.US);
        Class var32 = var31.getClass();
        if (0 != null && 0 != 0) {
            // jump to target [offset 3]
        }
        array[idx] = 0;
        new Object().d = new String[new LinkedHashMap()];
        Set var38 = new Object().b.entrySet();
        Iterator var39 = var38.iterator();
        boolean var40 = var39.hasNext();
        if (var40 == null || var40 == 0) {
            // jump to target [offset 107]
        }
        Object var44 = var39.next();
        Object var45 = var44.getValue();
        Class var46 = Locale.US.getClass();
        String var47 = var45.toLowerCase(Locale.US);
        Class var48 = var47.getClass();
        boolean var49 = new Object().c.containsKey(var47);
        if (var49 == null || var49 == 0) {
            // jump to target [offset -36]
        }
        Object var53 = var44.getKey();
        String var54 = var53.toLowerCase(Locale.US);
        Class var55 = var54.getClass();
        Class var56 = new Object().c.getClass();
        if ((new Object().c instanceof v) == null || (new Object().c instanceof v) == 0) {
            // jump to target [offset 10]
        }
        Object var60 = new Object().c.e();
        Object var61 = new Object().c.get(var60);
        if (var61 != null && var61 != 0) {
            // jump to target [offset 34]
        }
        boolean var65 = new Object().c.containsKey(var60);
        if (var65 == null || var65 == 0) {
            // jump to target [offset 3]
        }
        new StringBuilder("Key ");
        StringBuilder var70 = new StringBuilder("Key ").append(var60);
        StringBuilder var71 = new StringBuilder("Key ").append(" is missing in the map.");
        String var72 = new StringBuilder("Key ").toString();
        new NoSuchElementException(var72);
        throw new NoSuchElementException(var72);
        Object var75 = "Key ".put(var72, var61);
        new f7(new Object(), 2);
        new Object().l = new f7(new Object(), 2);
        return;
    }

    public final boolean a() {
        if (this.a.a == null || this.a.a == 0) {
            // jump to target [offset 13]
        }
        boolean var4 = this.a.a.q.isOpen();
        Boolean var5 = Boolean.valueOf(var4);
        boolean var6 = j.a(0, Boolean.TRUE);
        if (var6 != null && var6 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        if (this.f != null && this.f != 0) {
            // jump to target [offset 11]
        }
        c var14 = this.a.g();
        b var15 = var14.S();
        if (this.f != null && this.f != 0) {
            // jump to target [offset 10]
        }
        int var19 = Log.e("ROOM", "database is not initialized even though it is open");
        return 0;
        return 1;
    }

    public final void b(b p0, int p1) {
        new StringBuilder("INSERT OR IGNORE INTO room_table_modification_log VALUES(");
        StringBuilder var2 = new StringBuilder("INSERT OR IGNORE INTO room_table_modification_log VALUES(").append(p1);
        StringBuilder var3 = new StringBuilder("INSERT OR IGNORE INTO room_table_modification_log VALUES(").append(", 0)");
        String var4 = new StringBuilder("INSERT OR IGNORE INTO room_table_modification_log VALUES(").toString();
        p0.t(var4);
        if (0 >= 3) {
            // jump to target [offset 59]
        }
        new StringBuilder("CREATE TEMP TRIGGER IF NOT EXISTS ");
        String var10 = h$a.a(this.d[idx], h.m[idx]);
        StringBuilder var11 = new StringBuilder("CREATE TEMP TRIGGER IF NOT EXISTS ").append(var10);
        StringBuilder var12 = new StringBuilder("CREATE TEMP TRIGGER IF NOT EXISTS ").append(" AFTER ");
        StringBuilder var13 = new StringBuilder("CREATE TEMP TRIGGER IF NOT EXISTS ").append(h.m[idx]);
        StringBuilder var14 = new StringBuilder("CREATE TEMP TRIGGER IF NOT EXISTS ").append(" ON `");
        StringBuilder var15 = new StringBuilder("CREATE TEMP TRIGGER IF NOT EXISTS ").append(this.d[idx]);
        StringBuilder var16 = new StringBuilder("CREATE TEMP TRIGGER IF NOT EXISTS ").append("` BEGIN UPDATE room_table_modification_log SET invalidated = 1 WHERE table_id = ");
        StringBuilder var17 = new StringBuilder("CREATE TEMP TRIGGER IF NOT EXISTS ").append(p1);
        StringBuilder var18 = new StringBuilder("CREATE TEMP TRIGGER IF NOT EXISTS ").append(" AND invalidated = 0; END");
        String var19 = new StringBuilder("CREATE TEMP TRIGGER IF NOT EXISTS ").toString();
        p0.t(var19);
        return;
    }

    public final void c(b p0) {
        Class var1 = p0.getClass();
        boolean var2 = p0.s0();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 4]
        }
        ReentrantReadWriteLock$ReadLock var6 = this.a.h.readLock();
        Class var7 = var6.getClass();
        var6.lock();
        int[] var9 = this.h.a();
        if (var9 != null && var9 != 0) {
            // jump to target [offset 13]
        }
        var6.unlock();
        return;
        boolean var15 = p0.z0();
        if (var15 == null || var15 == 0) {
            // jump to target [offset 6]
        }
        p0.N();
        p0.m();
        if (0 >= var15) {
            // jump to target [offset 50]
        }
        if (var9[idx] == 1) {
            // jump to target [offset 34]
        }
        if (var9[idx] == 2) {
            // jump to target [offset 3]
        }
        if (0 >= 3) {
            // jump to target [offset 23]
        }
        String var33 = h$a.a(this.d[idx], h.m[idx]);
        String var34 = "DROP TRIGGER IF EXISTS ".concat(var33);
        p0.t(var34);
        this.b(p0, this.d[idx]);
        p0.M();
        p0.Y();
        m.a.Y();
        throw var9;
        throw m.a;
        var6.unlock();
        throw m.a;
        int var44 = Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", m.a);
        int var45 = Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", m.a);
        return;
    }
}
