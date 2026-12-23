// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.m1 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import ax.xc.r0;

public final class m1 extends r0 {

    public final o1 q;

    public m1(o1 p0, Context p1) {
        this.q = p0;
        new r0(p1, "google_app_measurement_local.db");
        return;
    }

    public final SQLiteDatabase getWritableDatabase() {
        SQLiteDatabase var1 = super.getWritableDatabase();
        return var1;
        d3.m(var1.o0);
        var1.o0.o0.a("Opening the local database failed, dropping and recreating it");
        File var5 = var1.q.getDatabasePath("google_app_measurement_local.db");
        boolean var6 = var5.delete();
        if (var6 != null && var6 != 0) {
            // jump to target [offset 14]
        }
        d3.m(var1.o0);
        var1.o0.o0.b("google_app_measurement_local.db", "Failed to delete corrupted local db file");
        SQLiteDatabase var12 = super.getWritableDatabase();
        return var12;
        d3.m(var12.o0);
        var12.o0.o0.b(var1.o0.o0, "Failed to open local database. Events will bypass local storage");
        return 0;
        throw 0;
    }

    public final void onCreate(SQLiteDatabase p0) {
        d3.m(this.q.q.o0);
        w.b(this.q.q.o0, p0);
        return;
    }

    public final void onDowngrade(SQLiteDatabase p0, int p1, int p2) {
        return;
    }

    public final void onOpen(SQLiteDatabase p0) {
        d3.m(this.q.q.o0);
        w.a(this.q.q.o0, p0, "messages", "create table if not exists messages ( type INTEGER NOT NULL, entry BLOB NOT NULL)", "type,entry", o1.n0);
        return;
    }

    public final void onUpgrade(SQLiteDatabase p0, int p1, int p2) {
        return;
    }
}
