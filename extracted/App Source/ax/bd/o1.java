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
        super(p0);
        m1 var1 = new m1(this, this.q.q);
        this.Y = var1;
        return;
    }

    public final boolean l() {
        return false;
    }

    public final void m() {
        this.i();
        SQLiteDatabase var1 = this.o();
        if (var1 != null) {
            int var2 = var1.delete("messages", null, null);
            if (var2 > 0) {
                d3.m(this.q.o0);
                Integer var3 = Integer.valueOf(var2);
                this.q.o0.w0.b(var3, "Reset local analytics data. records");
                return;
            } else {
                return;
            }
        }
        d3.m(this.q.o0);
        this.q.o0.o0.b(var4, "Error resetting local analytics data. error");
        return;
    }

    public final boolean n() {
        this.i();
        if (this.Z) {
        } else {
            File var1 = this.q.q.getDatabasePath("google_app_measurement_local.db");
            boolean var2 = var1.exists();
            if (var2) {
                if (0 < 5) {
                    SQLiteDatabase var3 = this.o();
                    if (var3 == null) {
                        this.Z = true;
                    } else {
                        var3.beginTransaction();
                        String var4 = Integer.toString(3);
                        int var5 = var3.delete("messages", "type == ?", var4);
                        var3.setTransactionSuccessful();
                        var3.endTransaction();
                        var3.close();
                        return true;
                        if (var3 != null) {
                            boolean var8 = var3.inTransaction();
                            if (var8) {
                                var3.endTransaction();
                            }
                        }
                        d3.m(this.q.o0);
                        this.q.o0.o0.b(var7, var6);
                        this.Z = true;
                        if (var3 != null) {
                            SystemClock.sleep(1, var7);
                            if (var3 != null) {
                                var3.close();
                                d3.m(this.q.o0);
                                this.q.o0.o0.b(var9, var6);
                                this.Z = true;
                                if (var3 == null) { break; }
                                continue;
                            }
                        }
                        continue;
                        if (var3 != null) {
                            var3.close();
                        }
                        throw var6;
                        d3.m(this.q.o0);
                        this.q.o0.r0.a("Error deleting app launch break from local database in reasonable time");
                    }
                }
            }
        }
        return false;
    }

    public final SQLiteDatabase o() {
        if (this.Z) {
            return null;
        }
        SQLiteDatabase var1 = this.Y.getWritableDatabase();
        if (var1 == null) {
            this.Z = true;
            return null;
        }
        return var1;
    }

    public final boolean p(int p0, byte[] p1) {
        this.i();
        if (this.Z) {
        } else {
            boolean var1 = this.q.Z.s(null, a1.d1);
            if (var1) {
                l1 var2 = this.q.q();
                l9 var3 = var2.m(null);
            } else {
            }
            ContentValues var4 = new ContentValues();
            Integer var5 = Integer.valueOf(p0);
            var4.put("type", var5);
            var4.put("entry", p1);
            boolean var6 = this.q.Z.s(null, a1.d1);
            if (var6) {
                if (0 != 0) {
                    var4.put("app_version", 0.Y);
                    Long var7 = Long.valueOf(0.s0, p1);
                    var4.put("app_version_int", var7);
                }
            }
            if (0 >= 5) { break; }
            SQLiteDatabase var8 = this.o();
            if (var8 != null) { break; }
            this.Z = true;
        }
        return false;
        var8.beginTransaction();
        Cursor var12 = var8.rawQuery("select count(1) from messages", null);
        if (var12 != null) {
            boolean var13 = var12.moveToFirst();
            if (var13) {
                long var14 = var12.getLong(0);
            } else {
                if (r16 >= 0) {
                    d3.m(this.q.o0);
                    this.q.o0.o0.a("Data loss, local db full");
                    String var17 = Long.toString((100001L - 0L), r16);
                    int var18 = var8.delete("messages", "rowid in (select rowid from messages order by rowid asc limit ?)", var17);
                    if ("rowid in (select rowid from messages order by rowid asc limit ?)" != null) {
                        d3.m(this.q.o0);
                        Long var19 = Long.valueOf((100001L - 0L), r16);
                        Long var20 = Long.valueOf(var18, r13);
                        Long var21 = Long.valueOf(((100001L - 0L) - var18), r16);
                        this.q.o0.o0.d("Different delete count than expected in local db. expected, received, difference", var19, var20, var21);
                    } else {
                        long var26 = var8.insertOrThrow("messages", null, var4);
                        var8.setTransactionSuccessful();
                        var8.endTransaction();
                        if (var12 != null) {
                            var12.close();
                        }
                        var8.close();
                        return true;
                        if (var8 != null) {
                            boolean var29 = var8.inTransaction();
                            if (var29) {
                                var8.endTransaction();
                            }
                        }
                        d3.m(this.q.o0);
                        this.q.o0.o0.b(var15, "Error writing entry to local database");
                        this.Z = true;
                        if (var12 != null) {
                            var12.close();
                        }
                        if (var8 == null) { break; }
                        SystemClock.sleep(5, 0);
                        if (var12 != null) {
                            var12.close();
                        }
                        if (var8 == null) { break; }
                        var8.close();
                        continue;
                    }
                }
            }
        }
        d3.m(this.q.o0);
        this.q.o0.o0.b(var16, "Error writing entry; local database full");
        this.Z = true;
        if (var12 != null) {
            var12.close();
        }
        if (var8 != null) {
            continue;
        }
        continue;
        if (0 != 0) {
            0.close();
        }
        if (var8 != null) {
            var8.close();
        }
        throw var9;
        d3.m(this.q.o0);
        this.q.o0.w0.a("Failed to write entry to local database");
        return false;
    }
}
