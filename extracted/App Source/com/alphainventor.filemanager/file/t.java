// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.file.t (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import android.database.Cursor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import ax.l7.a;
import ax.s6.o;
import ax.x6.a0;
import ax.x6.l;
import ax.x6.o0;
import java.io.File;
import java.util.logging.Logger;

public class t extends l {

    private static final Logger a1;
    private String A0;
    private Boolean B0;
    private Long C0;
    private Long D0;
    private Long E0;
    public Boolean F0;
    public Boolean G0;
    private Boolean H0;
    private Boolean I0;
    private Boolean J0;
    private Uri K0;
    private Boolean L0;
    private Boolean M0;
    private Boolean N0;
    private int O0;
    private String P0;
    private String Q0;
    private o0 R0;
    private boolean S0;
    private Boolean T0;
    private t$b U0;
    File V0;
    private String W0;
    private boolean X0;
    private boolean Y0;
    String Z0;
    protected s v0;
    protected File w0;
    private String x0;
    private String y0;
    private String z0;

    static {
        Logger var1 = Logger.getLogger("FileManager.LocalFileInfo");
        t.a1 = var1;
        return;
    }

    public t(s p0, Uri p1, o0 p2, String p3, Cursor p4) {
        super(p0);
        this.U0 = t$b.q;
        this.W0 = "no_constructor";
        this.v0 = p0;
        m var5 = new m(p4);
        if (var5.a == null || var5.a == 0) {
            // jump to target [offset 17]
        }
        boolean var9 = var5.a.endsWith("/");
        if (var9 == null || var9 == 0) {
            // jump to target [offset 11]
        }
        String var13 = var5.a.replaceAll(".$", "_");
        Context var14 = this.q();
        String var15 = n.q(var14, p2, p1, 1, p3, var5);
        boolean var16 = h1.K(p3, var15, 1);
        if (var16 == null || var16 == 0) {
            // jump to target [offset 379]
        }
        String var20 = h1.p(p3, var15, 1);
        String var21 = var20.substring(1);
        boolean var22 = var21.contains("/");
        if (var22 == null || var22 == 0) {
            // jump to target [offset 71]
        }
        String var26 = var21.replaceAll("/", "_");
        String var27 = h1.R(p3, var26);
        int var28 = var26.length();
        if (var28 <= 12) {
            // jump to target [offset 56]
        }
        b var32 = c.h();
        b var33 = var32.f();
        b var34 = var33.b("LOCAL DOCUMENT FILE NAME FIXED UNUSUAL");
        b var35 = var34.j();
        StringBuilder var36 = l.m("file:", p3, ",");
        StringBuilder var37 = var36.append(var5.b);
        StringBuilder var38 = var36.append(",");
        StringBuilder var39 = var36.append(var5.a);
        StringBuilder var40 = var36.append(",root:");
        StringBuilder var41 = var36.append(p1);
        String var42 = var36.toString();
        b var43 = var35.g(var42);
        var43.h();
        boolean var45 = TextUtils.isEmpty(var5.b);
        if (var45 == null || var45 == 0) {
            // jump to target [offset 47]
        }
        b var49 = l.d("empty local document displayname");
        StringBuilder var50 = new StringBuilder("id:");
        StringBuilder var51 = var50.append(var5.a);
        StringBuilder var52 = var50.append(",root:");
        StringBuilder var53 = var50.append(p1);
        StringBuilder var54 = var50.append(",parent:");
        StringBuilder var55 = var50.append(p3);
        String var56 = var50.toString();
        b var57 = var49.g(var56);
        var57.h();
        boolean var59 = var5.b.contains("/");
        if (var59 == null || var59 == 0) {
            // jump to target [offset 11]
        }
        String var63 = var5.b.replaceAll("/", ",parent:");
        String var64 = h1.R(p3, var63);
        String var65 = h1.R(p3, var5.b);
        if (var65 == null || var65 == 0) {
            // jump to target [offset 103]
        }
        boolean var69 = var65.equalsIgnoreCase(var27);
        if (var69 != null && var69 != 0) {
            // jump to target [offset 97]
        }
        boolean var73 = "/".equals(var27);
        if (var73 != null && var73 != 0) {
            // jump to target [offset 91]
        }
        StringBuilder var77 = l.m("LOCAL DOCUMENT FILE NAME CONFLICT:", p3, ",");
        a0.m(var77, var5.b, ",", var65, ",");
        StringBuilder var79 = var77.append(var27);
        String var80 = var77.toString();
        FileManagerApp.b(var80);
        if (var43 == null || var43 == 0) {
            // jump to target [offset 8]
        }
        b.e("DOCUMENT PATH CONFLICT");
        b var86 = c.h();
        b var87 = var86.f();
        b var88 = var87.b("LOCAL DOCUMENT FILE NAME CONFLICT 1");
        b var89 = var88.j();
        StringBuilder var90 = l.m("parent:", p3, ",");
        StringBuilder var91 = var90.append(var5.b);
        StringBuilder var92 = var90.append(",");
        StringBuilder var93 = var90.append(var5.a);
        StringBuilder var94 = var90.append(",root:");
        StringBuilder var95 = var90.append(p1);
        String var96 = var90.toString();
        b var97 = var89.g(var96);
        var97.h();
        a.m("path conflict");
        throw 0;
        if (var96 != null && var96 != 0) {
            // jump to target [offset 35]
        }
        b var104 = c.h();
        b var105 = var104.b("LOCAL DOCUMENT FILE PATH NULL");
        StringBuilder var106 = l.m("file:", p3, ",");
        a0.m(var106, var5.b, ",", "path conflict", ",");
        StringBuilder var108 = var106.append(var96);
        String var109 = var106.toString();
        b var110 = var105.g(var109);
        var110.h();
        this.K0 = p1;
        File var113 = new File(var96);
        this.w0 = var113;
        this.y0 = var96;
        boolean var116 = var5.d();
        Boolean var117 = Boolean.valueOf(var116);
        this.H0 = var117;
        this.B0 = Boolean.FALSE;
        boolean var120 = var5.b();
        // ... (40 additional opcodes)
    }

    public t(s p0, o0 p1, a p2) {
        super(p0);
        this.U0 = t$b.q;
        this.W0 = "no_constructor";
        this.v0 = p0;
        this.X0 = 1;
        File var6 = new File(p2.q);
        this.w0 = var6;
        Boolean var8 = Boolean.valueOf(p2.Z);
        this.H0 = var8;
        Boolean var10 = Boolean.valueOf(p2.n0);
        this.B0 = var10;
        Boolean var12 = Boolean.valueOf(p2.o0);
        this.J0 = var12;
        Boolean var14 = Boolean.valueOf(p2.p0);
        this.I0 = var14;
        Long var16 = Long.valueOf(p2.q0, r1);
        this.E0 = var16;
        Long var18 = Long.valueOf(p2.r0, r1);
        this.C0 = var18;
        Boolean var20 = Boolean.valueOf(p2.Y);
        this.G0 = var20;
        this.A0 = p2.X;
        this.y0 = p2.q;
        this.R0 = p1;
        if (p1 != null && p1 != 0) {
            // jump to target [offset 5]
        }
        this.l0();
        return;
    }

    public t(s p0, t p1) {
        super(p0);
        this.U0 = t$b.q;
        this.W0 = "no_constructor";
        this.v0 = p0;
        this.K0 = p1.K0;
        this.w0 = p1.w0;
        this.y0 = p1.y0;
        this.H0 = p1.H0;
        this.B0 = p1.B0;
        this.J0 = p1.J0;
        this.I0 = p1.I0;
        this.E0 = p1.E0;
        this.C0 = p1.C0;
        this.R0 = p1.R0;
        this.X0 = p1.X0;
        this.Y0 = p1.Y0;
        this.z0 = p1.z0;
        this.D0 = p1.D0;
        if (p1.R0 != null && p1.R0 != 0) {
            // jump to target [offset 5]
        }
        this.l0();
        this.W0 = "constructor 2";
        return;
    }

    public t(s p0, File p1, o0 p2) {
        this(p0, p1, p2, 0);
        return;
    }

    public t(s p0, File p1, o0 p2, boolean p3) {
        super(p0);
        this.U0 = t$b.q;
        this.W0 = "no_constructor";
        this.v0 = p0;
        b.b(p1);
        this.w0 = p1;
        this.Y0 = p3;
        String var8 = p1.getAbsolutePath();
        if (p3 == null || p3 == 0) {
            // jump to target [offset 11]
        }
        String var12 = m0.f(var8);
        this.y0 = var12;
        this.z0 = var8;
        this.y0 = var8;
        this.z0 = var8;
        this.R0 = p2;
        if (p2 != null && p2 != 0) {
            // jump to target [offset 5]
        }
        this.l0();
        this.W0 = "constructor 1";
        return;
    }

    public t(s p0, File p1, o0 p2, boolean p3, boolean p4, boolean p5, boolean p6, long p7, long p8) {
        this(p0, p1, p2);
        Boolean var2 = Boolean.valueOf(p3);
        this.H0 = var2;
        Boolean var4 = Boolean.valueOf(p4);
        this.B0 = var4;
        Boolean var6 = Boolean.valueOf(p5);
        this.J0 = var6;
        Boolean var8 = Boolean.valueOf(p6);
        this.I0 = var8;
        Long var10 = Long.valueOf(p7, r9);
        this.E0 = var10;
        Long var12 = Long.valueOf(p8, r11);
        this.C0 = var12;
        return;
    }

    public t(s p0, File p1, File p2, o0 p3, boolean p4) {
        this(p0, p2, p3, p4);
        this.V0 = p1;
        return;
    }

    private static int A0(String p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        int var5 = p0.length();
        if (var5 != null && var5 != 0) {
            // jump to target [offset 3]
        }
        return 1;
        if (var5 <= 0) {
            // jump to target [offset 15]
        }
        char var13 = p0.charAt(r3);
        if (var13 != h1.b) {
            // jump to target [offset 5]
        }
        if (var5 != null && var5 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        if (0 >= var5) {
            // jump to target [offset 15]
        }
        char var24 = p0.charAt(0);
        if (var24 != h1.b) {
            // jump to target [offset 4]
        }
        return 1;
    }

    private static String C0(String p0, String p1) {
        int var1 = p1.length();
        int var2 = p0.length();
        if (var2 <= var1) {
            // jump to target [offset 33]
        }
        char var6 = p0.charAt(var1);
        if (var6 == h1.b) {
            // jump to target [offset 3]
        }
        int var10 = p0.length();
        if (var10 > var1) {
            // jump to target [offset 3]
        }
        return 0;
        int var15 = p0.indexOf(h1.b, var1);
        if (var15 >= 0) {
            // jump to target [offset 3]
        }
        return p0;
        String var20 = p0.substring(0, var15);
        return var20;
        return 0;
    }

    private boolean H0() {
        File var1 = this.w0();
        Path var2 = FileRetargetClass.toPath(var1);
        Path var3 = var2.toAbsolutePath();
        boolean var4 = Files.isDirectory(var3, new LinkOption[0]);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 32]
        }
        DirectoryStream var8 = Files.newDirectoryStream(var3);
        Iterator var9 = var8.iterator();
        boolean var10 = var9.hasNext();
        var8.close();
        return var10;
        if (var8 == null || var8 == 0) {
            // jump to target [offset 10]
        }
        var8.close();
        var10.addSuppressed(var8);
        throw var10;
        return 0;
        int var20 = this.k(1);
        if (var20 <= 0) {
            // jump to target [offset 3]
        }
        return 1;
    }

    private boolean I0() {
        boolean var1 = t.Z1();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        i var6 = this.G();
        if (var6 != i.w0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var11 = this.Z();
        if (var11 != null && var11 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        if (this.E0 != null && this.E0 != 0) {
            // jump to target [offset 5]
        }
        long var19 = this.i();
        long var20 = this.w0.length();
        if (this.w0 != null && this.w0 != 0) {
            // jump to target [offset 14]
        }
        long var24 = this.E0.longValue();
        if (this.E0 == null || this.E0 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public static boolean L0(o0 p0, String p1) {
        String var1 = h1.w(p0, p1, Boolean.TRUE);
        int var2 = t.A0(var1);
        if (var2 != 3) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public static boolean P0(String p0) {
        boolean var1 = h1.H("/Android", p0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 21]
        }
        boolean var5 = h1.H("/Android/obb", p0);
        if (var5 != null && var5 != 0) {
            // jump to target [offset 13]
        }
        boolean var9 = h1.H("/Android/data", p0);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    public static boolean T0(t p0, t p1) {
        o0 var1 = p0.s0();
        o0 var2 = p1.s0();
        if (var1 == var2) {
            // jump to target [offset 3]
        }
        return 0;
        o0 var7 = p0.s0();
        boolean var8 = i.I(var7);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 13]
        }
        int var12 = p0.G0();
        int var13 = p1.G0();
        if (var12 == var13) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    private boolean V0() {
        if (this.y0 == null || this.y0 == 0) {
            // jump to target [offset 12]
        }
        boolean var4 = this.y0.equals("/");
        if (var4 == null || var4 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public static boolean c0(t p0, boolean p1) {
        p0.S0 = p1;
        return p1;
    }

    private boolean e0() {
        Context var1 = this.q();
        boolean var2 = j.l(var1);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 14]
        }
        j var6 = j.G();
        boolean var7 = var6.q0();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    private void e1(o p0, boolean p1, boolean p2, boolean p3, boolean p4) {
        Long var1 = Long.valueOf(0L, r1);
        if (p0.e == null || p0.e == 0) {
            // jump to target [offset 43]
        }
        if (p3 == null || p3 == 0) {
            // jump to target [offset 10]
        }
        Long var8 = Long.valueOf(p0.a, p0.e);
        this.E0 = var8;
        if (p1 == null || p1 == 0) {
            // jump to target [offset 10]
        }
        Boolean var13 = Boolean.valueOf(p0.b);
        this.H0 = var13;
        if (p2 == null || p2 == 0) {
            // jump to target [offset 10]
        }
        Long var18 = Long.valueOf(p0.c, var13);
        this.C0 = var18;
        if (p4 == null || p4 == 0) {
            // jump to target [offset 6]
        }
        this.G0 = Boolean.TRUE;
        this.F0 = Boolean.TRUE;
        return;
        if (p4 == null || p4 == 0) {
            // jump to target [offset 6]
        }
        this.G0 = Boolean.FALSE;
        this.F0 = Boolean.FALSE;
        if (var8 == null || var8 == 0) {
            // jump to target [offset 4]
        }
        this.E0 = p0.a;
        if (p2 == null || p2 == 0) {
            // jump to target [offset 4]
        }
        this.C0 = p0.a;
        if (var13 == null || var13 == 0) {
            // jump to target [offset 8]
        }
        if (this.H0 != null && this.H0 != 0) {
            // jump to target [offset 4]
        }
        this.H0 = Boolean.FALSE;
        return;
    }

    private boolean g0(boolean p0, boolean p1) {
        boolean var1 = this.V0();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        boolean var6 = t.T1();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 34]
        }
        if (this.F0 == null || this.F0 == 0) {
            // jump to target [offset 10]
        }
        if (p1 == null || p1 == 0) {
            // jump to target [offset 3]
        }
        boolean var16 = this.F0.booleanValue();
        o var17 = this.F0();
        Boolean var18 = Boolean.valueOf(var17.e);
        this.F0 = var18;
        boolean var20 = this.w0.exists();
        boolean var21 = this.w0.exists();
        boolean var22 = this.Z();
        if (var22 == null || var22 == 0) {
            // jump to target [offset 15]
        }
        if (p0 == null || p0 == 0) {
            // jump to target [offset 5]
        }
        if (var21 == null || var21 == 0) {
            // jump to target [offset 3]
        }
        boolean var32 = this.j1();
        Boolean var33 = Boolean.valueOf(var32);
        0.printStackTrace();
        o0 var35 = this.I();
        String var36 = var35.e();
        StringBuilder var37 = new StringBuilder("exist:");
        boolean var38 = this.w0.exists();
        StringBuilder var39 = var37.append(var38);
        StringBuilder var40 = var37.append(",root:");
        StringBuilder var41 = var37.append(var36);
        String var42 = var37.toString();
        i var43 = this.G();
        if (var43 == null || var43 == 0) {
            // jump to target [offset 23]
        }
        StringBuilder var47 = g.e(var42, ",loc:");
        i var48 = this.G();
        String var49 = var48.toString();
        StringBuilder var50 = var47.append(var49);
        String var51 = var47.toString();
        o0 var52 = this.s0();
        if (var52 == null || var52 == 0) {
            // jump to target [offset 21]
        }
        StringBuilder var56 = g.e(var51, ",base:");
        o0 var57 = this.s0();
        String var58 = var57.k();
        StringBuilder var59 = var56.append(var58);
        String var60 = var56.toString();
        b var61 = c.h();
        b var62 = var61.f();
        b var63 = var62.d("SDCARD EXISTS UNKNOWN");
        b var64 = var63.l(0);
        b var65 = var64.g(var60);
        var65.h();
        boolean var67 = this.j1();
        Boolean var68 = Boolean.valueOf(var67);
        b var69 = c.h();
        b var70 = var69.f();
        b var71 = var70.d("SDCARD EXIST RETRY SUCCESS");
        StringBuilder var72 = new StringBuilder(var60);
        boolean var73 = this.w0.exists();
        StringBuilder var74 = var72.append(var73);
        String var75 = var72.toString();
        b var76 = var71.g(var75);
        var76.h();
        b var78 = c.h();
        b var79 = var78.f();
        b var80 = var79.d("SDCARD EXIST RETRY ERROR");
        b var81 = var80.l(var76);
        StringBuilder var82 = new StringBuilder(var60);
        boolean var83 = this.w0.exists();
        StringBuilder var84 = var82.append(var83);
        String var85 = var82.toString();
        b var86 = var81.g(var85);
        var86.h();
        b var88 = c.h();
        b var89 = var88.f();
        b var90 = var89.d("SDCARD FILE NOT EXIST");
        b var91 = var90.l(var86);
        StringBuilder var92 = new StringBuilder(var83);
        boolean var93 = this.w0.exists();
        StringBuilder var94 = var92.append(var93);
        String var95 = var92.toString();
        b var96 = var91.g(var95);
        var96.h();
        if (Build$VERSION.SDK_INT >= 23) {
            // jump to target [offset 3]
        }
        o0 var101 = this.s0();
        String var102 = var101.e();
        if (var102 == null || var102 == 0) {
            // jump to target [offset -287]
        }
        Context var106 = this.q();
        String var107 = h.I(var106, var102);
        boolean var108 = n.N(var107);
        if (var108 != null && var108 != 0) {
            // jump to target [offset -301]
        }
        boolean var112 = n.K(var107);
        if (var112 != null && var112 != 0) {
            // jump to target [offset -307]
        }
        if (var107 == null || var107 == 0) {
            // jump to target [offset -309]
        }
        b var119 = l.d("CLEAR ROOT URI OVER 23");
        StringBuilder var120 = new StringBuilder("location:");
        // ... (191 additional opcodes)
    }

    private void g1() {
        boolean var1 = this.w0.isDirectory();
        Boolean var2 = Boolean.valueOf(var1);
        this.H0 = var2;
        this.q0();
        return;
    }

    private boolean j1() {
        Context var1 = this.q();
        m var2 = n.j(var1, this);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 50]
        }
        Long var6 = Long.valueOf(var2.e, r2);
        this.E0 = var6;
        boolean var8 = var2.a();
        Boolean var9 = Boolean.valueOf(var8);
        this.J0 = var9;
        boolean var11 = var2.b();
        Boolean var12 = Boolean.valueOf(var11);
        this.I0 = var12;
        boolean var14 = var2.d();
        Boolean var15 = Boolean.valueOf(var14);
        this.H0 = var15;
        Long var17 = Long.valueOf(var2.d, var15);
        this.C0 = var17;
        return 1;
        Long var20 = Long.valueOf(0L, var15);
        this.E0 = var20;
        this.J0 = Boolean.FALSE;
        this.I0 = Boolean.FALSE;
        return 0;
    }

    private void l0() {
        boolean var1 = h1.C(this.y0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 90]
        }
        b var5 = c.h();
        b var6 = var5.b("GLFLFI 2:");
        b var7 = var6.f();
        b var8 = var7.j();
        StringBuilder var9 = new StringBuilder("location:");
        i var10 = this.G();
        StringBuilder var11 = var9.append(var10);
        StringBuilder var12 = var9.append(",path:");
        StringBuilder var13 = var9.append(this.y0);
        StringBuilder var14 = var9.append(",name:");
        String var15 = this.w0.getName();
        StringBuilder var16 = var9.append(var15);
        StringBuilder var17 = var9.append(",");
        String var18 = this.w0.getAbsolutePath();
        StringBuilder var19 = var9.append(var18);
        String var20 = var9.toString();
        b var21 = var8.g(var20);
        var21.h();
        o0 var23 = this.I();
        this.R0 = var23;
        return;
        j var26 = j.G();
        String var27 = this.w0.getAbsolutePath();
        o0 var28 = this.I();
        o0 var29 = var26.K(var27, var28);
        this.R0 = var29;
        return;
    }

    private void l1(boolean p0, boolean p1, boolean p2, boolean p3) {
        boolean var1 = this.U0();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 21]
        }
        c var5 = c.t();
        String var6 = this.v();
        o var7 = var5.y(var6);
        o var8 = this.F0();
        this.e1(var7, p0, p1, p2, p3);
        return;
    }

    private void m0() {
        String var1 = x.e(this, "application/octet-stream");
        this.x0 = var1;
        return;
    }

    private void n1() {
        long var1 = this.w0.lastModified();
        Long var2 = Long.valueOf(var1, r1);
        this.C0 = var2;
        this.r0();
        return;
    }

    private void p0() {
        long var1 = this.E0.longValue();
        if (r4 != null && r4 != 0) {
            // jump to target [offset 82]
        }
        boolean var5 = this.isDirectory();
        if (var5 != null && var5 != 0) {
            // jump to target [offset 76]
        }
        boolean var9 = t.G();
        if (var9 == null || var9 == 0) {
            // jump to target [offset 18]
        }
        boolean var13 = this.Z();
        if (var13 == null || var13 == 0) {
            // jump to target [offset 12]
        }
        boolean var17 = this.j1();
        long var18 = this.E0.longValue();
        long var19 = this.E0.longValue();
        if (r4 != null && r4 != 0) {
            // jump to target [offset 44]
        }
        i var23 = this.G();
        if (var23 != i.B0) {
            // jump to target [offset 36]
        }
        File var27 = this.w0();
        boolean var28 = var27.exists();
        if (var28 != null && var28 != 0) {
            // jump to target [offset 26]
        }
        boolean var32 = this.e0();
        if (var32 == null || var32 == 0) {
            // jump to target [offset 20]
        }
        n0 var36 = n0.Y();
        String var37 = this.v();
        long var38 = var36.s(var37);
        Long var39 = Long.valueOf(var38, var37);
        this.E0 = var39;
        return;
    }

    private void p1() {
        long var1 = this.w0.length();
        Long var2 = Long.valueOf(var1, r1);
        this.E0 = var2;
        this.p0();
        return;
        Long var6 = Long.valueOf(-1L, r1);
        this.E0 = var6;
        return;
    }

    private void q0() {
        boolean var1 = t.F();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 28]
        }
        o0 var5 = this.I();
        if (var5 != o0.f) {
            // jump to target [offset 20]
        }
        boolean var9 = this.R0();
        if (var9 == null || var9 == 0) {
            // jump to target [offset 14]
        }
        boolean var13 = this.H0.booleanValue();
        if (var13 != null && var13 != 0) {
            // jump to target [offset 54]
        }
        this.h1();
        return;
        boolean var19 = this.H0.booleanValue();
        if (var19 != null && var19 != 0) {
            // jump to target [offset 42]
        }
        i var23 = this.G();
        if (var23 != i.B0) {
            // jump to target [offset 34]
        }
        boolean var27 = this.w0.exists();
        if (var27 != null && var27 != 0) {
            // jump to target [offset 26]
        }
        boolean var31 = this.e0();
        if (var31 == null || var31 == 0) {
            // jump to target [offset 20]
        }
        n0 var35 = n0.Y();
        String var36 = this.v();
        boolean var37 = var35.K(var36);
        Boolean var38 = Boolean.valueOf(var37);
        this.H0 = var38;
        return;
    }

    private void r0() {
        long var1 = this.C0.longValue();
        if (r4 != null && r4 != 0) {
            // jump to target [offset 44]
        }
        i var5 = this.G();
        if (var5 != i.B0) {
            // jump to target [offset 36]
        }
        File var9 = this.w0();
        boolean var10 = var9.exists();
        if (var10 != null && var10 != 0) {
            // jump to target [offset 26]
        }
        boolean var14 = this.e0();
        if (var14 == null || var14 == 0) {
            // jump to target [offset 20]
        }
        n0 var18 = n0.Y();
        String var19 = this.v();
        long var20 = var18.n(var19);
        Long var21 = Long.valueOf(var20, var19);
        this.C0 = var21;
        return;
    }

    public static t z0(String p0) {
        k var1 = z.g(p0);
        j var2 = var1.A(p0);
        return var2;
    }

    public String B0() {
        if (this.z0 != null && this.z0 != 0) {
            // jump to target [offset 10]
        }
        String var4 = this.w0.getAbsolutePath();
        this.z0 = var4;
        return var4;
    }

    public String D0() {
        o0 var1 = this.s0();
        boolean var2 = i.I(var1);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 12]
        }
        boolean var6 = this.R0();
        if (var6 != null && var6 != 0) {
            // jump to target [offset 3]
        }
        return this.P0;
        return 0;
    }

    public File E() {
        File var1 = this.w0();
        return var1;
    }

    public Uri E0() {
        if (this.K0 != null && this.K0 != 0) {
            // jump to target [offset 119]
        }
        boolean var4 = t.Z1();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 113]
        }
        boolean var8 = this.R0();
        if (var8 == null || var8 == 0) {
            // jump to target [offset 73]
        }
        j var12 = j.G();
        o0 var13 = this.s0();
        boolean var14 = var12.E0(var13);
        if (var14 == null || var14 == 0) {
            // jump to target [offset 42]
        }
        String var18 = this.D0();
        if (var18 == null || var18 == 0) {
            // jump to target [offset 65]
        }
        int var22 = var18.length();
        if (var22 >= 14) {
            // jump to target [offset 3]
        }
        o0 var26 = this.s0();
        Uri var27 = n.n(var26, var18);
        if (var27 == null || var27 == 0) {
            // jump to target [offset 46]
        }
        Context var31 = this.q();
        boolean var32 = n.a(var31, var27);
        if (var32 == null || var32 == 0) {
            // jump to target [offset 36]
        }
        String var36 = var27.toString();
        Context var37 = this.q();
        o0 var38 = this.s0();
        String var39 = this.D0();
        String var40 = n.x(var37, var38, var39);
        Context var41 = this.q();
        o0 var42 = this.s0();
        String var43 = n.x(var41, var42, var40);
        boolean var44 = TextUtils.isEmpty(var43);
        if (var44 != null && var44 != 0) {
            // jump to target [offset 9]
        }
        Uri var48 = Uri.parse(var43);
        this.K0 = var48;
        r var50 = new r("RootUri is empty");
        throw var50;
        return this.K0;
    }

    public o F0() {
        String var1 = this.B0();
        o var2 = new o();
        o var3 = h.l(var1, var2);
        return var3;
    }

    public int G0() {
        if (this.O0 != null && this.O0 != 0) {
            // jump to target [offset 112]
        }
        boolean var4 = t.K();
        if (var4 != null && var4 != 0) {
            // jump to target [offset 5]
        }
        this.O0 = 1;
        return 1;
        o0 var10 = this.s0();
        boolean var11 = i.I(var10);
        if (var11 != null && var11 != 0) {
            // jump to target [offset 5]
        }
        this.O0 = 1;
        return 1;
        j var17 = j.G();
        o0 var18 = this.s0();
        boolean var19 = var17.E0(var18);
        if (var19 == null || var19 == 0) {
            // jump to target [offset 42]
        }
        String var23 = this.D0();
        if (var23 != null && var23 != 0) {
            // jump to target [offset 5]
        }
        this.O0 = 1;
        return 1;
        boolean var29 = h1.I("/Android/data", var23);
        if (var29 == null || var29 == 0) {
            // jump to target [offset 10]
        }
        int var33 = var23.hashCode();
        this.O0 = var33;
        return var33;
        boolean var36 = h1.I("/Android/obb", var33);
        if (var36 == null || var36 == 0) {
            // jump to target [offset 10]
        }
        int var40 = var33.hashCode();
        this.O0 = var40;
        return var40;
        this.O0 = 1;
        return 1;
        String var45 = this.t0();
        boolean var46 = h1.I(var29, var45);
        if (var46 == null || var46 == 0) {
            // jump to target [offset 5]
        }
        this.O0 = 268435456;
        return 268435456;
        boolean var52 = h1.I(var36, var45);
        if (var52 == null || var52 == 0) {
            // jump to target [offset 5]
        }
        this.O0 = 536870912;
        return 536870912;
        this.O0 = 1;
        return 1;
        return var52;
    }

    public boolean J0() {
        return this.S0;
    }

    public boolean K0() {
        Uri var1 = this.E0();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 3]
        }
        return 1;
    }

    public String L() {
        String var1 = h1.s(this.y0);
        return var1;
    }

    public boolean M0() {
        String var1 = this.t0();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 44]
        }
        boolean var5 = h1.C(var1);
        if (var5 != null && var5 != 0) {
            // jump to target [offset 31]
        }
        StringBuilder var9 = l.m("Invalid path 2: ", var1, ":");
        String var10 = this.w();
        StringBuilder var11 = var9.append(var10);
        String var12 = var9.toString();
        Exception var13 = new Exception(var12);
        d.d("ISFP2", var13);
        boolean var15 = h1.H("/Android", var1);
        return var15;
        return 0;
    }

    public boolean N0() {
        boolean var1 = this.isDirectory();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 18]
        }
        int var5 = this.O();
        if (var5 == -1) {
            // jump to target [offset 10]
        }
        int var9 = this.O();
        if (var9 == -3) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
        if (this.E0 == null || this.E0 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public boolean O0() {
        i var1 = this.R0.d();
        if (var1 != i.x0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public boolean Q0() {
        if (this.N0 != null && this.N0 != 0) {
            // jump to target [offset 33]
        }
        boolean var4 = this.R0();
        if (var4 != null && var4 != 0) {
            // jump to target [offset 7]
        }
        this.N0 = Boolean.FALSE;
        String var9 = this.t0();
        int var10 = t.A0(var9);
        if (var10 != 4) {
            // jump to target [offset 4]
        }
        Boolean var14 = Boolean.valueOf(0);
        this.N0 = var14;
        boolean var16 = var14.booleanValue();
        return var16;
    }

    public boolean R() {
        int var1 = this.O();
        if (var1 < 0) {
            // jump to target [offset 12]
        }
        int var5 = this.O();
        if (var5 <= 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
        boolean var11 = t.O0();
        if (var11 == null || var11 == 0) {
            // jump to target [offset 7]
        }
        boolean var15 = this.H0();
        return var15;
        boolean var17 = super.R();
        return var17;
    }

    public boolean R0() {
        if (this.L0 != null && this.L0 != 0) {
            // jump to target [offset 111]
        }
        boolean var4 = t.K();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 97]
        }
        o0 var8 = this.s0();
        boolean var9 = i.J(var8);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 87]
        }
        String var13 = this.t0();
        if (var13 == null || var13 == 0) {
            // jump to target [offset 81]
        }
        boolean var17 = h1.I("/Android/data", var13);
        if (var17 == null || var17 == 0) {
            // jump to target [offset 17]
        }
        boolean var21 = h1.J("/Android/data/com.cxinventor.file.explorer", var13);
        if (var21 != null && var21 != 0) {
            // jump to target [offset 31]
        }
        this.L0 = Boolean.TRUE;
        this.P0 = "/Android/data";
        boolean var27 = h1.I("/Android/obb", var13);
        if (var27 == null || var27 == 0) {
            // jump to target [offset 16]
        }
        boolean var31 = h1.J("/Android/obb/com.cxinventor.file.explorer", var13);
        if (var31 != null && var31 != 0) {
            // jump to target [offset 8]
        }
        this.L0 = Boolean.TRUE;
        this.P0 = "/Android/obb";
        if (this.L0 == null || this.L0 == 0) {
            // jump to target [offset 32]
        }
        boolean var40 = this.L0.booleanValue();
        if (var40 == null || var40 == 0) {
            // jump to target [offset 26]
        }
        j var44 = j.G();
        o0 var45 = this.s0();
        boolean var46 = var44.E0(var45);
        if (var46 == null || var46 == 0) {
            // jump to target [offset 12]
        }
        String var50 = t.C0(var13, this.P0);
        if (var50 == null || var50 == 0) {
            // jump to target [offset 4]
        }
        this.P0 = var50;
        if (this.L0 != null && this.L0 != 0) {
            // jump to target [offset 6]
        }
        this.L0 = Boolean.FALSE;
        boolean var59 = Boolean.FALSE.booleanValue();
        return var59;
    }

    public boolean S0() {
        if (this.M0 != null && this.M0 != 0) {
            // jump to target [offset 33]
        }
        boolean var4 = this.R0();
        if (var4 != null && var4 != 0) {
            // jump to target [offset 7]
        }
        this.M0 = Boolean.FALSE;
        String var9 = this.t0();
        int var10 = t.A0(var9);
        if (var10 != 3) {
            // jump to target [offset 4]
        }
        Boolean var14 = Boolean.valueOf(0);
        this.M0 = var14;
        boolean var16 = var14.booleanValue();
        return var16;
    }

    public boolean U0() {
        return this.X0;
    }

    public ParcelFileDescriptor V(boolean p0) {
        o0 var1 = this.s0();
        Uri var2 = this.E0();
        String var3 = this.v();
        Uri var4 = n.e(var1, var2, var3);
        if (p0 == null || p0 == 0) {
            // jump to target [offset 13]
        }
        Context var8 = this.q();
        ParcelFileDescriptor var9 = n.o(var8, var4, "r");
        return var9;
        Context var11 = this.q();
        ParcelFileDescriptor var12 = n.o(var11, var4, "rw");
        return var12;
    }

    public boolean W0() {
        return this.Y0;
    }

    public void X0(boolean p0) {
        int var1 = this.O();
        if (var1 != -1) {
            // jump to target [offset 173]
        }
        boolean var5 = this.U0();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 20]
        }
        c var9 = c.t();
        String var10 = this.v();
        int var11 = var9.u(var10, p0);
        if (var11 == -2) {
            // jump to target [offset 6]
        }
        this.U(var11);
        return;
        t$a var17 = new t$a(this, p0);
        String[] var18 = this.w0.list(var17);
        if (var18 != null && var18 != 0) {
            // jump to target [offset 127]
        }
        i var22 = this.G();
        if (var22 == i.B0) {
            // jump to target [offset 8]
        }
        boolean var26 = this.R0();
        if (var26 == null || var26 == 0) {
            // jump to target [offset 30]
        }
        boolean var30 = this.e0();
        if (var30 == null || var30 == 0) {
            // jump to target [offset 24]
        }
        n0 var34 = n0.Y();
        String var35 = this.v();
        int var36 = var34.C(var35, p0);
        if (var36 >= 0) {
            // jump to target [offset 6]
        }
        this.U(-2);
        this.U(var36);
        boolean var42 = this.d0();
        if (var42 == null || var42 == 0) {
            // jump to target [offset 75]
        }
        List var46 = n.J(this.v0, this);
        if (var46 == null || var46 == 0) {
            // jump to target [offset 10]
        }
        int var50 = var46.size();
        this.U(var50);
        this.U(-2);
        StringBuilder var53 = new StringBuilder(var34);
        if (this.v0 != null && this.v0 != 0) {
            // jump to target [offset 4]
        }
        StringBuilder var57 = var53.append(0);
        StringBuilder var58 = var53.append(",");
        o0 var59 = this.I();
        String var60 = var59.k();
        StringBuilder var61 = var53.append(var60);
        String var62 = var53.toString();
        Exception var63 = new Exception(var62);
        d.d("HELPERNULL", var63);
        this.U(-2);
        this.U(-2);
        this.U(-2);
        this.U("HELPERNULL");
        this.U(-2);
        return;
    }

    public boolean Y0(boolean p0) {
        boolean var1 = t.Z1();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var6 = this.f0();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var11 = this.W0();
        if (var11 == null || var11 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        o0 var16 = this.s0();
        if (var16 != o0.e) {
            // jump to target [offset 7]
        }
        boolean var20 = this.R0();
        return var20;
        if (var16 != o0.f) {
            // jump to target [offset 25]
        }
        j var25 = j.G();
        boolean var26 = var25.k0(var16);
        if (var26 == null || var26 == 0) {
            // jump to target [offset 7]
        }
        boolean var30 = this.R0();
        return var30;
        if (var30 == null || var30 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        boolean var36 = this.R0();
        return var36;
        j var38 = j.G();
        boolean var39 = var38.k0(var26);
        return var39;
    }

    public boolean Z() {
        boolean var1 = this.Y0(1);
        return var1;
    }

    public void Z0(long p0) {
        Long var1 = Long.valueOf(p0, r2);
        this.D0 = var1;
        return;
    }

    public boolean a0() {
        boolean var1 = t.I1();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 10]
        }
        boolean var5 = this.U0();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public void a1(boolean p0) {
        Boolean var1 = Boolean.valueOf(p0);
        this.G0 = var1;
        return;
    }

    public boolean b0() {
        boolean var1 = this.d0();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        o0 var6 = this.s0();
        if (var6 != o0.e) {
            // jump to target [offset 7]
        }
        boolean var10 = this.R0();
        return var10;
        boolean var12 = this.I0();
        return var12;
    }

    public void b1(t$b p0) {
        if (p0 == t$b.q) {
            // jump to target [offset 4]
        }
        Boolean var4 = Boolean.valueOf(0);
        this.T0 = var4;
        this.U0 = p0;
        return;
    }

    public boolean c() {
        if (this.J0 != null && this.J0 != 0) {
            // jump to target [offset 86]
        }
        boolean var4 = this.w0.canRead();
        Boolean var5 = Boolean.valueOf(var4);
        this.J0 = var5;
        boolean var7 = var5.booleanValue();
        if (var7 != null && var7 != 0) {
            // jump to target [offset 68]
        }
        boolean var11 = this.Z();
        if (var11 == null || var11 == 0) {
            // jump to target [offset 62]
        }
        j var15 = j.G();
        o0 var16 = this.s0();
        boolean var17 = var15.E0(var16);
        if (var17 == null || var17 == 0) {
            // jump to target [offset 10]
        }
        boolean var21 = this.S0();
        if (var21 == null || var21 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        boolean var26 = this.j1();
        b var27 = c.h();
        b var28 = var27.f();
        b var29 = var28.d("DOCUMENT FILE CANREAD");
        b var30 = var29.l(1);
        i var31 = this.G();
        String var32 = var31.A();
        b var33 = var30.g(var32);
        var33.h();
        boolean var35 = this.J0.booleanValue();
        return var35;
    }

    public void c1(boolean p0) {
        this.X0 = p0;
        return;
    }

    public int compareTo(Object p0) {
        int var1 = this.j0(p0);
        return var1;
    }

    public boolean d0() {
        boolean var1 = this.Z();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var6 = m.i();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 13]
        }
        o0 var10 = this.s0();
        boolean var11 = m.z(var10);
        if (var11 == null || var11 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var16 = this.K0();
        return var16;
    }

    public void d1(long p0) {
        Long var1 = Long.valueOf(p0, r2);
        this.C0 = var1;
        return;
    }

    public boolean f() {
        if (this.I0 != null && this.I0 != 0) {
            // jump to target [offset 78]
        }
        boolean var4 = this.w0.canWrite();
        Boolean var5 = Boolean.valueOf(var4);
        this.I0 = var5;
        boolean var7 = var5.booleanValue();
        if (var7 != null && var7 != 0) {
            // jump to target [offset 60]
        }
        boolean var11 = this.Z();
        if (var11 == null || var11 == 0) {
            // jump to target [offset 54]
        }
        boolean var15 = this.j1();
        b var16 = c.h();
        b var17 = var16.f();
        b var18 = var17.d("DOCUMENT FILE CANWRITE");
        b var19 = var18.l(var11);
        StringBuilder var20 = new StringBuilder("loc:");
        o0 var21 = this.I();
        String var22 = var21.toString();
        StringBuilder var23 = var20.append(var22);
        String var24 = var20.toString();
        b var25 = var19.g(var24);
        var25.h();
        boolean var27 = this.I0.booleanValue();
        return var27;
    }

    public boolean f0() {
        boolean var1 = t.e2();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 22]
        }
        j var5 = j.G();
        boolean var6 = var5.r();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 12]
        }
        o0 var10 = this.I();
        if (var10 != o0.h) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public boolean f1() {
        return 0;
    }

    public boolean g() {
        if (this.B0 != null && this.B0 != 0) {
            // jump to target [offset 32]
        }
        i var4 = this.G();
        if (var4 != i.B0) {
            // jump to target [offset 20]
        }
        boolean var8 = e0.W(this.w0);
        Boolean var9 = Boolean.valueOf(var8);
        this.B0 = var9;
        this.B0 = Boolean.FALSE;
        this.B0 = Boolean.FALSE;
        boolean var13 = Boolean.FALSE.booleanValue();
        return var13;
    }

    public boolean h() {
        if (this.G0 != null && this.G0 != 0) {
            // jump to target [offset 5]
        }
        this.h1();
        boolean var5 = this.G0.booleanValue();
        return var5;
    }

    public boolean h0() {
        if (this.C0 != null && this.C0 != 0) {
            // jump to target [offset 6]
        }
        this.m1();
        return 0;
        long var6 = this.C0.longValue();
        this.m1();
        long var8 = this.C0.longValue();
        if (this.C0 == null || this.C0 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public void h1() {
        boolean var1 = this.g0(0, 1);
        Boolean var2 = Boolean.valueOf(var1);
        this.G0 = var2;
        return;
    }

    public long i() {
        if (this.E0 != null && this.E0 != 0) {
            // jump to target [offset 20]
        }
        boolean var4 = t.T1();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 7]
        }
        this.k1();
        if (this.E0 != null && this.E0 != 0) {
            // jump to target [offset 5]
        }
        this.p1();
        long var13 = this.E0.longValue();
        return var13;
    }

    public void i0() {
        this.C0 = 0;
        return;
    }

    public void i1() {
        if (this.F0 == null || this.F0 == 0) {
            // jump to target [offset 5]
        }
        this.G0 = this.F0;
        return;
        boolean var6 = this.g0(1, 0);
        Boolean var7 = Boolean.valueOf(var6);
        this.G0 = var7;
        return;
    }

    public boolean isDirectory() {
        if (this.H0 != null && this.H0 != 0) {
            // jump to target [offset 43]
        }
        if (this.G0 == null || this.G0 == 0) {
            // jump to target [offset 10]
        }
        boolean var7 = this.G0.booleanValue();
        if (var7 != null && var7 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        boolean var12 = this.V0();
        if (var12 == null || var12 == 0) {
            // jump to target [offset 7]
        }
        this.H0 = Boolean.TRUE;
        boolean var17 = t.T1();
        if (var17 == null || var17 == 0) {
            // jump to target [offset 7]
        }
        this.k1();
        if (this.H0 != null && this.H0 != 0) {
            // jump to target [offset 5]
        }
        this.g1();
        boolean var26 = this.H0.booleanValue();
        return var26;
    }

    public boolean isHidden() {
        if (this.T0 != null && this.T0 != 0) {
            // jump to target [offset 18]
        }
        String var4 = this.t();
        boolean var5 = var4.startsWith(".");
        Boolean var6 = Boolean.valueOf(var5);
        this.T0 = var6;
        boolean var8 = var6.booleanValue();
        return var8;
    }

    public long j() {
        if (this.C0 != null && this.C0 != 0) {
            // jump to target [offset 5]
        }
        this.m1();
        long var5 = this.C0.longValue();
        return var5;
    }

    public int j0(j p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        return -1;
        int var5 = this.w0.compareTo(p0.w0);
        return var5;
        return -1;
    }

    public int k(boolean p0) {
        this.X0(p0);
        int var2 = this.O();
        return var2;
    }

    public void k0(t p0) {
        this.L0 = p0.L0;
        this.P0 = p0.P0;
        return;
    }

    public void k1() {
        this.l1(1, 1, 1, 0);
        this.q0();
        this.r0();
        this.p0();
        return;
    }

    public String m() {
        if (this.x0 != null && this.x0 != 0) {
            // jump to target [offset 5]
        }
        this.m0();
        return this.x0;
    }

    public void m1() {
        boolean var1 = t.T1();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 10]
        }
        this.k1();
        return;
        this.n1();
        return;
        this.n1();
        return;
    }

    public String n() {
        String var1 = this.w0.getAbsolutePath();
        return var1;
    }

    public boolean n0() {
        if (this.G0 != null && this.G0 != 0) {
            // jump to target [offset 5]
        }
        this.i1();
        boolean var5 = this.G0.booleanValue();
        return var5;
    }

    public boolean o(int p0) {
        boolean var1 = super.o(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 5]
        }
        this.Z0 = 0;
        return var1;
    }

    public boolean o0() {
        boolean var1 = this.w0.exists();
        return var1;
    }

    public Uri o1() {
        this.K0 = 0;
        Uri var2 = this.E0();
        return var2;
    }

    public o0 s0() {
        if (this.R0 != null && this.R0 != 0) {
            // jump to target [offset 87]
        }
        this.l0();
        b var5 = c.h();
        b var6 = var5.b("BASE LOCATION UNIT NULL 2");
        StringBuilder var7 = new StringBuilder("loc:");
        o0 var8 = this.I();
        StringBuilder var9 = var7.append(var8);
        StringBuilder var10 = var7.append(",path:");
        String var11 = this.w();
        StringBuilder var12 = var7.append(var11);
        StringBuilder var13 = var7.append(",constructor:");
        StringBuilder var14 = var7.append(this.W0);
        StringBuilder var15 = var7.append(",retry:");
        if (this.R0 == null || this.R0 == 0) {
            // jump to target [offset 4]
        }
        StringBuilder var19 = var7.append(0);
        String var20 = var7.toString();
        b var21 = var6.g(var20);
        var21.h();
        if (this.R0 != null && this.R0 != 0) {
            // jump to target [offset 8]
        }
        o0 var26 = this.I();
        this.R0 = var26;
        return var26;
    }

    public String t() {
        if (this.A0 != null && this.A0 != 0) {
            // jump to target [offset 10]
        }
        String var4 = this.w0.getName();
        this.A0 = var4;
        return var4;
    }

    public String t0() {
        if (this.Q0 != null && this.Q0 != 0) {
            // jump to target [offset 75]
        }
        o0 var4 = this.s0();
        i var5 = var4.d();
        boolean var6 = i.Z(var5);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 46]
        }
        StringBuilder var10 = new StringBuilder("library:?");
        o0 var11 = this.s0();
        StringBuilder var12 = var10.append(var11);
        String var13 = var10.toString();
        b.e(var13);
        o0 var15 = this.s0();
        String var16 = this.v();
        boolean var17 = this.isDirectory();
        Boolean var18 = Boolean.valueOf(var17);
        String var19 = h1.w(var15, var16, var18);
        this.Q0 = var19;
        return var19;
        o0 var22 = this.s0();
        String var23 = this.v();
        String var24 = h1.w(var22, var23, 0);
        this.Q0 = var24;
        return var24;
    }

    public a0 u() {
        o0 var1 = this.I();
        if (var1 == o0.h) {
            // jump to target [offset 3]
        }
        return 0;
        j var6 = j.G();
        boolean var7 = var6.r();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 15]
        }
        n0 var11 = n0.Y();
        String var12 = this.v();
        a0 var13 = var11.o(var12);
        return var13;
        return 0;
    }

    public long u0() {
        if (this.D0 != null && this.D0 != 0) {
            // jump to target [offset 75]
        }
        boolean var4 = this.isDirectory();
        if (var4 != null && var4 != 0) {
            // jump to target [offset 55]
        }
        String var8 = this.m();
        boolean var9 = a.T(var8);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 40]
        }
        String var13 = this.v();
        a var14 = new a(var13);
        Long var15 = var14.o();
        this.D0 = var15;
        if (this.D0 != null && this.D0 != 0) {
            // jump to target [offset 8]
        }
        Long var20 = var14.n();
        this.D0 = var20;
        if (this.D0 != null && this.D0 != 0) {
            // jump to target [offset 16]
        }
        Long var25 = var14.m();
        this.D0 = var25;
        c0 var27 = this.x();
        if (this.D0 != null && this.D0 != 0) {
            // jump to target [offset 12]
        }
        long var31 = this.j();
        Long var32 = Long.valueOf(var31, this.D0);
        this.D0 = var32;
        long var34 = var32.longValue();
        return var34;
    }

    public String v0() {
        i var1 = this.G();
        if (var1 != i.H0) {
            // jump to target [offset 14]
        }
        boolean var5 = this.isDirectory();
        if (var5 != null && var5 != 0) {
            // jump to target [offset 7]
        }
        String var9 = this.W();
        return var9;
        return "";
        if (var9 == i.J0) {
            // jump to target [offset 12]
        }
        if (var9 != i.I0) {
            // jump to target [offset 3]
        }
        String var18 = this.M();
        return var18;
        boolean var20 = this.isDirectory();
        if (var20 != null && var20 != 0) {
            // jump to target [offset 7]
        }
        String var24 = this.X();
        return var24;
        return "";
    }

    public String w() {
        return this.y0;
    }

    public File w0() {
        return this.w0;
    }

    public String x0(int p0) {
        boolean var1 = this.o(p0);
        if (this.Z0 == null || this.Z0 == 0) {
            // jump to target [offset 3]
        }
        return this.Z0;
        long var6 = this.u0();
        String var7 = this.p(var6, r1, p0);
        this.Z0 = var7;
        return var7;
    }

    public t$b y0() {
        return this.U0;
    }
}
