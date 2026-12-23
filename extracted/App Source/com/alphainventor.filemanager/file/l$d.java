// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.file.l$d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import android.content.Context;
import ax.ts.e;
import javax.net.ssl.SSLContext;

class l$d extends ax.q7.o {

    c$a h;
    String i;
    int j;
    String k;
    String l;
    boolean m;
    boolean n;
    boolean o;
    e p;
    boolean q;
    String r;
    String s;
    l t;
    ax.u6.o u;
    String v;
    boolean w;
    Context x;

    public l$d(Context p0, ax.u6.o p1, c$a p2) {
        super(o$e.X);
        this.x = p0;
        this.h = p2;
        this.q = true;
        this.u = p1;
        this.E(p1);
        return;
    }

    public l$d(Context p0, l p1, int p2, c$a p3) {
        super(o$e.X);
        this.x = p0;
        this.t = p1;
        this.h = p3;
        this.q = false;
        l$g var1 = l.E0(p0);
        ax.u6.o var2 = var1.p(p2);
        if (var2 != null) {
            this.E(var2);
            return;
        }
        String var3 = d.c(p2, "No remote info for index : ");
        g.l(var3);
        throw 0;
    }

    private SSLContext A() {
        SSLContext var1 = SSLContext.getInstance("TLSv1.2");
        X509TrustManager var2 = f.a();
        new TrustManager[1][0] = var2;
        var1.init(null, new TrustManager[1], null);
        return var1;
        var3.printStackTrace();
        return null;
        var4.printStackTrace();
        return null;
    }

    private void E(ax.u6.o p0) {
        String var1 = p0.d();
        this.i = var1;
        int var2 = p0.h();
        this.j = var2;
        String var3 = p0.k();
        this.k = var3;
        String var4 = p0.g();
        this.l = var4;
        String var5 = p0.f();
        this.r = var5;
        boolean var6 = p0.m();
        this.m = var6;
        boolean var7 = p0.o();
        this.n = var7;
        boolean var8 = p0.n();
        this.o = var8;
        String var9 = p0.a();
        this.s = var9;
        return;
    }

    private boolean w(boolean p0, boolean p1) {
        String var1 = System.setProperty("org.apache.commons.net.ftp.systemType.default", "UNKNOWN_SYSTEM_TYPE");
        if (!p0) {
            l$i var2 = new l$i();
            this.p = var2;
        } else {
            l.F0(this.x);
            SSLContext var3 = this.A();
            if (var3 != null) {
                l$j var4 = new l$j(this.o, var3, this.j);
                this.p = var4;
            } else {
                l$j var5 = new l$j(this.o, this.j);
                X509TrustManager var6 = f.a();
                var5.S1(var6);
                this.p = var5;
            }
        }
        var5.n0(false);
        t var7 = new t();
        this.p.B1(var7);
        if (this.s == null) {
            String var8 = f.a();
            if (var8 != null) {
                this.p.m0(var8);
            }
        } else {
            this.p.m0(this.s);
            boolean var9 = "UTF8".equals(this.s);
            if (!var9) {
                boolean var10 = "UTF-8".equals(this.s);
                if (var10) {
                } else {
                    continue;
                }
            }
        }
        if (0 != 0) {
            boolean var11 = v.G(this.k);
            if (var11) {
                boolean var12 = v.G(this.l);
                if (var12) {
                } else {
                }
            }
        }
        if (0 != 0) {
            if (0 == 0) {
                this.p.x1(true);
            }
        }
        this.p.x(15000);
        this.p.z(15000);
        this.p.y1(30000);
        InetAddress[] var13 = InetAddress.getAllByName(this.i);
        if (var13 != null) {
            if (var13.length > 1) {
                if ((var13[0] instanceof Inet6Address)) {
                    if (0 >= var13.length) { break; }
                    if ((var13[0] instanceof Inet4Address)) {
                    }
                    continue;
                } else {
                    if (0 != 0) {
                        this.p.n(null, this.j);
                    } else {
                        this.p.m(this.i, this.j);
                    }
                    int var15 = this.p.R();
                    boolean var16 = q.c(var15);
                    if (!var16) {
                        StringBuilder var17 = new StringBuilder();
                        var17.append("connect error : ");
                        String var18 = this.p.S();
                        var17.append(var18);
                        String var19 = var17.toString();
                        this.v = var19;
                        this.p.o();
                        return false;
                    }
                    boolean var20 = this.p.m1(this.k, this.l);
                    if (!var20) {
                        StringBuilder var21 = new StringBuilder();
                        var21.append("login error : ");
                        String var22 = this.p.S();
                        var21.append(var22);
                        String var23 = var21.toString();
                        this.v = var23;
                        l.o0(this.p);
                        return false;
                    } else {
                        if (0 != 0) {
                            if (0 != 0) { break; }
                        }
                        if (1 != 0) {
                            if (0 != 0) {
                                this.p.g();
                            }
                            boolean var26 = this.p.Z0("UTF8");
                            if (!var26) {
                                boolean var27 = this.p.Z0("UTF-8");
                                if (var27) { break; }
                                if (1 == 0) { break; }
                            }
                            int var28 = this.p.l0("OPTS", "UTF8 ON");
                        }
                        boolean var29 = this.p.z1(2);
                        if (var29) {
                            this.p.b(2);
                        } else {
                            this.p.b(0);
                        }
                        if (this.m) {
                            this.p.F0();
                        } else {
                            this.p.G0();
                        }
                        if (p0) {
                            this.p.L1(0L, this.p);
                            this.p.M1("P");
                        }
                        if (this.h != null) {
                            if (this.t != null) {
                                if (this.r != null) { break; }
                                String var30 = this.p.r1();
                                this.r = var30;
                                if (var30 == null) { break; }
                                String var31 = var30.trim();
                                this.r = var31;
                                boolean var32 = h1.C(var31);
                                if (var32) { break; }
                                String var33 = this.D(this.r);
                                this.r = var33;
                                boolean var34 = h1.C(var33);
                                if (var34) { break; }
                                String var35 = h1.T(this.r);
                                this.r = var35;
                                boolean var36 = h1.C(var35);
                                if (var36) { break; }
                                b var37 = c.h();
                                b var38 = var37.c("INVALID FTP INITIAL PATH");
                                b var39 = var38.g(this.r);
                                var39.h();
                                this.r = null;
                            }
                        }
                        if (p1) {
                            i[] var40 = this.p.j1();
                            int var41 = this.p.R();
                            boolean var42 = q.c(var41);
                            if (!var42) {
                                StringBuilder var43 = new StringBuilder();
                                var43.append("list error : ");
                                String var44 = this.p.S();
                                var43.append(var44);
                                String var45 = var43.toString();
                                this.v = var45;
                                l.o0(this.p);
                                return false;
                            }
                        }
                        if (this.t != null) {
                            String var46 = this.p.Y0();
                            String var47 = this.p.e();
                            this.t.P0(this.r);
                            this.t.O0(this.p);
                            this.t.y0(var47, var46);
                        }
                        if (this.q) {
                            l.o0(this.p);
                        }
                        return true;
                    }
                    StringBuilder var48 = new StringBuilder("exception error 2 : ");
                    String var49 = var24.getMessage();
                    var48.append(var49);
                    String var50 = var48.toString();
                    this.v = var50;
                    var24.printStackTrace();
                    l.o0(this.p);
                    return false;
                }
            }
        }
        boolean var51 = d.f(var14);
        if (var51) {
            this.w = true;
        }
        StringBuilder var52 = new StringBuilder("exception error 1 : ");
        String var53 = var14.getMessage();
        var52.append(var53);
        String var54 = var52.toString();
        this.v = var54;
        var14.printStackTrace();
        return false;
    }

    public boolean B() {
        return this.w;
    }

    public void C(Boolean p0) {
        if (this.h != null) {
            boolean var1 = p0.booleanValue();
            if (var1) {
                if (this.t != null) {
                    int var2 = this.t.t();
                    boolean var3 = l.I0(var2);
                    if (var3) {
                        l$g var4 = l.E0(this.x);
                        int var5 = this.t.t();
                        var4.y(var5);
                    }
                }
                boolean var6 = TextUtils.isEmpty(this.r);
                if (!var6) {
                    String var7 = h1.V(this.r);
                    this.r = var7;
                }
                boolean var8 = p0.booleanValue();
                this.h.W(var8, this.r);
                return;
            }
            if (this.t != null) {
                int var9 = this.t.t();
                boolean var10 = l.I0(var9);
                if (var10) {
                    l$g var11 = l.E0(this.x);
                    int var12 = this.t.t();
                    var11.r(var12);
                }
            }
            boolean var13 = p0.booleanValue();
            this.h.W(var13, this.v);
        }
        return;
    }

    public String D(String p0) {
        int var1 = p0.indexOf("\"");
        if (var1 < 0) {
        } else {
            StringBuilder var2 = new StringBuilder();
            int var3 = p0.length();
            if ((var1 + 1) < var3) {
                char var4 = p0.charAt((var1 + 1));
                if (var4 == 34) {
                    if (0 != 0) {
                        var2.append(var4);
                    } else {
                        if (0 != 0) {
                            String var5 = var2.toString();
                            return var5;
                        }
                        var2.append(var4);
                    }
                }
                continue;
            }
            if (0 != 0) {
                String var6 = var2.toString();
            }
        }
        return var6;
    }

    public Object g(Object[] p0) {
        Boolean var1 = this.x(p0);
        return var1;
    }

    public void q(Object p0) {
        this.C(p0);
        return;
    }

    public void r() {
        if (this.h != null) {
            this.h.H();
        }
        return;
    }

    public Boolean x(Object[] p0) {
        if (this.t != null) {
            this.t.i();
        }
        if (this.q) {
            if (!this.n) {
                boolean var1 = this.w(true, true);
                if (var1) {
                    if (this.u != null) {
                        Logger var2 = l.p0();
                        var2.fine("FTPS detected!!!");
                        this.u.C(true);
                        if (this.t != null) {
                            this.t.j();
                        }
                        return Boolean.TRUE;
                    } else {
                        Logger var4 = l.p0();
                        var4.fine("FTPS not detected, try FTP");
                        boolean var5 = this.w(this.n, false);
                        Boolean var6 = Boolean.valueOf(var5);
                        if (this.t != null) {
                            this.t.j();
                        }
                        return var6;
                    }
                }
            }
        }
        if (this.t != null) {
            this.t.j();
        }
        throw var3;
    }

    public String y() {
        return this.v;
    }

    public e z() {
        return this.p;
    }
}
