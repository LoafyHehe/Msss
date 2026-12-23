// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.shizuku.b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.shizuku;

import android.os.ParcelFileDescriptor;
import ax.l7.a;
import java.io.File;
import java.util.List;
import java.util.concurrent.ThreadPoolExecutor;

class b {

    private static final int a;
    private static ThreadPoolExecutor b;
    public static int c;
    public static int d;

    static {
        Runtime var1 = Runtime.getRuntime();
        int var2 = var1.availableProcessors();
        b.a = var2;
        LinkedBlockingQueue var4 = new LinkedBlockingQueue(256);
        b$a var5 = new b$a();
        ThreadPoolExecutor var6 = new ThreadPoolExecutor(r2, r3, 1L, r5, TimeUnit.SECONDS, var4, var5);
        b.b = var6;
        b.c = 100;
        b.d = 110;
        return;
    }

    public static IllegalStateException a(int p0, String p1) {
        StringBuilder var1 = new StringBuilder("error=");
        StringBuilder var2 = var1.append(p0);
        StringBuilder var3 = var1.append(";msg=");
        StringBuilder var4 = var1.append(p1);
        String var5 = var1.toString();
        IllegalStateException var6 = new IllegalStateException(var5);
        return var6;
    }

    public static boolean b(String p0) {
        File var1 = new File(p0);
        boolean var2 = var1.createNewFile();
        return var2;
        return 0;
    }

    private static a c(File p0) {
        a var1 = new a();
        String var2 = p0.getAbsolutePath();
        var1.q = var2;
        String var4 = p0.getName();
        var1.X = var4;
        boolean var6 = p0.exists();
        var1.Y = var6;
        if (var6 == null || var6 == 0) {
            // jump to target [offset 46]
        }
        boolean var11 = p0.canRead();
        var1.o0 = var11;
        boolean var13 = p0.canWrite();
        var1.p0 = var13;
        boolean var15 = p0.isDirectory();
        var1.Z = var15;
        long var17 = p0.length();
        var1.q0 = var17;
        var1.q0 = -1L;
        long var20 = p0.lastModified();
        var1.r0 = var20;
        boolean var22 = e0.W(p0);
        var1.n0 = var22;
        var1.n0 = 0;
        return var1;
        var1.q0 = -1L;
        var1.r0 = -1L;
        return var1;
    }

    public static boolean d(String p0) {
        File var1 = new File(p0);
        boolean var2 = var1.delete();
        return var2;
    }

    public static b$c e(IllegalStateException p0) {
        String var1 = p0.getMessage();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 57]
        }
        String var5 = p0.getMessage();
        boolean var6 = var5.startsWith("error=");
        if (var6 == null || var6 == 0) {
            // jump to target [offset 45]
        }
        String var10 = p0.getMessage();
        int var11 = var10.indexOf(";");
        if (var11 <= 0) {
            // jump to target [offset 33]
        }
        String var15 = var10.substring(0, var11);
        String var16 = var10.substring(var11);
        String var17 = var15.substring(6);
        String var18 = var16.substring(4);
        int var19 = Integer.parseInt(var17);
        b$c var20 = new b$c(var19, var18);
        return var20;
        return 0;
    }

    public static a f(String p0) {
        a var1 = b.h(p0);
        return var1;
    }

    private static a g(String p0) {
        File var1 = new File(p0);
        a var2 = b.c(var1);
        return var2;
    }

    public static a h(String p0) {
        a var1 = b.g(p0);
        o var2 = new o();
        o var3 = h.l(p0, var2);
        var1.Y = var3.e;
        var1.q0 = var3.a;
        var1.Z = var3.b;
        var1.r0 = var3.c;
        return var1;
        String var9 = var3.getMessage();
        IllegalStateException var10 = b.a(b.c, var9);
        throw var10;
    }

    public static ParcelFileDescriptor i(String p0) {
        File var1 = new File(p0);
        ParcelFileDescriptor var2 = ParcelFileDescriptor.open(var1, 268435456);
        return var2;
        String var4 = var2.getMessage();
        IllegalStateException var5 = b.a(b.d, var4);
        throw var5;
    }

    public static int j(String p0, boolean p1) {
        File var1 = new File(p0);
        b$b var2 = new b$b(p1);
        String[] var3 = var1.list(var2);
        if (var3 != null && var3 != 0) {
            // jump to target [offset 4]
        }
        return -2;
        return -2;
    }

    public static ParcelFileDescriptor k(String p0, boolean p1) {
        if (p1 == null || p1 == 0) {
            // jump to target [offset 5]
        }
        File var4 = new File(p0);
        ParcelFileDescriptor var5 = ParcelFileDescriptor.open(var4, 671088640);
        return var5;
        String var7 = var5.getMessage();
        IllegalStateException var8 = b.a(b.c, var7);
        throw var8;
    }

    public static ParcelFileDescriptor l(String p0) {
        File var1 = new File(p0);
        ParcelFileDescriptor var2 = ParcelFileDescriptor.open(var1, 805306368);
        return var2;
        String var4 = var2.getMessage();
        IllegalStateException var5 = b.a(b.d, var4);
        throw var5;
    }

    public static List m(String p0) {
        File var1 = new File(p0);
        File[] var2 = var1.listFiles();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 24]
        }
        ArrayList var6 = new ArrayList();
        if (0 >= r1) {
            // jump to target [offset 14]
        }
        a var10 = b.c(var2[0]);
        boolean var11 = var6.add(var10);
        return var6;
        return 0;
    }

    public static boolean n(String p0) {
        File var1 = new File(p0);
        boolean var2 = var1.mkdir();
        return var2;
    }

    public static boolean o(String p0, String p1) {
        File var1 = new File(p0);
        File var2 = new File(p1);
        boolean var3 = var1.renameTo(var2);
        return var3;
        return 0;
    }

    public static boolean p(String p0, long p1) {
        if (r3 >= 0) {
            // jump to target [offset 3]
        }
        return 0;
        File var5 = new File(p0);
        boolean var6 = var5.setLastModified(p1, r7);
        long var7 = var5.lastModified();
        if (p0 != null && p0 != 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }
}
