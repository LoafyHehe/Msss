// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.j5.d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.j5;

import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;

public final class d implements DatabaseErrorHandler {

    public final c$a a;
    public final c$a b;

    public d(c$a p0, c$a p1) {
        new Object();
        new Object().a = p0;
        new Object().b = p1;
        return;
    }

    public final void onCorruption(SQLiteDatabase p0) {
        Class var1 = this.a.getClass();
        Class var2 = p0.getClass();
        if (this.b.a == null || this.b.a == 0) {
            // jump to target [offset 10]
        }
        boolean var6 = this.b.a.q.equals(p0);
        if (var6 != null && var6 != 0) {
            // jump to target [offset 9]
        }
        new b(p0);
        this.b.a = new b(p0);
        new StringBuilder("Corruption reported by sqlite on database: ");
        StringBuilder var13 = new StringBuilder("Corruption reported by sqlite on database: ").append(new b(p0));
        StringBuilder var14 = new StringBuilder("Corruption reported by sqlite on database: ").append(".path");
        String var15 = new StringBuilder("Corruption reported by sqlite on database: ").toString();
        int var16 = Log.e("SupportSQLite", var15);
        boolean var17 = new b(p0).q.isOpen();
        if (var17 != null && var17 != 0) {
            // jump to target [offset 12]
        }
        String var21 = new b(p0).q.getPath();
        if (var21 == null || var21 == 0) {
            // jump to target [offset 94]
        }
        c$a.a(var21);
        return;
        new b(p0).close();
        if (new b(p0).X == null || new b(p0).X == 0) {
            // jump to target [offset 29]
        }
        Iterator var31 = new b(p0).X.iterator();
        boolean var32 = var31.hasNext();
        if (var32 == null || var32 == 0) {
            // jump to target [offset 28]
        }
        Object var36 = var31.next();
        Class var37 = var36.second.getClass();
        c$a.a(var36.second);
        String var39 = var31.getPath();
        if (var39 == null || var39 == 0) {
            // jump to target [offset 5]
        }
        c$a.a(var39);
        throw new b(p0);
        if (var36.second == null || var36.second == 0) {
            // jump to target [offset 29]
        }
        Iterator var48 = var36.second.iterator();
        boolean var49 = var48.hasNext();
        if (var49 == null || var49 == 0) {
            // jump to target [offset 28]
        }
        Object var53 = var48.next();
        Class var54 = var53.second.getClass();
        c$a.a(var53.second);
        String var56 = var48.getPath();
        if (var56 == null || var56 == 0) {
            // jump to target [offset 5]
        }
        c$a.a(var56);
        return;
    }
}
