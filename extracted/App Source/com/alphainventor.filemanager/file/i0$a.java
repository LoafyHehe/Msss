// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.file.i0$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import android.content.Context;
import android.net.wifi.WifiManager;
import ax.ap.b;
import ax.jj.c;
import ax.ri.g;

class i0$a extends ax.q7.o {

    Context h;
    WifiManager i;
    String j;
    String k;
    int l;
    String m;
    String n;
    c$a o;
    i0 p;
    String q;
    String r;
    String s;

    public i0$a(Context p0, ax.u6.o p1, c$a p2) {
        super(o$e.X);
        this.h = p0;
        this.E(p1);
        this.o = p2;
        Context var1 = p0.getApplicationContext();
        Object var2 = var1.getSystemService("wifi");
        this.i = var2;
        return;
    }

    public i0$a(Context p0, i0 p1, c$a p2, int p3) {
        super(o$e.X);
        this.h = p0;
        this.p = p1;
        this.o = p2;
        i0$b var1 = i0.y0(p0);
        ax.u6.o var2 = var1.p(p3);
        this.E(var2);
        Context var3 = p0.getApplicationContext();
        Object var4 = var3.getSystemService("wifi");
        this.i = var4;
        return;
    }

    private b C(i0 p0, String p1, String p2) {
        if (this.i != null) {
            int var1 = this.i.getWifiState();
            if (var1 == 3) {
                DhcpInfo var2 = this.i.getDhcpInfo();
                if (var2 != null) {
                    if (var2.ipAddress != 0) {
                        boolean var3 = this.z(var2.dns1);
                        if (!var3) {
                        } else {
                        }
                    }
                }
            }
        }
        g.A(p1);
        b.l(true);
        boolean var4 = TextUtils.isEmpty(p2);
        if (var4) {
            b var5 = this.D(p1, true);
            return var5;
        }
        if (p0 != null) {
            boolean var6 = i0.p0(p0);
            if (var6) {
                String var7 = d.s(p1, ".", p2);
            } else {
                String var8 = d.s(p1, ".", p2);
            }
        }
        b var9 = this.D(p1, true);
        return var9;
        b var10 = this.D(var8, true);
        if (var9 != null) {
            boolean var11 = i0.p0(var9);
            i0.q0(var9, (var11 ^ 1));
        }
        return var10;
    }

    private b D(String p0, boolean p1) {
        b[] var1 = b.c(p0, p1);
        if (var1.length != 0) {
            if (var1.length > 1) {
                byte[] var2 = a.f(this.h);
                if (var2.length >= 4) {
                    if (var2[0] != 0) {
                        InetAddress var3 = InetAddress.getByAddress(var2);
                        boolean var4 = var3.isAnyLocalAddress();
                        if (!var4) {
                            boolean var5 = var3.isLoopbackAddress();
                            if (var5) {
                            } else {
                            }
                        }
                    }
                }
                if ((var1.length - 1) >= 0) {
                    if (var1[(var1.length - 1)] != null) {
                        Object var6 = var1[(var1.length - 1)].b();
                        if ((var6 instanceof Inet6Address)) {
                        } else {
                            Object var7 = var1[(var1.length - 1)].b();
                            if (0 == 0) {
                                if (!(var7 instanceof g)) { break; }
                                InetAddress var8 = var7.s();
                                boolean var9 = var8.isLoopbackAddress();
                                if (!var9) { break; }
                                boolean var10 = var8.isLinkLocalAddress();
                                if (!var10) { break; }
                                if (0 != 0) { break; }
                            }
                            if (0 != 0) {
                                if (!(var7 instanceof g)) { break; }
                                byte[] var11 = var7.h();
                                if (var11.length < 4) { break; }
                                if (var11[0] != var2[0]) { break; }
                                if (var11[1] != var2[1]) { break; }
                                if (var11[2] != var2[2]) { break; }
                                return var1[(var1.length - 1)];
                            }
                        }
                    }
                    continue;
                }
                if (0 != 0) {
                    return null;
                }
                if (0 != 0) {
                    return null;
                }
            }
            return var1[0];
        }
        b.f();
        UnknownHostException var12 = new UnknownHostException("No matched ip address");
        throw var12;
    }

    private void E(ax.u6.o p0) {
        String var1 = p0.c();
        this.j = var1;
        String var2 = p0.d();
        this.k = var2;
        int var3 = p0.h();
        this.l = var3;
        String var4 = p0.k();
        this.m = var4;
        String var5 = p0.g();
        this.n = var5;
        String var6 = p0.f();
        this.q = var6;
        String var7 = p0.j();
        this.r = var7;
        return;
    }

    private h0 F(i0$c p0, c p1, boolean p2, b p3, String p4) {
        h0 var1 = this.G(p0, p1, p2, p3, p4, this.l, "?", "GUEST", "");
        if (var1 == null) {
            h0 var2 = this.G(p0, p1, p2, p3, p4, this.l, "?", "Guest", "");
            if (var2 == null) {
                h0 var3 = this.G(p0, p1, p2, p3, p4, this.l, "?", "guest", "");
                if (var3 == null) {
                    h0 var4 = this.G(p0, p1, p2, p3, p4, this.l, "", "", "");
                }
            }
        }
        return var4;
    }

    private h0 G(i0$c p0, c p1, boolean p2, b p3, String p4, int p5, String p6, String p7, String p8) {
        boolean var1 = TextUtils.isEmpty(p6);
        if (var1) {
            boolean var2 = TextUtils.isEmpty(p7);
            if (var2) {
                boolean var3 = TextUtils.isEmpty(p8);
                if (var3) {
                } else {
                    r var4 = new r(p6, p7, p8);
                }
            }
        }
        if (p0 != i0$c.X) {
            if (p0 == i0$c.Y) {
            } else {
            }
        }
        boolean var5 = "?".equals(p6);
        if (var5) {
            boolean var6 = "GUEST".equals(p7);
            if (var6) {
            }
            b var7 = q1.n("", "SMB2GUESTTESTACCOUNT", p8);
        } else {
            b var8 = q1.n(p6, p7, p8);
        }
        b var9 = q1.d(p1, p2, p4, p5, var8);
        if (p0 == i0$c.Y) {
            h0 var10 = new h0(var8, p4, p5);
            var10.c = var4;
            if (var9 != null) {
                a var11 = var9.v();
                var11.close();
            }
            return var10;
        } else {
            if (var9 == null) { break; }
            a var16 = var9.v();
            var16.close();
            var13.printStackTrace();
            b var19 = c.h();
            b var20 = var19.f();
            b var21 = var20.b("SMB2 AUTH RUNTIME EXCEPTION");
            b var22 = var21.l(var13);
            var22.h();
            if (var11 == null) { break; }
            a var23 = var11.v();
            continue;
            continue;
        }
        StringBuilder var26 = new StringBuilder("SMB2 : ");
        String var27 = var14.getMessage();
        var26.append(var27);
        String var28 = var26.toString();
        this.w(var28);
        var14.printStackTrace();
        if (var11 != null) {
            a var29 = var11.v();
            continue;
        }
        if (p3 != null) {
            if (p5 > 0) {
                h1.c(p3, p5, var4);
            } else {
                h1.d(p3, var4);
                if (0 != 0) {
                    h0 var32 = new h0(null, p4, p5, var4);
                    return var32;
                }
                h0 var33 = new h0(var4);
                return var33;
                b var34 = c.h();
                b var35 = var34.d("SMB1 LOGON!!");
                b var36 = var35.l(var30);
                var36.h();
            }
            StringBuilder var37 = new StringBuilder("SMB1 : ");
            String var38 = var31.getMessage();
            var37.append(var38);
            String var39 = var37.toString();
            this.w(var39);
            var31.printStackTrace();
        }
        if (0 != 0) {
            h0 var40 = new h0(null, p4, p5);
            var40.c = var4;
            return var40;
        }
        return null;
        if (var11 != null) {
            a var41 = var11.v();
            var41.close();
        }
        throw var12;
    }

    private h0 H(i0$c p0, c p1, boolean p2, b p3, String p4, String p5) {
        int var1 = this.m.length();
        if (var1 > 0) {
        } else {
        }
        int var2 = this.n.length();
        if (var2 > 0) {
        }
        int var3 = this.j.length();
        if (var3 > 0) {
        } else {
        }
        h0 var4 = this.G(p0, p1, p2, p3, p4, this.l, p5, null, this.n);
        if (var4 == null) {
            if (1 != 0) {
                h0 var5 = this.G(p0, p1, p2, p3, p4, this.l, null, null, this.n);
                return var5;
            }
        }
        return var4;
    }

    private void w(String p0) {
        if (this.s == null) {
            this.s = p0;
            return;
        }
        StringBuilder var1 = new StringBuilder();
        String var2 = a0.c(var1, this.s, ",", p0);
        this.s = var2;
        return;
    }

    private h0 x(String p0, String p1, String p2, b p3, boolean p4) {
        boolean var1 = "SMB1".equals(p0);
        if (var1) {
        } else {
            boolean var2 = "SMB2".equals(p0);
            if (!var2) {
                boolean var3 = "SMB3".equals(p0);
                if (!var3) { break; }
            }
            boolean var4 = t.i();
            if (var4) {
                boolean var5 = TextUtils.isEmpty(p2);
                if (!var5) {
                    c var6 = q1.j(p0, true, true);
                    a var7 = q1.f(var6, p2, this.l);
                    continue;
                    continue;
                    String var14 = var8.getMessage();
                    if (var14 != null) {
                        String var15 = var8.getMessage();
                        boolean var16 = var15.contains("EOF while reading packet");
                        if (var16) {
                            c var17 = q1.j(p0, false, true);
                            a var18 = q1.f(var17, p2, this.l);
                        } else {
                        }
                    }
                    if (0 == 0) {
                        if ((var8 instanceof SocketTimeoutException)) {
                            this.w("SMB2 timeout");
                        } else {
                            var8.printStackTrace();
                            StringBuilder var19 = new StringBuilder("Protocol not supported : ");
                            String var20 = var8.getMessage();
                            var19.append(var20);
                            String var21 = var19.toString();
                            this.w(var21);
                        }
                        return null;
                    }
                    if (0 != 0) {
                        c var22 = 0.v0();
                        if (var22 != null) {
                            c var23 = 0.v0();
                            g var24 = var23.a();
                            if (var24 != null) {
                                boolean var25 = var24.g();
                                if (var25) { break; }
                                boolean var26 = "SMB3".equals(p0);
                                if (var26) { break; }
                                boolean var27 = this.A(var24);
                                if (var27) { break; }
                                boolean var28 = "SMB2".equals(p0);
                                if (!var28) { break; }
                                0.close();
                                StringBuilder var29 = new StringBuilder("Protocol does not match (");
                                var29.append(p0);
                                var29.append(" != ");
                                var29.append(var24);
                                var29.append(")");
                                String var30 = var29.toString();
                                this.w(var30);
                                return null;
                            }
                        }
                    }
                } else {
                    boolean var31 = t.i();
                    if (var31) {
                        boolean var32 = TextUtils.isEmpty(p2);
                        if (!var32) {
                            c var33 = q1.j(p0, true, true);
                            a var34 = q1.f(var33, p2, this.l);
                            continue;
                            continue;
                            continue;
                            continue;
                            continue;
                            String var44 = var35.getMessage();
                            if (var44 != null) {
                                String var45 = var35.getMessage();
                                boolean var46 = var45.contains("EOF while reading packet");
                                if (!var46) { break; }
                                c var47 = q1.j(p0, false, true);
                                a var48 = q1.f(var47, p2, this.l);
                            } else {
                            }
                            if (0 != 0) {
                            } else {
                                var35.printStackTrace();
                                continue;
                            }
                        }
                    }
                }
            }
        }
        if (i0$c.q == i0$c.q) {
            p1.r(p3, this.l);
            StringBuilder var51 = new StringBuilder("Cannot connect to the SMB1 server : ");
            var51.append(p3);
            var51.append(" : ");
            String var52 = var49.getMessage();
            var51.append(var52);
            String var53 = var51.toString();
            this.w(var53);
            return null;
            if ((var50 instanceof d)) {
                Throwable var54 = var50.a();
                if (var54 != null) {
                    Throwable var55 = var50.a();
                    StringBuilder var56 = new StringBuilder("Cannot connect to the SMB1 server : ");
                    var56.append(p3);
                    var56.append(" : ");
                    String var57 = var50.getMessage();
                    var56.append(var57);
                    var56.append(" : ");
                    String var58 = var55.getMessage();
                    var56.append(var58);
                    String var59 = var56.toString();
                    this.w(var59);
                } else {
                    StringBuilder var60 = new StringBuilder("Cannot connect to the SMB1 server : ");
                    var60.append(p3);
                    var60.append(" : ");
                    String var61 = var50.getMessage();
                    var60.append(var61);
                    String var62 = var60.toString();
                    this.w(var62);
                }
            }
            return null;
        }
        if (p4) {
            h0 var63 = this.F(i0$c.q, null, true, p3, p2);
        } else {
            h0 var64 = this.H(i0$c.q, null, true, p3, p2, p1);
            continue;
        }
        if (0 != 0) {
            0.close();
        }
        c var65 = q1.j(p0, true, false);
        a var66 = q1.f(var65, p2, this.l);
        if (p4) {
            h0 var67 = this.F(i0$c.q, var65, false, p3, p2);
        } else {
            h0 var68 = this.H(i0$c.q, var65, false, p3, p2, p1);
            continue;
        }
        if (var66 != null) {
            var66.close();
            var69.printStackTrace();
        }
        if (var67 != null) {
            var67.g = true;
            var67.h = p0;
            var67.i = false;
        }
        return var67;
    }

    public boolean A(g p0) {
        if (p0 != g.Z) {
            if (p0 != g.Y) {
                if (p0 == g.n0) {
                } else {
                    return false;
                }
            }
        }
        return true;
    }

    public void B(Boolean p0) {
        if (this.o != null) {
            boolean var1 = p0.booleanValue();
            if (var1) {
                boolean var2 = TextUtils.isEmpty(this.q);
                if (!var2) {
                    String var3 = h1.V(this.q);
                    this.q = var3;
                }
                this.o.W(true, this.q);
                return;
            }
            this.o.W(false, this.s);
        }
        return;
    }

    public Object g(Object[] p0) {
        Boolean var1 = this.y(p0);
        return var1;
    }

    public void q(Object p0) {
        this.B(p0);
        return;
    }

    public void r() {
        if (this.o != null) {
            this.o.H();
        }
        return;
    }

    public Boolean y(String[] p0) {
        if (this.p != null) {
            this.p.i();
        }
        Object var1 = a.j("jcifs.smb.client.disablePlainTextPasswords", "false");
        boolean var2 = "anonymous".equals(this.m);
        if (var2) {
            boolean var3 = TextUtils.isEmpty(this.n);
            if (var3) {
            } else {
                if (this.p != null) {
                    String var5 = i0.r0(this.p);
                } else {
                }
                b var6 = this.C(this.p, this.k, this.j);
                String var7 = var6.f();
                boolean var8 = TextUtils.isEmpty(var7);
                if (!var8) {
                    if (this.p == null) { break; }
                    boolean var9 = var7.equals(null);
                    if (var9) { break; }
                    i0.s0(this.p, var7);
                } else {
                    boolean var11 = TextUtils.isEmpty(var7);
                    if (var11) {
                    } else {
                    }
                }
                boolean var13 = TextUtils.isEmpty(null);
                if (!var13) { continue; }
                var10.printStackTrace();
                StringBuilder var14 = new StringBuilder("Unknown Host : ");
                String var15 = var10.getMessage();
                var14.append(var15);
                String var16 = var14.toString();
                this.w(var16);
                if (this.p != null) {
                    this.p.j();
                }
                return Boolean.FALSE;
                boolean var17 = TextUtils.isEmpty(var7);
                if (var17) {
                } else {
                    boolean var18 = v.I(var7);
                    if (!var18) {
                        continue;
                    }
                    b var19 = b.d(var7);
                    continue;
                }
                if (var6 == null) {
                    b var20 = b.d(var7);
                }
                if (this.r == null) {
                    h0 var21 = this.x("SMB2", this.k, var7, var20, false);
                    if (var21 != null) { break; }
                    h0 var22 = this.x(i0.n, this.k, var7, var20, false);
                } else {
                    h0 var23 = this.x(this.r, this.k, var7, var20, false);
                }
                if (var23 == null) {
                    if (this.p != null) {
                        this.p.j();
                    }
                    return Boolean.FALSE;
                }
                if (var23.a == i0$c.q) {
                    if (this.l > 0) {
                        StringBuilder var24 = new StringBuilder("smb://");
                        var24.append(this.k);
                        var24.append(":");
                        var24.append(this.l);
                        var24.append("/");
                        String var25 = var24.toString();
                        a1 var26 = new a1(var25, var23.c);
                    } else {
                        StringBuilder var27 = new StringBuilder("smb://");
                        var27.append(this.k);
                        var27.append("/");
                        String var28 = var27.toString();
                        a1 var29 = new a1(var28, var23.c);
                        boolean var30 = var29.t();
                        Boolean var31 = Boolean.valueOf(var30);
                    }
                    if (0 != 0) {
                        boolean var32 = 0.booleanValue();
                        if (var32) { break; }
                    }
                }
                if (this.l > 0) {
                    StringBuilder var33 = new StringBuilder("smb://");
                    var33.append(this.k);
                    var33.append(":");
                    var33.append(this.l);
                    String var34 = var33.toString();
                    var23.a(var34);
                } else {
                    StringBuilder var35 = new StringBuilder("smb://");
                    var35.append(this.k);
                    String var36 = var35.toString();
                    var23.a(var36);
                }
                if (this.p != null) {
                    this.p.L0(var23);
                    this.p.J0(this.q);
                }
                if (this.p != null) {
                    this.p.j();
                }
                return Boolean.TRUE;
            }
        }
        if (this.p != null) {
            this.p.j();
        }
        throw var4;
    }

    public boolean z(int p0) {
        new byte[4][0] = (r0 & p0);
        new byte[4][1] = ((r1 >> p0) & (r1 >> p0));
        new byte[4][2] = ((r2 >> p0) & (r2 >> p0));
        new byte[4][3] = ((p0 >> p0) & (p0 >> p0));
        InetAddress var1 = InetAddress.getByAddress(new byte[4]);
        boolean var2 = var1.isSiteLocalAddress();
        if (!var2) {
            boolean var3 = var1.isAnyLocalAddress();
            if (!var3) {
                boolean var4 = var1.isLoopbackAddress();
                if (var4) {
                } else {
                    return false;
                }
            }
        }
        return true;
        return false;
    }
}
