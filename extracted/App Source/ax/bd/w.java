// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.w (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.database.sqlite.SQLiteDatabase;

public final class w {

    public static void a(w1 p0, SQLiteDatabase p1, String p2, String p3, String p4, String[] p5) {
        if (p0 != null) {
            Cursor var1 = p1.query("SQLITE_MASTER", tmp, "name=?", tmp, null, null, null);
            boolean var2 = var1.moveToFirst();
            var1.close();
            if (!var2) {
                continue;
                var5.r0.c("Error querying for table", p2, var6);
                if (var1 != null) {
                    var1.close();
                }
                p1.execSQL(p3);
            }
            HashSet var8 = new HashSet();
            int var9 = p2.length();
            StringBuilder var10 = new StringBuilder((var9 + var9));
            var10.append("SELECT * FROM ");
            var10.append(p2);
            var10.append(" LIMIT 0");
            String var11 = var10.toString();
            Cursor var12 = p1.rawQuery(var11, var1);
            String[] var13 = var12.getColumnNames();
            boolean var14 = Collections.addAll(var8, var13);
            var12.close();
            String[] var15 = p4.split(",");
            if (0 < var15.length) {
                boolean var16 = var8.remove(var15[0]);
                if (var16) {
                    continue;
                }
                int var17 = p2.length();
                String var18 = String.valueOf(var15[0]);
                int var19 = var18.length();
                StringBuilder var20 = new StringBuilder(((var17 + var17) + var19));
                var20.append("Table ");
                var20.append(p2);
                var20.append(" is missing required column: ");
                var20.append(var15[0]);
                String var21 = var20.toString();
                SQLiteException var22 = new SQLiteException(var21);
                throw var22;
            } else {
                if (p5 != null) {
                    if (0 < p5.length) {
                        boolean var24 = var8.remove(p5[0]);
                        if (!var24) {
                            p1.execSQL(p5[(var24 + 0)]);
                        }
                        continue;
                    }
                }
                boolean var25 = var8.isEmpty();
                if (!var25) {
                    String var26 = TextUtils.join(", ", var8);
                    var5.r0.c("Table has extra columns. table, columns", p2, var26);
                }
                return;
                0.close();
                throw var27;
            }
            var5.o0.b(p2, "Failed to verify columns on table that was just created");
            throw var23;
            if (var1 != null) {
                var1.close();
            }
            throw var3;
        }
        g.l("Monitor must not be null");
        return;
    }

    public static void b(w1 p0, SQLiteDatabase p1) {
        if (p0 != null) {
            String var1 = p1.getPath();
            File var2 = new File(var1);
            boolean var3 = var2.setReadable(false, false);
            if (!var3) {
                p0.r0.a("Failed to turn off database read permission");
            }
            boolean var4 = var2.setWritable(false, false);
            if (!var4) {
                p0.r0.a("Failed to turn off database write permission");
            }
            boolean var5 = var2.setReadable(true, true);
            if (!var5) {
                p0.r0.a("Failed to turn on database read permission for owner");
            }
            boolean var6 = var2.setWritable(true, true);
            if (!var6) {
                p0.r0.a("Failed to turn on database write permission for owner");
            }
            return;
        }
        g.l("Monitor must not be null");
        return;
    }
}
