// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        if (this.i != null) {
            a var2 = g.w0(this.i);
        } else {
            if (this.j != null) {
                a var5 = g.v0(this.j);
                if (this.i != null) {
                    String var6 = this.i.i();
                    if (var6 != null) {
                        boolean var7 = this.i.a();
                        if (var7) {
                            d var8 = var5.c();
                            Context var9 = this.k.p();
                            g$a var10 = g.A0(var9);
                            int var11 = this.k.t();
                            var10.u(var11, this.i);
                            return var1;
                        }
                    }
                }
                b var12 = var5.b();
                c var13 = var12.a();
                Context var14 = this.k.p();
                SharedPreferences var15 = var14.getSharedPreferences("DropboxPrefs", 0);
                g1 var16 = new g1(i.V0);
                int var17 = this.k.t();
                String var18 = g.n0(var15, var16, var17);
                StringBuilder var19 = new StringBuilder("app_rootspaceid_");
                int var20 = this.k.t();
                var19.append(var20);
                String var21 = var19.toString();
                String var22 = var15.getString(var21, null);
                c var23 = var13.d();
                if (var23 != null) {
                    c var24 = var13.d();
                    String var25 = var24.b();
                }
                String var26 = var13.b();
                StringBuilder var27 = new StringBuilder("version_");
                int var28 = this.k.t();
                var27.append(var28);
                String var29 = var27.toString();
                int var30 = var15.getInt(var29, 0);
                if (var30 >= 4) {
                    boolean var31 = v.j(var18, var26);
                    if (var31) {
                        boolean var32 = v.j(var22, var25);
                        if (var32) { break; }
                    }
                }
                f var33 = var13.c();
                String var34 = var33.a();
                String var35 = var13.a();
                Context var36 = this.k.p();
                g$a var37 = g.A0(var36);
                int var38 = this.k.t();
                var37.v(var38, var35, var34, var26, var25, this.j, this.i);
                this.k.I0(var25);
                this.k.H0(var5);
                Integer var39 = Integer.valueOf(0);
                return var39;
            }
            return var1;
            var3.printStackTrace();
            Integer var40 = Integer.valueOf(-1);
            return var40;
        }
        var4.printStackTrace();
        return var1;
    }

    public void x(Integer p0) {
        int var1 = p0.intValue();
        if (var1 == 0) {
            g.o0(this.k, true);
            return;
        }
        int var2 = p0.intValue();
        if (var2 == -1) {
            g.o0(this.k, false);
            return;
        }
        int var3 = p0.intValue();
        if (var3 == -2) {
            if (this.h == null) {
                g.o0(this.k, false);
                return;
            }
            boolean var4 = g.r0(this.h);
            boolean var5 = g.q0(this.k, var4);
            boolean var6 = g.p0(this.k);
            if (!var6) {
                g.o0(this.k, false);
            }
        }
        return;
    }
}
