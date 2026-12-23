// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.w (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.database.sqlite.SQLiteDatabase;

public final class w {

    public static void a(w1 p0, SQLiteDatabase p1, String p2, String p3, String p4, String[] p5) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 249]
        }
        Cursor var4 = p1.query("SQLITE_MASTER", tmp, "name=?", tmp, 0, 0, 0);
        boolean var5 = var4.moveToFirst();
        var4.close();
        if (var5 != null && var5 != 0) {
            // jump to target [offset 36]
        }
        var5.r0.c("Error querying for table", p2, var5);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 5]
        }
        var4.close();
        var5.execSQL(p3);
        HashSet var16 = new HashSet();
        int var17 = p2.length();
        StringBuilder var18 = new StringBuilder(var17);
        StringBuilder var19 = var18.append("SELECT * FROM ");
        StringBuilder var20 = var18.append(p2);
        StringBuilder var21 = var18.append(" LIMIT 0");
        String var22 = var18.toString();
        Cursor var23 = var5.rawQuery(var22, var4);
        String[] var24 = var23.getColumnNames();
        boolean var25 = Collections.addAll(var16, var24);
        var23.close();
        String[] var27 = p4.split(",");
        if (0 >= ",") {
            // jump to target [offset 58]
        }
        boolean var31 = var16.remove(var27[0]);
        if (var31 == null || var31 == 0) {
            // jump to target [offset 5]
        }
        int var35 = p2.length();
        String var36 = String.valueOf(var27[0]);
        int var37 = var36.length();
        StringBuilder var38 = new StringBuilder(var35);
        StringBuilder var39 = var38.append("Table ");
        StringBuilder var40 = var38.append(p2);
        StringBuilder var41 = var38.append(" is missing required column: ");
        StringBuilder var42 = var38.append(var27[0]);
        String var43 = var38.toString();
        SQLiteException var44 = new SQLiteException(var43);
        throw var44;
        if (var35 == null || var35 == 0) {
            // jump to target [offset 23]
        }
        if (0 >= var38) {
            // jump to target [offset 20]
        }
        boolean var52 = var16.remove(var35[0]);
        if (var52 != null && var52 != 0) {
            // jump to target [offset 9]
        }
        var5.execSQL(var35[var52]);
        boolean var57 = var16.isEmpty();
        if (var57 != null && var57 != 0) {
            // jump to target [offset 15]
        }
        String var61 = TextUtils.join(", ", var16);
        var5.r0.c("Table has extra columns. table, columns", p2, var61);
        return;
        0.close();
        throw var38;
        var5.o0.b(p2, "Failed to verify columns on table that was just created");
        throw var38;
        if (0 == null || 0 == 0) {
            // jump to target [offset 5]
        }
        0.close();
        throw var5.o0;
        g.l("Monitor must not be null");
        return;
    }

    public static void b(w1 p0, SQLiteDatabase p1) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 62]
        }
        String var4 = p1.getPath();
        File var5 = new File(var4);
        boolean var6 = var5.setReadable(0, 0);
        if (var6 != null && var6 != 0) {
            // jump to target [offset 7]
        }
        p0.r0.a("Failed to turn off database read permission");
        boolean var11 = var5.setWritable(0, 0);
        if (var11 != null && var11 != 0) {
            // jump to target [offset 7]
        }
        p0.r0.a("Failed to turn off database write permission");
        boolean var16 = var5.setReadable(1, 1);
        if (var16 != null && var16 != 0) {
            // jump to target [offset 7]
        }
        p0.r0.a("Failed to turn on database read permission for owner");
        boolean var21 = var5.setWritable(1, 1);
        if (var21 != null && var21 != 0) {
            // jump to target [offset 7]
        }
        p0.r0.a("Failed to turn on database write permission for owner");
        return;
        g.l("Monitor must not be null");
        return;
    }
}
