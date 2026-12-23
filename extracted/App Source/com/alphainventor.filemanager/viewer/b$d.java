// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.viewer.b$d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.viewer;

import ax.q7.o;

class b$d extends o {

    int h;
    final b i;

    public b$d(b p0, int p1) {
        this.i = p0;
        super(o$e.Z);
        this.h = p1;
        return;
    }

    private void w(int p0) {
        boolean var1 = this.isCancelled();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 3]
        }
        List var5 = b.H0(this.i);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 85]
        }
        boolean var9 = b.I0(this.i, p0);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 77]
        }
        Object var13 = var5.get(p0);
        boolean var14 = e0.U(var13);
        if (var14 != null && var14 != 0) {
            // jump to target [offset 10]
        }
        i var18 = var13.G();
        if (var18 != i.j1) {
            // jump to target [offset 57]
        }
        k var22 = b.J0(this.i);
        if (var22 == null || var22 == 0) {
            // jump to target [offset 13]
        }
        k var26 = b.J0(this.i);
        String var27 = var26.F(var13);
        b.e("what case is this?");
        String var29 = e0.d0(var13);
        if (var29 == null || var29 == 0) {
            // jump to target [offset 27]
        }
        f$g var33 = this.i.N();
        Context var34 = var33.a();
        File var35 = d.p(var34, var29);
        if (var35 != null && var35 != 0) {
            // jump to target [offset 11]
        }
        d var39 = b.K0(this.i);
        var39.z(var13);
        return;
    }

    public Object g(Object[] p0) {
        Void var1 = this.x(p0);
        return var1;
    }

    public Void x(Void[] p0) {
        boolean var1 = b.G0(this.i);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        this.w(this.h);
        this.w(this.h);
        this.w(this.h);
        this.w(this.h);
        return 0;
    }
}
