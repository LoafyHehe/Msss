// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.file.d$f$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import ax.c7.k;

class d$f$a implements BoxAuthentication$e {

    final d$f X;
    final k q;

    public d$f$a(d$f p0, k p1) {
        this.q = p1;
        this.X = p0;
        super();
        return;
    }

    public void e(BoxAuthentication$BoxAuthenticationInfo p0, Exception p1) {
        Logger var1 = d.n0();
        var1.fine("Box : onAuthFailure");
        Looper var3 = Looper.getMainLooper();
        Handler var4 = new Handler(var3);
        d$f$a$b var5 = new d$f$a$b(this, this.q);
        boolean var6 = var4.post(var5);
        return;
    }

    public void g(BoxAuthentication$BoxAuthenticationInfo p0) {
        Logger var1 = d.n0();
        var1.fine("Box : onRefreshed");
        return;
    }

    public void h(BoxAuthentication$BoxAuthenticationInfo p0) {
        Logger var1 = d.n0();
        var1.fine("Box : onAuthCreated");
        BoxUser var3 = p0.K();
        String var4 = var3.G();
        int var5 = this.X.r();
        int var6 = this.X.q(var4);
        if (var6 < 0) {
            // jump to target [offset 3]
        }
        this.X.s(var6, p0);
        Looper var11 = Looper.getMainLooper();
        Handler var12 = new Handler(var11);
        d$f$a$a var13 = new d$f$a$a(this, this.q, var6);
        boolean var14 = var12.post(var13);
        return;
    }
}
