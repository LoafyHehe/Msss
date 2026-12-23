// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        if (!var1) {
            this.q.set(true);
            this.X.set(2);
            this.Y.W(false, null);
            b var2 = c.h();
            b var3 = var2.f();
            b var4 = var3.b("OneDrive get Drive failed");
            b var5 = var4.l(this.Z);
            var5.h();
            return;
        }
        int var6 = this.X.get();
        b var7 = c.q("OneDrive onConnectResult Twice 2");
        StringBuilder var8 = new StringBuilder("called:");
        var8.append(var6);
        String var9 = var8.toString();
        b var10 = var7.g(var9);
        var10.h();
        return;
    }
}
