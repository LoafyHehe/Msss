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
        super();
        this.c = p0;
        k.d(p1);
        this.a = p1;
        this.b = -1L;
        return;
    }

    public t(v p0, String p1, long p2) {
        super();
        this.c = p0;
        k.d(p1);
        this.a = p1;
        String var1 = String.valueOf(p2, r6);
        long var2 = p0.F("select rowid from raw_events where app_id = ? and timestamp < ? order by rowid desc limit 1", var1, -1L, r1);
        this.b = var2;
        return;
    }

    public final List a() {
        ArrayList var1 = new ArrayList();
        String var2 = String.valueOf(this.b, r5);
        SQLiteDatabase var3 = this.c.Z();
        Cursor var4 = var3.query("raw_events", var3, "app_id = ? and rowid > ?", var2, null, null, "rowid", "1000");
        boolean var5 = var4.moveToFirst();
        if (var5) {
            long var6 = var4.getLong(0);
            long var7 = var4.getLong(3);
            long var8 = var4.getLong(5);
            if ("rowid" == null) {
            } else {
            }
            byte[] var9 = var4.getBlob(4);
            if ("1000" > 0) {
                this.b = var6;
            }
            j5 var10 = k5.A();
            c9 var11 = e9.Q(var10, var9);
            String var12 = var4.getString(1);
            if (var12 == null) {
            }
            var11.g();
            var11.X.G("");
            long var13 = var4.getLong(2);
            var11.g();
            var11.X.H(var13, 1L);
            g9 var14 = var11.i();
            s var15 = new s(var6, var3, var7, var2, 0, var14);
            boolean var16 = var1.add(var15);
            d3.m(this.c.q.o0);
            v1 var20 = w1.m(this.a);
            this.c.q.o0.o0.c("Data loss. Failed to merge raw event. appId", var20, var19);
            boolean var21 = var4.moveToNext();
            if (var21) { continue; }
        } else {
            d3.m(this.c.q.o0);
            v1 var22 = w1.m(this.a);
            this.c.q.o0.o0.c("Data loss. Error querying raw events batch. appId", var22, var18);
        }
        if (var4 != null) {
            var4.close();
        }
        return var1;
        if (var4 != null) {
            var4.close();
        }
        throw var17;
    }
}
