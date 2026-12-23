// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.file.b$f (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import ax.q7.o;
import ax.x0.b;

class b$f extends o {

    private String h;
    private b i;
    final b j;

    public b$f(b p0, String p1, b p2) {
        this.j = p0;
        super(o$e.Y);
        this.h = p1;
        this.i = p2;
        return;
    }

    public Object g(Object[] p0) {
        b$e var1 = this.w(p0);
        return var1;
    }

    public void q(Object p0) {
        this.x(p0);
        return;
    }

    public b$e w(String[] p0) {
        j1 var1 = b.x0(this.j);
        b$e var2 = b.D1(var1, this.h);
        return var2;
    }

    public void x(b$e p0) {
        this.i.accept(p0);
        return;
    }
}
