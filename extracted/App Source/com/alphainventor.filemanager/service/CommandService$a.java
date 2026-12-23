// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.service.CommandService$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.service;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.n;
import ax.r6.i;

class CommandService$a implements ServiceConnection {

    final n X;
    final Fragment Y;
    final boolean Z;
    final i q;

    public CommandService$a(i p0, n p1, Fragment p2, boolean p3) {
        this.q = p0;
        this.X = p1;
        this.Y = p2;
        this.Z = p3;
        super();
        return;
    }

    public void onServiceConnected(ComponentName p0, IBinder p1) {
        if ((p1 instanceof CommandService$d)) {
            CommandService var1 = p1.a();
            boolean var2 = var1.w();
            if (!var2) {
                StringBuilder var3 = new StringBuilder("cmd:");
                Class var4 = this.q.getClass();
                String var5 = var4.getName();
                var3.append(var5);
                var3.append(",");
                long var6 = this.q.p();
                var3.append(var6, r2);
                var3.append(",");
                long var7 = var1.s();
                var3.append(var7, var6);
                String var8 = var3.toString();
                b var9 = c.h();
                b var10 = var9.f();
                b var11 = var10.b("COMMAND SERVICE IS NOT STARTED");
                b var12 = var11.g(var8);
                var12.h();
                b.g(var8);
            }
            var1.N(this.X, this.Y, this.q, this.Z);
            this.X.unbindService(this);
            return;
        }
        Class var13 = p1.getClass();
        String var14 = var13.getName();
        String var15 = "Invalid service binder:".concat(var14);
        Exception var16 = new Exception(var15);
        d.d("commandconnected", var16);
        return;
    }

    public void onServiceDisconnected(ComponentName p0) {
        return;
    }
}
