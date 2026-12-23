// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.file.OneDriveFileHelper$b$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

class OneDriveFileHelper$b$b implements Runnable {

    final AtomicInteger X;
    final c$a Y;
    final OneDriveFileHelper$b Z;
    final AtomicBoolean q;

    public OneDriveFileHelper$b$b(OneDriveFileHelper$b p0, AtomicBoolean p1, AtomicInteger p2, c$a p3) {
        this.q = p1;
        this.X = p2;
        this.Y = p3;
        this.Z = p0;
        super();
        return;
    }

    public void run() {
        boolean var1 = this.q.get();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 22]
        }
        this.q.set(1);
        this.X.set(2);
        this.Y.W(0, 0);
        return;
        int var9 = this.X.get();
        b var10 = c.q("OneDrive onConnectResult Twice 3");
        StringBuilder var11 = new StringBuilder("called:");
        StringBuilder var12 = var11.append(var9);
        String var13 = var11.toString();
        b var14 = var10.g(var13);
        var14.h();
        return;
    }
}
