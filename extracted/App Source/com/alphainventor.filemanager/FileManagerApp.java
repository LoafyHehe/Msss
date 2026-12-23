// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        ApplicationReporter.init(null);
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
        FileManagerApp$a var2 = new FileManagerApp$a(this);
        var1.a = var2;
        FileManagerApp$b var3 = new FileManagerApp$b(this);
        var1.b = var3;
        a var4 = new a(var1);
        return var4;
    }

    public void attachBaseContext(Context p0) {
        super.attachBaseContext(p0);
        return;
    }

    public void onCreate() {
        super.onCreate();
        b.k(this);
        boolean var1 = b.i();
        if (var1) {
            b var2 = c.h();
            b var3 = var2.d("ApplicationHolder Alrady Initialized");
            var3.h();
        }
        boolean var4 = c.a();
        return;
    }
}
