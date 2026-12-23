// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.l6.h (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.l6;

import android.content.Context;
import android.os.Handler;
import ax.u6.m;
import ax.u6.r;
import ax.u6.u;
import java.io.File;
import java.util.List;
import java.util.logging.Logger;

public class h {

    private static final Logger a;
    private static h$e b;
    private static h$e c;
    private static boolean d;
    private static final List e;
    private static File f;
    private static long g;
    private static boolean h;
    private static final Object i;
    private static final Handler j;
    private static int k;
    private static boolean l;
    private static boolean m;
    private static boolean n;
    private static Boolean o;
    private static String p;
    private static File q;
    private static File r;

    static {
        Logger var1 = j.a(h.class);
        h.a = var1;
        h.d = 1;
        new ArrayList();
        List var5 = DesugarCollections.synchronizedList(new ArrayList());
        h.e = var5;
        new Object();
        h.i = new Object();
        Looper var9 = Looper.getMainLooper();
        new Handler(var9);
        h.j = new Handler(var9);
        return;
    }

    public h() {
        new Object();
        return;
    }

    public static final File A(Context p0) {
        File var1 = p0.getFilesDir();
        new File(var1, "storage_index");
        boolean var3 = new File(var1, "storage_index").exists();
        if (var3 != null && var3 != 0) {
            // jump to target [offset 5]
        }
        boolean var7 = new File(var1, "storage_index").mkdir();
        return new File(var1, "storage_index");
    }

    public static final h$e B() {
        boolean var1 = h.e();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 16]
        }
        if (h.c == null || h.c == 0) {
            // jump to target [offset 9]
        }
        h.a.fine("SECONDARY STORAGE STATUS CHANGED!!!!");
        h.Y();
        return h.c;
    }

    public static final String C() {
        if (h.c != null && h.c != 0) {
            // jump to target [offset 5]
        }
        h.Y();
        if (h.c.b == null || h.c.b == 0) {
            // jump to target [offset 7]
        }
        String var8 = h.c.b.getAbsolutePath();
        return var8;
        return 0;
    }

    public static final r D() {
        if (h.c != null && h.c != 0) {
            // jump to target [offset 5]
        }
        h.Y();
        return h.c.e;
    }

    public static int E() {
        File var1 = n.y();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return 97;
        long var6 = var1.getTotalSpace();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return 97;
        if (var1 > 0) {
            // jump to target [offset 5]
        }
        return 95;
        if (95 > 0) {
            // jump to target [offset 5]
        }
        return 96;
        if (96 > 0) {
            // jump to target [offset 3]
        }
        return 97;
        return 98;
    }

    private static File F() {
        new File("/storage");
        return new File("/storage");
    }

    public static final File G(Context p0) {
        File var1 = h.r(p0);
        return var1;
    }

    public static final List H() {
        boolean var1 = h.f();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 20]
        }
        int var5 = h.e.size();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 9]
        }
        h.a.fine("USB VOLUME STATUS CHANGED!!!!");
        h.a0();
        new ArrayList(h.e);
        return new ArrayList(h.e);
        throw new ArrayList(h.e);
    }

    public static String I(Context p0, String p1) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 26]
        }
        Object var4 = p0.getSystemService("storage");
        new File(p1);
        q var6 = a.a(var4, new File(p1));
        if (var6 == null || var6 == 0) {
            // jump to target [offset 7]
        }
        String var10 = var6.l();
        if (0 != null && 0 != 0) {
            // jump to target [offset 14]
        }
        String[] var14 = p1.split("/");
        if ("/" <= 2) {
            // jump to target [offset 4]
        }
        return var14[idx];
    }

    private static List J() {
        if (Build$VERSION.SDK_INT < 24) {
            // jump to target [offset 7]
        }
        List var4 = n.E();
        return var4;
        return 0;
    }

    private static String K(String p0, String p1) {
        String var1 = n.F(p0, p1);
        return var1;
    }

    public static List L() {
        new ArrayList();
        boolean var2 = t.W1();
        if (var2 != null && var2 != 0) {
            // jump to target [offset 10]
        }
        h.a.severe("THIS DEVICE DOES NOT SUPPORT VOLUME LIST");
        return new ArrayList();
        List var8 = h.J();
        if (var8 != null && var8 != 0) {
            // jump to target [offset 6]
        }
        b.f();
        return new ArrayList();
        Iterator var14 = var8.iterator();
        boolean var15 = var14.hasNext();
        if (var15 == null || var15 == 0) {
            // jump to target [offset 22]
        }
        Object var19 = var14.next();
        h$e var20 = h.g0(var19, 1);
        if (var20.a != null && var20.a != 0) {
            // jump to target [offset 3]
        }
        boolean var24 = new ArrayList().add(var20);
        return new ArrayList();
    }

    public static boolean M() {
        boolean var1 = t.y0();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        boolean var6 = m.c();
        return var6;
    }

    private static boolean N(String p0) {
        boolean var1 = n.J(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var6 = "/storage/sdcard0".equals(p0);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 70]
        }
        new File("/storage/emulated/0");
        new File(p0);
        new File(new File("/storage/emulated/0"), "Android");
        new File(new File(p0), "Android");
        boolean var14 = new File("/storage/emulated/0").exists();
        if (var14 == null || var14 == 0) {
            // jump to target [offset 40]
        }
        long var18 = new File("/storage/emulated/0").lastModified();
        long var19 = new File(p0).lastModified();
        if (new File("/storage/emulated/0") != null && new File("/storage/emulated/0") != 0) {
            // jump to target [offset 28]
        }
        long var23 = new File(new File("/storage/emulated/0"), "Android").lastModified();
        long var24 = new File(new File(p0), "Android").lastModified();
        if (new File(new File("/storage/emulated/0"), "Android") != null && new File(new File("/storage/emulated/0"), "Android") != 0) {
            // jump to target [offset 16]
        }
        b var28 = c.h();
        b var29 = var28.c("Secondary storage is internal sdcard0");
        var29.h();
        return 0;
        return 1;
    }

    public static final boolean O() {
        if (h.b != null && h.b != 0) {
            // jump to target [offset 5]
        }
        h.Y();
        if (h.b.e != r.X) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public static boolean P(long p0, long p1) {
        if (r4 <= 0) {
            // jump to target [offset 11]
        }
        if (5L <= 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
        if (r4 >= 0) {
            // jump to target [offset 11]
        }
        if (1073741824L <= 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
        if (1073741824L <= 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public static boolean Q(long p0) {
        if (r2 <= 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public static final boolean R() {
        return h.h;
    }

    public static boolean S(String p0) {
        String var1 = p0.toLowerCase();
        boolean var2 = var1.contains("usb");
        return var2;
    }

    private static void T(int p0) {
        b var1 = b.h();
        Context var2 = var1.g();
        n$a var3 = n.a(var2);
        var2.printStackTrace();
        new g(var3, p0);
        boolean var6 = h.j.post(new g(var3, p0));
        return;
    }

    private static void U(n$a p0, int p1) {
        h.l = 0;
        if (p0 != n$a.X) {
            // jump to target [offset 10]
        }
        h.n = 1;
        h.f0(0);
        if (p1 == h.k) {
            // jump to target [offset 7]
        }
        h.d0();
        return;
        if (p0 != n$a.Y) {
            // jump to target [offset 4]
        }
        return;
        if (p0 != n$a.q) {
            // jump to target [offset 3]
        }
        h.f0(1);
        return;
        throw p0;
    }

    private static void V() {
        g var1 = g.a();
        var1.f("local.intent.action.ADOPTABLE_STORAGE_STATUS_CHANGED");
        return;
    }

    public static void W() {
        h.k = h.k;
        boolean var2 = t.x0();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 15]
        }
        if (h.c == null || h.c == 0) {
            // jump to target [offset 11]
        }
        if (h.c.e != r.q) {
            // jump to target [offset 5]
        }
        h.m = 0;
        if (0 != null && 0 != 0) {
            // jump to target [offset 6]
        }
        h.f0(0);
        h.d0();
        return;
        throw h.c.e;
    }

    public static void X(int p0) {
        if (h.k != p0) {
            // jump to target [offset 8]
        }
        h.W();
        return;
        throw p0;
    }

    private static void Y() {
        File var1 = n.y();
        m var2 = h.h();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 48]
        }
        if (var2.a == null || var2.a == 0) {
            // jump to target [offset 44]
        }
        new File(var2.a);
        r var10 = h.i(var2.a);
        boolean var11 = t.O1();
        if (var11 == null || var11 == 0) {
            // jump to target [offset 21]
        }
        if (var2.b == null || var2.b == 0) {
            // jump to target [offset 17]
        }
        String var18 = var2.b.l();
        String var19 = var2.b.n();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 55]
        }
        String var23 = Environment.getExternalStorageState(var1);
        b var24 = c.h();
        b var25 = var24.f();
        b var26 = var25.b("EXTERNAL STORAGE STATE");
        b var27 = var26.l(var23);
        var27.h();
        boolean var29 = Environment.isExternalStorageRemovable(var1);
        boolean var30 = "mounted".equals("unknown");
        if (var30 == null || var30 == 0) {
            // jump to target [offset 9]
        }
        b var34 = c.h();
        b var35 = var34.f();
        b var36 = var35.b("MAIN STORAGE NOT DETECTED!!!!");
        var36.h();
        if (var19 == null || var19 == 0) {
            // jump to target [offset 164]
        }
        String var41 = var19.getAbsolutePath();
        if (Build$VERSION.SDK_INT < 23) {
            // jump to target [offset 23]
        }
        b var45 = b.h();
        Context var46 = var45.g();
        if (var46 != null && var46 != 0) {
            // jump to target [offset 7]
        }
        b.e("context null");
        if (var19 != null && var19 != 0) {
            // jump to target [offset 6]
        }
        String var54 = h.I(var46, var41);
        String var55 = Environment.getExternalStorageState(var19);
        boolean var56 = Environment.isExternalStorageRemovable(var19);
        boolean var57 = h.N(var41);
        if (Build$VERSION.SDK_INT < var57) {
            // jump to target [offset 7]
        }
        String var61 = System.getenv("SECONDARY_STORAGE");
        boolean var62 = h.N(var41);
        boolean var63 = t.Z1();
        if (var63 == null || var63 == 0) {
            // jump to target [offset 96]
        }
        boolean var67 = var19.canWrite();
        if (var67 == null || var67 == 0) {
            // jump to target [offset 91]
        }
        boolean var71 = var19.canRead();
        if (var71 == null || var71 == 0) {
            // jump to target [offset 85]
        }
        boolean var75 = var19.exists();
        if (var75 == null || var75 == 0) {
            // jump to target [offset 79]
        }
        boolean var79 = var19.isDirectory();
        if (var79 == null || var79 == 0) {
            // jump to target [offset 73]
        }
        b var83 = b.h();
        Context var84 = var83.g();
        boolean var85 = t.o0();
        if (var85 != null && var85 != 0) {
            // jump to target [offset 14]
        }
        boolean var89 = n.J(var41);
        if (var89 != null && var89 != 0) {
            // jump to target [offset 8]
        }
        boolean var93 = m.p(var84);
        if (var93 != null && var93 != 0) {
            // jump to target [offset 47]
        }
        boolean var97 = t.y0();
        if (var97 == null || var97 == 0) {
            // jump to target [offset 9]
        }
        boolean var101 = h.M();
        if (var101 == null || var101 == 0) {
            // jump to target [offset 3]
        }
        boolean var105 = t.y0();
        if (var105 == null || var105 == 0) {
            // jump to target [offset 21]
        }
        boolean var109 = h.M();
        if (var109 != null && var109 != 0) {
            // jump to target [offset 15]
        }
        boolean var113 = m.h();
        if (var113 != null && var113 != 0) {
            // jump to target [offset 9]
        }
        boolean var117 = t.F1();
        if (var117 == null || var117 == 0) {
            // jump to target [offset 3]
        }
        // ... (78 additional opcodes)
    }

    public static void Z() {
        h.Y();
        return;
    }

    public static void a() {
        h.V();
        return;
    }

    private static void a0() {
        boolean var1 = t.V1();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 15]
        }
        h.e.clear();
        h.a.severe("THIS DEVICE DOES NOT SUPPORT USB VOLUME");
        return;
        h.e.clear();
        List var9 = h.j();
        if (var9 == null || var9 == 0) {
            // jump to target [offset 113]
        }
        Iterator var13 = var9.iterator();
        boolean var14 = var13.hasNext();
        if (var14 == null || var14 == 0) {
            // jump to target [offset 102]
        }
        Object var18 = var13.next();
        h$e var19 = h.g0(var18, 1);
        if (var19.a != null && var19.a != 0) {
            // jump to target [offset 3]
        }
        boolean var23 = h.e.add(var19);
        new StringBuilder("UsbVolumeRoot:");
        StringBuilder var25 = new StringBuilder("UsbVolumeRoot:").append(var19.b);
        String var26 = new StringBuilder("UsbVolumeRoot:").toString();
        h.a.fine(var26);
        new StringBuilder("UsbVolumeStatus:");
        StringBuilder var29 = new StringBuilder("UsbVolumeStatus:").append(var19.e);
        String var30 = new StringBuilder("UsbVolumeStatus:").toString();
        h.a.fine(var30);
        new StringBuilder("UsbVolumeRemovable:");
        StringBuilder var33 = new StringBuilder("UsbVolumeRemovable:").append(var19.c);
        String var34 = new StringBuilder("UsbVolumeRemovable:").toString();
        h.a.fine(var34);
        new StringBuilder("UsbVolumeState:");
        StringBuilder var37 = new StringBuilder("UsbVolumeState:").append(var19.d);
        String var38 = new StringBuilder("UsbVolumeState:").toString();
        h.a.fine(var38);
        return;
        h.a.fine("UsbVolumeState: no USB");
        return;
    }

    public static void b(int p0) {
        h.T(p0);
        return;
    }

    public static void b0(String p0) {
        boolean var1 = TextUtils.isEmpty(p0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 8]
        }
        h.p = p0;
        h.o = Boolean.TRUE;
        return;
    }

    public static void c(n$a p0, int p1) {
        h.U(p0, p1);
        return;
    }

    public static void c0() {
        h.d = 1;
        return;
    }

    private static boolean d() {
        if (h.b != null && h.b != 0) {
            // jump to target [offset 3]
        }
        return 1;
        if (h.b.b == null || h.b.b == 0) {
            // jump to target [offset 56]
        }
        String var8 = Environment.getExternalStorageState(h.b.b);
        b var9 = c.h();
        b var10 = var9.f();
        b var11 = var10.b("CHROMEOS 9 NULL POINTER");
        b var12 = var11.l(var8);
        new StringBuilder("root exist:");
        boolean var14 = h.b.b.exists();
        StringBuilder var15 = new StringBuilder("root exist:").append(var14);
        String var16 = new StringBuilder("root exist:").toString();
        b var17 = var12.g(var16);
        var17.h();
        return 0;
        boolean var20 = h.b.d.equals("unknown");
        if (var20 != null && var20 != 0) {
            // jump to target [offset 3]
        }
        return var16;
        return 0;
    }

    private static void d0() {
        if (h.l != null && h.l != 0) {
            // jump to target [offset 38]
        }
        if (h.m == null || h.m == 0) {
            // jump to target [offset 34]
        }
        if (h.n == null || h.n == 0) {
            // jump to target [offset 3]
        }
        h.l = 1;
        Executor var11 = t.f(o$e.Y);
        new f(h.k);
        var11.execute(new f(h.k));
        return;
        h.l = 0;
        h.k.printStackTrace();
        return;
    }

    private static boolean e() {
        if (h.c != null && h.c != 0) {
            // jump to target [offset 3]
        }
        return 1;
        if (h.c.b == null || h.c.b == 0) {
            // jump to target [offset 9]
        }
        String var8 = Environment.getExternalStorageState(h.c.b);
        if (h.f == null || h.f == 0) {
            // jump to target [offset 7]
        }
        String var12 = Environment.getExternalStorageState(h.f);
        boolean var13 = h.c.d.equals("unknown");
        if (var13 != null && var13 != 0) {
            // jump to target [offset 3]
        }
        return 1;
        if (h.c.b == null || h.c.b == 0) {
            // jump to target [offset 7]
        }
        String var21 = h.c.b.getAbsolutePath();
        File var22 = h.F();
        long var23 = var22.lastModified();
        if (r7 == null || r7 == 0) {
            // jump to target [offset 13]
        }
        m var27 = h.h();
        if (var27 == null || var27 == 0) {
            // jump to target [offset 7]
        }
        if (var27.a == null || var27.a == 0) {
            // jump to target [offset 3]
        }
        r var34 = h.i(var27.a);
        if (h.c.e == var34) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
        b var40 = c.h();
        b var41 = var40.f();
        b var42 = var41.b("getExternalStorageState null pointer");
        b var43 = var42.l(var34);
        var43.h();
        return 0;
    }

    public static boolean e0() {
        if (h.o != null && h.o != 0) {
            // jump to target [offset 12]
        }
        boolean var4 = h.k();
        Boolean var5 = Boolean.valueOf(var4);
        h.o = var5;
        boolean var7 = var5.booleanValue();
        return var7;
    }

    private static boolean f() {
        boolean var1 = t.V1();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        if (h.d == null || h.d == 0) {
            // jump to target [offset 5]
        }
        h.d = 0;
        return 1;
        Iterator var11 = h.e.iterator();
        boolean var12 = var11.hasNext();
        if (var12 == null || var12 == 0) {
            // jump to target [offset 31]
        }
        Object var16 = var11.next();
        if (var16.g != null && var16.g != 0) {
            // jump to target [offset 3]
        }
        String var20 = h.K(var16.g, var16.i);
        boolean var21 = var16.d.equals(var20);
        if (var21 != null && var21 != 0) {
            // jump to target [offset -29]
        }
        return 1;
        return 0;
        throw 0;
    }

    private static void f0(boolean p0) {
        if (h.h == p0) {
            // jump to target [offset 14]
        }
        h.h = p0;
        new Object();
        boolean var6 = h.j.post(new Object());
        return;
    }

    public static void g() {
        if (h.c == null || h.c == 0) {
            // jump to target [offset 18]
        }
        boolean var4 = "unknown".equals(h.c.d);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 8]
        }
        h.c.d = "";
        if (h.b == null || h.b == 0) {
            // jump to target [offset 18]
        }
        boolean var12 = "unknown".equals(h.b.d);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 8]
        }
        h.b.d = "";
        Iterator var17 = h.e.iterator();
        boolean var18 = var17.hasNext();
        if (var18 == null || var18 == 0) {
            // jump to target [offset 27]
        }
        Object var22 = var17.next();
        if (var22 == null || var22 == 0) {
            // jump to target [offset -12]
        }
        boolean var26 = "unknown".equals(var22.d);
        if (var26 == null || var26 == 0) {
            // jump to target [offset -22]
        }
        var22.d = "";
        return;
        throw var17;
    }

    private static h$e g0(u p0, boolean p1) {
        new h$e();
        if (p0.a != u$a.q) {
            // jump to target [offset 29]
        }
        boolean var5 = t.X();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 13]
        }
        t.l(28);
        new h$e().b = 0;
        new h$e().f = 0;
        File var12 = n.y();
        new h$e().b = var12;
        new h$e().f = 1;
        if (var12 == null || var12 == 0) {
            // jump to target [offset 190]
        }
        if (p0.f == null || p0.f == 0) {
            // jump to target [offset 29]
        }
        new File(p0.f);
        boolean var22 = new File(p0.f).exists();
        if (var22 == null || var22 == 0) {
            // jump to target [offset 16]
        }
        boolean var26 = new File(p0.f).isDirectory();
        if (var26 == null || var26 == 0) {
            // jump to target [offset 10]
        }
        boolean var30 = new File(p0.f).canRead();
        if (var30 == null || var30 == 0) {
            // jump to target [offset 4]
        }
        if (0 != null && 0 != 0) {
            // jump to target [offset 40]
        }
        boolean var37 = "mounted".equals(p0.d);
        if (var37 == null || var37 == 0) {
            // jump to target [offset 32]
        }
        String var41 = n.z(p0.b);
        new File(var41);
        boolean var43 = new File(var41).exists();
        if (var43 == null || var43 == 0) {
            // jump to target [offset 15]
        }
        boolean var47 = new File(var41).isDirectory();
        if (var47 == null || var47 == 0) {
            // jump to target [offset 9]
        }
        boolean var51 = new File(var41).canRead();
        if (var51 == null || var51 == 0) {
            // jump to target [offset 3]
        }
        if (1 == null || 1 == 0) {
            // jump to target [offset 86]
        }
        boolean var58 = new File(var41).canWrite();
        if (var58 == null || var58 == 0) {
            // jump to target [offset 80]
        }
        if (p0.a != u$a.X) {
            // jump to target [offset 27]
        }
        if (h.c == null || h.c == 0) {
            // jump to target [offset 23]
        }
        if (h.c.b == null || h.c.b == 0) {
            // jump to target [offset 19]
        }
        String var71 = h.c.b.getAbsolutePath();
        boolean var72 = var71.equals(var41);
        if (var72 == null || var72 == 0) {
            // jump to target [offset 9]
        }
        boolean var76 = t.m();
        if (var76 == null || var76 == 0) {
            // jump to target [offset 5]
        }
        boolean var80 = t.y0();
        if (var80 == null || var80 == 0) {
            // jump to target [offset 27]
        }
        b var84 = b.h();
        Context var85 = var84.g();
        if (var85 == null || var85 == 0) {
            // jump to target [offset 17]
        }
        b var89 = b.h();
        Context var90 = var89.g();
        boolean var91 = m.A(var90);
        if (var91 == null || var91 == 0) {
            // jump to target [offset 3]
        }
        boolean var95 = e0.k0(0);
        if (var95 == null || var95 == 0) {
            // jump to target [offset 23]
        }
        if (1 == null || 1 == 0) {
            // jump to target [offset 20]
        }
        boolean var102 = new File(var41).canWrite();
        if (var102 != null && var102 != 0) {
            // jump to target [offset 14]
        }
        boolean var106 = t.m();
        if (var106 == null || var106 == 0) {
            // jump to target [offset 8]
        }
        boolean var110 = e0.h0(var95);
        if (1 == null || 1 == 0) {
            // jump to target [offset 4]
        }
        new h$e().b = new File(var41);
        new h$e().f = 0;
        new h$e().f = 0;
        new h$e().g = p0.b;
        new h$e().i = p0.g;
        new h$e().h = p0.c;
        new h$e().c = p0.e;
        // ... (20 additional opcodes)
    }

    private static final m h() {
        m var1 = n.c();
        return var1;
    }

    private static r i(String p0) {
        r var1 = n.k(p0);
        return var1;
    }

    private static List j() {
        List var1 = n.s();
        return var1;
    }

    private static boolean k() {
        boolean var1 = t.W1();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        if (h.p == null || h.p == 0) {
            // jump to target [offset 16]
        }
        new File(h.p);
        boolean var10 = new File(h.p).exists();
        if (var10 == null || var10 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        boolean var15 = t.V1();
        if (var15 == null || var15 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        new h$a();
        new File("/storage");
        boolean var22 = new File("/storage").exists();
        if (var22 == null || var22 == 0) {
            // jump to target [offset 12]
        }
        File[] var26 = new File("/storage").listFiles(new h$a());
        if (var26 == null || var26 == 0) {
            // jump to target [offset 6]
        }
        if (var26 <= 0) {
            // jump to target [offset 3]
        }
        return 1;
        boolean var34 = t.x();
        if (var34 == null || var34 == 0) {
            // jump to target [offset 25]
        }
        new File("/mnt");
        boolean var39 = new File("/mnt").exists();
        if (var39 == null || var39 == 0) {
            // jump to target [offset 12]
        }
        File[] var43 = new File("/mnt").listFiles(new h$a());
        if (var43 == null || var43 == 0) {
            // jump to target [offset 6]
        }
        if (var43 <= 0) {
            // jump to target [offset 3]
        }
        return 1;
        String var51 = n.q();
        if (var51 == null || var51 == 0) {
            // jump to target [offset 20]
        }
        new File(var51);
        boolean var56 = new File(var51).exists();
        if (var56 == null || var56 == 0) {
            // jump to target [offset 9]
        }
        String var60 = new File(var51).getAbsolutePath();
        h.p = var60;
        return 1;
        new File("/Removable");
        boolean var64 = new File("/Removable").exists();
        if (var64 == null || var64 == 0) {
            // jump to target [offset 12]
        }
        File[] var68 = new File("/Removable").listFiles(var60);
        if (var68 == null || var68 == 0) {
            // jump to target [offset 6]
        }
        if (var68 <= 0) {
            // jump to target [offset 3]
        }
        return 1;
        new File("/storage/removable");
        boolean var77 = new File("/storage/removable").exists();
        if (var77 == null || var77 == 0) {
            // jump to target [offset 12]
        }
        File[] var81 = new File("/storage/removable").listFiles(var60);
        if (var81 == null || var81 == 0) {
            // jump to target [offset 6]
        }
        if (var81 <= 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public static File l() {
        if (h.p == null || h.p == 0) {
            // jump to target [offset 22]
        }
        new File(h.p);
        boolean var5 = new File(h.p).canWrite();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 9]
        }
        boolean var9 = new File(h.p).canRead();
        if (var9 == null || var9 == 0) {
            // jump to target [offset 3]
        }
        return new File(h.p);
        new File("/storage");
        File var15 = h.m(new File("/storage"));
        if (var15 == null || var15 == 0) {
            // jump to target [offset 9]
        }
        String var19 = var15.getAbsolutePath();
        h.p = var19;
        return var15;
        boolean var22 = t.x();
        if (var22 == null || var22 == 0) {
            // jump to target [offset 22]
        }
        new File("/mnt");
        File var27 = h.m(new File("/mnt"));
        if (var27 == null || var27 == 0) {
            // jump to target [offset 9]
        }
        String var31 = var27.getAbsolutePath();
        h.p = var31;
        return var27;
        String var34 = n.q();
        if (var34 == null || var34 == 0) {
            // jump to target [offset 20]
        }
        new File(var34);
        boolean var39 = new File(var34).exists();
        if (var39 == null || var39 == 0) {
            // jump to target [offset 9]
        }
        String var43 = new File(var34).getAbsolutePath();
        h.p = var43;
        return new File(var34);
        new File("/Removable");
        File var47 = h.m(new File("/Removable"));
        if (var47 == null || var47 == 0) {
            // jump to target [offset 9]
        }
        String var51 = var47.getAbsolutePath();
        h.p = var51;
        return var47;
        new File("/storage/removable");
        File var55 = h.m(new File("/storage/removable"));
        if (var55 == null || var55 == 0) {
            // jump to target [offset 9]
        }
        String var59 = var55.getAbsolutePath();
        h.p = var59;
        return var55;
        return 0;
    }

    private static File m(File p0) {
        boolean var1 = p0.exists();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        new h$b();
        new h$c();
        File[] var8 = p0.listFiles(new h$b());
        if (var8 == null || var8 == 0) {
            // jump to target [offset 81]
        }
        if (0 >= new h$b()) {
            // jump to target [offset 76]
        }
        boolean var15 = var8[idx].canRead();
        if (var15 == null || var15 == 0) {
            // jump to target [offset 9]
        }
        boolean var19 = var8[idx].canWrite();
        if (var19 == null || var19 == 0) {
            // jump to target [offset 3]
        }
        return var8[idx];
        File[] var24 = var8[idx].listFiles(new h$c());
        if (var24 == null || var24 == 0) {
            // jump to target [offset 52]
        }
        if (0 >= var19) {
            // jump to target [offset 48]
        }
        boolean var31 = var24[idx].canWrite();
        if (var31 == null || var31 == 0) {
            // jump to target [offset 9]
        }
        boolean var35 = var24[idx].canRead();
        if (var35 == null || var35 == 0) {
            // jump to target [offset 3]
        }
        return var24[idx];
        File[] var40 = var24[idx].listFiles(new h$c());
        if (var40 == null || var40 == 0) {
            // jump to target [offset 24]
        }
        if (0 >= var35) {
            // jump to target [offset 20]
        }
        boolean var47 = var40[idx].canRead();
        if (var47 == null || var47 == 0) {
            // jump to target [offset 9]
        }
        boolean var51 = var40[idx].canWrite();
        if (var51 == null || var51 == 0) {
            // jump to target [offset 3]
        }
        return var40[idx];
        return 0;
    }

    public static int n() {
        return h.k;
        throw h.k;
    }

    public static final File o(Context p0) {
        File var1 = h.r(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 3]
        }
        return var1;
        File var6 = p0.getCacheDir();
        return var6;
    }

    public static int p(Context p0) {
        int var1 = j.m(p0);
        return var1;
    }

    public static int q(Context p0) {
        int var1 = j.m(p0);
        return var1;
    }

    private static File r(Context p0) {
        if (h.r != null && h.r != 0) {
            // jump to target [offset 9]
        }
        File var4 = p0.getExternalCacheDir();
        h.r = var4;
        return var4;
        return h.r;
        return 0;
    }

    public static File s(Context p0) {
        File var1 = n.y();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 35]
        }
        new File(var1, "/Android/media/com.cxinventor.file.explorer/.localcache");
        boolean var6 = new File(var1, "/Android/media/com.cxinventor.file.explorer/.localcache").exists();
        if (var6 != null && var6 != 0) {
            // jump to target [offset 5]
        }
        boolean var10 = new File(var1, "/Android/media/com.cxinventor.file.explorer/.localcache").mkdirs();
        new File(new File(var1, "/Android/media/com.cxinventor.file.explorer/.localcache"), ".nomedia");
        boolean var12 = new File(new File(var1, "/Android/media/com.cxinventor.file.explorer/.localcache"), ".nomedia").exists();
        if (var12 != null && var12 != 0) {
            // jump to target [offset 5]
        }
        boolean var16 = new File(new File(var1, "/Android/media/com.cxinventor.file.explorer/.localcache"), ".nomedia").createNewFile();
        return new File(var1, "/Android/media/com.cxinventor.file.explorer/.localcache");
        File var18 = h.o(new File(var1, "/Android/media/com.cxinventor.file.explorer/.localcache"));
        return var18;
    }

    private static File t(Context p0) {
        if (h.q != null && h.q != 0) {
            // jump to target [offset 9]
        }
        File var4 = p0.getExternalFilesDir(0);
        h.q = var4;
        boolean var6 = h.q.exists();
        if (var6 != null && var6 != 0) {
            // jump to target [offset 8]
        }
        File var10 = var4.getExternalFilesDir(0);
        h.q = var10;
        return h.q;
        return 0;
    }

    public static final File u(Context p0) {
        File var1 = h.t(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 3]
        }
        return var1;
        File var6 = p0.getFilesDir();
        return var6;
    }

    private static i v(u p0, boolean p1) {
        int var1 = p0.a.ordinal();
        return 0;
        if (p1 == null || p1 == 0) {
            // jump to target [offset 5]
        }
        return i.D0;
        return i.k1;
        return i.o1;
        if (p1 == null || p1 == 0) {
            // jump to target [offset 5]
        }
        return i.E0;
        return i.n1;
        return i.m1;
        return i.l1;
        return i.x0;
        return i.w0;
    }

    public static final String w(Context p0) {
        if (h.b != null && h.b != 0) {
            // jump to target [offset 5]
        }
        h.Y();
        if (h.b.c == null || h.b.c == 0) {
            // jump to target [offset 24]
        }
        boolean var8 = "shared".equals(h.b.d);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 10]
        }
        String var12 = p0.getString(2131952583);
        return var12;
        String var14 = var12.getString(2131952474);
        return var14;
        boolean var16 = "shared".equals(h.b.d);
        if (var16 == null || var16 == 0) {
            // jump to target [offset 10]
        }
        String var20 = var14.getString(2131952715);
        return var20;
        String var22 = var20.getString(2131952714);
        return var22;
    }

    public static File x(Context p0) {
        boolean var1 = t.K();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 22]
        }
        File var5 = n.y();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 16]
        }
        new File(var5, ".localcache");
        boolean var10 = new File(var5, ".localcache").exists();
        if (var10 == null || var10 == 0) {
            // jump to target [offset 3]
        }
        return new File(var5, ".localcache");
        return 0;
    }

    public static final h$e y() {
        boolean var1 = h.d();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 16]
        }
        if (h.b == null || h.b == 0) {
            // jump to target [offset 9]
        }
        h.a.fine("PRIMARY STORAGE STATUS CHANGED!!!!");
        h.Y();
        return h.b;
    }

    public static final String z() {
        if (h.b != null && h.b != 0) {
            // jump to target [offset 5]
        }
        h.Y();
        if (h.b.b == null || h.b.b == 0) {
            // jump to target [offset 7]
        }
        String var8 = h.b.b.getAbsolutePath();
        return var8;
        File var10 = n.y();
        if (var10 != null && var10 != 0) {
            // jump to target [offset 24]
        }
        b var14 = c.h();
        b var15 = var14.f();
        b var16 = var15.d("GET MAIN STORAGE PATH FAILED");
        b var17 = var16.g("null");
        var17.h();
        b var19 = c.q("null");
        String var20 = var17.getAbsolutePath();
        b var21 = var19.g(var20);
        var21.h();
        return "/";
    }
}
