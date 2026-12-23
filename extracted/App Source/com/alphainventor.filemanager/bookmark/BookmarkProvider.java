// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.bookmark.BookmarkProvider (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.bookmark;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import android.provider.BaseColumns;

public class BookmarkProvider extends ContentProvider implements BaseColumns {

    public static final Uri X;
    public static final String[] Y;
    private static final String Z;
    private static final UriMatcher n0;
    private BookmarkProvider$a q;

    static {
        Uri var1 = Uri.parse("content://com.cxinventor.file.explorer.bookmark");
        BookmarkProvider.X = var1;
        BookmarkProvider.Y = var1;
        BookmarkProvider.Z = "CREATE TABLE bookmarks (_id INTEGER PRIMARY KEY AUTOINCREMENT, type INTEGER NOT NULL, display_name TEXT, location_name TEXT NOT NULL, location_key INTEGER NOT NULL, path TEXT, file";
        UriMatcher var2 = new UriMatcher(-1);
        BookmarkProvider.n0 = var2;
        var2.addURI("com.cxinventor.file.explorer.bookmark", "", 1000);
        var2.addURI("com.cxinventor.file.explorer.bookmark", "/#", 2000);
        return;
    }

    public BookmarkProvider() {
        super();
        return;
    }

    public static String a() {
        return BookmarkProvider.Z;
    }

    private SQLiteDatabase b() {
        SQLiteDatabase var1 = this.q.getWritableDatabase();
        return var1;
    }

    public int delete(Uri p0, String p1, String[] p2) {
        SQLiteDatabase var1 = this.b();
        int var2 = BookmarkProvider.n0.match(p0);
        if (var2 != 2000) {
            int var3 = var1.delete("bookmarks", p1, p2);
        } else {
            String var6 = p0.getLastPathSegment();
            if (p1 == null) {
                StringBuilder var7 = new StringBuilder("_id=");
                var7.append(var6);
                String var8 = var7.toString();
                int var9 = var1.delete("bookmarks", var8, null);
                continue;
            }
            StringBuilder var10 = new StringBuilder("_id=");
            var10.append(var6);
            var10.append(" and (");
            var10.append(p1);
            var10.append(")");
            String var11 = var10.toString();
            int var12 = var1.delete("bookmarks", var11, p2);
            continue;
            Context var13 = this.getContext();
            ContentResolver var14 = var13.getContentResolver();
            var14.notifyChange(p0, null);
            return var3;
        }
        var4.printStackTrace();
        b var15 = c.h();
        b var16 = var15.d("BP");
        b var17 = var16.l(var4);
        var17.h();
        return var3;
    }

    public String getType(Uri p0) {
        int var1 = BookmarkProvider.n0.match(p0);
        if (var1 != 1000) {
            if (var1 == 2000) {
                return "vnd.android.cursor.item/bookmark";
            }
            u.o(p0, "Unknown URI: ");
            return null;
        }
        return "vnd.android.cursor.dir/bookmarks";
    }

    public Uri insert(Uri p0, ContentValues p1) {
        SQLiteDatabase var1 = this.b();
        long var2 = var1.insert("bookmarks", "", p1);
        if (r0 > 0) {
            Uri var3 = ContentUris.withAppendedId(BookmarkProvider.X, var2, r3);
            SQLiteQueryBuilder var4 = new SQLiteQueryBuilder();
            var4.setTables("bookmarks");
            Integer var5 = p1.getAsInteger("type");
            int var6 = var5.intValue();
            if (var6 == 2) {
            } else {
                Integer var7 = p1.getAsInteger("type");
                int var8 = var7.intValue();
                if (var8 == 3) {
                    Cursor var9 = var4.query(var1, void, "type = 3", null, null, null, "timestamp asc");
                    if (var9 != null) {
                        int var10 = var9.getCount();
                        if (var10 > 200) {
                            boolean var11 = var9.moveToFirst();
                            if (var11) {
                                int var12 = var9.getInt(0);
                                String var13 = Integer.toString(var12);
                                int var14 = var1.delete("bookmarks", "_id=?", var13);
                            }
                        }
                    }
                    var9.close();
                }
            }
            Context var15 = this.getContext();
            ContentResolver var16 = var15.getContentResolver();
            var16.notifyChange(var3, null);
            return var3;
        }
        return null;
    }

    public boolean onCreate() {
        Context var1 = this.getContext();
        BookmarkProvider$a var2 = new BookmarkProvider$a(var1);
        this.q = var2;
        return true;
    }

    public Cursor query(Uri p0, String[] p1, String p2, String[] p3, String p4) {
        SQLiteDatabase var1 = this.b();
        SQLiteQueryBuilder var2 = new SQLiteQueryBuilder();
        var2.setTables("bookmarks");
        int var3 = BookmarkProvider.n0.match(p0);
        if (var3 != 2000) {
        } else {
            StringBuilder var4 = new StringBuilder("_id=");
            String var5 = p0.getLastPathSegment();
            var4.append(var5);
            String var6 = var4.toString();
            var2.appendWhere(var6);
        }
        Cursor var7 = var2.query(var1, p1, p2, p3, null, null, p4);
        Context var8 = this.getContext();
        ContentResolver var9 = var8.getContentResolver();
        var7.setNotificationUri(var9, p0);
        return var7;
    }

    public int update(Uri p0, ContentValues p1, String p2, String[] p3) {
        SQLiteDatabase var1 = this.b();
        int var2 = BookmarkProvider.n0.match(p0);
        if (var2 != 2000) {
            int var3 = var1.update("bookmarks", p1, p2, p3);
        } else {
            String var4 = p0.getLastPathSegment();
            if (p2 == null) {
                String var5 = e.a("_id=", var4);
                int var6 = var1.update("bookmarks", p1, var5, null);
            } else {
                String var7 = e.k("_id=", var4, " and (", p2, ")");
                int var8 = var1.update("bookmarks", p1, var7, p3);
            }
        }
        Context var9 = this.getContext();
        ContentResolver var10 = var9.getContentResolver();
        var10.notifyChange(p0, null);
        return var8;
    }
}
