// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.file.g$c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import android.app.Activity;
import ax.q7.o;
import ax.q9.a;

class g$c extends o {

    Activity h;
    a i;
    String j;
    final g k;

    public g$c(g p0, Activity p1, String p2, a p3) {
        this.k = p0;
        super(o$e.X);
        this.j = p2;
        this.i = p3;
        this.h = p1;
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
        Integer var1 = Integer.valueOf(-2);
        if (this.i == null || this.i == 0) {
            // jump to target [offset 13]
        }
        a var5 = g.w0(this.i);
        if (this.j == null || this.j == 0) {
            // jump to target [offset 219]
        }
        a var9 = g.v0(this.j);
        if (this.i == null || this.i == 0) {
            // jump to target [offset 42]
        }
        String var13 = this.i.i();
        if (var13 == null || var13 == 0) {
            // jump to target [offset 36]
        }
        boolean var17 = this.i.a();
        if (var17 == null || var17 == 0) {
            // jump to target [offset 28]
        }
        d var21 = var9.c();
        Context var22 = this.k.p();
        g$a var23 = g.A0(var22);
        int var24 = this.k.t();
        var23.u(var24, this.i);
        return var1;
        b var27 = var9.b();
        c var28 = var27.a();
        Context var29 = this.k.p();
        SharedPreferences var30 = var29.getSharedPreferences("DropboxPrefs", 0);
        g1 var31 = new g1(i.V0);
        int var32 = this.k.t();
        String var33 = g.n0(var30, var31, var32);
        StringBuilder var34 = new StringBuilder("app_rootspaceid_");
        int var35 = this.k.t();
        StringBuilder var36 = var34.append(var35);
        String var37 = var34.toString();
        String var38 = var30.getString(var37, 0);
        c var39 = var28.d();
        if (var39 == null || var39 == 0) {
            // jump to target [offset 10]
        }
        c var43 = var28.d();
        String var44 = var43.b();
        String var45 = var28.b();
        StringBuilder var46 = new StringBuilder("version_");
        int var47 = this.k.t();
        StringBuilder var48 = var46.append(var47);
        String var49 = var46.toString();
        int var50 = var30.getInt(var49, 0);
        if (var50 < 4) {
            // jump to target [offset 14]
        }
        boolean var54 = v.j(var33, var45);
        if (var54 == null || var54 == 0) {
            // jump to target [offset 8]
        }
        boolean var58 = v.j(var38, var44);
        if (var58 != null && var58 != 0) {
            // jump to target [offset 39]
        }
        f var62 = var28.c();
        String var63 = var62.a();
        String var64 = var28.a();
        Context var65 = this.k.p();
        g$a var66 = g.A0(var65);
        int var67 = this.k.t();
        var66.v(var67, var64, var63, var45, var44, this.j, this.i);
        this.k.I0(var44);
        this.k.H0(var9);
        Integer var71 = Integer.valueOf(0);
        return var71;
        return var1;
        var71.printStackTrace();
        Integer var75 = Integer.valueOf(-1);
        return var75;
        var75.printStackTrace();
        return var1;
    }

    public void x(Integer p0) {
        int var1 = p0.intValue();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 9]
        }
        g.o0(this.k, 1);
        return;
        int var7 = this.k.intValue();
        if (var7 != -1) {
            // jump to target [offset 8]
        }
        g.o0(this.k, 0);
        return;
        int var13 = this.k.intValue();
        if (var13 != -2) {
            // jump to target [offset 32]
        }
        if (this.h != null && this.h != 0) {
            // jump to target [offset 6]
        }
        g.o0(this.k, 0);
        return;
        boolean var22 = g.r0(this.h);
        boolean var23 = g.q0(this.k, var22);
        boolean var24 = g.p0(this.k);
        if (var24 != null && var24 != 0) {
            // jump to target [offset 7]
        }
        g.o0(this.k, 0);
        return;
    }
}
