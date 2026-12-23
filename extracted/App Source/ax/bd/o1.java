// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.o1 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.database.sqlite.SQLiteDatabase;

public final class o1 extends d1 {

    public static final String[] n0;
    public final m1 Y;
    public boolean Z;

    static {
        o1.n0 = tmp;
        return;
    }

    public o1(d3 p0) {
        new d1(p0);
        new m1(new d1(p0), new d1(p0).q.q);
        new d1(p0).Y = new m1(new d1(p0), new d1(p0).q.q);
        return;
    }

    public final boolean l() {
        return 0;
    }

    public final void m() {
        this.i();
        SQLiteDatabase var2 = this.o();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 30]
        }
        int var6 = var2.delete("messages", 0, 0);
        if (var6 <= 0) {
            // jump to target [offset 21]
        }
        d3.m(this.q.o0);
        Integer var11 = Integer.valueOf(var6);
        this.q.o0.w0.b(var11, "Reset local analytics data. records");
        return;
        return;
        d3.m(this.q.o0);
        this.q.o0.o0.b(var11, "Error resetting local analytics data. error");
        return;
    }

    public final boolean n() {
        this.i();
        if (this.Z == null || this.Z == 0) {
            // jump to target [offset 4]
        }
        File var5 = this.q.q.getDatabasePath("google_app_measurement_local.db");
        boolean var6 = var5.exists();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 125]
        }
        if (0 >= 5) {
            // jump to target [offset 108]
        }
        SQLiteDatabase var13 = this.o();
        if (var13 != null && var13 != 0) {
            // jump to target [offset 5]
        }
        this.Z = 1;
        var13.beginTransaction();
        String var19 = Integer.toString(3);
        int var20 = var13.delete("messages", "type == ?", var19);
        var13.setTransactionSuccessful();
        var13.endTransaction();
        var13.close();
        return 1;
        if (var13 == null || var13 == 0) {
            // jump to target [offset 11]
        }
        boolean var28 = var13.inTransaction();
        if (var28 == null || var28 == 0) {
            // jump to target [offset 5]
        }
        var13.endTransaction();
        d3.m(this.q.o0);
        this.q.o0.o0.b("messages", "Error deleting app launch break from local database");
        this.Z = 1;
        if (var13 == null || var13 == 0) {
            // jump to target [offset 31]
        }
        SystemClock.sleep(1, "messages");
        if (var13 == null || var13 == 0) {
            // jump to target [offset 22]
        }
        var13.close();
        d3.m(this.q.o0);
        this.q.o0.o0.b("messages", "Error deleting app launch break from local database");
        this.Z = 1;
        if (var13 == null || var13 == 0) {
            // jump to target [offset 3]
        }
        if (var13 == null || var13 == 0) {
            // jump to target [offset 5]
        }
        var13.close();
        throw "Error deleting app launch break from local database";
        d3.m(this.q.o0);
        this.q.o0.r0.a("Error deleting app launch break from local database in reasonable time");
        return 0;
    }

    public final SQLiteDatabase o() {
        if (this.Z == null || this.Z == 0) {
            // jump to target [offset 3]
        }
        return 0;
        SQLiteDatabase var5 = this.Y.getWritableDatabase();
        if (var5 != null && var5 != 0) {
            // jump to target [offset 6]
        }
        this.Z = 1;
        return 0;
        return 1;
    }

    public final boolean p(int p0, byte[] p1) {
        this.i();
        if (this.Z == null || this.Z == 0) {
            // jump to target [offset 3]
        }
        boolean var5 = this.q.Z.s(0, a1.d1);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 11]
        }
        l1 var9 = this.q.q();
        l9 var10 = var9.m(0);
        new ContentValues();
        Integer var12 = Integer.valueOf(p0);
        new ContentValues().put("type", var12);
        new ContentValues().put("entry", p1);
        boolean var15 = this.q.Z.s(0, a1.d1);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 22]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 20]
        }
        new ContentValues().put("app_version", 0.Y);
        Long var23 = Long.valueOf(0.s0, p1);
        new ContentValues().put("app_version_int", var23);
        if (0 >= 5) {
            // jump to target [offset 298]
        }
        SQLiteDatabase var28 = this.o();
        if (var28 != null && var28 != 0) {
            // jump to target [offset 26]
        }
        this.Z = 1;
        return 0;
        var28.beginTransaction();
        Cursor var35 = var28.rawQuery("select count(1) from messages", 0);
        if (var35 == null || var35 == 0) {
            // jump to target [offset 31]
        }
        boolean var39 = var35.moveToFirst();
        if (var39 == null || var39 == 0) {
            // jump to target [offset 25]
        }
        long var43 = var35.getLong(0);
        if (r16 < 0) {
            // jump to target [offset 77]
        }
        d3.m(this.q.o0);
        this.q.o0.o0.a("Data loss, local db full");
        String var49 = Long.toString(100001L, r16);
        int var50 = var28.delete("messages", "rowid in (select rowid from messages order by rowid asc limit ?)", var49);
        if ("rowid in (select rowid from messages order by rowid asc limit ?)" == null || "rowid in (select rowid from messages order by rowid asc limit ?)" == 0) {
            // jump to target [offset 44]
        }
        d3.m(this.q.o0);
        Long var55 = Long.valueOf(100001L, r16);
        Long var56 = Long.valueOf(var50, r13);
        Long var57 = Long.valueOf(100001L, r16);
        this.q.o0.o0.d("Different delete count than expected in local db. expected, received, difference", var55, var56, var57);
        long var59 = var28.insertOrThrow("messages", 0, new ContentValues());
        var28.setTransactionSuccessful();
        var28.endTransaction();
        if (var35 == null || var35 == 0) {
            // jump to target [offset 5]
        }
        var35.close();
        var28.close();
        return 1;
        if (var35 == null || var35 == 0) {
            // jump to target [offset 11]
        }
        boolean var71 = var35.inTransaction();
        if (var71 == null || var71 == 0) {
            // jump to target [offset 5]
        }
        var35.endTransaction();
        d3.m(this.q.o0);
        this.q.o0.o0.b("messages", "Error writing entry to local database");
        this.Z = 1;
        if (var35 == null || var35 == 0) {
            // jump to target [offset 5]
        }
        var35.close();
        if (var35 == null || var35 == 0) {
            // jump to target [offset 52]
        }
        SystemClock.sleep(1, "Error writing entry to local database");
        if (var35 == null || var35 == 0) {
            // jump to target [offset 5]
        }
        var35.close();
        if (var35 == null || var35 == 0) {
            // jump to target [offset 34]
        }
        var35.close();
        d3.m(this.q.o0);
        this.q.o0.o0.b("messages", "Error writing entry; local database full");
        this.Z = 1;
        if (var35 == null || var35 == 0) {
            // jump to target [offset 5]
        }
        var35.close();
        if (var35 == null || var35 == 0) {
            // jump to target [offset 3]
        }
        if (var35 == null || var35 == 0) {
            // jump to target [offset 5]
        }
        var35.close();
        if (var35 == null || var35 == 0) {
            // jump to target [offset 5]
        }
        var35.close();
        throw "messages";
        d3.m(this.q.o0);
        this.q.o0.w0.a("Failed to write entry to local database");
        return 0;
    }
}
