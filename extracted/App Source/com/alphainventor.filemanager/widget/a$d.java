// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.widget.a$d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.widget;

import ax.l6.i;
import ax.q7.o;
import com.alphainventor.filemanager.file.j;
import com.alphainventor.filemanager.file.k;

class a$d extends o {

    a$c h;
    j i;
    i j;
    boolean k;
    String l;
    boolean m;
    boolean n;
    k o;

    public a$d(a$c p0, k p1, i p2, j p3, boolean p4, boolean p5, boolean p6) {
        super(o$e.Z);
        this.o = p1;
        this.h = p0;
        this.j = p2;
        this.i = p3;
        this.k = p4;
        this.m = p5;
        this.n = p6;
        return;
    }

    public Object g(Object[] p0) {
        Void var1 = this.w(p0);
        return var1;
    }

    public void q(Object p0) {
        this.x(p0);
        return;
    }

    public Void w(Void[] p0) {
        if (this.m == null || this.m == 0) {
            // jump to target [offset 20]
        }
        boolean var4 = e0.U(this.i);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 12]
        }
        String var8 = this.i.v0();
        this.l = var8;
        if (this.n == null || this.n == 0) {
            // jump to target [offset 31]
        }
        boolean var13 = this.i.isDirectory();
        if (var13 == null || var13 == 0) {
            // jump to target [offset 18]
        }
        boolean var17 = e0.U(this.i);
        if (var17 == null || var17 == 0) {
            // jump to target [offset 15]
        }
        this.i.X0(this.k);
        long var22 = this.k.i();
        return 0;
    }

    public void x(Void p0) {
        String var1 = this.i.H();
        String var2 = this.h.B();
        boolean var3 = var1.equals(var2);
        if (var3 == null || var3 == 0) {
            // jump to target [offset 35]
        }
        if (this.m == null || this.m == 0) {
            // jump to target [offset 13]
        }
        TextView var10 = a$c.m(this.h);
        var10.setText(this.l);
        if (this.n == null || this.n == 0) {
            // jump to target [offset 16]
        }
        a$c.n(this.h, this.i);
        a$c.o(this.h, this.i);
        return;
    }
}
