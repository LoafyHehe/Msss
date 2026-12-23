// ByteLab JavaBackend — PRE-LOADED DISK STREAM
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
        boolean var3 = this.X.get();
        if (var3 != null && var3 != 0) {
            // jump to target [offset 27]
        }
        this.X.set(1);
        this.Y.set(2);
        d$d$b var9 = new d$d$b(this, this.Z);
        this.n0.i0(var9);
        return;
        int var12 = this.Y.get();
        b var13 = c.q("Box onConnectResult Twice 2");
        StringBuilder var14 = new StringBuilder("called:");
        StringBuilder var15 = var14.append(var12);
        String var16 = var14.toString();
        b var17 = var13.g(var16);
        var17.h();
        return;
    }

    public void g(BoxAuthentication$BoxAuthenticationInfo p0) {
        Logger var1 = d.n0();
        var1.fine("Box : onRefreshed");
        return;
    }

    public void h(BoxAuthentication$BoxAuthenticationInfo p0) {
        d.o0(this.n0, this.q);
        boolean var2 = this.X.get();
        if (var2 != null && var2 != 0) {
            // jump to target [offset 26]
        }
        this.X.set(1);
        this.Y.set(1);
        d$d$a var8 = new d$d$a(this, this.Z);
        this.n0.i0(var8);
        return;
        int var11 = this.Y.get();
        b var12 = c.q("Box onConnectResult Twice 1");
        StringBuilder var13 = new StringBuilder("called:");
        StringBuilder var14 = var13.append(var11);
        String var15 = var13.toString();
        b var16 = var12.g(var15);
        var16.h();
        return;
    }
}
