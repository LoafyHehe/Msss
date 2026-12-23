// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        Looper var2 = Looper.getMainLooper();
        Handler var3 = new Handler(var2);
        d$f$a$b var4 = new d$f$a$b(this, this.q);
        boolean var5 = var3.post(var4);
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
        BoxUser var2 = p0.K();
        String var3 = var2.G();
        int var4 = this.X.r();
        int var5 = this.X.q(var3);
        if (var5 >= 0) {
        }
        this.X.s(var5, p0);
        Looper var6 = Looper.getMainLooper();
        Handler var7 = new Handler(var6);
        d$f$a$a var8 = new d$f$a$a(this, this.q, var5);
        boolean var9 = var7.post(var8);
        return;
    }
}
