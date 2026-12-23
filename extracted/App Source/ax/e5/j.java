// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.e5.j (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.e5;

import ax.j5.b;

public final class j extends c$a {

    public b b;
    public final WorkDatabase_Impl$a c;

    public j(b p0, WorkDatabase_Impl$a p1) {
        new c$a(16);
        new c$a(16).b = p0;
        new c$a(16).c = p1;
        return;
    }

    public final void c(b p0) {
        new a("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
        Cursor var2 = p0.X(new a("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'"));
        boolean var3 = var2.moveToFirst();
        if (var3 == null || var3 == 0) {
            // jump to target [offset 12]
        }
        int var7 = var2.getInt(0);
        if (var7 != null && var7 != 0) {
            // jump to target [offset 6]
        }
        var2.close();
        this.c.a(p0);
        if (0 != null && 0 != 0) {
            // jump to target [offset 19]
        }
        j$b var16 = this.c.b(p0);
        if (var16.a == null || var16.a == 0) {
            // jump to target [offset 3]
        }
        d.t(var16.b, "Pre-packaged database has an invalid schema: ");
        return;
        "Pre-packaged database has an invalid schema: ".q.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        "Pre-packaged database has an invalid schema: ".q.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '5181942b9ebc31ce68dacb56c16fd79f')");
        if (var16.b.a.f == null || var16.b.a.f == 0) {
            // jump to target [offset 22]
        }
        int var27 = var16.b.a.f.size();
        if (0 >= var27) {
            // jump to target [offset 16]
        }
        Object var31 = var16.b.a.f.get(0);
        Class var32 = var31.getClass();
        return;
        throw var16.b.a;
        c.f(var27, var16.b.a);
        throw var31;
    }

    public final void d(b p0, int p1, int p2) {
        this.f(p0, p1, p2);
        return;
    }

    public final void e(b p0) {
        new a("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name='room_master_table'");
        Cursor var2 = p0.X(new a("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name='room_master_table'"));
        boolean var3 = var2.moveToFirst();
        if (var3 == null || var3 == 0) {
            // jump to target [offset 13]
        }
        int var7 = var2.getInt(0);
        if (var7 == null || var7 == 0) {
            // jump to target [offset 7]
        }
        var2.close();
        if (0 == null || 0 == 0) {
            // jump to target [offset 63]
        }
        new a("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1");
        Cursor var16 = p0.X(new a("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1"));
        boolean var17 = var16.moveToFirst();
        if (var17 == null || var17 == 0) {
            // jump to target [offset 9]
        }
        String var21 = var16.getString(0);
        var16.close();
        boolean var23 = "5181942b9ebc31ce68dacb56c16fd79f".equals(0);
        if (var23 != null && var23 != 0) {
            // jump to target [offset 47]
        }
        boolean var27 = "ae2044fb577e65ee8bb576ca48a2f06e".equals(0);
        if (var27 == null || var27 == 0) {
            // jump to target [offset 3]
        }
        String var31 = e.a("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number. Expected ", 0);
        d.u(var31);
        return;
        throw var31;
        c.f(var27, var31);
        throw 0;
        j$b var37 = var27.b(var31);
        if (var37.a == null || var37.a == 0) {
            // jump to target [offset 122]
        }
        var31.q.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        var31.q.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '5181942b9ebc31ce68dacb56c16fd79f')");
        this.c.a.a = var31;
        var31.q.execSQL("PRAGMA foreign_keys = ON");
        Class var45 = this.c.a.d.getClass();
        if (this.c.a.d.f == null || this.c.a.d.f == 0) {
            // jump to target [offset 13]
        }
        int var49 = Log.e("ROOM", "Invalidation tracker is initialized twice :/.");
        var31.q.execSQL("PRAGMA temp_store = MEMORY;");
        var31.q.execSQL("PRAGMA recursive_triggers='ON';");
        var31.q.execSQL("CREATE TEMP TABLE room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)");
        "ROOM".c(var31);
        f var54 = var31.A("UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1");
        "ROOM".g = var54;
        "ROOM".f = "Invalidation tracker is initialized twice :/.";
        if (this.c.a.f == null || this.c.a.f == 0) {
            // jump to target [offset 24]
        }
        int var60 = this.c.a.f.size();
        if (0 >= var60) {
            // jump to target [offset 18]
        }
        Object var64 = this.c.a.f.get(0);
        var64.a(var31);
        this.b = 0;
        return;
        throw var31;
        d.t(this.c.b, "Pre-packaged database has an invalid schema: ");
        return;
        throw "Pre-packaged database has an invalid schema: ";
        c.f(0, "Pre-packaged database has an invalid schema: ");
        throw this.c.b;
    }

    public final void f(b p0, int p1, int p2) {
        if (this.b == null || this.b == 0) {
            // jump to target [offset 269]
        }
        if (p1 != p2) {
            // jump to target [offset 6]
        }
        if (p2 <= p1) {
            // jump to target [offset 4]
        }
        new ArrayList();
        if (0 == null || 0 == 0) {
            // jump to target [offset 5]
        }
        if (p1 >= p2) {
            // jump to target [offset 95]
        }
        if (p1 <= p2) {
            // jump to target [offset 92]
        }
        Integer var20 = Integer.valueOf(p1);
        Object var21 = r.q.a.get(var20);
        if (var21 != null && var21 != 0) {
            // jump to target [offset 3]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 7]
        }
        NavigableSet var28 = var21.descendingKeySet();
        Set var29 = var21.keySet();
        Iterator var30 = var29.iterator();
        boolean var31 = var30.hasNext();
        if (var31 == null || var31 == 0) {
            // jump to target [offset 51]
        }
        Object var35 = var30.next();
        if (0 == null || 0 == 0) {
            // jump to target [offset 16]
        }
        Class var39 = var35.getClass();
        int var40 = var35.intValue();
        if (r6 > var40) {
            // jump to target [offset -23]
        }
        if (var40 > p2) {
            // jump to target [offset -25]
        }
        Class var47 = var35.getClass();
        int var48 = var35.intValue();
        if (p2 > var48) {
            // jump to target [offset -35]
        }
        if (var48 >= p1) {
            // jump to target [offset -37]
        }
        Object var55 = var21.get(var35);
        Class var56 = var55.getClass();
        boolean var57 = new ArrayList().add(var55);
        int var58 = var35.intValue();
        if (0 != null && 0 != 0) {
            // jump to target [offset -93]
        }
        if (new ArrayList() == null || new ArrayList() == 0) {
            // jump to target [offset 149]
        }
        new b(0);
        new a("SELECT name FROM sqlite_master WHERE type = 'trigger'");
        Cursor var67 = p0.X(new a("SELECT name FROM sqlite_master WHERE type = 'trigger'"));
        boolean var68 = var67.moveToNext();
        if (var68 == null || var68 == 0) {
            // jump to target [offset 14]
        }
        String var72 = var67.getString(0);
        boolean var73 = new b(0).add(var72);
        var67.close();
        p0.l();
        p0.Y = 1;
        if (p0.X <= 0) {
            // jump to target [offset 4]
        }
        ListIterator var80 = b.Z.listIterator(0);
        boolean var81 = var80.hasNext();
        if (var81 == null || var81 == 0) {
            // jump to target [offset 29]
        }
        Object var85 = var80.next();
        Class var86 = var85.getClass();
        boolean var87 = i.D(var85, "room_fts_content_sync_", 0);
        if (var87 == null || var87 == 0) {
            // jump to target [offset -24]
        }
        String var91 = "DROP TRIGGER IF EXISTS ".concat(var85);
        p0.q.execSQL(var91);
        Iterator var93 = new ArrayList().iterator();
        boolean var94 = var93.hasNext();
        if (var94 == null || var94 == 0) {
            // jump to target [offset 12]
        }
        Object var98 = var93.next();
        var98.a(p0);
        j$b var100 = this.c.b(p0);
        if (var100.a == null || var100.a == 0) {
            // jump to target [offset 13]
        }
        p0.q.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        p0.q.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '5181942b9ebc31ce68dacb56c16fd79f')");
        return;
        d.t("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '5181942b9ebc31ce68dacb56c16fd79f')".b, "Migration didn't properly handle: ");
        return;
        throw "Migration didn't properly handle: ";
        c.f(var98, "Migration didn't properly handle: ");
        throw "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '5181942b9ebc31ce68dacb56c16fd79f')".b;
        if (this.b == null || this.b == 0) {
            // jump to target [offset 94]
        }
        if ("Migration didn't properly handle: " <= var98) {
            // jump to target [offset 7]
        }
        if (this.b.k == null || this.b.k == 0) {
            // jump to target [offset 3]
        }
        // ... (55 additional opcodes)
    }
}
