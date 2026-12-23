// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.file.p (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import ax.c7.h;
import ax.c7.i;
import ax.l6.i;
import ax.q7.c;
import ax.x6.a0;
import ax.x6.c0;
import ax.x6.k0;
import ax.x6.o0;
import java.io.File;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

public class p extends s {

    private static final Logger C;
    static SimpleDateFormat D;
    private static final Map E;
    private c0 A;
    private HashSet B;

    static {
        Logger var1 = Logger.getLogger("FileManager.LibraryFileHelper");
        p.C = var1;
        SimpleDateFormat var3 = new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", Locale.US);
        p.D = var3;
        HashMap var5 = new HashMap();
        p.E = var5;
        p$a var7 = new p$a(c0.n0);
        Object var8 = var5.put(c0.n0, var7);
        p$a var9 = new p$a(c0.Z);
        Object var10 = var5.put(c0.Z, var9);
        p$a var11 = new p$a(c0.X);
        Object var12 = var5.put(c0.X, var11);
        p$a var13 = new p$a(c0.p0);
        Object var14 = var5.put(c0.p0, var13);
        p$a var15 = new p$a(c0.w0);
        Object var16 = var5.put(c0.w0, var15);
        p$a var17 = new p$a(c0.x0);
        Object var18 = var5.put(c0.x0, var17);
        p$a var19 = new p$a(c0.z0);
        Object var20 = var5.put(c0.z0, var19);
        p$a var21 = new p$a(c0.D0);
        Object var22 = var5.put(c0.D0, var21);
        return;
    }

    public p() {
        super();
        return;
    }

    public static void Z1(i p0, j p1) {
        String var1 = p0.y();
        j var2 = p0.A(var1);
        b var3 = b.k();
        List var4 = var3.g(var2);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 20]
        }
        ArrayList var8 = new ArrayList(var4);
        boolean var9 = var8.remove(p1);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 9]
        }
        b var13 = b.k();
        var13.m(var2, var8);
        return;
    }

    private void a2(j p0) {
        if (this.B == null || this.B == 0) {
            // jump to target [offset 38]
        }
        Iterator var4 = this.B.iterator();
        boolean var5 = var4.hasNext();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 28]
        }
        Object var9 = var4.next();
        if (var9 == null || var9 == 0) {
            // jump to target [offset -12]
        }
        String var13 = var9.v();
        String var14 = p0.v();
        boolean var15 = var13.equals(var14);
        if (var15 == null || var15 == 0) {
            // jump to target [offset -26]
        }
        var4.remove();
        return;
    }

    private j d2(j p0) {
        c0 var1 = this.c2();
        Object var2 = p.E.get(var1);
        String var3 = p0.w1();
        o0 var4 = p0.s0();
        if (var3 == null || var3 == 0) {
            // jump to target [offset 23]
        }
        File var8 = p0.w0();
        File var9 = new File(var8, var3);
        boolean var10 = var9.exists();
        if (var10 == null || var10 == 0) {
            // jump to target [offset 8]
        }
        q var14 = new q(this, var9, var2, var4);
        return var14;
        p.C.fine("WARN : GetFirstFileInfoFromDirectory ListFiles");
        j var17 = this.j2(var14);
        return var17;
    }

    private q e2(String p0) {
        String var1 = this.y();
        j var2 = this.A(var1);
        b var3 = b.k();
        List var4 = var3.g(var2);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 31]
        }
        Iterator var8 = var4.iterator();
        boolean var9 = var8.hasNext();
        if (var9 == null || var9 == 0) {
            // jump to target [offset 21]
        }
        Object var13 = var8.next();
        String var14 = var13.v();
        boolean var15 = var14.equals(p0);
        if (var15 == null || var15 == 0) {
            // jump to target [offset -20]
        }
        return var13;
        return 0;
    }

    private j f2(j p0) {
        Object var1 = p.E.get(c0.n0);
        File var2 = p0.w0();
        File[] var3 = var2.listFiles(var1);
        if (r2 <= 0) {
            // jump to target [offset 15]
        }
        o0 var7 = p0.s0();
        q var8 = new q(this, var3[0], var1, var7);
        return var8;
        return 0;
    }

    public static String g2(i p0) {
        if (p0 != i.I0) {
            // jump to target [offset 9]
        }
        File var4 = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MUSIC);
        if (var4 != i.J0) {
            // jump to target [offset 9]
        }
        File var8 = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MOVIES);
        if (var8 != i.H0) {
            // jump to target [offset 9]
        }
        File var12 = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES);
        if (var12 != i.K0) {
            // jump to target [offset 27]
        }
        boolean var16 = t.G0();
        if (var16 == null || var16 == 0) {
            // jump to target [offset 9]
        }
        File var20 = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS);
        File var21 = n.y();
        File var22 = new File(var21, "Documents");
        File var23 = Environment.getExternalStorageDirectory();
        b var24 = c.h();
        b var25 = var24.d("UNKNOWN LIBRARY LOCATION!!!!!!");
        String var26 = var22.A();
        b var27 = var25.g(var26);
        var27.h();
        boolean var29 = var23.exists();
        if (var29 != null && var29 != 0) {
            // jump to target [offset 5]
        }
        boolean var33 = var23.mkdirs();
        String var34 = var23.getAbsolutePath();
        return var34;
    }

    private void h2(String p0) {
        q var1 = this.e2(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 6]
        }
        var1.U(-3);
        return;
    }

    private boolean i2(j p0) {
        if (this.B != null && this.B != 0) {
            // jump to target [offset 4]
        }
        return 0;
        Iterator var5 = this.B.iterator();
        boolean var6 = var5.hasNext();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 29]
        }
        Object var10 = var5.next();
        String var11 = p0.v();
        String var12 = var10.v();
        boolean var13 = var11.equals(var12);
        if (var13 == null || var13 == 0) {
            // jump to target [offset -24]
        }
        var5.remove();
        return 1;
        throw p0;
    }

    public j A(String p0) {
        File var1 = new File(p0);
        c0 var2 = this.c2();
        Object var3 = p.E.get(var2);
        q var4 = new q(this, var1, var3, 0);
        return var4;
    }

    public InputStream B(String p0, String p1, String p2) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 41]
        }
        boolean var4 = e0.N(p0);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 35]
        }
        q var8 = this.e2(p1);
        if (var8 != null && var8 != 0) {
            // jump to target [offset 9]
        }
        j var12 = this.A(p1);
        j var13 = this.b2(var12);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 11]
        }
        String var17 = var13.v();
        InputStream var18 = super.B(p0, var17, p2);
        return var18;
        InputStream var20 = b.n();
        return var20;
        InputStream var22 = super.B(var20, var17, p2);
        return var22;
    }

    public t C0(File p0, o0 p1, boolean p2) {
        if (p2 == null || p2 == 0) {
            // jump to target [offset 26]
        }
        t var4 = new t(this, p0, p1, 1);
        c0 var5 = this.c2();
        Object var6 = p.E.get(var5);
        q var7 = new q(this, var4, var6);
        return var7;
        c0 var9 = this.c2();
        Object var10 = p.E.get(var9);
        q var11 = new q(this, var7, var10, var6);
        return var11;
    }

    public List D(j p0, i$f p1) {
        ArrayList var1 = new ArrayList();
        boolean var2 = h1.F(p0);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 59]
        }
        b var6 = b.k();
        boolean var7 = var6.f(p0);
        if (var7 == null || var7 == 0) {
            // jump to target [offset 16]
        }
        b var11 = b.k();
        List var12 = var11.g(p0);
        List var13 = this.k2(p0, var12, 0);
        return var13;
        Context var15 = this.p();
        r var16 = r.C(var15, 0);
        Object var17 = var16.l();
        b var18 = b.k();
        List var19 = var18.g(var13);
        return var19;
        var19.printStackTrace();
        var19.printStackTrace();
        List var23 = super.D(0, var18);
        if (var23 == null || var23 == 0) {
            // jump to target [offset 45]
        }
        p$a var27 = 0.t1();
        Iterator var28 = var23.iterator();
        boolean var29 = var28.hasNext();
        if (var29 == null || var29 == 0) {
            // jump to target [offset 31]
        }
        Object var33 = var28.next();
        if (var27 == null || var27 == 0) {
            // jump to target [offset 12]
        }
        String var37 = var33.s();
        boolean var38 = var27.b(var37);
        if (var38 == null || var38 == 0) {
            // jump to target [offset -22]
        }
        q var42 = new q(this, var33, var27);
        boolean var43 = var1.add(var42);
        return var1;
    }

    public int E(String p0, String p1) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 38]
        }
        boolean var4 = e0.N(p0);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 32]
        }
        q var8 = this.e2(p1);
        if (var8 != null && var8 != 0) {
            // jump to target [offset 9]
        }
        j var12 = this.A(p1);
        j var13 = this.b2(var12);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 11]
        }
        String var17 = var13.v();
        int var18 = super.E(p0, var17);
        return var18;
        return 0;
        int var21 = super.E(0, var17);
        return var21;
    }

    public String F(j p0) {
        i var1 = this.u();
        boolean var2 = i.g0(var1);
        if (var2 != null && var2 != 0) {
            // jump to target [offset 32]
        }
        boolean var6 = t.u1();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 11]
        }
        c0 var10 = p0.x();
        if (c0.v0 != var10) {
            // jump to target [offset 3]
        }
        String var14 = p0.r();
        boolean var15 = "epub".equals(var14);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var20 = 0.isDirectory();
        if (var20 == null || var20 == 0) {
            // jump to target [offset 7]
        }
        String var24 = e0.Y(0);
        return var24;
        String var26 = e0.b0(var24);
        return var26;
    }

    public void K(j p0, k0 p1, String p2, long p3, Long p4, a0 p5, boolean p6, c p7, i p8) {
        super.K(p0, p1, p2, p3, r5, p4, p5, p6, p7, p8);
        String var2 = p0.K();
        this.h2(var2);
        return;
    }

    public void L(j p0, j p1, c p2, i p3) {
        super.L(p0, p1, p2, p3);
        return;
    }

    public void L0(j p0, List p1, boolean p2, String p3, boolean p4, h p5) {
        List var1 = e0.k(p1, p3, p4, 1);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return;
        if ((p0 instanceof q) == null || (p0 instanceof q) == 0) {
            // jump to target [offset 40]
        }
        p$a var9 = p0.t1();
        if (var9 == null || var9 == 0) {
            // jump to target [offset 35]
        }
        Iterator var13 = var1.iterator();
        boolean var14 = var13.hasNext();
        if (var14 == null || var14 == 0) {
            // jump to target [offset 25]
        }
        Object var18 = var13.next();
        String var19 = var18.s();
        boolean var20 = var9.b(var19);
        if (var20 != null && var20 != 0) {
            // jump to target [offset -20]
        }
        var13.remove();
        b.f();
        p5.c0(var1, p2);
        return;
    }

    public void M(j p0, j p1, c p2, i p3) {
        super.M(p0, p1, p2, p3);
        boolean var2 = this.X1(p0);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 81]
        }
        String var6 = this.y();
        j var7 = this.A(var6);
        b var8 = b.k();
        List var9 = var8.g(var7);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 63]
        }
        boolean var13 = var9.contains(p0);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 57]
        }
        ArrayList var17 = new ArrayList(var9);
        boolean var18 = var17.remove(p0);
        boolean var19 = this.i2(p0);
        boolean var20 = d0.n2(p1);
        if (var20 != null && var20 != 0) {
            // jump to target [offset 32]
        }
        String var24 = p1.v();
        j var25 = this.A(var24);
        boolean var26 = var17.add(var25);
        if (var19 == null || var19 == 0) {
            // jump to target [offset 19]
        }
        String var30 = p0.K();
        String var31 = p1.K();
        boolean var32 = var30.equals(var31);
        if (var32 == null || var32 == 0) {
            // jump to target [offset 5]
        }
        this.Y1(var25);
        b var37 = b.k();
        var37.m(var7, var17);
        String var39 = p0.K();
        String var40 = p1.K();
        boolean var41 = var39.equals(var40);
        if (var41 != null && var41 != 0) {
            // jump to target [offset 16]
        }
        String var45 = p0.K();
        this.h2(var45);
        String var47 = p1.K();
        this.h2(var47);
        return;
    }

    public boolean N(j p0) {
        boolean var1 = super.N(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 5]
        }
        this.Y1(p0);
        return var1;
    }

    public void Q(j p0) {
        boolean var1 = p0.isDirectory();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 44]
        }
        List var5 = this.e0(p0);
        int var6 = var5.size();
        if (var6 != null && var6 != 0) {
            // jump to target [offset 8]
        }
        p.Z1(this, p0);
        this.a2(p0);
        if ((p0 instanceof t) == null || (p0 instanceof t) == 0) {
            // jump to target [offset 31]
        }
        String var15 = p0.v();
        o0 var16 = p0.s0();
        String var17 = var16.e();
        boolean var18 = var15.equals(var17);
        if (var18 == null || var18 == 0) {
            // jump to target [offset 10]
        }
        return;
        String var23 = p0.K();
        this.h2(var23);
        super.Q(p0);
        return;
    }

    public boolean X1(j p0) {
        boolean var1 = p0.isDirectory();
        return var1;
    }

    public void Y1(j p0) {
        String var1 = p0.K();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 49]
        }
        i var5 = this.u();
        String var6 = p.g2(var5);
        boolean var7 = var1.equals(var6);
        if (var7 == null || var7 == 0) {
            // jump to target [offset 35]
        }
        if (this.B != null && this.B != 0) {
            // jump to target [offset 12]
        }
        HashSet var14 = new HashSet();
        this.B = var14;
        boolean var16 = i.k(var14, p0);
        if (var16 != null && var16 != 0) {
            // jump to target [offset 15]
        }
        String var20 = p0.v();
        j var21 = this.A(var20);
        boolean var22 = this.B.add(var21);
        return;
        throw var21;
    }

    public j b2(j p0) {
        File var1 = p0.w0();
        File var2 = new File(var1, ".folderimage");
        boolean var3 = var2.exists();
        if (var3 == null || var3 == 0) {
            // jump to target [offset 30]
        }
        boolean var7 = var2.isDirectory();
        if (var7 != null && var7 != 0) {
            // jump to target [offset 24]
        }
        Object var11 = p.E.get(c0.n0);
        o0 var12 = p0.s0();
        q var13 = new q(this, var2, var11, var12);
        return var13;
        j var15 = this.d2(var12);
        i var16 = this.u();
        if (var16 != i.I0) {
            // jump to target [offset 22]
        }
        if (var15 == null || var15 == 0) {
            // jump to target [offset 20]
        }
        String var23 = var15.v();
        InputStream var24 = this.N0(var23);
        if (var24 != null && var24 != 0) {
            // jump to target [offset 7]
        }
        j var28 = this.f2(var12);
        return var28;
        var24.close();
        return var15;
    }

    public c0 c2() {
        if (this.A != null && this.A != 0) {
            // jump to target [offset 12]
        }
        i var4 = this.u();
        c0 var5 = d0.j(var4);
        this.A = var5;
        return var5;
    }

    public j j2(q p0) {
        List var1 = this.e0(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 53]
        }
        Iterator var5 = var1.iterator();
        boolean var6 = var5.hasNext();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 34]
        }
        Object var10 = var5.next();
        boolean var11 = var10.isHidden();
        if (var11 == null || var11 == 0) {
            // jump to target [offset 3]
        }
        if (0 != null && 0 != 0) {
            // jump to target [offset 8]
        }
        long var18 = var10.j();
        long var19 = var10.j();
        if (r9 <= 0) {
            // jump to target [offset -33]
        }
        int var23 = var1.size();
        p0.U(var23);
        if (0 == null || 0 == 0) {
            // jump to target [offset 13]
        }
        String var28 = 0.s();
        p0.z1(var28);
        p0.y1(var19, r3);
        return 0;
        return 0;
    }

    public List k2(j p0, List p1, boolean p2) {
        if (p1 != null && p1 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        boolean var5 = h1.F(0);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 57]
        }
        if (this.B == null || this.B == 0) {
            // jump to target [offset 53]
        }
        ArrayList var12 = new ArrayList(p1);
        Iterator var13 = this.B.iterator();
        boolean var14 = var13.hasNext();
        if (var14 == null || var14 == 0) {
            // jump to target [offset 25]
        }
        Object var18 = var13.next();
        boolean var19 = var18.h();
        if (var19 == null || var19 == 0) {
            // jump to target [offset -16]
        }
        boolean var23 = i.k(p1, var18);
        if (var23 != null && var23 != 0) {
            // jump to target [offset -22]
        }
        boolean var27 = var12.add(var18);
        if (1 == null || 1 == 0) {
            // jump to target [offset 10]
        }
        b var31 = b.k();
        var31.m(0, var12);
        if (p2 == null || p2 == 0) {
            // jump to target [offset 30]
        }
        Iterator var36 = var12.iterator();
        boolean var37 = var36.hasNext();
        if (var37 == null || var37 == 0) {
            // jump to target [offset 20]
        }
        Object var41 = var36.next();
        boolean var42 = var41.h0();
        if (var42 == null || var42 == 0) {
            // jump to target [offset -18]
        }
        j var46 = this.j2(var41);
        return var12;
    }
}
