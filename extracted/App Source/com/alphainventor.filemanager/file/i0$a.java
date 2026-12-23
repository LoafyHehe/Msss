// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.file.i0$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import android.content.Context;
import android.net.wifi.WifiManager;
import ax.ap.b;
import ax.jj.c;
import ax.q7.o;
import ax.ri.g;
import ax.u6.o;

class i0$a extends o {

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

    public i0$a(Context p0, o p1, c$a p2) {
        super(o$e.X);
        this.h = p0;
        this.E(p1);
        this.o = p2;
        Context var5 = p0.getApplicationContext();
        Object var6 = var5.getSystemService("wifi");
        this.i = var6;
        return;
    }

    public i0$a(Context p0, i0 p1, c$a p2, int p3) {
        super(o$e.X);
        this.h = p0;
        this.p = p1;
        this.o = p2;
        i0$b var5 = i0.y0(p0);
        o var6 = var5.p(p3);
        this.E(var6);
        Context var8 = p0.getApplicationContext();
        Object var9 = var8.getSystemService("wifi");
        this.i = var9;
        return;
    }

    private b C(i0 p0, String p1, String p2) {
        if (this.i == null || this.i == 0) {
            // jump to target [offset 31]
        }
        int var4 = this.i.getWifiState();
        if (var4 != 3) {
            // jump to target [offset 24]
        }
        DhcpInfo var8 = this.i.getDhcpInfo();
        if (var8 == null || var8 == 0) {
            // jump to target [offset 16]
        }
        if (var8.ipAddress == null || var8.ipAddress == 0) {
            // jump to target [offset 12]
        }
        boolean var15 = this.z(var8.dns1);
        if (var15 != null && var15 != 0) {
            // jump to target [offset 4]
        }
        g.A(p1);
        b.l(1);
        boolean var21 = TextUtils.isEmpty(p2);
        if (var21 == null || var21 == 0) {
            // jump to target [offset 7]
        }
        b var25 = this.D(p1, 1);
        return var25;
        if (var25 == null || var25 == 0) {
            // jump to target [offset 16]
        }
        boolean var30 = i0.p0(var25);
        if (var30 == null || var30 == 0) {
            // jump to target [offset 10]
        }
        String var34 = d.s(p1, ".", p2);
        String var35 = d.s(var34, ".", p1);
        b var36 = this.D(var34, 1);
        return var36;
        b var38 = this.D(var35, 1);
        if (var36 == null || var36 == 0) {
            // jump to target [offset 10]
        }
        boolean var42 = i0.p0(var36);
        i0.q0(var36, var42);
        return var38;
    }

    private b D(String p0, boolean p1) {
        b[] var1 = b.c(p0, p1);
        if (p1 == null || p1 == 0) {
            // jump to target [offset 142]
        }
        if (p1 <= 1) {
            // jump to target [offset 134]
        }
        byte[] var8 = a.f(this.h);
        if (r2 < 4) {
            // jump to target [offset 25]
        }
        if (var8[0] == null || var8[0] == 0) {
            // jump to target [offset 21]
        }
        InetAddress var15 = InetAddress.getByAddress(var8);
        boolean var16 = var15.isAnyLocalAddress();
        if (var16 != null && var16 != 0) {
            // jump to target [offset 11]
        }
        boolean var20 = var15.isLoopbackAddress();
        if (var20 == null || var20 == 0) {
            // jump to target [offset 3]
        }
        if (var16 < 0) {
            // jump to target [offset 88]
        }
        if (var1[var16] == null || var1[var16] == 0) {
            // jump to target [offset 81]
        }
        Object var30 = var1[var16].b();
        if ((var30 instanceof Inet6Address) == null || (var30 instanceof Inet6Address) == 0) {
            // jump to target [offset 3]
        }
        Object var34 = var1[var16].b();
        if (0 != null && 0 != 0) {
            // jump to target [offset 31]
        }
        if ((var34 instanceof g) == null || (var34 instanceof g) == 0) {
            // jump to target [offset 26]
        }
        InetAddress var41 = var34.s();
        boolean var42 = var41.isLoopbackAddress();
        if (var42 == null || var42 == 0) {
            // jump to target [offset 3]
        }
        boolean var46 = var41.isLinkLocalAddress();
        if (var46 == null || var46 == 0) {
            // jump to target [offset 6]
        }
        if (0 != null && 0 != 0) {
            // jump to target [offset 5]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 35]
        }
        if ((var34 instanceof g) == null || (var34 instanceof g) == 0) {
            // jump to target [offset 31]
        }
        byte[] var59 = var34.h();
        if ((var34 instanceof g) < 4) {
            // jump to target [offset 22]
        }
        if (var59[0] != var8[0]) {
            // jump to target [offset 16]
        }
        if (var59[1] != var8[1]) {
            // jump to target [offset 10]
        }
        if (var59[2] != var8[2]) {
            // jump to target [offset 3]
        }
        return var1[var16];
        if (var1[var16] == null || var1[var16] == 0) {
            // jump to target [offset 3]
        }
        return var1[var16];
        if (var1[var16] == null || var1[var16] == 0) {
            // jump to target [offset 3]
        }
        return var1[var16];
        return var1[0];
        b.f();
        UnknownHostException var83 = new UnknownHostException("No matched ip address");
        throw var83;
    }

    private void E(o p0) {
        String var1 = p0.c();
        this.j = var1;
        String var3 = p0.d();
        this.k = var3;
        int var5 = p0.h();
        this.l = var5;
        String var7 = p0.k();
        this.m = var7;
        String var9 = p0.g();
        this.n = var9;
        String var11 = p0.f();
        this.q = var11;
        String var13 = p0.j();
        this.r = var13;
        return;
    }

    private h0 F(i0$c p0, c p1, boolean p2, b p3, String p4) {
        h0 var1 = this.G(p0, p1, p2, p3, p4, this.l, "?", "GUEST", "");
        if (var1 != null && var1 != 0) {
            // jump to target [offset 45]
        }
        h0 var5 = this.G(p0, p1, p2, p3, p4, this.l, "?", "Guest", "");
        if (var5 != null && var5 != 0) {
            // jump to target [offset 30]
        }
        h0 var9 = this.G(p0, p1, p2, p3, p4, this.l, "?", "guest", "");
        if (var9 != null && var9 != 0) {
            // jump to target [offset 15]
        }
        h0 var13 = this.G(p0, p1, p2, p3, p4, this.l, "", "", "");
        return var13;
    }

    private h0 G(i0$c p0, c p1, boolean p2, b p3, String p4, int p5, String p6, String p7, String p8) {
        boolean var1 = TextUtils.isEmpty(p6);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 17]
        }
        boolean var5 = TextUtils.isEmpty(p7);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 11]
        }
        boolean var9 = TextUtils.isEmpty(p8);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 5]
        }
        r var13 = new r(p6, p7, p8);
        if (p0 == i0$c.X) {
            // jump to target [offset 10]
        }
        if (p0 != i0$c.Y) {
            // jump to target [offset 3]
        }
        boolean var20 = "?".equals(0);
        if (var20 == null || var20 == 0) {
            // jump to target [offset 19]
        }
        boolean var24 = "GUEST".equals(p7);
        if (var24 == null || var24 == 0) {
            // jump to target [offset 4]
        }
        b var28 = q1.n("", "SMB2GUESTTESTACCOUNT", p8);
        b var29 = q1.n(var28, "SMB2GUESTTESTACCOUNT", p8);
        b var30 = q1.d(p1, p2, p4, p5, var29);
        if (p0 != i0$c.Y) {
            // jump to target [offset 29]
        }
        h0 var34 = new h0(var29, p4, p5);
        var34.c = var13;
        if (var30 == null || var30 == 0) {
            // jump to target [offset 9]
        }
        a var39 = var30.v();
        var39.close();
        return var34;
        if (var39 == null || var39 == 0) {
            // jump to target [offset 82]
        }
        a var45 = var39.v();
        var45.close();
        var45.printStackTrace();
        b var48 = c.h();
        b var49 = var48.f();
        b var50 = var49.b("SMB2 AUTH RUNTIME EXCEPTION");
        b var51 = var50.l(var45);
        var51.h();
        if (var39 == null || var39 == 0) {
            // jump to target [offset 41]
        }
        a var56 = var39.v();
        StringBuilder var57 = new StringBuilder("SMB2 : ");
        String var58 = var56.getMessage();
        StringBuilder var59 = var57.append(var58);
        String var60 = var57.toString();
        this.w(var60);
        var56.printStackTrace();
        if (var39 == null || var39 == 0) {
            // jump to target [offset 7]
        }
        a var66 = var39.v();
        if (p3 == null || p3 == 0) {
            // jump to target [offset 71]
        }
        if (p5 <= 0) {
            // jump to target [offset 10]
        }
        h1.c(p3, p5, var13);
        h1.d(p3, var13);
        if (1 == null || 1 == 0) {
            // jump to target [offset 8]
        }
        h0 var78 = new h0(var29, p4, p5, var13);
        return var78;
        h0 var80 = new h0(var13);
        return var80;
        b var82 = c.h();
        b var83 = var82.d("SMB1 LOGON!!");
        b var84 = var83.l(var80);
        var84.h();
        StringBuilder var86 = new StringBuilder("SMB1 : ");
        String var87 = var84.getMessage();
        StringBuilder var88 = var86.append(var87);
        String var89 = var86.toString();
        this.w(var89);
        var84.printStackTrace();
        if (1 == null || 1 == 0) {
            // jump to target [offset 10]
        }
        h0 var95 = new h0(var29, p4, p5);
        var95.c = var13;
        return var95;
        return var39;
        if (var39 == null || var39 == 0) {
            // jump to target [offset 9]
        }
        a var102 = var39.v();
        var102.close();
        throw var95;
    }

    private h0 H(i0$c p0, c p1, boolean p2, b p3, String p4, String p5) {
        int var1 = this.m.length();
        if (var1 <= 0) {
            // jump to target [offset 6]
        }
        int var5 = this.n.length();
        if (var5 <= 0) {
            // jump to target [offset 4]
        }
        int var9 = this.j.length();
        if (var9 <= 0) {
            // jump to target [offset 8]
        }
        h0 var13 = this.G(p0, p1, p2, p3, p4, this.l, p5, 0, this.n);
        if (var13 != null && var13 != 0) {
            // jump to target [offset 19]
        }
        if (1 == null || 1 == 0) {
            // jump to target [offset 17]
        }
        h0 var20 = this.G(p0, p1, p2, p3, p4, this.l, 0, 0, this.n);
        return var20;
        return this.l;
    }

    private void w(String p0) {
        if (this.s != null && this.s != 0) {
            // jump to target [offset 5]
        }
        this.s = p0;
        return;
        StringBuilder var6 = new StringBuilder();
        String var7 = a0.c(var6, this.s, ",", p0);
        this.s = var7;
        return;
    }

    private h0 x(String p0, String p1, String p2, b p3, boolean p4) {
        boolean var1 = "SMB1".equals(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 9]
        }
        boolean var5 = "SMB2".equals(p0);
        if (var5 != null && var5 != 0) {
            // jump to target [offset 8]
        }
        boolean var9 = "SMB3".equals(p0);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 200]
        }
        boolean var13 = t.i();
        if (var13 == null || var13 == 0) {
            // jump to target [offset 194]
        }
        boolean var17 = TextUtils.isEmpty(p2);
        if (var17 != null && var17 != 0) {
            // jump to target [offset 188]
        }
        c var21 = q1.j(p0, 1, 1);
        a var22 = q1.f(var21, p2, this.l);
        String var23 = var22.getMessage();
        if (var23 == null || var23 == 0) {
            // jump to target [offset 31]
        }
        String var27 = var22.getMessage();
        boolean var28 = var27.contains("EOF while reading packet");
        if (var28 == null || var28 == 0) {
            // jump to target [offset 21]
        }
        c var32 = q1.j(p0, 0, 1);
        a var33 = q1.f(var32, p2, this.l);
        if (0 != null && 0 != 0) {
            // jump to target [offset 37]
        }
        if ((var22 instanceof SocketTimeoutException) == null || (var22 instanceof SocketTimeoutException) == 0) {
            // jump to target [offset 8]
        }
        this.w("SMB2 timeout");
        "SMB2 timeout".printStackTrace();
        StringBuilder var42 = new StringBuilder("Protocol not supported : ");
        String var43 = "SMB2 timeout".getMessage();
        StringBuilder var44 = var42.append(var43);
        String var45 = var42.toString();
        this.w(var45);
        return 0;
        if (0 == null || 0 == 0) {
            // jump to target [offset 76]
        }
        c var51 = 0.v0();
        if (var51 == null || var51 == 0) {
            // jump to target [offset 70]
        }
        c var55 = 0.v0();
        g var56 = var55.a();
        if (var56 == null || var56 == 0) {
            // jump to target [offset 60]
        }
        boolean var60 = var56.g();
        if (var60 != null && var60 != 0) {
            // jump to target [offset 8]
        }
        boolean var64 = "SMB3".equals(p0);
        if (var64 != null && var64 != 0) {
            // jump to target [offset 14]
        }
        boolean var68 = this.A(var56);
        if (var68 != null && var68 != 0) {
            // jump to target [offset 42]
        }
        boolean var72 = "SMB2".equals(p0);
        if (var72 == null || var72 == 0) {
            // jump to target [offset 36]
        }
        0.close();
        StringBuilder var77 = new StringBuilder("Protocol does not match (");
        StringBuilder var78 = var77.append(p0);
        StringBuilder var79 = var77.append(" != ");
        StringBuilder var80 = var77.append(var56);
        StringBuilder var81 = var77.append(")");
        String var82 = var77.toString();
        this.w(var82);
        return 0;
        boolean var85 = t.i();
        if (var85 == null || var85 == 0) {
            // jump to target [offset 90]
        }
        boolean var89 = TextUtils.isEmpty(p2);
        if (var89 != null && var89 != 0) {
            // jump to target [offset 84]
        }
        c var93 = q1.j(p0, 1, 1);
        a var94 = q1.f(var93, p2, this.l);
        String var95 = i0$c.Y.getMessage();
        if (var95 == null || var95 == 0) {
            // jump to target [offset 30]
        }
        String var99 = i0$c.Y.getMessage();
        boolean var100 = var99.contains(var56);
        if (var100 == null || var100 == 0) {
            // jump to target [offset 20]
        }
        c var104 = q1.j(p0, 1, 1);
        a var105 = q1.f(var104, p2, this.l);
        if (0 == null || 0 == 0) {
            // jump to target [offset 5]
        }
        i0$c.Y.printStackTrace();
        if (i0$c.q != i0$c.q) {
            // jump to target [offset 117]
        }
        p1.r(p3, this.l);
        StringBuilder var114 = new StringBuilder(")");
        StringBuilder var115 = var114.append(p3);
        StringBuilder var116 = var114.append("Protocol not supported : ");
        String var117 = i0$c.q.getMessage();
        StringBuilder var118 = var114.append(var117);
        String var119 = var114.toString();
        this.w(var119);
        // ... (92 additional opcodes)
    }

    public boolean A(g p0) {
        if (p0 == g.Z) {
            // jump to target [offset 13]
        }
        if (p0 == g.Y) {
            // jump to target [offset 9]
        }
        if (p0 != g.n0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    public void B(Boolean p0) {
        if (this.o == null || this.o == 0) {
            // jump to target [offset 41]
        }
        boolean var4 = p0.booleanValue();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 27]
        }
        boolean var8 = TextUtils.isEmpty(this.q);
        if (var8 != null && var8 != 0) {
            // jump to target [offset 10]
        }
        String var12 = h1.V(this.q);
        this.q = var12;
        this.o.W(1, this.q);
        return;
        this.o.W(0, this.s);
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
        if (this.o == null || this.o == 0) {
            // jump to target [offset 5]
        }
        this.o.H();
        return;
    }

    public Boolean y(String[] p0) {
        if (this.p == null || this.p == 0) {
            // jump to target [offset 5]
        }
        this.p.i();
        Object var5 = a.j("jcifs.smb.client.disablePlainTextPasswords", "false");
        boolean var6 = "anonymous".equals(this.m);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 17]
        }
        boolean var10 = TextUtils.isEmpty(this.n);
        if (var10 == null || var10 == 0) {
            // jump to target [offset 9]
        }
        if (this.p == null || this.p == 0) {
            // jump to target [offset 8]
        }
        String var17 = i0.r0(this.p);
        b var18 = this.C(this.p, this.k, this.j);
        String var19 = var18.f();
        boolean var20 = TextUtils.isEmpty(var19);
        if (var20 != null && var20 != 0) {
            // jump to target [offset 20]
        }
        if (this.p == null || this.p == 0) {
            // jump to target [offset 23]
        }
        boolean var27 = var19.equals(0);
        if (var27 != null && var27 != 0) {
            // jump to target [offset 17]
        }
        i0.s0(this.p, var19);
        boolean var32 = TextUtils.isEmpty(var19);
        if (var32 == null || var32 == 0) {
            // jump to target [offset 3]
        }
        boolean var36 = TextUtils.isEmpty(var19);
        if (var36 == null || var36 == 0) {
            // jump to target [offset -8]
        }
        var19.printStackTrace();
        StringBuilder var41 = new StringBuilder(var32);
        String var42 = var19.getMessage();
        StringBuilder var43 = var41.append(var42);
        String var44 = var41.toString();
        this.w(var44);
        if (this.p == null || this.p == 0) {
            // jump to target [offset 5]
        }
        this.p.j();
        return Boolean.FALSE;
        boolean var51 = TextUtils.isEmpty(var19);
        if (var51 == null || var51 == 0) {
            // jump to target [offset 6]
        }
        boolean var55 = v.I(var19);
        if (var55 != null && var55 != 0) {
            // jump to target [offset 5]
        }
        b var59 = b.d(var19);
        if (var59 != null && var59 != 0) {
            // jump to target [offset 6]
        }
        b var63 = b.d(var19);
        if (this.r != null && this.r != 0) {
            // jump to target [offset 19]
        }
        h0 var67 = this.x("SMB2", var19, var19, var63, 0);
        if (var67 != null && var67 != 0) {
            // jump to target [offset 15]
        }
        h0 var71 = this.x(i0.n, var19, var19, var63, 0);
        h0 var72 = this.x(i0.n, var19, var19, var63, 0);
        if (var72 != null && var72 != 0) {
            // jump to target [offset 12]
        }
        if (this.p == null || this.p == 0) {
            // jump to target [offset 5]
        }
        this.p.j();
        return Boolean.FALSE;
        if (Boolean.FALSE.a != i0$c.q) {
            // jump to target [offset 84]
        }
        if (this.l <= 0) {
            // jump to target [offset 35]
        }
        StringBuilder var87 = new StringBuilder("smb://");
        StringBuilder var88 = var87.append(var19);
        StringBuilder var89 = var87.append(":");
        StringBuilder var90 = var87.append(this.l);
        StringBuilder var91 = var87.append("/");
        String var92 = var87.toString();
        a1 var93 = new a1(var92, Boolean.FALSE.c);
        StringBuilder var94 = new StringBuilder("smb://");
        StringBuilder var95 = var94.append(var19);
        StringBuilder var96 = var94.append(var92);
        String var97 = var94.toString();
        a1 var98 = new a1(var97, Boolean.FALSE.c);
        boolean var99 = var98.t();
        Boolean var100 = Boolean.valueOf(var99);
        if (var100 == null || var100 == 0) {
            // jump to target [offset 8]
        }
        boolean var104 = var100.booleanValue();
        if (var104 != null && var104 != 0) {
            // jump to target [offset 5]
        }
        if (this.l <= 0) {
            // jump to target [offset 26]
        }
        StringBuilder var111 = new StringBuilder("smb://");
        StringBuilder var112 = var111.append(this.k);
        StringBuilder var113 = var111.append(":");
        StringBuilder var114 = var111.append(this.l);
        String var115 = var111.toString();
        Boolean.FALSE.a(var115);
        StringBuilder var117 = new StringBuilder("smb://");
        StringBuilder var118 = var117.append(this.k);
        String var119 = var117.toString();
        Boolean.FALSE.a(var119);
        // ... (15 additional opcodes)
    }

    public boolean z(int p0) {
        new byte[4][0] = r0;
        new byte[4][1] = r1;
        new byte[4][2] = r2;
        new byte[4][3] = p0;
        InetAddress var5 = InetAddress.getByAddress(new byte[4]);
        boolean var6 = var5.isSiteLocalAddress();
        if (var6 != null && var6 != 0) {
            // jump to target [offset 16]
        }
        boolean var10 = var5.isAnyLocalAddress();
        if (var10 != null && var10 != 0) {
            // jump to target [offset 10]
        }
        boolean var14 = var5.isLoopbackAddress();
        if (var14 == null || var14 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
        return 0;
    }
}
