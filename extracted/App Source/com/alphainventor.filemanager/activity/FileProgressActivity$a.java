// ByteLab JavaBackend — PRE-LOADED DISK STREAM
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
        if ((p1 instanceof CommandService$d) != null && (p1 instanceof CommandService$d) != 0) {
            // jump to target [offset 61]
        }
        if (p1 != null && p1 != 0) {
            // jump to target [offset 5]
        }
        Class var7 = p1.getClass();
        String var8 = var7.getName();
        String var9 = "service :".concat(var8);
        b var10 = c.h();
        b var11 = var10.f();
        b var12 = var11.b("INVALID SERVICE CLASS");
        b var13 = var12.g(var9);
        var13.h();
        Toast var15 = Toast.makeText(this.q, 2131951934, 1);
        var15.show();
        this.q.finish();
        return;
        CommandService var19 = 2131951934.a();
        CommandService var20 = FileProgressActivity.J(this.q, var19);
        CommandService var21 = FileProgressActivity.I(this.q);
        var21.J(this.q);
        FileProgressActivity.L(this.q);
        CommandService var24 = FileProgressActivity.I(this.q);
        List var25 = var24.n();
        r var26 = new r(this.q, var25);
        r var27 = FileProgressActivity.N(this.q, var26);
        ListView var28 = FileProgressActivity.P(this.q);
        r var29 = FileProgressActivity.M(this.q);
        var28.setAdapter(var29);
        return;
    }

    public void onServiceDisconnected(ComponentName p0) {
        CommandService var1 = FileProgressActivity.J(this.q, 0);
        return;
    }
}
