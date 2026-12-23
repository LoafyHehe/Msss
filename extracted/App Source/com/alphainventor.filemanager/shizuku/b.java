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
        LinkedBlockingQueue var3 = new LinkedBlockingQueue(256);
        b$a var4 = new b$a();
        ThreadPoolExecutor var5 = new ThreadPoolExecutor((var2 + 1), ((var2 * 4) + 1), 1L, TimeUnit.SECONDS, var3, var4);
        b.b = var5;
        b.c = 100;
        b.d = 110;
        return;
    }

    public static IllegalStateException a(int p0, String p1) {
        StringBuilder var1 = new StringBuilder("error=");
        var1.append(p0);
        var1.append(";msg=");
        var1.append(p1);
        String var2 = var1.toString();
        IllegalStateException var3 = new IllegalStateException(var2);
        return var3;
    }

    public static boolean b(String p0) {
        File var1 = new File(p0);
        boolean var2 = var1.createNewFile();
        return var2;
        return false;
    }

    private static a c(File p0) {
        a var1 = new a();
        String var2 = p0.getAbsolutePath();
        var1.q = var2;
        String var3 = p0.getName();
        var1.X = var3;
        boolean var4 = p0.exists();
        var1.Y = var4;
        if (var4) {
            boolean var5 = p0.canRead();
            var1.o0 = var5;
            boolean var6 = p0.canWrite();
            var1.p0 = var6;
            boolean var7 = p0.isDirectory();
            var1.Z = var7;
            long var8 = p0.length();
            var1.q0 = var8;
            var1.q0 = -1L;
            long var9 = p0.lastModified();
            var1.r0 = var9;
            boolean var10 = e0.W(p0);
            var1.n0 = var10;
            var1.n0 = false;
            return var1;
        }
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
        if (var1 != null) {
            String var2 = p0.getMessage();
            boolean var3 = var2.startsWith("error=");
            if (var3) {
                String var4 = p0.getMessage();
                int var5 = var4.indexOf(";");
                if (var5 > 0) {
                    String var6 = var4.substring(0, var5);
                    String var7 = var4.substring((var5 + 1));
                    String var8 = var6.substring(6);
                    String var9 = var7.substring(4);
                    int var10 = Integer.parseInt(var8);
                    b$c var11 = new b$c(var10, var9);
                    return var11;
                }
            }
        }
        return null;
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
        String var5 = var4.getMessage();
        IllegalStateException var6 = b.a(b.c, var5);
        throw var6;
    }

    public static ParcelFileDescriptor i(String p0) {
        File var1 = new File(p0);
        ParcelFileDescriptor var2 = ParcelFileDescriptor.open(var1, 268435456);
        return var2;
        String var4 = var3.getMessage();
        IllegalStateException var5 = b.a(b.d, var4);
        throw var5;
    }

    public static int j(String p0, boolean p1) {
        File var1 = new File(p0);
        b$b var2 = new b$b(p1);
        String[] var3 = var1.list(var2);
        if (var3 == null) {
            return -2;
        }
        return var3.length;
    }

    public static ParcelFileDescriptor k(String p0, boolean p1) {
        if (!(p1)) {
        }
        File var1 = new File(p0);
        ParcelFileDescriptor var2 = ParcelFileDescriptor.open(var1, 671088640);
        return var2;
        String var4 = var3.getMessage();
        IllegalStateException var5 = b.a(b.c, var4);
        throw var5;
    }

    public static ParcelFileDescriptor l(String p0) {
        File var1 = new File(p0);
        ParcelFileDescriptor var2 = ParcelFileDescriptor.open(var1, 805306368);
        return var2;
        String var4 = var3.getMessage();
        IllegalStateException var5 = b.a(b.d, var4);
        throw var5;
    }

    public static List m(String p0) {
        File var1 = new File(p0);
        File[] var2 = var1.listFiles();
        if (var2 != null) {
            ArrayList var3 = new ArrayList();
            if (0 < var2.length) {
                a var4 = b.c(var2[0]);
                boolean var5 = var3.add(var4);
                continue;
            }
            return var3;
        }
        return null;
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
        return false;
    }

    public static boolean p(String p0, long p1) {
        if (Long.compare(p1, 0L) < 0) {
            return false;
        }
        File var1 = new File(p0);
        boolean var2 = var1.setLastModified(p1);
        long var3 = var1.lastModified();
        if (Long.compare((var3 / 1000L), (p1 / 1000L)) == 0) {
            return true;
        }
        return false;
    }
}
