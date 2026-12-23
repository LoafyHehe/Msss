// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.file.l$d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import android.content.Context;
import ax.q7.o;
import ax.ts.e;
import ax.u6.o;
import javax.net.ssl.SSLContext;

class l$d extends o {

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
    o u;
    String v;
    boolean w;
    Context x;

    public l$d(Context p0, o p1, c$a p2) {
        super(o$e.X);
        this.x = p0;
        this.h = p2;
        this.q = 1;
        this.u = p1;
        this.E(p1);
        return;
    }

    public l$d(Context p0, l p1, int p2, c$a p3) {
        super(o$e.X);
        this.x = p0;
        this.t = p1;
        this.h = p3;
        this.q = 0;
        l$g var6 = l.E0(p0);
        o var7 = var6.p(p2);
        if (var7 == null || var7 == 0) {
            // jump to target [offset 6]
        }
        this.E(var7);
        return;
        String var13 = d.c(p2, "No remote info for index : ");
        g.l(var13);
        throw 0;
    }

    private SSLContext A() {
        SSLContext var1 = SSLContext.getInstance("TLSv1.2");
        X509TrustManager var2 = f.a();
        new TrustManager[1][0] = var2;
        var1.init(0, new TrustManager[1], 0);
        return var1;
        var1.printStackTrace();
        return 0;
        var1.printStackTrace();
        return 0;
    }

    private void E(o p0) {
        String var1 = p0.d();
        this.i = var1;
        int var3 = p0.h();
        this.j = var3;
        String var5 = p0.k();
        this.k = var5;
        String var7 = p0.g();
        this.l = var7;
        String var9 = p0.f();
        this.r = var9;
        boolean var11 = p0.m();
        this.m = var11;
        boolean var13 = p0.o();
        this.n = var13;
        boolean var15 = p0.n();
        this.o = var15;
        String var17 = p0.a();
        this.s = var17;
        return;
    }

    private boolean w(boolean p0, boolean p1) {
        String var1 = System.setProperty("org.apache.commons.net.ftp.systemType.default", "UNKNOWN_SYSTEM_TYPE");
        if (p0 != null && p0 != 0) {
            // jump to target [offset 10]
        }
        l$i var5 = new l$i();
        this.p = var5;
        l.F0(this.x);
        SSLContext var8 = this.A();
        if (var8 == null || var8 == 0) {
            // jump to target [offset 15]
        }
        l$j var12 = new l$j(this.o, var8, this.j);
        this.p = var12;
        l$j var14 = new l$j(this.o, this.j);
        X509TrustManager var15 = f.a();
        var14.S1(var15);
        this.p = var14;
        var14.n0(0);
        t var19 = new t();
        this.p.B1(var19);
        if (this.s != null && this.s != 0) {
            // jump to target [offset 16]
        }
        String var24 = f.a();
        if (var24 == null || var24 == 0) {
            // jump to target [offset 7]
        }
        this.p.m0(var24);
        this.p.m0(1);
        boolean var30 = "UTF8".equals(this.s);
        if (var30 != null && var30 != 0) {
            // jump to target [offset 13]
        }
        boolean var34 = "UTF-8".equals(this.s);
        if (var34 == null || var34 == 0) {
            // jump to target [offset 3]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 20]
        }
        boolean var41 = v.G(this.k);
        if (var41 == null || var41 == 0) {
            // jump to target [offset 12]
        }
        boolean var45 = v.G(this.l);
        if (var45 == null || var45 == 0) {
            // jump to target [offset 4]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 9]
        }
        if (0 != null && 0 != 0) {
            // jump to target [offset 7]
        }
        this.p.x1(1);
        this.p.x(15000);
        this.p.z(15000);
        this.p.y1(30000);
        InetAddress[] var59 = InetAddress.getAllByName(this.i);
        if (var59 == null || var59 == 0) {
            // jump to target [offset 29]
        }
        if (r9 <= 1) {
            // jump to target [offset 26]
        }
        if ((var59[0] instanceof Inet6Address) == null || (var59[0] instanceof Inet6Address) == 0) {
            // jump to target [offset 20]
        }
        if (0 >= r11) {
            // jump to target [offset 16]
        }
        if ((var59[0] instanceof Inet4Address) == null || (var59[0] instanceof Inet4Address) == 0) {
            // jump to target [offset 3]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 8]
        }
        this.p.n(0, this.j);
        this.p.m(this.i, this.j);
        int var80 = this.p.R();
        boolean var81 = q.c(var80);
        if (var81 != null && var81 != 0) {
            // jump to target [offset 33]
        }
        StringBuilder var85 = new StringBuilder();
        StringBuilder var86 = var85.append("connect error : ");
        String var87 = this.p.S();
        StringBuilder var88 = var85.append(var87);
        String var89 = var85.toString();
        this.v = var89;
        this.p.o();
        return 0;
        boolean var93 = this.p.m1(this.k, this.l);
        if (var93 != null && var93 != 0) {
            // jump to target [offset 39]
        }
        StringBuilder var97 = new StringBuilder();
        StringBuilder var98 = var97.append("login error : ");
        String var99 = this.p.S();
        StringBuilder var100 = var97.append(var99);
        String var101 = var97.toString();
        this.v = var101;
        l.o0(this.p);
        return 0;
        if (0 == null || 0 == 0) {
            // jump to target [offset 4]
        }
        if (0 != null && 0 != 0) {
            // jump to target [offset 4]
        }
        if (1 == null || 1 == 0) {
            // jump to target [offset 38]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 9]
        }
        this.p.g();
        boolean var118 = this.p.Z0("UTF8");
        if (var118 != null && var118 != 0) {
            // jump to target [offset 12]
        }
        // ... (149 additional opcodes)
    }

    public boolean B() {
        return this.w;
    }

    public void C(Boolean p0) {
        if (this.h == null || this.h == 0) {
            // jump to target [offset 103]
        }
        boolean var4 = p0.booleanValue();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 57]
        }
        if (this.t == null || this.t == 0) {
            // jump to target [offset 27]
        }
        int var11 = this.t.t();
        boolean var12 = l.I0(var11);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 17]
        }
        l$g var16 = l.E0(this.x);
        int var17 = this.t.t();
        var16.y(var17);
        boolean var19 = TextUtils.isEmpty(this.r);
        if (var19 != null && var19 != 0) {
            // jump to target [offset 10]
        }
        String var23 = h1.V(this.r);
        this.r = var23;
        boolean var25 = p0.booleanValue();
        this.h.W(var25, this.r);
        return;
        if (this.r == null || this.r == 0) {
            // jump to target [offset 27]
        }
        int var31 = this.r.t();
        boolean var32 = l.I0(var31);
        if (var32 == null || var32 == 0) {
            // jump to target [offset 17]
        }
        l$g var36 = l.E0(this.x);
        int var37 = this.t.t();
        var36.r(var37);
        boolean var39 = var25.booleanValue();
        this.h.W(var39, this.v);
        return;
    }

    public String D(String p0) {
        int var1 = p0.indexOf("\"");
        if (var1 >= 0) {
            // jump to target [offset 3]
        }
        StringBuilder var5 = new StringBuilder();
        int var6 = p0.length();
        if (var1 >= var6) {
            // jump to target [offset 32]
        }
        char var10 = p0.charAt(var1);
        if (var10 != 34) {
            // jump to target [offset 11]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 7]
        }
        StringBuilder var17 = var5.append(var10);
        if (1 == null || 1 == 0) {
            // jump to target [offset 7]
        }
        String var21 = var5.toString();
        return var21;
        StringBuilder var23 = var5.append(var10);
        if (1 == null || 1 == 0) {
            // jump to target [offset 6]
        }
        String var27 = var5.toString();
        return var27;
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
        if (this.h == null || this.h == 0) {
            // jump to target [offset 5]
        }
        this.h.H();
        return;
    }

    public Boolean x(Object[] p0) {
        if (this.t == null || this.t == 0) {
            // jump to target [offset 5]
        }
        this.t.i();
        if (this.q == null || this.q == 0) {
            // jump to target [offset 52]
        }
        if (this.n != null && this.n != 0) {
            // jump to target [offset 48]
        }
        boolean var11 = this.w(1, 1);
        if (var11 == null || var11 == 0) {
            // jump to target [offset 32]
        }
        if (this.u == null || this.u == 0) {
            // jump to target [offset 28]
        }
        Logger var18 = l.p0();
        var18.fine("FTPS detected!!!");
        this.u.C(1);
        if (this.t == null || this.t == 0) {
            // jump to target [offset 5]
        }
        this.t.j();
        return Boolean.TRUE;
        Logger var26 = l.p0();
        var26.fine("FTPS not detected, try FTP");
        boolean var28 = this.w(this.n, 0);
        Boolean var29 = Boolean.valueOf(var28);
        if (this.t == null || this.t == 0) {
            // jump to target [offset 5]
        }
        this.t.j();
        return var29;
        if (this.t == null || this.t == 0) {
            // jump to target [offset 5]
        }
        this.t.j();
        throw var29;
    }

    public String y() {
        return this.v;
    }

    public e z() {
        return this.p;
    }
}
