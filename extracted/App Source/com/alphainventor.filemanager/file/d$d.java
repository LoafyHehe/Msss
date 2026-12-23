// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.file.d$d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import com.box.androidsdk.content.models.BoxSession;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

class d$d implements BoxAuthentication$e {

    final AtomicBoolean X;
    final AtomicInteger Y;
    final c$a Z;
    final d n0;
    final BoxSession q;

    public d$d(d p0, BoxSession p1, AtomicBoolean p2, AtomicInteger p3, c$a p4) {
        this.q = p1;
        this.X = p2;
        this.Y = p3;
        this.Z = p4;
        this.n0 = p0;
        super();
        return;
    }

    public void e(BoxAuthentication$BoxAuthenticationInfo p0, Exception p1) {
        Logger var1 = d.n0();
        var1.fine("Box : onAuthFailure");
        boolean var2 = this.X.get();
        if (!var2) {
            this.X.set(true);
            this.Y.set(2);
            d$d$b var3 = new d$d$b(this, this.Z);
            this.n0.i0(var3);
            return;
        }
        int var4 = this.Y.get();
        b var5 = c.q("Box onConnectResult Twice 2");
        StringBuilder var6 = new StringBuilder("called:");
        var6.append(var4);
        String var7 = var6.toString();
        b var8 = var5.g(var7);
        var8.h();
        return;
    }

    public void g(BoxAuthentication$BoxAuthenticationInfo p0) {
        Logger var1 = d.n0();
        var1.fine("Box : onRefreshed");
        return;
    }

    public void h(BoxAuthentication$BoxAuthenticationInfo p0) {
        d.o0(this.n0, this.q);
        boolean var1 = this.X.get();
        if (!var1) {
            this.X.set(true);
            this.Y.set(1);
            d$d$a var2 = new d$d$a(this, this.Z);
            this.n0.i0(var2);
            return;
        }
        int var3 = this.Y.get();
        b var4 = c.q("Box onConnectResult Twice 1");
        StringBuilder var5 = new StringBuilder("called:");
        var5.append(var3);
        String var6 = var5.toString();
        b var7 = var4.g(var6);
        var7.h();
        return;
    }
}
