// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.j5.c$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.j5;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import ax.i5.b;
import ax.k5.a;

public final class c$b extends SQLiteOpenHelper {

    public static final int q0;
    public final c$a X;
    public final c$a Y;
    public final boolean Z;
    public boolean n0;
    public final a o0;
    public boolean p0;
    public final Context q;

    public c$b(Context p0, String p1, c$a p2, c$a p3, boolean p4) {
        Class var1 = p3.getClass();
        new d(p3, p2);
        new SQLiteOpenHelper(p0, p1, 0, p3.a, new d(p3, p2));
        this.q = p0;
        this.X = p2;
        this.Y = p3;
        this.Z = p4;
        if (p1 != null && p1 != 0) {
            // jump to target [offset 14]
        }
        UUID var11 = UUID.randomUUID();
        String var12 = var11.toString();
        Class var13 = var12.getClass();
        File var14 = p0.getCacheDir();
        Class var15 = var14.getClass();
        new a(var14, p1, 0);
        this.o0 = new a(var14, p1, 0);
        return;
    }

    public final b a(boolean p0) {
        if (this.p0 != null && this.p0 != 0) {
            // jump to target [offset 12]
        }
        String var4 = this.getDatabaseName();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 6]
        }
        this.o0.a(0);
        this.n0 = 0;
        SQLiteDatabase var10 = this.c(p0);
        if (this.n0 == null || this.n0 == 0) {
            // jump to target [offset 13]
        }
        this.close();
        b var15 = this.a(p0);
        this.o0.b();
        return var15;
        b var18 = this.b(var10);
        this.o0.b();
        return var18;
        this.o0.b();
        throw var18;
    }

    public final b b(SQLiteDatabase p0) {
        if (this.X.a == null || this.X.a == 0) {
            // jump to target [offset 12]
        }
        boolean var4 = this.X.a.q.equals(p0);
        if (var4 != null && var4 != 0) {
            // jump to target [offset 3]
        }
        return this.X.a;
        new b(p0);
        this.X.a = new b(p0);
        return new b(p0);
    }

    public final SQLiteDatabase c(boolean p0) {
        String var1 = this.getDatabaseName();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 40]
        }
        File var5 = this.q.getDatabasePath(var1);
        File var6 = var5.getParentFile();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 30]
        }
        boolean var10 = var6.mkdirs();
        boolean var11 = var6.isDirectory();
        if (var11 != null && var11 != 0) {
            // jump to target [offset 21]
        }
        new StringBuilder("Invalid database parent file, not a directory: ");
        StringBuilder var16 = new StringBuilder("Invalid database parent file, not a directory: ").append(var6);
        String var17 = new StringBuilder("Invalid database parent file, not a directory: ").toString();
        int var18 = Log.w("SupportSQLite", var17);
        if (p0 == null || p0 == 0) {
            // jump to target [offset 10]
        }
        SQLiteDatabase var22 = this.getWritableDatabase();
        Class var23 = var22.getClass();
        return var22;
        SQLiteDatabase var25 = this.getReadableDatabase();
        Class var26 = var25.getClass();
        return var25;
        super.close();
        Thread.sleep(500L, "SupportSQLite");
        if (p0 == null || p0 == 0) {
            // jump to target [offset 12]
        }
        SQLiteDatabase var33 = this.getWritableDatabase();
        Class var34 = var33.getClass();
        SQLiteDatabase var35 = this.getReadableDatabase();
        Class var36 = var35.getClass();
        return var35;
        super.close();
        if ((var35 instanceof c$b$a) == null || (var35 instanceof c$b$a) == 0) {
            // jump to target [offset 30]
        }
        int var42 = var35.q.ordinal();
        if (var42 == null || var42 == 0) {
            // jump to target [offset 17]
        }
        if (var42 == 1) {
            // jump to target [offset 14]
        }
        if (var42 == 2) {
            // jump to target [offset 11]
        }
        if (var42 == 3) {
            // jump to target [offset 8]
        }
        if ((var35.X instanceof SQLiteException) == null || (var35.X instanceof SQLiteException) == 0) {
            // jump to target [offset 3]
        }
        throw var35.X;
        throw var35.X;
        if ((var35.X instanceof SQLiteException) == null || (var35.X instanceof SQLiteException) == 0) {
            // jump to target [offset 35]
        }
        if (var1 == null || var1 == 0) {
            // jump to target [offset 32]
        }
        if (this.Z == null || this.Z == 0) {
            // jump to target [offset 28]
        }
        boolean var69 = this.q.deleteDatabase(var1);
        if (p0 == null || p0 == 0) {
            // jump to target [offset 12]
        }
        SQLiteDatabase var73 = this.getWritableDatabase();
        Class var74 = var73.getClass();
        SQLiteDatabase var75 = this.getReadableDatabase();
        Class var76 = var75.getClass();
        return var75;
        throw var75.X;
        throw var35.X;
        throw var35.X;
    }

    public final void close() {
        this.o0.a(this.o0.a);
        super.close();
        this.X.a = 0;
        this.p0 = 0;
        this.o0.b();
        return;
        this.o0.b();
        throw 0;
    }

    public final void onConfigure(SQLiteDatabase p0) {
        Class var1 = p0.getClass();
        b var2 = this.b(p0);
        Class var3 = this.Y.getClass();
        return;
        new c$b$a(c$b$b.q, p0);
        throw new c$b$a(c$b$b.q, p0);
    }

    public final void onCreate(SQLiteDatabase p0) {
        Class var1 = p0.getClass();
        b var2 = this.b(p0);
        this.Y.c(var2);
        return;
        new c$b$a(c$b$b.X, var2);
        throw new c$b$a(c$b$b.X, var2);
    }

    public final void onDowngrade(SQLiteDatabase p0, int p1, int p2) {
        Class var1 = p0.getClass();
        this.n0 = 1;
        b var3 = this.b(p0);
        this.Y.d(var3, p1, p2);
        return;
        new c$b$a(c$b$b.Z, var3);
        throw new c$b$a(c$b$b.Z, var3);
    }

    public final void onOpen(SQLiteDatabase p0) {
        Class var1 = p0.getClass();
        if (this.n0 != null && this.n0 != 0) {
            // jump to target [offset 21]
        }
        b var5 = this.b(p0);
        this.Y.e(var5);
        new c$b$a(c$b$b.n0, var5);
        throw new c$b$a(c$b$b.n0, var5);
        this.p0 = 1;
        return;
    }

    public final void onUpgrade(SQLiteDatabase p0, int p1, int p2) {
        Class var1 = p0.getClass();
        this.n0 = 1;
        b var3 = this.b(p0);
        this.Y.f(var3, p1, p2);
        return;
        new c$b$a(c$b$b.Y, var3);
        throw new c$b$a(c$b$b.Y, var3);
    }
}
