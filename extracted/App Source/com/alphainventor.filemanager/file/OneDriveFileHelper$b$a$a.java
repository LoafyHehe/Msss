// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.file.OneDriveFileHelper$b$a$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

class OneDriveFileHelper$b$a$a implements Runnable {

    final AtomicInteger X;
    final c$a Y;
    final OneDriveFileHelper$b$a Z;
    final AtomicBoolean q;

    public OneDriveFileHelper$b$a$a(OneDriveFileHelper$b$a p0, AtomicBoolean p1, AtomicInteger p2, c$a p3) {
        this.q = p1;
        this.X = p2;
        this.Y = p3;
        this.Z = p0;
        super();
        return;
    }

    public void run() {
        boolean var1 = this.q.get();
        if (!var1) {
            this.q.set(true);
            this.X.set(1);
            this.Y.W(true, null);
            return;
        }
        int var2 = this.X.get();
        b var3 = c.q("OneDrive onConnectResult Twice 1");
        StringBuilder var4 = new StringBuilder("called:");
        var4.append(var2);
        String var5 = var4.toString();
        b var6 = var3.g(var5);
        var6.h();
        return;
    }
}
