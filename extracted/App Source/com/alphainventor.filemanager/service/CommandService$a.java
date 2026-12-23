// ByteLab JavaBackend — PRE-LOADED DISK STREAM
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
        if ((p1 instanceof CommandService$d) == null || (p1 instanceof CommandService$d) == 0) {
            // jump to target [offset 103]
        }
        CommandService var4 = p1.a();
        boolean var5 = var4.w();
        if (var5 != null && var5 != 0) {
            // jump to target [offset 74]
        }
        StringBuilder var9 = new StringBuilder("cmd:");
        Class var10 = this.q.getClass();
        String var11 = var10.getName();
        StringBuilder var12 = var9.append(var11);
        StringBuilder var13 = var9.append(",");
        long var14 = this.q.p();
        StringBuilder var15 = var9.append(var14, r2);
        StringBuilder var16 = var9.append(",");
        long var17 = var4.s();
        StringBuilder var18 = var9.append(var17, var14);
        String var19 = var9.toString();
        b var20 = c.h();
        b var21 = var20.f();
        b var22 = var21.b("COMMAND SERVICE IS NOT STARTED");
        b var23 = var22.g(var19);
        var23.h();
        b.g(var19);
        var4.N(this.X, this.Y, this.q, this.Z);
        this.X.unbindService(this);
        return;
        Class var29 = this.X.getClass();
        String var30 = var29.getName();
        String var31 = "Invalid service binder:".concat(var30);
        Exception var32 = new Exception(var31);
        d.d("commandconnected", var32);
        return;
    }

    public void onServiceDisconnected(ComponentName p0) {
        return;
    }
}
