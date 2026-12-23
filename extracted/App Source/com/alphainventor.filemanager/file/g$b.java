// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.file.g$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import android.content.Context;
import ax.c7.k;
import ax.q7.o;
import ax.q9.a;

class g$b extends o {

    private c$a h;
    k i;
    a j;
    Context k;
    g l;
    int m;

    public g$b(Context p0, k p1, a p2) {
        super(o$e.X);
        this.k = p0;
        this.i = p1;
        this.j = p2;
        return;
    }

    public g$b(Context p0, g p1, c$a p2, a p3) {
        super(o$e.X);
        this.k = p0;
        this.h = p2;
        this.j = p3;
        this.l = p1;
        return;
    }

    public Object g(Object[] p0) {
        Integer var1 = this.w(p0);
        return var1;
    }

    public void q(Object p0) {
        this.x(p0);
        return;
    }

    public Integer w(Void[] p0) {
        if (this.j == null) {
            Integer var1 = Integer.valueOf(-1);
            return var1;
        }
        a var2 = g.w0(this.j);
        b var3 = var2.b();
        c var4 = var3.a();
        f var5 = var4.c();
        String var6 = var5.a();
        String var7 = var4.a();
        String var8 = var4.b();
        if (this.i != null) {
            c var9 = var4.d();
            if (var9 != null) {
                c var10 = var4.d();
                String var11 = var10.b();
                c var12 = var4.d();
                String var13 = var12.a();
                boolean var14 = TextUtils.isEmpty(var11);
                if (!var14) {
                    boolean var15 = TextUtils.isEmpty(var13);
                    if (!var15) {
                        boolean var16 = var11.equals(var13);
                        if (!var16) {
                        } else {
                            continue;
                        }
                    }
                }
            }
        }
        continue;
        g$a var17 = g.A0(this.k);
        if (this.l != null) {
            int var18 = this.l.t();
        } else {
            int var19 = var17.s();
            int var20 = var17.r(var7, var6);
            if (var20 < 0) { continue; }
            continue;
        }
        var17.v(var18, var7, var6, var8, null, null, this.j);
        this.m = var18;
        if (this.i != null) {
            if (0 != 0) {
                Integer var21 = Integer.valueOf(-2);
                return var21;
            }
        }
        if (this.l != null) {
            this.l.I0(null);
            this.l.H0(var2);
        }
        Integer var22 = Integer.valueOf(0);
        return var22;
    }

    public void x(Integer p0) {
        int var1 = p0.intValue();
        if (var1 == 0) {
            if (this.h != null) {
                this.h.W(true, null);
            }
            if (this.i == null) { break; }
            this.i.a(i.V0, this.m);
            return;
        }
        int var2 = p0.intValue();
        if (var2 == -2) {
            this.i.d(i.V0, this.m, null);
            return;
            if (this.h != null) {
                this.h.W(false, null);
            }
            if (this.i == null) { break; }
            this.i.c(i.V0, null, 0, null, null);
        } else {
            if (this.h != null) {
                this.h.W(false, null);
            }
            if (this.i != null) {
                this.i.c(i.V0, null, 0, null, null);
            }
        }
        return;
    }
}
