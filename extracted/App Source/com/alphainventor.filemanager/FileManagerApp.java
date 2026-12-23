// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.FileManagerApp (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager;

import android.app.Application;
import android.content.Context;
import androidx.work.a;

public class FileManagerApp extends Application implements a$b {

    public FileManagerApp() {
        super();
        ApplicationReporter.init(0);
        return;
    }

    public static void b(String p0) {
        int var1 = Log.e("FileManager", p0);
        return;
    }

    public a a() {
        a$a var1 = new a$a();
        var1.c = 5000;
        var1.d = 7000;
        FileManagerApp$a var4 = new FileManagerApp$a(this);
        var1.a = var4;
        FileManagerApp$b var6 = new FileManagerApp$b(this);
        var1.b = var6;
        a var8 = new a(var1);
        return var8;
    }

    public void attachBaseContext(Context p0) {
        super.attachBaseContext(p0);
        return;
    }

    public void onCreate() {
        super.onCreate();
        b.k(this);
        boolean var3 = b.i();
        if (var3 == null || var3 == 0) {
            // jump to target [offset 15]
        }
        b var7 = c.h();
        b var8 = var7.d("ApplicationHolder Alrady Initialized");
        var8.h();
        boolean var10 = c.a();
        return;
    }
}
