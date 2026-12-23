// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.file.s (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import android.app.Activity;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import androidx.fragment.app.Fragment;
import ax.c7.h;
import ax.c7.i;
import ax.q7.c;
import ax.s6.o;
import ax.x6.a0;
import ax.x6.k;
import ax.x6.k0;
import ax.x6.m1;
import ax.x6.n;
import ax.x6.o0;
import ax.x6.p;
import ax.x6.q0;
import ax.x6.s1;
import java.io.File;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.logging.Logger;

public class s extends k implements m1 {

    private static final Logger r;
    private static int s;
    private static final List t;
    private static final List u;
    private static final List v;
    private static final List w;
    private static final List x;
    private static final String[] y;
    private static final String[] z;
    private HashMap h;
    private ArrayList i;
    private boolean j;
    private ConcurrentHashMap k;
    private n l;
    private final Object m;
    private HashSet n;
    private HashSet o;
    private Boolean p;
    private boolean q;

    static {
        Logger var1 = Logger.getLogger("FileManager.LocalFileHelper");
        s.r = var1;
        s.s = 327680;
        List var4 = Arrays.asList(var1);
        s.t = var4;
        List var6 = Arrays.asList(var4);
        s.u = var6;
        List var8 = Arrays.asList(var6);
        s.v = var8;
        List var10 = Arrays.asList(var8);
        s.w = var10;
        List var12 = Arrays.asList(var10);
        s.x = var12;
        s.y = var12;
        s.z = var12;
        return;
    }

    public s() {
        super();
        HashMap var2 = new HashMap();
        this.h = var2;
        ArrayList var4 = new ArrayList();
        this.i = var4;
        this.j = 0;
        ConcurrentHashMap var7 = new ConcurrentHashMap();
        this.k = var7;
        Object var9 = new Object();
        this.m = var9;
        this.q = 0;
        return;
    }

    private void A1(List p0, o0 p1) {
        Iterator var1 = s.u.iterator();
        boolean var2 = var1.hasNext();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 30]
        }
        Object var6 = var1.next();
        File var7 = new File("/storage/emulated/", var6);
        boolean var8 = var7.exists();
        if (var8 == null || var8 == 0) {
            // jump to target [offset -23]
        }
        t var12 = new t(this, var7, p1);
        boolean var13 = p0.add(var12);
        return;
    }

    private boolean B0(t p0) {
        Uri var1 = n.d(this, p0, 1);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 17]
        }
        String var5 = p0.s();
        boolean var6 = ".$recycle_bin$".equals(var5);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 4]
        }
        d0.B = var1;
        return 1;
        return 0;
    }

    private InputStream B1(String p0) {
        j var1 = this.A(p0);
        InputStream var2 = this.H(var1, 0L, r2);
        BufferedInputStream var3 = new BufferedInputStream(var2, 32768);
        long var4 = var1.i();
        a var5 = new a(var3, var1);
        return var5;
        return 0;
    }

    private void C1(i p0, j p1, j p2, c p3, i p4) {
        Context var1 = p0.p();
        String var2 = p1.K();
        String var3 = p2.K();
        boolean var4 = var2.equals(var3);
        boolean var5 = p1.isDirectory();
        boolean var6 = this.F1(p1);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 62]
        }
        j var10 = j.G();
        o0 var11 = p1.s0();
        boolean var12 = var10.E0(var11);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 17]
        }
        boolean var16 = p1.Q0();
        if (var16 != null && var16 != 0) {
            // jump to target [offset 3]
        }
        e var20 = new e("/Android/data package folders cannot be renamed from Android 13");
        throw var20;
        n.M(var20, "/Android/data package folders cannot be renamed from Android 13", p2, p3, p4);
        boolean var23 = t.c0();
        if (var23 == null || var23 == 0) {
            // jump to target [offset 60]
        }
        this.P1("/Android/data package folders cannot be renamed from Android 13", var5, 1);
        String var28 = p2.v();
        j var29 = this.A(var28);
        this.Q1(var29, 1, var6, 1, 0);
        return;
        boolean var32 = t.H0();
        if (var32 == null || var32 == 0) {
            // jump to target [offset 36]
        }
        boolean var36 = this.R("/Android/data package folders cannot be renamed from Android 13", p2);
        if (var36 == null || var36 == 0) {
            // jump to target [offset 30]
        }
        n.K(var28, "/Android/data package folders cannot be renamed from Android 13", p2, p3, p4);
        boolean var41 = t.c0();
        if (var41 == null || var41 == 0) {
            // jump to target [offset 20]
        }
        this.P1("/Android/data package folders cannot be renamed from Android 13", var5, this);
        String var46 = p2.v();
        j var47 = this.A(var46);
        this.Q1(var47, 1, var6, 1, 0);
        return;
        boolean var50 = "/Android/data package folders cannot be renamed from Android 13".isDirectory();
        if (var50 == null || var50 == 0) {
            // jump to target [offset 84]
        }
        boolean var54 = t.K();
        if (var54 == null || var54 == 0) {
            // jump to target [offset 13]
        }
        int var58 = "/Android/data package folders cannot be renamed from Android 13".G0();
        int var59 = p2.G0();
        if (var58 == var59) {
            // jump to target [offset 3]
        }
        StringBuilder var63 = new StringBuilder("location:");
        i var64 = "/Android/data package folders cannot be renamed from Android 13".G();
        StringBuilder var65 = var63.append(var64);
        StringBuilder var66 = var63.append(",");
        i var67 = p2.G();
        StringBuilder var68 = var63.append(var67);
        String var69 = var63.toString();
        b var70 = c.h();
        b var71 = var70.f();
        b var72 = var71.b("MOVE ERROR");
        b var73 = var72.j();
        b var74 = var73.g(var69);
        var74.h();
        a.m("treespace problem : doesSupportMoveFileToDifferentParent() == false");
        return;
        this.D1(var73, "MOVE ERROR", "location:", p4);
        return;
    }

    private void D1(j p0, j p1, c p2, i p3) {
        boolean var1 = p0.isDirectory();
        b.c(var1);
        this.L(p0, p1, p2, p3);
        long var4 = p0.i();
        this.Q(p0);
        if (p3 == null || p3 == 0) {
            // jump to target [offset 5]
        }
        p3.a(var4, p2, var4, p2);
        return;
        this.Q(var4);
        throw p0;
        this.Q(var4);
        throw p0;
    }

    private q0 E0(o0 p0, Cursor p1, o p2) {
        String var1 = p1.getString(1);
        long var2 = p1.getLong(2);
        long var3 = p1.getLong(3);
        String var4 = p1.getString(4);
        boolean var5 = this.o1(var4);
        boolean var6 = p1.isNull(2);
        if (var6 != null && var6 != 0) {
            // jump to target [offset 12]
        }
        if (var5 != null && var5 != 0) {
            // jump to target [offset 9]
        }
        boolean var13 = p1.isNull(3);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 3]
        }
        long var17 = p1.getLong(5);
        boolean var18 = p1.isNull(6);
        if (var18 == null || var18 == 0) {
            // jump to target [offset 3]
        }
        long var22 = p1.getLong(6);
        Long var23 = Long.valueOf(var22, r17);
        boolean var24 = t.h1();
        if (var24 == null || var24 == 0) {
            // jump to target [offset 14]
        }
        boolean var28 = p1.isNull(7);
        if (var28 == null || var28 == 0) {
            // jump to target [offset 3]
        }
        int var32 = p1.getInt(7);
        if (var5 != null && var5 != 0) {
            // jump to target [offset 14]
        }
        if (p1 == null || p1 == 0) {
            // jump to target [offset 8]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 3]
        }
        o var42 = h.l(var1, p2);
        if (p2.b != null && p2.b != 0) {
            // jump to target [offset -10]
        }
        File var46 = new File(var1);
        long var47 = var46.lastModified();
        String var48 = h1.h(var1);
        boolean var49 = TextUtils.isEmpty(var48);
        if (var49 != null && var49 != 0) {
            // jump to target [offset -33]
        }
        c0 var53 = d0.i(var48);
        if (var53 == null || var53 == 0) {
            // jump to target [offset -39]
        }
        boolean var57 = var46.isDirectory();
        q0 var58 = new q0(var1, var47, var2, var28, var23, var17, var57, p2.a, var17, var32);
        return var58;
    }

    private void E1(t p0, t p1, c p2, i p3) {
        boolean var1 = p0.isDirectory();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 9]
        }
        this.A0(p0, p1, p2, p3);
        this.F0(p0);
        return;
        this.D1(p0, p1, p2, p3);
        return;
    }

    private boolean F1(j p0) {
        Context var1 = this.p();
        boolean var2 = m.u(var1);
        if (var2 != null && var2 != 0) {
            // jump to target [offset 10]
        }
        boolean var6 = e0.R(p0);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    private boolean G0(j p0, boolean p1) {
        boolean var1 = this.q1();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return 1;
        boolean var6 = e0.U(p0);
        if (var6 != null && var6 != 0) {
            // jump to target [offset 3]
        }
        return 1;
        o0 var11 = p0.s0();
        i var12 = var11.d();
        if (var12 != i.B0) {
            // jump to target [offset 3]
        }
        return 1;
        String var17 = p0.t0();
        boolean var18 = var17.startsWith("/Android");
        if (var18 == null || var18 == 0) {
            // jump to target [offset 15]
        }
        boolean var22 = s.l1(p0);
        if (var22 != null && var22 != 0) {
            // jump to target [offset 8]
        }
        boolean var26 = s.m1(p0);
        if (var26 == null || var26 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        boolean var31 = t.z0();
        if (var31 != null && var31 != 0) {
            // jump to target [offset 15]
        }
        if (p1 != null && p1 != 0) {
            // jump to target [offset 13]
        }
        String var38 = p0.r();
        boolean var39 = d0.S(var38);
        if (var39 != null && var39 != 0) {
            // jump to target [offset 3]
        }
        return 1;
        String var44 = p0.r();
        boolean var45 = "tmp".equals(var44);
        if (var45 == null || var45 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        String var50 = p0.t0();
        boolean var51 = var50.contains(".$recycle_bin$");
        if (var51 == null || var51 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        boolean var56 = t.K();
        if (var56 == null || var56 == 0) {
            // jump to target [offset 20]
        }
        boolean var60 = h1.I("/.localcache", var50);
        if (var60 == null || var60 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        boolean var65 = h1.I("/Android/media/com.cxinventor.file.explorer/.localcache", var50);
        if (var65 == null || var65 == 0) {
            // jump to target [offset 18]
        }
        return 1;
        boolean var70 = t.K();
        if (var70 != null && var70 != 0) {
            // jump to target [offset 11]
        }
        boolean var74 = var65.contains("/localcache");
        if (var74 == null || var74 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public static boolean G1(Context p0, o0 p1, t p2) {
        if (p2 == null || p2 == 0) {
            // jump to target [offset 22]
        }
        boolean var4 = p2.f0();
        if (var4 != null && var4 != 0) {
            // jump to target [offset 14]
        }
        boolean var8 = p2.U0();
        if (var8 != null && var8 != 0) {
            // jump to target [offset 8]
        }
        boolean var12 = p2.W0();
        if (var12 == null || var12 == 0) {
            // jump to target [offset 4]
        }
        return 0;
        if (p2 != null && p2 != 0) {
            // jump to target [offset 4]
        }
        String var20 = 0.D0();
        boolean var21 = s.H1(0, p1, var20);
        return var21;
    }

    public static boolean H1(Context p0, o0 p1, String p2) {
        boolean var1 = t.Z1();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var6 = i.I(p1);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 26]
        }
        if (p2 == null || p2 == 0) {
            // jump to target [offset 8]
        }
        boolean var13 = n.C(p0, p1, p2);
        return var13;
        j var15 = j.G();
        boolean var16 = var15.k0(p1);
        if (var16 == null || var16 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var21 = n.C(var13, p1, 0);
        i var22 = p1.d();
        boolean var23 = i.c0(var22);
        if (var23 != null && var23 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        j var28 = j.G();
        boolean var29 = var28.l0(p1);
        if (var29 == null || var29 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var34 = n.C(var21, p1, 0);
        if (var34 != null && var34 != 0) {
            // jump to target [offset 13]
        }
        j var38 = j.G();
        boolean var39 = var38.k0(p1);
        if (var39 != null && var39 != 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    private void I0(ArrayList p0) {
        ArrayList var1 = new ArrayList();
        if (0 == null || 0 == 0) {
            // jump to target [offset 11]
        }
        boolean var5 = p0.addAll(var1);
        var1.clear();
        Iterator var7 = p0.iterator();
        boolean var8 = var7.hasNext();
        if (var8 == null || var8 == 0) {
            // jump to target [offset 36]
        }
        Object var12 = var7.next();
        if (var12 == null || var12 == 0) {
            // jump to target [offset 13]
        }
        boolean var16 = var1.add(var12);
        int var17 = var12.a();
        var7.remove();
        if (5000 < s.s) {
            // jump to target [offset -30]
        }
        boolean var22 = var7.hasNext();
        this.T1(var1, var22, 5000);
        int var24 = var1.size();
        if (var24 <= 0) {
            // jump to target [offset 32]
        }
        this.T1(var1, 0, 5000);
        Throwable var29 = var24.getCause();
        if ((var29 instanceof TransactionTooLargeException) == null || (var29 instanceof TransactionTooLargeException) == 0) {
            // jump to target [offset 15]
        }
        if (s.s != 327680) {
            // jump to target [offset 9]
        }
        s.s = 163840;
        d.d("executePendingScan", var24);
        if (1 != null && 1 != 0) {
            // jump to target [offset -91]
        }
        return;
    }

    public static boolean I1(Context p0, j p1, boolean p2) {
        boolean var1 = e0.U(p1);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var6 = p1.U0();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var11 = p1.f0();
        if (var11 == null || var11 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var16 = p1.W0();
        if (var16 == null || var16 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        if (p2 == null || p2 == 0) {
            // jump to target [offset 23]
        }
        j var24 = j.G();
        o0 var25 = p1.s0();
        boolean var26 = var24.E0(var25);
        if (var26 == null || var26 == 0) {
            // jump to target [offset 9]
        }
        boolean var30 = s.w0(p0, p1);
        if (var30 == null || var30 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        o0 var35 = p1.s0();
        boolean var36 = s.G1(p0, var35, p1);
        return var36;
    }

    private void J1(j p0, j p1, Throwable p2) {
        boolean var1 = this.x0();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 30]
        }
        boolean var5 = this.t1(p0);
        if (var5 != null && var5 != 0) {
            // jump to target [offset 8]
        }
        boolean var9 = this.t1(p1);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 18]
        }
        n0 var13 = n0.Y();
        String var14 = p0.v();
        String var15 = p1.v();
        boolean var16 = var13.P(var14, var15, 0);
        if (var16 != null && var16 != 0) {
            // jump to target [offset 50]
        }
        p0.h1();
        if (p2 != null && p2 != 0) {
            // jump to target [offset 22]
        }
        boolean var24 = p0.h();
        if (var24 == null || var24 == 0) {
            // jump to target [offset 8]
        }
        a.m("File.renameTo failed");
        return;
        t var30 = new t("move source not exist");
        throw var30;
        boolean var32 = var30.h();
        if (var32 == null || var32 == 0) {
            // jump to target [offset 10]
        }
        j var36 = new j("Files.move failed", p2);
        throw var36;
        t var38 = new t(p2);
        throw var38;
        return;
    }

    private void K0(ArrayList p0, int p1, i p2) {
        int var1 = p0.size();
        if (var1 <= 0) {
            // jump to target [offset 32]
        }
        if (p2 == null || p2 == 0) {
            // jump to target [offset 13]
        }
        int var8 = p0.size();
        p2.a(var8, r1, r2, r3);
        this.I0(p0);
        int var11 = p0.size();
        if (var11 <= 0) {
            // jump to target [offset -26]
        }
        Thread.sleep(500L, r1);
        if (p2 == null || p2 == 0) {
            // jump to target [offset 13]
        }
        int var19 = p0.size();
        p2.a(500L, r1, var19, p1);
        return;
    }

    private String K1(Uri p0, String[] p1, String p2, String[] p3, int p4) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        Context var5 = this.p();
        ContentResolver var6 = var5.getContentResolver();
        Cursor var7 = var6.query(p0, p1, p2, p3, 0);
        if (var7 == null || var7 == 0) {
            // jump to target [offset 20]
        }
        boolean var11 = var7.moveToFirst();
        if (var11 == null || var11 == 0) {
            // jump to target [offset 14]
        }
        String var15 = var7.getString(p4);
        var7.close();
        return var15;
        if (var7 == null || var7 == 0) {
            // jump to target [offset 5]
        }
        var7.close();
        return var7;
        if (var7 == null || var7 == 0) {
            // jump to target [offset 5]
        }
        var7.close();
        throw var5;
    }

    public static j M0(List p0) {
        Iterator var1 = p0.iterator();
        boolean var2 = var1.hasNext();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 21]
        }
        Object var6 = var1.next();
        String var7 = var6.s();
        boolean var8 = ".hidden".equals(var7);
        if (var8 == null || var8 == 0) {
            // jump to target [offset -22]
        }
        return var6;
        return 0;
    }

    private static long O1(long p0) {
        if (r8 >= 0) {
            // jump to target [offset 35]
        }
        if (r13 <= 0) {
            // jump to target [offset 25]
        }
        if (r8 <= 0) {
            // jump to target [offset -22]
        }
        boolean var10 = t.f2();
        if (var10 == null || var10 == 0) {
            // jump to target [offset 8]
        }
        if (r8 <= 0) {
            // jump to target [offset 3]
        }
        return 512L;
        return p0;
    }

    private j P0(t p0, String p1) {
        boolean var1 = p0.K0();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 7]
        }
        t var5 = this.Z0(p0);
        return var5;
        o0 var7 = var5.I();
        boolean var8 = m0.b(var7);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 22]
        }
        o0 var12 = var5.I();
        File var13 = m0.c(var12, p1);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 69]
        }
        o0 var17 = var5.s0();
        t var18 = new t(this, var13, var17, 1);
        return var18;
        o0 var20 = var17.s0();
        boolean var21 = m0.a(var20);
        if (var21 == null || var21 == 0) {
            // jump to target [offset 28]
        }
        boolean var25 = var17.S0();
        if (var25 == null || var25 == 0) {
            // jump to target [offset 22]
        }
        o0 var29 = var17.I();
        File var30 = m0.c(var29, var13);
        if (var30 == null || var30 == 0) {
            // jump to target [offset 33]
        }
        o0 var34 = var17.s0();
        t var35 = new t(this, var30, var34, 1);
        return var35;
        c var37 = c.t();
        boolean var38 = var37.l();
        if (var38 == null || var38 == 0) {
            // jump to target [offset 13]
        }
        c var42 = c.t();
        j var43 = var42.r(this, 0, var30);
        if (var43 == null || var43 == 0) {
            // jump to target [offset 3]
        }
        return var43;
        return 0;
    }

    private void P1(j p0, boolean p1, boolean p2) {
        boolean var1 = this.G0(p0, p1);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 3]
        }
        return;
        this.u0(p0, 1, p1, 0, 0, p2, 0);
        return;
    }

    private void Q1(j p0, boolean p1, boolean p2, boolean p3, boolean p4) {
        boolean var1 = p0.isDirectory();
        boolean var2 = this.G0(p0, var1);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 3]
        }
        return;
        boolean var7 = p0.isDirectory();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 6]
        }
        this.t0(p0, p1, p2, p3);
        return;
        this.u0(p0, 0, 0, p1, p2, p3, p4);
        return;
    }

    public static t R0(File p0) {
        k var1 = z.f(p0);
        String var2 = p0.getAbsolutePath();
        j var3 = var1.A(var2);
        return var3;
        b.f();
        return 0;
    }

    private void R1(j p0, String p1, boolean p2, boolean p3, h p4, c p5) {
        if (p5 == null || p5 == 0) {
            // jump to target [offset 11]
        }
        boolean var4 = p5.isCancelled();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 5]
        }
        Context var8 = this.p();
        List var9 = t0.e(var8, p0, p1, p3);
        ArrayList var10 = new ArrayList();
        long var11 = System.currentTimeMillis();
        Iterator var12 = var9.iterator();
        boolean var13 = var12.hasNext();
        if (var13 == null || var13 == 0) {
            // jump to target [offset 92]
        }
        Object var17 = var12.next();
        String var18 = h1.s(var17);
        boolean var19 = "".equals(var18);
        if (var19 != null && var19 != 0) {
            // jump to target [offset 49]
        }
        long var23 = System.currentTimeMillis();
        int var24 = var10.size();
        if (var24 <= 0) {
            // jump to target [offset 26]
        }
        if (var24 <= 0) {
            // jump to target [offset 18]
        }
        this.L0(p0, var10, 0, p1, p2, p4);
        var10.clear();
        if (p5 == null || p5 == 0) {
            // jump to target [offset 9]
        }
        boolean var36 = p5.isCancelled();
        if (var36 == null || var36 == 0) {
            // jump to target [offset 3]
        }
        return;
        j var41 = this.A(var17);
        boolean var42 = var41.h();
        if (var42 == null || var42 == 0) {
            // jump to target [offset 11]
        }
        boolean var46 = d0.n2(var41);
        if (var46 != null && var46 != 0) {
            // jump to target [offset 5]
        }
        boolean var50 = var10.add(var41);
        int var51 = var10.size();
        if (var51 <= 0) {
            // jump to target [offset 19]
        }
        this.L0(p0, var10, 1, p1, p2, p4);
        var10.clear();
        s$a var57 = new s$a(p0, var9, p4);
        p0.o(p0, p1, p2, p3, var57, p5);
        return;
    }

    private InputStream S0(t p0, long p1) {
        File var1 = p0.w0();
        FileInputStream var2 = new FileInputStream(var1);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 5]
        }
        long var6 = var2.skip(p1, r6);
        return var2;
    }

    public static void S1(Context p0, ArrayList p1, boolean p2, int p3) {
        Intent var1 = new Intent(p0, ScanService.class);
        Object[] var2 = p1.toArray(new d[0]);
        Intent var3 = var1.putExtra("PENDING_SCAN_ARRAY", var2);
        Intent var4 = var1.putExtra("HAS_FOLLOWING_LIST", p2);
        v.g0(p0, var1, 1, 1);
        return;
        b var7 = c.i(p0);
        b var8 = var7.f();
        b var9 = var8.b("START SCAN SERVICE FOREGROUND");
        b var10 = var9.l(1);
        var10.h();
        return;
    }

    private static final String[] T0() {
        boolean var1 = t.h1();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 5]
        }
        return s.z;
        return s.y;
    }

    private void T1(ArrayList p0, boolean p1, int p2) {
        Context var1 = this.p();
        s.S1(var1, p0, p1, p2);
        return;
    }

    private String U0(String p0, boolean p1) {
        boolean var1 = t.b();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        if (p1 == null || p1 == 0) {
            // jump to target [offset 10]
        }
        String var9 = this.K1(MediaStore$Video$Media.EXTERNAL_CONTENT_URI, var1, "_data = ?", var1, 0);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 24]
        }
        String var13 = "image_id".concat(" = ?");
        String var14 = this.K1(MediaStore$Images$Thumbnails.EXTERNAL_CONTENT_URI, var9, var13, var13, 1);
        if (0 == null || 0 == 0) {
            // jump to target [offset 49]
        }
        j var18 = this.A(0);
        boolean var19 = var18.h();
        if (var19 != null && var19 != 0) {
            // jump to target [offset 4]
        }
        j var23 = this.A(p0);
        boolean var24 = var23.h();
        if (var24 == null || var24 == 0) {
            // jump to target [offset 27]
        }
        long var28 = var23.j();
        long var29 = var18.j();
        if (var18 <= 0) {
            // jump to target [offset 15]
        }
        long var33 = var23.j();
        long var34 = System.currentTimeMillis();
        if (var23 >= 0) {
            // jump to target [offset 3]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 10]
        }
        boolean var41 = 0.isEmpty();
        if (var41 == null || var41 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 0;
    }

    public static p V0(Context p0, List p1) {
        Iterator var1 = p1.iterator();
        boolean var2 = var1.hasNext();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 83]
        }
        Object var6 = var1.next();
        boolean var7 = e0.U(var6);
        if (var7 != null && var7 != 0) {
            // jump to target [offset 3]
        }
        if ((var6 instanceof e0) == null || (var6 instanceof e0) == 0) {
            // jump to target [offset 23]
        }
        boolean var14 = var6.t1();
        if (var14 == null || var14 == 0) {
            // jump to target [offset 14]
        }
        String var18 = var6.v();
        t var19 = t.z0(var18);
        o0 var20 = var19.s0();
        boolean var21 = var20.equals(0);
        if (var21 == null || var21 == 0) {
            // jump to target [offset 3]
        }
        boolean var25 = s.G1(p0, var20, var19);
        if (var25 == null || var25 == 0) {
            // jump to target [offset 24]
        }
        boolean var29 = i.I(var20);
        if (var29 == null || var29 == 0) {
            // jump to target [offset 12]
        }
        boolean var33 = var19.R0();
        if (var33 == null || var33 == 0) {
            // jump to target [offset 6]
        }
        String var37 = var19.D0();
        p var38 = new p(var20, var37);
        return var38;
        return var37;
    }

    private boolean V1(j p0, j p1) {
        boolean var1 = p0.Z();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 18]
        }
        o0 var5 = p0.s0();
        if (var5 != o0.f) {
            // jump to target [offset 9]
        }
        boolean var9 = p0.K0();
        if (var9 == null || var9 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        o0 var14 = p0.s0();
        if (var14 != o0.e) {
            // jump to target [offset 12]
        }
        if (var1 == null || var1 == 0) {
            // jump to target [offset 9]
        }
        boolean var21 = p1.Z();
        if (var21 == null || var21 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
        o0 var27 = var21.s0();
        if (var27 != o0.f) {
            // jump to target [offset 12]
        }
        if (var1 != null && var1 != 0) {
            // jump to target [offset 10]
        }
        boolean var34 = p1.Z();
        if (var34 == null || var34 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    private static Bitmap W0(ParcelFileDescriptor p0, int p1, int p2) {
        PdfRenderer var1 = new PdfRenderer(p0);
        Bitmap var2 = Bitmap.createBitmap(p1, p2, Bitmap$Config.ARGB_4444);
        var2.eraseColor(-1);
        PdfRenderer$Page var4 = var1.openPage(0);
        var4.render(var2, 0, 0, 1);
        j0.a(var4);
        j0.a(var1);
        return var2;
        if (var1 == null || var1 == 0) {
            // jump to target [offset 9]
        }
        j0.a(var1);
        j0.a(var1);
        j0.a(p0);
        throw var2;
        if (var1 == null || var1 == 0) {
            // jump to target [offset 9]
        }
        j0.a(var1);
        j0.a(var1);
        j0.a(p0);
        return var1;
        throw p0;
    }

    private boolean W1() {
        if (this.q == null || this.q == 0) {
            // jump to target [offset 22]
        }
        i var4 = this.u();
        if (var4 != i.B0) {
            // jump to target [offset 14]
        }
        j var8 = j.G();
        boolean var9 = var8.r();
        if (var9 == null || var9 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    private t Z0(t p0) {
        String var1 = p0.v();
        Uri var2 = p0.E0();
        o0 var3 = p0.s0();
        o0 var4 = this.v();
        Uri var5 = n.e(var4, var2, var1);
        Context var6 = this.p();
        ContentResolver var7 = var6.getContentResolver();
        Cursor var8 = var7.query(var5, m.g, 0, 0, 0);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 37]
        }
        boolean var12 = var8.moveToFirst();
        if (var12 == null || var12 == 0) {
            // jump to target [offset 25]
        }
        String var16 = h1.s(var1);
        t var17 = new t(this, var2, var3, var16, var8);
        j0.a(var8);
        return var17;
        t var20 = new t();
        throw var20;
        j var22 = new j("query return null");
        throw var22;
        StringBuilder var24 = new StringBuilder("getFileInfo : ");
        Class var25 = var22.getClass();
        String var26 = var25.getSimpleName();
        StringBuilder var27 = var24.append(var26);
        StringBuilder var28 = var24.append(":");
        String var29 = var22.getMessage();
        StringBuilder var30 = var24.append(var29);
        String var31 = var24.toString();
        j var32 = d.a(var31, var22);
        throw var32;
        j var34 = new j(var32);
        throw var34;
        j0.a(var22);
        throw var32;
    }

    private s1 a1(String p0, long p1) {
        p var1 = h.o(p0);
        if (r3 <= 0) {
            // jump to target [offset 4]
        }
        Context var5 = this.p();
        Object var6 = var5.getSystemService("storage");
        File var7 = new File(p0);
        UUID var8 = var6.getUuidForPath(var7);
        long var9 = var6.getAllocatableBytes(var8);
        s1 var10 = new s1(p1, r2, r3, r4, 0);
        return var10;
        g.m(var10);
        return 0;
    }

    private s1 b1() {
        i var1 = this.u();
        String var2 = this.y();
        j var3 = this.A(var2);
        boolean var4 = var3.h();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 202]
        }
        boolean var8 = var3.isDirectory();
        if (var8 != null && var8 != 0) {
            // jump to target [offset 78]
        }
        if (var1 != i.y0) {
            // jump to target [offset 27]
        }
        long var15 = var3.i();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 60]
        }
        this.Q(var3);
        b var20 = c.h();
        b var21 = var20.c("Download root path file size 0 deleted");
        var21.h();
        b var23 = i.g("RootPath is File");
        StringBuilder var24 = new StringBuilder();
        String var25 = var21.A();
        StringBuilder var26 = var24.append(var25);
        StringBuilder var27 = var24.append(":");
        long var28 = "Download root path file size 0 deleted".i();
        StringBuilder var29 = var24.append(var28, "Download root path file size 0 deleted");
        String var30 = var24.toString();
        b var31 = var23.g(var30);
        var31.h();
        a.m("Root path is file");
        return 0;
        b var35 = b.k();
        List var36 = var35.g("Download root path file size 0 deleted");
        if (var36 != null && var36 != 0) {
            // jump to target [offset 6]
        }
        List var40 = this.e0("Download root path file size 0 deleted");
        if (("Download root path file size 0 deleted" instanceof w) == null || ("Download root path file size 0 deleted" instanceof w) == 0) {
            // jump to target [offset 8]
        }
        p$a var44 = "Download root path file size 0 deleted".t1();
        if (var40 == null || var40 == 0) {
            // jump to target [offset 51]
        }
        ArrayList var48 = new ArrayList(var40);
        int var49 = var48.size();
        if (0 >= var49) {
            // jump to target [offset 34]
        }
        Object var53 = var48.get(0);
        File var54 = var53.w0();
        boolean var55 = var54.exists();
        if (var55 == null || var55 == 0) {
            // jump to target [offset -20]
        }
        int var59 = e0.A(var54, var44);
        long var60 = e0.u(var54, var44);
        String var61 = this.y();
        boolean var62 = TextUtils.isEmpty(var61);
        if (var62 != null && var62 != 0) {
            // jump to target [offset 20]
        }
        String var66 = this.y();
        boolean var67 = "/".equals(var66);
        if (var67 != null && var67 != 0) {
            // jump to target [offset 8]
        }
        s1 var71 = this.c1();
        s1 var72 = new s1(var24, var60, var24, r14, var71.d, r16, 0);
        return var72;
        t var74 = new t("StorageSpaceIteration root file not found");
        throw var74;
    }

    private s1 c1() {
        String var1 = this.y();
        boolean var2 = TextUtils.isEmpty(var1);
        if (var2 != null && var2 != 0) {
            // jump to target [offset 159]
        }
        i var6 = this.u();
        if (var6 != i.w0) {
            // jump to target [offset 60]
        }
        j var10 = j.G();
        boolean var11 = var10.p0();
        if (var11 != null && var11 != 0) {
            // jump to target [offset 50]
        }
        boolean var15 = var1.equals("/storage/emulated/0");
        if (var15 == null || var15 == 0) {
            // jump to target [offset 42]
        }
        File var19 = Environment.getRootDirectory();
        long var20 = var19.getTotalSpace();
        File var21 = Environment.getDataDirectory();
        long var22 = var21.getTotalSpace();
        if (r7 <= 0) {
            // jump to target [offset 7]
        }
        long var26 = s.O1(var22, r4);
        long var27 = s.O1(var22, r4);
        s1 var28 = this.d1(var1, var27, 0);
        return var28;
        i var30 = this.u();
        if (var30 == i.x0) {
            // jump to target [offset 26]
        }
        i var34 = this.u();
        if (var34 == i.D0) {
            // jump to target [offset 18]
        }
        i var38 = this.u();
        if (var38 == i.F0) {
            // jump to target [offset 10]
        }
        i var42 = this.u();
        if (var42 != i.E0) {
            // jump to target [offset 54]
        }
        boolean var46 = this.n1();
        if (var46 == null || var46 == 0) {
            // jump to target [offset 48]
        }
        boolean var50 = h.M();
        if (var50 != null && var50 != 0) {
            // jump to target [offset 37]
        }
        Context var54 = this.p();
        o0 var55 = this.v();
        String var56 = n.x(var54, var55, 0);
        boolean var57 = TextUtils.isEmpty(var56);
        if (var57 != null && var57 != 0) {
            // jump to target [offset 19]
        }
        Uri var61 = Uri.parse(var56);
        Context var62 = this.p();
        o0 var63 = this.v();
        s1 var64 = n.k(var62, this, var63, var61);
        return var64;
        s1 var66 = this.d1(var64, 0L, 1000000000000L);
        return var66;
        s1 var68 = this.d1(var66, 0L, 1000000000000L);
        return var68;
        b var70 = c.q("LOCAL STORAGE SPACE");
        StringBuilder var71 = new StringBuilder();
        i var72 = this.u();
        String var73 = var72.A();
        StringBuilder var74 = var71.append(var73);
        StringBuilder var75 = var71.append(" ");
        String var76 = this.y();
        StringBuilder var77 = var71.append(var76);
        StringBuilder var78 = var71.append(" (");
        r var79 = h.D();
        StringBuilder var80 = var71.append(var79);
        StringBuilder var81 = var71.append(")");
        String var82 = var71.toString();
        b var83 = var70.g(var82);
        var83.h();
        a.m("no root path");
        return var62;
    }

    private s1 d1(String p0, long p1) {
        boolean var1 = t.T1();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 7]
        }
        s1 var5 = this.f1(p0, p1, r4);
        return var5;
        s1 var7 = this.e1(var5, p1, r4);
        return var7;
    }

    private s1 e1(String p0, long p1) {
        File var1 = new File(p0);
        if (p0 <= 0) {
            // jump to target [offset 4]
        }
        long var5 = var1.getTotalSpace();
        long var6 = var1.getUsableSpace();
        s1 var7 = new s1(p1, r3, r4, r5, 0);
        return var7;
    }

    private s1 f1(String p0, long p1) {
        p var1 = h.o(p0);
        if (r5 <= 0) {
            // jump to target [offset 4]
        }
        int var5 = Long.signum(var1.c, r6);
        boolean var6 = m.C();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 140]
        }
        i var10 = this.u();
        if (var10 != i.w0) {
            // jump to target [offset 132]
        }
        if (var1.a <= 0) {
            // jump to target [offset 123]
        }
        if (var1.a < 0) {
            // jump to target [offset 112]
        }
        if (r4 <= 0) {
            // jump to target [offset 21]
        }
        if (r4 >= 0) {
            // jump to target [offset 14]
        }
        s1 var26 = new s1(var1.b, r9, var1, r11, 0);
        return var26;
        boolean var28 = t.R0();
        if (var28 == null || var28 == 0) {
            // jump to target [offset 26]
        }
        s1 var32 = this.a1(p0, p1, r21);
        if (var26 == null || var26 == 0) {
            // jump to target [offset 16]
        }
        if (var26 <= 0) {
            // jump to target [offset 10]
        }
        if (var32.b >= 0) {
            // jump to target [offset 3]
        }
        return var32;
        String var43 = h1.R(p0, "DCIM");
        File var44 = new File(var43);
        boolean var45 = var44.exists();
        if (var45 == null || var45 == 0) {
            // jump to target [offset 30]
        }
        s1 var49 = this.e1(var43, p1, r1);
        if (r4 == null || r4 == 0) {
            // jump to target [offset 20]
        }
        if (r4 <= 0) {
            // jump to target [offset 14]
        }
        if (var49.b >= 0) {
            // jump to target [offset 7]
        }
        return var49;
        s1 var60 = new s1(var1.b, r9, var1, r11, 0);
        return var60;
        g.m(var49);
        return 0;
    }

    private InputStream i1(String p0) {
        File var1 = new File(p0);
        long var2 = var1.length();
        if (r4 != null && r4 != 0) {
            // jump to target [offset 7]
        }
        InputStream var6 = b.n();
        return var6;
        BitmapFactory$Options var8 = new BitmapFactory$Options();
        var8.inJustDecodeBounds = 1;
        Bitmap var10 = BitmapFactory.decodeFile(var6, var8);
        if (var8.outWidth <= 0) {
            // jump to target [offset 12]
        }
        if (var8.outHeight > 0) {
            // jump to target [offset 3]
        }
        InputStream var17 = this.B1(var6);
        return var17;
        InputStream var19 = b.n();
        return var19;
    }

    private InputStream j1(String p0) {
        String var1 = this.U0(p0, 1);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 106]
        }
        j var5 = this.A(p0);
        boolean var6 = var5.b0();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 53]
        }
        ParcelFileDescriptor var10 = var5.V(1);
        Context var11 = this.p();
        FileDescriptor var12 = var10.getFileDescriptor();
        Bitmap var13 = v.g(var11, 0, var12, 0, 512);
        var10.close();
        var11.printStackTrace();
        Context var16 = this.p();
        Bitmap var17 = v.g(var16, var13, var10, var10, 512);
        if (var10 == null || var10 == 0) {
            // jump to target [offset 17]
        }
        if (var10 == null || var10 == 0) {
            // jump to target [offset 5]
        }
        var10.close();
        throw var17;
        Context var26 = this.p();
        Bitmap var27 = v.g(var26, var17, var10, var10, 512);
        if (var27 != null && var27 != 0) {
            // jump to target [offset 6]
        }
        Bitmap var31 = a.b();
        ByteArrayOutputStream var32 = new ByteArrayOutputStream(32768);
        boolean var33 = var31.compress(Bitmap$CompressFormat.PNG, 0, var32);
        byte[] var34 = var32.toByteArray();
        ByteArrayInputStream var35 = new ByteArrayInputStream(var34);
        return var35;
        InputStream var37 = this.B1(Bitmap$CompressFormat.PNG);
        return var37;
    }

    public static boolean l1(j p0) {
        boolean var1 = t.K();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var6 = e0.U(p0);
        if (var6 != null && var6 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        o0 var11 = p0.s0();
        if (var11 == o0.e) {
            // jump to target [offset 14]
        }
        o0 var15 = p0.s0();
        if (var15 != o0.f) {
            // jump to target [offset 3]
        }
        return 0;
        String var20 = p0.t0();
        boolean var21 = h1.K("/Android/data", var20, 1);
        return var21;
        b var23 = c.h();
        b var24 = var23.f();
        b var25 = var24.b("SUBDIRECTORY ERROR");
        b var26 = var25.l(var21);
        var26.h();
        return 0;
    }

    public static boolean m1(j p0) {
        boolean var1 = e0.U(p0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        o0 var6 = p0.s0();
        if (var6 == o0.e) {
            // jump to target [offset 20]
        }
        o0 var10 = p0.s0();
        if (var10 != o0.f) {
            // jump to target [offset 11]
        }
        boolean var14 = t.K();
        if (var14 == null || var14 == 0) {
            // jump to target [offset 5]
        }
        return 0;
        String var19 = p0.t0();
        boolean var20 = h1.K("/Android/obb", var19, 1);
        return var20;
        b var22 = c.h();
        b var23 = var22.f();
        b var24 = var23.b("SUBDIRECTORY ERROR");
        b var25 = var24.l(var20);
        var25.h();
        return 0;
    }

    private boolean n1() {
        boolean var1 = t.Z1();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        o0 var6 = this.v();
        j var7 = j.G();
        boolean var8 = var7.k0(var6);
        return var8;
    }

    private boolean o1(String p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 13]
        }
        boolean var4 = "vnd.android.document/directory".equals(p0);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    public static void p0(s p0, ArrayList p1, int p2, i p3) {
        p0.K0(p1, p2, p3);
        return;
    }

    private boolean p1(Exception p0) {
        Class var1 = p0.getClass();
        String var2 = var1.getSimpleName();
        boolean var3 = "AccessDeniedException".equals(var2);
        if (var3 == null || var3 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        Class var8 = p0.getClass();
        String var9 = var8.getSimpleName();
        boolean var10 = "DirectoryNotEmptyException".equals(var9);
        if (var10 == null || var10 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        String var15 = p0.getMessage();
        if (var15 == null || var15 == 0) {
            // jump to target [offset 15]
        }
        String var19 = p0.getMessage();
        boolean var20 = var19.endsWith("Operation not permitted");
        if (var20 == null || var20 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public static void q0(s p0, j p1, boolean p2, boolean p3, boolean p4, boolean p5) {
        p0.Q1(p1, p2, p3, p4, p5);
        return;
    }

    private boolean q1() {
        if (this.p != null && this.p != 0) {
            // jump to target [offset 16]
        }
        i var4 = this.u();
        boolean var5 = i.n0(var4);
        Boolean var6 = Boolean.valueOf(var5);
        this.p = var6;
        boolean var8 = var6.booleanValue();
        return var8;
    }

    private void r0(t p0, o0 p1, File[] p2, List p3, boolean p4) {
        boolean var1 = p0.M0();
        if (0 >= r1) {
            // jump to target [offset 108]
        }
        String var5 = p2[0].getName();
        boolean var6 = h1.D(var5);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 5]
        }
        i var10 = this.u();
        if (var10 != i.B0) {
            // jump to target [offset 25]
        }
        boolean var14 = p2[0].isDirectory();
        if (var14 == null || var14 == 0) {
            // jump to target [offset 19]
        }
        File var18 = p0.w0();
        t var19 = new t(this, var18, p2[0], 0, p4);
        boolean var20 = p3.add(var19);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 40]
        }
        o0 var24 = p0.I();
        boolean var25 = m0.a(var24);
        if (var25 == null || var25 == 0) {
            // jump to target [offset 30]
        }
        boolean var29 = "data".equals(var19);
        if (var29 != null && var29 != 0) {
            // jump to target [offset 10]
        }
        boolean var33 = "obb".equals(var19);
        if (var33 == null || var33 == 0) {
            // jump to target [offset 14]
        }
        String var37 = p2[0].getAbsolutePath();
        j var38 = this.A(var37);
        boolean var39 = p3.add(var38);
        File var40 = p0.w0();
        t var41 = new t(this, var40, p2[0], p1, p4);
        boolean var42 = p3.add(var41);
        return;
    }

    private boolean r1(t p0) {
        i var1 = p0.G();
        boolean var2 = i.e0(var1);
        if (var2 != null && var2 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var7 = p0.R0();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var12 = d0.n2(p0);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        String var17 = p0.v();
        boolean var18 = var17.endsWith(".tmp");
        if (var18 == null || var18 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    private void s0(j p0, boolean p1, boolean p2) {
        boolean var1 = this.G0(p0, 1);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 3]
        }
        return;
        this.u0(p0, 0, 1, 0, 0, p1, p2);
        return;
    }

    public static boolean s1(Context p0, o0 p1, Uri p2) {
        String var1 = p2.toString();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 24]
        }
        b var5 = c.h();
        b var6 = var5.d("DOCUMENT TREE URI ERROR 1");
        String var7 = p2.toString();
        b var8 = var6.g(var7);
        var8.h();
        return 0;
        int var11 = var8.lastIndexOf("/");
        if (var11 >= 0) {
            // jump to target [offset 24]
        }
        b var15 = c.h();
        b var16 = var15.d("DOCUMENT TREE URI ERROR 2");
        String var17 = p2.toString();
        b var18 = var16.g(var17);
        var18.h();
        return 0;
        int var21 = var18.lastIndexOf("/");
        String var22 = var18.substring(var21);
        String var23 = var17.e();
        String var24 = h1.h(var23);
        StringBuilder var25 = new StringBuilder("/");
        StringBuilder var26 = var25.append(var24);
        String var27 = var25.toString();
        boolean var28 = var22.startsWith(var27);
        if (var28 == null || var28 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    private void t0(j p0, boolean p1, boolean p2, boolean p3) {
        Stack var1 = new Stack();
        Object var2 = var1.push(p0);
        int var3 = var1.size();
        if (var3 <= 0) {
            // jump to target [offset 73]
        }
        Object var7 = var1.pop();
        this.u0(var7, 0, 1, p1, p2, p3, 0);
        List var9 = this.e0(var7);
        Iterator var10 = var9.iterator();
        boolean var11 = var10.hasNext();
        if (var11 == null || var11 == 0) {
            // jump to target [offset -39]
        }
        Object var15 = var10.next();
        boolean var16 = var15.isDirectory();
        if (var16 == null || var16 == 0) {
            // jump to target [offset 8]
        }
        Object var20 = var1.push(var15);
        this.u0(var15, 0, 0, p1, p2, p3, 0);
        return;
    }

    private boolean t1(j p0) {
        i var1 = this.u();
        if (var1 == i.B0) {
            // jump to target [offset 15]
        }
        o0 var5 = p0.s0();
        i var6 = var5.d();
        if (var6 != i.B0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    private void u0(j p0, boolean p1, boolean p2, boolean p3, boolean p4, boolean p5, boolean p6) {
        String var1 = p0.v();
        boolean var2 = this.k.containsKey(var1);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 36]
        }
        Object var6 = this.k.get(var1);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 26]
        }
        boolean var10 = this.i.remove(var6);
        Object var11 = this.k.remove(var1);
        if (var6.q != null && var6.q != 0) {
            // jump to target [offset 12]
        }
        if (p1 != 1) {
            // jump to target [offset 10]
        }
        if (var6.q0 == null || var6.q0 == 0) {
            // jump to target [offset 6]
        }
        return;
        if (p2 == null || p2 == 0) {
            // jump to target [offset 41]
        }
        if (p1 == null || p1 == 0) {
            // jump to target [offset 39]
        }
        Iterator var28 = this.i.iterator();
        boolean var29 = var28.hasNext();
        if (var29 == null || var29 == 0) {
            // jump to target [offset 27]
        }
        Object var33 = var28.next();
        boolean var34 = h1.K(var1, var33.X, 1);
        if (var34 == null || var34 == 0) {
            // jump to target [offset -18]
        }
        var28.remove();
        Object var39 = this.k.remove(var33.X);
        i var40 = p0.G();
        String var41 = var40.C();
        int var42 = p0.C();
        long var43 = p0.j();
        d var44 = new d(var1, var41, var42, var43, r7, p1, p2, p3, p4, p5, p6);
        Object var45 = this.k.put(var1, var44);
        boolean var46 = this.i.add(var44);
        boolean var47 = t.b2();
        if (var47 == null || var47 == 0) {
            // jump to target [offset 20]
        }
        if (this.n == null || this.n == 0) {
            // jump to target [offset 16]
        }
        String var54 = p0.K();
        boolean var55 = this.n.contains(var54);
        if (var55 == null || var55 == 0) {
            // jump to target [offset 6]
        }
        var44.v0 = 1;
        this.j = 1;
        return;
        throw var55;
    }

    private List v1(j p0) {
        o0 var1 = p0.s0();
        ArrayList var2 = new ArrayList();
        boolean var3 = p0.U0();
        if (var3 == null || var3 == 0) {
            // jump to target [offset 20]
        }
        c var7 = c.t();
        String var8 = p0.v();
        List var9 = var7.G(this, var1, var8);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 70]
        }
        boolean var13 = var2.addAll(var9);
        return var2;
        boolean var15 = this.W1();
        if (var15 != null && var15 != 0) {
            // jump to target [offset 60]
        }
        File var19 = p0.w0();
        File[] var20 = var19.listFiles();
        b var21 = c.h();
        b var22 = var21.f();
        b var23 = var22.d("LLISTCH2 ArrayStoreException");
        var23.h();
        g.m(var20);
        return 0;
        b var27 = c.h();
        b var28 = var27.f();
        b var29 = var28.d("LLISTCH2 OutOfMemoryError");
        var29.h();
        g.m(var20);
        return 0;
        if (0 == null || 0 == 0) {
            // jump to target [offset 10]
        }
        boolean var36 = p0.W0();
        this.r0(p0, var1, 0, var2, var36);
        if (0 == null || 0 == 0) {
            // jump to target [offset 8]
        }
        int var41 = var2.size();
        if (var41 != null && var41 != 0) {
            // jump to target [offset 123]
        }
        boolean var45 = i.I(var1);
        if (var45 == null || var45 == 0) {
            // jump to target [offset 117]
        }
        boolean var49 = p0.R0();
        if (var49 == null || var49 == 0) {
            // jump to target [offset 111]
        }
        o0 var53 = p0.I();
        boolean var54 = m0.b(var53);
        if (var54 == null || var54 == 0) {
            // jump to target [offset 28]
        }
        o0 var58 = p0.I();
        String var59 = p0.v();
        File var60 = m0.c(var58, var59);
        if (var60 == null || var60 == 0) {
            // jump to target [offset 87]
        }
        File[] var64 = var60.listFiles();
        if (var64 == null || var64 == 0) {
            // jump to target [offset 81]
        }
        this.r0(p0, var1, var64, var2, 1);
        o0 var69 = p0.s0();
        boolean var70 = m0.a(var69);
        if (var70 == null || var70 == 0) {
            // jump to target [offset 34]
        }
        boolean var74 = p0.S0();
        if (var74 == null || var74 == 0) {
            // jump to target [offset 28]
        }
        o0 var78 = p0.I();
        String var79 = p0.v();
        File var80 = m0.c(var78, var79);
        if (var80 == null || var80 == 0) {
            // jump to target [offset 45]
        }
        File[] var84 = var80.listFiles();
        if (var84 == null || var84 == 0) {
            // jump to target [offset 39]
        }
        this.r0(p0, var1, var84, var2, 1);
        c var89 = c.t();
        boolean var90 = var89.l();
        if (var90 == null || var90 == 0) {
            // jump to target [offset 23]
        }
        c var94 = c.t();
        String var95 = p0.v();
        List var96 = var94.G(this, var1, var95);
        if (var96 == null || var96 == 0) {
            // jump to target [offset 9]
        }
        p0.c1(1);
        boolean var101 = var2.addAll(var96);
        return var2;
        if (var84 == null || var84 == 0) {
            // jump to target [offset 18]
        }
        int var106 = var2.size();
        if (var106 != null && var106 != 0) {
            // jump to target [offset 204]
        }
        File var110 = p0.w0();
        boolean var111 = var110.canRead();
        if (var111 != null && var111 != 0) {
            // jump to target [offset 194]
        }
        boolean var115 = this.t1(p0);
        if (var115 == null || var115 == 0) {
            // jump to target [offset 99]
        }
        boolean var119 = this.x0();
        if (var119 == null || var119 == 0) {
            // jump to target [offset 34]
        }
        // ... (91 additional opcodes)
    }

    public static boolean w0(Context p0, t p1) {
        boolean var1 = p1.S0();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 79]
        }
        boolean var5 = p1.f();
        if (var5 != null && var5 != 0) {
            // jump to target [offset 71]
        }
        boolean var9 = p1.U0();
        if (var9 == null || var9 == 0) {
            // jump to target [offset 3]
        }
        c var13 = c.r();
        List var14 = var13.q();
        if (var14 == null || var14 == 0) {
            // jump to target [offset 55]
        }
        int var18 = var14.size();
        if (var18 != 1) {
            // jump to target [offset 49]
        }
        Object var22 = var14.get(0);
        boolean var23 = var22.isDirectory();
        if (var23 == null || var23 == 0) {
            // jump to target [offset 37]
        }
        String var27 = var22.s();
        boolean var28 = var27.contains(".");
        if (var28 == null || var28 == 0) {
            // jump to target [offset 25]
        }
        String var32 = p1.D0();
        String var33 = var22.s();
        String var34 = h1.R(var32, var33);
        o0 var35 = p1.s0();
        boolean var36 = n.C(p0, var35, var34);
        if (var36 == null || var36 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    private List w1(j p0) {
        Context var1 = this.p();
        String var2 = p0.v();
        String var3 = var2.toLowerCase(Locale.ROOT);
        int var4 = var3.hashCode();
        String var5 = p0.s();
        ContentResolver var6 = var1.getContentResolver();
        Uri var7 = w1.c("external");
        String[] var8 = s.T0();
        String var9 = String.valueOf(var4);
        Cursor var10 = var6.query(var7, var8, "bucket_id=? AND bucket_display_name=?", var9, "_data asc");
        if (var10 != null && var10 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        int var15 = var10.getCount();
        if (var15 > 0) {
            // jump to target [offset 6]
        }
        var10.close();
        return 0;
        ArrayList var21 = new ArrayList();
        o0 var22 = p0.s0();
        o var23 = new o();
        boolean var24 = var10.moveToNext();
        if (var24 == null || var24 == 0) {
            // jump to target [offset 41]
        }
        q0 var28 = this.E0(var22, var10, var23);
        t var29 = this.D0(var22, var28);
        if (0 == null || 0 == 0) {
            // jump to target [offset 23]
        }
        String var33 = 0.v();
        String var34 = var29.v();
        boolean var35 = var33.equalsIgnoreCase(var34);
        if (var35 == null || var35 == 0) {
            // jump to target [offset 9]
        }
        if (var35 <= 0) {
            // jump to target [offset -34]
        }
        boolean var42 = var21.remove(0);
        boolean var43 = var21.add(var29);
        var10.close();
        return var21;
        return 0;
    }

    private boolean x0() {
        j var1 = j.G();
        boolean var2 = var1.r();
        return var2;
    }

    private void x1(j p0, List p1, o0 p2) {
        boolean var1 = i.I(p2);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 4]
        }
        Context var5 = this.p();
        b var6 = b.F(var5);
        List var7 = var6.B();
        Iterator var8 = var7.iterator();
        boolean var9 = var8.hasNext();
        if (var9 == null || var9 == 0) {
            // jump to target [offset 128]
        }
        Object var13 = var8.next();
        String var14 = var13.t();
        boolean var15 = TextUtils.isEmpty(var14);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 3]
        }
        String var19 = p0.v();
        String var20 = var13.t();
        String var21 = h1.R(var19, var20);
        File var22 = new File(var21);
        boolean var23 = var22.exists();
        if (var23 == null || var23 == 0) {
            // jump to target [offset 15]
        }
        t var27 = new t(this, var22, p2);
        boolean var28 = p1.add(var27);
        boolean var29 = t.j();
        if (var29 == null || var29 == 0) {
            // jump to target [offset -67]
        }
        boolean var33 = var27.D();
        if (var33 == null || var33 == 0) {
            // jump to target [offset -73]
        }
        t var37 = new t(this, var22, p2, 1, 0, 1, 0, 0L, r13, 0L, r15);
        boolean var38 = var37.K0();
        if (var38 == null || var38 == 0) {
            // jump to target [offset 31]
        }
        var37.h1();
        boolean var43 = var37.h();
        if (var43 == null || var43 == 0) {
            // jump to target [offset 6]
        }
        boolean var47 = p1.add(var37);
        Context var48 = this.p();
        n var49 = n.b(var48);
        Context var50 = this.p();
        var49.e(var50);
        var37.a1(1);
        boolean var53 = p1.add(var37);
        return;
    }

    private void y0(j p0) {
        boolean var1 = p0.h();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 60]
        }
        boolean var5 = p0.isDirectory();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 3]
        }
        return;
        b var10 = c.h();
        b var11 = var10.d("LLISTCH1");
        StringBuilder var12 = new StringBuilder();
        boolean var13 = p0.isDirectory();
        StringBuilder var14 = var12.append(var13);
        StringBuilder var15 = var12.append(":");
        boolean var16 = p0.h();
        StringBuilder var17 = var12.append(var16);
        String var18 = var12.toString();
        b var19 = var11.g(var18);
        var19.h();
        a.m("file is not directory");
        return;
        b var23 = i.g("LLISTCH0");
        StringBuilder var24 = new StringBuilder("Location = ");
        i var25 = this.u();
        String var26 = var25.A();
        StringBuilder var27 = var24.append(var26);
        String var28 = var24.toString();
        b var29 = var23.g(var28);
        var29.h();
        e.n();
        return;
    }

    private void z0() {
        this.i.clear();
        this.k.clear();
        this.j = 0;
        return;
    }

    private void z1(List p0, o0 p1) {
        File var1 = new File("/storage/emulated");
        boolean var2 = var1.exists();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 10]
        }
        t var6 = new t(this, var1, p1);
        boolean var7 = p0.add(var6);
        return;
    }

    public j A(String p0) {
        File var1 = new File(p0);
        t var2 = new t(this, var1, 0);
        boolean var3 = t.K();
        if (var3 == null || var3 == 0) {
            // jump to target [offset 15]
        }
        boolean var7 = var2.R0();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 9]
        }
        j var11 = this.P0(var2, p0);
        if (var11 == null || var11 == 0) {
            // jump to target [offset 3]
        }
        return var11;
        return var2;
    }

    public void A0(t p0, t p1, c p2, i p3) {
        boolean var1 = p0.isDirectory();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 108]
        }
        boolean var5 = p1.h();
        if (var5 != null && var5 != 0) {
            // jump to target [offset 56]
        }
        String var9 = p1.v();
        boolean var10 = var9.endsWith("com.cxinventor.file.explorer");
        if (var10 == null || var10 == 0) {
            // jump to target [offset 41]
        }
        String var14 = p1.t0();
        boolean var15 = "/Android/data/com.cxinventor.file.explorer".equals(var14);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 29]
        }
        Context var19 = this.p();
        File var20 = h.u(var19);
        String var21 = p1.v();
        j var22 = this.A(var21);
        boolean var23 = var22.h();
        if (var23 != null && var23 != 0) {
            // jump to target [offset 9]
        }
        boolean var27 = this.N(var22);
        boolean var28 = this.N(var22);
        List var29 = this.e0(p0);
        Iterator var30 = var29.iterator();
        boolean var31 = var30.hasNext();
        if (var31 == null || var31 == 0) {
            // jump to target [offset 33]
        }
        Object var35 = var30.next();
        String var36 = var22.v();
        String var37 = var35.s();
        String var38 = h1.R(var36, var37);
        j var39 = this.A(var38);
        this.A0(var35, var39, p2, p3);
        return;
        this.L(var30, var22, p2, p3);
        return;
    }

    public InputStream B(String p0, String p1, String p2) {
        j var1 = this.A(p1);
        String var2 = var1.m();
        String var3 = var1.B0();
        String var4 = var1.r();
        InputStream var5 = this.h1(var3, var4, var2);
        return var5;
    }

    public boolean C(j p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 6]
        }
        b.f();
        return 1;
        boolean var6 = p0.Z();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 11]
        }
        boolean var10 = t.H0();
        if (var10 == null || var10 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
        return 1;
    }

    public t C0(File p0, o0 p1, boolean p2) {
        t var1 = new t(this, p0, p1, p2);
        return var1;
    }

    public List D(j p0, i$f p1) {
        this.y0(p0);
        boolean var2 = p0.d0();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 101]
        }
        boolean var6 = p0.f1();
        if (var6 != null && var6 != 0) {
            // jump to target [offset 95]
        }
        List var10 = n.J(this, p0);
        return var10;
        b var12 = c.h();
        b var13 = var12.b("listchildren local document runtime");
        b var14 = var13.l(p1);
        var14.h();
        List var16 = this.v1(var10);
        j var17 = j.G();
        o0 var18 = var13.s0();
        boolean var19 = var17.E0(var18);
        if (var19 == null || var19 == 0) {
            // jump to target [offset 44]
        }
        boolean var23 = var13.Q0();
        if (var23 == null || var23 == 0) {
            // jump to target [offset 38]
        }
        Context var27 = this.p();
        n var28 = n.b(var27);
        Context var29 = this.p();
        boolean var30 = var28.c(var29, var13);
        if (var30 == null || var30 == 0) {
            // jump to target [offset 20]
        }
        Context var34 = this.p();
        n var35 = n.b(var34);
        Context var36 = this.p();
        var35.e(var36);
        Uri var38 = var13.o1();
        var14.printStackTrace();
        List var40 = this.v1(var16);
        return var40;
        boolean var42 = t.i1();
        if (var42 == null || var42 == 0) {
            // jump to target [offset 44]
        }
        i var46 = var40.G();
        boolean var47 = i.Z(var46);
        if (var47 == null || var47 == 0) {
            // jump to target [offset 34]
        }
        if (this.n == null || this.n == 0) {
            // jump to target [offset 13]
        }
        String var54 = var40.v();
        boolean var55 = this.n.contains(var54);
        if (var55 == null || var55 == 0) {
            // jump to target [offset 3]
        }
        if (var14 != i$f.X) {
            // jump to target [offset 15]
        }
        List var62 = this.w1(var40);
        if (var62 == null || var62 == 0) {
            // jump to target [offset 9]
        }
        int var66 = var62.size();
        if (var66 == null || var66 == 0) {
            // jump to target [offset 3]
        }
        return var62;
        List var71 = this.v1(var40);
        return var71;
    }

    public t D0(o0 p0, q0 p1) {
        File var1 = new File(p1.a);
        t var2 = new t(this, var1, p0, p1.b, 0, 1, 1, p1.d, r9, p1.c, r11);
        if (p1.f == null || p1.f == 0) {
            // jump to target [offset 9]
        }
        long var6 = p1.f.longValue();
        var2.Z0(var6, p1);
        return var2;
    }

    public int E(String p0, String p1) {
        j var1 = this.A(p1);
        String var2 = var1.m();
        int var3 = this.g1(p0, p1, var2);
        return var3;
    }

    public String F(j p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        i var5 = this.u();
        if (var5 != i.B0) {
            // jump to target [offset 17]
        }
        boolean var9 = p0.c();
        if (var9 != null && var9 != 0) {
            // jump to target [offset 11]
        }
        c0 var13 = p0.x();
        if (c0.n0 == var13) {
            // jump to target [offset 3]
        }
        return 0;
        String var18 = e0.d0(p0);
        return var18;
    }

    public void F0(j p0) {
        boolean var1 = p0.isDirectory();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 30]
        }
        List var5 = this.e0(p0);
        Iterator var6 = var5.iterator();
        boolean var7 = var6.hasNext();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 12]
        }
        Object var11 = var6.next();
        this.F0(var11);
        this.Q(p0);
        return;
        this.Q(p0);
        return;
    }

    public void G(j p0) {
        b.g("not support delete file recursively");
        return;
    }

    public InputStream H(j p0, long p1) {
        boolean var1 = p0.d0();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 49]
        }
        Context var5 = this.p();
        InputStream var6 = n.t(var5, p0, p1, r11);
        boolean var7 = p0.R0();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 27]
        }
        long var11 = p0.i();
        s$e var12 = new s$e(var6, var11, r5, p1, r7);
        return var12;
        return var6;
        InputStream var15 = this.S0(p0, p0, r5);
        return var15;
        boolean var17 = p0.U0();
        if (var17 == null || var17 == 0) {
            // jump to target [offset 32]
        }
        c var21 = c.t();
        String var22 = var15.v();
        InputStream var23 = var21.s(var22, p0, r5);
        boolean var24 = p0.R0();
        if (var24 == null || var24 == 0) {
            // jump to target [offset 13]
        }
        long var28 = p0.i();
        s$e var29 = new s$e(var23, var28, var6, p0, r5);
        return var29;
        return var23;
        InputStream var32 = this.S0(var29, p0, r5);
        return var32;
        g.m(var32);
        return 0;
        j var36 = j.G();
        boolean var37 = var36.q0();
        if (var37 == null || var37 == 0) {
            // jump to target [offset 46]
        }
        n0 var41 = n0.Y();
        String var42 = 0.v();
        boolean var43 = var41.m(var42);
        if (var43 == null || var43 == 0) {
            // jump to target [offset 32]
        }
        Context var47 = this.p();
        boolean var48 = j.l(var47);
        if (var48 == null || var48 == 0) {
            // jump to target [offset 11]
        }
        n0 var52 = n0.Y();
        FileInputStream var53 = var52.w(0, p0, r5);
        n0 var54 = n0.Y();
        FileInputStream var55 = var54.z(var53, p0, r5);
        if (var55 == null || var55 == 0) {
            // jump to target [offset 3]
        }
        return var55;
        j var60 = d.c("getInputStream", var29, 0);
        if (var60 == null || var60 == 0) {
            // jump to target [offset 3]
        }
        throw var60;
        t var65 = new t(var29);
        throw var65;
    }

    public void H0(i p0) {
        int var1 = this.i.size();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 6]
        }
        return;
        ArrayList var6 = new ArrayList(this.i);
        this.z0();
        int var8 = var6.size();
        Context var9 = this.p();
        r0.b(var9, var6, p0);
        Context var11 = this.p();
        int var12 = r0.c(var11, var6, 1, p0);
        this.K0(var6, var8, p0);
        return;
        throw p0;
    }

    public void I(Activity p0, Fragment p1, c$a p2) {
        p2.H();
        p2.W(1, 0);
        return;
    }

    public boolean J() {
        return 0;
    }

    public void J0() {
        int var1 = this.i.size();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 6]
        }
        return;
        ArrayList var6 = new ArrayList(this.i);
        this.z0();
        boolean var8 = t.T();
        if (var8 != null && var8 != 0) {
            // jump to target [offset 8]
        }
        boolean var12 = t.S();
        if (var12 == null || var12 == 0) {
            // jump to target [offset 16]
        }
        Context var16 = this.p();
        r0.f(var16, var6);
        int var18 = var6.size();
        if (var18 != null && var18 != 0) {
            // jump to target [offset 3]
        }
        this.I0(var6);
        int var23 = var6.size();
        if (var23 <= 0) {
            // jump to target [offset 15]
        }
        s$d var27 = new s$d(this, var6, 500L, r3);
        o var28 = var27.h(new Long[0]);
        return;
        throw new Long[0];
    }

    public void K(j p0, k0 p1, String p2, long p3, Long p4, a0 p5, boolean p6, c p7, i p8) {
        boolean var1 = p0.h();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 766]
        }
        j var5 = this.N1(p0);
        boolean var6 = var5.h();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 19]
        }
        boolean var10 = var5.isDirectory();
        boolean var11 = p0.isDirectory();
        if (var10 == var11) {
            // jump to target [offset 3]
        }
        f var15 = new f(1);
        throw var15;
        boolean var17 = p0.a0();
        if (var17 == null || var17 == 0) {
            // jump to target [offset 189]
        }
        InputStream var21 = var11.b();
        if (var21 == null || var21 == 0) {
            // jump to target [offset 179]
        }
        c var25 = c.t();
        String var26 = p0.v();
        OutputStream var27 = var25.v(var26, 1);
        BufferedOutputStream var28 = new BufferedOutputStream(var27, 8192);
        long var29 = j0.c(var21, var28, p3, r18, p7, p8);
        var28.close();
        if (p4 == null || p4 == 0) {
            // jump to target [offset 27]
        }
        long var34 = p4.longValue();
        if ("location:" < 0) {
            // jump to target [offset 19]
        }
        long var38 = p4.longValue();
        boolean var39 = this.d(p0, var38, "location:");
        boolean var40 = this.r1(p0);
        if (var40 == null || var40 == 0) {
            // jump to target [offset 57]
        }
        StringBuilder var44 = new StringBuilder(var15);
        String var45 = p0.v();
        StringBuilder var46 = var44.append(var45);
        String var47 = var44.toString();
        b.e(var47);
        String var49 = p0.v();
        j var50 = this.A(var49);
        this.Q1(var50, 0, 0, 0, 1);
        var21.close();
        var50.printStackTrace();
        String var54 = p0.s();
        boolean var55 = h1.N(var54);
        if (var55 != null && var55 != 0) {
            // jump to target [offset 10]
        }
        n var59 = new n("shizuku write file error 1", var50);
        throw var59;
        j var61 = d.a("shizuku write file error 2", var50);
        throw var61;
        if (var28 == null || var28 == 0) {
            // jump to target [offset 5]
        }
        var28.close();
        var21.close();
        var61.printStackTrace();
        throw "shizuku write file error 2";
        a.m(0);
        return;
        boolean var72 = p0.Z();
        if (var72 != null && var72 != 0) {
            // jump to target [offset 365]
        }
        InputStream var76 = "shizuku write file error 1".b();
        if (var76 != null && var76 != 0) {
            // jump to target [offset 65]
        }
        if (("shizuku write file error 1" instanceof i$e) == null || ("shizuku write file error 1" instanceof i$e) == 0) {
            // jump to target [offset 36]
        }
        b var83 = l.d("NULL INPUTSTREAM");
        StringBuilder var84 = new StringBuilder(0);
        o0 var85 = "shizuku write file error 1".d();
        String var86 = var85.k();
        StringBuilder var87 = var84.append(var86);
        String var88 = var84.toString();
        b var89 = var83.g(var88);
        var89.h();
        b var91 = l.d(var88);
        Class var92 = var86.getClass();
        String var93 = var92.getName();
        b var94 = var91.g(var93);
        var94.h();
        a.m(0);
        return;
        File var98 = p0.w0();
        FileOutputStream var99 = new FileOutputStream(var98);
        BufferedOutputStream var100 = new BufferedOutputStream(var99, 8192);
        long var101 = j0.c(var76, var100, 0, r18, p7, p8);
        if (p6 == null || p6 == 0) {
            // jump to target [offset 30]
        }
        boolean var105 = this.n0();
        if (var105 == null || var105 == 0) {
            // jump to target [offset 24]
        }
        FileDescriptor var109 = var99.getFD();
        var109.sync();
        var100.close();
        i var112 = var109.u();
        if (var112 != i.x0) {
            // jump to target [offset 43]
        }
        if (p6 == null || p6 == 0) {
            // jump to target [offset 41]
        }
        j var119 = var109.N1(p0);
        boolean var120 = var119.h();
        // ... (214 additional opcodes)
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

    public void L0(j p0, List p1, boolean p2, String p3, boolean p4, h p5) {
        List var1 = e0.k(p1, p3, p4, 1);
        p5.c0(var1, p2);
        return;
    }

    public List L1(j p0) {
        ArrayList var1 = new ArrayList();
        InputStream var2 = this.H(p0, 0L, r5);
        InputStreamReader var3 = new InputStreamReader(var2);
        BufferedReader var4 = new BufferedReader(var3);
        String var5 = var4.readLine();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 19]
        }
        boolean var9 = var5.isEmpty();
        if (var9 != null && var9 != 0) {
            // jump to target [offset -10]
        }
        boolean var13 = var1.add(var5);
        var4.close();
        return var1;
        b var16 = c.h();
        b var17 = var16.f();
        b var18 = var17.d("DOT_HIDDEN READ ERROR");
        b var19 = var18.l(var5);
        var19.h();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 5]
        }
        var4.close();
        return var4;
        if (var4 == null || var4 == 0) {
            // jump to target [offset 5]
        }
        var4.close();
        throw var19;
    }

    public void M(j p0, j p1, c p2, i p3) {
        boolean var1 = p1.h();
        b.a(var1);
        boolean var3 = p0.U0();
        if (var3 == null || var3 == 0) {
            // jump to target [offset 71]
        }
        long var7 = p0.i();
        boolean var8 = p0.isDirectory();
        c var9 = c.t();
        String var10 = p0.v();
        String var11 = p1.v();
        boolean var12 = var9.J(var10, var11);
        if (var12 != null && var12 != 0) {
            // jump to target [offset 5]
        }
        this.J1(p0, p1, 0);
        if (p3 == null || p3 == 0) {
            // jump to target [offset 5]
        }
        p3.a(var7, r10, var7, r10);
        boolean var21 = this.r1(p0);
        if (var21 == null || var21 == 0) {
            // jump to target [offset 5]
        }
        this.P1(p0, var8, 1);
        boolean var26 = this.r1(p1);
        if (var26 == null || var26 == 0) {
            // jump to target [offset 324]
        }
        boolean var30 = this.F1(p0);
        String var31 = p1.v();
        j var32 = this.A(var31);
        this.Q1(var32, 0, var30, 1, 0);
        return;
        boolean var35 = this.V1(p0, p1);
        if (var35 != null && var35 != 0) {
            // jump to target [offset 298]
        }
        long var39 = 0.i();
        boolean var40 = 0.isDirectory();
        boolean var41 = t.O0();
        if (var41 == null || var41 == 0) {
            // jump to target [offset 238]
        }
        String var45 = 0.B0();
        Path var46 = Paths.get(var45, new String[0]);
        String var47 = var32.B0();
        Path var48 = Paths.get(var47, new String[0]);
        if (var46 == null || var46 == 0) {
            // jump to target [offset 25]
        }
        if (var48 == null || var48 == 0) {
            // jump to target [offset 23]
        }
        FileSystem var55 = var46.getFileSystem();
        FileSystem var56 = var48.getFileSystem();
        boolean var57 = var55.equals(var56);
        if (var57 != null && var57 != 0) {
            // jump to target [offset 9]
        }
        b.f();
        Path var62 = Files.move(var46, var48, new CopyOption[0]);
        boolean var63 = t.e();
        if (var63 == null || var63 == 0) {
            // jump to target [offset 21]
        }
        boolean var67 = this.p1(var46);
        if (var67 == null || var67 == 0) {
            // jump to target [offset 15]
        }
        boolean var71 = s.m1(var30);
        if (var71 != null && var71 != 0) {
            // jump to target [offset 64]
        }
        boolean var75 = s.m1(0);
        if (var75 == null || var75 == 0) {
            // jump to target [offset 3]
        }
        boolean var79 = t.K();
        if (var79 == null || var79 == 0) {
            // jump to target [offset 21]
        }
        boolean var83 = this.p1(var46);
        if (var83 == null || var83 == 0) {
            // jump to target [offset 15]
        }
        boolean var87 = var32.R0();
        if (var87 != null && var87 != 0) {
            // jump to target [offset 39]
        }
        boolean var91 = 0.R0();
        if (var91 == null || var91 == 0) {
            // jump to target [offset 3]
        }
        boolean var95 = t.K();
        if (var95 == null || var95 == 0) {
            // jump to target [offset 46]
        }
        boolean var99 = this.p1(var46);
        if (var99 == null || var99 == 0) {
            // jump to target [offset 40]
        }
        boolean var103 = s.l1(0);
        if (var103 != null && var103 != 0) {
            // jump to target [offset 8]
        }
        boolean var107 = s.l1(var30);
        if (var107 == null || var107 == 0) {
            // jump to target [offset 28]
        }
        boolean var111 = 0.isDirectory();
        if (var111 == null || var111 == 0) {
            // jump to target [offset 22]
        }
        boolean var115 = 0.isDirectory();
        if (var115 == null || var115 == 0) {
            // jump to target [offset 9]
        }
        this.E1(0, var32, p2, 0);
        this.D1(p0, p1, p2, p3);
        // ... (69 additional opcodes)
    }

    public boolean M1(j p0) {
        String var1 = p0.K();
        String var2 = h1.R(var1, ".hidden");
        j var3 = this.A(var2);
        boolean var4 = var3.h();
        if (var4 != null && var4 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        List var9 = this.L1(var3);
        if (var9 != null && var9 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        OutputStream var14 = this.c(var2, 0);
        OutputStreamWriter var15 = new OutputStreamWriter(var14);
        Iterator var16 = var9.iterator();
        boolean var17 = var16.hasNext();
        if (var17 == null || var17 == 0) {
            // jump to target [offset 39]
        }
        Object var21 = var16.next();
        if (1 != null && 1 != 0) {
            // jump to target [offset 14]
        }
        var15.write("\n");
        String var26 = p0.s();
        boolean var27 = var21.equals(var26);
        if (var27 != null && var27 != 0) {
            // jump to target [offset -34]
        }
        var15.write(var21);
        if (var15 == null || var15 == 0) {
            // jump to target [offset -39]
        }
        var15.close();
        return 1;
        p0.printStackTrace();
        if (0 == null || 0 == 0) {
            // jump to target [offset 5]
        }
        0.close();
        return 0;
        if (0 == null || 0 == 0) {
            // jump to target [offset 5]
        }
        0.close();
        throw p0;
    }

    public boolean N(j p0) {
        boolean var1 = p0.h();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var6 = p0.U0();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 15]
        }
        c var10 = c.t();
        String var11 = p0.v();
        boolean var12 = var10.o(var11);
        return var12;
        boolean var14 = var10.Z();
        if (var14 != null && var14 != 0) {
            // jump to target [offset 44]
        }
        File var18 = var10.w0();
        boolean var19 = var18.mkdir();
        if (var19 == null || var19 == 0) {
            // jump to target [offset 6]
        }
        this.s0(var12, 0, 1);
        if (var19 != null && var19 != 0) {
            // jump to target [offset 27]
        }
        boolean var27 = this.x0();
        if (var27 == null || var27 == 0) {
            // jump to target [offset 21]
        }
        boolean var31 = this.t1(var12);
        if (var31 == null || var31 == 0) {
            // jump to target [offset 15]
        }
        n0 var35 = n0.Y();
        String var36 = var12.v();
        boolean var37 = var35.i(var36);
        return var37;
        return var35;
        boolean var40 = this.B0(var37);
        return var40;
        return var31;
    }

    public InputStream N0(String p0) {
        Context var1 = this.p();
        byte[] var2 = v.k(var1, p0, 0);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 8]
        }
        ByteArrayInputStream var6 = new ByteArrayInputStream(var2);
        return var6;
        String var8 = this.K1(MediaStore$Audio$Media.EXTERNAL_CONTENT_URI, var6, "_data = ?", var6, 0);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 25]
        }
        String var12 = this.K1(MediaStore$Audio$Albums.EXTERNAL_CONTENT_URI, var8, "_id = ? AND album_art IS NOT NULL", var8, 0);
        if (0 == null || 0 == 0) {
            // jump to target [offset 25]
        }
        boolean var16 = 0.isEmpty();
        if (var16 != null && var16 != 0) {
            // jump to target [offset 19]
        }
        j var20 = this.A(0);
        boolean var21 = var20.h();
        if (var21 == null || var21 == 0) {
            // jump to target [offset 7]
        }
        InputStream var25 = this.B1(0);
        return var25;
        return 0;
    }

    public j N1(t p0) {
        String var1 = p0.w();
        File var2 = new File(var1);
        o0 var3 = p0.s0();
        boolean var4 = p0.W0();
        t var5 = this.C0(var2, var3, var4);
        var5.k0(p0);
        boolean var7 = t.K();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 15]
        }
        boolean var11 = var5.R0();
        if (var11 == null || var11 == 0) {
            // jump to target [offset 9]
        }
        j var15 = this.P0(var5, var1);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 3]
        }
        return var15;
        return var5;
    }

    public boolean O(j p0) {
        boolean var1 = p0.h();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var6 = p0.U0();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 15]
        }
        c var10 = c.t();
        String var11 = p0.v();
        boolean var12 = var10.p(var11);
        return var12;
        boolean var14 = var12.Z();
        if (var14 != null && var14 != 0) {
            // jump to target [offset 64]
        }
        File var18 = p0.w0();
        boolean var19 = var18.createNewFile();
        if (var19 == null || var19 == 0) {
            // jump to target [offset 21]
        }
        String var23 = p0.v();
        j var24 = this.A(var23);
        this.Q1(var24, 0, 0, 0, 1);
        return var19;
        return var19;
        boolean var28 = this.x0();
        if (var28 == null || var28 == 0) {
            // jump to target [offset 21]
        }
        boolean var32 = this.t1(p0);
        if (var32 == null || var32 == 0) {
            // jump to target [offset 15]
        }
        n0 var36 = n0.Y();
        String var37 = p0.v();
        boolean var38 = var36.h(var37);
        return var38;
        var38.printStackTrace();
        return 0;
        Uri var42 = n.d(this, p0, 0);
        if (var42 == null || var42 == 0) {
            // jump to target [offset 20]
        }
        String var46 = p0.v();
        j var47 = this.A(var46);
        this.Q1(var47, 0, 0, 0, 1);
        return 1;
        return 0;
    }

    public j O0(String p0, o0 p1) {
        File var1 = new File(p0);
        t var2 = this.C0(var1, p1, 0);
        return var2;
    }

    public boolean P() {
        return 0;
    }

    public void Q(j p0) {
        boolean var1 = p0.U0();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 53]
        }
        boolean var5 = p0.isDirectory();
        c var6 = c.t();
        String var7 = p0.v();
        boolean var8 = var6.q(var7);
        if (var8 != null && var8 != 0) {
            // jump to target [offset 25]
        }
        p0.h1();
        boolean var13 = p0.h();
        if (var13 == null || var13 == 0) {
            // jump to target [offset 8]
        }
        a.m("Shizuku.delete failed.");
        return;
        t var19 = new t("Shizuku.delete failed : not exist");
        throw var19;
        boolean var21 = this.r1("Shizuku.delete failed : not exist");
        if (var21 == null || var21 == 0) {
            // jump to target [offset 257]
        }
        this.P1(var19, var5, 0);
        return;
        boolean var27 = var21.Z();
        if (var27 != null && var27 != 0) {
            // jump to target [offset 231]
        }
        boolean var31 = var19.isDirectory();
        if (var31 == null || var31 == 0) {
            // jump to target [offset 24]
        }
        File var35 = var21.w0();
        String[] var36 = var35.list();
        if (var36 == null || var36 == 0) {
            // jump to target [offset 14]
        }
        if (var36 > 0) {
            // jump to target [offset 3]
        }
        k var43 = new k("File.delete directory that has children");
        throw var43;
        boolean var45 = t.O0();
        if (var45 == null || var45 == 0) {
            // jump to target [offset 24]
        }
        String var49 = "File.delete directory that has children".B0();
        Path var50 = Paths.get(var49, new String[0]);
        Files.delete(var50);
        File var52 = "File.delete directory that has children".w0();
        boolean var53 = var52.delete();
        boolean var54 = m.d();
        if (var54 == null || var54 == 0) {
            // jump to target [offset 27]
        }
        if (var53 == null || var53 == 0) {
            // jump to target [offset 25]
        }
        File var61 = "File.delete directory that has children".w0();
        boolean var62 = var61.exists();
        if (var62 == null || var62 == 0) {
            // jump to target [offset 15]
        }
        File var66 = e0.z(var61);
        boolean var67 = var61.renameTo(var66);
        if (var67 == null || var67 == 0) {
            // jump to target [offset 5]
        }
        boolean var71 = var66.delete();
        if (var53 != null && var53 != 0) {
            // jump to target [offset 129]
        }
        boolean var75 = this.x0();
        if (var75 == null || var75 == 0) {
            // jump to target [offset 24]
        }
        boolean var79 = this.t1(var43);
        if (var79 == null || var79 == 0) {
            // jump to target [offset 18]
        }
        n0 var83 = n0.Y();
        String var84 = var43.v();
        boolean var85 = var83.j(var84);
        if (var85 == null || var85 == 0) {
            // jump to target [offset 4]
        }
        "File.delete directory that has children".h1();
        boolean var90 = "File.delete directory that has children".h();
        if (var90 == null || var90 == 0) {
            // jump to target [offset 84]
        }
        i var94 = var43.G();
        if (var94 != i.B0) {
            // jump to target [offset 17]
        }
        boolean var98 = var43.f();
        if (var98 == null || var98 == 0) {
            // jump to target [offset 3]
        }
        w var102 = new w("Read only system file.delete failed");
        throw var102;
        if (1 == null || 1 == 0) {
            // jump to target [offset 34]
        }
        String var107 = 1.getMessage();
        StringBuilder var108 = new StringBuilder("File.delete failed dir=:");
        StringBuilder var109 = var108.append(var31);
        StringBuilder var110 = var108.append(":");
        StringBuilder var111 = var108.append(var107);
        String var112 = var108.toString();
        j var113 = new j(var112, 1);
        throw var113;
        StringBuilder var115 = new StringBuilder("File.delete failed dir=");
        StringBuilder var116 = var115.append(":");
        StringBuilder var117 = var115.append(",exists=true");
        String var118 = var115.toString();
        j var119 = new j(var118);
        throw var119;
        // ... (14 additional opcodes)
    }

    public InputStream Q0(String p0) {
        String var1 = this.U0(p0, 0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 12]
        }
        Object var5 = this.h.put(p0, Boolean.FALSE);
        InputStream var6 = this.B1(p0);
        return var6;
        Object var8 = this.h.put(var6, Boolean.TRUE);
        InputStream var9 = this.B1(Boolean.FALSE);
        return var9;
    }

    public boolean R(j p0, j p1) {
        boolean var1 = e0.U(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 18]
        }
        boolean var5 = e0.U(p1);
        if (var5 != null && var5 != 0) {
            // jump to target [offset 3]
        }
        boolean var9 = t.T0(p0, p1);
        return var9;
        b.f();
        i var12 = var9.G();
        i var13 = p1.G();
        if (var12 != var13) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public void U1(j p0) {
        ArrayList var1 = new ArrayList();
        String var2 = p0.v();
        i var3 = p0.G();
        String var4 = var3.C();
        int var5 = p0.C();
        long var6 = p0.j();
        d var7 = new d(var2, var4, var5, var6, r6, 0, 0, 0, 1, 0, 0);
        boolean var8 = var1.add(var7);
        this.T1(var1, 0, 10000);
        return;
    }

    public InputStream X0(String p0) {
        Context var1 = this.p();
        float var2 = v.s(var1);
        File var3 = new File(p0);
        ParcelFileDescriptor var4 = ParcelFileDescriptor.open(var3, 268435456);
        if (var4 != null && var4 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        Bitmap var9 = s.W0(var4, var2, var2);
        if (var9 != null && var9 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        ByteArrayOutputStream var14 = new ByteArrayOutputStream(32768);
        boolean var15 = var9.compress(Bitmap$CompressFormat.PNG, 0, var14);
        var9.recycle();
        byte[] var17 = var14.toByteArray();
        ByteArrayInputStream var18 = new ByteArrayInputStream(var17);
        return var18;
        return 0;
    }

    public ParcelFileDescriptor Y0(t p0) {
        boolean var1 = p0.a0();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 17]
        }
        c var5 = c.t();
        String var6 = p0.v();
        ParcelFileDescriptor var7 = var5.x(var6);
        return var7;
        boolean var9 = var7.Z();
        if (var9 != null && var9 != 0) {
            // jump to target [offset 13]
        }
        File var13 = var7.w0();
        ParcelFileDescriptor var14 = ParcelFileDescriptor.open(var13, 805306368);
        return var14;
        Context var16 = this.p();
        ParcelFileDescriptor var17 = n.w(var16, var14);
        return var17;
        g.m(var17);
        return 0;
    }

    public void Z(Context p0, o0 p1) {
        super.Z(p0, p1);
        boolean var2 = t.Z1();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 9]
        }
        n var6 = new n(p0);
        this.l = var6;
        if (p1 == o0.e) {
            // jump to target [offset 12]
        }
        i var11 = p1.d();
        boolean var12 = i.Z(var11);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 84]
        }
        HashSet var16 = new HashSet();
        this.n = var16;
        Iterator var18 = s.v.iterator();
        boolean var19 = var18.hasNext();
        if (var19 == null || var19 == 0) {
            // jump to target [offset 24]
        }
        Object var23 = var18.next();
        String var24 = o0.e.e();
        String var25 = h1.Q(var24, var23);
        boolean var26 = this.n.add(var25);
        HashSet var27 = new HashSet();
        this.o = var27;
        Iterator var29 = s.x.iterator();
        boolean var30 = var29.hasNext();
        if (var30 == null || var30 == 0) {
            // jump to target [offset 24]
        }
        Object var34 = var29.next();
        String var35 = o0.e.e();
        String var36 = h1.Q(var35, var34);
        boolean var37 = this.o.add(var36);
        if (p1 == o0.f) {
            // jump to target [offset 12]
        }
        i var41 = p1.d();
        boolean var42 = i.Z(var41);
        if (var42 == null || var42 == 0) {
            // jump to target [offset 67]
        }
        if (this.n != null && this.n != 0) {
            // jump to target [offset 9]
        }
        HashSet var49 = new HashSet();
        this.n = var49;
        j var51 = j.G();
        boolean var52 = var51.t0();
        if (var52 == null || var52 == 0) {
            // jump to target [offset 46]
        }
        String var56 = o0.f.e();
        boolean var57 = TextUtils.isEmpty(var56);
        if (var57 != null && var57 != 0) {
            // jump to target [offset 36]
        }
        Iterator var61 = s.w.iterator();
        boolean var62 = var61.hasNext();
        if (var62 == null || var62 == 0) {
            // jump to target [offset 24]
        }
        Object var66 = var61.next();
        String var67 = o0.f.e();
        String var68 = h1.Q(var67, var66);
        boolean var69 = this.n.add(var68);
        return;
    }

    public boolean a() {
        return 1;
    }

    public void b() {
        return;
    }

    public boolean b0() {
        return 1;
    }

    public OutputStream c(String p0, boolean p1) {
        j var1 = this.A(p0);
        boolean var2 = var1.a0();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 11]
        }
        c var6 = c.t();
        OutputStream var7 = var6.v(p0, p1);
        return var7;
        boolean var9 = var6.Z();
        if (var9 == null || var9 == 0) {
            // jump to target [offset 13]
        }
        OutputStream var13 = n.u(this, var6, p1);
        return var13;
        y5.p(var13);
        return 0;
        boolean var17 = this.x0();
        if (var17 == null || var17 == 0) {
            // jump to target [offset 40]
        }
        boolean var21 = this.t1(var6);
        if (var21 == null || var21 == 0) {
            // jump to target [offset 34]
        }
        boolean var25 = var6.h();
        s$c var26 = new s$c(this, var6, p1, var25);
        return var26;
        n0 var28 = n0.Y();
        FileOutputStream var29 = var28.D(var6, p1);
        if (var29 == null || var29 == 0) {
            // jump to target [offset 3]
        }
        return var29;
        FileNotFoundException var34 = new FileNotFoundException("failed to open outputstream using root");
        throw var34;
        boolean var36 = var6.h();
        s$c var37 = new s$c(this, var6, "failed to open outputstream using root", var36);
        return var37;
    }

    public boolean d(j p0, long p1) {
        if (r3 >= 0) {
            // jump to target [offset 3]
        }
        return 0;
        if ((p0 instanceof t) != null && (p0 instanceof t) != 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var9 = p0.U0();
        if (var9 == null || var9 == 0) {
            // jump to target [offset 20]
        }
        c var13 = c.t();
        String var14 = p0.v();
        boolean var15 = var13.K(var14, p1, r7);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 5]
        }
        p0.d1(p1, r7);
        return var15;
        File var21 = p0.w0();
        boolean var22 = var21.setLastModified(p1, r7);
        if (var22 == null || var22 == 0) {
            // jump to target [offset 8]
        }
        p0.i0();
        return var22;
        return var22;
        b var29 = c.h();
        b var30 = var29.f();
        b var31 = var30.d("set last modified");
        b var32 = var31.l(var22);
        StringBuilder var33 = new StringBuilder("base:");
        o0 var34 = p0.s0();
        String var35 = var34.k();
        StringBuilder var36 = var33.append(var35);
        String var37 = var33.toString();
        b var38 = var32.g(var37);
        var38.h();
        return 0;
    }

    public int g1(String p0, String p1, String p2) {
        boolean var1 = p2.startsWith("image");
        if (var1 == null || var1 == 0) {
            // jump to target [offset 32]
        }
        Object var5 = this.h.get(p1);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 22]
        }
        boolean var9 = var5.booleanValue();
        if (var9 != 1) {
            // jump to target [offset 15]
        }
        a var13 = new a(p1);
        int var14 = var13.l("Orientation", 0);
        return var14;
        return -1;
    }

    public InputStream h1(String p0, String p1, String p2) {
        if (p1 == null || p1 == 0) {
            // jump to target [offset 7]
        }
        String var4 = p1.toLowerCase();
        c0 var5 = d0.h(0);
        if (c0.X == var5) {
            // jump to target [offset 148]
        }
        boolean var9 = p2.startsWith("audio");
        if (var9 == null || var9 == 0) {
            // jump to target [offset 4]
        }
        if (c0.Z == var5) {
            // jump to target [offset 129]
        }
        boolean var16 = p2.startsWith("video");
        if (var16 == null || var16 == 0) {
            // jump to target [offset 4]
        }
        if (c0.n0 == var5) {
            // jump to target [offset 76]
        }
        boolean var23 = p2.startsWith("image");
        if (var23 == null || var23 == 0) {
            // jump to target [offset 3]
        }
        if (c0.A0 == var5) {
            // jump to target [offset 54]
        }
        boolean var30 = p2.equals("application/vnd.android.package-archive");
        if (var30 == null || var30 == 0) {
            // jump to target [offset 3]
        }
        if (c0.v0 != var5) {
            // jump to target [offset 13]
        }
        boolean var37 = t.u1();
        if (var37 == null || var37 == 0) {
            // jump to target [offset 7]
        }
        InputStream var41 = this.X0(p0);
        boolean var42 = "epub".equals(0);
        if (var42 == null || var42 == 0) {
            // jump to target [offset 17]
        }
        Context var46 = this.p();
        InputStream var47 = c.c(var46, var41);
        if (var47 != null && var47 != 0) {
            // jump to target [offset 69]
        }
        InputStream var51 = b.n();
        InputStream var52 = this.i1(var51);
        Context var53 = this.p();
        InputStream var54 = b.r(var53, var52);
        boolean var55 = d0.Z(var53);
        if (var55 == null || var55 == 0) {
            // jump to target [offset 30]
        }
        Context var59 = this.p();
        float var60 = v.s(var59);
        InputStream var61 = this.Q0(var54);
        InputStream var62 = c.e(var61, var60);
        if (var62 != null && var62 != 0) {
            // jump to target [offset 21]
        }
        InputStream var66 = b.n();
        InputStream var67 = this.Q0(var66);
        InputStream var68 = this.j1(var67);
        InputStream var69 = this.N0(var68);
        if (var69 != null && var69 != 0) {
            // jump to target [offset 6]
        }
        InputStream var73 = b.n();
        return var73;
    }

    public boolean k1() {
        int var1 = this.i.size();
        if (var1 <= 0) {
            // jump to target [offset 4]
        }
        return 0;
        throw 0;
    }

    public void m(j p0, String p1, boolean p2, boolean p3, h p4, c p5) {
        this.R1(p0, p1, p2, p3, p4, p5);
        return;
    }

    public void o0(String p0, long p1) {
        j var1 = this.A(p0);
        boolean var2 = var1.Z();
        if (var2 != null && var2 != 0) {
            // jump to target [offset 21]
        }
        RandomAccessFile var6 = new RandomAccessFile(p0, "rw");
        var6.setLength(p1, r5);
        var6.close();
        return;
        var6.close();
        throw p0;
        n.P(this, var6, p1, r5);
        return;
        y5.p(p0);
        return;
    }

    public long q() {
        i var1 = this.u();
        int var2 = var1.ordinal();
        StringBuilder var3 = new StringBuilder("freespace not reachable : ");
        i var4 = this.u();
        String var5 = var4.A();
        StringBuilder var6 = var3.append(var5);
        String var7 = var3.toString();
        b.g(var7);
        StringBuilder var9 = new StringBuilder("INVALID GETFREESPACE CALL FOR LOCATOIN : ");
        i var10 = this.u();
        StringBuilder var11 = var9.append(var10);
        String var12 = var9.toString();
        s.r.severe(var12);
        j var14 = new j();
        throw var14;
        String var16 = this.y();
        boolean var17 = TextUtils.isEmpty(var16);
        if (var17 != null && var17 != 0) {
            // jump to target [offset 21]
        }
        s1 var21 = this.c1();
        if (var21 == null || var21 == 0) {
            // jump to target [offset 15]
        }
        if (r5 == null || r5 == 0) {
            // jump to target [offset 9]
        }
        if (var21 < 0) {
            // jump to target [offset 3]
        }
        return var21.d;
        return -1L;
        return var12;
    }

    public List u1(j p0, boolean p1, long p2, long p3) {
        Context var1 = this.p();
        StringBuilder var2 = new StringBuilder("_data LIKE '");
        String var3 = p0.v();
        StringBuilder var4 = var2.append(var3);
        StringBuilder var5 = var2.append("/%'");
        String var6 = var2.toString();
        if (var3 <= 0) {
            // jump to target [offset 23]
        }
        StringBuilder var10 = new StringBuilder();
        StringBuilder var11 = var10.append(var6);
        StringBuilder var12 = var10.append(" AND (_size > ");
        StringBuilder var13 = var10.append(p3, r2);
        StringBuilder var14 = var10.append(" OR _size IS NULL)");
        String var15 = var10.toString();
        ContentResolver var16 = var1.getContentResolver();
        Uri var17 = w1.c("external");
        String[] var18 = s.T0();
        Cursor var19 = var16.query(var17, var18, var15, 0, "_data asc");
        if (var19 != null && var19 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        int var24 = var19.getCount();
        if (var24 > 0) {
            // jump to target [offset 6]
        }
        var19.close();
        return 0;
        ArrayList var30 = new ArrayList();
        o0 var31 = p0.s0();
        o var32 = new o();
        boolean var33 = var19.moveToNext();
        if (var33 == null || var33 == 0) {
            // jump to target [offset 129]
        }
        if (var33 <= 0) {
            // jump to target [offset 18]
        }
        long var40 = var19.getLong(2);
        if (r19 == null || r19 == 0) {
            // jump to target [offset 9]
        }
        if (r19 >= 0) {
            // jump to target [offset 5]
        }
        q0 var47 = this.E0(var31, var19, var32);
        if (0 == null || 0 == 0) {
            // jump to target [offset 25]
        }
        boolean var51 = 0.a.equalsIgnoreCase(var47.a);
        if (var51 == null || var51 == 0) {
            // jump to target [offset 17]
        }
        if (var51 <= 0) {
            // jump to target [offset 6]
        }
        boolean var58 = var30.remove(0);
        if (0 == null || 0 == 0) {
            // jump to target [offset 10]
        }
        boolean var62 = h1.I(0, var47.a);
        if (var62 == null || var62 == 0) {
            // jump to target [offset 4]
        }
        if (this.o == null || this.o == 0) {
            // jump to target [offset 11]
        }
        boolean var69 = this.o.contains(var47.a);
        if (var69 == null || var69 == 0) {
            // jump to target [offset 5]
        }
        if (var47.a <= 0) {
            // jump to target [offset 9]
        }
        if (var47.a >= 0) {
            // jump to target [offset 3]
        }
        if (var3 <= 0) {
            // jump to target [offset 9]
        }
        if (var47.a >= 0) {
            // jump to target [offset 3]
        }
        if (p1 != null && p1 != 0) {
            // jump to target [offset 7]
        }
        if (var40.b == null || var40.b == 0) {
            // jump to target [offset 3]
        }
        if (1 != null && 1 != 0) {
            // jump to target [offset 5]
        }
        boolean var94 = var30.add(var40);
        var19.close();
        return var30;
        return 0;
    }

    public boolean v0(j p0) {
        String var1 = p0.K();
        String var2 = h1.R(var1, ".hidden");
        j var3 = this.A(var2);
        boolean var4 = var3.h();
        OutputStream var5 = this.c(var2, 1);
        OutputStreamWriter var6 = new OutputStreamWriter(var5);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 13]
        }
        var6.write("\n");
        String var11 = p0.s();
        var6.write(var11);
        var6.close();
        return 1;
        boolean var15 = var3.isDirectory();
        if (var15 == null || var15 == 0) {
            // jump to target [offset 27]
        }
        b var19 = c.h();
        b var20 = var19.f();
        b var21 = var20.d(".hidden foder exists");
        String var22 = var3.v();
        b var23 = var21.g(var22);
        var23.h();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 5]
        }
        var6.close();
        return 0;
        if (var6 == null || var6 == 0) {
            // jump to target [offset 5]
        }
        var6.close();
        throw 0;
    }

    public void y1(List p0, o0 p1) {
        Iterator var1 = s.t.iterator();
        boolean var2 = var1.hasNext();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 30]
        }
        Object var6 = var1.next();
        File var7 = new File("/", var6);
        boolean var8 = var7.exists();
        if (var8 == null || var8 == 0) {
            // jump to target [offset -23]
        }
        t var12 = new t(this, var7, p1);
        boolean var13 = p0.add(var12);
        return;
    }

    public s1 z() {
        i var1 = this.u();
        int var2 = var1.ordinal();
        StringBuilder var3 = new StringBuilder("not reachable storage space : ");
        i var4 = this.u();
        String var5 = var4.A();
        StringBuilder var6 = var3.append(var5);
        String var7 = var3.toString();
        b.g(var7);
        StringBuilder var9 = new StringBuilder("INVALID GETSTORAGESPACE CALL FOR LOCATOIN : ");
        i var10 = this.u();
        StringBuilder var11 = var9.append(var10);
        String var12 = var9.toString();
        s.r.severe(var12);
        j var14 = new j();
        throw var14;
        s1 var16 = this.c1();
        return var16;
        s1 var18 = this.b1();
        return var18;
    }
}
