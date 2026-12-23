// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        if (var1 != null) {
            k var2 = c0$d.p(this.X);
            var2.a(i.Z0, this.q);
            k var3 = c0$d.q(this.X, null);
        }
        c$a var4 = c0$d.r(this.X);
        if (var4 != null) {
            boolean var5 = c0$d.t(this.X);
            if (var5) {
                int var6 = c0$d.u(this.X);
                if (this.q == var6) {
                    c$a var7 = c0$d.r(this.X);
                    c0$e var8 = new c0$e();
                    var7.W(false, var8);
                } else {
                    c$a var9 = c0$d.r(this.X);
                    var9.W(false, null);
                }
            }
            c$a var10 = c0$d.s(this.X, null);
        }
        return;
    }
}
