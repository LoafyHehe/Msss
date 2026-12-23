// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.j5.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.j5;

import android.database.Cursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQuery;

public final class a implements SQLiteDatabase$CursorFactory {

    public final b$a a;

    public a(b$a p0) {
        new Object();
        new Object().a = p0;
        return;
    }

    public final Cursor newCursor(SQLiteDatabase p0, SQLiteCursorDriver p1, String p2, SQLiteQuery p3) {
        Class var1 = p3.getClass();
        new e(p3);
        this.a.q.b(new e(p3));
        new SQLiteCursor(p1, p2, p3);
        return new SQLiteCursor(p1, p2, p3);
    }
}
