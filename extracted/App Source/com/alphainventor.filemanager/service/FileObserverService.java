// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.service.FileObserverService (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.service;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.alphainventor.filemanager.file.j;
import java.io.File;
import java.util.logging.Logger;

public class FileObserverService extends Service {

    private static final Logger X;
    private String q;

    static {
        Logger var1 = Logger.getLogger("FileManager.FileObserverService");
        FileObserverService.X = var1;
        return;
    }

    public FileObserverService() {
        super();
        return;
    }

    public static void a(Context p0, j p1, File p2) {
        Intent var1 = new Intent(p0, FileObserverService.class);
        String var2 = p1.H();
        Intent var3 = var1.putExtra("location_uri", var2);
        String var4 = p2.getAbsolutePath();
        Intent var5 = var1.putExtra("filepath", var4);
        ComponentName var6 = p0.startService(var1);
        return;
        b var8 = c.h();
        b var9 = var8.f();
        b var10 = var9.b("CANNOT START FILE OBSERVER SERVICE");
        b var11 = var10.l(var7);
        var11.h();
        return;
    }

    public static void b(Context p0) {
        Intent var1 = new Intent(p0, FileObserverService.class);
        boolean var2 = p0.stopService(var1);
        return;
        b var3 = c.h();
        b var4 = var3.f();
        b var5 = var4.b("FILE OBSERVER SERVICE STOP ERROR");
        var5.h();
        return;
    }

    public IBinder onBind(Intent p0) {
        return null;
    }

    public void onDestroy() {
        super.onDestroy();
        return;
    }

    public int onStartCommand(Intent p0, int p1, int p2) {
        if (p0 == null) {
            this.stopSelf();
            return 2;
        }
        String var1 = p0.getStringExtra("filepath");
        String var2 = p0.getStringExtra("location_uri");
        if (var1 != null) {
            if (var2 == null) {
            } else {
                File var3 = new File(var1);
                boolean var4 = var3.exists();
                if (!var4) {
                    this.stopSelf();
                    return 2;
                }
                this.q = var2;
                a var5 = a.j();
                var5.e(var1, var2);
                return 2;
            }
        }
        this.stopSelf();
        return 2;
    }
}
