// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.file.b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import androidx.fragment.app.Fragment;
import ax.c7.h;
import ax.c7.i;
import ax.l6.i;
import ax.q7.c;
import ax.q7.o;
import ax.x0.b;
import ax.x6.a;
import ax.x6.a0;
import ax.x6.k0;
import ax.x6.o0;
import ax.xr.i1;
import ax.xr.j1;
import ax.xr.w0;
import ax.xr.y0;
import java.io.Closeable;
import java.io.File;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import java.util.logging.Logger;

public class b extends i {

    private static HashMap A;
    private static HashMap B;
    private static final Logger y;
    private static final Set z;
    private String h;
    private t i;
    private Uri j;
    private int k;
    private ParcelFileDescriptor l;
    private Closeable m;
    private j1 n;
    private boolean o;
    private b$g p;
    private a q;
    private boolean r;
    private int s;
    private boolean t;
    private String u;
    private File v;
    private File w;
    private Object x;

    static {
        Logger var1 = Logger.getLogger("FileManager.ArchiveFileHelper");
        b.y = var1;
        List var3 = Arrays.asList(var1);
        HashSet var4 = new HashSet(var3);
        Set var5 = DesugarCollections.unmodifiableSet(var4);
        b.z = var5;
        HashMap var7 = new HashMap();
        b.A = var7;
        HashMap var9 = new HashMap();
        b.B = var9;
        return;
    }

    public b() {
        super();
        Object var2 = new Object();
        this.x = var2;
        this.r = 0;
        return;
    }

    public static int A0(b p0) {
        return p0.k;
    }

    public static void A1(w0 p0, long p1) {
        FileTime var1 = FileTime.fromMillis(p1, r2);
        ZipEntry var2 = p0.setLastModifiedTime(var1);
        return;
    }

    public static ParcelFileDescriptor B0(b p0) {
        return p0.l;
    }

    public static boolean B1(j p0, long p1) {
        if (r2 != null && r2 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        String var5 = 0.r();
        boolean var6 = b.z.contains(var5);
        return var6;
    }

    public static ParcelFileDescriptor C0(b p0, ParcelFileDescriptor p1) {
        p0.l = p1;
        return p1;
    }

    private static void C1(InputStream p0, long p1) {
        if (r2 <= 0) {
            // jump to target [offset 23]
        }
        long var4 = p0.skip(p1, r7);
        if (r4 <= 0) {
            // jump to target [offset 4]
        }
        int var8 = p0.read();
        if (var8 >= 0) {
            // jump to target [offset 3]
        }
        return;
    }

    public static t D0(b p0) {
        return p0.i;
    }

    public static b$e D1(j1 p0, String p1) {
        ArrayList var1 = new ArrayList();
        Enumeration var2 = p0.r();
        boolean var3 = var2.hasMoreElements();
        if (var3 == null || var3 == 0) {
            // jump to target [offset 36]
        }
        int var7 = var1.size();
        if (var7 >= 10) {
            // jump to target [offset 28]
        }
        Object var11 = var2.nextElement();
        w var12 = var11.p();
        boolean var13 = var12.i();
        if (var13 == null || var13 == 0) {
            // jump to target [offset -28]
        }
        boolean var17 = var11.isDirectory();
        if (var17 != null && var17 != 0) {
            // jump to target [offset -34]
        }
        boolean var21 = var1.add(var11);
        boolean var22 = var1.isEmpty();
        if (var22 == null || var22 == 0) {
            // jump to target [offset 5]
        }
        return b$e.X;
        int var27 = var1.size();
        if (0 >= var27) {
            // jump to target [offset 19]
        }
        Object var31 = var1.get(0);
        b$e var32 = b.I0(b$e.X, var31, p1, 0);
        if (var32 == b$e.q) {
            // jump to target [offset -16]
        }
        return var32;
        int var37 = var1.size();
        if (var37 < 3) {
            // jump to target [offset 5]
        }
        return b$e.q;
        int var42 = var1.size();
        if (0 >= var42) {
            // jump to target [offset 43]
        }
        Object var46 = var1.get(0);
        boolean var47 = b.i1(var46);
        if (var47 != null && var47 != 0) {
            // jump to target [offset -14]
        }
        long var51 = var46.getSize();
        if (r9 != null && r9 != 0) {
            // jump to target [offset 3]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 14]
        }
        long var58 = b.e1(var46);
        long var59 = b.e1(0);
        if (r9 >= 0) {
            // jump to target [offset -39]
        }
        if (var46 == null || var46 == 0) {
            // jump to target [offset 27]
        }
        long var66 = var46.getCompressedSize();
        if (0 > 0) {
            // jump to target [offset 16]
        }
        long var70 = b.e1(var46);
        if (0 > 0) {
            // jump to target [offset 8]
        }
        b$e var74 = b.I0(b$e.q, var46, p1, 1);
        return var74;
        return b$e.q;
    }

    public static File E0(b p0, File p1) {
        p0.v = p1;
        return p1;
    }

    public static File F0(b p0) {
        File var1 = p0.X0();
        return var1;
    }

    private void G0(a p0, w0 p1, w0 p2) {
        long var1 = p0.i();
        boolean var2 = b.B1(p0, var1, r1);
        if (var2 != null && var2 != 0) {
            // jump to target [offset 3]
        }
        if ((p1 instanceof b$d) == null || (p1 instanceof b$d) == 0) {
            // jump to target [offset 24]
        }
        File var9 = this.Q0(p0);
        boolean var10 = var9.exists();
        if (var10 == null || var10 == 0) {
            // jump to target [offset 24]
        }
        boolean var14 = var9.isDirectory();
        if (var14 == null || var14 == 0) {
            // jump to target [offset 3]
        }
        long var18 = e0.c(var9);
        long var19 = var14.getCrc();
        if (r4 >= 0) {
            // jump to target [offset 3]
        }
        return;
        p2.setMethod(0);
        p2.setSize(var1, r1);
        p2.setCompressedSize(var1, r1);
        p2.setCrc(var19, var14);
        return;
    }

    private void G1(a p0, y0 p1, Integer[] p2, i p3) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 289]
        }
        w0 var4 = p0.c0();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 277]
        }
        String var8 = p0.n();
        b$d var9 = new b$d(var8, var4);
        long var10 = p0.j();
        if (r8 < 0) {
            // jump to target [offset 22]
        }
        long var14 = p0.j();
        b.A1(var9, var14, r5);
        boolean var16 = p0.isDirectory();
        if (var16 != null && var16 != 0) {
            // jump to target [offset 5]
        }
        this.G0(p0, var4, var9);
        p1.F0(var9);
        boolean var22 = p0.isDirectory();
        if (var22 != null && var22 != 0) {
            // jump to target [offset 94]
        }
        if ((var4 instanceof b$d) == null || (var4 instanceof b$d) == 0) {
            // jump to target [offset 46]
        }
        File var29 = this.Q0(p0);
        boolean var30 = var29.exists();
        if (var30 == null || var30 == 0) {
            // jump to target [offset 23]
        }
        FileInputStream var34 = new FileInputStream(var29);
        b.e("Edit copy does not exist");
        t var36 = new t("Archive entry input edit copy does not exist");
        throw var36;
        InputStream var38 = this.h1(var4);
        if (var38 == null || var38 == 0) {
            // jump to target [offset 32]
        }
        long var42 = j0.b(var38, p1);
        if (p3 == null || p3 == 0) {
            // jump to target [offset 35]
        }
        int var46 = "Archive entry input edit copy does not exist"[1].intValue();
        Integer var47 = Integer.valueOf(var46);
        "Archive entry input edit copy does not exist"[1] = var47;
        int var49 = "Archive entry input edit copy does not exist"[1].intValue();
        p3.a(var46, var47, 0L, r7);
        t var51 = new t("Archive entry input stream is null");
        throw var51;
        p1.n();
        if (var38 == null || var38 == 0) {
            // jump to target [offset 7]
        }
        var38.close();
        boolean var58 = var51.isDirectory();
        if (var58 == null || var58 == 0) {
            // jump to target [offset 28]
        }
        List var62 = var51.Z();
        Iterator var63 = var62.iterator();
        boolean var64 = var63.hasNext();
        if (var64 == null || var64 == 0) {
            // jump to target [offset 14]
        }
        Object var68 = var63.next();
        this.G1(var68, p1, "Archive entry input stream is null", p3);
        return;
        f0 var71 = new f0(var63);
        throw var71;
        b var73 = c.h();
        b var74 = var73.d("AFWE:");
        StringBuilder var75 = new StringBuilder();
        long var76 = var68.getSize();
        StringBuilder var77 = var75.append(var76, var46);
        StringBuilder var78 = var75.append(":");
        String var79 = var68.getName();
        StringBuilder var80 = var75.append(var79);
        String var81 = var75.toString();
        b var82 = var74.g(var81);
        var82.h();
        j var84 = new j(var63);
        throw var84;
        var63.printStackTrace();
        j var87 = d.a("write entry error", var63);
        throw var87;
        if (var38 == null || var38 == 0) {
            // jump to target [offset 7]
        }
        var38.close();
        if (var49 == null || var49 == 0) {
            // jump to target [offset 5]
        }
        p1.n();
        throw var87;
        a.m("zipEntry == null");
        return;
        a.m("fileinfo == null");
        return;
    }

    private static b$e I0(j1 p0, w0 p1, String p2, boolean p3) {
        InputStream var1 = b.W0(p0, p1, p2);
        if (p3 == null || p3 == 0) {
            // jump to target [offset 28]
        }
        if (p3 > 0) {
            // jump to target [offset 15]
        }
        int var8 = var1.read(new byte[8192]);
        if (var8 < 0) {
            // jump to target [offset 9]
        }
        j0.a(var1);
        return b$e.q;
        j0.a(var1);
        return b$e.Y;
        a$a var16 = b$e.Y.a();
        if (var16 != a$a.q) {
            // jump to target [offset 8]
        }
        j0.a(var1);
        return b$e.X;
        j0.a(var1);
        return b$e.Y;
        j0.a(var1);
        throw b$e.Y;
    }

    private static void J0(File p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        boolean var4 = p0.exists();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 24]
        }
        boolean var8 = p0.isDirectory();
        if (var8 == null || var8 == 0) {
            // jump to target [offset 15]
        }
        String[] var12 = p0.list();
        if (var12 == null || var12 == 0) {
            // jump to target [offset 12]
        }
        if (var12 != null && var12 != 0) {
            // jump to target [offset 9]
        }
        boolean var19 = b.N0(p0);
        return;
        boolean var21 = p0.delete();
        return;
    }

    private void K0(i1 p0) {
        w0 var1 = this.M0("/");
        a var2 = new a(this, var1, 0);
        this.q = var2;
        Enumeration var4 = p0.r();
        boolean var5 = var4.hasMoreElements();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 231]
        }
        Object var9 = var4.nextElement();
        boolean var10 = var9.isDirectory();
        if (var10 == null || var10 == 0) {
            // jump to target [offset 213]
        }
        String var14 = var9.getName();
        String[] var15 = var14.split(File.separator);
        StringBuilder var16 = new StringBuilder();
        if (0 >= r14) {
            // jump to target [offset 98]
        }
        boolean var20 = TextUtils.isEmpty(var15[0]);
        if (var20 == null || var20 == 0) {
            // jump to target [offset 48]
        }
        b var24 = c.q("ARCHIVE INVALID SEGMENT 1");
        StringBuilder var25 = new StringBuilder("Entry:");
        String var26 = var9.getName();
        StringBuilder var27 = var25.append(var26);
        StringBuilder var28 = var25.append(",Length:");
        String var29 = var9.getName();
        int var30 = var29.length();
        StringBuilder var31 = var25.append(var30);
        String var32 = var25.toString();
        b var33 = var24.g(var32);
        var33.h();
        StringBuilder var35 = var16.append(var15[0]);
        StringBuilder var36 = var16.append(File.separator);
        a var37 = this.q.Y(var15[0]);
        if (var37 != null && var37 != 0) {
            // jump to target [offset 18]
        }
        String var41 = var16.toString();
        w0 var42 = this.M0(var41);
        a var43 = new a(this, var42, this.q);
        this.q.V(var43);
        boolean var45 = var14.endsWith("//");
        if (var45 != null && var45 != 0) {
            // jump to target [offset 88]
        }
        boolean var49 = var14.endsWith("///");
        if (var49 != null && var49 != 0) {
            // jump to target [offset 80]
        }
        a var53 = new a(this, var9, var43);
        String var54 = var53.b0();
        boolean var55 = TextUtils.isEmpty(var54);
        if (var55 != null && var55 != 0) {
            // jump to target [offset 44]
        }
        String var59 = var53.b0();
        a var60 = var43.Y(var59);
        if (var60 == null || var60 == 0) {
            // jump to target [offset 29]
        }
        boolean var64 = var60.isDirectory();
        if (var64 == null || var64 == 0) {
            // jump to target [offset 23]
        }
        List var68 = var60.Z();
        String var69 = var53.b0();
        a var70 = new a(this, var43, var9, var68, var69);
        var70.h0();
        var43.V(var70);
        boolean var73 = "/".equals(var14);
        if (var73 != null && var73 != 0) {
            // jump to target [offset 17]
        }
        String var77 = var43.concat(var14);
        Exception var78 = new Exception(var77);
        d.d(var9, var78);
        Enumeration var80 = p0.r();
        boolean var81 = var80.hasMoreElements();
        if (var81 == null || var81 == 0) {
            // jump to target [offset 224]
        }
        Object var85 = var80.nextElement();
        boolean var86 = var85.isDirectory();
        if (var86 != null && var86 != 0) {
            // jump to target [offset 202]
        }
        String var90 = var85.getName();
        String[] var91 = var90.split(File.separator);
        StringBuilder var92 = new StringBuilder();
        if (0 >= var42) {
            // jump to target [offset 143]
        }
        boolean var96 = TextUtils.isEmpty(var91[0]);
        if (var96 == null || var96 == 0) {
            // jump to target [offset 35]
        }
        b var100 = c.q("ARCHIVE INVALID SEGMENT 2");
        StringBuilder var101 = l.m("Entry:", var90, var69);
        int var102 = var90.length();
        StringBuilder var103 = var101.append(var102);
        String var104 = var101.toString();
        b var105 = var100.g(var104);
        var105.h();
        StringBuilder var107 = var92.append(var91[0]);
        StringBuilder var108 = var92.append(File.separator);
        a var109 = this.q.Y(var91[0]);
        if (var109 != null && var109 != 0) {
            // jump to target [offset 71]
        }
        String var113 = var92.toString();
        boolean var114 = var113.endsWith(var70);
        if (var114 == null || var114 == 0) {
            // jump to target [offset 43]
        }
        b var118 = c.q("ARCHIVE ENTRY ERROR");
        StringBuilder var119 = l.m("Entry:", var90, ",");
        int var120 = var90.length();
        // ... (49 additional opcodes)
    }

    private int L0(a p0) {
        boolean var1 = p0.isDirectory();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 4]
        }
        return 1;
        Stack var6 = new Stack();
        Object var7 = var6.push(1);
        boolean var8 = var6.isEmpty();
        if (var8 != null && var8 != 0) {
            // jump to target [offset 62]
        }
        Object var12 = var6.pop();
        boolean var13 = var12.isDirectory();
        if (var13 == null || var13 == 0) {
            // jump to target [offset -16]
        }
        List var17 = var12.Z();
        Iterator var18 = var17.iterator();
        boolean var19 = var18.hasNext();
        if (var19 == null || var19 == 0) {
            // jump to target [offset -30]
        }
        Object var23 = var18.next();
        if (var23 != null && var23 != 0) {
            // jump to target [offset 15]
        }
        Exception var27 = new Exception("archive child null");
        d.d("null archive child", var27);
        boolean var29 = var27.isDirectory();
        if (var29 == null || var29 == 0) {
            // jump to target [offset 6]
        }
        Object var33 = var6.push(var27);
        return 0;
    }

    private w0 M0(String p0) {
        b$d var1 = new b$d(p0);
        return var1;
    }

    public static boolean N0(File p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 47]
        }
        boolean var4 = p0.exists();
        if (var4 != null && var4 != 0) {
            // jump to target [offset 3]
        }
        boolean var8 = p0.isDirectory();
        if (var8 == null || var8 == 0) {
            // jump to target [offset 29]
        }
        String[] var12 = p0.list();
        if (var12 == null || var12 == 0) {
            // jump to target [offset 23]
        }
        if (0 >= r3) {
            // jump to target [offset 19]
        }
        File var19 = new File(p0, var12[0]);
        boolean var20 = b.N0(var19);
        if (var20 != null && var20 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var25 = p0.delete();
        return var25;
        return 0;
    }

    private void O0(a p0) {
        File var1 = this.Q0(p0);
        boolean var2 = var1.exists();
        if (var2 != null && var2 != 0) {
            // jump to target [offset 3]
        }
        return;
        boolean var7 = var1.isDirectory();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 6]
        }
        boolean var11 = b.N0(var1);
        return;
        boolean var13 = var1.delete();
        return;
    }

    private static File R0(k p0, String p1, String p2, String p3) {
        String var1 = l.l(p2, p3);
        File var2 = new File(p1, var1);
        String var3 = var2.getAbsolutePath();
        j var4 = p0.A(var3);
        boolean var5 = var4.h();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 44]
        }
        if (1 > 100) {
            // jump to target [offset 33]
        }
        StringBuilder var12 = new StringBuilder();
        StringBuilder var13 = var12.append(p2);
        StringBuilder var14 = var12.append(".");
        StringBuilder var15 = var12.append(1);
        StringBuilder var16 = var12.append(p3);
        String var17 = var12.toString();
        File var18 = new File(p1, var17);
        a.m("Could not find an unused archive temp name");
        return 0;
        return var18;
    }

    public static int S0(Uri p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 71]
        }
        String var4 = p0.toString();
        Object var5 = b.B.get(var4);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 10]
        }
        int var9 = var5.intValue();
        return var9;
        int var11 = var9.hashCode();
        int var12 = Math.abs(var11);
        Integer var13 = Integer.valueOf(var12);
        boolean var14 = b.A.containsKey(var13);
        if (var14 == null || var14 == 0) {
            // jump to target [offset 13]
        }
        int var18 = var13.intValue();
        Integer var19 = Integer.valueOf(var18);
        Object var20 = b.B.put(var9, var19);
        Object var21 = b.A.put(var19, var9);
        int var22 = var19.intValue();
        return var22;
        b.f();
        return 0;
        throw 0;
    }

    public static Uri V0(o0 p0) {
        int var1 = p0.b();
        Integer var2 = Integer.valueOf(var1);
        Object var3 = b.A.get(var2);
        if (var3 == null || var3 == 0) {
            // jump to target [offset 11]
        }
        Uri var7 = Uri.parse(var3);
        return var7;
        throw var7;
        return 0;
    }

    public static InputStream W0(j1 p0, w0 p1, String p2) {
        w var1 = p1.p();
        boolean var2 = var1.i();
        if (var2 != null && var2 != 0) {
            // jump to target [offset 7]
        }
        InputStream var6 = p0.x(p1);
        return var6;
        InputStream var8 = var6.W0(p1);
        char[] var9 = p2.toCharArray();
        h var10 = new h(var8, var9);
        j var11 = new j();
        long var12 = p1.getCrc();
        var11.x(var12, r2);
        boolean var14 = p1.isDirectory();
        var11.z(var14);
        long var16 = p1.getCompressedSize();
        var11.v(var16, r2);
        long var18 = p1.getSize();
        var11.J(var18, var14);
        k var20 = var10.r(var11, 0);
        if (var20 == null || var20 == 0) {
            // jump to target [offset 3]
        }
        return var10;
        f0 var25 = new f0("Could not locate local file header for encrypted entry");
        throw var25;
    }

    private File X0() {
        if (this.h != null && this.h != 0) {
            // jump to target [offset 4]
        }
        return 0;
        StringBuilder var5 = new StringBuilder();
        String var6 = this.h.replace(".", "_");
        StringBuilder var7 = var5.append(var6);
        long var8 = System.currentTimeMillis();
        StringBuilder var9 = var5.append(var8, ".");
        String var10 = var5.toString();
        Context var11 = this.p();
        File var12 = a.n(var11, "archive-edit");
        File var13 = new File(var12, var10);
        return var13;
    }

    private File Y0(j p0, boolean p1) {
        if (p1 == null || p1 == 0) {
            // jump to target [offset 11]
        }
        boolean var4 = this.v.exists();
        if (var4 != null && var4 != 0) {
            // jump to target [offset 5]
        }
        boolean var8 = this.v.mkdirs();
        String var9 = p0.v();
        String var10 = b.r1(var9);
        File var11 = new File(this.v, var10);
        File var12 = var11.getParentFile();
        if (p1 == null || p1 == 0) {
            // jump to target [offset 13]
        }
        if (var12 == null || var12 == 0) {
            // jump to target [offset 11]
        }
        boolean var19 = var12.exists();
        if (var19 != null && var19 != 0) {
            // jump to target [offset 5]
        }
        boolean var23 = var12.mkdirs();
        return var11;
    }

    private static File a1(Context p0, i p1, int p2) {
        File var1 = a.i(p0, p1, p2);
        return var1;
    }

    private a d1(String p0) {
        String[] var1 = p0.split(File.separator);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 32]
        }
        if (0 >= r3) {
            // jump to target [offset 23]
        }
        if (var1[0] == null || var1[0] == 0) {
            // jump to target [offset 16]
        }
        int var11 = var1[0].length();
        if (var11 != null && var11 != 0) {
            // jump to target [offset 3]
        }
        a var15 = this.q.Y(var1[0]);
        if (var15 != null && var15 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        return var15;
        return 0;
    }

    private static long e1(w0 p0) {
        long var1 = p0.getSize();
        if (p0 < 0) {
            // jump to target [offset 3]
        }
        return var1;
        return 9223372036854775807L;
    }

    private InputStream g1(a p0) {
        Bitmap var1 = this.W(p0, 0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 6]
        }
        Bitmap var5 = a.b();
        ByteArrayOutputStream var6 = new ByteArrayOutputStream(32768);
        boolean var7 = var5.compress(Bitmap$CompressFormat.PNG, 0, var6);
        byte[] var8 = var6.toByteArray();
        ByteArrayInputStream var9 = new ByteArrayInputStream(var8);
        return var9;
    }

    private InputStream h1(w0 p0) {
        if (this.t == null || this.t == 0) {
            // jump to target [offset 19]
        }
        boolean var4 = TextUtils.isEmpty(this.u);
        if (var4 != null && var4 != 0) {
            // jump to target [offset 11]
        }
        InputStream var8 = b.W0(this.n, p0, this.u);
        return var8;
        InputStream var10 = this.n.x(var8);
        return var10;
    }

    private static boolean i1(w0 p0) {
        int var1 = p0.getMethod();
        int var2 = m1.D0.f();
        if (var1 != var2) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public static boolean l1(i1 p0, c p1) {
        Enumeration var1 = p0.r();
        boolean var2 = var1.hasMoreElements();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 33]
        }
        if (p1 == null || p1 == 0) {
            // jump to target [offset 13]
        }
        boolean var9 = p1.isCancelled();
        if (var9 != null && var9 != 0) {
            // jump to target [offset 3]
        }
        b.j();
        return 0;
        Object var15 = var1.nextElement();
        w var16 = var15.p();
        boolean var17 = var16.i();
        if (var17 == null || var17 == 0) {
            // jump to target [offset -34]
        }
        return 1;
        return 0;
    }

    public static void n0(File p0) {
        b.J0(p0);
        return;
    }

    public static boolean n1(File p0) {
        String var1 = p0.getName();
        int var2 = var1.length();
        int var3 = var1.length();
        if (r2 < 0) {
            // jump to target [offset 43]
        }
        boolean var7 = var1.regionMatches(1, r2, ".7z.001", 0, 7);
        if (var7 != null && var7 != 0) {
            // jump to target [offset 3]
        }
        File var11 = p0.getParentFile();
        String var12 = var1.substring(0, r6);
        String var13 = var12.concat(".002");
        if (var11 == null || var11 == 0) {
            // jump to target [offset 15]
        }
        File var17 = new File(var11, var13);
        boolean var18 = var17.isFile();
        if (var18 == null || var18 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public static Object o0(b p0) {
        return p0.x;
    }

    public static boolean o1(File p0) {
        String var1 = p0.getName();
        int var2 = var1.length();
        int var3 = var1.length();
        if (r2 < 0) {
            // jump to target [offset 44]
        }
        boolean var7 = var1.regionMatches(1, r2, ".zip.001", 0, 8);
        if (var7 != null && var7 != 0) {
            // jump to target [offset 3]
        }
        File var11 = p0.getParentFile();
        String var12 = var1.substring(0, r6);
        String var13 = var12.concat(".002");
        if (var11 == null || var11 == 0) {
            // jump to target [offset 15]
        }
        File var17 = new File(var11, var13);
        boolean var18 = var17.isFile();
        if (var18 == null || var18 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public static boolean p0(b p0, boolean p1) {
        p0.t = p1;
        return p1;
    }

    public static void q0(b p0, i1 p1) {
        p0.K0(p1);
        return;
    }

    public static boolean q1(File p0) {
        String var1 = p0.getName();
        int var2 = var1.length();
        if (r2 < 0) {
            // jump to target [offset 43]
        }
        boolean var6 = var1.regionMatches(1, r2, ".zip", 0, 4);
        if (var6 != null && var6 != 0) {
            // jump to target [offset 3]
        }
        File var10 = p0.getParentFile();
        String var11 = var1.substring(0, r2);
        String var12 = var11.concat(".z01");
        if (var10 == null || var10 == 0) {
            // jump to target [offset 15]
        }
        File var16 = new File(var10, var12);
        boolean var17 = var16.isFile();
        if (var17 == null || var17 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public static File r0(b p0) {
        return p0.w;
    }

    public static String r1(String p0) {
        StringBuilder var1 = new StringBuilder();
        String[] var2 = p0.split(File.separator);
        if (0 >= File.separator) {
            // jump to target [offset 58]
        }
        boolean var6 = var2[0].isEmpty();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 3]
        }
        boolean var10 = ".".equals(var2[0]);
        if (var10 == null || var10 == 0) {
            // jump to target [offset 5]
        }
        boolean var14 = "..".equals("%2E");
        if (var14 == null || var14 == 0) {
            // jump to target [offset 5]
        }
        String var18 = "%2E%2E".replace("%", "%25");
        int var19 = var1.length();
        if (var19 <= 0) {
            // jump to target [offset 7]
        }
        StringBuilder var23 = var1.append(File.separatorChar);
        StringBuilder var24 = var1.append(var18);
        String var25 = var1.toString();
        return var25;
    }

    public static File s0(b p0, File p1) {
        p0.w = p1;
        return p1;
    }

    public static String s1(String p0, boolean p1) {
        boolean var1 = p0.startsWith(File.separator);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 7]
        }
        String var5 = p0.substring(1);
        StringBuilder var6 = new StringBuilder(var5);
        if (p1 == null || p1 == 0) {
            // jump to target [offset 3]
        }
        StringBuilder var10 = var6.append("");
        String var11 = var6.toString();
        return var11;
    }

    public static File t0(Context p0, i p1, int p2) {
        File var1 = b.a1(p0, p1, p2);
        return var1;
    }

    private boolean t1(File p0, File p1) {
        boolean var1 = p0.exists();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var6 = p1.exists();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 15]
        }
        boolean var10 = b.N0(p1);
        if (var10 == null || var10 == 0) {
            // jump to target [offset 3]
        }
        a.m("Could not delete stale edit copy");
        return 0;
        boolean var16 = "Could not delete stale edit copy".renameTo(p1);
        if (var16 == null || var16 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        a.m("Could not move archive edit copy");
        return 0;
    }

    public static boolean u0(b p0, boolean p1) {
        p0.o = p1;
        return p1;
    }

    private void u1(a p0) {
        File var1 = this.Q0(p0);
        boolean var2 = var1.exists();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 5]
        }
        p0.f0(var1);
        boolean var7 = p0.isDirectory();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 28]
        }
        List var11 = p0.Z();
        if (var11 == null || var11 == 0) {
            // jump to target [offset 22]
        }
        Iterator var15 = var11.iterator();
        boolean var16 = var15.hasNext();
        if (var16 == null || var16 == 0) {
            // jump to target [offset 12]
        }
        Object var20 = var15.next();
        this.u1(var20);
        return;
    }

    public static Closeable v0(b p0) {
        return p0.m;
    }

    private boolean v1(k p0, j p1, j p2, File p3) {
        String var1 = p3.getAbsolutePath();
        j var2 = p0.A(var1);
        p0.m0(p1, var2, 0, 0);
        String var4 = p2.v();
        j var5 = p0.A(var4);
        String var6 = p1.v();
        j var7 = p0.A(var6);
        p0.m0(var5, var7, 0, 0);
        String var9 = p3.getAbsolutePath();
        j var10 = p0.A(var9);
        boolean var11 = var10.h();
        if (var11 == null || var11 == 0) {
            // jump to target [offset 5]
        }
        p0.Q(var10);
        this.r = 0;
        return 1;
        this.w1(1, p1, p3);
        return 0;
    }

    public static Closeable w0(b p0, Closeable p1) {
        p0.m = p1;
        return p1;
    }

    private void w1(k p0, j p1, File p2) {
        String var1 = p2.getAbsolutePath();
        j var2 = p0.A(var1);
        boolean var3 = var2.h();
        if (var3 != null && var3 != 0) {
            // jump to target [offset 3]
        }
        String var7 = p1.v();
        j var8 = p0.A(var7);
        boolean var9 = var8.h();
        if (var9 == null || var9 == 0) {
            // jump to target [offset 3]
        }
        return;
        String var14 = p1.v();
        j var15 = p0.A(var14);
        p0.m0(var2, var15, 0, 0);
        return;
        g.m(p0);
        return;
    }

    public static j1 x0(b p0) {
        return p0.n;
    }

    public static j1 y0(b p0, j1 p1) {
        p0.n = p1;
        return p1;
    }

    public static b$g z0(b p0, b$g p1) {
        p0.p = p1;
        return p1;
    }

    public j A(String p0) {
        if (this.q == null || this.q == 0) {
            // jump to target [offset 64]
        }
        String[] var4 = p0.split(File.separator);
        if (0 >= r3) {
            // jump to target [offset 51]
        }
        if (var4[0] == null || var4[0] == 0) {
            // jump to target [offset 44]
        }
        boolean var11 = "".equals(var4[0]);
        if (var11 == null || var11 == 0) {
            // jump to target [offset 3]
        }
        if (this.q != null && this.q != 0) {
            // jump to target [offset 19]
        }
        b var18 = c.h();
        b var19 = var18.d("ARFI");
        b var20 = var19.j();
        var20.h();
        a var22 = this.q.Y(var4[0]);
        if (var22 != null && var22 != 0) {
            // jump to target [offset 8]
        }
        a var26 = new a(this, p0);
        return var26;
        return var22;
        a.m("no root");
        return 0;
    }

    public InputStream B(String p0, String p1, String p2) {
        j var1 = this.A(p1);
        c0 var2 = var1.x();
        if (c0.n0 != var2) {
            // jump to target [offset 27]
        }
        InputStream var6 = this.H(var1, 0L, r1);
        BufferedInputStream var7 = new BufferedInputStream(var6, 32768);
        long var8 = var1.i();
        a var9 = new a(var7, var1);
        return var9;
        if (c0.Z != var7) {
            // jump to target [offset 13]
        }
        boolean var14 = t.e1();
        if (var14 == null || var14 == 0) {
            // jump to target [offset 6]
        }
        InputStream var18 = this.g1(var1);
        return var18;
        b.f();
        return var18;
    }

    public boolean C(j p0) {
        return 1;
    }

    public List D(j p0, i$f p1) {
        boolean var1 = p0.h();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 21]
        }
        boolean var5 = p0.isDirectory();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 9]
        }
        List var9 = p0.a0();
        return var9;
        a.m("file is not directory");
        return 0;
        e.n();
        return 0;
    }

    public int E(String p0, String p1) {
        return -1;
    }

    public void E1(String p0, b p1) {
        b$f var1 = new b$f(this, p0, p1);
        o var2 = var1.i(new String[0]);
        return;
    }

    public String F(j p0) {
        c0 var1 = p0.x();
        if (c0.n0 == var1) {
            // jump to target [offset 8]
        }
        if (c0.Z == var1) {
            // jump to target [offset 4]
        }
        return 0;
        String var9 = e0.d0(0);
        return var9;
    }

    public boolean F1(i p0) {
        if (this.r != null && this.r != 0) {
            // jump to target [offset 3]
        }
        return 1;
        if (this.s == 3) {
            // jump to target [offset 5]
        }
        if (this.s != 2) {
            // jump to target [offset 6]
        }
        if (this.i != null && this.i != 0) {
            // jump to target [offset 8]
        }
        b.g("not reachable");
        return 0;
        boolean var16 = this.H0();
        if (var16 == null || var16 == 0) {
            // jump to target [offset 244]
        }
        String var20 = this.i.v();
        String var21 = h1.s(var20);
        String var22 = h1.h(var20);
        File var23 = this.i.w0();
        k var24 = z.f(var23);
        i var25 = var24.u();
        j var26 = var24.A(var20);
        File var27 = b.R0(var24, var21, var22, ".tmp.zip");
        String var28 = var27.getAbsolutePath();
        j var29 = var24.A(var28);
        String var30 = var27.getAbsolutePath();
        OutputStream var31 = var25.c(var30, 0);
        y0 var32 = new y0(var31);
        Charset var33 = Charset.defaultCharset();
        String var34 = var33.name();
        var32.U0(var34);
        List var36 = this.q.Z();
        if (var36 == null || var36 == 0) {
            // jump to target [offset 77]
        }
        int var40 = this.L0(this.q);
        if ("not reachable" == null || "not reachable" == 0) {
            // jump to target [offset 26]
        }
        "not reachable".a(0L, 1, 0, var26);
        Integer var45 = Integer.valueOf(0);
        Integer var46 = Integer.valueOf(var40);
        new Integer[2][0] = var45;
        new Integer[2][1] = var46;
        Iterator var49 = var36.iterator();
        boolean var50 = var49.hasNext();
        if (var50 == null || var50 == 0) {
            // jump to target [offset 18]
        }
        Object var54 = var49.next();
        this.G1(var54, var32, new Integer[2], "not reachable");
        var32.O();
        var32.close();
        File var58 = b.R0(var24, var21, var22, ".tmp.zip.bak");
        boolean var59 = this.v1(var24, var26, var29, var58);
        j0.a(0);
        boolean var61 = var27.exists();
        if (var61 == null || var61 == 0) {
            // jump to target [offset 5]
        }
        boolean var65 = var27.delete();
        return var59;
        j var67 = d.a("update archive error", var59);
        throw var67;
        j0.a(0);
        if (0 == null || 0 == 0) {
            // jump to target [offset 11]
        }
        boolean var73 = 0.exists();
        if (var73 == null || var73 == 0) {
            // jump to target [offset 5]
        }
        boolean var77 = 0.delete();
        throw var67;
        a.m("zip file is not writeable");
        return 0;
        StringBuilder var81 = new StringBuilder("not reachable : ");
        StringBuilder var82 = var81.append(this.s);
        StringBuilder var83 = var81.append(",");
        boolean var84 = this.j1();
        StringBuilder var85 = var81.append(var84);
        String var86 = var81.toString();
        b.g(var86);
        return 0;
    }

    public void G(j p0) {
        boolean var1 = this.H0();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 83]
        }
        boolean var5 = h1.F(p0);
        if (var5 != null && var5 != 0) {
            // jump to target [offset 71]
        }
        String var9 = p0.n();
        String[] var10 = var9.split(File.separator);
        if (var10 == null || var10 == 0) {
            // jump to target [offset 51]
        }
        if (0 >= r1) {
            // jump to target [offset 31]
        }
        int var17 = var10[0].length();
        if (var17 != null && var17 != 0) {
            // jump to target [offset 3]
        }
        if (this.q == null || this.q == 0) {
            // jump to target [offset 12]
        }
        a var24 = this.q.Y(var10[0]);
        t var25 = new t("Can not found fileinfo");
        throw var25;
        if ("Can not found fileinfo" == null || "Can not found fileinfo" == 0) {
            // jump to target [offset 12]
        }
        this.q.d0("Can not found fileinfo");
        this.O0("Can not found fileinfo");
        this.r = 1;
        return;
        t var34 = new t("Could not delete...");
        throw var34;
        a.m("Could not delete root");
        return;
        a.m("zip file is not writeable");
        return;
    }

    public InputStream H(j p0, long p1) {
        w0 var1 = p0.c0();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 59]
        }
        File var5 = this.Q0(p0);
        boolean var6 = var5.exists();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 20]
        }
        FileInputStream var10 = new FileInputStream(var5);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 10]
        }
        b.C1(var10, p1, r8);
        return var10;
        return var10;
        InputStream var17 = this.h1(var1);
        if (var17 == null || var17 == 0) {
            // jump to target [offset 15]
        }
        b$a var21 = new b$a(this, var17);
        if (var17 == null || var17 == 0) {
            // jump to target [offset 5]
        }
        b.C1(var21, p1, r8);
        return var21;
        IOException var27 = new IOException("ZipFile getInputStream == null");
        throw var27;
        t var29 = new t("Zip entry is null");
        throw var29;
        f0 var31 = new f0(var29);
        throw var31;
        b var33 = c.h();
        b var34 = var33.d("AFGIS");
        StringBuilder var35 = new StringBuilder();
        long var36 = 0.getSize();
        StringBuilder var37 = var35.append(var36, 0L);
        StringBuilder var38 = var35.append(":");
        String var39 = 0.getName();
        StringBuilder var40 = var35.append(var39);
        String var41 = var35.toString();
        b var42 = var34.g(var41);
        var42.h();
        a.m("Zip entry read error");
        return 0;
        j var46 = d.a("archive getinputstream", "Zip entry read error");
        throw var46;
    }

    public boolean H0() {
        if (this.t != null && this.t != 0) {
            // jump to target [offset 59]
        }
        if (this.p == b$g.q) {
            // jump to target [offset 3]
        }
        if (this.s == 1) {
            // jump to target [offset 38]
        }
        if (this.s == 2) {
            // jump to target [offset 34]
        }
        if (this.s == 3) {
            // jump to target [offset 31]
        }
        StringBuilder var16 = new StringBuilder("type:");
        StringBuilder var17 = var16.append(this.s);
        StringBuilder var18 = var16.append(",uri:");
        StringBuilder var19 = var16.append(this.j);
        String var20 = var16.toString();
        b.g(var20);
        return 0;
        if (this.i == null || this.i == 0) {
            // jump to target [offset 7]
        }
        boolean var26 = this.i.f();
        return var26;
        return 0;
    }

    public void I(Activity p0, Fragment p1, c$a p2) {
        if (this.k != null && this.k != 0) {
            // jump to target [offset 30]
        }
        if (this.i != null && this.i != 0) {
            // jump to target [offset 26]
        }
        b var7 = c.h();
        b var8 = var7.f();
        b var9 = var8.b("ArchiveFileHelper invalid auth");
        b var10 = var9.j();
        var10.h();
        b$b var12 = new b$b(this, p2);
        o var13 = var12.i(new String[0]);
        return;
        throw var12;
    }

    public boolean J() {
        return 0;
    }

    public void K(j p0, k0 p1, String p2, long p3, Long p4, a0 p5, boolean p6, c p7, i p8) {
        boolean var1 = p0.h();
        b.a(var1);
        boolean var3 = this.H0();
        if (var3 == null || var3 == 0) {
            // jump to target [offset 333]
        }
        String var7 = p0.v();
        j var8 = this.A(var7);
        boolean var9 = var8.h();
        if (var9 == null || var9 == 0) {
            // jump to target [offset 19]
        }
        boolean var13 = var8.isDirectory();
        boolean var14 = p0.isDirectory();
        if (var13 == var14) {
            // jump to target [offset 3]
        }
        f var18 = new f(1);
        throw var18;
        String var20 = var14.v();
        a var21 = this.d1(var20);
        if (var21 == null || var21 == 0) {
            // jump to target [offset 220]
        }
        String var25 = b.s1(var20, 1);
        w0 var26 = this.M0(var25);
        a var27 = new a(this, var26, var21);
        File var28 = this.f1(var27);
        var27.f0(var28);
        boolean var30 = var28.exists();
        if (var30 == null || var30 == 0) {
            // jump to target [offset 49]
        }
        boolean var34 = var28.isDirectory();
        if (var34 == null || var34 == 0) {
            // jump to target [offset 43]
        }
        boolean var38 = b.N0(var28);
        if (var38 == null || var38 == 0) {
            // jump to target [offset 3]
        }
        IOException var42 = new IOException("Could not delete stale edit copy");
        throw var42;
        FileOutputStream var44 = new FileOutputStream("Could not delete stale edit copy");
        InputStream var45 = "Could not delete stale edit copy".b();
        long var46 = j0.c(var45, var44, p3, r7, p7, p8);
        var44.close();
        "Could not delete stale edit copy".V(var27);
        if (p4 == null || p4 == 0) {
            // jump to target [offset 60]
        }
        long var52 = p4.longValue();
        if ("Could not delete stale edit copy" < 0) {
            // jump to target [offset 50]
        }
        long var56 = p4.longValue();
        boolean var57 = "Could not delete stale edit copy".setLastModified(var56, var38);
        b var58 = c.h();
        b var59 = var58.f();
        b var60 = var59.d("set last modified 1");
        b var61 = var60.l(var56);
        var61.h();
        this.r = 1;
        if (var45 == null || var45 == 0) {
            // jump to target [offset 11]
        }
        var45.close();
        var60.printStackTrace();
        return;
        j var70 = new j("Parent not found");
        throw var70;
        if ("Could not delete stale edit copy" == null || "Could not delete stale edit copy" == 0) {
            // jump to target [offset 11]
        }
        boolean var75 = "Could not delete stale edit copy".exists();
        if (var75 == null || var75 == 0) {
            // jump to target [offset 5]
        }
        boolean var79 = "Could not delete stale edit copy".delete();
        throw "Parent not found";
        if ("Could not delete stale edit copy" == null || "Could not delete stale edit copy" == 0) {
            // jump to target [offset 11]
        }
        boolean var84 = "Could not delete stale edit copy".exists();
        if (var84 == null || var84 == 0) {
            // jump to target [offset 5]
        }
        boolean var88 = "Could not delete stale edit copy".delete();
        throw "Parent not found";
        if ("Could not delete stale edit copy" == null || "Could not delete stale edit copy" == 0) {
            // jump to target [offset 11]
        }
        boolean var93 = "Could not delete stale edit copy".exists();
        if (var93 == null || var93 == 0) {
            // jump to target [offset 5]
        }
        boolean var97 = "Could not delete stale edit copy".delete();
        j var98 = d.a("archive write file", "Parent not found");
        throw var98;
        if ("Could not delete stale edit copy" == null || "Could not delete stale edit copy" == 0) {
            // jump to target [offset 9]
        }
        "Could not delete stale edit copy".close();
        if ("Could not delete stale edit copy" == null || "Could not delete stale edit copy" == 0) {
            // jump to target [offset 9]
        }
        "Could not delete stale edit copy".close();
        var60.printStackTrace();
        throw var98;
        a.m("zip file is not writeable");
        return;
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
        boolean var1 = this.H0();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 192]
        }
        boolean var5 = p1.h();
        b.a(var5);
        boolean var7 = p0.h();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 175]
        }
        long var11 = p0.i();
        String var12 = p0.v();
        j var13 = this.A(var12);
        File var14 = this.Q0(var13);
        File var15 = this.f1(p1);
        String var16 = p0.v();
        a var17 = this.d1(var16);
        String var18 = p1.v();
        a var19 = this.d1(var18);
        if (var19 == null || var19 == 0) {
            // jump to target [offset 126]
        }
        if (var17 == null || var17 == 0) {
            // jump to target [offset 118]
        }
        boolean var26 = p0.isDirectory();
        if (var26 == null || var26 == 0) {
            // jump to target [offset 5]
        }
        p1.e0();
        boolean var31 = var13.h();
        if (var31 == null || var31 == 0) {
            // jump to target [offset 90]
        }
        boolean var35 = this.t1(var14, var15);
        var17.d0(var13);
        w0 var37 = var13.c0();
        List var38 = var13.Z();
        String var39 = p1.s();
        a var40 = new a(this, var19, var37, var38, var39);
        var40.h0();
        if (var35 == null || var35 == 0) {
            // jump to target [offset 8]
        }
        this.u1(var40);
        var19.V(var40);
        this.r = 1;
        if (p3 == null || p3 == 0) {
            // jump to target [offset 5]
        }
        p3.a(var11, r8, var11, r8);
        return;
        b var53 = l.d("ARCHIVE FILE NO NAME");
        StringBuilder var54 = new StringBuilder("dst:");
        String var55 = p1.b0();
        StringBuilder var56 = var54.append(var55);
        String var57 = var54.toString();
        b var58 = var53.g(var57);
        b var59 = var58.l(1);
        var59.h();
        throw 1;
        b.g("no zip entry source");
        t var63 = new t("Source file entry is null");
        throw var63;
        a.m("Source parent does not exist");
        return;
        a.m("Target parent does not exist");
        return;
        e.n();
        return;
        a.m("zip file is not writeable");
        return;
    }

    public boolean N(j p0) {
        boolean var1 = this.H0();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        String var6 = p0.v();
        a var7 = this.d1(var6);
        String var8 = p0.s();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 78]
        }
        boolean var12 = var7.h();
        if (var12 != null && var12 != 0) {
            // jump to target [offset 3]
        }
        a var16 = var7.Y(var8);
        if (var16 != null && var16 != 0) {
            // jump to target [offset 65]
        }
        String var20 = p0.v();
        String var21 = b.s1(var20, 1);
        w0 var22 = this.M0(var21);
        a var23 = new a(this, var22, var7);
        File var24 = this.f1(var23);
        boolean var25 = var24.exists();
        if (var25 == null || var25 == 0) {
            // jump to target [offset 15]
        }
        boolean var29 = var24.isDirectory();
        if (var29 != null && var29 != 0) {
            // jump to target [offset 9]
        }
        boolean var33 = var24.delete();
        if (var33 != null && var33 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var38 = var24.exists();
        if (var38 != null && var38 != 0) {
            // jump to target [offset 9]
        }
        boolean var42 = var24.mkdirs();
        if (var42 != null && var42 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        var23.f0(var24);
        var7.V(var23);
        this.r = 1;
        return 1;
        return 0;
    }

    public boolean O(j p0) {
        boolean var1 = this.H0();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        String var6 = p0.v();
        a var7 = this.d1(var6);
        String var8 = p0.s();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 80]
        }
        boolean var12 = var7.h();
        if (var12 != null && var12 != 0) {
            // jump to target [offset 3]
        }
        a var16 = var7.Y(var8);
        if (var16 != null && var16 != 0) {
            // jump to target [offset 67]
        }
        String var20 = p0.v();
        String var21 = b.s1(var20, 0);
        w0 var22 = this.M0(var21);
        a var23 = new a(this, var22, var7);
        File var24 = this.f1(var23);
        boolean var25 = var24.exists();
        if (var25 == null || var25 == 0) {
            // jump to target [offset 19]
        }
        boolean var29 = var24.delete();
        if (var29 == null || var29 == 0) {
            // jump to target [offset 3]
        }
        IOException var33 = new IOException("Could not delete stale edit copy");
        throw var33;
        FileOutputStream var35 = new FileOutputStream(var33, 0);
        var35.close();
        var23.f0(var33);
        "Could not delete stale edit copy".V(var23);
        this.r = 1;
        return 1;
        1.printStackTrace();
        return 0;
    }

    public boolean P() {
        return 1;
    }

    public o P0() {
        this.o = 0;
        Context var2 = this.p();
        o0 var3 = this.v();
        b$c var4 = new b$c(var2, var3, this.l, this.m, this.i, this.n, this.v, this.w, this.s);
        o var5 = var4.i(new Long[0]);
        return var5;
    }

    public void Q(j p0) {
        this.G(p0);
        return;
    }

    public File Q0(j p0) {
        File var1 = this.Y0(p0, 0);
        return var1;
    }

    public boolean R(j p0, j p1) {
        return 1;
    }

    public int T0() {
        return this.s;
    }

    public Uri U0() {
        return this.j;
    }

    public int Z0() {
        return this.k;
    }

    public boolean a() {
        if (this.n == null || this.n == 0) {
            // jump to target [offset 8]
        }
        if (this.o == null || this.o == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public void b() {
        i var1 = this.u();
        int var2 = this.t();
        z.h(var1, var2);
        o var4 = this.P0();
        return;
        throw var1;
    }

    public t b1() {
        return this.i;
    }

    public String c1() {
        return this.h;
    }

    public boolean d0(j p0) {
        boolean var1 = this.H0();
        return var1;
    }

    public File f1(j p0) {
        File var1 = this.Y0(p0, 1);
        return var1;
    }

    public boolean j1() {
        return this.r;
    }

    public boolean k1() {
        return this.t;
    }

    public void m(j p0, String p1, boolean p2, boolean p3, h p4, c p5) {
        return;
    }

    public boolean m1() {
        if (this.s == null || this.s == 0) {
            // jump to target [offset 8]
        }
        if (this.j == null || this.j == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public boolean p1() {
        boolean var1 = TextUtils.isEmpty(this.u);
        return var1;
    }

    public void x1(Uri p0, t p1, int p2) {
        this.j = p0;
        this.s = p2;
        this.i = p1;
        String var4 = p1.s();
        this.h = var4;
        return;
    }

    public void y1(Uri p0, String p1, int p2, int p3) {
        this.j = p0;
        this.s = p3;
        this.h = p1;
        this.k = p2;
        ParcelFileDescriptor var5 = ParcelFileDescriptor.fromFd(p2);
        this.l = var5;
        return;
    }

    public void z1(String p0) {
        this.u = p0;
        return;
    }
}
