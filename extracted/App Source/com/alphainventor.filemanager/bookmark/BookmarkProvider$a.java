// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.bookmark.BookmarkProvider$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.bookmark;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

class BookmarkProvider$a extends SQLiteOpenHelper {

    public BookmarkProvider$a(Context p0) {
        super(p0, "com.alphainventor.filemanager", null, 3);
        return;
    }

    public void onCreate(SQLiteDatabase p0) {
        String var1 = BookmarkProvider.a();
        p0.execSQL(var1);
        return;
    }

    public void onDowngrade(SQLiteDatabase p0, int p1, int p2) {
        p0.execSQL("DROP TABLE bookmarks");
        String var1 = BookmarkProvider.a();
        p0.execSQL(var1);
        b var2 = c.h();
        b var3 = var2.d("BookmarkProvider.onDowngrade");
        StringBuilder var4 = new StringBuilder("old:");
        var4.append(p1);
        var4.append(" new:");
        var4.append(p2);
        String var5 = var4.toString();
        b var6 = var3.g(var5);
        var6.h();
        return;
    }

    public void onUpgrade(SQLiteDatabase p0, int p1, int p2) {
        if (p1 < 3) {
            p0.execSQL("DROP TABLE bookmarks");
            String var1 = BookmarkProvider.a();
            p0.execSQL(var1);
        }
        return;
    }
}
