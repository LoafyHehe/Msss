// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.activity.FileProgressActivity$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.activity;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

class FileProgressActivity$a implements ServiceConnection {

    final FileProgressActivity q;

    public FileProgressActivity$a(FileProgressActivity p0) {
        this.q = p0;
        super();
        return;
    }

    public void onServiceConnected(ComponentName p0, IBinder p1) {
        if (!(p1 instanceof CommandService$d)) {
            if (p1 == null) {
            } else {
                Class var1 = p1.getClass();
                String var2 = var1.getName();
                String var3 = "service :".concat(var2);
            }
            b var4 = c.h();
            b var5 = var4.f();
            b var6 = var5.b("INVALID SERVICE CLASS");
            b var7 = var6.g(var3);
            var7.h();
            Toast var8 = Toast.makeText(this.q, 2131951934, 1);
            var8.show();
            this.q.finish();
            return;
        }
        CommandService var9 = p1.a();
        CommandService var10 = FileProgressActivity.J(this.q, var9);
        CommandService var11 = FileProgressActivity.I(this.q);
        var11.J(this.q);
        FileProgressActivity.L(this.q);
        CommandService var12 = FileProgressActivity.I(this.q);
        List var13 = var12.n();
        r var14 = new r(this.q, var13);
        r var15 = FileProgressActivity.N(this.q, var14);
        ListView var16 = FileProgressActivity.P(this.q);
        r var17 = FileProgressActivity.M(this.q);
        var16.setAdapter(var17);
        return;
    }

    public void onServiceDisconnected(ComponentName p0) {
        CommandService var1 = FileProgressActivity.J(this.q, null);
        return;
    }
}
