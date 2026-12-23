// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        if (var1) {
        } else {
            List var2 = b.H0(this.i);
            if (var2 != null) {
                boolean var3 = b.I0(this.i, p0);
                if (var3) {
                    Object var4 = var2.get(p0);
                    boolean var5 = e0.U(var4);
                    if (!var5) {
                        i var6 = var4.G();
                        if (var6 != i.j1) { break; }
                    }
                    k var7 = b.J0(this.i);
                    if (var7 != null) {
                        k var8 = b.J0(this.i);
                        String var9 = var8.F(var4);
                    } else {
                        b.e("what case is this?");
                        String var10 = e0.d0(var4);
                    }
                    if (var10 != null) {
                        f$g var11 = this.i.N();
                        Context var12 = var11.a();
                        File var13 = d.p(var12, var10);
                        if (var13 == null) {
                            d var14 = b.K0(this.i);
                            var14.z(var4);
                        }
                    }
                }
            }
        }
        return;
    }

    public Object g(Object[] p0) {
        Void var1 = this.x(p0);
        return var1;
    }

    public Void x(Void[] p0) {
        boolean var1 = b.G0(this.i);
        if (var1) {
            return null;
        }
        this.w((this.h + this.h));
        this.w((this.h + this.h));
        this.w((this.h + this.h));
        this.w((this.h + this.h));
        return null;
    }
}
