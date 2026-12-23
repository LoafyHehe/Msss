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
        new HashSet();
        int var17 = p2.length();
        new StringBuilder(var17);
        StringBuilder var19 = new StringBuilder(var17).append("SELECT * FROM ");
        StringBuilder var20 = new StringBuilder(var17).append(p2);
        StringBuilder var21 = new StringBuilder(var17).append(" LIMIT 0");
        String var22 = new StringBuilder(var17).toString();
        Cursor var23 = var5.rawQuery(var22, var4);
        String[] var24 = var23.getColumnNames();
        boolean var25 = Collections.addAll(new HashSet(), var24);
        var23.close();
        String[] var27 = p4.split(",");
        if (0 >= ",") {
            // jump to target [offset 58]
        }
        boolean var31 = new HashSet().remove(var27[idx]);
        if (var31 == null || var31 == 0) {
            // jump to target [offset 5]
        }
        int var35 = p2.length();
        String var36 = String.valueOf(var27[idx]);
        int var37 = var36.length();
        new StringBuilder(var35);
        StringBuilder var39 = new StringBuilder(var35).append("Table ");
        StringBuilder var40 = new StringBuilder(var35).append(p2);
        StringBuilder var41 = new StringBuilder(var35).append(" is missing required column: ");
        StringBuilder var42 = new StringBuilder(var35).append(var27[idx]);
        String var43 = new StringBuilder(var35).toString();
        new SQLiteException(var43);
        throw new SQLiteException(var43);
        if (var35 == null || var35 == 0) {
            // jump to target [offset 23]
        }
        if (0 >= new StringBuilder(var35)) {
            // jump to target [offset 20]
        }
        boolean var52 = new HashSet().remove(var35[idx]);
        if (var52 != null && var52 != 0) {
            // jump to target [offset 9]
        }
        var5.execSQL(var35[idx]);
        boolean var57 = new HashSet().isEmpty();
        if (var57 != null && var57 != 0) {
            // jump to target [offset 15]
        }
        String var61 = TextUtils.join(", ", new HashSet());
        var5.r0.c("Table has extra columns. table, columns", p2, var61);
        return;
        0.close();
        throw new StringBuilder(var35);
        var5.o0.b(p2, "Failed to verify columns on table that was just created");
        throw new StringBuilder(var35);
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
        new File(var4);
        boolean var6 = new File(var4).setReadable(0, 0);
        if (var6 != null && var6 != 0) {
            // jump to target [offset 7]
        }
        p0.r0.a("Failed to turn off database read permission");
        boolean var11 = new File(var4).setWritable(0, 0);
        if (var11 != null && var11 != 0) {
            // jump to target [offset 7]
        }
        p0.r0.a("Failed to turn off database write permission");
        boolean var16 = new File(var4).setReadable(1, 1);
        if (var16 != null && var16 != 0) {
            // jump to target [offset 7]
        }
        p0.r0.a("Failed to turn on database read permission for owner");
        boolean var21 = new File(var4).setWritable(1, 1);
        if (var21 != null && var21 != 0) {
            // jump to target [offset 7]
        }
        p0.r0.a("Failed to turn on database write permission for owner");
        return;
        g.l("Monitor must not be null");
        return;
    }
}
