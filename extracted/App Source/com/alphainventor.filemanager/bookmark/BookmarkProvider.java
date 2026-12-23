// ByteLab JavaBackend — PRE-LOADED DISK STREAM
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
        UriMatcher var5 = new UriMatcher(-1);
        BookmarkProvider.n0 = var5;
        var5.addURI("com.cxinventor.file.explorer.bookmark", "", 1000);
        var5.addURI("com.cxinventor.file.explorer.bookmark", "/#", 2000);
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
        if (var2 == 2000) {
            // jump to target [offset 12]
        }
        int var6 = var1.delete("bookmarks", p1, p2);
        String var7 = p0.getLastPathSegment();
        if (var6 != null && var6 != 0) {
            // jump to target [offset 19]
        }
        StringBuilder var11 = new StringBuilder("_id=");
        StringBuilder var12 = var11.append(var7);
        String var13 = var11.toString();
        int var14 = var1.delete("bookmarks", var13, 0);
        StringBuilder var15 = new StringBuilder("_id=");
        StringBuilder var16 = var15.append(var7);
        StringBuilder var17 = var15.append(" and (");
        StringBuilder var18 = var15.append(var14);
        StringBuilder var19 = var15.append(")");
        String var20 = var15.toString();
        int var21 = var1.delete("bookmarks", var20, p2);
        Context var22 = this.getContext();
        ContentResolver var23 = var22.getContentResolver();
        var23.notifyChange(p0, 0);
        return var6;
        p0.printStackTrace();
        b var27 = c.h();
        b var28 = var27.d("BP");
        b var29 = var28.l(p0);
        var29.h();
        return var6;
    }

    public String getType(Uri p0) {
        int var1 = BookmarkProvider.n0.match(p0);
        if (var1 == 1000) {
            // jump to target [offset 16]
        }
        if (var1 != 2000) {
            // jump to target [offset 5]
        }
        return "vnd.android.cursor.item/bookmark";
        u.o("vnd.android.cursor.item/bookmark", "Unknown URI: ");
        return 0;
        return "vnd.android.cursor.dir/bookmarks";
    }

    public Uri insert(Uri p0, ContentValues p1) {
        SQLiteDatabase var1 = this.b();
        long var2 = var1.insert("bookmarks", "", p1);
        if (r0 <= 0) {
            // jump to target [offset 107]
        }
        Uri var6 = ContentUris.withAppendedId(BookmarkProvider.X, var2, r3);
        SQLiteQueryBuilder var7 = new SQLiteQueryBuilder();
        var7.setTables("bookmarks");
        Integer var9 = p1.getAsInteger("type");
        int var10 = var9.intValue();
        if (var10 != 2) {
            // jump to target [offset 3]
        }
        Integer var14 = p1.getAsInteger("type");
        int var15 = var14.intValue();
        if (var15 != 3) {
            // jump to target [offset 50]
        }
        Cursor var19 = var7.query(var1, void, "type = 3", 0, 0, 0, "timestamp asc");
        if (var19 == null || var19 == 0) {
            // jump to target [offset 34]
        }
        int var23 = var19.getCount();
        if (var23 <= 200) {
            // jump to target [offset 26]
        }
        boolean var27 = var19.moveToFirst();
        if (var27 == null || var27 == 0) {
            // jump to target [offset 20]
        }
        int var31 = var19.getInt(0);
        String var32 = Integer.toString(var31);
        int var33 = var1.delete("bookmarks", "_id=?", var32);
        var19.close();
        Context var35 = this.getContext();
        ContentResolver var36 = var35.getContentResolver();
        var36.notifyChange(var6, 0);
        return var6;
        return 0;
    }

    public boolean onCreate() {
        Context var1 = this.getContext();
        BookmarkProvider$a var2 = new BookmarkProvider$a(var1);
        this.q = var2;
        return 1;
    }

    public Cursor query(Uri p0, String[] p1, String p2, String[] p3, String p4) {
        SQLiteDatabase var1 = this.b();
        SQLiteQueryBuilder var2 = new SQLiteQueryBuilder();
        var2.setTables("bookmarks");
        int var4 = BookmarkProvider.n0.match(p0);
        if (var4 == 2000) {
            // jump to target [offset 3]
        }
        StringBuilder var8 = new StringBuilder("_id=");
        String var9 = p0.getLastPathSegment();
        StringBuilder var10 = var8.append(var9);
        String var11 = var8.toString();
        var2.appendWhere(var11);
        Cursor var13 = var2.query(var1, p1, p2, p3, 0, 0, p4);
        Context var14 = this.getContext();
        ContentResolver var15 = var14.getContentResolver();
        var13.setNotificationUri(var15, p0);
        return var13;
    }

    public int update(Uri p0, ContentValues p1, String p2, String[] p3) {
        SQLiteDatabase var1 = this.b();
        int var2 = BookmarkProvider.n0.match(p0);
        if (var2 == 2000) {
            // jump to target [offset 7]
        }
        int var6 = var1.update("bookmarks", p1, p2, p3);
        String var7 = p0.getLastPathSegment();
        if (p2 != null && p2 != 0) {
            // jump to target [offset 11]
        }
        String var11 = e.a("_id=", var7);
        int var12 = var1.update("bookmarks", var6, var11, 0);
        String var13 = e.k("_id=", var7, " and (", var11, ")");
        int var14 = var1.update("bookmarks", var12, var13, p3);
        Context var15 = this.getContext();
        ContentResolver var16 = var15.getContentResolver();
        var16.notifyChange(p0, 0);
        return var14;
    }
}
