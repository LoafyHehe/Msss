// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.file.OneDriveFileHelper$b$a$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import ax.ok.d;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

class OneDriveFileHelper$b$a$b implements Runnable {

    final AtomicInteger X;
    final c$a Y;
    final d Z;
    final OneDriveFileHelper$b$a n0;
    final AtomicBoolean q;

    public OneDriveFileHelper$b$a$b(OneDriveFileHelper$b$a p0, AtomicBoolean p1, AtomicInteger p2, c$a p3, d p4) {
        this.q = p1;
        this.X = p2;
        this.Y = p3;
        this.Z = p4;
        this.n0 = p0;
        super();
        return;
    }

    public void run() {
        boolean var1 = this.q.get();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 45]
        }
        this.q.set(1);
        this.X.set(2);
        this.Y.W(0, 0);
        b var8 = c.h();
        b var9 = var8.f();
        b var10 = var9.b("OneDrive get Drive failed");
        b var11 = var10.l(this.Z);
        var11.h();
        return;
        int var14 = this.X.get();
        b var15 = c.q("OneDrive onConnectResult Twice 2");
        StringBuilder var16 = new StringBuilder("called:");
        StringBuilder var17 = var16.append(var14);
        String var18 = var16.toString();
        b var19 = var15.g(var18);
        var19.h();
        return;
    }
}
