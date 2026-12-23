// ByteLab JavaBackend — PRE-LOADED DISK STREAM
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
        if (this.j != null && this.j != 0) {
            // jump to target [offset 8]
        }
        Integer var4 = Integer.valueOf(-1);
        return var4;
        a var6 = g.w0(this.j);
        b var7 = var6.b();
        c var8 = var7.a();
        f var9 = var8.c();
        String var10 = var9.a();
        String var11 = var8.a();
        String var12 = var8.b();
        if (this.i == null || this.i == 0) {
            // jump to target [offset 49]
        }
        c var16 = var8.d();
        if (var16 == null || var16 == 0) {
            // jump to target [offset 43]
        }
        c var20 = var8.d();
        String var21 = var20.b();
        c var22 = var8.d();
        String var23 = var22.a();
        boolean var24 = TextUtils.isEmpty(var21);
        if (var24 != null && var24 != 0) {
            // jump to target [offset 21]
        }
        boolean var28 = TextUtils.isEmpty(var23);
        if (var28 != null && var28 != 0) {
            // jump to target [offset 15]
        }
        boolean var32 = var21.equals(var23);
        if (var32 != null && var32 != 0) {
            // jump to target [offset 9]
        }
        g$a var36 = g.A0(this.k);
        if (this.l == null || this.l == 0) {
            // jump to target [offset 8]
        }
        int var40 = this.l.t();
        int var41 = var36.s();
        int var42 = var36.r(var11, var10);
        if (var42 < 0) {
            // jump to target [offset -10]
        }
        var36.v(var40, var11, var10, var10, var10, 0, this.j);
        this.m = var40;
        if (this.i == null || this.i == 0) {
            // jump to target [offset 10]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 8]
        }
        Integer var54 = Integer.valueOf(-2);
        return var54;
        if (this.l == null || this.l == 0) {
            // jump to target [offset 10]
        }
        this.l.I0(var10);
        this.l.H0(var6);
        Integer var61 = Integer.valueOf(0);
        return var61;
    }

    public void x(Integer p0) {
        int var1 = p0.intValue();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 22]
        }
        if (this.h == null || this.h == 0) {
            // jump to target [offset 6]
        }
        this.h.W(1, 0);
        if (this.i == null || this.i == 0) {
            // jump to target [offset 70]
        }
        this.i.a(i.V0, this.m);
        return;
        int var14 = this.i.intValue();
        if (var14 != -2) {
            // jump to target [offset 34]
        }
        this.i.d(i.V0, this.m, this.m);
        return;
        if (this.h == null || this.h == 0) {
            // jump to target [offset 5]
        }
        this.h.W(0, this.m);
        if (this.i == null || this.i == 0) {
            // jump to target [offset 32]
        }
        this.i.c(i.V0, 0, 0, 0, 0);
        if (this.h == null || this.h == 0) {
            // jump to target [offset 5]
        }
        this.h.W(0, this.m);
        if (this.i == null || this.i == 0) {
            // jump to target [offset 11]
        }
        this.i.c(i.V0, 0, 0, 0, 0);
        return;
    }
}
