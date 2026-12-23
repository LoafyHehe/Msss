// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        this.k = false;
        this.l = null;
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
        this.m = var21;
        d.c(var21);
        return -2;
        var23.printStackTrace();
        this.m = var23;
        String var27 = var23.getMessage();
        boolean var28 = "NetworkError".equals(var27);
        if (var28) {
            return -9;
        }
        b var29 = c.h();
        b var30 = var29.f();
        b var31 = var30.d("!!GoogleDriveAuth 5!!");
        b var32 = var31.l(var23);
        var32.h();
        if ((var23 instanceof b)) {
            a var33 = var23.a();
            if (var33 != null) {
                String var34 = var33.getMessage();
                boolean var35 = "UNREGISTERED_ON_API_CONSOLE".equals(var34);
                if (var35) {
                    Context var36 = this.n.p();
                    boolean var37 = v.J(var36);
                    if (!var37) {
                    }
                }
            }
        }
        return -8;
        b var38 = c.h();
        b var39 = var38.f();
        b var40 = var39.d("!!GoogleDriveAuth 4!!");
        b var41 = var40.l(var24);
        var41.h();
        return -5;
        var25.printStackTrace();
        Context var42 = this.n.p();
        a var43 = new a(var42);
        Account[] var44 = var43.b();
        if (var44 != null) {
            if (var44.length > 0) {
                Account var45 = var43.a(this.i);
                if (var45 == null) {
                    Logger var46 = m.q0();
                    StringBuilder var47 = new StringBuilder("Google Account '");
                    var47.append(this.i);
                    var47.append("' is not found in the device");
                    String var48 = var47.toString();
                    var46.severe(var48);
                    b var49 = c.h();
                    b var50 = var49.f();
                    b var51 = var50.d("!!GoogleDriveAuth 1!!");
                    b var52 = var51.l(var25);
                    var52.h();
                    return -3;
                }
                b var53 = c.q("!!GoogleDriveAuth 2!!");
                StringBuilder var54 = new StringBuilder("ex:");
                String var55 = var25.getMessage();
                var54.append(var55);
                var54.append(", account not null : ");
                if (this.i != null) {
                }
                var54.append(true);
                String var56 = var54.toString();
                b var57 = var53.g(var56);
                var57.h();
                return -6;
            }
        }
        b var58 = c.h();
        b var59 = var58.f();
        b var60 = var59.d("!!GoogleDriveAuth 3!!");
        b var61 = var60.l(var25);
        StringBuilder var62 = new StringBuilder("account not null : ");
        if (this.i != null) {
        }
        var62.append(true);
        String var63 = var62.toString();
        b var64 = var61.g(var63);
        var64.h();
        return -4;
        var26.printStackTrace();
        Intent var65 = var26.c();
        this.l = var65;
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
        int var1 = this.w();
        if (var1 != -6) {
            if (var1 != -3) {
                if (var1 != -4) { break; }
            }
        }
        Thread.sleep(500L, r6);
        int var3 = this.w();
        if (var3 == 0) {
            b var4 = c.h();
            b var5 = var4.f();
            b var6 = var5.d("GoogleDriveAuth RETRY SUCCESS");
            StringBuilder var7 = new StringBuilder("result:");
            var7.append(var1);
            var7.append(",acocunt not null:");
            if (this.i != null) {
            }
            var7.append(true);
            String var8 = var7.toString();
            b var9 = var6.g(var8);
            var9.h();
        } else {
            if (var1 == -6) {
                if (var3 == -6) {
                    b var10 = c.h();
                    b var11 = var10.f();
                    b var12 = var11.d("GoogleDriveAuth RETRY FAILURE");
                    StringBuilder var13 = new StringBuilder("acocunt not null:");
                    if (this.i != null) {
                    }
                    var13.append(true);
                    String var14 = var13.toString();
                    b var15 = var12.g(var14);
                    var15.h();
                }
            }
        }
        if (var3 != -3) {
            if (var3 != -4) { break; }
        }
        boolean var16 = t.k0();
        if (!var16) {
        } else {
        }
        Integer var17 = Integer.valueOf(var3);
        this.n.j();
        return var17;
        this.n.j();
        throw var2;
    }

    public void y(Integer p0) {
        if (this.k) {
            if (this.j != null) {
                this.j.kb();
            }
        }
        int var1 = p0.intValue();
        if (var1 == 0) {
            boolean var2 = m.r0(this.n, true);
            this.h.W(true, null);
            return;
        }
        boolean var3 = m.r0(this.n, false);
        int var4 = p0.intValue();
        if (var4 == -1) {
            this.h.W(false, this.l);
            return;
        }
        int var5 = p0.intValue();
        if (var5 == -2) {
            this.h.W(false, this.m);
            return;
        }
        int var6 = p0.intValue();
        if (var6 == -3) {
            Context var7 = this.n.p();
            new Object[1][0] = this.i;
            String var8 = var7.getString(2131952092, new Object[1]);
            this.h.W(false, var8);
            return;
        }
        int var9 = p0.intValue();
        if (var9 != -4) {
            int var10 = p0.intValue();
            if (var10 != -5) {
                int var11 = p0.intValue();
                if (var11 == -6) {
                } else {
                    int var12 = p0.intValue();
                    if (var12 == -7) {
                        m$f var13 = new m$f(this.i);
                        this.h.W(false, var13);
                        return;
                    }
                    int var14 = p0.intValue();
                    if (var14 == -8) {
                        StringBuilder var15 = new StringBuilder();
                        Context var16 = this.n.p();
                        new Object[1][0] = i.W0;
                        String var17 = var16.getString(2131952340, new Object[1]);
                        var15.append(var17);
                        var15.append(" : THIS APP IS NOT GENUINE");
                        String var18 = var15.toString();
                        this.h.W(false, var18);
                        return;
                    }
                    int var19 = p0.intValue();
                    if (var19 == -9) {
                        Context var20 = this.n.p();
                        String var21 = var20.getString(2131951955);
                        this.h.W(false, var21);
                        return;
                    }
                    this.h.W(false, this.m);
                    return;
                }
            }
        }
        Context var22 = this.n.p();
        String var23 = var22.getString(2131951802);
        this.h.W(false, var23);
        return;
    }
}
