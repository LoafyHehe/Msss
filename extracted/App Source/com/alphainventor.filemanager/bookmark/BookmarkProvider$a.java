// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.bookmark.BookmarkProvider$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.bookmark;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

class BookmarkProvider$a extends SQLiteOpenHelper {

    public BookmarkProvider$a(Context p0) {
        super(p0, "com.alphainventor.filemanager", 0, 3);
        return;
    }

    public void onCreate(SQLiteDatabase p0) {
        String var1 = BookmarkProvider.a();
        p0.execSQL(var1);
        return;
    }

    public void onDowngrade(SQLiteDatabase p0, int p1, int p2) {
        p0.execSQL("DROP TABLE bookmarks");
        String var2 = BookmarkProvider.a();
        p0.execSQL(var2);
        b var4 = c.h();
        b var5 = var4.d("BookmarkProvider.onDowngrade");
        StringBuilder var6 = new StringBuilder("old:");
        StringBuilder var7 = var6.append(p1);
        StringBuilder var8 = var6.append(" new:");
        StringBuilder var9 = var6.append(p2);
        String var10 = var6.toString();
        b var11 = var5.g(var10);
        var11.h();
        return;
    }

    public void onUpgrade(SQLiteDatabase p0, int p1, int p2) {
        if (p1 >= 3) {
            // jump to target [offset 14]
        }
        p0.execSQL("DROP TABLE bookmarks");
        String var5 = BookmarkProvider.a();
        p0.execSQL(var5);
        return;
    }
}
