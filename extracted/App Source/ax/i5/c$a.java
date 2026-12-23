// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.i5.c$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.i5;

import ax.j5.b;

public abstract class c$a {

    public final int a;

    public c$a(int p0) {
        new Object();
        new Object().a = p0;
        return;
    }

    public static void a(String p0) {
        boolean var1 = p0.equalsIgnoreCase(":memory:");
        if (var1 != null && var1 != 0) {
            // jump to target [offset 90]
        }
        int var5 = p0.length();
        if (0 > var5) {
            // jump to target [offset 37]
        }
        if (0 != null && 0 != 0) {
            // jump to target [offset 4]
        }
        char var12 = p0.charAt(var5);
        int var13 = j.b(var12, 32);
        if (var13 > 0) {
            // jump to target [offset 4]
        }
        if (0 != null && 0 != 0) {
            // jump to target [offset 9]
        }
        if (0 != null && 0 != 0) {
            // jump to target [offset 4]
        }
        if (0 != null && 0 != 0) {
            // jump to target [offset 3]
        }
        CharSequence var26 = p0.subSequence(0, var5);
        String var27 = var26.toString();
        int var28 = var27.length();
        if (var28 != null && var28 != 0) {
            // jump to target [offset 3]
        }
        String var32 = "deleting the database file: ".concat(p0);
        int var33 = Log.w("SupportSQLite", var32);
        new File(p0);
        boolean var35 = SQLiteDatabase.deleteDatabase(new File(p0));
        return;
        int var37 = Log.w("SupportSQLite", "delete failed: ", p0);
        return;
    }

    public void b(b p0) {
        return;
    }

    public abstract void c(b p0);

    public abstract void d(b p0, int p1, int p2);

    public abstract void e(b p0);

    public abstract void f(b p0, int p1, int p2);
}
