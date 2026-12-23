// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.t (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import java.util.List;

public final class t {

    public final String a;
    public long b;
    public final v c;

    public t(v p0, String p1) {
        new Object();
        new Object().c = p0;
        k.d(p1);
        new Object().a = p1;
        new Object().b = -1L;
        return;
    }

    public t(v p0, String p1, long p2) {
        new Object();
        new Object().c = p0;
        k.d(p1);
        new Object().a = p1;
        String var5 = String.valueOf(p2, r6);
        long var6 = p0.F("select rowid from raw_events where app_id = ? and timestamp < ? order by rowid desc limit 1", var5, -1L, r1);
        new Object().b = var6;
        return;
    }

    public final List a() {
        new ArrayList();
        String var2 = String.valueOf(this.b, r5);
        SQLiteDatabase var3 = this.c.Z();
        Cursor var4 = var3.query("raw_events", var3, "app_id = ? and rowid > ?", var2, 0, 0, "rowid", "1000");
        boolean var5 = var4.moveToFirst();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 127]
        }
        long var9 = var4.getLong(0);
        long var10 = var4.getLong(3);
        long var11 = var4.getLong(5);
        if ("rowid" != null && "rowid" != 0) {
            // jump to target [offset 4]
        }
        byte[] var15 = var4.getBlob(4);
        if ("1000" <= 0) {
            // jump to target [offset 4]
        }
        this.b = var9;
        j5 var20 = k5.A();
        c9 var21 = e9.Q(var20, var15);
        String var22 = var4.getString(1);
        if (var22 != null && var22 != 0) {
            // jump to target [offset 4]
        }
        var21.g();
        var21.X.G("");
        long var28 = var4.getLong(2);
        var21.g();
        var21.X.H(var28, 1L);
        g9 var31 = var21.i();
        new s(var9, var3, var10, var2, 0, var31);
        boolean var33 = new ArrayList().add(new s(var9, var3, var10, var2, 0, var31));
        d3.m(this.c.q.o0);
        v1 var35 = w1.m(this.a);
        this.c.q.o0.o0.c("Data loss. Failed to merge raw event. appId", var35, var31);
        boolean var37 = var4.moveToNext();
        if (var37 != null && var37 != 0) {
            // jump to target [offset -122]
        }
        d3.m(this.c.q.o0);
        v1 var42 = w1.m(this.a);
        this.c.q.o0.o0.c("Data loss. Error querying raw events batch. appId", var42, var37);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 5]
        }
        var4.close();
        return Collections.EMPTY_LIST;
        if (var4 == null || var4 == 0) {
            // jump to target [offset 5]
        }
        var4.close();
        throw var37;
    }
}
