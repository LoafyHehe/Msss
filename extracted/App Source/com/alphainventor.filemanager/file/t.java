// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        m var1 = new m(p4);
        if (var1.a != null) {
            boolean var2 = var1.a.endsWith("/");
            if (var2) {
                String var3 = var1.a.replaceAll(".$", "_");
            } else {
            }
        }
        Context var4 = this.q();
        String var5 = n.q(var4, p2, p1, var1.a, p3, var1);
        boolean var6 = h1.K(p3, var5, true);
        if (var6) {
            String var7 = h1.p(p3, var5, true);
            String var8 = var7.substring(1);
            boolean var9 = var8.contains("/");
            if (var9) {
                String var10 = var8.replaceAll("/", "_");
                String var11 = h1.R(p3, var10);
                int var12 = var10.length();
                if (var12 <= 12) { break; }
                b var13 = c.h();
                b var14 = var13.f();
                b var15 = var14.b("LOCAL DOCUMENT FILE NAME FIXED UNUSUAL");
                b var16 = var15.j();
                StringBuilder var17 = l.m("file:", p3, ",");
                var17.append(var1.b);
                var17.append(",");
                var17.append(var1.a);
                var17.append(",root:");
                var17.append(p1);
                String var18 = var17.toString();
                b var19 = var16.g(var18);
                var19.h();
            } else {
            }
            boolean var20 = TextUtils.isEmpty(var1.b);
            if (var20) {
                b var21 = l.d("empty local document displayname");
                StringBuilder var22 = new StringBuilder("id:");
                var22.append(var1.a);
                var22.append(",root:");
                var22.append(p1);
                var22.append(",parent:");
                var22.append(p3);
                String var23 = var22.toString();
                b var24 = var21.g(var23);
                var24.h();
            } else {
                boolean var25 = var1.b.contains("/");
                if (var25) {
                    String var26 = var1.b.replaceAll("/", "_");
                    String var27 = h1.R(p3, var26);
                } else {
                    String var28 = h1.R(p3, var1.b);
                }
            }
            if (var28 != null) {
                boolean var29 = var28.equalsIgnoreCase(var5);
                if (!var29) {
                    boolean var30 = "/".equals(var5);
                    if (!var30) {
                        StringBuilder var31 = l.m("LOCAL DOCUMENT FILE NAME CONFLICT:", p3, ",");
                        a0.m(var31, var1.b, ",", var28, ",");
                        var31.append(var5);
                        String var32 = var31.toString();
                        FileManagerApp.b(var32);
                        if (0 != 0) {
                            b.e("DOCUMENT PATH CONFLICT");
                        } else {
                            b var33 = c.h();
                            b var34 = var33.f();
                            b var35 = var34.b("LOCAL DOCUMENT FILE NAME CONFLICT 1");
                            b var36 = var35.j();
                            StringBuilder var37 = l.m("parent:", p3, ",");
                            var37.append(var1.b);
                            var37.append(",");
                            var37.append(var1.a);
                            var37.append(",root:");
                            var37.append(p1);
                            String var38 = var37.toString();
                            b var39 = var36.g(var38);
                            var39.h();
                            a.m("path conflict");
                            throw 0;
                        }
                    }
                }
            }
            if (var5 == null) {
                b var40 = c.h();
                b var41 = var40.b("LOCAL DOCUMENT FILE PATH NULL");
                StringBuilder var42 = l.m("file:", p3, ",");
                a0.m(var42, var1.b, ",", var28, ",");
                var42.append(var5);
                String var43 = var42.toString();
                b var44 = var41.g(var43);
                var44.h();
            }
            this.K0 = p1;
            File var45 = new File(var5);
            this.w0 = var45;
            this.y0 = var5;
            boolean var46 = var1.d();
            Boolean var47 = Boolean.valueOf(var46);
            this.H0 = var47;
            this.B0 = Boolean.FALSE;
            boolean var48 = var1.b();
            Boolean var49 = Boolean.valueOf(var48);
            this.I0 = var49;
            boolean var50 = var1.a();
            Boolean var51 = Boolean.valueOf(var50);
            this.J0 = var51;
            Long var52 = Long.valueOf(var1.d, var5);
            this.C0 = var52;
            Long var53 = Long.valueOf(var1.e, var5);
            this.E0 = var53;
            this.R0 = p2;
            if (p2 == null) {
                this.l0();
            }
            this.W0 = "constructor 3";
            return;
        }
        b var54 = c.h();
        b var55 = var54.b("invalid file local document file path");
        StringBuilder var56 = l.m("parentPath:", p3, ",docId:");
        var56.append(var1.a);
        String var57 = var56.toString();
        b var58 = var55.g(var57);
        a.m("path problem");
        throw 0;
    }

    public t(s p0, o0 p1, a p2) {
        super(p0);
        this.U0 = t$b.q;
        this.W0 = "no_constructor";
        this.v0 = p0;
        this.X0 = true;
        File var1 = new File(p2.q);
        this.w0 = var1;
        Boolean var2 = Boolean.valueOf(p2.Z);
        this.H0 = var2;
        Boolean var3 = Boolean.valueOf(p2.n0);
        this.B0 = var3;
        Boolean var4 = Boolean.valueOf(p2.o0);
        this.J0 = var4;
        Boolean var5 = Boolean.valueOf(p2.p0);
        this.I0 = var5;
        Long var6 = Long.valueOf(p2.q0, r1);
        this.E0 = var6;
        Long var7 = Long.valueOf(p2.r0, r1);
        this.C0 = var7;
        Boolean var8 = Boolean.valueOf(p2.Y);
        this.G0 = var8;
        this.A0 = p2.X;
        this.y0 = p2.q;
        this.R0 = p1;
        if (p1 == null) {
            this.l0();
        }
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
        if (p1.R0 == null) {
            this.l0();
        }
        this.W0 = "constructor 2";
        return;
    }

    public t(s p0, File p1, o0 p2) {
        this(p0, p1, p2, false);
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
        String var1 = p1.getAbsolutePath();
        if (p3) {
            String var2 = m0.f(var1);
            this.y0 = var2;
            this.z0 = var1;
        } else {
            this.y0 = var1;
            this.z0 = var1;
        }
        this.R0 = p2;
        if (p2 == null) {
            this.l0();
        }
        this.W0 = "constructor 1";
        return;
    }

    public t(s p0, File p1, o0 p2, boolean p3, boolean p4, boolean p5, boolean p6, long p7, long p8) {
        this(p0, p1, p2);
        Boolean var1 = Boolean.valueOf(p3);
        this.H0 = var1;
        Boolean var2 = Boolean.valueOf(p4);
        this.B0 = var2;
        Boolean var3 = Boolean.valueOf(p5);
        this.J0 = var3;
        Boolean var4 = Boolean.valueOf(p6);
        this.I0 = var4;
        Long var5 = Long.valueOf(p7, r9);
        this.E0 = var5;
        Long var6 = Long.valueOf(p8, r11);
        this.C0 = var6;
        return;
    }

    public t(s p0, File p1, File p2, o0 p3, boolean p4) {
        this(p0, p2, p3, p4);
        this.V0 = p1;
        return;
    }

    private static int A0(String p0) {
        if (p0 == null) {
            return 0;
        }
        int var1 = p0.length();
        if (var1 == 0) {
            return 1;
        }
        if (var1 > 0) {
            char var2 = p0.charAt((r3 + var1));
            if (var2 == h1.b) {
                continue;
            }
        }
        if (var1 == 0) {
            return 0;
        }
        if (0 < var1) {
            char var3 = p0.charAt(0);
            if (var3 == h1.b) {
            }
            continue;
        }
        return 1;
    }

    private static String C0(String p0, String p1) {
        int var1 = p1.length();
        int var2 = p0.length();
        if (var2 > var1) {
            char var3 = p0.charAt(var1);
            if (var3 != h1.b) {
            } else {
                int var4 = p0.length();
                if (var4 <= (var1 + var1)) {
                    return null;
                }
                int var5 = p0.indexOf(h1.b, (var1 + var1));
                if (var5 < 0) {
                    return p0;
                }
                String var6 = p0.substring(0, var5);
                return var6;
            }
        }
        return null;
    }

    private boolean H0() {
        File var1 = this.w0();
        Path var2 = FileRetargetClass.toPath(var1);
        Path var3 = var2.toAbsolutePath();
        boolean var4 = Files.isDirectory(var3, new LinkOption[0]);
        if (var4) {
            DirectoryStream var5 = Files.newDirectoryStream(var3);
            Iterator var6 = var5.iterator();
            boolean var7 = var6.hasNext();
            var5.close();
            return var7;
            if (var5 != null) {
                var5.close();
                var8.addSuppressed(var9);
            }
            throw var8;
        }
        return false;
        int var10 = this.k(true);
        if (var10 > 0) {
        }
        return true;
    }

    private boolean I0() {
        boolean var1 = t.Z1();
        if (!var1) {
            return false;
        }
        i var2 = this.G();
        if (var2 == i.w0) {
            return false;
        }
        boolean var3 = this.Z();
        if (!var3) {
            return false;
        }
        if (this.E0 == null) {
            long var4 = this.i();
        }
        long var5 = this.w0.length();
        if (this.w0 == null) {
            long var6 = this.E0.longValue();
            if (this.E0 != null) {
                return true;
            }
        }
        return false;
    }

    public static boolean L0(o0 p0, String p1) {
        String var1 = h1.w(p0, p1, Boolean.TRUE);
        int var2 = t.A0(var1);
        if (var2 == 3) {
            return true;
        }
        return false;
    }

    public static boolean P0(String p0) {
        boolean var1 = h1.H("/Android", p0);
        if (!var1) {
            boolean var2 = h1.H("/Android/obb", p0);
            if (!var2) {
                boolean var3 = h1.H("/Android/data", p0);
                if (var3) {
                } else {
                    return false;
                }
            }
        }
        return true;
    }

    public static boolean T0(t p0, t p1) {
        o0 var1 = p0.s0();
        o0 var2 = p1.s0();
        if (var1 != var2) {
            return false;
        }
        o0 var3 = p0.s0();
        boolean var4 = i.I(var3);
        if (var4) {
            int var5 = p0.G0();
            int var6 = p1.G0();
            if (var5 != var6) {
                return false;
            }
        }
        return true;
    }

    private boolean V0() {
        if (this.y0 != null) {
            boolean var1 = this.y0.equals("/");
            if (var1) {
                return true;
            }
        }
        return false;
    }

    public static boolean c0(t p0, boolean p1) {
        p0.S0 = p1;
        return p1;
    }

    private boolean e0() {
        Context var1 = this.q();
        boolean var2 = j.l(var1);
        if (var2) {
            j var3 = j.G();
            boolean var4 = var3.q0();
            if (var4) {
                return true;
            }
        }
        return false;
    }

    private void e1(o p0, boolean p1, boolean p2, boolean p3, boolean p4) {
        Long var1 = Long.valueOf(0L, r1);
        if (p0.e) {
            if (p3) {
                Long var2 = Long.valueOf(p0.a, p0.e);
                this.E0 = var2;
            }
            if (p1) {
                Boolean var3 = Boolean.valueOf(p0.b);
                this.H0 = var3;
            }
            if (p2) {
                Long var4 = Long.valueOf(p0.c, var3);
                this.C0 = var4;
            }
            if (p4) {
                this.G0 = Boolean.TRUE;
            }
            this.F0 = Boolean.TRUE;
            return;
        }
        if (p4) {
            this.G0 = Boolean.FALSE;
        }
        this.F0 = Boolean.FALSE;
        if (p3) {
            this.E0 = var1;
        }
        if (p2) {
            this.C0 = var1;
        }
        if (p1) {
            if (this.H0 == null) {
                this.H0 = Boolean.FALSE;
            }
        }
        return;
    }

    private boolean g0(boolean p0, boolean p1) {
        boolean var1 = this.V0();
        if (var1) {
            return true;
        }
        boolean var2 = t.T1();
        if (var2) {
            if (this.F0 != null) {
                if (p1) {
                } else {
                    boolean var3 = this.F0.booleanValue();
                }
            }
            o var4 = this.F0();
            Boolean var5 = Boolean.valueOf(var4.e);
            this.F0 = var5;
            boolean var6 = this.w0.exists();
        } else {
            boolean var7 = this.w0.exists();
        }
        boolean var8 = this.Z();
        if (var8) {
            if (p0) {
                if (var7) {
                } else {
                    boolean var9 = this.j1();
                    Boolean var10 = Boolean.valueOf(var9);
                }
            }
        }
        continue;
        var11.printStackTrace();
        o0 var13 = this.I();
        String var14 = var13.e();
        StringBuilder var15 = new StringBuilder("exist:");
        boolean var16 = this.w0.exists();
        var15.append(var16);
        var15.append(",root:");
        var15.append(var14);
        String var17 = var15.toString();
        i var18 = this.G();
        if (var18 != null) {
            StringBuilder var19 = g.e(var17, ",loc:");
            i var20 = this.G();
            String var21 = var20.toString();
            var19.append(var21);
            String var22 = var19.toString();
        }
        o0 var23 = this.s0();
        if (var23 != null) {
            StringBuilder var24 = g.e(var22, ",base:");
            o0 var25 = this.s0();
            String var26 = var25.k();
            var24.append(var26);
            String var27 = var24.toString();
        }
        b var28 = c.h();
        b var29 = var28.f();
        b var30 = var29.d("SDCARD EXISTS UNKNOWN");
        b var31 = var30.l(var11);
        b var32 = var31.g(var27);
        var32.h();
        continue;
        boolean var33 = this.j1();
        Boolean var34 = Boolean.valueOf(var33);
        b var35 = c.h();
        b var36 = var35.f();
        b var37 = var36.d("SDCARD EXIST RETRY SUCCESS");
        StringBuilder var38 = new StringBuilder(var27);
        boolean var39 = this.w0.exists();
        var38.append(var39);
        String var40 = var38.toString();
        b var41 = var37.g(var40);
        var41.h();
        continue;
        b var43 = c.h();
        b var44 = var43.f();
        b var45 = var44.d("SDCARD EXIST RETRY ERROR");
        b var46 = var45.l(var42);
        StringBuilder var47 = new StringBuilder(var27);
        boolean var48 = this.w0.exists();
        var47.append(var48);
        String var49 = var47.toString();
        b var50 = var46.g(var49);
        var50.h();
        continue;
        b var51 = c.h();
        b var52 = var51.f();
        b var53 = var52.d("SDCARD FILE NOT EXIST");
        b var54 = var53.l(var12);
        StringBuilder var55 = new StringBuilder("exist:");
        boolean var56 = this.w0.exists();
        var55.append(var56);
        String var57 = var55.toString();
        b var58 = var54.g(var57);
        var58.h();
        continue;
        if (Build$VERSION.SDK_INT < 23) {
        } else {
            o0 var59 = this.s0();
            String var60 = var59.e();
            if (var60 == null) { continue; }
            Context var61 = this.q();
            String var62 = h.I(var61, var60);
            boolean var63 = n.N(var62);
            if (var63) { continue; }
            boolean var64 = n.K(var62);
            if (var64) { continue; }
            if (var62 == null) { continue; }
            b var65 = l.d("CLEAR ROOT URI OVER 23");
            StringBuilder var66 = new StringBuilder("location:");
            o0 var67 = this.I();
            i var68 = var67.d();
            String var69 = var68.A();
            var66.append(var69);
            var66.append(",base:");
            o0 var70 = this.s0();
            var66.append(var70);
            var66.append(",path:");
            var66.append(var60);
            var66.append(",exist:");
            boolean var71 = this.w0.exists();
            var66.append(var71);
            String var72 = var66.toString();
            b var73 = var65.g(var72);
            var73.h();
        }
        String var74 = this.D0();
        if (var10 == null) {
            if (var7) {
                if (1 != 0) {
                    boolean var75 = h1.F(this);
                    if (var75) {
                        String[] var76 = this.w0.list();
                        if (var76 != null) {
                            if (var76.length > 0) {
                                Context var77 = this.q();
                                o0 var78 = this.s0();
                                n.b(var77, var78, var74);
                                b var79 = c.h();
                                b var80 = var79.f();
                                b var81 = var80.d("CLEARING ROOT URI");
                                StringBuilder var82 = new StringBuilder();
                                String var83 = this.w0.getAbsolutePath();
                                var82.append(var83);
                                var82.append(",");
                                o0 var84 = this.s0();
                                String var85 = var84.toString();
                                var82.append(var85);
                                String var86 = var82.toString();
                                b var87 = var81.g(var86);
                                var87.h();
                            }
                        }
                    }
                }
            }
            if (!var7) {
                boolean var88 = this.U0();
                if (var88) {
                    c var89 = c.t();
                    o var90 = var89.y(this.y0);
                    StringBuilder var91 = new StringBuilder("?");
                    var91.append(var90.e);
                    String var92 = var91.toString();
                    b.e(var92);
                } else {
                    i var93 = this.G();
                    if (var93 == i.B0) {
                        boolean var94 = this.e0();
                        if (var94) {
                            n0 var95 = n0.Y();
                            String var96 = this.v();
                            boolean var97 = var95.m(var96);
                        }
                    }
                }
            }
            Boolean var98 = Boolean.valueOf(var97);
        } else {
            boolean var99 = var10.booleanValue();
            if (!var99) {
                if (var7) {
                    boolean var100 = h1.F(this);
                    if (var100) {
                        boolean var101 = this.w0.isDirectory();
                        if (var101) {
                            Uri var102 = n.l(this);
                            String var103 = var102.toString();
                            String var104 = this.w0.getName();
                            boolean var105 = var103.contains(var104);
                            if (var105) {
                            } else {
                            }
                            StringBuilder var107 = new StringBuilder("EX:");
                            String var108 = var106.getMessage();
                            var107.append(var108);
                            String var109 = var107.toString();
                            String[] var110 = this.w0.list();
                            if (var110 != null) {
                                if (var110.length <= 0) { break; }
                                Context var111 = this.q();
                                o0 var112 = this.s0();
                                n.b(var111, var112, var74);
                                b var113 = c.h();
                                b var114 = var113.f();
                                b var115 = var114.d("SDCARD HAS CHANGED. CLEARING ROOT URI");
                                b var116 = var115.g(var109);
                                var116.h();
                            } else {
                                b var117 = c.q("SDCARD COULD NOT ACCESS ROOT");
                                StringBuilder var118 = g.e(var109, ",not null:");
                                if (var110 == null) { break; }
                                var118.append(false);
                                String var119 = var118.toString();
                                b var120 = var117.g(var119);
                                var120.h();
                                b var121 = c.q("SDCARD NOT DIRECTORY?!");
                                String var122 = this.w0.getAbsolutePath();
                                b var123 = var121.g(var122);
                                var123.h();
                            }
                        }
                    }
                }
            }
        }
        // ... (4 additional opcodes)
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
        if (var2 != null) {
            Long var3 = Long.valueOf(var2.e, r2);
            this.E0 = var3;
            boolean var4 = var2.a();
            Boolean var5 = Boolean.valueOf(var4);
            this.J0 = var5;
            boolean var6 = var2.b();
            Boolean var7 = Boolean.valueOf(var6);
            this.I0 = var7;
            boolean var8 = var2.d();
            Boolean var9 = Boolean.valueOf(var8);
            this.H0 = var9;
            Long var10 = Long.valueOf(var2.d, var9);
            this.C0 = var10;
            return true;
        }
        Long var11 = Long.valueOf(0L, r1);
        this.E0 = var11;
        this.J0 = Boolean.FALSE;
        this.I0 = Boolean.FALSE;
        return false;
    }

    private void l0() {
        boolean var1 = h1.C(this.y0);
        if (!var1) {
            b var2 = c.h();
            b var3 = var2.b("GLFLFI 2:");
            b var4 = var3.f();
            b var5 = var4.j();
            StringBuilder var6 = new StringBuilder("location:");
            i var7 = this.G();
            var6.append(var7);
            var6.append(",path:");
            var6.append(this.y0);
            var6.append(",name:");
            String var8 = this.w0.getName();
            var6.append(var8);
            var6.append(",");
            String var9 = this.w0.getAbsolutePath();
            var6.append(var9);
            String var10 = var6.toString();
            b var11 = var5.g(var10);
            var11.h();
            o0 var12 = this.I();
            this.R0 = var12;
            return;
        }
        j var13 = j.G();
        String var14 = this.w0.getAbsolutePath();
        o0 var15 = this.I();
        o0 var16 = var13.K(var14, var15);
        this.R0 = var16;
        return;
    }

    private void l1(boolean p0, boolean p1, boolean p2, boolean p3) {
        boolean var1 = this.U0();
        if (var1) {
            c var2 = c.t();
            String var3 = this.v();
            o var4 = var2.y(var3);
        } else {
            o var5 = this.F0();
            continue;
        }
        this.e1(var4, p0, p1, p2, p3);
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
        if (r4 == 0) {
            boolean var2 = this.isDirectory();
            if (!var2) {
                boolean var3 = t.G();
                if (var3) {
                    boolean var4 = this.Z();
                    if (var4) {
                        boolean var5 = this.j1();
                        long var6 = this.E0.longValue();
                    }
                }
                long var7 = this.E0.longValue();
                if (r4 == 0) {
                    i var8 = this.G();
                    if (var8 == i.B0) {
                        File var9 = this.w0();
                        boolean var10 = var9.exists();
                        if (!var10) {
                            boolean var11 = this.e0();
                            if (var11) {
                                n0 var12 = n0.Y();
                                String var13 = this.v();
                                long var14 = var12.s(var13);
                                Long var15 = Long.valueOf(var14, var13);
                                this.E0 = var15;
                            }
                        }
                    }
                }
            }
        }
        return;
    }

    private void p1() {
        long var1 = this.w0.length();
        Long var2 = Long.valueOf(var1, r1);
        this.E0 = var2;
        this.p0();
        return;
        Long var3 = Long.valueOf(-1L, r1);
        this.E0 = var3;
        return;
    }

    private void q0() {
        boolean var1 = t.F();
        if (var1) {
            o0 var2 = this.I();
            if (var2 == o0.f) {
                boolean var3 = this.R0();
                if (var3) {
                    boolean var4 = this.H0.booleanValue();
                    if (var4) { break; }
                    this.h1();
                    return;
                }
            }
        }
        boolean var5 = this.H0.booleanValue();
        if (!var5) {
            i var6 = this.G();
            if (var6 == i.B0) {
                boolean var7 = this.w0.exists();
                if (!var7) {
                    boolean var8 = this.e0();
                    if (var8) {
                        n0 var9 = n0.Y();
                        String var10 = this.v();
                        boolean var11 = var9.K(var10);
                        Boolean var12 = Boolean.valueOf(var11);
                        this.H0 = var12;
                    }
                }
            }
        }
        return;
    }

    private void r0() {
        long var1 = this.C0.longValue();
        if (r4 == 0) {
            i var2 = this.G();
            if (var2 == i.B0) {
                File var3 = this.w0();
                boolean var4 = var3.exists();
                if (!var4) {
                    boolean var5 = this.e0();
                    if (var5) {
                        n0 var6 = n0.Y();
                        String var7 = this.v();
                        long var8 = var6.n(var7);
                        Long var9 = Long.valueOf(var8, var7);
                        this.C0 = var9;
                    }
                }
            }
        }
        return;
    }

    public static t z0(String p0) {
        k var1 = z.g(p0);
        j var2 = var1.A(p0);
        return var2;
    }

    public String B0() {
        if (this.z0 == null) {
            String var1 = this.w0.getAbsolutePath();
            this.z0 = var1;
        }
        return var1;
    }

    public String D0() {
        o0 var1 = this.s0();
        boolean var2 = i.I(var1);
        if (var2) {
            boolean var3 = this.R0();
            if (!var3) {
            } else {
                return this.P0;
            }
        }
        return null;
    }

    public File E() {
        File var1 = this.w0();
        return var1;
    }

    public Uri E0() {
        if (this.K0 == null) {
            boolean var1 = t.Z1();
            if (var1) {
                boolean var2 = this.R0();
                if (var2) {
                    j var3 = j.G();
                    o0 var4 = this.s0();
                    boolean var5 = var3.E0(var4);
                    if (var5) {
                        String var6 = this.D0();
                        if (var6 == null) { break; }
                        int var7 = var6.length();
                        if (var7 < 14) {
                        } else {
                            o0 var8 = this.s0();
                            Uri var9 = n.n(var8, var6);
                            if (var9 != null) {
                                Context var10 = this.q();
                                boolean var11 = n.a(var10, var9);
                                if (!var11) { break; }
                                String var12 = var9.toString();
                                Context var13 = this.q();
                                o0 var14 = this.s0();
                                String var15 = this.D0();
                                String var16 = n.x(var13, var14, var15);
                                Context var17 = this.q();
                                o0 var18 = this.s0();
                                String var19 = n.x(var17, var18, null);
                            }
                        }
                    }
                }
                boolean var20 = TextUtils.isEmpty(var19);
                if (!var20) {
                    Uri var21 = Uri.parse(var19);
                    this.K0 = var21;
                } else {
                    r var22 = new r("RootUri is empty");
                    throw var22;
                }
            }
        }
        return this.K0;
    }

    public o F0() {
        String var1 = this.B0();
        o var2 = new o();
        o var3 = h.l(var1, var2);
        return var3;
    }

    public int G0() {
        if (this.O0 == 0) {
            boolean var1 = t.K();
            if (!var1) {
                this.O0 = 1;
                return 1;
            }
            o0 var2 = this.s0();
            boolean var3 = i.I(var2);
            if (!var3) {
                this.O0 = 1;
                return 1;
            }
            j var4 = j.G();
            o0 var5 = this.s0();
            boolean var6 = var4.E0(var5);
            if (var6) {
                String var7 = this.D0();
                if (var7 == null) {
                    this.O0 = 1;
                    return 1;
                }
                boolean var8 = h1.I("/Android/data", var7);
                if (var8) {
                    int var9 = var7.hashCode();
                    this.O0 = (var9 + 268435456);
                    return (var9 + 268435456);
                }
                boolean var10 = h1.I("/Android/obb", var7);
                if (var10) {
                    int var11 = var7.hashCode();
                    this.O0 = (var11 + 536870912);
                    return (var11 + 536870912);
                }
                this.O0 = 1;
                return 1;
            }
            String var12 = this.t0();
            boolean var13 = h1.I("/Android/data", var12);
            if (var13) {
                this.O0 = 268435456;
                return 268435456;
            }
            boolean var14 = h1.I("/Android/obb", var12);
            if (var14) {
                this.O0 = 536870912;
                return 536870912;
            }
            this.O0 = 1;
            return 1;
        }
        return this.O0;
    }

    public boolean J0() {
        return this.S0;
    }

    public boolean K0() {
        Uri var1 = this.E0();
        if (var1 != null) {
        }
        return true;
    }

    public String L() {
        String var1 = h1.s(this.y0);
        return var1;
    }

    public boolean M0() {
        String var1 = this.t0();
        if (var1 != null) {
            boolean var2 = h1.C(var1);
            if (!var2) {
                StringBuilder var3 = l.m("Invalid path 2: ", var1, ":");
                String var4 = this.w();
                var3.append(var4);
                String var5 = var3.toString();
                Exception var6 = new Exception(var5);
                d.d("ISFP2", var6);
            }
            boolean var7 = h1.H("/Android", var1);
            return var7;
        }
        return false;
    }

    public boolean N0() {
        boolean var1 = this.isDirectory();
        if (var1) {
            int var2 = this.O();
            if (var2 != -1) {
                int var3 = this.O();
                if (var3 != -3) {
                    return true;
                }
            }
            return false;
        }
        if (this.E0 != null) {
            return true;
        }
        return false;
    }

    public boolean O0() {
        i var1 = this.R0.d();
        if (var1 == i.x0) {
            return true;
        }
        return false;
    }

    public boolean Q0() {
        if (this.N0 == null) {
            boolean var1 = this.R0();
            if (!var1) {
                this.N0 = Boolean.FALSE;
            } else {
                String var2 = this.t0();
                int var3 = t.A0(var2);
                if (var3 == 4) {
                } else {
                }
                Boolean var4 = Boolean.valueOf(false);
                this.N0 = var4;
            }
        }
        boolean var5 = var4.booleanValue();
        return var5;
    }

    public boolean R() {
        int var1 = this.O();
        if (var1 >= 0) {
            int var2 = this.O();
            if (var2 > 0) {
                return true;
            }
            return false;
        }
        boolean var3 = t.O0();
        if (var3) {
            boolean var4 = this.H0();
            return var4;
        }
        boolean var5 = super.R();
        return var5;
    }

    public boolean R0() {
        if (this.L0 == null) {
            boolean var1 = t.K();
            if (var1) {
                o0 var2 = this.s0();
                boolean var3 = i.J(var2);
                if (var3) {
                    String var4 = this.t0();
                    if (var4 != null) {
                        boolean var5 = h1.I("/Android/data", var4);
                        if (var5) {
                            boolean var6 = h1.J("/Android/data/com.cxinventor.file.explorer", var4);
                            if (var6) { break; }
                            this.L0 = Boolean.TRUE;
                            this.P0 = "/Android/data";
                        } else {
                            boolean var7 = h1.I("/Android/obb", var4);
                            if (var7) {
                                boolean var8 = h1.J("/Android/obb/com.cxinventor.file.explorer", var4);
                                if (var8) { break; }
                                this.L0 = Boolean.TRUE;
                                this.P0 = "/Android/obb";
                            }
                        }
                        if (this.L0 != null) {
                            boolean var9 = this.L0.booleanValue();
                            if (var9) {
                                j var10 = j.G();
                                o0 var11 = this.s0();
                                boolean var12 = var10.E0(var11);
                                if (!var12) { break; }
                                String var13 = t.C0(var4, this.P0);
                                if (var13 == null) { break; }
                                this.P0 = var13;
                            }
                        }
                    }
                }
            }
            if (this.L0 == null) {
                this.L0 = Boolean.FALSE;
            }
        }
        boolean var14 = Boolean.FALSE.booleanValue();
        return var14;
    }

    public boolean S0() {
        if (this.M0 == null) {
            boolean var1 = this.R0();
            if (!var1) {
                this.M0 = Boolean.FALSE;
            } else {
                String var2 = this.t0();
                int var3 = t.A0(var2);
                if (var3 == 3) {
                } else {
                }
                Boolean var4 = Boolean.valueOf(false);
                this.M0 = var4;
            }
        }
        boolean var5 = var4.booleanValue();
        return var5;
    }

    public boolean U0() {
        return this.X0;
    }

    public ParcelFileDescriptor V(boolean p0) {
        o0 var1 = this.s0();
        Uri var2 = this.E0();
        String var3 = this.v();
        Uri var4 = n.e(var1, var2, var3);
        if (p0) {
            Context var5 = this.q();
            ParcelFileDescriptor var6 = n.o(var5, var4, "r");
            return var6;
        }
        Context var7 = this.q();
        ParcelFileDescriptor var8 = n.o(var7, var4, "rw");
        return var8;
    }

    public boolean W0() {
        return this.Y0;
    }

    public void X0(boolean p0) {
        int var1 = this.O();
        if (var1 == -1) {
            boolean var2 = this.U0();
            if (var2) {
                c var3 = c.t();
                String var4 = this.v();
                int var5 = var3.u(var4, p0);
                if (var5 != -2) {
                    this.U(var5);
                    return;
                }
            }
            t$a var6 = new t$a(this, p0);
            String[] var7 = this.w0.list(var6);
            if (var7 == null) {
                i var8 = this.G();
                if (var8 != i.B0) {
                    boolean var9 = this.R0();
                    if (!var9) { break; }
                }
                boolean var10 = this.e0();
                if (var10) {
                    n0 var11 = n0.Y();
                    String var12 = this.v();
                    int var13 = var11.C(var12, p0);
                    if (var13 < 0) {
                        this.U(-2);
                    } else {
                        this.U(var13);
                        boolean var14 = this.d0();
                        if (var14) {
                            List var15 = n.J(this.v0, this);
                            if (var15 != null) {
                                int var16 = var15.size();
                                this.U(var16);
                            } else {
                                this.U(-2);
                                StringBuilder var17 = new StringBuilder("NullPointer helper==null:");
                                if (this.v0 != null) { break; }
                                var17.append(false);
                                var17.append(",");
                                o0 var18 = this.I();
                                String var19 = var18.k();
                                var17.append(var19);
                                String var20 = var17.toString();
                                Exception var21 = new Exception(var20);
                                d.d("HELPERNULL", var21);
                                this.U(-2);
                                this.U(-2);
                                this.U(-2);
                                this.U(var7.length);
                                this.U(-2);
                            }
                        }
                    }
                }
            }
        }
        return;
    }

    public boolean Y0(boolean p0) {
        boolean var1 = t.Z1();
        if (!var1) {
            return false;
        }
        boolean var2 = this.f0();
        if (var2) {
            return false;
        }
        boolean var3 = this.W0();
        if (var3) {
            return false;
        }
        o0 var4 = this.s0();
        if (var4 == o0.e) {
            boolean var5 = this.R0();
            return var5;
        }
        if (var4 == o0.f) {
            j var6 = j.G();
            boolean var7 = var6.k0(var4);
            if (var7) {
                boolean var8 = this.R0();
                return var8;
            }
            if (p0) {
                return true;
            }
            boolean var9 = this.R0();
            return var9;
        }
        j var10 = j.G();
        boolean var11 = var10.k0(var4);
        return (var11 ^ 1);
    }

    public boolean Z() {
        boolean var1 = this.Y0(true);
        return var1;
    }

    public void Z0(long p0) {
        Long var1 = Long.valueOf(p0, r2);
        this.D0 = var1;
        return;
    }

    public boolean a0() {
        boolean var1 = t.I1();
        if (var1) {
            boolean var2 = this.U0();
            if (var2) {
                return true;
            }
        }
        return false;
    }

    public void a1(boolean p0) {
        Boolean var1 = Boolean.valueOf(p0);
        this.G0 = var1;
        return;
    }

    public boolean b0() {
        boolean var1 = this.d0();
        if (!var1) {
            return false;
        }
        o0 var2 = this.s0();
        if (var2 == o0.e) {
            boolean var3 = this.R0();
            return var3;
        }
        boolean var4 = this.I0();
        return var4;
    }

    public void b1(t$b p0) {
        if (p0 != t$b.q) {
        } else {
        }
        Boolean var1 = Boolean.valueOf(false);
        this.T0 = var1;
        this.U0 = p0;
        return;
    }

    public boolean c() {
        if (this.J0 == null) {
            boolean var1 = this.w0.canRead();
            Boolean var2 = Boolean.valueOf(var1);
            this.J0 = var2;
            boolean var3 = var2.booleanValue();
            if (!var3) {
                boolean var4 = this.Z();
                if (var4) {
                    j var5 = j.G();
                    o0 var6 = this.s0();
                    boolean var7 = var5.E0(var6);
                    if (var7) {
                        boolean var8 = this.S0();
                        if (var8) {
                            return true;
                        }
                    }
                    boolean var9 = this.j1();
                    b var11 = c.h();
                    b var12 = var11.f();
                    b var13 = var12.d("DOCUMENT FILE CANREAD");
                    b var14 = var13.l(var10);
                    i var15 = this.G();
                    String var16 = var15.A();
                    b var17 = var14.g(var16);
                    var17.h();
                }
            }
        }
        boolean var18 = this.J0.booleanValue();
        return var18;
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
        if (!var1) {
            return false;
        }
        boolean var2 = m.i();
        if (var2) {
            o0 var3 = this.s0();
            boolean var4 = m.z(var3);
            if (var4) {
                return false;
            }
        }
        boolean var5 = this.K0();
        return var5;
    }

    public void d1(long p0) {
        Long var1 = Long.valueOf(p0, r2);
        this.C0 = var1;
        return;
    }

    public boolean f() {
        if (this.I0 == null) {
            boolean var1 = this.w0.canWrite();
            Boolean var2 = Boolean.valueOf(var1);
            this.I0 = var2;
            boolean var3 = var2.booleanValue();
            if (!var3) {
                boolean var4 = this.Z();
                if (var4) {
                    boolean var5 = this.j1();
                    b var7 = c.h();
                    b var8 = var7.f();
                    b var9 = var8.d("DOCUMENT FILE CANWRITE");
                    b var10 = var9.l(var6);
                    StringBuilder var11 = new StringBuilder("loc:");
                    o0 var12 = this.I();
                    String var13 = var12.toString();
                    var11.append(var13);
                    String var14 = var11.toString();
                    b var15 = var10.g(var14);
                    var15.h();
                }
            }
        }
        boolean var16 = this.I0.booleanValue();
        return var16;
    }

    public boolean f0() {
        boolean var1 = t.e2();
        if (var1) {
            j var2 = j.G();
            boolean var3 = var2.r();
            if (var3) {
                o0 var4 = this.I();
                if (var4 == o0.h) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean f1() {
        return false;
    }

    public boolean g() {
        if (this.B0 == null) {
            i var1 = this.G();
            if (var1 == i.B0) {
                boolean var2 = e0.W(this.w0);
                Boolean var3 = Boolean.valueOf(var2);
                this.B0 = var3;
                this.B0 = Boolean.FALSE;
            } else {
                this.B0 = Boolean.FALSE;
            }
        }
        boolean var4 = Boolean.FALSE.booleanValue();
        return var4;
    }

    public boolean h() {
        if (this.G0 == null) {
            this.h1();
        }
        boolean var1 = this.G0.booleanValue();
        return var1;
    }

    public boolean h0() {
        if (this.C0 == null) {
            this.m1();
            return false;
        }
        long var1 = this.C0.longValue();
        this.m1();
        long var2 = this.C0.longValue();
        if (this.C0 != null) {
            return true;
        }
        return false;
    }

    public void h1() {
        boolean var1 = this.g0(false, true);
        Boolean var2 = Boolean.valueOf(var1);
        this.G0 = var2;
        return;
    }

    public long i() {
        if (this.E0 == null) {
            boolean var1 = t.T1();
            if (var1) {
                this.k1();
            }
            if (this.E0 == null) {
                this.p1();
            }
        }
        long var2 = this.E0.longValue();
        return var2;
    }

    public void i0() {
        this.C0 = null;
        return;
    }

    public void i1() {
        if (this.F0 != null) {
            this.G0 = this.F0;
            return;
        }
        boolean var1 = this.g0(true, false);
        Boolean var2 = Boolean.valueOf(var1);
        this.G0 = var2;
        return;
    }

    public boolean isDirectory() {
        if (this.H0 == null) {
            if (this.G0 != null) {
                boolean var1 = this.G0.booleanValue();
                if (!var1) {
                    return false;
                }
            }
            boolean var2 = this.V0();
            if (var2) {
                this.H0 = Boolean.TRUE;
            } else {
                boolean var3 = t.T1();
                if (var3) {
                    this.k1();
                }
                if (this.H0 == null) {
                    this.g1();
                }
            }
        }
        boolean var4 = this.H0.booleanValue();
        return var4;
    }

    public boolean isHidden() {
        if (this.T0 == null) {
            String var1 = this.t();
            boolean var2 = var1.startsWith(".");
            Boolean var3 = Boolean.valueOf(var2);
            this.T0 = var3;
        }
        boolean var4 = var3.booleanValue();
        return var4;
    }

    public long j() {
        if (this.C0 == null) {
            this.m1();
        }
        long var1 = this.C0.longValue();
        return var1;
    }

    public int j0(j p0) {
        if (p0 == null) {
            return -1;
        }
        int var1 = this.w0.compareTo(p0.w0);
        return var1;
        return -1;
    }

    public int k(boolean p0) {
        this.X0(p0);
        int var1 = this.O();
        return var1;
    }

    public void k0(t p0) {
        this.L0 = p0.L0;
        this.P0 = p0.P0;
        return;
    }

    public void k1() {
        this.l1(true, true, true, false);
        this.q0();
        this.r0();
        this.p0();
        return;
    }

    public String m() {
        if (this.x0 == null) {
            this.m0();
        }
        return this.x0;
    }

    public void m1() {
        boolean var1 = t.T1();
        if (var1) {
            this.k1();
            return;
            this.n1();
            return;
        }
        this.n1();
        return;
    }

    public String n() {
        String var1 = this.w0.getAbsolutePath();
        return var1;
    }

    public boolean n0() {
        if (this.G0 == null) {
            this.i1();
        }
        boolean var1 = this.G0.booleanValue();
        return var1;
    }

    public boolean o(int p0) {
        boolean var1 = super.o(p0);
        if (var1) {
            this.Z0 = null;
        }
        return var1;
    }

    public boolean o0() {
        boolean var1 = this.w0.exists();
        return var1;
    }

    public Uri o1() {
        this.K0 = null;
        Uri var1 = this.E0();
        return var1;
    }

    public o0 s0() {
        if (this.R0 == null) {
            this.l0();
            b var1 = c.h();
            b var2 = var1.b("BASE LOCATION UNIT NULL 2");
            StringBuilder var3 = new StringBuilder("loc:");
            o0 var4 = this.I();
            var3.append(var4);
            var3.append(",path:");
            String var5 = this.w();
            var3.append(var5);
            var3.append(",constructor:");
            var3.append(this.W0);
            var3.append(",retry:");
            if (this.R0 != null) {
            } else {
            }
            var3.append(false);
            String var6 = var3.toString();
            b var7 = var2.g(var6);
            var7.h();
            if (this.R0 == null) {
                o0 var8 = this.I();
                this.R0 = var8;
            }
        }
        return var8;
    }

    public String t() {
        if (this.A0 == null) {
            String var1 = this.w0.getName();
            this.A0 = var1;
        }
        return var1;
    }

    public String t0() {
        if (this.Q0 == null) {
            o0 var1 = this.s0();
            i var2 = var1.d();
            boolean var3 = i.Z(var2);
            if (var3) {
                StringBuilder var4 = new StringBuilder("library:?");
                o0 var5 = this.s0();
                var4.append(var5);
                String var6 = var4.toString();
                b.e(var6);
                o0 var7 = this.s0();
                String var8 = this.v();
                boolean var9 = this.isDirectory();
                Boolean var10 = Boolean.valueOf(var9);
                String var11 = h1.w(var7, var8, var10);
                this.Q0 = var11;
                return var11;
            }
            o0 var12 = this.s0();
            String var13 = this.v();
            String var14 = h1.w(var12, var13, null);
            this.Q0 = var14;
        }
        return var14;
    }

    public a0 u() {
        o0 var1 = this.I();
        if (var1 != o0.h) {
            return null;
        }
        j var2 = j.G();
        boolean var3 = var2.r();
        if (var3) {
            n0 var4 = n0.Y();
            String var5 = this.v();
            a0 var6 = var4.o(var5);
            return var6;
        }
        return null;
    }

    public long u0() {
        if (this.D0 == null) {
            boolean var1 = this.isDirectory();
            if (!var1) {
                String var2 = this.m();
                boolean var3 = a.T(var2);
                if (var3) {
                    String var4 = this.v();
                    a var5 = new a(var4);
                    Long var6 = var5.o();
                    this.D0 = var6;
                    if (this.D0 == null) {
                        Long var7 = var5.n();
                        this.D0 = var7;
                    }
                    if (this.D0 != null) { break; }
                    Long var8 = var5.m();
                    this.D0 = var8;
                } else {
                    c0 var9 = this.x();
                }
            }
            if (this.D0 == null) {
                long var10 = this.j();
                Long var11 = Long.valueOf(var10, r1);
                this.D0 = var11;
            }
        }
        long var12 = var11.longValue();
        return var12;
    }

    public String v0() {
        i var1 = this.G();
        if (var1 == i.H0) {
            boolean var2 = this.isDirectory();
            if (!var2) {
                String var3 = this.W();
                return var3;
            }
            return "";
        }
        if (var1 != i.J0) {
            if (var1 == i.I0) {
            } else {
                String var4 = this.M();
                return var4;
            }
        }
        boolean var5 = this.isDirectory();
        if (!var5) {
            String var6 = this.X();
            return var6;
        }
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
        if (this.Z0 != null) {
            return this.Z0;
        }
        long var2 = this.u0();
        String var3 = this.p(var2, r1, p0);
        this.Z0 = var3;
        return var3;
    }

    public t$b y0() {
        return this.U0;
    }
}
