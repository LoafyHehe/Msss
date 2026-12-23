// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.file.s$g (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import ax.q7.o;

public class s$g extends o {

    s h;
    j i;
    s$f j;
    boolean k;
    k l;

    public s$g(k p0, j p1, boolean p2, s$f p3) {
        super(o$e.Z);
        this.l = p0;
        i var1 = p0.u();
        this.h = var1;
        this.i = p1;
        this.j = p3;
        this.k = p2;
        this.l.n0();
        return;
    }

    public Object g(Object[] p0) {
        Boolean var1 = this.w(p0);
        return var1;
    }

    public void q(Object p0) {
        this.x(p0);
        return;
    }

    public Boolean w(Void[] p0) {
        i var1 = this.i.G();
        boolean var2 = i.Y(var1);
        if (!var2) {
            i var3 = this.i.G();
            boolean var4 = i.Z(var3);
            if (var4) {
            } else {
            }
        }
        if (this.k) {
            if (1 != 0) {
                g var5 = g.h();
                boolean var6 = var5.n(this.i, true);
            } else {
                boolean var7 = this.h.v0(this.i);
                if (1 != 0) {
                    g var8 = g.h();
                    boolean var9 = var8.n(this.i, false);
                } else {
                }
                boolean var10 = this.h.M1(this.i);
                if (0 == 0) {
                    if (var10) {
                    } else {
                    }
                }
            }
        }
        boolean var11 = t.b2();
        if (var11) {
            boolean var12 = this.l.Y();
            if (var12) {
                this.l.n(null);
            }
        }
        Boolean var13 = Boolean.valueOf(false);
        return var13;
    }

    public void x(Boolean p0) {
        if (this.j != null) {
            boolean var1 = p0.booleanValue();
            if (var1) {
                this.j.b(this.k);
            } else {
                this.j.a();
            }
        }
        this.l.k0(true);
        return;
    }
}
