// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.file.m$e (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import android.content.Intent;
import ax.df.r;
import ax.q7.o;
import ax.y6.g0;

class m$e extends o {

    private c$a h;
    String i;
    g0 j;
    boolean k;
    private Intent l;
    private Throwable m;
    final m n;

    public m$e(m p0, g0 p1, String p2, c$a p3) {
        this.n = p0;
        super(o$e.X);
        this.i = p2;
        this.h = p3;
        this.j = p1;
        this.k = 0;
        this.l = 0;
        return;
    }

    private int w() {
        ArrayList var1 = new ArrayList();
        boolean var2 = var1.add("https://www.googleapis.com/auth/drive");
        Context var3 = this.n.p();
        a var4 = a.e(var3, var1);
        a var5 = var4.d(this.i);
        e var6 = new e();
        a var7 = new a();
        r var8 = this.z(var4);
        a$b var9 = new a$b(var6, var7, var8);
        Context var10 = this.n.p();
        String var11 = var10.getString(2131951672);
        a$b var12 = var9.j(var11);
        a var13 = var12.h();
        a var14 = m.o0(this.n, var13);
        a var15 = m.n0(this.n);
        a$c var16 = var15.n();
        a$c$c var17 = var16.d("root");
        Object var18 = var17.execute();
        String var19 = var18.m();
        String var20 = m.p0(this.n, var19);
        return 0;
        this.m = 0;
        d.c(0);
        return -2;
        0.printStackTrace();
        this.m = 0;
        String var27 = 0.getMessage();
        boolean var28 = "NetworkError".equals(var27);
        if (var28 == null || var28 == 0) {
            // jump to target [offset 5]
        }
        return -9;
        b var33 = c.h();
        b var34 = var33.f();
        b var35 = var34.d("!!GoogleDriveAuth 5!!");
        b var36 = var35.l(0);
        var36.h();
        if ((0 instanceof b) == null || (0 instanceof b) == 0) {
            // jump to target [offset 35]
        }
        a var41 = 0.a();
        if (var41 == null || var41 == 0) {
            // jump to target [offset 27]
        }
        String var45 = var41.getMessage();
        boolean var46 = "UNREGISTERED_ON_API_CONSOLE".equals(var45);
        if (var46 == null || var46 == 0) {
            // jump to target [offset 15]
        }
        Context var50 = this.n.p();
        boolean var51 = v.J(var50);
        if (var51 != null && var51 != 0) {
            // jump to target [offset 3]
        }
        return -8;
        b var56 = c.h();
        b var57 = var56.f();
        b var58 = var57.d("!!GoogleDriveAuth 4!!");
        b var59 = var58.l(-8);
        var59.h();
        return -5;
        -5.printStackTrace();
        Context var63 = this.n.p();
        a var64 = new a(var63);
        Account[] var65 = var64.b();
        if (var65 == null || var65 == 0) {
            // jump to target [offset 110]
        }
        if (var65 <= 0) {
            // jump to target [offset 107]
        }
        Account var72 = var64.a(this.i);
        if (var72 != null && var72 != 0) {
            // jump to target [offset 53]
        }
        Logger var76 = m.q0();
        StringBuilder var77 = new StringBuilder("Google Account '");
        StringBuilder var78 = var77.append(this.i);
        StringBuilder var79 = var77.append("' is not found in the device");
        String var80 = var77.toString();
        var76.severe(var80);
        b var82 = c.h();
        b var83 = var82.f();
        b var84 = var83.d("!!GoogleDriveAuth 1!!");
        b var85 = var84.l(-5);
        var85.h();
        return -3;
        b var88 = c.q("!!GoogleDriveAuth 2!!");
        StringBuilder var89 = new StringBuilder("ex:");
        String var90 = -3.getMessage();
        StringBuilder var91 = var89.append(var90);
        StringBuilder var92 = var89.append(", account not null : ");
        if (this.i == null || this.i == 0) {
            // jump to target [offset 3]
        }
        StringBuilder var96 = var89.append(1);
        String var97 = var89.toString();
        b var98 = var88.g(var97);
        var98.h();
        return -6;
        b var101 = c.h();
        b var102 = var101.f();
        b var103 = var102.d("!!GoogleDriveAuth 3!!");
        b var104 = var103.l(-6);
        StringBuilder var105 = new StringBuilder("account not null : ");
        if (this.i == null || this.i == 0) {
            // jump to target [offset 3]
        }
        StringBuilder var109 = var105.append(1);
        String var110 = var105.toString();
        b var111 = var104.g(var110);
        var111.h();
        return -4;
        -4.printStackTrace();
        Intent var115 = -4.c();
        this.l = var115;
        return -1;
    }

    private r z(r p0) {
        m$e$a var1 = new m$e$a(this, p0);
        return var1;
    }

    public Object g(Object[] p0) {
        Integer var1 = this.x(p0);
        return var1;
    }

    public void q(Object p0) {
        this.y(p0);
        return;
    }

    public Integer x(Object[] p0) {
        this.n.i();
        int var2 = this.w();
        if (var2 == -6) {
            // jump to target [offset 6]
        }
        if (var2 == -3) {
            // jump to target [offset 4]
        }
        if (var2 != -4) {
            // jump to target [offset 122]
        }
        Thread.sleep(500L, r6);
        int var13 = this.w();
        if (var13 != null && var13 != 0) {
            // jump to target [offset 49]
        }
        b var17 = c.h();
        b var18 = var17.f();
        b var19 = var18.d("GoogleDriveAuth RETRY SUCCESS");
        StringBuilder var20 = new StringBuilder("result:");
        StringBuilder var21 = var20.append(var2);
        StringBuilder var22 = var20.append(",acocunt not null:");
        if (this.i == null || this.i == 0) {
            // jump to target [offset 3]
        }
        StringBuilder var26 = var20.append(1);
        String var27 = var20.toString();
        b var28 = var19.g(var27);
        var28.h();
        if (var2 != var20) {
            // jump to target [offset 42]
        }
        if (var13 != var20) {
            // jump to target [offset 40]
        }
        b var36 = c.h();
        b var37 = var36.f();
        b var38 = var37.d("GoogleDriveAuth RETRY FAILURE");
        StringBuilder var39 = new StringBuilder(var28);
        if (this.i == null || this.i == 0) {
            // jump to target [offset 3]
        }
        StringBuilder var43 = var39.append(1);
        String var44 = var39.toString();
        b var45 = var38.g(var44);
        var45.h();
        if (var13 == -3) {
            // jump to target [offset 4]
        }
        if (var13 != -4) {
            // jump to target [offset 11]
        }
        boolean var53 = t.k0();
        if (var53 != null && var53 != 0) {
            // jump to target [offset 5]
        }
        Integer var57 = Integer.valueOf(var13);
        this.n.j();
        return var57;
        this.n.j();
        throw var57;
    }

    public void y(Integer p0) {
        if (this.k == null || this.k == 0) {
            // jump to target [offset 9]
        }
        if (this.j == null || this.j == 0) {
            // jump to target [offset 5]
        }
        this.j.kb();
        int var8 = p0.intValue();
        if (var8 != null && var8 != 0) {
            // jump to target [offset 12]
        }
        boolean var12 = m.r0(this.n, 1);
        this.h.W(1, 0);
        return;
        boolean var15 = m.r0(this.n, 0);
        int var16 = this.h.intValue();
        if (var16 != -1) {
            // jump to target [offset 10]
        }
        this.h.W(0, this.l);
        return;
        int var22 = this.h.intValue();
        if (var22 != -2) {
            // jump to target [offset 10]
        }
        this.h.W(0, this.m);
        return;
        int var28 = this.h.intValue();
        if (var28 != -3) {
            // jump to target [offset 27]
        }
        Context var32 = this.n.p();
        new Object[1][0] = this.i;
        String var34 = var32.getString(2131952092, new Object[1]);
        this.h.W(0, var34);
        return;
        int var37 = var34.intValue();
        if (var37 == -4) {
            // jump to target [offset 121]
        }
        int var41 = var34.intValue();
        if (var41 == -5) {
            // jump to target [offset 114]
        }
        int var45 = var34.intValue();
        if (var45 != -6) {
            // jump to target [offset 3]
        }
        int var49 = var34.intValue();
        if (var49 != -7) {
            // jump to target [offset 15]
        }
        m$f var53 = new m$f(this.i);
        this.h.W(0, var53);
        return;
        int var56 = var53.intValue();
        if (var56 != -8) {
            // jump to target [offset 44]
        }
        StringBuilder var60 = new StringBuilder();
        Context var61 = this.n.p();
        new Object[new Object[1]][0] = i.W0;
        String var63 = var61.getString(2131952340, new Object[new Object[1]]);
        StringBuilder var64 = var60.append(var63);
        StringBuilder var65 = var60.append(" : THIS APP IS NOT GENUINE");
        String var66 = var60.toString();
        this.h.W(0, var66);
        return;
        int var69 = var66.intValue();
        if (var69 != -9) {
            // jump to target [offset 21]
        }
        Context var73 = this.n.p();
        String var74 = var73.getString(2131951955);
        this.h.W(0, var74);
        return;
        this.h.W(0, this.m);
        return;
        Context var79 = this.n.p();
        String var80 = var79.getString(2131951802);
        this.h.W(0, var80);
        return;
    }
}
