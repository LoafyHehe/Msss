// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.file.c0$d$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

class c0$d$a implements Runnable {

    final c0$d X;
    final int q;

    public c0$d$a(c0$d p0, int p1) {
        this.q = p1;
        this.X = p0;
        super();
        return;
    }

    public void run() {
        k var1 = c0$d.p(this.X);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 20]
        }
        k var5 = c0$d.p(this.X);
        var5.a(i.Z0, this.q);
        k var7 = c0$d.q(this.X, 0);
        c$a var8 = c0$d.r(this.X);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 50]
        }
        boolean var12 = c0$d.t(this.X);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 27]
        }
        int var16 = c0$d.u(this.X);
        if (this.q != var16) {
            // jump to target [offset 17]
        }
        c$a var20 = c0$d.r(this.X);
        c0$e var21 = new c0$e();
        var20.W(0, var21);
        c$a var23 = c0$d.r(this.X);
        var23.W(0, 0);
        c$a var25 = c0$d.s(this.X, 0);
        return;
    }
}
