// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.file.r (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import android.content.Context;
import ax.q7.o;
import ax.u6.i;
import ax.x6.o0;
import java.io.BufferedWriter;
import java.io.File;
import java.io.Writer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.Stack;
import java.util.logging.Logger;

public class r extends o {

    private static final Logger o;
    private static HashSet p;
    private static HashSet q;
    private static HashSet r;
    private static HashSet s;
    static r t;
    static final Object u;
    private static int v;
    private HashMap h;
    private HashMap i;
    private final List j;
    private Context k;
    private boolean l;
    private boolean m;
    private boolean n;

    static {
        Logger var1 = Logger.getLogger("FileManager.LibraryScanTask");
        r.o = var1;
        HashSet var3 = new HashSet();
        r.p = var3;
        HashSet var5 = new HashSet();
        r.q = var5;
        HashSet var7 = new HashSet();
        r.r = var7;
        HashSet var9 = new HashSet();
        r.s = var9;
        boolean var11 = r.p.add("/Android/data/com.utorrent.client/files/Download");
        boolean var12 = r.p.add("/Android/data/com.bittorrent.client/files/Download");
        boolean var13 = r.p.add("/Android/data/com.android.chrome/files/Download");
        boolean var14 = r.p.add("/Android/data/org.telegram.messenger/files/Telegram");
        boolean var15 = r.q.add("mobiletmoney.txt");
        boolean var16 = r.q.add("log.txt");
        boolean var17 = r.q.add("log");
        boolean var18 = r.r.add("/Android/media/com.google.android.gm/Notifications");
        boolean var19 = r.r.add("/Android/media/com.google.android.talk/Notifications");
        boolean var20 = r.r.add("/Android/media/com.google.android.talk/Ringtones");
        boolean var21 = r.s.add("/Documents/Notebloc");
        Object var22 = new Object();
        r.u = var22;
        return;
    }

    public r(Context p0, boolean p1) {
        super(o$e.o0);
        ArrayList var2 = new ArrayList();
        List var3 = DesugarCollections.synchronizedList(var2);
        this.j = var3;
        Context var5 = p0.getApplicationContext();
        this.k = var5;
        this.m = p1;
        return;
    }

    private static void A(File p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 11]
        }
        boolean var4 = p0.exists();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 5]
        }
        boolean var8 = p0.delete();
        return;
    }

    public static r C(Context p0, r$d p1) {
        Context var1 = p0.getApplicationContext();
        r var2 = r.D(var1, p1, 0);
        return var2;
        return 0;
    }

    private static r D(Context p0, r$d p1, boolean p2) {
        if (r.t == null || r.t == 0) {
            // jump to target [offset 13]
        }
        o$f var4 = r.t.m();
        if (var4 != o$f.Y) {
            // jump to target [offset 25]
        }
        r.o.fine("Execute scan task");
        r var9 = new r(p0, p2);
        r.t = var9;
        o var11 = var9.i(new Void[0]);
        if (p1 == null || p1 == 0) {
            // jump to target [offset 7]
        }
        r.t.w(p1);
        return r.t;
        throw r.t;
    }

    private boolean E(j p0) {
        String var1 = p0.s();
        String var2 = var1.toLowerCase();
        boolean var3 = r.q.contains(var2);
        if (var3 == null || var3 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    private boolean F(j p0) {
        String var1 = p0.s();
        String var2 = var1.toLowerCase();
        String var3 = h1.f(var2);
        boolean var4 = "log".equals(var3);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        boolean var9 = var2.endsWith("_log.txt");
        if (var9 != null && var9 != 0) {
            // jump to target [offset 39]
        }
        boolean var13 = var2.endsWith("_logs.txt");
        if (var13 == null || var13 == 0) {
            // jump to target [offset 3]
        }
        boolean var17 = var2.startsWith("filelog");
        if (var17 == null || var17 == 0) {
            // jump to target [offset 11]
        }
        boolean var21 = "txt".equals(var3);
        if (var21 == null || var21 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        boolean var26 = r.q.contains(var2);
        if (var26 == null || var26 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
        return 1;
    }

    public static Set G() {
        return r.r;
    }

    public static File H(Context p0, boolean p1) {
        File var1 = h.u(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 28]
        }
        if (p1 == null || p1 == 0) {
            // jump to target [offset 14]
        }
        String var8 = var1.getAbsolutePath();
        File var9 = new File(var8, "scanfile.full");
        return var9;
        String var11 = var8.getAbsolutePath();
        File var12 = new File(var11, "scanfile.fast");
        return var12;
        d.u("Can not create index file");
        return 0;
    }

    public static File I(Context p0) {
        File var1 = h.u(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 14]
        }
        String var5 = var1.getAbsolutePath();
        File var6 = new File(var5, "scanfile_new.full");
        return var6;
        d.u("Can not create index file");
        return 0;
    }

    public static File J(Context p0, boolean p1) {
        File var1 = h.u(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 28]
        }
        if (p1 == null || p1 == 0) {
            // jump to target [offset 14]
        }
        String var8 = var1.getAbsolutePath();
        File var9 = new File(var8, "scanfile_sd.full");
        return var9;
        String var11 = var8.getAbsolutePath();
        File var12 = new File(var11, "scanfile_sd.fast");
        return var12;
        d.u("Can not create index file");
        return 0;
    }

    private void K(r$c p0, j p1, BufferedWriter p2, i p3) {
        boolean var1 = p1.o0();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        List var5 = this.T(p0, p1, 1);
        b var6 = c.h();
        b var7 = var6.f();
        b var8 = var7.d("SCAN: listFiles OUT OF MEMORY 2");
        var8.h();
        if (0 != null && 0 != 0) {
            // jump to target [offset 3]
        }
        return;
        ArrayList var14 = new ArrayList();
        ArrayList var15 = new ArrayList();
        Iterator var16 = 0.iterator();
        boolean var17 = var16.hasNext();
        if (var17 == null || var17 == 0) {
            // jump to target [offset 48]
        }
        Object var21 = var16.next();
        boolean var22 = var21.isDirectory();
        if (var22 == null || var22 == 0) {
            // jump to target [offset 32]
        }
        String var26 = var21.s();
        boolean var27 = h1.D(var26);
        if (var27 == null || var27 == 0) {
            // jump to target [offset 3]
        }
        String var31 = p1.v();
        String var32 = var21.v();
        boolean var33 = var31.equals(var32);
        if (var33 == null || var33 == 0) {
            // jump to target [offset 3]
        }
        boolean var37 = var14.add(var21);
        boolean var38 = var15.add(var21);
        r$b var39 = new r$b(this);
        Collections.sort(var14, var39);
        this.e0(p0, p1, var15, p2);
        int var42 = var14.size();
        if (var42 != null && var42 != 0) {
            // jump to target [offset 48]
        }
        String var46 = p1.v();
        boolean var47 = h1.C(var46);
        if (var47 != null && var47 != 0) {
            // jump to target [offset 34]
        }
        b var51 = l.d("INVALID LIBRARYSCAN DIR ABSOULTE PATH");
        StringBuilder var52 = new StringBuilder("dir:");
        String var53 = p1.v();
        StringBuilder var54 = var52.append(var53);
        String var55 = var52.toString();
        b var56 = var51.g(var55);
        var56.h();
        return;
        this.z(var55, "dir:");
        return;
        String var61 = "dir:".c();
        int var62 = var14.size();
        if (0 >= var62) {
            // jump to target [offset 146]
        }
        Object var66 = var14.get(0);
        String var67 = var66.v();
        boolean var68 = d0.n2(var66);
        if (var68 == null || var68 == 0) {
            // jump to target [offset 5]
        }
        if (var61 != null && var61 != 0) {
            // jump to target [offset 6]
        }
        String[] var75 = var61.split(" ");
        String var76 = Uri.decode(var75[0]);
        int var77 = -1.compareTo(var76);
        if (var77 != null && var77 != 0) {
            // jump to target [offset 88]
        }
        boolean var81 = t.i1();
        if (var81 == null || var81 == 0) {
            // jump to target [offset 21]
        }
        long var85 = var66.j();
        if (var81 != null && var81 != 0) {
            // jump to target [offset 11]
        }
        var66.m1();
        long var90 = var66.j();
        long var91 = Long.parseLong(var75[1]);
        long var92 = var66.j();
        if (var75[1] != null && var75[1] != 0) {
            // jump to target [offset 38]
        }
        StringBuilder var96 = new StringBuilder();
        StringBuilder var97 = var96.append(var61);
        StringBuilder var98 = var96.append("\n");
        String var99 = var96.toString();
        var52.write(var99);
        this.X(var56, var76, var66, var75);
        "dir:".a();
        this.N(var56, var76, var52, "dir:");
        String var104 = "dir:".c();
        "dir:".a();
        this.K(var56, var66, var52, "dir:");
        String var107 = "dir:".c();
        if (var96 >= 0) {
            // jump to target [offset 6]
        }
        this.M(var56, var66, var52);
        "dir:".a();
        String var113 = "dir:".c();
        this.z(var55, "dir:");
        return;
    }

    private void L(r$c p0, Stack p1, Writer p2) {
        Object var1 = p1.pop();
        String var2 = var1.v();
        boolean var3 = p0.b.contains(var2);
        if (var3 == null || var3 == 0) {
            // jump to target [offset 4]
        }
        String var7 = var1.s();
        boolean var8 = d0.o2(var7);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 4]
        }
        if (p2 == null || p2 == 0) {
            // jump to target [offset 4]
        }
        List var15 = this.T(p0, var1, 0);
        b var16 = c.h();
        b var17 = var16.f();
        b var18 = var17.d("SCAN: listFiles OUT OF MEMORY");
        var18.h();
        ArrayList var20 = new ArrayList();
        ArrayList var21 = new ArrayList();
        if (0 != null && 0 != 0) {
            // jump to target [offset 6]
        }
        this.e0(p0, var1, var21, p2);
        return;
        int var27 = 0.size();
        if (0 >= var27) {
            // jump to target [offset 35]
        }
        Object var31 = 0.get(0);
        boolean var32 = this.Q(p0, var31);
        if (var32 == null || var32 == 0) {
            // jump to target [offset 17]
        }
        String var36 = var31.s();
        boolean var37 = h1.D(var36);
        if (var37 == null || var37 == 0) {
            // jump to target [offset 3]
        }
        boolean var41 = var20.add(var31);
        boolean var42 = var21.add(var31);
        this.e0(p0, var1, var21, p2);
        r$a var44 = new r$a(this);
        Collections.sort(var20, var44);
        int var46 = var20.size();
        if (0 >= var46) {
            // jump to target [offset 14]
        }
        Object var50 = var20.get(0);
        Object var51 = p1.push(var50);
        return;
    }

    private void M(r$c p0, j p1, Writer p2) {
        Stack var1 = new Stack();
        Object var2 = var1.push(p1);
        boolean var3 = var1.isEmpty();
        if (var3 != null && var3 != 0) {
            // jump to target [offset 6]
        }
        this.L(p0, var1, p2);
        return;
    }

    private void N(r$c p0, String p1, BufferedWriter p2, i p3) {
        Stack var1 = new Stack();
        Object var2 = var1.push(p1);
        boolean var3 = var1.isEmpty();
        if (var3 != null && var3 != 0) {
            // jump to target [offset 6]
        }
        this.O(p0, var1, p2, p3);
        return;
    }

    private void O(r$c p0, Stack p1, BufferedWriter p2, i p3) {
        Object var1 = p1.pop();
        String var2 = p3.c();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 144]
        }
        String[] var6 = var2.split(" ");
        String var7 = Uri.decode(var6[0]);
        boolean var8 = h1.C(var7);
        if (var8 != null && var8 != 0) {
            // jump to target [offset 42]
        }
        b var12 = c.q("ISCD");
        StringBuilder var13 = g.k(var7, ":");
        int var14 = var2.length();
        StringBuilder var15 = var13.append(var14);
        StringBuilder var16 = var13.append(":");
        StringBuilder var17 = var13.append(var2);
        String var18 = var13.toString();
        b var19 = var12.g(var18);
        var19.h();
        p3.a();
        String var22 = h1.s(var13);
        boolean var23 = var22.equals(var1);
        if (var23 != null && var23 != 0) {
            // jump to target [offset 4]
        }
        if (var1 != null && var1 != 0) {
            // jump to target [offset 73]
        }
        j var30 = p0.d.A(var13);
        long var31 = var30.j();
        long var32 = Long.parseLong(var12[1]);
        if (r9 != null && r9 != 0) {
            // jump to target [offset 37]
        }
        StringBuilder var36 = new StringBuilder();
        StringBuilder var37 = var36.append(var19);
        StringBuilder var38 = var36.append("\n");
        String var39 = var36.toString();
        p2.write(var39);
        this.X(p0, var13, var30, var12);
        p3.a();
        Object var43 = p1.push(var1);
        Object var44 = p1.push(var13);
        p3.a();
        this.K(p0, var30, p2, p3);
        var39.printStackTrace();
        return;
    }

    private void P(r$c p0, j p1) {
        boolean var1 = p1.isDirectory();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 80]
        }
        StringBuilder var5 = new StringBuilder("location:");
        StringBuilder var6 = var5.append(p0.c);
        StringBuilder var7 = var5.append(",");
        String var8 = p1.v();
        StringBuilder var9 = var5.append(var8);
        StringBuilder var10 = var5.append(",");
        String var11 = p0.c.e();
        StringBuilder var12 = var5.append(var11);
        StringBuilder var13 = var5.append(",");
        boolean var14 = p1.h();
        StringBuilder var15 = var5.append(var14);
        String var16 = var5.toString();
        boolean var17 = p1.h();
        if (var17 == null || var17 == 0) {
            // jump to target [offset 28]
        }
        b var21 = c.h();
        b var22 = var21.f();
        b var23 = var22.b("SCAN ROOT IS NOT DIR");
        b var24 = var23.g(var16);
        var24.h();
        StringBuilder var26 = new StringBuilder();
        String var27 = p0.e.getAbsolutePath();
        StringBuilder var28 = var26.append(var27);
        StringBuilder var29 = var26.append(".tmp");
        String var30 = var26.toString();
        File var31 = new File(var30);
        boolean var32 = p0.e.exists();
        if (var32 == null || var32 == 0) {
            // jump to target [offset 13]
        }
        FileReader var36 = new FileReader(p0.e);
        BufferedReader var37 = new BufferedReader(var36);
        FileWriter var38 = new FileWriter(var31);
        BufferedWriter var39 = new BufferedWriter(var38);
        if (0 == null || 0 == 0) {
            // jump to target [offset 10]
        }
        String var43 = 0.readLine();
        boolean var44 = "6".equals(0);
        if (var44 != null && var44 != 0) {
            // jump to target [offset 14]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 12]
        }
        0.close();
        r.A(p0.e);
        var39.write("6\n");
        if (0 == null || 0 == 0) {
            // jump to target [offset 5]
        }
        String var57 = 0.readLine();
        i var58 = new i(0);
        this.K(p0, p1, var39, var58);
        if (0 == null || 0 == 0) {
            // jump to target [offset 6]
        }
        0.close();
        var39.close();
        r.A(p0.e);
        boolean var66 = var31.renameTo(p0.e);
        if (0 == null || 0 == 0) {
            // jump to target [offset 5]
        }
        0.close();
        return;
        if (0 == null || 0 == 0) {
            // jump to target [offset 5]
        }
        0.close();
        if (0 == null || 0 == 0) {
            // jump to target [offset 5]
        }
        0.close();
        throw p0;
    }

    private boolean Q(r$c p0, j p1) {
        if (p0.h != null && p0.h != 0) {
            // jump to target [offset 40]
        }
        String var4 = p1.s();
        int var5 = var4.length();
        if (var5 <= 4) {
            // jump to target [offset 29]
        }
        int var9 = var4.length();
        char var10 = var4.charAt(var9);
        if (var10 == 46) {
            // jump to target [offset 13]
        }
        int var14 = var4.length();
        char var15 = var4.charAt(var14);
        if (var15 != 46) {
            // jump to target [offset 4]
        }
        return 0;
        boolean var20 = p1.isDirectory();
        return var20;
    }

    private boolean R(Context p0) {
        File var1 = r.H(p0, 1);
        File var2 = r.J(p0, 1);
        boolean var3 = var1.exists();
        if (var3 == null || var3 == 0) {
            // jump to target [offset 12]
        }
        long var7 = var1.length();
        if (r6 <= 0) {
            // jump to target [offset 4]
        }
        boolean var11 = var2.exists();
        if (var11 == null || var11 == 0) {
            // jump to target [offset 12]
        }
        long var15 = var2.length();
        if (var2 <= 0) {
            // jump to target [offset 4]
        }
        j var19 = j.G();
        boolean var20 = var19.t0();
        if (var20 == null || var20 == 0) {
            // jump to target [offset 8]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 5]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
        return 0;
    }

    public static boolean S(String p0) {
        boolean var1 = r.p.contains(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        String var6 = h1.r(1, 4);
        boolean var7 = r.p.contains(var6);
        return var7;
    }

    private List T(r$c p0, j p1, boolean p2) {
        boolean var1 = t.i1();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 89]
        }
        if (p2 == null || p2 == 0) {
            // jump to target [offset 87]
        }
        String var8 = p1.v();
        boolean var9 = p0.a.equals(var8);
        if (var9 != null && var9 != 0) {
            // jump to target [offset 75]
        }
        boolean var13 = p0.f();
        if (var13 != null && var13 != 0) {
            // jump to target [offset 5]
        }
        this.x(p0, 0);
        List var18 = p0.d(var8);
        if (var18 == null || var18 == 0) {
            // jump to target [offset 60]
        }
        int var22 = var18.size();
        if (var22 <= 0) {
            // jump to target [offset 54]
        }
        String var26 = p1.N();
        boolean var27 = r.s.contains(var26);
        if (var27 == null || var27 == 0) {
            // jump to target [offset 4]
        }
        ArrayList var31 = new ArrayList();
        i var32 = p0.d.u();
        int var33 = 1.size();
        if (0 >= var33) {
            // jump to target [offset 20]
        }
        Object var37 = 1.get(0);
        t var38 = var32.D0(p0.c, var37);
        boolean var39 = var31.add(var38);
        return var31;
        boolean var41 = var31.n0();
        if (var41 != null && var41 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var46 = var31.isDirectory();
        if (var46 != null && var46 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        List var51 = p0.d.f0(var31);
        if (0 == null || 0 == 0) {
            // jump to target [offset 210]
        }
        if (var51 == null || var51 == 0) {
            // jump to target [offset 208]
        }
        HashSet var58 = new HashSet();
        String var59 = var31.v();
        List var60 = p0.d(var59);
        if (var60 == null || var60 == 0) {
            // jump to target [offset 24]
        }
        Iterator var64 = var60.iterator();
        boolean var65 = var64.hasNext();
        if (var65 == null || var65 == 0) {
            // jump to target [offset 14]
        }
        Object var69 = var64.next();
        boolean var70 = var58.add(var69.a);
        ArrayList var71 = new ArrayList();
        long var72 = u0.c();
        Iterator var73 = var51.iterator();
        boolean var74 = var73.hasNext();
        if (var74 == null || var74 == 0) {
            // jump to target [offset 139]
        }
        Object var78 = var73.next();
        boolean var79 = var78.isHidden();
        if (var79 != null && var79 != 0) {
            // jump to target [offset -16]
        }
        boolean var83 = var78.isDirectory();
        if (var83 != null && var83 != 0) {
            // jump to target [offset -22]
        }
        String var87 = var78.v();
        boolean var88 = var58.contains(var87);
        if (var88 != null && var88 != 0) {
            // jump to target [offset -32]
        }
        String var92 = var78.v();
        boolean var93 = var78.isDirectory();
        long var94 = var78.j();
        long var95 = var78.j();
        long var96 = var78.i();
        q0 var97 = new q0(var92, var93, var94, r18, 0, var95, r21, var96, r23, 0);
        if (var60 != null && var60 != 0) {
            // jump to target [offset 14]
        }
        ArrayList var101 = new ArrayList();
        String var102 = var31.v();
        p0.h(var102, var101);
        boolean var104 = var101.add(var97);
        long var105 = var78.j();
        if (var92 < 0) {
            // jump to target [offset 5]
        }
        p0.a(var78);
        if (5000 >= 196608) {
            // jump to target [offset -93]
        }
        String var113 = var78.v();
        i var114 = var78.G();
        String var115 = var114.C();
        int var116 = var78.C();
        long var117 = var78.j();
        d var118 = new d(var113, var115, var116, var117, 0, 0, 0, 0, 0, 0, 0);
        boolean var119 = var71.add(var118);
        int var120 = var118.a();
        // ... (10 additional opcodes)
    }

    public static void W(Context p0) {
        File var1 = r.H(p0, 0);
        r.A(var1);
        File var3 = r.H(p0, 1);
        r.A(var3);
        File var5 = r.J(p0, 0);
        r.A(var5);
        File var7 = r.J(p0, 1);
        r.A(var7);
        File var9 = r.I(p0);
        r.A(var9);
        return;
    }

    private void X(r$c p0, String p1, t p2, String[] p3) {
        if (2 >= r5) {
            // jump to target [offset 199]
        }
        String[] var4 = p3[2].split("/");
        if (2 != 2) {
            // jump to target [offset 37]
        }
        if (r10 >= 2) {
            // jump to target [offset 34]
        }
        boolean var11 = "true".equalsIgnoreCase(p3[2]);
        if (var11 != null && var11 != 0) {
            // jump to target [offset 20]
        }
        boolean var15 = "false".equalsIgnoreCase(p3[2]);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 3]
        }
        boolean var19 = "null".equalsIgnoreCase(p3[2]);
        if (var19 == null || var19 == 0) {
            // jump to target [offset 155]
        }
        Boolean var23 = Boolean.valueOf(var19);
        if (2 != 3) {
            // jump to target [offset 32]
        }
        if (r11 >= 2) {
            // jump to target [offset 29]
        }
        boolean var30 = "true".equalsIgnoreCase(var19);
        if (var30 != null && var30 != 0) {
            // jump to target [offset 13]
        }
        boolean var34 = "false".equalsIgnoreCase(var19);
        if (var34 == null || var34 == 0) {
            // jump to target [offset 3]
        }
        boolean var38 = "null".equalsIgnoreCase(var19);
        Boolean var39 = Boolean.valueOf(var19);
        Object var40 = this.i.put(p1, var39);
        i var41 = i.valueOf(this.i[0]);
        Object var42 = this.h.get(var41);
        if (var42 != null && var42 != 0) {
            // jump to target [offset 22]
        }
        b var46 = l.d("NULL SCANINFO");
        String var47 = "loc:".concat(var39);
        b var48 = var46.g(var47);
        var48.h();
        r$e var50 = new r$e();
        Integer var51 = Integer.valueOf(var46[1]);
        int var52 = var51.intValue();
        var50.f = var52;
        Long var54 = Long.valueOf(var46[2]);
        long var55 = var54.longValue();
        var50.e = var55;
        Long var57 = Long.valueOf(var46[3]);
        long var58 = var57.longValue();
        var50.g = var58;
        String var60 = Uri.decode(var46[4]);
        var50.h = var60;
        var50.b = "loc:";
        var50.a = p0.c;
        var50.c = p2;
        var50.d = var23;
        String var66 = p2.v();
        Object var67 = var42.a.put(var66, var50);
        return;
    }

    private void Y(String p0, boolean p1, ArrayList p2) {
        File var1 = r.H(this.k, p1);
        r$c var2 = new r$c(o0.e, p0, var1, p1);
        StringBuilder var3 = new StringBuilder();
        StringBuilder var4 = var3.append(p0);
        StringBuilder var5 = var3.append("/Android/data");
        String var6 = var3.toString();
        boolean var7 = var2.b.add(var6);
        StringBuilder var8 = new StringBuilder();
        StringBuilder var9 = var8.append(p0);
        StringBuilder var10 = var8.append("/.localcache");
        String var11 = var8.toString();
        boolean var12 = var2.b.add(var11);
        StringBuilder var13 = new StringBuilder();
        StringBuilder var14 = var13.append(p0);
        StringBuilder var15 = var13.append("/Android/media/com.cxinventor.file.explorer/.localcache");
        String var16 = var13.toString();
        boolean var17 = var2.b.add(var16);
        j var18 = var2.d.A(var2.a);
        this.b0(var2, var18, p2);
        return;
        b.f();
        return;
    }

    private void Z(HashMap p0, List p1) {
        File var1 = r.I(this.k);
        k var2 = z.d(i.N0, 0);
        var2.n0();
        i var4 = var2.u();
        u0 var5 = new u0(var4);
        var5.a(var1, p0, p1);
        var4.printStackTrace();
        b var8 = c.h();
        b var9 = var8.d("NEWSCAN1:");
        b var10 = var9.l(var4);
        var10.h();
        var10.printStackTrace();
        r.A(var1);
        var5.a(var1, p0, p1);
        p0.printStackTrace();
        var2.k0(0);
        return;
    }

    private void a0(String p0, boolean p1, ArrayList p2) {
        File var1 = r.J(this.k, p1);
        r$c var2 = new r$c(o0.f, p0, var1, p1);
        StringBuilder var3 = new StringBuilder();
        StringBuilder var4 = var3.append(p0);
        StringBuilder var5 = var3.append("/Android/data");
        String var6 = var3.toString();
        boolean var7 = var2.b.add(var6);
        j var8 = var2.d.A(var2.a);
        this.b0(var2, var8, p2);
        return;
        b.f();
        return;
    }

    private void b0(r$c p0, j p1, ArrayList p2) {
        this.P(p0, p1);
        boolean var2 = t.K();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 28]
        }
        if (p0.c != o0.f) {
            // jump to target [offset 22]
        }
        this.d0(p0, p1);
        boolean var10 = t.i1();
        if (var10 == null || var10 == 0) {
            // jump to target [offset 404]
        }
        p0.c();
        p0.c.printStackTrace();
        b var16 = c.h();
        b var17 = var16.d("LST4");
        b var18 = var17.l(p0.c);
        StringBuilder var19 = new StringBuilder("location:");
        String var20 = p0.c.toString();
        StringBuilder var21 = var19.append(var20);
        String var22 = var19.toString();
        b var23 = var18.g(var22);
        var23.h();
        boolean var25 = t.i1();
        if (var25 == null || var25 == 0) {
            // jump to target [offset 248]
        }
        p0.c();
        var25.printStackTrace();
        b var31 = c.h();
        b var32 = var31.d("SCANSTACK!!!");
        b var33 = var32.l(var25);
        StringBuilder var34 = new StringBuilder("location:");
        String var35 = p0.c.toString();
        StringBuilder var36 = var34.append(var35);
        String var37 = var34.toString();
        b var38 = var33.g(var37);
        var38.h();
        boolean var40 = t.i1();
        if (var40 == null || var40 == 0) {
            // jump to target [offset 195]
        }
        var40.printStackTrace();
        b var45 = c.h();
        b var46 = var45.d("LST3");
        b var47 = var46.l(var40);
        StringBuilder var48 = new StringBuilder("location:");
        String var49 = p0.c.toString();
        StringBuilder var50 = var48.append(var49);
        String var51 = var48.toString();
        b var52 = var47.g(var51);
        var52.h();
        boolean var54 = t.i1();
        if (var54 == null || var54 == 0) {
            // jump to target [offset 146]
        }
        var54.printStackTrace();
        String var59 = var54.getMessage();
        boolean var60 = TextUtils.isEmpty(var59);
        if (var60 == null || var60 == 0) {
            // jump to target [offset 42]
        }
        b var64 = c.h();
        b var65 = var64.d("LST2:");
        b var66 = var65.l(var54);
        StringBuilder var67 = new StringBuilder("location:");
        String var68 = p0.c.toString();
        StringBuilder var69 = var67.append(var68);
        String var70 = var67.toString();
        b var71 = var66.g(var70);
        var71.h();
        b var73 = c.h();
        b var74 = var73.d("LST2-2");
        String var75 = var71.getMessage();
        b var76 = var74.g(var75);
        var76.h();
        boolean var78 = t.i1();
        if (var78 == null || var78 == 0) {
            // jump to target [offset 65]
        }
        var78.printStackTrace();
        b var83 = c.h();
        b var84 = var83.d("LST1:");
        b var85 = var84.l(var78);
        StringBuilder var86 = new StringBuilder("location:");
        String var87 = p0.c.toString();
        StringBuilder var88 = var86.append(var87);
        String var89 = var86.toString();
        b var90 = var85.g(var89);
        var90.h();
        boolean var92 = t.i1();
        if (var92 == null || var92 == 0) {
            // jump to target [offset 15]
        }
        var92.printStackTrace();
        boolean var97 = t.i1();
        if (var97 == null || var97 == 0) {
            // jump to target [offset 4]
        }
        r.o.severe("Retry Incremental Scan.");
        p0.b();
        r.A(p0.e);
        this.P(p0, var10);
        boolean var105 = t.i1();
        if (var105 == null || var105 == 0) {
            // jump to target [offset 81]
        }
        p0.c();
        var105.printStackTrace();
        b var111 = c.h();
        b var112 = var111.d("OOB2");
        b var113 = var112.l(var105);
        StringBuilder var114 = new StringBuilder("location:");
        String var115 = p0.c.toString();
        StringBuilder var116 = var114.append(var115);
        String var117 = var114.toString();
        b var118 = var113.g(var117);
        var118.h();
        r.o.severe("Incremental Scan Failed.");
        // ... (36 additional opcodes)
    }

    private void c0(o0 p0, r$f p1, HashMap p2, HashMap p3, HashMap p4) {
        k var1 = z.e(p0);
        var1.n0();
        String var3 = p0.e();
        j var4 = var1.A(var3);
        ArrayList var5 = new ArrayList();
        Collection var6 = p1.a.values();
        ArrayList var7 = new ArrayList(var6);
        i var8 = var1.u();
        b var9 = b.k();
        int var10 = var7.size();
        var9.a(var10);
        int var12 = var7.size();
        if (0 >= var12) {
            // jump to target [offset 191]
        }
        Object var16 = var7.get(0);
        File var17 = var16.c.w0();
        t var18 = var8.C0(var17, var16.a, 0);
        boolean var19 = var16.c.isDirectory();
        if (var19 == null || var19 == 0) {
            // jump to target [offset 75]
        }
        if (r16 == null || r16 == 0) {
            // jump to target [offset 21]
        }
        var18.y1(var16.g, r13);
        var18.z1(var16.h);
        var18.m1();
        var18.U(var16.f);
        String var30 = var16.c.K();
        Object var31 = this.i.get(var30);
        t$b var32 = q.v1(var18, var16, var31, p3, p4);
        var18.b1(var32);
        if (var16.b == null || var16.b == 0) {
            // jump to target [offset 18]
        }
        String var37 = var1.F(var18);
        if (var37 == null || var37 == 0) {
            // jump to target [offset 12]
        }
        d.H(this.k, var37);
        boolean var42 = var18.isHidden();
        if (var42 != null && var42 != 0) {
            // jump to target [offset 57]
        }
        p1.b = p1.b;
        p1.c = p1.c;
        o0 var48 = var18.s0();
        boolean var49 = o0.e.equals(var48);
        if (var49 == null || var49 == 0) {
            // jump to target [offset 10]
        }
        p1.d = p1.d;
        p1.e = p1.e;
        String var55 = var16.c.v();
        Object var56 = p2.put(var55, var18);
        var18.i1();
        boolean var58 = var18.h();
        if (var58 == null || var58 == 0) {
            // jump to target [offset 5]
        }
        boolean var62 = var5.add(var18);
        b var63 = b.k();
        var63.m(p2, var5);
        var7.clear();
        var1.k0(0);
        return;
        var63.printStackTrace();
        var1.k0(0);
        return;
        var1.k0(0);
        throw var63;
    }

    private void d0(r$c p0, j p1) {
        Iterator var1 = r.p.iterator();
        boolean var2 = var1.hasNext();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 46]
        }
        Object var6 = var1.next();
        String var7 = p1.v();
        String var8 = h1.Q(var7, var6);
        j var9 = p0.d.A(var8);
        boolean var10 = var9.h();
        if (var10 == null || var10 == 0) {
            // jump to target [offset -30]
        }
        this.M(p0, var9, 0);
        var9.printStackTrace();
        b.e("whiltelist scan failed");
        return;
    }

    private void e0(r$c p0, j p1, List p2, Writer p3) {
        HashMap var1 = new HashMap();
        Iterator var2 = p2.iterator();
        boolean var3 = var2.hasNext();
        if (var3 == null || var3 == 0) {
            // jump to target [offset 129]
        }
        Object var7 = var2.next();
        String var8 = var7.s();
        c0 var9 = d0.i(var8);
        i var10 = d0.n(var9);
        if (var10 != i.K0) {
            // jump to target [offset 15]
        }
        boolean var14 = this.F(var7);
        if (var14 != null && var14 != 0) {
            // jump to target [offset -37]
        }
        boolean var18 = this.E(p1);
        if (var18 == null || var18 == 0) {
            // jump to target [offset 3]
        }
        if (var10 == null || var10 == 0) {
            // jump to target [offset 73]
        }
        boolean var25 = var1.containsKey(var10);
        if (var25 != null && var25 != 0) {
            // jump to target [offset 20]
        }
        r$e var29 = new r$e();
        Object var30 = var1.put(var10, var29);
        var29.c = p1;
        var29.a = p0.c;
        Object var33 = var1.get(var10);
        long var34 = var7.i();
        var33.e = var33.e;
        var33.f = var33.f;
        long var37 = var7.j();
        if (var34 >= 0) {
            // jump to target [offset -100]
        }
        boolean var41 = var7.isHidden();
        if (var41 != null && var41 != 0) {
            // jump to target [offset -106]
        }
        var33.g = var37;
        String var46 = var7.s();
        var33.h = var46;
        boolean var48 = var37.equals(var41);
        if (var48 == null || var48 == 0) {
            // jump to target [offset 5]
        }
        boolean var52 = var33.equals(var41);
        if (var52 == null || var52 == 0) {
            // jump to target [offset -132]
        }
        boolean var56 = t.i1();
        if (var56 == null || var56 == 0) {
            // jump to target [offset 59]
        }
        String var60 = p1.v();
        String var61 = h1.R(var60, var37);
        j var62 = p0.d.A(var61);
        boolean var63 = var62.o0();
        Boolean var64 = Boolean.valueOf(var63);
        String var65 = p1.v();
        String var66 = h1.R(var65, var33);
        j var67 = p0.d.A(var66);
        boolean var68 = var67.o0();
        Boolean var69 = Boolean.valueOf(var68);
        var68.printStackTrace();
        b.f();
        if (var64 != null && var64 != 0) {
            // jump to target [offset 4]
        }
        if (var69 != null && var69 != 0) {
            // jump to target [offset 4]
        }
        if (Boolean.FALSE == null || Boolean.FALSE == 0) {
            // jump to target [offset 11]
        }
        String var81 = p1.v();
        Object var82 = this.i.put(var81, Boolean.FALSE);
        StringBuffer var83 = new StringBuffer();
        String var84 = p1.v();
        String var85 = Uri.encode(var84);
        StringBuffer var86 = var83.append(var85);
        StringBuffer var87 = var83.append(" ");
        long var88 = p1.j();
        String var89 = String.valueOf(var88, var33);
        StringBuffer var90 = var83.append(var89);
        StringBuffer var91 = var83.append(" ");
        if (Boolean.FALSE != null && Boolean.FALSE != 0) {
            // jump to target [offset 6]
        }
        StringBuffer var95 = var83.append("null");
        String var96 = String.valueOf(Boolean.FALSE);
        StringBuffer var97 = var83.append(var96);
        StringBuffer var98 = var83.append(" ");
        if (Boolean.FALSE != null && Boolean.FALSE != 0) {
            // jump to target [offset 6]
        }
        StringBuffer var102 = var83.append("null");
        String var103 = String.valueOf(Boolean.FALSE);
        StringBuffer var104 = var83.append(var103);
        Set var105 = var1.keySet();
        Iterator var106 = var105.iterator();
        boolean var107 = var106.hasNext();
        if (var107 == null || var107 == 0) {
            // jump to target [offset 84]
        }
        Object var111 = var106.next();
        Object var112 = var1.get(var111);
        StringBuffer var113 = var83.append(" ");
        String var114 = var111.name();
        StringBuffer var115 = var83.append(var114);
        StringBuffer var116 = var83.append("/");
        StringBuffer var117 = var83.append(var112.f);
        StringBuffer var118 = var83.append("/");
        StringBuffer var119 = var83.append(var112.e, var10);
        StringBuffer var120 = var83.append("/");
        // ... (25 additional opcodes)
    }

    private void x(r$c p0, boolean p1) {
        long var1 = System.currentTimeMillis();
        p0.e();
        long var3 = u0.c();
        String var4 = p0.d.V();
        i var5 = p0.d.u();
        j var6 = var5.A(var4);
        boolean var7 = var6.isDirectory();
        if (var7 != null && var7 != 0) {
            // jump to target [offset 84]
        }
        boolean var11 = t.y0();
        if (var11 == null || var11 == 0) {
            // jump to target [offset 18]
        }
        boolean var15 = m.c();
        if (var15 != null && var15 != 0) {
            // jump to target [offset 12]
        }
        boolean var19 = "/sdcard".equals(var4);
        if (var19 != null && var19 != 0) {
            // jump to target [offset 54]
        }
        boolean var23 = "/storage/emulated/0".equals(var4);
        if (var23 != null && var23 != 0) {
            // jump to target [offset 46]
        }
        b var27 = c.h();
        b var28 = var27.f();
        b var29 = var28.b("LIBRARY ROOT IS NOT DIRECTORY");
        StringBuilder var30 = new StringBuilder("rootPath: ");
        StringBuilder var31 = var30.append(var4);
        StringBuilder var32 = var30.append(",");
        StringBuilder var33 = var30.append("rootPath: ".c);
        String var34 = var30.toString();
        b var35 = var29.g(var34);
        var35.h();
        return;
        if (var29 == null || var29 == 0) {
            // jump to target [offset 4]
        }
        List var41 = var5.u1(var6, 1, 0L, r9, 0L, r11);
        if (var41 == null || var41 == 0) {
            // jump to target [offset 75]
        }
        int var45 = var41.size();
        if (0 >= var45) {
            // jump to target [offset 68]
        }
        Object var49 = var41.get(0);
        if (var29 != null && var29 != 0) {
            // jump to target [offset 31]
        }
        String var53 = h1.s(var49.a);
        boolean var54 = h1.C(var53);
        if (var54 == null || var54 == 0) {
            // jump to target [offset 19]
        }
        List var58 = var35.d(var53);
        if (var58 != null && var58 != 0) {
            // jump to target [offset 10]
        }
        ArrayList var62 = new ArrayList();
        var35.h(var53, var62);
        boolean var64 = var62.add(var49);
        if (r9 < 0) {
            // jump to target [offset 13]
        }
        o0 var68 = var6.s0();
        t var69 = var5.D0(var68, var49);
        var35.a(var69);
        throw var35;
        var35.printStackTrace();
        b.e("build media store cache");
        return;
    }

    private static void y(r p0) {
        if (p0 != r.t) {
            // jump to target [offset 8]
        }
        r.t = 0;
        return;
        throw 0;
    }

    private void z(j p0, i p1) {
        String var1 = p1.c();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 35]
        }
        String[] var5 = var1.split(" ");
        String var6 = Uri.decode(var5[0]);
        boolean var7 = h1.C(var6);
        if (var7 == null || var7 == 0) {
            // jump to target [offset 12]
        }
        String var11 = p0.v();
        boolean var12 = h1.J(var11, var6);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 6]
        }
        p1.a();
        return;
    }

    public Boolean B(Void[] p0) {
        if (this.m != null && this.m != 0) {
            // jump to target [offset 27]
        }
        boolean var4 = this.R(this.k);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 3]
        }
        r.o.fine("Fast scan start");
        this.l = 0;
        r.o.fine("Full scan start");
        this.l = 1;
        boolean var12 = m.e(this.k);
        this.n = var12;
        if (var12 != null && var12 != 0) {
            // jump to target [offset 5]
        }
        return Boolean.FALSE;
        boolean var18 = t.d1();
        if (var18 == null || var18 == 0) {
            // jump to target [offset 35]
        }
        if (r.v != null && r.v != 0) {
            // jump to target [offset 31]
        }
        Context var25 = this.k.getApplicationContext();
        Object var26 = var25.getSystemService("activity");
        int var27 = var26.getMemoryClass();
        r.v = var27;
        b var29 = b.k();
        var29.x(r.v);
        ArrayList var31 = new ArrayList();
        long var32 = System.currentTimeMillis();
        j var33 = j.G();
        String var34 = var33.P();
        j var35 = j.G();
        String var36 = var35.U();
        this.Y(var34, this.l, var31);
        StringBuilder var38 = new StringBuilder("scan time main : ");
        long var39 = System.currentTimeMillis();
        StringBuilder var40 = var38.append(var39, r10);
        String var41 = var38.toString();
        r.o.fine(var41);
        j var43 = j.G();
        boolean var44 = var43.t0();
        if (var44 == null || var44 == 0) {
            // jump to target [offset 35]
        }
        if (var36 == null || var36 == 0) {
            // jump to target [offset 33]
        }
        boolean var51 = var36.startsWith(var34);
        if (var51 != null && var51 != 0) {
            // jump to target [offset 27]
        }
        this.a0(var36, this.l, var31);
        StringBuilder var56 = new StringBuilder(Boolean.FALSE);
        long var57 = System.currentTimeMillis();
        StringBuilder var58 = var56.append(var57, var36);
        String var59 = var56.toString();
        r.o.fine(var59);
        HashMap var61 = new HashMap();
        HashMap var62 = new HashMap();
        HashMap var63 = new HashMap();
        List var64 = o0.c();
        Iterator var65 = var64.iterator();
        boolean var66 = var65.hasNext();
        if (var66 == null || var66 == 0) {
            // jump to target [offset 41]
        }
        Object var70 = var65.next();
        boolean var71 = this.isCancelled();
        if (var71 == null || var71 == 0) {
            // jump to target [offset 5]
        }
        return Boolean.FALSE;
        i var76 = var70.d();
        Object var77 = this.h.get(var76);
        this.c0(var70, var77, var61, var62, var63);
        var77.a.clear();
        StringBuilder var80 = new StringBuilder();
        StringBuilder var81 = var80.append("scan time library : ");
        long var82 = System.currentTimeMillis();
        StringBuilder var83 = var80.append(var82, var70);
        String var84 = var80.toString();
        r.o.fine(var84);
        this.v(new Void[0]);
        this.Z(var61, var31);
        var31.clear();
        StringBuilder var89 = new StringBuilder();
        StringBuilder var90 = var89.append("scan time new files : ");
        long var91 = System.currentTimeMillis();
        StringBuilder var92 = var89.append(var91, 0);
        String var93 = var89.toString();
        r.o.fine(var93);
        return Boolean.TRUE;
        b var96 = c.h();
        b var97 = var96.f();
        b var98 = var97.d("LibraryScan Failed");
        b var99 = var98.l(Boolean.TRUE);
        var99.h();
        return Boolean.FALSE;
    }

    public void U(Boolean p0) {
        Iterator var1 = this.j.iterator();
        boolean var2 = var1.hasNext();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 18]
        }
        Object var6 = var1.next();
        boolean var7 = p0.booleanValue();
        var6.a(var7);
        r.y(this);
        if (this.l != null && this.l != 0) {
            // jump to target [offset 13]
        }
        if (this.n == null || this.n == 0) {
            // jump to target [offset 9]
        }
        r var16 = r.D(this.k, 0, 1);
        return;
        throw this.k;
    }

    public void V(Void[] p0) {
        Iterator var1 = this.j.iterator();
        boolean var2 = var1.hasNext();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 16]
        }
        Object var6 = var1.next();
        var6.b(this.h);
        return;
        throw var1;
    }

    public Object g(Object[] p0) {
        Boolean var1 = this.B(p0);
        return var1;
    }

    public void o() {
        Iterator var1 = this.j.iterator();
        boolean var2 = var1.hasNext();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 15]
        }
        Object var6 = var1.next();
        var6.a(0);
        r.y(this);
        return;
        throw var1;
    }

    public void q(Object p0) {
        this.U(p0);
        return;
    }

    public void r() {
        HashMap var1 = new HashMap();
        this.h = var1;
        HashMap var3 = new HashMap();
        this.i = var3;
        List var5 = o0.c();
        Iterator var6 = var5.iterator();
        boolean var7 = var6.hasNext();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 23]
        }
        Object var11 = var6.next();
        i var12 = var11.d();
        r$f var13 = new r$f();
        Object var14 = this.h.put(var12, var13);
        return;
    }

    public void s(Object[] p0) {
        this.V(p0);
        return;
    }

    public void w(r$d p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 7]
        }
        boolean var4 = this.j.add(p0);
        return;
    }
}
