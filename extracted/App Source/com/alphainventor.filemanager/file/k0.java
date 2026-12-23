// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.file.k0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import android.app.Activity;
import androidx.fragment.app.Fragment;
import ax.c7.h;
import ax.c7.i;
import ax.eb.e;
import ax.q7.c;
import ax.x6.a0;
import ax.x6.k0;
import ax.x6.s1;
import ax.x6.v1;
import java.io.InputStream;
import java.util.List;

public class k0 extends i {

    private e h;

    public k0() {
        super();
        return;
    }

    private boolean n0(j p0, boolean p1) {
        boolean var1 = p0.h();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        String var6 = p0.K();
        e var7 = this.o0(var6);
        if (var7 == null || var7 == 0) {
            // jump to target [offset 38]
        }
        String var11 = p0.s();
        if (p1 == null || p1 == 0) {
            // jump to target [offset 12]
        }
        e var15 = var7.k(var11);
        e var16 = var7.d0(var11);
        var16.close();
        return 1;
        1.printStackTrace();
        1.printStackTrace();
        1.printStackTrace();
        return 0;
    }

    private e o0(String p0) {
        boolean var1 = h1.C(p0);
        b.c(var1);
        if (this.h != null && this.h != 0) {
            // jump to target [offset 4]
        }
        return 0;
        o0 var7 = this.v();
        boolean var8 = h1.E(var7, 0);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 3]
        }
        return this.h;
        String var13 = 0.substring(1);
        e var14 = this.h.C0(var13);
        return var14;
    }

    public j A(String p0) {
        v1 var1 = this.p0(p0);
        return var1;
    }

    public InputStream B(String p0, String p1, String p2) {
        boolean var1 = this.a();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        v1 var6 = this.p0(p1);
        InputStream var7 = this.H(var6, 0L, r1);
        return var7;
        var7.printStackTrace();
        return 0;
    }

    public boolean C(j p0) {
        return 0;
    }

    public List D(j p0, i$f p1) {
        boolean var1 = p0.h();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 275]
        }
        boolean var5 = p0.isDirectory();
        b.c(var5);
        ArrayList var7 = new ArrayList();
        String var8 = p0.v();
        e var9 = this.o0(var8);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 216]
        }
        boolean var13 = var9.isDirectory();
        if (var13 == null || var13 == 0) {
            // jump to target [offset 202]
        }
        e[] var17 = var9.u0();
        if (var17 == null || var17 == 0) {
            // jump to target [offset 195]
        }
        if (0 >= var13) {
            // jump to target [offset 191]
        }
        String var24 = var17[0].getName();
        boolean var25 = TextUtils.isEmpty(var24);
        if (var25 != null && var25 != 0) {
            // jump to target [offset 50]
        }
        boolean var29 = h1.B(var24);
        if (var29 == null || var29 == 0) {
            // jump to target [offset 44]
        }
        String var33 = p0.v();
        String var34 = h1.R(var33, var24);
        v1 var35 = new v1(this, var34, var17[0]);
        boolean var36 = var17[0].isDirectory();
        if (var36 == null || var36 == 0) {
            // jump to target [offset 14]
        }
        String[] var40 = var17[0].list();
        var35.U(var40);
        boolean var42 = var7.add(var35);
        boolean var43 = TextUtils.isEmpty(var36);
        if (var43 == null || var43 == 0) {
            // jump to target [offset 59]
        }
        b var47 = c.h();
        b var48 = var47.f();
        b var49 = var48.d("USB CHILD NAME 1");
        StringBuilder var50 = new StringBuilder();
        StringBuilder var51 = var50.append("name:");
        StringBuilder var52 = var50.append(var36);
        StringBuilder var53 = var50.append(":lfn:");
        String var54 = var40.P0();
        StringBuilder var55 = var50.append(var54);
        StringBuilder var56 = var50.append(":short:");
        String var57 = var40.q();
        StringBuilder var58 = var50.append(var57);
        String var59 = var50.toString();
        b var60 = var49.g(var59);
        var60.h();
        b var62 = c.h();
        b var63 = var62.f();
        b var64 = var63.d("USB CHILD NAME 2");
        StringBuilder var65 = new StringBuilder();
        StringBuilder var66 = var65.append("name:");
        StringBuilder var67 = var65.append(var54);
        StringBuilder var68 = var65.append(":lfn:");
        String var69 = var60.P0();
        StringBuilder var70 = var65.append(var69);
        StringBuilder var71 = var65.append(":short:");
        String var72 = var60.q();
        StringBuilder var73 = var65.append(var72);
        String var74 = var65.toString();
        b var75 = var64.g(var74);
        var75.h();
        return var7;
        j var78 = new j("This is not directory");
        throw var78;
        t var80 = new t();
        throw var80;
        b var82 = c.h();
        b var83 = var82.b("USB illegalargument");
        b var84 = var83.l(var80);
        var84.h();
        g.m(var80);
        return 0;
        g.m(var80);
        return 0;
        g var90 = new g(var80);
        throw var90;
        e.n();
        return 0;
    }

    public int E(String p0, String p1) {
        return -1;
    }

    public String F(j p0) {
        c0 var1 = p0.x();
        if (c0.n0 == var1) {
            // jump to target [offset 4]
        }
        return 0;
        String var6 = e0.d0(0);
        return var6;
    }

    public void G(j p0) {
        b.g("not support delete file recursively");
        return;
    }

    public InputStream H(j p0, long p1) {
        String var1 = p0.v();
        e var2 = this.o0(var1);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 29]
        }
        f var6 = new f(var2);
        BufferedInputStream var7 = new BufferedInputStream(var6);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 12]
        }
        long var11 = var7.skip(p1, r7);
        return var7;
        return var7;
        j var14 = new j("UsbFile is null");
        throw var14;
        g.m(var14);
        return 0;
        q var18 = q.i();
        Context var19 = this.p();
        boolean var20 = var18.a(var19);
        if (var20 == null || var20 == 0) {
            // jump to target [offset 6]
        }
        g.m(var14);
        return 0;
        h0 var26 = new h0(var14);
        throw var26;
    }

    public void I(Activity p0, Fragment p1, c$a p2) {
        if (p2 == null || p2 == 0) {
            // jump to target [offset 5]
        }
        p2.H();
        Context var5 = this.p();
        k0$a var6 = new k0$a(var5, this, p2);
        o var7 = var6.h(new String[0]);
        return;
        var6.printStackTrace();
        return;
    }

    public boolean J() {
        return 1;
    }

    public void K(j p0, k0 p1, String p2, long p3, Long p4, a0 p5, boolean p6, c p7, i p8) {
        boolean var1 = p0.h();
        b.a(var1);
        String var3 = p0.K();
        e var4 = this.o0(var3);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 81]
        }
        String var8 = p0.s();
        e var9 = var4.d0(var8);
        InputStream var10 = p1.b();
        int var11 = var10.read(new byte[8192]);
        if (var11 <= 0) {
            // jump to target [offset 27]
        }
        ByteBuffer var15 = ByteBuffer.wrap(new byte[8192], 0, var11);
        var9.j(0L, r1, var15);
        if (p8 == null || p8 == 0) {
            // jump to target [offset -16]
        }
        p8.a(0L, r1, p3, r9);
        if (p4 == null || p4 == 0) {
            // jump to target [offset 17]
        }
        long var24 = p4.longValue();
        if (var11 <= 0) {
            // jump to target [offset 9]
        }
        long var28 = p4.longValue();
        var9.J0(var28, r9);
        var9.close();
        var10.close();
        var9.printStackTrace();
        return;
        t var34 = new t();
        throw var34;
        j var36 = new j(var34);
        throw var36;
        String var38 = var34.getMessage();
        if (var38 == null || var38 == 0) {
            // jump to target [offset 54]
        }
        String var42 = var34.getMessage();
        boolean var43 = var42.startsWith("Could not write");
        if (var43 == null || var43 == 0) {
            // jump to target [offset 42]
        }
        q var47 = q.i();
        Context var48 = this.p();
        boolean var49 = var47.a(var48);
        if (var49 == null || var49 == 0) {
            // jump to target [offset 53]
        }
        b var53 = c.h();
        b var54 = var53.f();
        b var55 = var54.d("!!USB writeFile 1 : could not write");
        String var56 = var34.getMessage();
        b var57 = var55.g(var56);
        var57.h();
        b var59 = c.h();
        b var60 = var59.f();
        b var61 = var60.d("!!USB writeFile 3");
        String var62 = var34.getMessage();
        b var63 = var61.g(var62);
        var63.h();
        q var65 = q.i();
        Context var66 = this.p();
        boolean var67 = var65.a(var66);
        if (var67 == null || var67 == 0) {
            // jump to target [offset 8]
        }
        j var71 = new j(var34);
        throw var71;
        h0 var73 = new h0(var34);
        throw var73;
        if (var10 == null || var10 == 0) {
            // jump to target [offset 10]
        }
        var10.close();
        var73.printStackTrace();
        throw var34;
    }

    public void L(j p0, j p1, c p2, i p3) {
        k0 var1 = this.s(p0);
        String var2 = p0.m();
        long var3 = p0.i();
        long var4 = p0.j();
        Long var5 = Long.valueOf(var4, r1);
        a0 var6 = p0.u();
        this.K(p1, var1, var2, var3, r5, var5, var6, 0, p2, p3);
        return;
    }

    public void M(j p0, j p1, c p2, i p3) {
        boolean var1 = p1.h();
        b.a(var1);
        String var3 = p0.v();
        e var4 = this.o0(var3);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 76]
        }
        long var8 = var4.getLength();
        String var9 = p0.K();
        String var10 = p1.K();
        boolean var11 = var9.equals(var10);
        if (var11 == null || var11 == 0) {
            // jump to target [offset 14]
        }
        String var15 = p1.s();
        var4.l0(var15);
        e var17 = this.o0(var10);
        if (var17 == null || var17 == 0) {
            // jump to target [offset 32]
        }
        String var21 = var15.s();
        String var22 = p1.s();
        boolean var23 = var21.equals(var22);
        if (var23 != null && var23 != 0) {
            // jump to target [offset 9]
        }
        String var27 = p1.s();
        var4.l0(var27);
        var4.Z(var17);
        if (p3 == null || p3 == 0) {
            // jump to target [offset 5]
        }
        p3.a(var8, r1, var8, r1);
        return;
        j var35 = new j("Target parent does not exist");
        throw var35;
        j var37 = new j("Cannot get source usb file");
        throw var37;
        g.m(var37);
        return;
        var37.printStackTrace();
        g.m(var37);
        return;
    }

    public boolean N(j p0) {
        boolean var1 = this.n0(p0, 1);
        return var1;
    }

    public boolean O(j p0) {
        boolean var1 = this.n0(p0, 0);
        return var1;
    }

    public boolean P() {
        return 0;
    }

    public void Q(j p0) {
        String var1 = p0.v();
        e var2 = this.o0(var1);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 14]
        }
        var2.delete();
        return;
        j var8 = new j("USBFile is null");
        throw var8;
        p0.printStackTrace();
        q var11 = q.i();
        Context var12 = this.p();
        boolean var13 = var11.a(var12);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 23]
        }
        b var17 = c.q("Usb delete 1");
        String var18 = p0.getMessage();
        b var19 = var17.g(var18);
        var19.h();
        g.m(p0);
        return;
        h0 var23 = new h0(p0);
        throw var23;
        p0.printStackTrace();
        g.m(p0);
        return;
        b var28 = c.q("DELETE USB ROOT?");
        String var29 = p0.v();
        b var30 = var28.g(var29);
        var30.h();
        g.m(var23);
        return;
        b var34 = c.h();
        b var35 = var34.f();
        b var36 = var35.d("USB IllegalArgumentException?");
        b var37 = var36.l(var30);
        var37.h();
        g.m(var30);
        return;
    }

    public boolean R(j p0, j p1) {
        return 1;
    }

    public boolean a() {
        if (this.h == null || this.h == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public void b() {
        q var1 = q.i();
        var1.d();
        this.q0(0);
        return;
    }

    public boolean b0() {
        return 1;
    }

    public void m(j p0, String p1, boolean p2, boolean p3, h p4, c p5) {
        this.o(p0, p1, p2, p3, p4, p5);
        return;
    }

    public v1 p0(String p0) {
        o0 var1 = this.v();
        boolean var2 = h1.E(var1, p0);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 14]
        }
        v1 var6 = new v1(this, p0, this.h);
        return var6;
        e var8 = this.o0(p0);
        v1 var9 = new v1(this, p0, var8);
        return var9;
        g.m(p0);
        return 0;
        0.printStackTrace();
        q var14 = q.i();
        Context var15 = this.p();
        boolean var16 = var14.a(var15);
        if (var16 == null || var16 == 0) {
            // jump to target [offset 6]
        }
        g.m(0);
        h0 var21 = new h0(0);
        throw var21;
    }

    public void q0(e p0) {
        this.h = p0;
        return;
    }

    public s1 z() {
        q var1 = q.i();
        long var2 = var1.h();
        q var3 = q.i();
        long var4 = var3.j();
        s1 var5 = new s1(var2, r3, var4, r5, 0);
        return var5;
    }
}
