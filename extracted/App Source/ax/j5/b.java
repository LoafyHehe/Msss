// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.j5.b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.j5;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import ax.i5.b;
import ax.i5.e;
import ax.i5.f;
import java.util.List;

public final class b implements b {

    public static final String[] Y;
    public static final String[] Z;
    public final List X;
    public final SQLiteDatabase q;

    static {
        b.Y = tmp;
        b.Z = new String[0];
        return;
    }

    public b(SQLiteDatabase p0) {
        new Object();
        new Object().q = p0;
        List var3 = p0.getAttachedDbs();
        new Object().X = var3;
        return;
    }

    public final f A(String p0) {
        SQLiteStatement var1 = this.q.compileStatement(p0);
        Class var2 = var1.getClass();
        new f(var1);
        return new f(var1);
    }

    public final void M() {
        this.q.setTransactionSuccessful();
        return;
    }

    public final void N() {
        this.q.beginTransactionNonExclusive();
        return;
    }

    public final Cursor X(e p0) {
        new b$a(p0);
        new a(new b$a(p0));
        String var3 = p0.a();
        Cursor var4 = this.q.rawQueryWithFactory(new a(new b$a(p0)), var3, b.Z, 0);
        Class var5 = var4.getClass();
        return var4;
    }

    public final void Y() {
        this.q.endTransaction();
        return;
    }

    public final void a(Object[] p0) {
        this.q.execSQL("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", p0);
        return;
    }

    public final void close() {
        this.q.close();
        return;
    }

    public final void m() {
        this.q.beginTransaction();
        return;
    }

    public final boolean s0() {
        boolean var1 = this.q.inTransaction();
        return var1;
    }

    public final void t(String p0) {
        this.q.execSQL(p0);
        return;
    }

    public final boolean z0() {
        boolean var1 = this.q.isWriteAheadLoggingEnabled();
        return var1;
    }
}
